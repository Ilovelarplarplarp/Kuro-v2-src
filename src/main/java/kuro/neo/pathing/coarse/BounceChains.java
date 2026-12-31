package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Map.Entry;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.MotionTemplateId;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.launch.ArcSample;
import kuro.neo.pathing.launch.BallisticProfile;
import kuro.neo.pathing.launch.BounceArcProbe;
import kuro.neo.pathing.launch.BounceSolution;
import kuro.neo.pathing.launch.LaunchMode;
import kuro.neo.pathing.launch.Probed;
import kuro.neo.pathing.launch.Probed2;
import kuro.neo.pathing.launch.Sweep;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.TerrainWatch;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BounceChains {
   @NotNull
   public static final BounceChains.Companion REF = new BounceChains.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final StanceMemo refAlt;
   @NotNull
   public final BouncePads refNext;
   public final int count;
   public final boolean flag;
   @NotNull
   public final Long2ObjectOpenHashMap<ArrayList<ChainEdge>> long2ObjectOpenHashMap;
   @NotNull
   public final Long2ObjectOpenHashMap<ArrayList<ChainArrival>> long2ObjectOpenHashMapAlt;
   @NotNull
   public final LongOpenHashSet longOpenHashSet;
   @NotNull
   public final LongOpenHashSet longOpenHashSetAlt;
   public int countAlt;
   public int countNext;
   public int countMain;
   public int countSub;
   public int countExtra;
   public int countCore;
   @NotNull
   public final Long2ObjectOpenHashMap<double[]> long2ObjectOpenHashMapNext;
   @NotNull
   public final TerrainWatch refMain;
   public long longVal;
   @Nullable
   public double[] valueArray;
   @NotNull
   public final int[] countArray;
   @NotNull
   public static final BallisticProfile REFAlt = BallisticProfile.REF.get();
   public static final int COUNT = MotionTemplateId.computeIntAlt(2147483646);
   @NotNull
   public static final List<ChainEdge> LIST = CollectionsKt.emptyList();
   @NotNull
   public static final List<ChainArrival> LISTAlt = CollectionsKt.emptyList();
   @NotNull
   public static final List<Pair<Boolean, Boolean>> LISTNext;
   @Deprecated
   public static final int COUNTAlt = 10;
   @Deprecated
   public static final double VALUE = 0.5;
   @Deprecated
   public static final int COUNTNext = 40;
   @Deprecated
   public static final int COUNTMain = 2;
   @Deprecated
   public static final int COUNTSub = 4;
   @Deprecated
   public static final int COUNTExtra = 8;
   @Deprecated
   public static final long LONGVAL = 720L;
   @Deprecated
   public static final double VALUEAlt = 1.0;
   @NotNull
   public static final double[] VALUEARRAY;
   @Deprecated
   public static final double VALUENext = 1.0E-6;
   @Deprecated
   public static final int COUNTCore = 16;
   @Deprecated
   public static final int COUNTAux = 15;
   @Deprecated
   public static final double VALUEMain = 6.0;
   @Deprecated
   public static final double VALUESub = 0.5;
   public static final double VALUEExtra = Math.cos(Math.toRadians(15.0));
   @Deprecated
   public static final double VALUECore = 0.5;
   @Deprecated
   public static final double VALUEAux = 1.0E-6;
   @NotNull
   public static final double[] VALUEARRAYAlt;
   @NotNull
   public static final double[] VALUEARRAYNext;
   @Deprecated
   public static final double VALUE_8 = 0.5;
   @NotNull
   public static final int[] COUNTARRAY;
   @Deprecated
   public static final double VALUE_9 = 0.3;
   @Deprecated
   public static final double VALUE_10 = 1.0;

   public BounceChains(@NotNull CoarseVoxelView arg, @NotNull StanceMemo arg2, @NotNull BouncePads arg3, int i, boolean bl) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.count = i;
      this.flag = bl;
      this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
      this.long2ObjectOpenHashMapAlt = new Long2ObjectOpenHashMap();
      this.longOpenHashSet = new LongOpenHashSet();
      this.longOpenHashSetAlt = new LongOpenHashSet();
      this.countAlt = Integer.MAX_VALUE;
      this.countNext = Integer.MAX_VALUE;
      this.countMain = Integer.MAX_VALUE;
      this.countSub = Integer.MIN_VALUE;
      this.countExtra = Integer.MIN_VALUE;
      this.countCore = Integer.MIN_VALUE;
      this.long2ObjectOpenHashMapNext = new Long2ObjectOpenHashMap();
      this.refMain = new TerrainWatch(this.ref);
      this.countArray = new int[6];
   }

   public final void update() {
      this.updateAlt();
      this.long2ObjectOpenHashMap.clear();
      this.long2ObjectOpenHashMapAlt.clear();
      this.longOpenHashSet.clear();
      this.longOpenHashSetAlt.clear();
      this.countAlt = Integer.MAX_VALUE;
      this.countNext = Integer.MAX_VALUE;
      this.countMain = Integer.MAX_VALUE;
      this.countSub = Integer.MIN_VALUE;
      this.countExtra = Integer.MIN_VALUE;
      this.countCore = Integer.MIN_VALUE;
   }

   public final void apply(@NotNull List<CellBox> list) {
      Intrinsics.checkNotNullParameter(list, "");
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

      if (flag3) {
         this.updateAlt();
      }

      if (!this.longOpenHashSetAlt.isEmpty() || !this.longOpenHashSet.isEmpty()) {
         if (this.countAlt <= this.countSub) {
            list2 = list;
            flag2 = false;
            if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
               flag3 = false;
            } else {
               Iterator iter2 = list2.iterator();

               while (true) {
                  if (!iter2.hasNext()) {
                     flag3 = false;
                     break;
                  }

                  Object obj2 = iter2.next();
                  CellBox cellBox2 = (CellBox)obj2;
                  boolean flag5 = false;
                  if (cellBox2.matches(
                     this.countAlt - 40 - 1,
                     this.countNext - this.count - 2,
                     this.countMain - 40 - 1,
                     this.countSub + 40 + 1,
                     this.countExtra + this.count + 2,
                     this.countCore + 40 + 1
                  )) {
                     flag3 = true;
                     break;
                  }
               }
            }

            if (!flag3) {
               return;
            }
         }

         this.update();
      }
   }

   @NotNull
   public final List<ChainEdge> computeListAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!this.ref
         .matchesAlt(
            arg.getIntExtra() - 10, arg.getIntSub() - this.count - 1, arg.getInt() - 10, arg.getIntExtra() + 10, arg.getIntSub() - 2 - 1, arg.getInt() + 10
         )) {
         return LIST;
      }

      this.apply(arg);
      ArrayList list2 = (ArrayList)this.long2ObjectOpenHashMap.get(this.computeLong(arg));
      return list2 != null ? list2 : LIST;
   }

   @NotNull
   public final List<ChainArrival> computeList(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      int num = arg.getIntSub() - this.count - 1;
      int num2 = arg.getIntSub() + this.count;
      if (!this.ref.matchesAlt(arg.getIntExtra() - 40, num, arg.getInt() - 40, arg.getIntExtra() + 40, num2, arg.getInt() + 40)) {
         return LISTAlt;
      }

      int num3 = arg.getIntExtra() - 40 >> 4;
      int num4 = arg.getIntExtra() + 40 >> 4;
      if (num3 <= num4) {
         while (true) {
            int num5 = num >> 4;
            int num6 = num2 >> 4;
            if (num5 <= num6) {
               while (true) {
                  int num7 = arg.getInt() - 40 >> 4;
                  int num8 = arg.getInt() + 40 >> 4;
                  if (num7 <= num8) {
                     while (true) {
                        this.apply(num3, num5, num7);
                        if (num7 == num8) {
                           break;
                        }

                        num7++;
                     }
                  }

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

      ArrayList list2 = (ArrayList)this.long2ObjectOpenHashMapAlt.get(this.computeLong(arg));
      return list2 != null ? list2 : LISTAlt;
   }

   @NotNull
   public final CellBox compute(@NotNull CellBox arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.compute(-41, 41, -this.count - 2, this.count + 2, -41, 41);
   }

   public final boolean matches(@NotNull List<CellBox> list, long l) {
      Intrinsics.checkNotNullParameter(list, "");
      if (this.long2ObjectOpenHashMap.isEmpty() && this.long2ObjectOpenHashMapAlt.isEmpty()) {
         return false;
      }

      int num = PackedStance.REF.computeIntNext(l);
      int num2 = PackedStance.REF.computeInt(l);
      int num3 = PackedStance.REF.computeIntAlt(l);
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
            if (cellBox.matches(num - 40 - 1, num2 - this.count - 2, num3 - 40 - 1, num + 40 + 1, num2 + this.count + 2, num3 + 40 + 1)) {
               flag3 = true;
               break;
            }
         }
      }

      return flag3;
   }

   @NotNull
   public final CoarseEdge compute(@NotNull Stance arg, @NotNull ChainEdge arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return new CoarseEdge(
         COUNT,
         arg,
         arg.computeAlt(arg2.getIntNext(), arg2.getIntAlt(), arg2.getInt()),
         MovementId.REF.getTextMain(),
         arg2.getDouble(),
         arg2.getSet(),
         null,
         arg2.get(),
         false,
         null,
         null,
         1856,
         null
      );
   }

   public final void apply(int i, int j, int k) {
      if (this.longOpenHashSetAlt.add(BlockPos.asLong(i, j, k))) {
         long[] longValArr = this.refNext.compute(i, j, k);
         int num = 0;

         for (int num2 = longValArr.length; num < num2; num++) {
            long longVal2 = longValArr[num];
            int num3 = BlockPos.unpackLongX(longVal2);
            int num4 = BlockPos.unpackLongY(longVal2);
            int num5 = BlockPos.unpackLongZ(longVal2);
            int num6 = num3 - 10;
            int num7 = num3 + 10;
            if (num6 <= num7) {
               while (true) {
                  int num8 = num5 - 10;
                  int num9 = num5 + 10;
                  if (num8 <= num9) {
                     while (true) {
                        if (!(Math.hypot(num6 - num3, num8 - num5) > 10.0)) {
                           int num10 = num4 + 1 + 2;
                           int num11 = num4 + 1 + this.count;
                           if (num10 <= num11) {
                              while (true) {
                                 Stance stance = new Stance(num6, num10, num8);
                                 if (this.refAlt.matches(stance)) {
                                    this.apply(stance);
                                 }

                                 if (num10 == num11) {
                                    break;
                                 }

                                 num10++;
                              }
                           }
                        }

                        if (num8 == num9) {
                           break;
                        }

                        num8++;
                     }
                  }

                  if (num6 == num7) {
                     break;
                  }

                  num6++;
               }
            }
         }
      }
   }

   public final void apply(Stance arg) {
      if (this.longOpenHashSet.add(this.computeLong(arg))) {
         this.countAlt = Math.min(this.countAlt, arg.getIntExtra());
         this.countNext = Math.min(this.countNext, arg.getIntSub());
         this.countMain = Math.min(this.countMain, arg.getInt());
         this.countSub = Math.max(this.countSub, arg.getIntExtra());
         this.countExtra = Math.max(this.countExtra, arg.getIntSub());
         this.countCore = Math.max(this.countCore, arg.getInt());
         double dVal = arg.getIntSub() + this.ref.computeDouble(arg.getIntExtra(), arg.getIntSub() - 1, arg.getInt());
         HashSet set = new HashSet();
         HashMap map = new HashMap();
         LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
         int num = arg.getIntExtra() - 40 >> 4;
         int num2 = arg.getIntExtra() + 40 >> 4;
         if (num <= num2) {
            while (true) {
               int num3 = arg.getIntSub() - this.count - 1 >> 4;
               int num4 = arg.getIntSub() - 2 - 1 >> 4;
               if (num3 <= num4) {
                  while (true) {
                     int num5 = arg.getInt() - 40 >> 4;
                     int num6 = arg.getInt() + 40 >> 4;
                     if (num5 <= num6) {
                        while (true) {
                           long[] longValArr = this.refNext.compute(num, num3, num5);
                           int num7 = 0;

                           for (int num8 = longValArr.length; num7 < num8; num7++) {
                              long longVal2 = longValArr[num7];
                              int num9 = BlockPos.unpackLongY(longVal2);
                              int num10 = this.count;
                              int num11 = arg.getIntSub() - num9 - 1;
                              if (2 <= num11 ? num11 <= num10 : false) {
                                 double dVal2 = (double)BlockPos.unpackLongX(longVal2) - arg.getIntExtra();
                                 double dVal3 = (double)BlockPos.unpackLongZ(longVal2) - arg.getInt();
                                 double dVal4 = Math.hypot(dVal2, dVal3);
                                 if (!(dVal4 < 0.5) && !(dVal4 > 40.0)) {
                                    long longVal3 = (long)((Math.atan2(dVal3, dVal2) + Math.PI) / (Math.PI * 2) * 720L);
                                    if (longOpenHashSet2.add(longVal3)) {
                                       this.apply(arg, dVal, dVal2 / dVal4, dVal3 / dVal4, set, map);
                                    }
                                 }
                              }
                           }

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

         for (Entry mapEntry : (Iterable<Entry>)map.entrySet()) {
            Stance stance = (Stance)mapEntry.getKey();
            BounceChains.Bent bent = (BounceChains.Bent)mapEntry.getValue();
            this.apply(
               arg,
               new ChainEdge(
                  stance.getIntExtra() - arg.getIntExtra(),
                  stance.getIntSub() - arg.getIntSub(),
                  stance.getInt() - arg.getInt(),
                  bent.get().getInt(),
                  bent.get(),
                  bent.getFunction0()
               )
            );
         }
      }
   }

   public final void apply(Stance arg, double d, double e, double f, HashSet<BounceChains.Attempt> hashSet, HashMap<Stance, BounceChains.Bent> hashMap) {
      double dVal = d - (arg.getIntSub() - this.count - 1) + 1.0;

      for (Pair pair : LISTNext) {
         boolean flag2 = (Boolean)pair.component1();
         boolean flag3 = (Boolean)pair.component2();

         for (int num = 0; num < 9; num++) {
            boolean flag4 = this.flag && flag2 && ArraysKt.contains(COUNTARRAY, num);
            double dVal2 = REFAlt.computeDoubleMain(flag3) * num / 8;
            HashMap map = hashMap;
            HashSet set = hashSet;
            double dVal3 = dVal;
            double dVal4 = dVal2;
            boolean flag5 = flag3;
            boolean flag6 = flag2;
            double dVal5 = f;
            double dVal6 = e;
            double dVal7 = d;
            Stance stance = arg;
            BounceChains bounceChains = this;
            boolean flag7 = false;
            boolean flag8 = flag4;
            bounceChains.apply(stance, dVal7, dVal6, dVal5, flag6, flag5, dVal4, dVal3, set, flag8 ? map : null);
         }
      }
   }

   public final void apply(
      Stance arg,
      double d,
      double e,
      double f,
      boolean bl,
      boolean bl2,
      double g,
      double h,
      HashSet<BounceChains.Attempt> hashSet,
      HashMap<Stance, BounceChains.Bent> hashMap
   ) {
      double[] dValArr = new double[0];
      int[] numArr = new int[0];
      double dVal = Double.POSITIVE_INFINITY;

      while (true) {
         ArcSample arcSample = this.compute(dValArr, h, bl, bl2, 0.0, dVal);
         if (arcSample == null) {
            return;
         }

         ArcSample arcSample2 = arcSample;
         arcSample = this.compute(dValArr, h, bl, bl2, 1.0, dVal);
         if (arcSample == null) {
            return;
         }

         ArcSample arcSample3 = arcSample;
         if (numArr.length != 0) {
            double dVal2 = this.computeDouble(arg, e, f, d, arcSample2, arcSample3, g, arcSample2.getAlt()[numArr.length - 1]);
            if (dVal2 < dVal) {
               dVal = dVal2;
               arcSample = this.compute(dValArr, h, bl, bl2, 0.0, dVal);
               if (arcSample == null) {
                  return;
               }

               arcSample2 = arcSample;
               arcSample = this.compute(dValArr, h, bl, bl2, 1.0, dVal);
               if (arcSample == null) {
                  return;
               }

               arcSample3 = arcSample;
            }

            if (hashMap != null && numArr.length == 1) {
               this.apply(arg, d, e, f, bl, bl2, g, arcSample2, arcSample3, dValArr[0], numArr[0], hashMap);
            }
         }

         int num = numArr.length == 0 ? 1 : arcSample2.getAlt()[numArr.length - 1] + 1;
         BounceChains.Hit hit = this.compute(arg, d, e, f, arcSample2, arcSample3, g, num);
         if (hit == null) {
            return;
         }

         BounceChains.Hit hit2 = hit;
         if (!hit2.check()) {
            if (numArr.length != 0) {
               this.apply(arg, new Stance(hit2.getIntNext(), hit2.getIntAlt(), hit2.getInt()), numArr, d, dVal, hashSet);
            }

            return;
         }

         int num2 = hit2.getIntAlt() - 1;
         if (numArr.length == 0 && arg.getIntSub() - num2 - 1 < 2) {
            return;
         }

         if (numArr.length == 4) {
            return;
         }

         double dVal3 = d - hit2.getDouble();
         if (dVal3 <= 0.0) {
            return;
         }

         dValArr = ArraysKt.plus(dValArr, dVal3);
         numArr = ArraysKt.plus(numArr, num2);
      }
   }

   public final ArcSample compute(double[] ds, double d, boolean bl, boolean bl2, double e, double f) {
      ArcSample arcSample;
      if (ds.length == 0) {
         BallisticProfile ballisticProfile = REFAlt;
         Iterable items = (Iterable)LaunchMode.getEnumEntries();
         BallisticProfile ballisticProfile2 = ballisticProfile;
         boolean flag2 = false;
         Iterator iter = items.iterator();

         Object obj;
         LaunchMode launchMode;
         do {
            if (!iter.hasNext()) {
               throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }

            obj = iter.next();
            launchMode = (LaunchMode)obj;
            boolean flag3 = false;
         } while (launchMode.checkAlt() != bl2 || launchMode.checkNext() != bl);

         arcSample = BallisticProfile.compute(ballisticProfile2, (LaunchMode)obj, e, -d, false, 64, 0, 0.0, 104, null);
      } else {
         arcSample = BallisticProfile.compute(REFAlt, e, ds, -d, true, bl2, bl, 0, 0, 0.0, f, 448, null);
      }

      return arcSample;
   }

   public final void apply(Stance arg, Stance arg2, int[] is, double d, double e, HashSet<BounceChains.Attempt> hashSet) {
      int num = arg.getIntSub() - is[0] - 1;
      int[] numArr = is;
      int num2 = 0;
      int num3 = 0;
      int num4 = numArr.length;

      boolean flag2;
      while (true) {
         if (num3 >= num4) {
            flag2 = true;
            break;
         }

         int num5 = numArr[num3];
         int num6 = num5;
         boolean flag3 = false;
         if (num6 != is[0]) {
            flag2 = false;
            break;
         }

         num3++;
      }

      boolean flag4 = flag2;
      boolean flag5 = flag4 && num <= 12 && Double.isInfinite(e);
      if (!flag5 || is.length >= 2) {
         if (hashSet.add(new BounceChains.Attempt(arg2, ArraysKt.toList(is)))) {
            num2 = arg2.getIntExtra() - arg.getIntExtra();
            num3 = arg2.getInt() - arg.getInt();
            if (!flag5 || is.length > 2 || num2 != 0 && num3 != 0 && Math.abs(num2) != Math.abs(num3)) {
               Probed2 probed2 = BounceArcProbe.REF
                  .compute(this.ref, arg, num2, num3, num, arg2.getIntSub() - arg.getIntSub(), d, is.length, e, flag4 ? null : is);
               if (probed2 != null) {
                  Probed2 probed22 = probed2;
                  this.apply(
                     arg,
                     new ChainEdge(
                        num2,
                        arg2.getIntSub() - arg.getIntSub(),
                        num3,
                        ((BounceSolution)probed22.getObject()).getInt(),
                        (BounceSolution)probed22.getObject(),
                        probed22.getFunction0()
                     )
                  );
               }
            }
         }
      }
   }

   public final void apply(Stance arg, ChainEdge arg2) {
      Map map = (Map)this.long2ObjectOpenHashMap;
      Long longObj = this.computeLong(arg);
      boolean flag2 = false;
      Object obj = map.get(longObj);
      Object obj2;
      if (obj == null) {
         boolean flag3 = false;
         ArrayList list2 = new ArrayList();
         map.put(longObj, list2);
         obj2 = list2;
      } else {
         obj2 = obj;
      }

      ((Collection)obj2).add(arg2);
      map = (Map)this.long2ObjectOpenHashMapAlt;
      longObj = this.computeLong(arg.computeAlt(arg2.getIntNext(), arg2.getIntAlt(), arg2.getInt()));
      flag2 = false;
      obj = map.get(longObj);
      if (obj == null) {
         boolean flag4 = false;
         ArrayList list3 = new ArrayList();
         map.put(longObj, list3);
         obj2 = list3;
      } else {
         obj2 = obj;
      }

      Collection coll = (Collection)obj2;
      coll.add(new ChainArrival(arg, arg2));
   }

   public final void apply(
      Stance arg,
      double d,
      double e,
      double f,
      boolean bl,
      boolean bl2,
      double g,
      ArcSample arg2,
      ArcSample arg3,
      double h,
      int i,
      HashMap<Stance, BounceChains.Bent> hashMap
   ) {
      if (!Footing.sz.matches(this.ref, arg.getIntExtra(), arg.getIntSub(), arg.getInt())) {
         int num = arg2.getAlt()[0];
         double dVal = this.computeDouble(arg2, arg3, g, num);
         double dVal2 = arg.getIntExtra() + 0.5 + e * dVal;
         double dVal3 = arg.getInt() + 0.5 + f * dVal;
         int num2 = num + 1;

         while (num2 + 1 < arg2.get().length && arg2.get()[num2 + 1] > arg2.get()[num2]) {
            num2++;
         }

         double dVal4 = d + arg2.get()[num2];
         double dVal5 = d - h;
         int num3 = (int)Math.floor(dVal2 - 6.0);
         int num4 = (int)Math.floor(dVal2 + 6.0);
         if (num3 <= num4) {
            while (true) {
               int num5 = (int)Math.floor(dVal3 - 6.0);
               int num6 = (int)Math.floor(dVal3 + 6.0);
               if (num5 <= num6) {
                  while (true) {
                     double dVal6 = num3 + 0.5 - dVal2;
                     double dVal7 = num5 + 0.5 - dVal3;
                     double dVal8 = Math.hypot(dVal6, dVal7);
                     if (!(dVal8 > 6.0) && !(dVal8 < 0.5) && !((dVal6 * e + dVal7 * f) / dVal8 > VALUEExtra)) {
                        int num7 = (int)Math.floor(dVal5 + 0.5) + 1;
                        int num8 = (int)Math.floor(dVal4) + 1;
                        if (num7 <= num8) {
                           while (true) {
                              Double dObj = this.ref.computeDoubleAlt(num3, num7 - 1, num5);
                              if (dObj != null) {
                                 double dVal9 = dObj;
                                 double dVal10 = num7 - 1 + dVal9;
                                 if (!(dVal10 < dVal5 + 0.5) && !(dVal10 > dVal4)) {
                                    int num9 = num2;

                                    while (num9 + 1 < arg2.get().length && d + arg2.get()[num9] > dVal10) {
                                       num9++;
                                    }

                                    if (!(dVal8 > (num9 - num) * 0.3 + 1.0) && !BounceArcProbe.REF.matches(this.ref, num3, num7 - 1, num5)) {
                                       Stance stance = new Stance(num3, num7, num5);
                                       if (this.refAlt.matches(stance)) {
                                          boolean flag2 = false;
                                          Object obj = null;
                                          boolean flag3 = false;
                                          BounceSolution bounceSolution = this.compute(arg, stance, dVal10, d, e, f, bl, bl2, g, arg2, h, i, (LongOpenHashSet)obj);
                                          Probed2 probed2;
                                          if (bounceSolution == null) {
                                             probed2 = null;
                                          } else {
                                             BounceSolution bounceSolution2 = bounceSolution;
                                             probed2 = new Probed2<>(bounceSolution2, new BounceChains$Part(this, arg, stance, dVal10, d, e, f, bl, bl2, g, arg2, h, i));
                                          }

                                          if (probed2 != null) {
                                             Probed2 probed22 = probed2;
                                             Via via = ((BounceSolution)probed22.getObject()).getNext();
                                             if (via != null) {
                                                Via via2 = via;
                                                double dVal11 = arg.getIntExtra() + 0.5 + via2.getDoubleNext();
                                                double dVal12 = arg.getInt() + 0.5 + via2.getDoubleAlt();
                                                double dVal13 = Math.hypot(dVal11 - (Math.floor(dVal11) + 0.5), dVal12 - (Math.floor(dVal12) + 0.5)) + g * 0.5;
                                                BounceChains.Bent bent = (BounceChains.Bent)hashMap.get(stance);
                                                if (dVal13 < (bent != null ? bent.getDouble() : Double.POSITIVE_INFINITY)) {
                                                   hashMap.put(stance, new BounceChains.Bent(dVal13, (BounceSolution)probed22.getObject(), probed22.getFunction0()));
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }

                              if (num7 == num8) {
                                 break;
                              }

                              num7++;
                           }
                        }
                     }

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
      }
   }

   public final BounceSolution compute(
      Stance arg,
      Stance arg2,
      double d,
      double e,
      double f,
      double g,
      boolean bl,
      boolean bl2,
      double h,
      ArcSample arg3,
      double i,
      int j,
      LongOpenHashSet longOpenHashSet
   ) {
      double dVal = arg.getIntExtra() + 0.5 + f * 0.8F;
      double dVal2 = arg.getInt() + 0.5 + g * 0.8F;
      int num = arg3.getAlt()[0];
      double[] dValArr = this.compute(arg2, e, dVal, dVal2, f, g, bl, bl2, h, arg3);
      double dVal3 = dVal + dValArr[2 * num];
      double dVal4 = dVal2 + dValArr[2 * num + 1];
      if (longOpenHashSet != null) {
         longOpenHashSet.add(BlockPos.asLong((int)Math.floor(dVal3), j, (int)Math.floor(dVal4)));
      }

      if (!BounceArcProbe.REF.matches(this.ref, (int)Math.floor(dVal3), j, (int)Math.floor(dVal4))) {
         return null;
      }

      Integer numObj = this.computeInteger(arg2, d, e, dVal, dVal2, arg3, dValArr, longOpenHashSet);
      if (numObj == null) {
         return null;
      }

      int num2 = numObj;
      int num3 = num2 + 2;
      double[] dValArr2 = new double[num3];
      double[] dValArr3 = new double[num3];
      double[] dValArr4 = new double[num3];
      dValArr2[0] = dVal;
      dValArr3[0] = e;
      dValArr4[0] = dVal2;
      int num4 = 0;
      if (num4 <= num2) {
         while (true) {
            dValArr2[num4 + 1] = dVal + dValArr[2 * num4];
            dValArr3[num4 + 1] = num4 == num2 ? d : e + arg3.get()[num4];
            dValArr4[num4 + 1] = dVal2 + dValArr[2 * num4 + 1];
            if (num4 == num2) {
               break;
            }

            num4++;
         }
      }

      if (!Intrinsics.areEqual(Probed.compute(this.ref, dValArr2, dValArr3, dValArr4, num3, longOpenHashSet, 0.0, 64, null), Sweep.Clear.REF)) {
         return null;
      }

      double dVal5 = h <= 0.02 ? 0.02 : 0.0;
      if (h > 0.02) {
         double[] dValArr5 = VALUEARRAYNext;
         int num5 = 0;

         for (int num6 = dValArr5.length; num5 < num6; num5++) {
            double dVal6 = dValArr5[num5];
            Double[] dObjArr = new Double[]{h - dVal6, h + dVal6};
            List list2 = CollectionsKt.listOf(dObjArr);
            boolean flag2 = false;
            boolean flag3;
            if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
               flag3 = true;
            } else {
               Iterator iter = list2.iterator();

               while (true) {
                  if (!iter.hasNext()) {
                     flag3 = true;
                     break;
                  }

                  Object obj = iter.next();
                  double dVal7 = ((Number)obj).doubleValue();
                  boolean flag4 = false;
                  boolean flag5;
                  if (!(dVal7 < 0.0) && !(dVal7 > REFAlt.computeDoubleMain(bl2))) {
                     double[] dValArr6 = this.compute(arg2, e, dVal, dVal2, f, g, bl, bl2, dVal7, arg3);
                     flag5 = BounceArcProbe.REF.matches(this.ref, (int)Math.floor(dVal + dValArr6[2 * num]), j, (int)Math.floor(dVal2 + dValArr6[2 * num + 1]))
                        && this.computeInteger(arg2, d, e, dVal, dVal2, arg3, dValArr6, null) != null;
                  } else {
                     flag5 = false;
                  }

                  if (!flag5) {
                     flag3 = false;
                     break;
                  }
               }
            }

            boolean flag6 = flag3;
            if (!flag6) {
               break;
            }

            dVal5 = dVal6;
         }
      }

      double[] dValArr7 = Arrays.copyOf(arg3.get(), num2 + 1);
      Intrinsics.checkNotNullExpressionValue(dValArr7, "");
      double[] dValArr8 = dValArr7;
      dValArr8[num2] = d - e;
      double[] dValArr9 = new double[num2 + 1];
      double dVal8 = 0.0;
      int num7 = 0;
      if (num7 <= num2) {
         while (true) {
            dVal8 += Math.hypot(dValArr2[num7 + 1] - dValArr2[num7], dValArr4[num7 + 1] - dValArr4[num7]);
            dValArr9[num7] = dVal8;
            if (num7 == num2) {
               break;
            }

            num7++;
         }
      }

      double dVal9 = num2 == 0 ? 0.0 : Math.hypot(dValArr[2 * num2] - dValArr[2 * num2 - 2], dValArr[2 * num2 + 1] - dValArr[2 * num2 - 1]);
      int[] numArr = new int[]{num};
      return new BounceSolution(
         bl2,
         true,
         bl,
         Integer.MAX_VALUE,
         h,
         dVal5,
         0.8F,
         new ArcSample(dValArr8, dValArr9, dVal9, numArr),
         i,
         false,
         new Via(dVal3 - (arg.getIntExtra() + 0.5), dVal4 - (arg.getInt() + 0.5)),
         512,
         null
      );
   }

   public final double[] compute(Stance arg, double d, double e, double f, double g, double h, boolean bl, boolean bl2, double i, ArcSample arg2) {
      return REFAlt.compute(
         i,
         bl2,
         bl,
         arg2.getAlt(),
         arg2.get().length - 1,
         g,
         h,
         arg2.getAlt()[0] + 1,
         arg.getIntExtra() + 0.5 - e,
         arg.getInt() + 0.5 - f,
         REFAlt.computeDouble(bl2, 0.8F),
         REFAlt.computeDouble(0.8F),
         (bl3, g1, h1, i1, j1) -> computeDouble(this, d, e, f, arg2, bl3, g1, h1, i1, j1)
      );
   }

   public final double computeDouble(boolean bl, double d, double e, double f, double g) {
      if (f == 0.0) {
         return 0.0;
      }

      double dVal = 0.3F;
      double dVal2 = (bl ? d : e) + (f > 0.0 ? dVal : -dVal);
      double dVal3 = (bl ? e : d) - dVal;
      double dVal4 = (bl ? e : d) + dVal;
      double dVal5 = g + 1.8F;
      double dVal6 = f;
      int num = (int)Math.floor(Math.min(dVal2, dVal2 + f));
      int num2 = (int)Math.floor(Math.max(dVal2, dVal2 + f));
      if (num <= num2) {
         while (true) {
            int num3 = (int)Math.floor(dVal3 + 1.0E-7);
            int num4 = (int)Math.floor(dVal4 - 1.0E-7);
            if (num3 <= num4) {
               while (true) {
                  int num5 = (int)Math.floor(g + 1.0E-7);
                  int num6 = (int)Math.floor(dVal5 - 1.0E-7);
                  if (num5 <= num6) {
                     while (true) {
                        label154: {
                           int num7 = bl ? num : num3;
                           int num8 = bl ? num3 : num;
                           double[] dValArr;
                           switch (this.ref.computeMain(num7, num5, num8)) {
                              case sc:
                                 break label154;
                              case sd:
                              case sf:
                                 dValArr = VALUEARRAYAlt;
                                 break;
                              case se:
                                 dValArr = this.ref.computeAux(num7, num5, num8);
                                 if (dValArr == null) {
                                    dValArr = VALUEARRAYAlt;
                                 }
                                 break;
                              default:
                                 throw new NoWhenBranchMatchedException();
                           }

                           double[] dValArr2 = dValArr;
                           int num9 = 0;

                           for (int num10 = dValArr2.length / 6; num9 < num10; num9++) {
                              int num11 = 6 * num9;
                              if (!(num5 + dValArr2[num11 + 4] <= g + 1.0E-7) && !(num5 + dValArr2[num11 + 1] >= dVal5 - 1.0E-7)) {
                                 double dVal7 = (bl ? num8 : num7) + dValArr2[num11 + (bl ? 2 : 0)];
                                 double dVal8 = (bl ? num8 : num7) + dValArr2[num11 + (bl ? 5 : 3)];
                                 if (!(dVal8 <= dVal3 + 1.0E-7) && !(dVal7 >= dVal4 - 1.0E-7)) {
                                    double dVal9 = num + dValArr2[num11 + (bl ? 0 : 2)];
                                    double dVal10 = num + dValArr2[num11 + (bl ? 3 : 5)];
                                    if (f > 0.0 && dVal9 >= dVal2 - 1.0E-7) {
                                       dVal6 = Math.min(dVal6, dVal9 - dVal2);
                                    }

                                    if (f < 0.0 && dVal10 <= dVal2 + 1.0E-7) {
                                       dVal6 = Math.max(dVal6, dVal10 - dVal2);
                                    }
                                 }
                              }
                           }
                        }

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

      return dVal6;
   }

   public final Integer computeInteger(Stance arg, double d, double e, double f, double g, ArcSample arg2, double[] ds, LongOpenHashSet longOpenHashSet) {
      double dVal = 0.3F;
      int num = arg2.getAlt()[0] + 1;

      for (int num2 = arg2.get().length; num < num2; num++) {
         double dVal2 = e + arg2.get()[num - 1];
         double dVal3 = e + arg2.get()[num];
         if (!(dVal3 >= dVal2)) {
            double dVal4 = f + ds[2 * num];
            double dVal5 = g + ds[2 * num + 1];
            int num3 = 0;
            int num4 = 0;
            int num5 = 0;
            double dVal6 = Double.NEGATIVE_INFINITY;
            int num6 = (int)Math.floor(dVal4 - dVal + 1.0E-7);
            int num7 = (int)Math.floor(dVal4 + dVal - 1.0E-7);
            if (num6 <= num7) {
               while (true) {
                  int num8 = (int)Math.floor(dVal5 - dVal + 1.0E-7);
                  int num9 = (int)Math.floor(dVal5 + dVal - 1.0E-7);
                  if (num8 <= num9) {
                     while (true) {
                        int num10 = (int)Math.floor(dVal2) + 1;
                        int num11 = (int)Math.floor(dVal3);
                        if (num11 <= num10) {
                           while (true) {
                              if (longOpenHashSet != null) {
                                 longOpenHashSet.add(BlockPos.asLong(num6, num10 - 1, num8));
                              }

                              Double dObj = this.ref.computeDoubleAlt(num6, num10 - 1, num8);
                              if (dObj != null) {
                                 double dVal7 = dObj;
                                 double dVal8 = num10 - 1 + dVal7;
                                 if (!(dVal8 > dVal2) && !(dVal8 < dVal3)) {
                                    if (dVal8 > dVal6) {
                                       dVal6 = dVal8;
                                       num3 = num6;
                                       num4 = num10;
                                       num5 = num8;
                                    }
                                    break;
                                 }
                              }

                              if (num10 == num11) {
                                 break;
                              }

                              num10--;
                           }
                        }

                        if (num8 == num9) {
                           break;
                        }

                        num8++;
                     }
                  }

                  if (num6 == num7) {
                     break;
                  }

                  num6++;
               }
            }

            if (dVal6 != Double.NEGATIVE_INFINITY) {
               boolean flag2 = num4 == arg.getIntSub()
                  && Math.abs(num3 - arg.getIntExtra()) <= 1
                  && Math.abs(num5 - arg.getInt()) <= 1
                  && Math.abs(dVal6 - d) < 1.0E-6;
               Integer numObj = num;
               int num12 = numObj.intValue();
               boolean flag3 = false;
               return flag2 && !BounceArcProbe.REF.matches(this.ref, num3, num4 - 1, num5) && this.refAlt.matches(new Stance(num3, num4, num5))
                  ? numObj
                  : null;
            }
         }
      }

      return null;
   }

   public final BounceChains.Hit compute(Stance arg, double d, double e, double f, ArcSample arg2, ArcSample arg3, double g, int i) {
      int num = Math.max(1, i);

      for (int num2 = arg2.get().length; num < num2; num++) {
         double dVal = d + arg2.get()[num - 1];
         double dVal2 = d + arg2.get()[num];
         if (!(dVal2 >= dVal)) {
            double dVal3 = this.computeDouble(arg2, arg3, g, num);
            int num3 = (int)Math.floor(arg.getIntExtra() + 0.5 + e * dVal3);
            int num4 = (int)Math.floor(arg.getInt() + 0.5 + f * dVal3);
            int num5 = (int)Math.floor(dVal) + 1;
            int num6 = (int)Math.floor(dVal2);
            if (num6 <= num5) {
               while (true) {
                  double dVal4 = this.computeDouble(num3, num5 - 1, num4);
                  if (!Double.isNaN(dVal4)) {
                     double dVal5 = num5 - 1 + dVal4;
                     if (!(dVal5 > dVal) && !(dVal5 < dVal2)) {
                        if (BounceArcProbe.REF.matches(this.ref, num3, num5 - 1, num4)) {
                           return new BounceChains.Hit(num3, num5, num4, true, dVal5);
                        }

                        BounceChains.Hit hit = new BounceChains.Hit(num3, num5, num4, false, dVal5);
                        boolean flag2 = false;
                        return this.refAlt.matches(new Stance(num3, num5, num4)) ? hit : null;
                     }
                  }

                  if (num5 == num6) {
                     break;
                  }

                  num5--;
               }
            }
         }
      }

      return null;
   }

   public final double computeDouble(Stance arg, double d, double e, double f, ArcSample arg2, ArcSample arg3, double g, int i) {
      int num = i + 1;

      for (int num2 = arg2.get().length; num < num2; num++) {
         if (arg2.get()[num] <= arg2.get()[num - 1]) {
            return Double.POSITIVE_INFINITY;
         }

         double dVal = f + arg2.get()[num - 1] + 1.8F;
         double dVal2 = f + arg2.get()[num] + 1.8F;
         double dVal3 = this.computeDouble(arg2, arg3, g, num);
         double[] dValArr = VALUEARRAY;
         int num3 = 0;

         for (int num4 = dValArr.length; num3 < num4; num3++) {
            double dVal4 = dValArr[num3];
            int num5 = (int)Math.floor(arg.getIntExtra() + 0.5 + d * (dVal3 + dVal4));
            int num6 = (int)Math.floor(arg.getInt() + 0.5 + e * (dVal3 + dVal4));
            int num7 = (int)Math.floor(dVal);
            int num8 = (int)Math.floor(dVal2);
            if (num7 <= num8) {
               while (true) {
                  Double dObj = this.computeDoubleAlt(num5, num7, num6);
                  if (dObj != null) {
                     double dVal5 = dObj;
                     if (dVal5 > dVal - 1.0E-6 && dVal5 < dVal2) {
                        return dVal5 - 1.8F - f;
                     }
                  }

                  if (num7 == num8) {
                     break;
                  }

                  num7++;
               }
            }
         }
      }

      return Double.POSITIVE_INFINITY;
   }

   public final double computeDouble(int i, int j, int k) {
      TerrainWatch terrainWatch = this.refMain;
      boolean flag2 = false;
      List list2 = terrainWatch.getList();
      if (list2 == null) {
         boolean flag3 = false;
         this.updateAlt();
      } else {
         for (CellBox cellBox : (Iterable<CellBox>)list2) {
            CellBox cellBox2 = cellBox;
            boolean flag4 = false;
            if (this.matches(cellBox2)) {
               this.updateAlt();
            }
         }
      }

      double[] dValArr = null;
      long longVal2 = 0L;
      label52: {
         int num = j & -16;
         longVal2 = BlockPos.asLong(i, num, k);
         if (this.valueArray != null) {
            double[] dValArr2 = this.valueArray;
            boolean flag5 = false;
            dValArr = this.longVal == longVal2 ? dValArr2 : null;
            if ((this.longVal == longVal2 ? dValArr2 : null) != null) {
               break label52;
            }
         }

         dValArr = (double[])this.long2ObjectOpenHashMapNext.get(longVal2);
         if (dValArr == null) {
            int num2 = 0;
            double[] dValArr3 = new double[16];

            while (num2 < 16) {
               int num3 = num2;
               Double dObj = this.ref.computeDoubleAlt(i, num + num3, k);
               dValArr3[num3] = dObj != null ? dObj : Double.NaN;
               num2++;
            }

            double[] dValArr4 = dValArr3;
            dValArr3 = dValArr4;
            boolean flag6 = false;
            int[] numArr = this.countArray;
            if (this.long2ObjectOpenHashMapNext.isEmpty()) {
               numArr[0] = i;
               numArr[1] = num;
               numArr[2] = k;
               numArr[3] = i;
               numArr[4] = num + 15;
               numArr[5] = k;
            } else {
               numArr[0] = Math.min(numArr[0], i);
               numArr[1] = Math.min(numArr[1], num);
               numArr[2] = Math.min(numArr[2], k);
               numArr[3] = Math.max(numArr[3], i);
               numArr[4] = Math.max(numArr[4], num + 15);
               numArr[5] = Math.max(numArr[5], k);
            }

            this.long2ObjectOpenHashMapNext.put(longVal2, dValArr3);
            dValArr = dValArr4;
         }
      }

      double[] dValArr5 = dValArr;
      this.longVal = longVal2;
      this.valueArray = dValArr5;
      return dValArr5[j & 15];
   }

   public final void updateAlt() {
      this.long2ObjectOpenHashMapNext.clear();
      this.valueArray = null;
   }

   public final boolean matches(CellBox arg) {
      int[] numArr = this.countArray;
      return !this.long2ObjectOpenHashMapNext.isEmpty() && arg.matches(numArr[0], numArr[1], numArr[2], numArr[3], numArr[4], numArr[5]);
   }

   public final Double computeDoubleAlt(int i, int j, int k) {
      return switch (this.ref.computeMain(i, j, k)) {
         case sc -> null;
         case sd, sf -> (double)j;
         case se -> {
            double[] dValArr = this.ref.computeAux(i, j, k);
            if (dValArr != null) {
               double[] dValArr2 = dValArr;
               boolean flag2 = false;
               double dVal = j;
               Iterable items = (Iterable)RangesKt.until(0, dValArr2.length / 6);
               double dVal2 = dVal;
               Iterator iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               int num = ((IntIterator)iter).nextInt();
               boolean flag3 = false;
               double dVal3 = dValArr2[6 * num + 1];

               while (iter.hasNext()) {
                  int num2 = ((IntIterator)iter).nextInt();
                  boolean flag4 = false;
                  double dVal4 = dValArr2[6 * num2 + 1];
                  dVal3 = Math.min(dVal3, dVal4);
               }

               double dVal5 = dVal3;
               yield dVal2 + dVal5;
            } else {
               yield null;
            }
         }
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   public final double computeDouble(ArcSample arg, ArcSample arg2, double d, int i) {
      return 0.8F + arg.getNext()[i] + d * (arg2.getNext()[i] - arg.getNext()[i]);
   }

   public final long computeLong(Stance arg) {
      return BlockPos.asLong(arg.getIntExtra(), arg.getIntSub(), arg.getInt());
   }

   public static final double computeDouble(BounceChains arg, double d, double e, double f, ArcSample arg2, boolean bl, double g, double h, double i, int j) {
      return arg.computeDouble(bl, d + g, e + h, i, f + arg2.get()[j]);
   }

   static {
      Pair[] pairArr = new Pair[]{TuplesKt.to(true, true), TuplesKt.to(true, false), TuplesKt.to(false, true), TuplesKt.to(false, false)};
      LISTNext = CollectionsKt.listOf(pairArr);
      double[] dValArr = new double[]{-0.3F, 0.0, 0.3F};
      VALUEARRAY = dValArr;
      double[] dValArr2 = new double[]{0.0, 0.0, 0.0, 1.0, 1.0, 1.0};
      VALUEARRAYAlt = dValArr2;
      double[] dValArr3 = new double[]{0.005, 0.01, 0.02, 0.04};
      VALUEARRAYNext = dValArr3;
      int[] numArr = new int[]{0, 4, 8};
      COUNTARRAY = numArr;
   }

   public static final class Attempt {
      @NotNull
      public final Stance ref;
      @NotNull
      public final List<Integer> list;

      public Attempt(@NotNull Stance arg, @NotNull List<Integer> list) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         this.ref = arg;
         this.list = list;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      @NotNull
      public final List<Integer> getListAlt() {
         return this.list;
      }

      @NotNull
      public final Stance getAlt() {
         return this.ref;
      }

      @NotNull
      public final List<Integer> getList() {
         return this.list;
      }

      @NotNull
      public final BounceChains.Attempt compute(@NotNull Stance arg, @NotNull List<Integer> list) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         return new BounceChains.Attempt(arg, list);
      }

      public static BounceChains.Attempt compute(BounceChains.Attempt arg, Stance arg2, List list, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((i & 2) != 0) {
            list = arg.list;
         }

         return arg.compute(arg2, list);
      }

      @NotNull
      @Override
      public String toString() {
         return "Attempt(target=" + this.ref + ", levels=" + this.list + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         return num * 31 + this.list.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof BounceChains.Attempt attempt)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.ref, attempt.ref) ? false : Intrinsics.areEqual(this.list, attempt.list);
         }
      }
   }

   public static final class Bent {
      public final double value;
      @NotNull
      public final BounceSolution ref;
      @NotNull
      public final Function0<LongOpenHashSet> function0;

      public Bent(double d, @NotNull BounceSolution arg, @NotNull Function0<? extends LongOpenHashSet> function0) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(function0, "");
         this.value = d;
         this.ref = arg;
         this.function0 = (Function0<LongOpenHashSet>)function0;
      }

      public final double getDouble() {
         return this.value;
      }

      @NotNull
      public final BounceSolution get() {
         return this.ref;
      }

      @NotNull
      public final Function0<LongOpenHashSet> getFunction0() {
         return this.function0;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final BallisticProfile getMain() {
         return BounceChains.REFAlt;
      }

      public final int getInt() {
         return BounceChains.COUNT;
      }

      @NotNull
      public final List<ChainEdge> getListNext() {
         return BounceChains.LIST;
      }

      @NotNull
      public final List<ChainArrival> getList() {
         return BounceChains.LISTAlt;
      }

      @NotNull
      public final List<Pair<Boolean, Boolean>> getListAlt() {
         return BounceChains.LISTNext;
      }

      @NotNull
      public final double[] getNext() {
         return BounceChains.VALUEARRAY;
      }

      public final double getDouble() {
         return BounceChains.VALUEExtra;
      }

      @NotNull
      public final double[] get() {
         return BounceChains.VALUEARRAYAlt;
      }

      @NotNull
      public final double[] getSub() {
         return BounceChains.VALUEARRAYNext;
      }

      @NotNull
      public final int[] getAlt() {
         return BounceChains.COUNTARRAY;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Hit {
      public final int count;
      public final int countAlt;
      public final int countNext;
      public final boolean flag;
      public final double value;

      public Hit(int i, int j, int k, boolean bl, double d) {
         this.count = i;
         this.countAlt = j;
         this.countNext = k;
         this.flag = bl;
         this.value = d;
      }

      public final int getIntNext() {
         return this.count;
      }

      public final int getIntAlt() {
         return this.countAlt;
      }

      public final int getInt() {
         return this.countNext;
      }

      public final boolean check() {
         return this.flag;
      }

      public final double getDouble() {
         return this.value;
      }
   }
}
