package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.AbstractSet;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CoarseMoveRates;
import kuro.neo.pathing.actions.MeasuredMotion;
import kuro.neo.pathing.actions.MotionTemplateId;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.launch.BallisticProfile;
import kuro.neo.pathing.launch.FallReach;
import kuro.neo.pathing.physics.FallLimits;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.ColumnOccupancy;
import kuro.neo.pathing.world.Medium;
import kuro.neo.pathing.world.TerrainWatch;
import net.minecraft.util.math.ChunkSectionPos;
import org.jetbrains.annotations.NotNull;

public final class FallEdges {
   @NotNull
   public static final FallEdges.Companion REF = new FallEdges.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final StanceMemo refAlt;
   @NotNull
   public final FallLimits refNext;
   public final boolean flag;
   public final double value;
   @NotNull
   public final ColumnOccupancy refMain;
   @NotNull
   public final TerrainWatch refSub;
   @NotNull
   public final ColumnCache<FallEdge[]> refExtra;
   @NotNull
   public final ColumnCache<FallArrival[]> refCore;
   public int count;
   public int countAlt;
   @NotNull
   public final Long2ObjectOpenHashMap<long[]> long2ObjectOpenHashMap;
   @NotNull
   public final Long2BooleanOpenHashMap long2BooleanOpenHashMap;
   @NotNull
   public final LongOpenHashSet longOpenHashSet;
   public final boolean flagAlt;
   public static final int COUNT = 4;
   public static final int COUNTAlt = 4096;
   public static final int COUNTNext = 16;
   public static final int COUNTMain = MotionTemplateId.computeIntAlt(Integer.MAX_VALUE);
   public static final double VALUE = 3.0;
   public static final int COUNTSub = 0;
   public static final double VALUEAlt = -1.0;
   public static final int COUNTExtra = 3;
   public static final int COUNTCore = 3;
   public static final int COUNTAux = 2;
   public static final int COUNT_8 = 1;
   public static final double VALUENext = 0.5;
   public static final double VALUEMain = 0.2F;
   public static final double VALUESub = 1.0E-9;
   public static final double VALUEExtra = 0.8F;
   public static final int COUNT_9 = 524288;
   public static final int COUNT_10 = 524288;
   public static final int COUNT_11 = 8;
   public static final int COUNT_12 = 3;
   public static final int COUNT_13 = 64;
   public static final int COUNT_14 = 8;
   @NotNull
   public static final FallEdge[] REFARRAY = new FallEdge[0];
   @NotNull
   public static final FallArrival[] REFARRAYAlt = new FallArrival[0];
   @NotNull
   public static final boolean[] FLAGARRAY;
   @NotNull
   public static final double[] VALUEARRAY;
   public static final double VALUECore = BallisticProfile.REF.get().getDouble_13();
   public static final double VALUEAux = BallisticProfile.REF.get().computeDoubleMain(true);
   public static final double VALUE_8;
   @NotNull
   public static final int[] COUNTARRAY;
   @NotNull
   public static final int[] COUNTARRAYAlt;
   public static final int COUNT_15 = 3;
   @NotNull
   public static final int[] COUNTARRAYNext;
   public static final int COUNT_16 = 8;
   public static final int COUNT_17 = 16;
   public static final int COUNT_18 = 32;
   @NotNull
   public static final int[] COUNTARRAYMain;
   @NotNull
   public static final int[] COUNTARRAYSub;
   @NotNull
   public static final int[] COUNTARRAYExtra;

   public FallEdges(@NotNull CoarseVoxelView arg, @NotNull SimpleMoveLibrary arg2, @NotNull StanceMemo arg3) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      this.ref = arg;
      this.refAlt = arg3;
      this.refNext = arg2.getAlt().get().getMain();
      this.flag = arg2.getAlt().get().checkNext();
      this.value = arg2.getAlt().get().getDoubleSub();
      this.refMain = new ColumnOccupancy(this.ref);
      this.refSub = new TerrainWatch(this.ref);
      this.refExtra = new ColumnCache<>(524288);
      this.refCore = new ColumnCache<>(524288);
      this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
      this.long2BooleanOpenHashMap = new Long2BooleanOpenHashMap();
      this.longOpenHashSet = new LongOpenHashSet();
      this.flagAlt = this.refNext.computeDouble(FallRule.REF.getExtra()) >= 4.0;
   }

   public final void updateNext() {
      this.refMain.check();
      TerrainWatch terrainWatch = this.refSub;
      boolean flag2 = false;
      List list2 = terrainWatch.getList();
      if (list2 == null) {
         boolean flag3 = false;
         this.update();
      } else {
         for (CellBox cellBox : (Iterable<CellBox>)list2) {
            CellBox cellBox2 = cellBox;
            boolean flag4 = false;
            this.apply(cellBox2);
         }
      }
   }

   public final void updateAlt() {
      this.refMain.update();
      this.update();
   }

   public final void apply(CellBox arg) {
      this.refExtra.apply(arg, 18);
      this.refCore.apply(arg, 19);
      int num = arg.getIntRange().getFirst() - 3 >> 4;
      int num2 = arg.getIntRange().getLast() + 3 >> 4;
      if (num <= num2) {
         while (true) {
            int num3 = arg.getIntRangeAlt().getFirst() - 3 >> 4;
            int num4 = arg.getIntRangeAlt().getLast() + 3 >> 4;
            if (num3 <= num4) {
               while (true) {
                  int num5 = arg.getIntRangeNext().getFirst() - 3 >> 4;
                  int num6 = arg.getIntRangeNext().getLast() + 3 >> 4;
                  if (num5 <= num6) {
                     while (true) {
                        this.long2ObjectOpenHashMap.remove(ChunkSectionPos.asLong(num, num3, num5));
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

      this.long2BooleanOpenHashMap.clear();
   }

   public final void update() {
      this.refExtra.update();
      this.refCore.update();
      this.long2ObjectOpenHashMap.clear();
      this.long2BooleanOpenHashMap.clear();
   }

   public final boolean check() {
      return !this.flagAlt && !this.ref.checkAlt();
   }

   @NotNull
   public final FallEdge[] compute(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.check()) {
         return REFARRAY;
      } else {
         this.updateNext();
         boolean flag2 = this.matchesNext(arg);
         if (!flag2 && !this.matchesAlt(arg)) {
            return REFARRAY;
         } else {
            long longVal = this.computeLong(arg);
            FallEdge[] fallEdgeArr = this.refExtra.computeObject(longVal);
            if (fallEdgeArr != null) {
               FallEdge[] fallEdgeArr2 = fallEdgeArr;
               boolean flag3 = false;
               return fallEdgeArr2;
            } else {
               this.count = arg.getIntSub();
               fallEdgeArr = flag2 ? this.computeAlt(arg) : this.computeSub(arg);
               this.refExtra.apply(longVal, fallEdgeArr, this.count - 8, arg.getIntSub() + 3 + 8);
               return fallEdgeArr;
            }
         }
      }
   }

   @NotNull
   public final FallArrival[] computeNext(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.check()) {
         return REFARRAYAlt;
      } else {
         this.updateNext();
         long longVal = this.computeLong(arg);
         FallArrival[] fallArrivalArr = this.refCore.computeObject(longVal);
         if (fallArrivalArr != null) {
            FallArrival[] fallArrivalArr2 = fallArrivalArr;
            boolean flag2 = false;
            return fallArrivalArr2;
         } else {
            this.countAlt = arg.getIntSub();
            fallArrivalArr = this.computeMain(arg);
            this.refCore.apply(longVal, fallArrivalArr, arg.getIntSub() - 8, this.countAlt + 8);
            return fallArrivalArr;
         }
      }
   }

   @NotNull
   public final CellBox compute(@NotNull CellBox arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.updateNext();
      int num = Math.min(4098, this.computeInt(arg) - arg.getIntRangeAlt().getLast());
      return arg.compute(-17, 17, -4, num, -17, 17);
   }

   public final int computeInt(CellBox arg) {
      long longVal = (long)arg.getIntRangeAlt().getLast() + 4096 + 2;
      if (longVal > 1073741823L) {
         return 1073741823;
      }

      int num = arg.getIntRangeAlt().getLast();
      IntRange intRange = arg.getIntRange();
      int num2 = intRange.getFirst();
      int num3 = intRange.getLast();
      if (num2 <= num3) {
         while (true) {
            IntRange intRange2 = arg.getIntRangeNext();
            int num4 = intRange2.getFirst();
            int num5 = intRange2.getLast();
            if (num4 <= num5) {
               while (true) {
                  int num6 = this.refMain.computeIntNext(num2, arg.getIntRangeAlt().getLast(), num4, (int)longVal);
                  if (num6 >= longVal) {
                     return 1073741823;
                  }

                  num = Math.max(num, num6 - 2);
                  if (num4 == num5) {
                     break;
                  }

                  num4++;
               }
            }

            if (num2 == num3) {
               break;
            }

            num2++;
         }
      }

      return num;
   }

   public final boolean matches(@NotNull List<CellBox> list, long l) {
      Intrinsics.checkNotNullParameter(list, "");
      int num = PackedStance.REF.computeIntNext(l);
      int num2 = PackedStance.REF.computeInt(l);
      int num3 = PackedStance.REF.computeIntAlt(l);
      List<CellBox> list2 = list;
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
            CellBox cellBox = (CellBox)obj;
            boolean flag4 = false;
            if (cellBox.matches(num, num2, num3)) {
               flag3 = false;
               break;
            }
         }
      }

      if (flag3) {
         return false;
      }

      if (this.longOpenHashSet.contains(l)) {
         return true;
      }

      if (this.check()) {
         return false;
      }

      this.updateNext();
      Stance stance = new Stance(num, num2, num3);
      return this.matchesNext(stance) || this.matchesAlt(stance);
   }

   @NotNull
   public final CoarseEdge compute(@NotNull Stance arg, @NotNull FallEdge arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Stance stance = arg.computeAlt(arg2.getIntNext(), arg2.getIntAlt(), arg2.getInt());
      return new CoarseEdge(
         COUNTMain, arg, stance, MovementId.REF.getTextSub(), arg2.getDouble(), this.computeSet(arg, stance), null, null, arg2.check(), null, null, 1728, null
      );
   }

   public final Set<kuro.neo.pathing.core.VoxelPos> computeSet(Stance arg, Stance arg2) {
      return (Set<kuro.neo.pathing.core.VoxelPos>)(new FallEdges.VoxelPos(arg2, arg));
   }

   public final boolean matchesAlt(Stance arg) {
      long longVal = ChunkSectionPos.asLong(arg.getIntExtra() >> 4, arg.getIntSub() >> 4, arg.getInt() >> 4);
      long[] longValArr = (long[])this.long2ObjectOpenHashMap.get(longVal);
      if (longValArr == null) {
         long[] longValArr2 = new long[128];
         long[] longValArr3 = longValArr2;
         boolean flag2 = false;
         this.long2ObjectOpenHashMap.put(longVal, longValArr3);
         longValArr = longValArr2;
      }

      long[] longValArr4 = longValArr;
      int num = (arg.getIntSub() & 15) << 8 | (arg.getInt() & 15) << 4 | arg.getIntExtra() & 15;
      int num2 = num >>> 6;
      long longVal2 = 1L << num;
      if ((longValArr4[num2] & longVal2) != 0L) {
         return (longValArr4[64 + num2] & longVal2) != 0L;
      }

      boolean flag3 = this.ref.compute(arg.getIntExtra(), arg.getIntSub(), arg.getInt()) == Medium.tz && this.refAlt.matches(arg) && this.computeInt(arg) != 0;
      longValArr4[num2] |= longVal2;
      if (flag3) {
         longValArr4[64 + num2] = longValArr4[64 + num2] | longVal2;
         this.longOpenHashSet.add(this.computeLong(arg));
      }

      return flag3;
   }

   public final boolean matchesNext(Stance arg) {
      if (this.ref.compute(arg.getIntExtra(), arg.getIntSub(), arg.getInt()) != Medium.tB
         || !DiveMovement.REF.matches(this.ref, arg.getIntExtra(), arg.getIntSub(), arg.getInt())) {
         return false;
      }

      if (!this.refAlt.matches(arg)) {
         return false;
      }

      this.longOpenHashSet.add(this.computeLong(arg));
      return true;
   }

   public final FallEdge[] computeAlt(Stance arg) {
      int num = this.refMain.computeIntAlt(arg.getIntExtra(), arg.getIntSub() - 1, arg.getInt(), arg.getIntSub() - 4096);
      this.count = Math.min(this.count, num == Integer.MIN_VALUE ? arg.getIntSub() - 4096 : num);
      if (num == Integer.MIN_VALUE) {
         return REFARRAY;
      }

      boolean flag2;
      switch (this.ref.compute(arg.getIntExtra(), num, arg.getInt())) {
         case tB:
            flag2 = true;
            break;
         case tC:
            flag2 = false;
            break;
         default:
            return REFARRAY;
      }

      boolean flag3 = flag2;
      Stance stance = new Stance(arg.getIntExtra(), flag3 ? num : num + 1, arg.getInt());
      if (!this.refAlt.matches(stance)) {
         return REFARRAY;
      }

      double dVal = flag3 ? num + 1.0 : stance.getIntSub() + this.ref.computeDouble(arg.getIntExtra(), stance.getIntSub() - 1, arg.getInt());
      double dVal2 = arg.getIntSub() - dVal;
      if (!flag3) {
         if (this.ref.computeNext(arg.getIntExtra(), num, arg.getInt()).checkAux()) {
            return REFARRAY;
         }

         FallRule fallRule = this.ref.computeCore(arg.getIntExtra(), (int)Math.floor(dVal - 0.2F), arg.getInt());
         if (dVal2 > this.refNext.computeDouble(fallRule)) {
            return REFARRAY;
         }
      }

      FallReach.Flight flight = FallReach.REF.compute(false, Math.max(dVal2 - MeasuredMotion.REF.getDouble_10(), 0.0));
      if (flight == null) {
         return REFARRAY;
      }

      FallReach.Flight flight2 = flight;
      double dVal3 = flag3 ? FallReach.REF.computeAlt(flight2.getDoubleAlt(), this.computeInt(arg.getIntExtra(), num, arg.getInt())).getInt() : 0.0;
      return new FallEdge[]{
         new FallEdge(0, stance.getIntSub() - arg.getIntSub(), 0, flight2.getInt() + MeasuredMotion.REF.getDouble_11() + dVal3, true, flag3, false)
      };
   }

   public final FallArrival compute(Stance arg, boolean bl) {
      int num = arg.getIntSub() + 4096;
      int num2 = this.refMain.computeIntNext(arg.getIntExtra(), bl ? arg.getIntSub() : arg.getIntSub() - 1, arg.getInt(), num);
      if (num2 <= num && this.ref.compute(arg.getIntExtra(), num2, arg.getInt()) == Medium.tB) {
         Stance stance = new Stance(arg.getIntExtra(), num2, arg.getInt());
         FallEdge[] fallEdgeArr = this.compute(stance);
         boolean flag2 = false;
         int num3 = 0;
         int num4 = fallEdgeArr.length;

         FallEdge fallEdge;
         while (true) {
            if (num3 >= num4) {
               fallEdge = null;
               break;
            }

            FallEdge fallEdge2 = fallEdgeArr[num3];
            FallEdge fallEdge3 = fallEdge2;
            boolean flag3 = false;
            if (fallEdge3.getIntNext() == 0 && fallEdge3.getInt() == 0 && stance.getIntSub() + fallEdge3.getIntAlt() == arg.getIntSub()) {
               fallEdge = fallEdge2;
               break;
            }

            num3++;
         }

         if (fallEdge == null) {
            return null;
         }

         FallEdge fallEdge4 = fallEdge;
         return new FallArrival(stance, fallEdge4);
      } else {
         return null;
      }
   }

   public final int computeInt(Stance arg) {
      int num = 0;

      for (int num2 = 0; num2 < 8; num2++) {
         int num3 = arg.getIntExtra() + COUNTARRAY[num2];
         int num4 = arg.getInt() + COUNTARRAYAlt[num2];
         boolean flag2 = !this.refMain.matches(num3, arg.getIntSub() - 1, num4)
            && !this.refMain.matches(num3, arg.getIntSub() - 2, num4)
            && this.matchesNext(num3, arg.getIntSub(), num4);
         if ((flag2 || this.matchesAlt(num3, arg.getIntSub(), num4))
            && (
               COUNTARRAY[num2] == 0
                  || COUNTARRAYAlt[num2] == 0
                  || this.matches(arg.getIntExtra() + COUNTARRAY[num2], arg.getIntSub(), arg.getInt())
                     && this.matches(arg.getIntExtra(), arg.getIntSub(), arg.getInt() + COUNTARRAYAlt[num2])
            )) {
            num |= 1 << num2;
         }
      }

      return num;
   }

   public final boolean matchesNext(int i, int j, int k) {
      return !this.refMain.matches(i, j, k) && !this.refMain.matches(i, j + 1, k);
   }

   public final boolean matches(int i, int j, int k) {
      return this.matchesNext(i, j, k) || this.matchesAlt(i, j, k);
   }

   public final boolean matchesAlt(int i, int j, int k) {
      if (!this.flag) {
         return false;
      }

      int num = this.refMain.computeIntAlt(i, j + 1, k, j - 3);
      return num != Integer.MIN_VALUE && num <= j && this.ref.compute(i, num, k) == Medium.tB;
   }

   public final boolean matches(Stance arg) {
      long longVal = ChunkSectionPos.asLong(arg.getIntExtra() >> 4, arg.getIntSub() >> 4, arg.getInt() >> 4);
      if (this.long2BooleanOpenHashMap.containsKey(longVal)) {
         return this.long2BooleanOpenHashMap.get(longVal);
      }

      int num = arg.getIntExtra() >> 4 << 4;
      int num2 = arg.getIntSub() >> 4 << 4;
      int num3 = arg.getInt() >> 4 << 4;
      boolean flag2 = this.ref
         .matchesSub(
            num - 16, Math.max(num2 - 4096, this.ref.getIntRange().getFirst()) - 1, num3 - 16, num + 15 + 16, num2 + 15 - (this.flag ? 0 : 4), num3 + 15 + 16
         );
      this.long2BooleanOpenHashMap.put(longVal, flag2);
      return flag2;
   }

   public final FallEdge[] computeSub(Stance arg) {
      int num = this.computeInt(arg);
      if (!this.flagAlt && !this.matches(arg)) {
         this.count = arg.getIntSub() - 4096;
         return REFARRAY;
      }

      double dVal = arg.getIntSub() + this.ref.computeDouble(arg.getIntExtra(), arg.getIntSub() - 1, arg.getInt());
      Iterable items = (Iterable)(new IntRange(2, 3));
      int num2 = 0;
      boolean flag2;
      if (items instanceof Collection && ((Collection)items).isEmpty()) {
         flag2 = true;
      } else {
         Iterator iter = items.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag2 = true;
               break;
            }

            int num3 = ((IntIterator)iter).nextInt();
            int num4 = num3;
            boolean flag3 = false;
            if (this.refMain.matches(arg.getIntExtra(), arg.getIntSub() + num4, arg.getInt())) {
               flag2 = false;
               break;
            }
         }
      }

      boolean flag4 = flag2;
      items = null;
      num2 = 0;

      for (int num5 = COUNTARRAYMain.length; num2 < num5; num2++) {
         if ((num & 1 << COUNTARRAYExtra[num2]) != 0) {
            FallEdge fallEdge = this.compute(arg, COUNTARRAYMain[num2], COUNTARRAYSub[num2], dVal, flag4);
            if (fallEdge != null) {
               FallEdge fallEdge2 = fallEdge;
               ArrayList<FallEdge> list2 = (ArrayList<FallEdge>)items;
               if (items == null) {
                  ArrayList<FallEdge> list3 = new ArrayList<>();
                  items = list3;
                  list2 = list3;
               }

               list2.add(fallEdge2);
            }
         }
      }

      if (items != null) {
         ArrayList<FallEdge> list4 = (ArrayList<FallEdge>)items;
         FallEdge[] fallEdgeArr = list4.toArray(new FallEdge[0]);
         if (fallEdgeArr != null) {
            return fallEdgeArr;
         }
      }

      return REFARRAY;
   }

   public final FallEdge compute(Stance arg, int i, int j, double d, boolean bl) {
      int num = arg.getIntExtra() + i;
      int num2 = arg.getInt() + j;
      int num3 = this.refMain.computeIntAlt(num, arg.getIntSub() + 1, num2, arg.getIntSub() - 4096);
      this.count = Math.min(this.count, num3 == Integer.MIN_VALUE ? arg.getIntSub() - 4096 : num3);
      if (num3 == Integer.MIN_VALUE) {
         return null;
      }

      boolean flag2;
      switch (this.ref.compute(num, num3, num2)) {
         case tB:
            flag2 = true;
            break;
         case tC:
            flag2 = false;
            break;
         default:
            return null;
      }

      boolean flag3 = flag2;
      Stance stance = new Stance(num, flag3 ? num3 : num3 + 1, num2);
      if (stance.getIntSub() - arg.getIntSub() > -this.computeInt(flag3)) {
         return null;
      }

      if (!flag3 && this.ref.computeNext(num, num3, num2).checkAux()) {
         return null;
      }

      if (!this.refAlt.matches(stance)) {
         return null;
      }

      double dVal = flag3 ? num3 + 1.0 : stance.getIntSub() + this.ref.computeDouble(num, stance.getIntSub() - 1, num2);
      double dVal2 = d - dVal;
      if (dVal2 < (flag3 && this.flag ? -1.0 : 3.0)) {
         return null;
      }

      double dVal3 = Math.hypot(i, j);
      double dVal4 = i / dVal3;
      double dVal5 = j / dVal3;
      double dVal6 = Double.NEGATIVE_INFINITY;
      double dVal7 = Double.POSITIVE_INFINITY;

      for (int num4 = 0; num4 < 2; num4++) {
         double dVal8 = num4 == 0 ? dVal4 : dVal5;
         double dVal9 = num4 == 0 ? i : j;
         double dVal10 = dVal9 - 0.8F;
         double dVal11 = dVal9 + 0.8F;
         if (Math.abs(dVal8) < 1.0E-9) {
            if (dVal10 > 0.0 || dVal11 < 0.0) {
               return null;
            }
         } else {
            dVal6 = Math.max(dVal6, Math.min(dVal10 / dVal8, dVal11 / dVal8));
            dVal7 = Math.min(dVal7, Math.max(dVal10 / dVal8, dVal11 / dVal8));
         }
      }

      if (dVal7 <= dVal6) {
         return null;
      }

      int num5 = flag3 ? this.computeInt(num, num3, num2) : 0;
      FallRule fallRule = flag3 ? FallRule.REF.getSub() : this.ref.computeCore(num, (int)Math.floor(dVal - 0.2F), num2);
      if (!flag3 && !this.matches(fallRule)) {
         return null;
      }

      boolean[] flagArr = FLAGARRAY;
      int num6 = 0;

      for (int num7 = flagArr.length; num6 < num7; num6++) {
         boolean flag4 = flagArr[num6];
         if (!flag4 || bl) {
            FallReach.Flight flight = FallReach.REF.compute(flag4, dVal2);
            if (flight != null) {
               FallReach.Flight flight2 = flight;
               if (!(dVal7 <= flight2.getDouble())
                  && !(dVal6 > flight2.computeDouble(VALUEAux))
                  && (flag3 || !(dVal2 + (flag4 ? VALUECore : 0.0) > this.refNext.computeDouble(fallRule)))
                  && this.matches(arg, dVal4, dVal5, flight2.getDouble(), d + (flag4 ? VALUECore : 0.0), num, num2, dVal)) {
                  double dVal12 = flag3 ? FallReach.REF.computeAlt(flight2.getDoubleAlt(), num5).getInt() : 0.0;
                  double dVal13 = Math.max(flight2.getInt() + 1, dVal6 / CoarseMoveRates.REF.getDoubleNext()) + dVal12 + (flag4 ? this.value : 0.0);
                  boolean flag5 = dVal6 <= flight2.computeDouble(VALUE_8);
                  if (flag5 || this.matches(arg, dVal4, dVal5)) {
                     return new FallEdge(i, stance.getIntSub() - arg.getIntSub(), j, dVal13, flag5, flag3, flag4);
                  }
               }
            }
         }
      }

      return null;
   }

   public final boolean matches(Stance arg, double d, double e) {
      int num = (int)Math.floor(arg.getIntExtra() + 0.5 - d);
      int num2 = (int)Math.floor(arg.getInt() + 0.5 - e);
      Iterable items = (Iterable)(new IntRange(-1, 1));
      boolean flag2 = false;
      boolean flag3;
      if (items instanceof Collection && ((Collection)items).isEmpty()) {
         flag3 = false;
      } else {
         Iterator iter = items.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag3 = false;
               break;
            }

            int num3 = ((IntIterator)iter).nextInt();
            int num4 = num3;
            boolean flag4 = false;
            if (this.refAlt.matches(new Stance(num, arg.getIntSub() + num4, num2))) {
               flag3 = true;
               break;
            }
         }
      }

      return flag3;
   }

   public final int computeInt(int i, int j, int k) {
      int num = 0;

      while (num < 5 && this.ref.compute(i, j - num, k) == Medium.tB) {
         num++;
      }

      return num;
   }

   public final boolean matches(Stance arg, double d, double e, double f, double g, int i, int j, double h) {
      double dVal = arg.getIntExtra() + 0.5 + d * f;
      double dVal2 = arg.getInt() + 0.5 + e * f;
      double dVal3 = i + 0.5;
      double dVal4 = j + 0.5;
      double dVal5 = h + 1.0;
      double dVal6 = Math.max(Math.hypot(dVal3 - dVal, dVal4 - dVal2), Math.abs(g - dVal5));
      int num = Math.max(1, (int)Math.ceil(dVal6 / 0.5));
      int num2 = (int)Math.floor(dVal);
      int num3 = (int)Math.floor(dVal2);
      int num4 = 1;
      if (num4 <= num) {
         while (true) {
            double dVal7 = (double)num4 / num;
            int num5 = (int)Math.floor(dVal + (dVal3 - dVal) * dVal7);
            int num6 = (int)Math.floor(dVal2 + (dVal4 - dVal2) * dVal7);
            double dVal8 = g + (dVal5 - g) * dVal7;
            double[] dValArr = VALUEARRAY;
            int num7 = 0;

            for (int num8 = dValArr.length; num7 < num8; num7++) {
               double dVal9 = dValArr[num7];
               int num9 = (int)Math.floor(dVal8 + dVal9);
               if (this.refMain.matches(num5, num9, num6)) {
                  return false;
               }

               if (num5 != num2 && num6 != num3 && this.refMain.matches(num5, num9, num3) && this.refMain.matches(num2, num9, num6)) {
                  return false;
               }
            }

            num2 = num5;
            num3 = num6;
            if (num4 == num) {
               break;
            }

            num4++;
         }
      }

      return true;
   }

   public final boolean matchesMain(Stance arg) {
      if (this.refAlt.matches(arg)) {
         if (switch (this.ref.compute(arg.getIntExtra(), arg.getIntSub(), arg.getInt())) {
            case tB -> true;
            default -> false;
            case tz -> {
               int num = (int)Math.floor(arg.getIntSub() + this.ref.computeDouble(arg.getIntExtra(), arg.getIntSub() - 1, arg.getInt()) - 0.2F);
               yield this.matches(this.ref.computeCore(arg.getIntExtra(), num, arg.getInt()));
            }
         }) {
            return true;
         }
      }

      return false;
   }

   public final boolean matches(FallRule arg) {
      return this.flagAlt || this.refNext.computeDouble(arg) >= 4.0;
   }

   public final int computeInt(boolean bl) {
      return bl && this.flag ? 0 : 4;
   }

   public final FallArrival[] computeMain(Stance arg) {
      if (!this.matchesMain(arg)) {
         return REFARRAYAlt;
      }

      boolean flag2 = this.ref.compute(arg.getIntExtra(), arg.getIntSub(), arg.getInt()) == Medium.tB;
      FallArrival fallArrival = this.compute(arg, flag2);
      int num = flag2 ? arg.getIntSub() + 1 : arg.getIntSub();
      int num2 = this.refMain.computeIntNext(arg.getIntExtra(), num - 1, arg.getInt(), arg.getIntSub() + 4096 + 1);
      int num3 = Math.min(num2 - 2, Math.min(arg.getIntSub() + 4096, this.ref.getIntRange().getLast()));
      this.countAlt = Math.max(Math.min(num2, arg.getIntSub() + 4096 + 1), num3 + 3);
      int num4 = arg.getIntSub() + this.computeInt(flag2);
      if (num3 < num4) {
         FallArrival[] fallArrivalArr;
         if (fallArrival == null) {
            fallArrivalArr = REFARRAYAlt;
         } else {
            FallArrival[] fallArrivalArr2 = new FallArrival[]{fallArrival};
            fallArrivalArr = fallArrivalArr2;
         }

         return fallArrivalArr;
      } else {
         Collection coll = null;
         ArrayList list2;
         if (fallArrival != null) {
            FallArrival fallArrival2 = fallArrival;
            boolean flag3 = false;
            FallArrival[] fallArrivalArr3 = new FallArrival[]{fallArrival2};
            list2 = CollectionsKt.arrayListOf(fallArrivalArr3);
         } else {
            list2 = null;
         }

         coll = list2;
         int num5 = 0;

         for (int num6 = COUNTARRAYMain.length; num5 < num6; num5++) {
            int num7 = COUNTARRAYMain[num5];
            int num8 = COUNTARRAYSub[num5];
            int num9 = arg.getIntExtra() - num7;
            int num10 = arg.getInt() - num8;
            int num11 = num4 - 2;
            if (this.refMain.computeInt(num9, num10) >= num11) {
               int num12 = num3 + 1;

               while (true) {
                  int num13 = this.refMain.computeIntAlt(num9, num12, num10, num11);
                  if (num13 == Integer.MIN_VALUE || num13 < num11) {
                     break;
                  }

                  int num14 = num13 + 1;
                  int num15 = num13 + (this.ref.computeNext(num9, num13, num10).checkCore() ? 2 : 1);
                  if (num14 <= num15) {
                     while (true) {
                        if (num4 <= num14 ? num14 <= num3 : false) {
                           Stance stance = new Stance(num9, num14, num10);
                           FallEdge[] fallEdgeArr = this.compute(stance);
                           int num16 = 0;

                           for (int num17 = fallEdgeArr.length; num16 < num17; num16++) {
                              FallEdge fallEdge = fallEdgeArr[num16];
                              if (fallEdge.getIntNext() == num7 && fallEdge.getInt() == num8 && num14 + fallEdge.getIntAlt() == arg.getIntSub()) {
                                 ArrayList list3 = (ArrayList)coll;
                                 if (coll == null) {
                                    list3 = new ArrayList();
                                    coll = list3;
                                 }

                                 list3.add(new FallArrival(stance, fallEdge));
                              }
                           }
                        }

                        if (num14 == num15) {
                           break;
                        }

                        num14++;
                     }
                  }

                  num14 = this.refMain.computeInt(num9, num13, num10, num11);
                  if (num14 == Integer.MIN_VALUE || num14 >= num12) {
                     break;
                  }

                  num12 = num14;
               }
            }
         }

         if (coll != null) {
            Collection coll2 = coll;
            boolean flag4 = false;
            Collection coll3 = coll2;
            FallArrival[] fallArrivalArr4 = (FallArrival[])coll3.toArray(new FallArrival[0]);
            if (fallArrivalArr4 != null) {
               return fallArrivalArr4;
            }
         }

         return REFARRAYAlt;
      }
   }

   public final long computeLong(Stance arg) {
      return PackedStance.REF.computeLong(arg, SpeedClass.REFAlt);
   }

   public static final Comparable computeComparable(Pair pair) {
      Intrinsics.checkNotNullParameter(pair, "");
      return Math.hypot(((Number)pair.getFirst()).intValue(), ((Number)pair.getSecond()).intValue());
   }

   public static final Comparable computeComparableAlt(Pair pair) {
      Intrinsics.checkNotNullParameter(pair, "");
      return (Comparable)pair.getFirst();
   }

   public static final Comparable computeComparableNext(Pair pair) {
      Intrinsics.checkNotNullParameter(pair, "");
      return (Comparable)pair.getSecond();
   }

   static {
      boolean[] flagArr = new boolean[]{false, true};
      FLAGARRAY = flagArr;
      double[] dValArr = new double[]{0.0, 0.9, 1.75};
      VALUEARRAY = dValArr;
      BallisticProfile ballisticProfile = BallisticProfile.REF.get();
      int num = 0;
      VALUE_8 = ballisticProfile.computeDouble(0.0, ballisticProfile.computeInt(0.0, 0.7, true, 24), true);
      int[] var0_int = new int[]{1, 1, 0, -1, -1, -1, 0, 1};
      COUNTARRAY = var0_int;
      var0_int = new int[]{0, 1, 1, 1, 0, -1, -1, -1};
      COUNTARRAYAlt = var0_int;
      var0_int = new int[]{4, 5, 6, 7, 8, 10, 12, 14, 16};
      COUNTARRAYNext = var0_int;
      LinkedHashSet set = new LinkedHashSet();

      for (int num2 = -3; num2 < 4; num2++) {
         for (int num3 = -3; num3 < 4; num3++) {
            if (num2 != 0 || num3 != 0) {
               set.add(TuplesKt.to(num2, num3));
            }
         }
      }

      int[] numArr = COUNTARRAYNext;
      num = 0;

      for (int num4 = numArr.length; num < num4; num++) {
         int num5 = numArr[num];
         int num6 = num5 <= 8 ? 16 : 32;

         for (int num7 = 0; num7 < num6; num7++) {
            double dVal = (Math.PI * 2) * num7 / num6;
            set.add(TuplesKt.to(MathKt.roundToInt(num5 * Math.cos(dVal)), MathKt.roundToInt(num5 * Math.sin(dVal))));
         }
      }

      Iterable items = set;
      Function1[] fnArr = new Function1[]{item -> computeComparable((Pair)item), item -> computeComparableAlt((Pair)item), item -> computeComparableNext((Pair)item)};
      List list2 = CollectionsKt.sortedWith(items, ComparisonsKt.compareBy(fnArr));
      num = 0;
      int num8 = list2.size();
      int[] numArr2 = new int[num8];

      while (num < num8) {
         int num9 = num;
         numArr2[num9] = ((Number)((Pair)list2.get(num9)).getFirst()).intValue();
         num++;
      }

      COUNTARRAYMain = numArr2;
      num = 0;
      num8 = list2.size();
      numArr2 = new int[num8];

      while (num < num8) {
         int num10 = num;
         numArr2[num10] = ((Number)((Pair)list2.get(num10)).getSecond()).intValue();
         num++;
      }

      COUNTARRAYSub = numArr2;
      num = 0;
      num8 = list2.size();
      numArr2 = new int[num8];

      while (num < num8) {
         int num11 = num;
         double dVal2 = Math.atan2(((Number)((Pair)list2.get(num11)).getSecond()).intValue(), ((Number)((Pair)list2.get(num11)).getFirst()).intValue());
         numArr2[num11] = Math.floorMod(MathKt.roundToInt(dVal2 / (Math.PI / 4)), 8);
         num++;
      }

      COUNTARRAYExtra = numArr2;
   }

   public static final class Companion {
      public Companion() {
      }

      public final int getInt() {
         return FallEdges.COUNTMain;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class VoxelPos extends AbstractSet<kuro.neo.pathing.core.VoxelPos> {
      public final Lazy lazy;

      public VoxelPos(Stance arg, Stance arg2) {
         this.lazy = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> computeSet(arg, arg2));
      }

      public final Set<kuro.neo.pathing.core.VoxelPos> getSet() {
         Lazy lazy2 = this.lazy;
         return (Set<kuro.neo.pathing.core.VoxelPos>)lazy2.getValue();
      }

      public int getSize() {
         return this.getSet().size();
      }

      public Iterator<kuro.neo.pathing.core.VoxelPos> iterator() {
         return this.getSet().iterator();
      }

      public boolean matches(kuro.neo.pathing.core.VoxelPos arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return this.getSet().contains(arg);
      }

      public static final Set computeSet(Stance arg, Stance arg2) {
         Set set = SetsKt.createSetBuilder();
         Set set2 = set;
         boolean flag2 = false;
         int num = arg.getIntSub() - 2;
         int num2 = arg2.getIntSub() + 3;
         if (num <= num2) {
            while (true) {
               set2.add(new kuro.neo.pathing.core.VoxelPos(arg.getIntExtra(), num, arg.getInt()));
               if (num == num2) {
                  break;
               }

               num++;
            }
         }

         num = arg2.getIntSub() - 2;
         num2 = arg2.getIntSub() + 3;
         if (num <= num2) {
            while (true) {
               set2.add(new kuro.neo.pathing.core.VoxelPos(arg2.getIntExtra(), num, arg2.getInt()));
               if (num == num2) {
                  break;
               }

               num++;
            }
         }

         num = arg.getIntExtra() - arg2.getIntExtra();
         num2 = arg.getInt() - arg2.getInt();
         int num3 = Math.max(Math.abs(num), Math.abs(num2));

         for (int num4 = 1; num4 < num3; num4++) {
            int num5 = arg2.getIntExtra() + MathKt.roundToInt((double)num * num4 / num3);
            int num6 = arg2.getInt() + MathKt.roundToInt((double)num2 * num4 / num3);
            int num7 = arg.getIntSub();
            int num8 = arg2.getIntSub() + 1;
            if (num7 <= num8) {
               while (true) {
                  set2.add(new kuro.neo.pathing.core.VoxelPos(num5, num7, num6));
                  if (num7 == num8) {
                     break;
                  }

                  num7++;
               }
            }
         }

         return SetsKt.build(set);
      }

      public final boolean contains(Object object) {
         return !(object instanceof kuro.neo.pathing.core.VoxelPos) ? false : this.matches((kuro.neo.pathing.core.VoxelPos)object);
      }
   }
}
