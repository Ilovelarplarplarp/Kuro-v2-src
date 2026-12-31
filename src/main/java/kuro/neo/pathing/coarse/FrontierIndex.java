package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2DoubleMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2DoubleMap.FastEntrySet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CellClass;
import kuro.neo.pathing.world.CoarseVoxelView;
import net.minecraft.util.math.ChunkSectionPos;
import org.jetbrains.annotations.NotNull;

public final class FrontierIndex {
   @NotNull
   public static final FrontierIndex.Companion REF = new FrontierIndex.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final SimpleMoveLibrary refAlt;
   @NotNull
   public final Stance refNext;
   @NotNull
   public final Function2<Stance, Boolean, Unit> function2;
   @NotNull
   public final Long2DoubleOpenHashMap long2DoubleOpenHashMap;
   @NotNull
   public final Long2ObjectOpenHashMap<LongOpenHashSet> long2ObjectOpenHashMap;
   public boolean flag;
   public final double value;
   @Deprecated
   public static final int COUNT = 1024;
   @NotNull
   public static final CellBox REFAlt;

   public FrontierIndex(
      @NotNull CoarseVoxelView arg, @NotNull SimpleMoveLibrary arg2, @NotNull Stance arg3, @NotNull Function2<? super Stance, ? super Boolean, Unit> function2
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(function2, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.function2 = (Function2<Stance,Boolean,Unit>)function2;
      this.long2DoubleOpenHashMap = new Long2DoubleOpenHashMap();
      this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
      this.value = Math.max(this.refAlt.getDouble(), this.refAlt.getAlt().get().getDoubleNext());
   }

   public final int getInt() {
      return this.long2DoubleOpenHashMap.size();
   }

   public final boolean matches(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.long2DoubleOpenHashMap.containsKey(PackedStance.REF.computeLong(arg, SpeedClass.REFAlt));
   }

   public final double computeDouble(long l) {
      return this.long2DoubleOpenHashMap.getOrDefault(PackedStance.REF.computeLong(l), Double.NaN);
   }

   public final void apply(@NotNull Function2<? super Stance, ? super Double, Unit> function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      boolean flag2 = false;
      ObjectIterator objectIterator = this.getFastEntrySet().fastIterator();

      while (objectIterator.hasNext()) {
         Entry mapEntry = (Entry)objectIterator.next();
         function2.invoke(PackedStance.REF.compute(mapEntry.getLongKey()), mapEntry.getDoubleValue());
      }
   }

   public final void apply(@NotNull Function1<? super Long, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag2 = false;
      LongIterator longIterator = this.getLongSet().iterator();
      Intrinsics.checkNotNullExpressionValue(longIterator, "");
      LongIterator longIterator2 = longIterator;

      while (longIterator2.hasNext()) {
         function1.invoke(longIterator2.nextLong());
      }
   }

   @PublishedApi
   @NotNull
   public final LongSet getLongSet() {
      Set set = this.long2DoubleOpenHashMap.keySet();
      Intrinsics.checkNotNullExpressionValue(set, "");
      return (LongSet)set;
   }

   public final double computeDouble(long l, long m, double d) {
      double dVal = this.computeDouble(
            (double)(PackedStance.REF.computeIntNext(m) - PackedStance.REF.computeIntNext(l)),
            PackedStance.REF.computeInt(m) - PackedStance.REF.computeInt(l),
            PackedStance.REF.computeIntAlt(m) - PackedStance.REF.computeIntAlt(l)
         )
         * this.value;
      return Math.max(
         d,
         Math.max(
            this.refAlt
               .computeDouble(
                  PackedStance.REF.computeIntNext(l),
                  PackedStance.REF.computeInt(l),
                  PackedStance.REF.computeIntAlt(l),
                  PackedStance.REF.computeIntNext(m),
                  PackedStance.REF.computeInt(m),
                  PackedStance.REF.computeIntAlt(m)
               ),
            dVal
         )
      );
   }

   @PublishedApi
   public final FastEntrySet getFastEntrySet() {
      return this.long2DoubleOpenHashMap.long2DoubleEntrySet();
   }

   public final void update() {
      long[] longValArr = ((LongSet)this.long2DoubleOpenHashMap.keySet()).toLongArray();
      Intrinsics.checkNotNullExpressionValue(longValArr, "");
      long[] longValArr2 = longValArr;
      int num = 0;

      for (int num2 = longValArr2.length; num < num2; num++) {
         long longVal = longValArr2[num];
         this.apply(longVal);
      }

      this.flag = FrontierAnchors.REF.matches(this.ref, this.refAlt, this.refNext);
      if (!this.flag) {
         this.ref.apply((item) -> computeUnit(this, item));
      }
   }

   public final void apply(@NotNull List<CellBox> list) {
      Intrinsics.checkNotNullParameter(list, "");
      if (FrontierAnchors.REF.matches(this.ref, this.refAlt, this.refNext) == this.flag) {
         List<CellBox> list2 = list;
         boolean flag2 = false;
         boolean flag3;
         if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
            flag3 = false;
         } else {
            Iterator iter = list2.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag3 = false;
                  break;
               }

               Object obj = iter.next();
               CellBox cellBox = (CellBox)obj;
               boolean flag4 = false;
               if (this.matches(cellBox)) {
                  flag3 = true;
                  break;
               }
            }
         }

         if (!flag3) {
            if (!this.flag) {
               list2 = list;
               flag2 = false;

               for (Object obj2 : list2) {
                  CellBox cellBox2 = (CellBox)obj2;
                  boolean flag5 = false;
                  this.apply(cellBox2);
               }
            }

            return;
         }
      }

      this.update();
   }

   public final boolean matches(CellBox arg) {
      return arg.getIntRange().getLast() - arg.getIntRange().getFirst() > 1024 || arg.getIntRangeNext().getLast() - arg.getIntRangeNext().getFirst() > 1024;
   }

   public final void apply(CellBox arg) {
      IntRange intRange = this.ref.getIntRange();
      CellBox cellBox = new CellBox(
         new IntRange(arg.getIntRange().getFirst() - 1, arg.getIntRange().getLast() + 1),
         new IntRange(Math.max(arg.getIntRangeAlt().getFirst() - 1, intRange.getFirst()), Math.min(arg.getIntRangeAlt().getLast() + 2, intRange.getLast())),
         new IntRange(arg.getIntRangeNext().getFirst() - 1, arg.getIntRangeNext().getLast() + 1)
      );
      if (!cellBox.getIntRangeAlt().isEmpty()) {
         int num = cellBox.getIntRange().getFirst() >> 4;
         int num2 = cellBox.getIntRange().getLast() >> 4;
         if (num <= num2) {
            while (true) {
               int num3 = cellBox.getIntRangeNext().getFirst() >> 4;
               int num4 = cellBox.getIntRangeNext().getLast() >> 4;
               if (num3 <= num4) {
                  while (true) {
                     int num5 = cellBox.getIntRangeAlt().getFirst() >> 4;
                     int num6 = cellBox.getIntRangeAlt().getLast() >> 4;
                     if (num5 <= num6) {
                        while (true) {
                           this.apply(ChunkSectionPos.asLong(num, num5, num3), cellBox);
                           if (num5 == num6) {
                              break;
                           }

                           num5++;
                        }
                     }

                     if (num3 == num4) {
                        break;
                     }

                     num3++;
                  }
               }

               if (num == num2) {
                  break;
               }

               num++;
            }
         }
      }
   }

   public final void apply(long l, CellBox arg) {
      LongOpenHashSet longOpenHashSet = (LongOpenHashSet)this.long2ObjectOpenHashMap.get(l);
      if (longOpenHashSet != null) {
         long[] longValArr = longOpenHashSet.toLongArray();
         if (longValArr != null) {
            long[] longValArr2 = longValArr;
            boolean flag2 = false;
            int num = 0;

            for (int num2 = longValArr2.length; num < num2; num++) {
               long longVal = longValArr2[num];
               long longVal2 = longVal;
               boolean flag3 = false;
               int num3 = PackedStance.REF.computeIntNext(longVal2);
               int num4 = PackedStance.REF.computeInt(longVal2);
               int num5 = PackedStance.REF.computeIntAlt(longVal2);
               if (arg.matches(num3, num4, num5)) {
                  this.apply(num3, num4, num5);
               }
            }
         }
      }

      int num6 = ChunkSectionPos.unpackX(l) << 4;
      int num7 = ChunkSectionPos.unpackY(l) << 4;
      int num8 = ChunkSectionPos.unpackZ(l) << 4;
      IntRange intRange = new IntRange(
         Math.max(num7, Math.max(this.ref.getIntRange().getFirst(), arg.getIntRangeAlt().getFirst())),
         Math.min(num7 + 15, Math.min(this.ref.getIntRange().getLast(), arg.getIntRangeAlt().getLast()))
      );
      if (!intRange.isEmpty() && this.ref.matchesAlt(num6, intRange.getFirst(), num8)) {
         IntRange intRange2 = new IntRange(Math.max(num6, arg.getIntRange().getFirst()), Math.min(num6 + 15, arg.getIntRange().getLast()));
         IntRange intRange3 = new IntRange(Math.max(num8, arg.getIntRangeNext().getFirst()), Math.min(num8 + 15, arg.getIntRangeNext().getLast()));
         int num9 = intRange2.getFirst();
         int num10 = intRange2.getLast();
         int num11 = num6 + 15;
         if ((num9 <= num11 ? num11 <= num10 : false) && this.ref.matchesNext(num6 + 16, intRange.getFirst(), num8)) {
            num9 = intRange.getFirst();
            num10 = intRange.getLast();
            if (num9 <= num10) {
               while (true) {
                  num11 = intRange3.getFirst();
                  int num12 = intRange3.getLast();
                  if (num11 <= num12) {
                     while (true) {
                        this.apply(num6 + 15, num9, num11);
                        if (num11 == num12) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num9 == num10) {
                     break;
                  }

                  num9++;
               }
            }
         }

         num9 = intRange2.getFirst();
         if ((num6 <= intRange2.getLast() ? num9 <= num6 : false) && this.ref.matchesNext(num6 - 1, intRange.getFirst(), num8)) {
            num9 = intRange.getFirst();
            num10 = intRange.getLast();
            if (num9 <= num10) {
               while (true) {
                  num11 = intRange3.getFirst();
                  int num13 = intRange3.getLast();
                  if (num11 <= num13) {
                     while (true) {
                        this.apply(num6, num9, num11);
                        if (num11 == num13) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num9 == num10) {
                     break;
                  }

                  num9++;
               }
            }
         }

         num9 = intRange3.getFirst();
         num10 = intRange3.getLast();
         num11 = num8 + 15;
         if ((num9 <= num11 ? num11 <= num10 : false) && this.ref.matchesNext(num6, intRange.getFirst(), num8 + 16)) {
            num9 = intRange.getFirst();
            num10 = intRange.getLast();
            if (num9 <= num10) {
               while (true) {
                  num11 = intRange2.getFirst();
                  int num14 = intRange2.getLast();
                  if (num11 <= num14) {
                     while (true) {
                        this.apply(num11, num9, num8 + 15);
                        if (num11 == num14) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num9 == num10) {
                     break;
                  }

                  num9++;
               }
            }
         }

         num9 = intRange3.getFirst();
         if ((num8 <= intRange3.getLast() ? num9 <= num8 : false) && this.ref.matchesNext(num6, intRange.getFirst(), num8 - 1)) {
            num9 = intRange.getFirst();
            num10 = intRange.getLast();
            if (num9 <= num10) {
               while (true) {
                  num11 = intRange2.getFirst();
                  int num15 = intRange2.getLast();
                  if (num11 <= num15) {
                     while (true) {
                        this.apply(num11, num9, num8);
                        if (num11 == num15) {
                           break;
                        }

                        num11++;
                     }
                  }

                  if (num9 == num10) {
                     break;
                  }

                  num9++;
               }
            }
         }
      }
   }

   public final void apply(int i, int j, int k) {
      long longVal = PackedStance.REF.computeLong(i, j, k, SpeedClass.REFAlt);
      boolean flag2 = this.long2DoubleOpenHashMap.containsKey(longVal);
      Stance stance = new Stance(i, j, k);
      boolean flag3 = (
            this.ref.matchesNext(i + 1, j, k) || this.ref.matchesNext(i - 1, j, k) || this.ref.matchesNext(i, j, k + 1) || this.ref.matchesNext(i, j, k - 1)
         )
         && !Intrinsics.areEqual(stance, this.refNext)
         && this.matches(i, j, k)
         && !DiveMovement.REF.matchesSub(this.ref, i, j, k)
         && this.refAlt.matches(this.ref, stance);
      if (flag3 && !flag2) {
         double dVal = this.computeDouble(stance);
         this.long2DoubleOpenHashMap.put(longVal, dVal);
         ((LongOpenHashSet)this.long2ObjectOpenHashMap.computeIfAbsent(ChunkSectionPos.asLong(i >> 4, j >> 4, k >> 4), FrontierIndex::computeLongOpenHashSet))
            .add(longVal);
         this.function2.invoke(stance, true);
      } else if (!flag3 && flag2) {
         this.apply(longVal);
      }
   }

   public final boolean matches(int i, int j, int k) {
      CellClass cellClass = this.ref.computeSub(i, j, k);
      if (cellClass != CellClass.ry && cellClass != CellClass.rA && cellClass != CellClass.rz) {
         CellClass cellClass2 = this.ref.computeSub(i, j + 1, k);
         CellClass cellClass3 = this.ref.computeSub(i, j - 1, k);
         return cellClass2 == CellClass.rz
            || cellClass3 == CellClass.rz
            || this.ref.computeSub(i, j - 2, k) == CellClass.rz
            || cellClass3 == CellClass.rw && !this.matches(cellClass) && !this.matches(cellClass2);
      } else {
         return true;
      }
   }

   public final boolean matches(CellClass arg) {
      return arg == CellClass.rw || arg == CellClass.rx || arg == CellClass.rA;
   }

   public final void apply(long l) {
      this.long2DoubleOpenHashMap.remove(l);
      long longVal = ChunkSectionPos.asLong(PackedStance.REF.computeIntNext(l) >> 4, PackedStance.REF.computeInt(l) >> 4, PackedStance.REF.computeIntAlt(l) >> 4);
      LongOpenHashSet longOpenHashSet = (LongOpenHashSet)this.long2ObjectOpenHashMap.get(longVal);
      if (longOpenHashSet != null) {
         LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
         boolean flag2 = false;
         if (longOpenHashSet2.remove(l) && longOpenHashSet2.isEmpty()) {
            this.long2ObjectOpenHashMap.remove(longVal);
         }
      }

      this.function2.invoke(PackedStance.REF.compute(l), false);
   }

   public final double computeDouble(Stance arg) {
      double dVal = this.computeDouble(
            (double)(this.refNext.getIntExtra() - arg.getIntExtra()), this.refNext.getIntSub() - arg.getIntSub(), this.refNext.getInt() - arg.getInt()
         )
         * this.value;
      return Math.max(this.refAlt.computeDouble(arg, this.refNext), dVal);
   }

   public final double computeDouble(double d, int i, double e) {
      return HorizontalPoint3.computeDouble(d, e) + Math.max(i, 0);
   }

   public static final Unit computeUnit(FrontierIndex arg, long l) {
      arg.apply(l, REFAlt);
      return Unit.INSTANCE;
   }

   public static final LongOpenHashSet computeLongOpenHashSet(long l) {
      return new LongOpenHashSet();
   }

   static {
      IntRange intRange = new IntRange(-1073741824, 1073741823);
      boolean flag2 = false;
      REFAlt = new CellBox(intRange, intRange, intRange);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final CellBox get() {
         return FrontierIndex.REFAlt;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
