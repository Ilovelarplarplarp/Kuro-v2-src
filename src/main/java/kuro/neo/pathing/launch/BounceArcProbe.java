package kuro.neo.pathing.launch;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Footing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BounceArcProbe {
   @NotNull
   public static final BounceArcProbe REF = new BounceArcProbe();
   @NotNull
   public static final List<Pair<Boolean, Boolean>> LIST;
   @NotNull
   public static final List<Double> LISTAlt;
   @NotNull
   public static final int[] COUNTARRAY;
   @NotNull
   public static final List<BounceArcProbe.LaunchCombo> LISTNext;
   public static final double VALUE = 1.0E-4;
   public static final double VALUEAlt = 0.2;
   public static final double VALUENext = 3.5;
   public static final int COUNT = 3;
   public static final double VALUEMain = 1.0E-9;
   public static final double VALUESub = 1.0;
   public static final double VALUEExtra = 0.0625;
   public static final double VALUECore = 1.0E-6;
   public static final double VALUEAux = 0.5;

   @Nullable
   public final Probed2<BounceSolution> compute(
      @NotNull CoarseVoxelView arg, @NotNull Stance arg2, int i, int j, int k, int l, double d, int m, double e, @Nullable int[] is
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      double dVal = Math.hypot(i, j);
      if (dVal <= 0.0) {
         return null;
      }

      boolean flag2 = false;
      Object obj = null;
      boolean flag3 = false;
      BounceSolution bounceSolution = new BounceArcProbe.BounceLine(arg, arg2, i, j, dVal, k, l, d, is != null ? is.length : m, e, (LongOpenHashSet)obj, is).get();
      Probed2 probed2;
      if (bounceSolution == null) {
         probed2 = null;
      } else {
         BounceSolution bounceSolution2 = bounceSolution;
         probed2 = new Probed2<>(bounceSolution2, new BounceArcProbe$Part(arg, arg2, i, j, dVal, k, l, d, is, m, e));
      }

      return probed2;
   }

   public static Probed2 compute(
      BounceArcProbe arg, CoarseVoxelView arg2, Stance arg3, int i, int j, int k, int l, double d, int m, double e, int[] is, int n, Object object
   ) {
      if ((n & 128) != 0) {
         m = 1;
      }

      if ((n & 256) != 0) {
         e = Double.POSITIVE_INFINITY;
      }

      if ((n & 512) != 0) {
         is = null;
      }

      return arg.compute(arg2, arg3, i, j, k, l, d, m, e, is);
   }

   @NotNull
   public final List<Pair<Integer, Integer>> computeList(int i, int j) {
      double dVal = Math.hypot(i, j);
      if (dVal <= 0.0) {
         return CollectionsKt.emptyList();
      }

      ArrayList list = new ArrayList();

      for (double dVal2 = 1.0; dVal2 < dVal + 0.5; dVal2++) {
         list.add(TuplesKt.to((int)Math.floor(0.5 + i / dVal * dVal2), (int)Math.floor(0.5 + j / dVal * dVal2)));
      }

      return list;
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseVoxel coarseVoxel = arg.computeNext(i, j, k);
      if (coarseVoxel.checkAux()) {
         return true;
      }

      Double dObj = coarseVoxel.getDoubleCore();
      return dObj != null && dObj <= 0.2 && arg.computeNext(i, j - 1, k).checkAux();
   }

   public final List<Double> computeList(double d) {
      Collection coll = CollectionsKt.listOf(d);
      Iterable items = LISTAlt;
      Collection coll2 = coll;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         double dVal = ((Number)obj).doubleValue();
         boolean flag4 = false;
         if (dVal < d) {
            list.add(obj);
         }
      }

      return CollectionsKt.plus(coll2, list);
   }

   static {
      Pair[] pairArr = new Pair[]{TuplesKt.to(true, false), TuplesKt.to(false, false), TuplesKt.to(true, true), TuplesKt.to(false, true)};
      LIST = CollectionsKt.listOf(pairArr);
      Double[] dObjArr = new Double[]{0.4, 0.0};
      LISTAlt = CollectionsKt.listOf(dObjArr);
      int[] numArr = new int[]{20, 16, 12, 8, 5, 3, 2};
      COUNTARRAY = numArr;
      List list = CollectionsKt.createListBuilder();
      List list2 = list;
      boolean flag2 = false;
      Boolean[] flagObjArr = new Boolean[]{true, false};

      for (boolean flag3 : CollectionsKt.listOf(flagObjArr)) {
         list2.add(new BounceArcProbe.LaunchCombo(flag3, true, true, 0, 8, null));
         list2.add(new BounceArcProbe.LaunchCombo(flag3, false, true, 0, 8, null));
         int[] numArr2 = COUNTARRAY;
         int num = 0;

         for (int num2 = numArr2.length; num < num2; num++) {
            int num3 = numArr2[num];
            list2.add(new BounceArcProbe.LaunchCombo(flag3, true, true, num3));
            list2.add(new BounceArcProbe.LaunchCombo(flag3, false, true, num3));
         }

         list2.add(new BounceArcProbe.LaunchCombo(flag3, false, false, 0, 8, null));
      }

      LISTNext = CollectionsKt.build(list);
   }

   public static final class BounceLine {
      @NotNull
      public final CoarseVoxelView ref;
      @NotNull
      public final Stance refAlt;
      public final int count;
      public final int countAlt;
      public final double value;
      public final int countNext;
      public final int countMain;
      public final double valueAlt;
      public final int countSub;
      public final double valueNext;
      @Nullable
      public final LongOpenHashSet longOpenHashSet;
      @Nullable
      public final int[] countArray;
      public final double valueMain;
      public final double valueSub;
      public final int countExtra;
      public final double valueExtra;

      public BounceLine(
         @NotNull CoarseVoxelView arg,
         @NotNull Stance arg2,
         int i,
         int j,
         double d,
         int k,
         int l,
         double e,
         int m,
         double f,
         @Nullable LongOpenHashSet longOpenHashSet,
         @Nullable int[] is
      ) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.ref = arg;
         this.refAlt = arg2;
         this.count = i;
         this.countAlt = j;
         this.value = d;
         this.countNext = k;
         this.countMain = l;
         this.valueAlt = e;
         this.countSub = m;
         this.valueNext = f;
         this.longOpenHashSet = longOpenHashSet;
         this.countArray = is;
         this.valueMain = this.count / this.value;
         this.valueSub = this.countAlt / this.value;
         this.countExtra = this.refAlt.getIntSub() - this.countNext - 1;
         this.valueExtra = this.valueAlt - this.refAlt.getIntSub();
      }

      public BounceLine(
         CoarseVoxelView arg,
         Stance arg2,
         int i,
         int j,
         double d,
         int k,
         int l,
         double e,
         int m,
         double f,
         LongOpenHashSet longOpenHashSet,
         int[] is,
         int n,
         DefaultConstructorMarker defaultConstructorMarker
      ) {
         this(arg, arg2, i, j, d, k, l, e, m, f, longOpenHashSet, ((n & 2048) != 0 ? null : is));
      }

      public final int computeIntAlt(double d) {
         return (int)Math.floor(this.refAlt.getIntExtra() + 0.5 + this.valueMain * d);
      }

      public final int computeInt(double d) {
         return (int)Math.floor(this.refAlt.getInt() + 0.5 + this.valueSub * d);
      }

      @Nullable
      public final BounceSolution get() {
         int[] numArr = this.countArray;
         if (numArr != null) {
            int[] numArr2 = numArr;
            boolean flag2 = false;
            return this.compute(numArr2);
         }

         if (!matches(this, 0, 1, null)) {
            return null;
         }

         if (this.longOpenHashSet != null) {
            this.longOpenHashSet
               .add(BlockPos.asLong(this.refAlt.getIntExtra() + this.count, this.refAlt.getIntSub() + this.countMain - 1, this.refAlt.getInt() + this.countAlt));
         }

         double dVal = this.ref
            .computeDouble(this.refAlt.getIntExtra() + this.count, this.refAlt.getIntSub() + this.countMain - 1, this.refAlt.getInt() + this.countAlt);
         double dVal2 = this.countMain + dVal - this.valueExtra;
         double dVal3 = this.getDoubleAlt();
         double dVal4 = this.getDouble();
         ArcSweep arcSweep = new ArcSweep(this.ref, this.refAlt, this.count, this.countAlt, this.longOpenHashSet);
         double dVal5 = computeDouble(this, 0, 1, null);
         Iterator iter = BounceArcProbe.REF.computeList(dVal4).iterator();

         while (iter.hasNext()) {
            double dVal6 = ((Number)iter.next()).doubleValue();

            for (Pair pair : BounceArcProbe.LIST) {
               boolean flag3 = (Boolean)pair.component1();
               boolean flag4 = (Boolean)pair.component2();
               BounceArcProbe.BounceLine bounceLine = this;
               double dVal7 = dVal5;
               boolean flag5 = false;
               double dVal8 = 0.0;
               dVal8 = dVal7;
               byte byteVal = 3;
               int num = 0;

               BounceSolution bounceSolution;
               while (true) {
                  if (num >= byteVal) {
                     bounceSolution = null;
                     break;
                  }

                  boolean flag6 = false;
                  double dVal9 = bounceLine.countNext + bounceLine.valueExtra - dVal8;
                  boolean flag7 = false;
                  bounceSolution = BounceSolver.compute(
                     BounceSolver.REF,
                     this.value,
                     flag3,
                     flag4,
                     dVal9,
                     dVal2,
                     (item0, item1) -> computeDouble(this, (Integer)item0, (Integer)item1),
                     dVal3,
                     dVal6,
                     this.countSub,
                     this.valueNext,
                     null,
                     1024,
                     null
                  );
                  if (bounceSolution == null) {
                     bounceSolution = null;
                     break;
                  }

                  BounceSolution bounceSolution2 = bounceSolution;
                  double dVal10 = computeDoubleAlt(bounceLine, bounceSolution2.getDouble() + bounceSolution2.getDoubleSub(), 0, 2, null);
                  if (Math.abs(dVal10 - dVal8) < 1.0E-9) {
                     List list = bounceSolution2.getList();
                     boolean flag8 = false;
                     boolean flag9;
                     if (list instanceof Collection && ((Collection)list).isEmpty()) {
                        flag9 = true;
                     } else {
                        label172: {
                           for (Object obj : list) {
                              double dVal11 = ((Number)obj).doubleValue();
                              boolean flag10 = false;
                              if (!(Math.abs(computeDoubleAlt(bounceLine, bounceSolution2.getDouble() + dVal11, 0, 2, null) - dVal10) < 1.0E-9)) {
                                 flag9 = false;
                                 break label172;
                              }
                           }

                           flag9 = true;
                        }
                     }

                     boolean flag11 = flag9;
                     BounceSolution bounceSolution3 = bounceSolution2;
                     boolean flag12 = false;
                     bounceSolution = flag11 ? bounceSolution3 : null;
                     break;
                  }

                  dVal8 = dVal10;
                  num++;
               }

               BounceSolution bounceSolution4 = bounceSolution;
               if (bounceSolution4 != null) {
                  BounceSolution bounceSolution5 = bounceSolution4;
                  BounceSolution bounceSolution6 = bounceSolution5;
                  flag5 = false;
                  BounceSolution bounceSolution7 = this.matches(bounceSolution6, arcSweep) ? bounceSolution5 : null;
                  if (bounceSolution7 != null) {
                     bounceSolution6 = bounceSolution7;
                     flag5 = false;
                     return bounceSolution6;
                  }
               }
            }
         }

         for (BounceArcProbe.LaunchCombo launchCombo : BounceArcProbe.LISTNext) {
            boolean flag13 = launchCombo.checkSub();
            boolean flag14 = launchCombo.checkExtra();
            boolean flag15 = launchCombo.checkAlt();
            int num2 = launchCombo.getInt();
            BounceArcProbe.BounceLine bounceLine2 = this;
            double dVal12 = dVal5;
            boolean flag16 = false;
            double dVal13 = 0.0;
            dVal13 = dVal12;
            byte byteVal2 = 3;
            int num3 = 0;

            BounceSolution bounceSolution8;
            while (true) {
               if (num3 >= byteVal2) {
                  bounceSolution8 = null;
                  break;
               }

               boolean flag17 = false;
               double dVal14 = bounceLine2.countNext + bounceLine2.valueExtra - dVal13;
               boolean flag18 = false;
               BounceSolver bounceSolver = BounceSolver.REF;
               double dVal15 = this.value;
               int num4 = this.countSub;
               double dVal16 = this.valueNext;
               bounceSolution8 = BounceSolver.compute(bounceSolver, dVal15, dVal14, dVal2, flag14, flag15, flag13, num2, dVal3, dVal4, num4, dVal16, null, 2048, null);
               if (bounceSolution8 == null) {
                  bounceSolution8 = null;
                  break;
               }

               BounceSolution bounceSolution9 = bounceSolution8;
               double dVal17 = computeDoubleAlt(bounceLine2, bounceSolution9.getDouble() + bounceSolution9.getDoubleSub(), 0, 2, null);
               if (Math.abs(dVal17 - dVal13) < 1.0E-9) {
                  List list2 = bounceSolution9.getList();
                  boolean flag19 = false;
                  boolean flag20;
                  if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
                     flag20 = true;
                  } else {
                     label171: {
                        for (Object obj2 : list2) {
                           double dVal18 = ((Number)obj2).doubleValue();
                           boolean flag21 = false;
                           if (!(Math.abs(computeDoubleAlt(bounceLine2, bounceSolution9.getDouble() + dVal18, 0, 2, null) - dVal17) < 1.0E-9)) {
                              flag20 = false;
                              break label171;
                           }
                        }

                        flag20 = true;
                     }
                  }

                  boolean flag22 = flag20;
                  BounceSolution bounceSolution10 = bounceSolution9;
                  boolean flag23 = false;
                  bounceSolution8 = flag22 ? bounceSolution10 : null;
                  break;
               }

               dVal13 = dVal17;
               num3++;
            }

            BounceSolution bounceSolution11 = bounceSolution8;
            if (bounceSolution11 != null) {
               BounceSolution bounceSolution12 = bounceSolution11;
               BounceSolution bounceSolution13 = bounceSolution12;
               flag16 = false;
               BounceSolution bounceSolution14 = this.matches(bounceSolution13, arcSweep) ? bounceSolution12 : null;
               if (bounceSolution14 != null) {
                  bounceSolution13 = bounceSolution14;
                  flag16 = false;
                  return bounceSolution13;
               }
            }
         }

         return this.compute(dVal3, dVal4, arcSweep, dVal5);
      }

      public final BounceSolution compute(int[] is) {
         Iterator iter2 = ArraysKt.distinct(is).iterator();

         while (iter2.hasNext()) {
            int dVal2 = ((Number)iter2.next()).intValue();
            if (!this.matches(dVal2)) {
               return null;
            }
         }

         if (this.longOpenHashSet != null) {
            this.longOpenHashSet
               .add(BlockPos.asLong(this.refAlt.getIntExtra() + this.count, this.refAlt.getIntSub() + this.countMain - 1, this.refAlt.getInt() + this.countAlt));
         }

         double dVal13 = this.ref
            .computeDouble(this.refAlt.getIntExtra() + this.count, this.refAlt.getIntSub() + this.countMain - 1, this.refAlt.getInt() + this.countAlt);
         double flag2 = this.countMain + dVal13 - this.valueExtra;
         double dVal19 = this.getDoubleAlt();
         double dVal20 = this.getDouble();
         ArcSweep dVal5 = new ArcSweep(this.ref, this.refAlt, this.count, this.countAlt, this.longOpenHashSet);
         int iter = 0;
         int dVal6 = is.length;
         double[] flag13 = new double[dVal6];

         while (iter < dVal6) {
            int num5 = iter;
            flag13[num5] = this.computeDouble(is[num5]);
            iter++;
         }

         double[] dValArr = flag13;
         Iterator iter3 = BounceArcProbe.REF.computeList(dVal20).iterator();

         while (iter3.hasNext()) {
            double numArr2 = ((Number)iter3.next()).doubleValue();

            for (Pair pair : BounceArcProbe.LIST) {
               boolean flag3 = (Boolean)pair.component1();
               boolean flag4 = (Boolean)pair.component2();
               BounceArcProbe.BounceLine bounceLine = this;
               int[] dVal7 = is;
               double[] bounceSolution6 = dValArr;
               boolean flag5 = false;
               double[] byteVal2 = Arrays.copyOf(bounceSolution6, bounceSolution6.length);
               Intrinsics.checkNotNullExpressionValue(byteVal2, "");
               BounceSolution bounceSolution15 = null;
               byte byteVal = 3;
               int num = 0;

               while (true) {
                  if (num >= byteVal) {
                     bounceSolution15 = null;
                     break;
                  }

                  boolean flag6 = false;
                  int dVal9 = 0;
                  int flag18 = dVal7.length;
                  double[] flag7 = new double[flag18];

                  while (dVal9 < flag18) {
                     int bounceSolution2 = dVal9;
                     flag7[bounceSolution2] = bounceLine.valueAlt - (dVal7[bounceSolution2] + 1 + byteVal2[bounceSolution2]);
                     dVal9++;
                  }

                  double[] dVal10 = flag7;
                  double[] bounceSolution10 = dVal10;
                  boolean flag24 = false;
                  int bounceSolution8 = 0;

                  boolean flag25 = false;
                  boolean flag26 = false;
                  label179: {
                     for (int num6 = bounceSolution10.length; bounceSolution8 < num6; bounceSolution8++) {
                        double num4 = bounceSolution10[bounceSolution8];
                        double flag8 = num4;
                        boolean obj = false;
                        if (flag8 <= 0.0) {
                           flag26 = true;
                           break label179;
                        }
                     }

                     flag26 = false;
                  }

                  if (flag26) {
                     bounceSolution15 = null;
                     break;
                  }

                  double[] dVal11 = dVal10;
                  boolean list2 = false;
                  bounceSolution15 = BounceSolver.compute(
                     BounceSolver.REF,
                     this.value,
                     flag3,
                     flag4,
                     ArraysKt.maxOrThrow(dVal11),
                     flag2,
                     (item0, item1) -> computeDouble(this, (Integer)item0, (Integer)item1),
                     dVal19,
                     numArr2,
                     0,
                     this.valueNext,
                     dVal11,
                     256,
                     null
                  );
                  if (bounceSolution15 == null) {
                     bounceSolution15 = null;
                     break;
                  }

                  BounceSolution flag19 = bounceSolution15;
                  List flag9 = flag19.getList();
                  if (flag9.size() != dVal7.length) {
                     bounceSolution15 = null;
                     break;
                  }

                  boolean flag27 = true;
                  int num7 = 0;

                  for (int flag10 = dVal7.length; num7 < flag10; num7++) {
                     double flag11 = bounceLine.computeDoubleAlt(flag19.getDouble() + ((Number)flag9.get(num7)).doubleValue(), dVal7[num7]);
                     if (Math.abs(flag11 - byteVal2[num7]) >= 1.0E-9) {
                        flag27 = false;
                     }

                     byteVal2[num7] = flag11;
                  }

                  if (flag27) {
                     bounceSolution15 = flag19;
                     break;
                  }

                  num++;
               }

               BounceSolution bounceSolution4 = bounceSolution15;
               if (bounceSolution4 != null) {
                  BounceSolution bounceSolution13 = bounceSolution4;
                  BounceSolution bounceSolution16 = bounceSolution13;
                  flag5 = false;
                  BounceSolution dVal12 = matches(is, dVal5, this, bounceSolution16) ? bounceSolution13 : null;
                  if (dVal12 != null) {
                     BounceSolution bounceSolution17 = dVal12;
                     flag5 = false;
                     return bounceSolution17;
                  }
               }
            }
         }

         for (BounceArcProbe.LaunchCombo launchCombo2 : BounceArcProbe.LISTNext) {
            boolean launchCombo = launchCombo2.checkSub();
            boolean flag15 = launchCombo2.checkExtra();
            boolean num2 = launchCombo2.checkAlt();
            int bounceSolution11 = launchCombo2.getInt();
            BounceArcProbe.BounceLine bounceSolution14 = this;
            int[] bounceSolution12 = is;
            double[] dValArr2 = dValArr;
            boolean flag28 = false;
            double[] dVal15 = Arrays.copyOf(dValArr2, dValArr2.length);
            Intrinsics.checkNotNullExpressionValue(dVal15, "");
            BounceSolution bounceSolution18 = null;
            byte bounceSolution3 = 3;
            int dVal16 = 0;

            while (true) {
               if (dVal16 >= bounceSolution3) {
                  bounceSolution18 = null;
                  break;
               }

               boolean flag17 = false;
               int flag12 = 0;
               int num8 = bounceSolution12.length;
               double[] bounceSolution = new double[num8];

               while (flag12 < num8) {
                  int num9 = flag12;
                  bounceSolution[num9] = bounceSolution14.valueAlt - (bounceSolution12[num9] + 1 + dVal15[num9]);
                  flag12++;
               }

               double[] dValArr3 = bounceSolution;
               double[] bounceSolution9 = dValArr3;
               boolean flag23 = false;
               int num10 = 0;

               boolean flag25 = false;
               label135: {
                  for (int num11 = bounceSolution9.length; num10 < num11; num10++) {
                     double dVal21 = bounceSolution9[num10];
                     double list = dVal21;
                     boolean flag29 = false;
                     if (list <= 0.0) {
                        flag25 = true;
                        break label135;
                     }
                  }

                  flag25 = false;
               }

               if (flag25) {
                  bounceSolution18 = null;
                  break;
               }

               double[] dValArr4 = dValArr3;
               boolean flag30 = false;
               BounceSolver bounceSolver2 = BounceSolver.REF;
               double dVal22 = this.value;
               double obj2 = ArraysKt.maxOrThrow(dValArr4);
               double dVal23 = this.valueNext;
               bounceSolution18 = BounceSolver.compute(bounceSolver2, dVal22, obj2, flag2, flag15, num2, launchCombo, bounceSolution11, dVal19, dVal20, 0, dVal23, dValArr4, 512, null);
               if (bounceSolution18 == null) {
                  bounceSolution18 = null;
                  break;
               }

               BounceSolution dVal17 = bounceSolution18;
               List list3 = dVal17.getList();
               if (list3.size() != bounceSolution12.length) {
                  bounceSolution18 = null;
                  break;
               }

               boolean flag20 = true;
               int num12 = 0;

               for (int flag22 = bounceSolution12.length; num12 < flag22; num12++) {
                  double dVal8 = bounceSolution14.computeDoubleAlt(dVal17.getDouble() + ((Number)list3.get(num12)).doubleValue(), bounceSolution12[num12]);
                  if (Math.abs(dVal8 - dVal15[num12]) >= 1.0E-9) {
                     flag20 = false;
                  }

                  dVal15[num12] = dVal8;
               }

               if (flag20) {
                  bounceSolution18 = dVal17;
                  break;
               }

               dVal16++;
            }

            BounceSolution bounceLine2 = bounceSolution18;
            if (bounceLine2 != null) {
               BounceSolution bounceSolution5 = bounceLine2;
               BounceSolution bounceSolution19 = bounceSolution5;
               flag28 = false;
               BounceSolution bounceSolution7 = matches(is, dVal5, this, bounceSolution19) ? bounceSolution5 : null;
               if (bounceSolution7 != null) {
                  BounceSolution flag16 = bounceSolution7;
                  flag28 = false;
                  return flag16;
               }
            }
         }

         return null;
      }

      public final BounceSolution compute(int[] is, double[] ds, Function1<double[], BounceSolution> function1) {
         boolean flag2 = false;
         double[] bounceSolution15 = Arrays.copyOf(ds, ds.length);
         Intrinsics.checkNotNullExpressionValue(bounceSolution15, "");
         double[] dVal3 = bounceSolution15;
         byte dVal19 = 3;

         for (int dVal4 = 0; dVal4 < dVal19; dVal4++) {
            boolean arcSweep = false;
            int dVal5 = 0;
            int dValArr = is.length;
            double[] iter = new double[dValArr];

            while (dVal5 < dValArr) {
               int dVal6 = dVal5;
               iter[dVal6] = this.valueAlt - (is[dVal6] + 1 + dVal3[dVal6]);
               dVal5++;
            }

            double[] flag13 = iter;
            double[] flag5 = flag13;
            boolean byteVal = false;
            int flag17 = 0;

            boolean flag7 = false;
            label60: {
               for (int dVal9 = flag5.length; flag17 < dVal9; flag17++) {
                  double num5 = flag5[flag17];
                  double flag3 = num5;
                  boolean bounceSolution4 = false;
                  if (flag3 <= 0.0) {
                     flag7 = true;
                     break label60;
                  }
               }

               flag7 = false;
            }

            if (flag7) {
               return null;
            }

            BounceSolution bounceSolution2 = (BounceSolution)function1.invoke(flag13);
            if (bounceSolution2 == null) {
               return null;
            }

            BounceSolution byteVal2 = bounceSolution2;
            List num = byteVal2.getList();
            if (num.size() != is.length) {
               return null;
            }

            boolean flag6 = true;
            int flag18 = 0;

            for (int bounceLine = is.length; flag18 < bounceLine; flag18++) {
               double dVal7 = this.computeDoubleAlt(byteVal2.getDouble() + ((Number)num.get(flag18)).doubleValue(), is[flag18]);
               if (Math.abs(dVal7 - dVal3[flag18]) >= 1.0E-9) {
                  flag6 = false;
               }

               dVal3[flag18] = dVal7;
            }

            if (flag6) {
               return byteVal2;
            }
         }

         return null;
      }

      public final BounceSolution compute(double d, double e, ArcSweep arg, double f) {
         BounceArcProbe.Ledge bounceSolution15 = this.getAlt();
         if (bounceSolution15 == null) {
            return null;
         }

         BounceArcProbe.Ledge dVal20 = bounceSolution15;
         double arcSweep = dVal20.getDouble() - e - 0.0625;
         if (arcSweep <= 0.0) {
            return null;
         }

         for (Pair iter : BounceArcProbe.LIST) {
            boolean dVal6 = (Boolean)iter.component1();
            boolean flag13 = (Boolean)iter.component2();
            BounceArcProbe.BounceLine pair = this;
            double flag3 = f;
            boolean bounceSolution4 = false;
            double dVal11 = 0.0;
            dVal11 = flag3;
            byte dVal7 = 3;
            int bounceSolution6 = 0;

            BounceSolution iter3 = null;
            while (true) {
               if (bounceSolution6 >= dVal7) {
                  iter3 = null;
                  break;
               }

               boolean byteVal2 = false;
               double byteVal = pair.countNext + pair.valueExtra - dVal11;
               boolean flag17 = false;
               BounceSolution bounceSolution20 = BounceSolver.REF
                  .compute(dVal20.getDouble() + 0.5, byteVal, dVal20.getDoubleAlt() - this.valueAlt, flag13, dVal6, d, e, this.countSub, this.valueNext);
               if (bounceSolution20 == null) {
                  iter3 = null;
                  break;
               }

               BounceSolution flag6 = bounceSolution20;
               double dVal9 = computeDoubleAlt(pair, flag6.getDouble() + flag6.getDoubleSub(), 0, 2, null);
               if (Math.abs(dVal9 - dVal11) < 1.0E-9) {
                  List flag7 = flag6.getList();
                  boolean bounceSolution2 = false;
                  boolean dVal13;
                  if (flag7 instanceof Collection && ((Collection)flag7).isEmpty()) {
                     dVal13 = true;
                  } else {
                     label89: {
                        for (Object num4 : flag7) {
                           double list = ((Number)num4).doubleValue();
                           boolean flag29 = false;
                           if (!(Math.abs(computeDoubleAlt(pair, flag6.getDouble() + list, 0, 2, null) - dVal9) < 1.0E-9)) {
                              dVal13 = false;
                              break label89;
                           }
                        }

                        dVal13 = true;
                     }
                  }

                  boolean obj = dVal13;
                  BounceSolution flag21 = flag6;
                  boolean flag22 = false;
                  iter3 = obj ? flag21 : null;
                  break;
               }

               dVal11 = dVal9;
               bounceSolution6++;
            }

            BounceSolution num5 = iter3;
            if (num5 != null) {
               BounceSolution flag10 = this.compute(num5, arcSweep, dVal20.getDouble() - e);
               if (flag10 != null) {
                  BounceSolution flag4 = flag10;
                  BounceSolution obj2 = flag4;
                  boolean bounceLine = false;
                  BounceSolution flag11 = this.matches(obj2, arg) ? flag4 : null;
                  if (flag11 != null) {
                     BounceSolution dVal18 = flag11;
                     bounceLine = false;
                     return dVal18;
                  }
               }
            }
         }

         return null;
      }

      public final BounceArcProbe.Ledge getAlt() {
         Stance numArr = new Stance(this.refAlt.getIntExtra() + this.count, this.refAlt.getIntSub() + this.countMain, this.refAlt.getInt() + this.countAlt);
         if (!Footing.sz.matches(this.ref, numArr.getIntExtra(), numArr.getIntSub(), numArr.getInt())) {
            return null;
         }

         Footing iter2 = Footing.sz;
         Stance dVal2 = numArr;
         boolean flag2 = false;
         int dVal3 = dVal2.getIntExtra() - 1;
         int dVal19 = dVal2.getIntExtra() + 1;
         if (dVal3 <= dVal19) {
            while (true) {
               int dVal4 = dVal2.getIntSub() - 2;
               int dVal20 = dVal2.getIntSub() + 2;
               if (dVal4 <= dVal20) {
                  while (true) {
                     int arcSweep = dVal2.getInt() - 1;
                     int dVal5 = dVal2.getInt() + 1;
                     if (arcSweep <= dVal5) {
                        while (true) {
                           int dValArr = arcSweep;
                           int iter = dVal4;
                           int dVal6 = dVal3;
                           boolean flag13 = false;
                           if (this.longOpenHashSet != null) {
                              this.longOpenHashSet.add(BlockPos.asLong(dVal6, iter, dValArr));
                           }

                           if (arcSweep == dVal5) {
                              break;
                           }

                           arcSweep++;
                        }
                     }

                     if (dVal4 == dVal20) {
                        break;
                     }

                     dVal4++;
                  }
               }

               if (dVal3 == dVal19) {
                  break;
               }

               dVal3++;
            }
         }

         Footing.Holds num5 = Footing.sz.compute(this.ref, numArr);
         if (num5.check()) {
            return null;
         }

         double pair = numArr.getIntSub() + this.ref.computeDouble(numArr.getIntExtra(), numArr.getIntSub() - 1, numArr.getInt());

         for (double flag3 = this.value - 1.0; flag3 <= this.value; flag3 += 0.0625) {
            double flag4 = num5.computeDouble(this.refAlt.getIntExtra() + 0.5 + this.valueMain * flag3, this.refAlt.getInt() + 0.5 + this.valueSub * flag3);
            if (!Double.isNaN(flag4)) {
               return flag4 < pair - 1.0E-6 ? new BounceArcProbe.Ledge(flag3, flag4) : null;
            }
         }

         return null;
      }

      public final BounceSolution compute(BounceSolution arg, double d, double e) {
         int dVal4 = 0;
         int dVal20 = arg.getMain().getNext().length;
         double[] arcSweep = new double[dVal20];

         while (dVal4 < dVal20) {
            int dVal5 = dVal4;
            arcSweep[dVal5] = Math.min(arg.getMain().getNext()[dVal5], d);
            dVal4++;
         }

         double[] dVal19 = arcSweep;
         dVal19[dVal19.length - 1] = e;
         return BounceSolution.compute(
            arg,
            false,
            false,
            false,
            0,
            0.0,
            0.0,
            0.0,
            new ArcSample(arg.getMain().get(), dVal19, arg.getMain().getDoubleNext(), arg.getMain().getAlt()),
            0.0,
            true,
            null,
            1407,
            null
         );
      }

      public final BounceSolution compute(double d, Function1<? super Double, BounceSolution> function1) {
         boolean flag2 = false;
         double bounceLine = 0.0;
         bounceLine = d;
         byte dVal3 = 3;

         for (int dVal19 = 0; dVal19 < dVal3; dVal19++) {
            boolean dVal20 = false;
            BounceSolution bounceSolution15 = (BounceSolution)function1.invoke(this.countNext + this.valueExtra - bounceLine);
            if (bounceSolution15 == null) {
               return null;
            }

            BounceSolution arcSweep = bounceSolution15;
            double dVal5 = computeDoubleAlt(this, arcSweep.getDouble() + arcSweep.getDoubleSub(), 0, 2, null);
            if (Math.abs(dVal5 - bounceLine) < 1.0E-9) {
               List iter = arcSweep.getList();
               boolean dVal6 = false;
               boolean byteVal;
               if (iter instanceof Collection && ((Collection)iter).isEmpty()) {
                  byteVal = true;
               } else {
                  label57: {
                     for (Object num5 : iter) {
                        double pair = ((Number)num5).doubleValue();
                        boolean flag4 = false;
                        if (!(Math.abs(computeDoubleAlt(this, arcSweep.getDouble() + pair, 0, 2, null) - dVal5) < 1.0E-9)) {
                           byteVal = false;
                           break label57;
                        }
                     }

                     byteVal = true;
                  }
               }

               boolean bounceSolution4 = byteVal;
               BounceSolution bounceSolution6 = arcSweep;
               boolean flag5 = false;
               return bounceSolution4 ? bounceSolution6 : null;
            }

            bounceLine = dVal5;
         }

         return null;
      }

      public final boolean matches(BounceSolution arg, ArcSweep arg2) {
         List dVal2 = arg.getList();
         boolean flag2 = false;
         boolean bounceSolution15;
         if (dVal2 instanceof Collection && ((Collection)dVal2).isEmpty()) {
            bounceSolution15 = true;
         } else {
            for (Object dVal19 : dVal2) {
               double dVal4 = ((Number)dVal19).doubleValue();
               boolean arcSweep = false;
               if (!(Math.abs(computeDouble(this, arg.getDouble() + dVal4, 0, 2, null)) <= Double.MAX_VALUE)) {
                  return false
                     && Intrinsics.areEqual(ArcSweep.compute(arg2, arg.getMain(), arg.getDouble(), this.valueAlt, 0.0, 0.0, 24, null), Sweep.Clear.REF);
               }
            }

            bounceSolution15 = true;
         }

         return bounceSolution15 && Intrinsics.areEqual(ArcSweep.compute(arg2, arg.getMain(), arg.getDouble(), this.valueAlt, 0.0, 0.0, 24, null), Sweep.Clear.REF);
      }

      public final boolean matches(int i) {
         for (double iter2 = 1.0; iter2 < this.value + 0.5; iter2++) {
            if (this.matches(this.computeIntAlt(iter2), this.computeInt(iter2), i)) {
               return true;
            }
         }

         return false;
      }

      public static boolean matches(BounceArcProbe.BounceLine arg, int i, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.countExtra;
         }

         return arg.matches(i);
      }

      public final double getDoubleAlt() {
         int numArr = (int)Math.floor(this.valueAlt);
         double iter2 = Math.min(this.value, 3.5);
         double flag2 = Double.POSITIVE_INFINITY;

         for (double dVal19 = 0.0; dVal19 <= iter2; dVal19++) {
            int dVal20 = this.computeIntAlt(dVal19);
            int arcSweep = this.computeInt(dVal19);
            int dVal5 = numArr + 2;
            int dValArr = numArr + 4;
            if (dVal5 <= dValArr) {
               while (true) {
                  if (this.longOpenHashSet != null) {
                     this.longOpenHashSet.add(BlockPos.asLong(dVal20, dVal5, arcSweep));
                  }

                  if (!this.ref.computeNext(dVal20, dVal5, arcSweep).checkNext()) {
                     double bounceSolution15 = dVal5;
                     VoxelShape voxelShape = this.ref.computeVoxelShape(dVal20, dVal5, arcSweep);
                     double iter = bounceSolution15 + (voxelShape != null ? voxelShape.getMin(Axis.Y) : 0.0);
                     if (iter < flag2) {
                        flag2 = iter;
                     }
                     break;
                  }

                  if (dVal5 == dValArr) {
                     break;
                  }

                  dVal5++;
               }
            }
         }

         return flag2 - 1.8F - this.valueAlt;
      }

      public final double computeDouble(int i) {
         for (double iter2 = 1.0; iter2 < this.value; iter2++) {
            int flag2 = this.computeIntAlt(iter2);
            int dVal3 = this.computeInt(iter2);
            if (this.longOpenHashSet != null) {
               this.longOpenHashSet.add(BlockPos.asLong(flag2, i, dVal3));
            }

            if (this.ref.computeNext(flag2, i, dVal3).getDoubleCore() != null) {
               return this.ref.computeDouble(flag2, i, dVal3);
            }
         }

         return 0.0;
      }

      public static double computeDouble(BounceArcProbe.BounceLine arg, int i, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.countExtra;
         }

         return arg.computeDouble(i);
      }

      public final double computeDoubleAlt(double d, int i) {
         int flag2 = this.computeIntAlt(d);
         int dVal3 = this.computeInt(d);
         if (this.longOpenHashSet != null) {
            this.longOpenHashSet.add(BlockPos.asLong(flag2, i, dVal3));
         }

         return this.ref.computeDouble(flag2, i, dVal3);
      }

      public static double computeDoubleAlt(BounceArcProbe.BounceLine arg, double d, int i, int j, Object object) {
         if ((j & 2) != 0) {
            i = arg.countExtra;
         }

         return arg.computeDoubleAlt(d, i);
      }

      public final double computeDouble(double d, int i) {
         double flag2 = this.refAlt.getIntExtra() + 0.5 + this.valueMain * d;
         double dVal19 = this.refAlt.getInt() + 0.5 + this.valueSub * d;
         int dVal20 = (int)Math.floor(flag2);
         int arcSweep = (int)Math.floor(dVal19);
         return !this.matches(dVal20, arcSweep, i) ? Double.POSITIVE_INFINITY : Math.hypot(flag2 - (dVal20 + 0.5), dVal19 - (arcSweep + 0.5));
      }

      public static double computeDouble(BounceArcProbe.BounceLine arg, double d, int i, int j, Object object) {
         if ((j & 2) != 0) {
            i = arg.countExtra;
         }

         return arg.computeDouble(d, i);
      }

      public final boolean matches(int i, int j, int k) {
         if (this.longOpenHashSet != null) {
            this.longOpenHashSet.add(BlockPos.asLong(i, k, j));
         }

         CoarseVoxel flag2 = this.ref.computeNext(i, k, j);
         if (flag2.checkAux()) {
            return true;
         }

         Double dVal3 = flag2.getDoubleCore();
         if (dVal3 != null && dVal3 <= 0.2) {
            if (this.longOpenHashSet != null) {
               this.longOpenHashSet.add(BlockPos.asLong(i, k - 1, j));
            }

            if (this.ref.computeNext(i, k - 1, j).checkAux()) {
               return true;
            }
         }

         return false;
      }

      public static boolean matches(BounceArcProbe.BounceLine arg, int i, int j, int k, int l, Object object) {
         if ((l & 4) != 0) {
            k = arg.countExtra;
         }

         return arg.matches(i, j, k);
      }

      public final double getDouble() {
         boolean numArr = this.ref.computeNext(this.refAlt.getIntExtra(), this.refAlt.getIntSub() - 1, this.refAlt.getInt()).getDoubleCore() != null;
         int iter2 = numArr ? this.refAlt.getIntSub() - 1 : this.refAlt.getIntSub() - 2;
         if (this.longOpenHashSet != null) {
            this.longOpenHashSet.add(BlockPos.asLong(this.refAlt.getIntExtra(), iter2, this.refAlt.getInt()));
         }

         double[] bounceSolution15 = this.ref.computeAux(this.refAlt.getIntExtra(), iter2, this.refAlt.getInt());
         if (bounceSolution15 == null) {
            return 0.8F;
         }

         double[] dVal2 = bounceSolution15;
         double flag2 = this.valueAlt - iter2;
         double dVal19 = Double.NEGATIVE_INFINITY;
         int dVal20 = 0;

         for (int arcSweep = dVal2.length / 6; dVal20 < arcSweep; dVal20++) {
            int dVal5 = 6 * dVal20;
            if (!(dVal2[dVal5 + 4] < flag2 - 1.0E-4)) {
               double dValArr = Math.max((dVal2[dVal5] - 0.5) * this.valueMain, (dVal2[dVal5 + 3] - 0.5) * this.valueMain);
               double dVal6 = Math.max((dVal2[dVal5 + 2] - 0.5) * this.valueSub, (dVal2[dVal5 + 5] - 0.5) * this.valueSub);
               dVal19 = Math.max(dVal19, dValArr + dVal6);
            }
         }

         return dVal19 == Double.NEGATIVE_INFINITY ? 0.8F : RangesKt.coerceIn(dVal19 + 0.3F, 0.3F, 0.8F);
      }

      public static final boolean matches(int[] is, ArcSweep arg, BounceArcProbe.BounceLine arg2, BounceSolution arg3) {
         List flag2 = arg3.getList();
         if (flag2.size() == is.length) {
            Iterable dVal3 = (Iterable)CollectionsKt.getIndices(flag2);
            boolean dVal19 = false;
            boolean bounceSolution15;
            if (dVal3 instanceof Collection && ((Collection)dVal3).isEmpty()) {
               bounceSolution15 = true;
            } else {
               label44: {
                  Iterator dVal4 = dVal3.iterator();

                  while (dVal4.hasNext()) {
                     int dVal20 = ((IntIterator)dVal4).nextInt();
                     int arcSweep = dVal20;
                     boolean dVal5 = false;
                     if (!(Math.abs(arg2.computeDouble(arg3.getDouble() + ((Number)flag2.get(arcSweep)).doubleValue(), is[arcSweep])) <= Double.MAX_VALUE)) {
                        bounceSolution15 = false;
                        break label44;
                     }
                  }

                  bounceSolution15 = true;
               }
            }

            if (bounceSolution15 && Intrinsics.areEqual(ArcSweep.compute(arg, arg3.getMain(), arg3.getDouble(), arg2.valueAlt, 0.0, 0.0, 24, null), Sweep.Clear.REF)) {
               return true;
            }
         }

         return false;
      }

      public static final double computeDouble(BounceArcProbe.BounceLine arg, int i, double d) {
         return computeDouble(arg, d, 0, 2, null);
      }

      public static final double computeDouble(int[] is, BounceArcProbe.BounceLine arg, int i, double d) {
         return i < is.length ? arg.computeDouble(d, is[i]) : Double.POSITIVE_INFINITY;
      }
   }

   public static final class LaunchCombo {
      public final boolean flag;
      public final boolean flagAlt;
      public final boolean flagNext;
      public final int count;

      public LaunchCombo(boolean bl, boolean bl2, boolean bl3, int i) {
         this.flag = bl;
         this.flagAlt = bl2;
         this.flagNext = bl3;
         this.count = i;
      }

      public LaunchCombo(boolean bl, boolean bl2, boolean bl3, int i, int j, DefaultConstructorMarker defaultConstructorMarker) {
         this(bl, bl2, bl3, ((j & 8) != 0 ? Integer.MAX_VALUE : i));
      }

      public final boolean check() {
         return this.flag;
      }

      public final boolean checkMain() {
         return this.flagAlt;
      }

      public final boolean checkNext() {
         return this.flagNext;
      }

      public final int getIntAlt() {
         return this.count;
      }

      public final boolean checkSub() {
         return this.flag;
      }

      public final boolean checkExtra() {
         return this.flagAlt;
      }

      public final boolean checkAlt() {
         return this.flagNext;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final BounceArcProbe.LaunchCombo compute(boolean bl, boolean bl2, boolean bl3, int i) {
         return new BounceArcProbe.LaunchCombo(bl, bl2, bl3, i);
      }

      public static BounceArcProbe.LaunchCombo compute(BounceArcProbe.LaunchCombo arg, boolean bl, boolean bl2, boolean bl3, int i, int j, Object object) {
         if ((j & 1) != 0) {
            bl = arg.flag;
         }

         if ((j & 2) != 0) {
            bl2 = arg.flagAlt;
         }

         if ((j & 4) != 0) {
            bl3 = arg.flagNext;
         }

         if ((j & 8) != 0) {
            i = arg.count;
         }

         return arg.compute(bl, bl2, bl3, i);
      }

      @NotNull
      @Override
      public String toString() {
         return "LaunchCombo(jump=" + this.flag + ", sprint=" + this.flagAlt + ", holdForward=" + this.flagNext + ", holdTicks=" + this.count + ")";
      }

      @Override
      public int hashCode() {
         int num = Boolean.hashCode(this.flag);
         num = num * 31 + Boolean.hashCode(this.flagAlt);
         num = num * 31 + Boolean.hashCode(this.flagNext);
         return num * 31 + Integer.hashCode(this.count);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof BounceArcProbe.LaunchCombo launchCombo)) {
            return false;
         } else if (this.flag != launchCombo.flag) {
            return false;
         } else if (this.flagAlt != launchCombo.flagAlt) {
            return false;
         } else {
            return this.flagNext != launchCombo.flagNext ? false : this.count == launchCombo.count;
         }
      }
   }

   public static final class Ledge {
      public final double value;
      public final double valueAlt;

      public Ledge(double d, double e) {
         this.value = d;
         this.valueAlt = e;
      }

      public final double getDouble() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }
   }
}
