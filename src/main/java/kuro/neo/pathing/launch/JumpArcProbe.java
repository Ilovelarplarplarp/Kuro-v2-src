package kuro.neo.pathing.launch;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.Medium;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JumpArcProbe {
   @NotNull
   public static final JumpArcProbe REF = new JumpArcProbe();
   @NotNull
   public static final ConcurrentHashMap<JumpArcProbe.SolveKey, List<JumpArcProbe.Candidate>> CONCURRENTHASHMAP = new ConcurrentHashMap<>();
   @NotNull
   public static final ConcurrentHashMap<Long, JumpArcProbe.Region> CONCURRENTHASHMAPAlt = new ConcurrentHashMap<>();
   @NotNull
   public static final ConcurrentHashMap<JumpArcProbe.LedgeKey, List<LaunchSolution>> CONCURRENTHASHMAPNext = new ConcurrentHashMap<>();
   public static final double VALUE = 0.05;
   @NotNull
   public static final double[] VALUEARRAY;
   public static final int COUNT = 100000;
   public static final double VALUEAlt = 0.5;
   @NotNull
   public static final List<Double> LIST;
   public static final double VALUENext = BallisticProfile.REF.get().getDouble_13();
   public static final double VALUEMain = 0.8F * Math.sqrt(2.0);
   public static final double VALUESub = 32.0;
   public static final double VALUEExtra = 0.0625;
   @NotNull
   public static final List<Double> LISTAlt;
   public static final int COUNTAlt = 4;
   public static final double VALUECore = 0.5;

   public final List<JumpArcProbe.Candidate> computeList(Stance arg, int i, int j, List<? extends LaunchMode> list, double d, double e, boolean bl) {
      JumpArcProbe.SolveKey solveKey = new JumpArcProbe.SolveKey(i, j, Double.doubleToRawLongBits(d), list, Double.doubleToRawLongBits(e), bl);
      List list4 = CONCURRENTHASHMAP.get(solveKey);
      if (list4 != null) {
         List list5 = list4;
         boolean flag2 = false;
         return list5;
      }

      if (CONCURRENTHASHMAP.size() > 100000) {
         CONCURRENTHASHMAP.clear();
      }

      Object obj = CONCURRENTHASHMAP.computeIfAbsent(solveKey, k -> computeList(d, list, arg, i, j, e, bl, k));
      Intrinsics.checkNotNullExpressionValue(obj, "");
      return (List<JumpArcProbe.Candidate>)obj;
   }

   public static List computeList(JumpArcProbe arg, Stance arg2, int i, int j, List list, double d, double e, boolean bl, int k, Object object) {
      if ((k & 32) != 0) {
         e = Double.POSITIVE_INFINITY;
      }

      if ((k & 64) != 0) {
         bl = false;
      }

      return arg.computeList(arg2, i, j, list, d, e, bl);
   }

   public final JumpArcProbe.Region compute(int i, int j) {
      Object obj = CONCURRENTHASHMAPAlt.computeIfAbsent(BlockPos.asLong(i, 0, j), k -> compute(i, j, k));
      Intrinsics.checkNotNullExpressionValue(obj, "");
      return (JumpArcProbe.Region)obj;
   }

   public final double[] compute(CoarseVoxelView arg, Stance arg2, int i, int j, double d, LongOpenHashSet longOpenHashSet) {
      double dVal2 = d + 1.8F;
      DoubleArrayList doubleArrayList = new DoubleArrayList();
      long[] longValArr = this.compute(i, j).get();
      int num = 0;

      for (int num2 = longValArr.length; num < num2; num++) {
         long longVal2 = longValArr[num];
         CoarseVoxelView coarseVoxelView = arg;
         int num3 = arg2.getIntExtra() + BlockPos.unpackLongX(longVal2);
         int num4 = arg2.getInt() + BlockPos.unpackLongZ(longVal2);
         double dVal3 = dVal2;
         LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
         boolean flag2 = false;
         int num5 = (int)Math.floor(dVal3);
         int num6 = (int)Math.floor(dVal3 + VALUENext);
         if (num5 <= num6) {
            while (true) {
               if (longOpenHashSet2 != null) {
                  longOpenHashSet2.add(BlockPos.asLong(num3, num5, num4));
               }

               switch (coarseVoxelView.computeMain(num3, num5, num4)) {
                  case sd:
                     if (coarseVoxelView.computeNext(num3, num5, num4).get() == Medium.tC && num5 >= dVal3 && num5 < dVal3 + VALUENext) {
                        double dVal4 = num5;
                        boolean flag3 = false;
                        doubleArrayList.add(REF.computeDouble(dVal4 - dVal2));
                     }
                     break;
                  case se:
                     double[] dValArr = coarseVoxelView.computeAux(num3, num5, num4);
                     if (dValArr != null) {
                        double[] dValArr2 = dValArr;
                        int num7 = 0;

                        for (int num8 = dValArr2.length / 6; num7 < num8; num7++) {
                           int num9 = 6 * num7;
                           double dVal5 = num5 + dValArr2[num9 + 1];
                           if (dVal5 >= dVal3 && dVal5 < dVal3 + VALUENext) {
                              double dVal6 = dValArr2[num9];
                              double dVal7 = dValArr2[num9 + 3];
                              double dVal8 = dValArr2[num9 + 2];
                              double dVal9 = dValArr2[num9 + 5];
                              double dVal10 = dVal5;
                              boolean flag4 = false;
                              doubleArrayList.add(REF.computeDouble(dVal10 - dVal2));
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
      }

      if (doubleArrayList.size() < 2) {
         double[] dValArr3 = doubleArrayList.toDoubleArray();
         Intrinsics.checkNotNullExpressionValue(dValArr3, "");
         return dValArr3;
      }

      double[] dValArr4 = doubleArrayList.toDoubleArray();
      double[] dValArr5 = dValArr4;
      boolean flag5 = false;
      Intrinsics.checkNotNull(dValArr5);
      ArraysKt.sort(dValArr5);
      double[] dValArr6 = dValArr4;
      num = 1;
      int num10 = 1;

      for (int num11 = dValArr6.length; num10 < num11; num10++) {
         if (Double.compare(dValArr6[num10], dValArr6[num - 1]) != 0) {
            dValArr6[num++] = dValArr6[num10];
         }
      }

      Intrinsics.checkNotNull(dValArr6);
      double[] dValArr7 = Arrays.copyOf(dValArr6, num);
      Intrinsics.checkNotNullExpressionValue(dValArr7, "");
      return dValArr7;
   }

   public final boolean matches(CoarseVoxelView arg, Stance arg2, int i, int j, LaunchSolution arg3, double d, LongOpenHashSet longOpenHashSet, double e) {
      Pair pair = this.computePair(i, j, arg3, e);
      if (pair == null) {
         return false;
      }

      Pair pair2 = pair;
      double dVal2 = ((Number)pair2.component1()).doubleValue();
      double dVal3 = ((Number)pair2.component2()).doubleValue();
      JumpArcProbe.Region region = this.compute(i, j);
      double dVal4 = d + 1.8F;
      boolean flag2 = false;
      double dVal5 = dVal2;
      double dVal6 = dVal3;
      boolean flag3 = false;
      int num = (int)Math.floor(dVal5 - 0.3F);

      for (int num2 = (int)Math.ceil(dVal5 + 0.3F); num < num2; num++) {
         int num3 = (int)Math.floor(dVal6 - 0.3F);

         for (int num4 = (int)Math.ceil(dVal6 + 0.3F); num3 < num4; num3++) {
            int num5 = num3;
            int num6 = num;
            boolean flag4 = false;
            if (region.matches(BlockPos.asLong(num6, 0, num5))) {
               JumpArcProbe jumpArcProbe = REF;
               CoarseVoxelView coarseVoxelView = arg;
               int num7 = arg2.getIntExtra() + num6;
               int num8 = arg2.getInt() + num5;
               double dVal7 = dVal4;
               LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
               boolean flag5 = false;
               int num9 = (int)Math.floor(dVal7);
               int num10 = (int)Math.floor(dVal7 + VALUENext);
               if (num9 <= num10) {
                  while (true) {
                     if (longOpenHashSet2 != null) {
                        longOpenHashSet2.add(BlockPos.asLong(num7, num9, num8));
                     }

                     switch (coarseVoxelView.computeMain(num7, num9, num8)) {
                        case sd:
                           if (coarseVoxelView.computeNext(num7, num9, num8).get() != Medium.tC || !(num9 >= dVal7) || !(num9 < dVal7 + VALUENext)) {
                              break;
                           }

                           double dVal8 = num9;
                           double dVal9 = 1.0;
                           double dVal10 = 0.0;
                           double dVal11 = 1.0;
                           double dVal12 = 0.0;
                           double dVal13 = dVal8;
                           boolean flag6 = false;
                           boolean flag7 = num6 + dVal11 > dVal2 - 0.3F
                              && num6 + dVal12 < dVal2 + 0.3F
                              && num5 + dVal9 > dVal3 - 0.3F
                              && num5 + dVal10 < dVal3 + 0.3F;
                           if (flag7 && REF.computeDouble(dVal13 - dVal4) == arg3.getDouble_12()) {
                              flag2 = true;
                           }
                           break;
                        case se:
                           double[] dValArr = coarseVoxelView.computeAux(num7, num9, num8);
                           if (dValArr != null) {
                              double[] dValArr2 = dValArr;
                              int num11 = 0;

                              for (int num12 = dValArr2.length / 6; num11 < num12; num11++) {
                                 int num13 = 6 * num11;
                                 double dVal14 = num9 + dValArr2[num13 + 1];
                                 if (dVal14 >= dVal7 && dVal14 < dVal7 + VALUENext) {
                                    double dVal15 = dValArr2[num13];
                                    double dVal16 = dValArr2[num13 + 3];
                                    double dVal17 = dValArr2[num13 + 2];
                                    double dVal18 = dValArr2[num13 + 5];
                                    double dVal19 = dVal17;
                                    double dVal20 = dVal16;
                                    double dVal21 = dVal15;
                                    double dVal22 = dVal14;
                                    boolean flag8 = false;
                                    boolean flag9 = num6 + dVal20 > dVal2 - 0.3F
                                       && num6 + dVal21 < dVal2 + 0.3F
                                       && num5 + dVal18 > dVal3 - 0.3F
                                       && num5 + dVal19 < dVal3 + 0.3F;
                                    if (flag9 && REF.computeDouble(dVal22 - dVal4) == arg3.getDouble_12()) {
                                       flag2 = true;
                                    }
                                 }
                              }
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

      return flag2;
   }

   public static boolean matches(
      JumpArcProbe arg,
      CoarseVoxelView arg2,
      Stance arg3,
      int i,
      int j,
      LaunchSolution arg4,
      double d,
      LongOpenHashSet longOpenHashSet,
      double e,
      int k,
      Object object
   ) {
      if ((k & 128) != 0) {
         e = 0.0;
      }

      return arg.matches(arg2, arg3, i, j, arg4, d, longOpenHashSet, e);
   }

   public final double computeDouble(double d) {
      return Math.floor(d * 32.0) / 32.0;
   }

   public final Pair<Double, Double> computePair(int i, int j, LaunchSolution arg, double d) {
      ArcSample arcSample = arg.get();
      double[] dValArr = arcSample.get();
      boolean flag2 = false;
      int num = 0;
      int num2 = dValArr.length;

      int num3;
      while (true) {
         if (num >= num2) {
            num3 = -1;
            break;
         }

         double dVal2 = dValArr[num];
         boolean flag3 = false;
         if (dVal2 >= arg.getDouble_12()) {
            num3 = num;
            break;
         }

         num++;
      }

      int num4 = num3;
      if (num4 < 0) {
         return null;
      }

      double dVal3 = arg.getDoubleEx() + (num4 == 0 ? 0.0 : arcSample.getNext()[num4 - 1]);
      double dVal4 = Math.hypot(i, j);
      double dVal5 = i / dVal4;
      double dVal6 = j / dVal4;
      return TuplesKt.to(0.5 + dVal5 * dVal3 - dVal6 * d, 0.5 + dVal6 * dVal3 + dVal5 * d);
   }

   public static Pair computePair(JumpArcProbe arg, int i, int j, LaunchSolution arg2, double d, int k, Object object) {
      if ((k & 8) != 0) {
         d = 0.0;
      }

      return arg.computePair(i, j, arg2, d);
   }

   public final void apply(double d, double e, Function2<? super Integer, ? super Integer, Unit> function2) {
      boolean flag2 = false;
      int num = (int)Math.floor(d - 0.3F);

      for (int num2 = (int)Math.ceil(d + 0.3F); num < num2; num++) {
         int num3 = (int)Math.floor(e - 0.3F);

         for (int num4 = (int)Math.ceil(e + 0.3F); num3 < num4; num3++) {
            function2.invoke(num, num3);
         }
      }
   }

   public final void apply(
      CoarseVoxelView arg,
      int i,
      int j,
      double d,
      LongOpenHashSet longOpenHashSet,
      Function5<? super Double, ? super Double, ? super Double, ? super Double, ? super Double, Unit> function5
   ) {
      boolean flag2 = false;
      int num = (int)Math.floor(d);
      int num2 = (int)Math.floor(d + VALUENext);
      if (num <= num2) {
         while (true) {
            if (longOpenHashSet != null) {
               longOpenHashSet.add(BlockPos.asLong(i, num, j));
            }

            switch (arg.computeMain(i, num, j)) {
               case sd:
                  if (arg.computeNext(i, num, j).get() == Medium.tC && num >= d && num < d + VALUENext) {
                     function5.invoke((double)num, 0.0, 1.0, 0.0, 1.0);
                  }
                  break;
               case se:
                  double[] dValArr = arg.computeAux(i, num, j);
                  if (dValArr != null) {
                     double[] dValArr2 = dValArr;
                     int num3 = 0;

                     for (int num4 = dValArr2.length / 6; num3 < num4; num3++) {
                        int num5 = 6 * num3;
                        double dVal2 = num + dValArr2[num5 + 1];
                        if (dVal2 >= d && dVal2 < d + VALUENext) {
                           function5.invoke(dVal2, dValArr2[num5], dValArr2[num5 + 3], dValArr2[num5 + 2], dValArr2[num5 + 5]);
                        }
                     }
                  }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }
   }

   @NotNull
   public final List<JumpArcProbe.Footprint> computeList(int i, int j, double d, @NotNull List<? extends LaunchMode> list) {
      Intrinsics.checkNotNullParameter(list, "");
      Iterable items = computeList(this, new Stance(0, 0, 0), i, j, list, d, 0.0, false, 96, null);
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         JumpArcProbe.Candidate candidate = (JumpArcProbe.Candidate)obj;
         ArrayList list5 = list4;
         boolean flag4 = false;
         list5.add(REF.compute(candidate.get(), candidate.getAlt()));
      }

      return list4;
   }

   @NotNull
   public final List<JumpArcProbe.Footprint> computeListAlt(int i, int j, double d, @NotNull List<? extends LaunchMode> list) {
      Intrinsics.checkNotNullParameter(list, "");
      Iterable items = this.computeList(new Stance(0, 0, 0), i, j, list, d);
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         JumpArcProbe.Candidate candidate = (JumpArcProbe.Candidate)obj;
         ArrayList list5 = list4;
         boolean flag4 = false;
         list5.add(REF.compute(candidate.get(), candidate.getAlt()));
      }

      return list4;
   }

   public final List<JumpArcProbe.Candidate> computeList(Stance arg, int i, int j, List<? extends LaunchMode> list, double d) {
      List list4 = computeList(this, arg, i, j, list, d, 0.0, false, 96, null);
      Iterable items = computeList(this, arg, i, j, list, d, 0.0, true, 32, null);
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         boolean flag4;
         label36: {
            JumpArcProbe.Candidate candidate = (JumpArcProbe.Candidate)obj;
            boolean flag5 = false;
            if (candidate.get().getDoubleAux() >= 0.2) {
               List list6 = list4;
               boolean flag6 = false;
               if (list6 instanceof Collection && ((Collection)list6).isEmpty()) {
                  flag4 = true;
               } else {
                  Iterator iter = list6.iterator();

                  while (true) {
                     if (!iter.hasNext()) {
                        flag4 = true;
                        break;
                     }

                     Object obj2 = iter.next();
                     JumpArcProbe.Candidate candidate2 = (JumpArcProbe.Candidate)obj2;
                     boolean flag7 = false;
                     if (Intrinsics.areEqual(candidate2.get(), candidate.get())) {
                        flag4 = false;
                        break;
                     }
                  }
               }

               if (flag4) {
                  flag4 = true;
                  break label36;
               }
            }

            flag4 = false;
         }

         if (flag4) {
            list5.add(obj);
         }
      }

      return list5;
   }

   @NotNull
   public final List<JumpArcProbe.Footprint> computeListNext(int i, int j, double d, @NotNull List<? extends LaunchMode> list) {
      Intrinsics.checkNotNullParameter(list, "");
      List<? extends LaunchMode> list4 = list;
      boolean flag2 = false;
      boolean flag3;
      if (list4 instanceof Collection && ((Collection)list4).isEmpty()) {
         flag3 = true;
      } else {
         Iterator iter = list4.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag3 = true;
               break;
            }

            Object obj = iter.next();
            LaunchMode launchMode = (LaunchMode)obj;
            boolean flag4 = false;
            if (launchMode.checkNext()) {
               flag3 = false;
               break;
            }
         }
      }

      if (flag3) {
         return CollectionsKt.emptyList();
      }

      JumpArcProbe.Region region = this.compute(i, j);
      IntRange intRange = new IntRange((int)Math.floor(1.8F), (int)Math.floor(1.8F + VALUENext));
      long[] longValArr = region.get();
      boolean flag5 = false;
      long[] longValArr2 = longValArr;
      ArrayList list5 = new ArrayList();
      boolean flag6 = false;
      int num = 0;

      for (int num2 = longValArr2.length; num < num2; num++) {
         long longVal2 = longValArr2[num];
         long longVal3 = longVal2;
         boolean flag7 = false;
         Iterable items = (Iterable)intRange;
         boolean flag8 = false;
         Iterable items2 = items;
         ArrayList list6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag9 = false;
         Iterator iter2 = items2.iterator();

         while (iter2.hasNext()) {
            int num3 = ((IntIterator)iter2).nextInt();
            int num4 = num3;
            ArrayList list7 = list6;
            boolean flag10 = false;
            list7.add(new VoxelPos(BlockPos.unpackLongX(longVal3), num4, BlockPos.unpackLongZ(longVal3)));
         }

         ArrayList list8 = list6;
         CollectionsKt.addAll(list5, list8);
      }

      List list9 = list5;
      Iterable items3 = (Iterable)intRange;
      flag5 = false;
      Iterable items4 = items3;
      list5 = new ArrayList();
      flag6 = false;

      for (Object obj2 : items4) {
         int num5 = ((Number)obj2).intValue();
         boolean flag11 = false;
         if (num5 >= 1.8F && num5 < 1.8F + VALUENext) {
            list5.add(obj2);
         }
      }

      ArrayList list10 = list5;
      flag5 = false;
      Iterable items5 = list10;
      list5 = new ArrayList();
      flag6 = false;

      for (Object obj3 : items5) {
         int num6 = ((Number)obj3).intValue();
         boolean flag12 = false;
         Iterable items6 = computeList(REF, new Stance(0, 0, 0), i, j, list, d, REF.computeDouble(num6 - 1.8F), false, 64, null);
         boolean flag13 = false;
         Iterable items7 = items6;
         ArrayList list11 = new ArrayList();
         boolean flag14 = false;
         Iterable items8 = items7;
         boolean flag15 = false;

         for (Object obj4 : items8) {
            Object obj5 = obj4;
            boolean flag16 = false;
            JumpArcProbe.Candidate candidate = (JumpArcProbe.Candidate)obj5;
            boolean flag17 = false;
            Pair pair = computePair(REF, i, j, candidate.get(), 0.0, 8, null);
            JumpArcProbe.Footprint footprint;
            if (pair == null) {
               footprint = null;
            } else {
               Pair pair2 = pair;
               double dVal2 = ((Number)pair2.component1()).doubleValue();
               double dVal3 = ((Number)pair2.component2()).doubleValue();
               ArrayList list12 = new ArrayList();
               JumpArcProbe jumpArcProbe = REF;
               double dVal4 = dVal2;
               double dVal5 = dVal3;
               boolean flag18 = false;
               int num7 = (int)Math.floor(dVal4 - 0.3F);

               for (int num8 = (int)Math.ceil(dVal4 + 0.3F); num7 < num8; num7++) {
                  int num9 = (int)Math.floor(dVal5 - 0.3F);

                  for (int num10 = (int)Math.ceil(dVal5 + 0.3F); num9 < num10; num9++) {
                     int num11 = num9;
                     int num12 = num7;
                     boolean flag19 = false;
                     if (region.matches(BlockPos.asLong(num12, 0, num11))) {
                        list12.add(new VoxelPos(num12, num6, num11));
                     }
                  }
               }

               JumpArcProbe.Footprint footprint2 = REF.compute(candidate.get(), candidate.getAlt());
               footprint = new JumpArcProbe.Footprint(
                  candidate.get(), CollectionsKt.distinct(CollectionsKt.plus(footprint2.getListAlt(), list9)), footprint2.getListNext(), list12
               );
            }

            if (footprint != null) {
               JumpArcProbe.Footprint footprint3 = footprint;
               boolean flag20 = false;
               list11.add(footprint3);
            }
         }

         ArrayList list13 = list11;
         CollectionsKt.addAll(list5, list13);
      }

      return list5;
   }

   @NotNull
   public final List<JumpArcProbe.Footprint> computeList(int i, int j, double d, @NotNull List<? extends LaunchMode> list, int k, int l) {
      List list4;
      label25: {
         Intrinsics.checkNotNullParameter(list, "");
         JumpArcProbe.Candidate candidate = (JumpArcProbe.Candidate)CollectionsKt.firstOrNull(
            computeList(this, new Stance(0, 0, 0), i, j, list, d, 0.0, false, 96, null)
         );
         if (candidate != null) {
            list4 = candidate.computeList(k, l);
            if (list4 != null) {
               Iterable items = list4;
               boolean flag2 = false;
               Iterable items2 = items;
               ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
               boolean flag3 = false;

               for (Object obj : items2) {
                  JumpArcProbe.Bend bend = (JumpArcProbe.Bend)obj;
                  ArrayList list6 = list5;
                  boolean flag4 = false;
                  list6.add(REF.compute(bend.get(), bend.getAlt()));
               }

               list4 = list5;
               break label25;
            }
         }

         list4 = null;
      }

      if (list4 == null) {
         list4 = CollectionsKt.emptyList();
      }

      return list4;
   }

   public final JumpArcProbe.Footprint compute(LaunchSolution arg, JumpArcProbe.SweepPlan arg2) {
      long[] longValArr = arg2.get();
      boolean flag2 = false;
      long[] longValArr2 = longValArr;
      ArrayList list4 = new ArrayList(longValArr.length);
      boolean flag3 = false;
      int num = 0;

      for (int num2 = longValArr2.length; num < num2; num++) {
         long longVal2 = longValArr2[num];
         long longVal3 = longVal2;
         ArrayList list5 = list4;
         boolean flag4 = false;
         list5.add(new VoxelPos(BlockPos.unpackLongX(longVal3), BlockPos.unpackLongY(longVal3), BlockPos.unpackLongZ(longVal3)));
      }

      List list6 = list4;
      Iterable items = list6;
      List list7 = list6;
      LaunchSolution launchSolution = arg;
      flag2 = false;
      Iterable items2 = items;
      list4 = new ArrayList();
      flag3 = false;
      Iterable items3 = items2;
      boolean flag5 = false;
      int num3 = 0;

      for (Object obj : items3) {
         int num4 = num3++;
         if (num4 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         Object obj2 = obj;
         int num5 = num4;
         boolean flag6 = false;
         int num6 = num5;
         boolean flag7 = false;
         if (arg2.getAlt()[num6]) {
            list4.add(obj2);
         }
      }

      List list8 = list4;
      Object obj3 = null;
      byte byteVal = 8;
      Object obj4 = null;
      List list9 = list8;
      List list10 = list7;
      LaunchSolution launchSolution2 = launchSolution;
      return new JumpArcProbe.Footprint(launchSolution2, list10, list9, (List)obj4, byteVal, (DefaultConstructorMarker)obj3);
   }

   @Nullable
   public final Probed2<LaunchSolution> compute(
      @NotNull CoarseVoxelView arg, @NotNull Stance arg2, int i, int j, double d, @NotNull List<? extends LaunchMode> list, double e, boolean bl
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      boolean flag2 = false;
      Object obj = null;
      boolean flag3 = false;
      LaunchSolution launchSolution = REF.compute(arg, arg2, i, j, list, d, e, bl, (LongOpenHashSet)obj);
      Probed2 probed2;
      if (launchSolution == null) {
         probed2 = null;
      } else {
         LaunchSolution launchSolution2 = launchSolution;
         probed2 = new Probed2<>(launchSolution2, new JumpArcProbe$Part2(arg, arg2, i, j, list, d, e, bl));
      }

      return probed2;
   }

   public static Probed2 compute(
      JumpArcProbe arg, CoarseVoxelView arg2, Stance arg3, int i, int j, double d, List list, double e, boolean bl, int k, Object object
   ) {
      if ((k & 32) != 0) {
         list = (List)LaunchMode.getEnumEntries();
      }

      if ((k & 64) != 0) {
         e = arg3.getIntSub();
      }

      if ((k & 128) != 0) {
         bl = true;
      }

      return arg.compute(arg2, arg3, i, j, d, list, e, bl);
   }

   public final LaunchSolution compute(
      CoarseVoxelView arg, Stance arg2, int i, int j, List<? extends LaunchMode> list, double d, double e, boolean bl, LongOpenHashSet longOpenHashSet
   ) {
      Lazy lazy2 = LazyKt.lazy(LazyThreadSafetyMode.NONE, () -> compute(arg, arg2, i, j, longOpenHashSet));
      boolean flag2 = e == arg2.getIntSub();
      JumpArcProbe.Candidate candidate = null;
      Sweep.Clipped clipped = null;
      List list4 = computeList(this, arg2, i, j, list, d, 0.0, false, 96, null);

      for (JumpArcProbe.Candidate candidate2 : (Iterable<JumpArcProbe.Candidate>)list4) {
         LaunchSolution launchSolution = candidate2.get();
         Sweep sweep = compute(flag2, e, arg, arg2, longOpenHashSet, lazy2, candidate2);
         if (Intrinsics.areEqual(sweep, Sweep.Clear.REF)) {
            return launchSolution;
         }

         if (!Intrinsics.areEqual(sweep, Sweep.Blocked.REF)) {
            if (Intrinsics.areEqual(sweep, Sweep.Partial.REF)) {
               LaunchSolution launchSolution2 = this.compute(launchSolution, e, compute(lazy2));
               if (launchSolution2 != null) {
                  LaunchSolution launchSolution3 = launchSolution2;
                  boolean flag3 = false;
                  return launchSolution3;
               }
            } else {
               if (!(sweep instanceof Sweep.Clipped)) {
                  throw new NoWhenBranchMatchedException();
               }

               if (candidate == null) {
                  candidate = candidate2;
                  clipped = (Sweep.Clipped)sweep;
               }
            }
         }
      }

      if (!list4.isEmpty()) {
         List<? extends LaunchMode> list5 = list;
         int num = 0;
         boolean flag4;
         if (list5 instanceof Collection && ((Collection)list5).isEmpty()) {
            flag4 = false;
         } else {
            Iterator iter = list5.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag4 = false;
                  break;
               }

               Object obj = iter.next();
               LaunchMode launchMode = (LaunchMode)obj;
               boolean flag5 = false;
               if (launchMode.checkNext()) {
                  flag4 = true;
                  break;
               }
            }
         }

         if (flag4) {
            double[] dValArr = this.compute(arg, arg2, i, j, e, longOpenHashSet);
            num = 0;

            for (int num2 = dValArr.length; num < num2; num++) {
               double dVal2 = dValArr[num];

               for (JumpArcProbe.Candidate candidate3 : (Iterable<JumpArcProbe.Candidate>)computeList(this, arg2, i, j, list, d, dVal2, false, 64, null)) {
                  if (Intrinsics.areEqual(compute(flag2, e, arg, arg2, longOpenHashSet, lazy2, candidate3), Sweep.Clear.REF)
                     && matches(this, arg, arg2, i, j, candidate3.get(), e, longOpenHashSet, 0.0, 128, null)) {
                     return candidate3.get();
                  }
               }
            }
         }
      }

      if (bl) {
         for (JumpArcProbe.Candidate candidate4 : this.computeList(arg2, i, j, list, d)) {
            Sweep sweep2 = compute(flag2, e, arg, arg2, longOpenHashSet, lazy2, candidate4);
            if (Intrinsics.areEqual(sweep2, Sweep.Clear.REF)) {
               return candidate4.get();
            }

            if (Intrinsics.areEqual(sweep2, Sweep.Partial.REF)) {
               LaunchSolution launchSolution4 = this.compute(candidate4.get(), e, compute(lazy2));
               if (launchSolution4 != null) {
                  LaunchSolution launchSolution5 = launchSolution4;
                  boolean flag6 = false;
                  return launchSolution5;
               }
            }
         }
      }

      if (candidate != null && clipped != null) {
         Iterable items = candidate.computeList(clipped.getIntAlt() - arg2.getIntExtra(), clipped.getInt() - arg2.getInt());
         boolean flag7 = false;
         Iterator iter2 = items.iterator();

         Object obj2;
         while (true) {
            if (!iter2.hasNext()) {
               obj2 = null;
               break;
            }

            Object obj3;
            obj3 = iter2.next();
            JumpArcProbe.Bend bend = (JumpArcProbe.Bend)obj3;
            boolean flag8 = false;
            Sweep sweep3 = null;
            label116:
            if (flag2) {
               JumpArcProbe jumpArcProbe = REF;
               CoarseVoxelView coarseVoxelView = arg;
               Stance stance = arg2;
               JumpArcProbe.SweepPlan sweepPlan = bend.getAlt();
               LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
               boolean flag9 = false;
               int num3 = 0;

               for (int num4 = sweepPlan.get().length; num3 < num4; num3++) {
                  long longVal2 = sweepPlan.get()[num3];
                  int num5 = stance.getIntExtra() + BlockPos.unpackLongX(longVal2);
                  int num6 = stance.getIntSub() + BlockPos.unpackLongY(longVal2);
                  int num7 = stance.getInt() + BlockPos.unpackLongZ(longVal2);
                  if (longOpenHashSet2 != null) {
                     longOpenHashSet2.add(BlockPos.asLong(num5, num6, num7));
                  }

                  switch (coarseVoxelView.computeMain(num5, num6, num7)) {
                     case sd:
                        if (sweepPlan.getAlt()[num3]) {
                           sweep3 = new Sweep.Clipped(num5, num7);
                           break label116;
                        }
                        break;
                     case se:
                        boolean flag10 = false;
                        sweep3 = ArcSweep.compute(
                           compute(lazy2), bend.get().get(), bend.getNext().compute(arg2.getIntExtra(), arg2.getInt()), e, candidate.getDouble(), null, 16, null
                        );
                        break label116;
                     case sc:
                        if (coarseVoxelView.compute(num5, num6, num7) == Medium.tA) {
                           boolean flag11 = false;
                           sweep3 = ArcSweep.compute(
                              compute(lazy2),
                              bend.get().get(),
                              bend.getNext().compute(arg2.getIntExtra(), arg2.getInt()),
                              e,
                              candidate.getDouble(),
                              null,
                              16,
                              null
                           );
                           break label116;
                        }
                        break;
                     case sf:
                        sweep3 = Sweep.Blocked.REF;
                        break label116;
                     default:
                        throw new NoWhenBranchMatchedException();
                  }
               }

               sweep3 = Sweep.Clear.REF;
            } else {
               sweep3 = ArcSweep.compute(
                  compute(lazy2), bend.get().get(), bend.getNext().compute(arg2.getIntExtra(), arg2.getInt()), e, candidate.getDouble(), null, 16, null
               );
            }

            Sweep sweep4 = sweep3;
            if (Intrinsics.areEqual(sweep4, Sweep.Clear.REF)) {
               obj2 = (JumpArcProbe.Bend)obj3;
               break;
            }
         }

         obj2 = obj2;
         if (obj2 == null) {
            return null;
         }

         JumpArcProbe.Bend bend2 = (JumpArcProbe.Bend)obj2;
         return bend2.get();
      } else {
         return null;
      }
   }

   @Nullable
   public final Probed2<LaunchSolution> compute(
      @NotNull CoarseVoxelView arg,
      @NotNull Stance arg2,
      @NotNull Stance arg3,
      @NotNull List<? extends LaunchMode> list,
      @NotNull Function1<? super Double, Boolean> function1
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(function1, "");
      boolean flag2 = false;
      Object obj = null;
      boolean flag3 = false;
      LaunchSolution launchSolution = REF.compute(arg, arg2, arg3, list, function1, (LongOpenHashSet)obj);
      Probed2 probed2;
      if (launchSolution == null) {
         probed2 = null;
      } else {
         LaunchSolution launchSolution2 = launchSolution;
         probed2 = new Probed2<>(launchSolution2, new JumpArcProbe$Part3(arg, arg2, arg3, list, function1));
      }

      return probed2;
   }

   public final LaunchSolution compute(
      CoarseVoxelView arg,
      Stance arg2,
      Stance arg3,
      List<? extends LaunchMode> list,
      Function1<? super Double, Boolean> function1,
      LongOpenHashSet longOpenHashSet
   ) {
      if (longOpenHashSet != null) {
         Stance[] stanceArr = new Stance[]{arg2, arg3};

         for (Stance stance : CollectionsKt.listOf(stanceArr)) {
            Footing footing = Footing.sz;
            Stance stance2 = stance;
            boolean flag2 = false;
            int num = stance2.getIntExtra() - 1;
            int num2 = stance2.getIntExtra() + 1;
            if (num <= num2) {
               while (true) {
                  int num3 = stance2.getIntSub() - 2;
                  int num4 = stance2.getIntSub() + 2;
                  if (num3 <= num4) {
                     while (true) {
                        int num5 = stance2.getInt() - 1;
                        int num6 = stance2.getInt() + 1;
                        if (num5 <= num6) {
                           while (true) {
                              int num7 = num5;
                              int num8 = num3;
                              int num9 = num;
                              boolean flag3 = false;
                              longOpenHashSet.add(BlockPos.asLong(num9, num8, num7));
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

      Footing.Holds holds = Footing.sz.compute(arg, arg2);
      Footing.Holds holds2 = Footing.sz.compute(arg, arg3);
      if (!holds.check() && !holds2.check()) {
         int num10 = arg3.getIntExtra() - arg2.getIntExtra();
         int num11 = arg3.getInt() - arg2.getInt();
         double dVal2 = Math.hypot(num10, num11);
         double dVal3 = num10 / dVal2;
         double dVal4 = num11 / dVal2;
         ArcSweep arcSweep = new ArcSweep(arg, arg2, num10, num11, longOpenHashSet);
         DoubleArrayList doubleArrayList = new DoubleArrayList();
         Iterator iter = LISTAlt.iterator();

         while (iter.hasNext()) {
            double dVal5 = ((Number)iter.next()).doubleValue();
            double dVal6 = computeDouble(arg2, dVal3, dVal4, dVal5, holds, 0.0);
            if (!Double.isNaN(dVal6)) {
               double dVal7 = computeDouble(arg2, dVal3, dVal4, dVal5, holds2, dVal2);
               if (!Double.isNaN(dVal7)) {
                  double dVal8 = dVal7 - dVal6;
                  if ((Boolean)function1.invoke(dVal8)) {
                     double dVal9 = dVal2;

                     while (!Double.isNaN(computeDouble(arg2, dVal3, dVal4, dVal5, holds2, dVal9 - 0.0625))) {
                        dVal9 -= 0.0625;
                     }

                     double dVal10 = dVal2;

                     while (!Double.isNaN(computeDouble(arg2, dVal3, dVal4, dVal5, holds2, dVal10 + 0.0625))) {
                        dVal10 += 0.0625;
                     }

                     int num12 = 0;
                     Iterator iter2 = LaunchSolver.REF.getList().iterator();
                     int num13 = 0;

                     while (iter2.hasNext()) {
                        int num14 = num13++;
                        double dVal11 = ((Number)iter2.next()).doubleValue();
                        if (!Double.isNaN(computeDouble(arg2, dVal3, dVal4, dVal5, holds, dVal11))) {
                           num12 |= 1 << num14;
                        }
                     }

                     if (num12 != 0) {
                        double[] dValArr = new double[]{Double.POSITIVE_INFINITY};
                        double[] dValArr2 = ArraysKt.plus(dValArr, this.compute(arg, arg2, num10, num11, dVal6, longOpenHashSet));
                        num13 = 0;

                        for (int num15 = dValArr2.length; num13 < num15; num13++) {
                           double dVal12 = dValArr2[num13];

                           for (LaunchSolution launchSolution : this.computeList(
                              new JumpArcProbe.LedgeKey(
                                 num10,
                                 num11,
                                 list,
                                 Double.doubleToRawLongBits(dVal8),
                                 Double.doubleToRawLongBits(dVal9),
                                 Double.doubleToRawLongBits(dVal10),
                                 num12,
                                 Double.doubleToRawLongBits(dVal12)
                              )
                           )) {
                              ArcPath arcPath = new ArcPath(
                                 arg2.getIntExtra() + 0.5 + dVal3 * launchSolution.getDoubleEx() - dVal4 * dVal5,
                                 arg2.getInt() + 0.5 + dVal4 * launchSolution.getDoubleEx() + dVal3 * dVal5,
                                 dVal3,
                                 dVal4,
                                 0.0,
                                 0.0,
                                 0.0,
                                 0.0,
                                 0.0,
                                 496,
                                 null
                              );
                              if (!arcSweep.matches(launchSolution.get(), arcPath, dVal6, 0.3F, doubleArrayList)
                                 && Intrinsics.areEqual(arcSweep.compute(launchSolution.get(), arcPath, dVal6, 0.3F, doubleArrayList), Sweep.Clear.REF)
                                 && (!(Math.abs(dVal12) <= Double.MAX_VALUE) || this.matches(arg, arg2, num10, num11, launchSolution, dVal6, longOpenHashSet, dVal5))) {
                                 return LaunchSolution.compute(launchSolution, null, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, false, null, dVal5, 0, null, 0.0, 7679, null);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public final List<LaunchSolution> computeList(JumpArcProbe.LedgeKey arg) {
      List list4 = CONCURRENTHASHMAPNext.get(arg);
      if (list4 != null) {
         List list5 = list4;
         boolean flag2 = false;
         return list5;
      }

      if (CONCURRENTHASHMAPNext.size() > 100000) {
         CONCURRENTHASHMAPNext.clear();
      }

      Object obj = CONCURRENTHASHMAPNext.computeIfAbsent(arg, k -> computeList(arg, k));
      Intrinsics.checkNotNullExpressionValue(obj, "");
      return (List<LaunchSolution>)obj;
   }

   public final LaunchSolution compute(LaunchSolution arg, double d, ArcSweep arg2) {
      double dVal2 = arg.getDoubleExtra();
      if (dVal2 < 0.05) {
         return null;
      }

      double[] dValArr = VALUEARRAY;
      int num = 0;

      for (int num2 = dValArr.length; num < num2; num++) {
         double dVal3 = dValArr[num];
         double dVal4 = dVal3 * dVal2;
         if (arg2.matches(arg.get(), arg2.compute(arg.getDoubleEx(), dVal4), d, 0.3F)) {
            return LaunchSolution.compute(arg, null, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, false, null, dVal4, 0, null, 0.0, 7679, null);
         }
      }

      return null;
   }

   public final Sweep compute(
      CoarseVoxelView arg, Stance arg2, JumpArcProbe.SweepPlan arg3, LongOpenHashSet longOpenHashSet, Function0<? extends Sweep> function0
   ) {
      boolean flag2 = false;
      int num = 0;

      for (int num2 = arg3.get().length; num < num2; num++) {
         long longVal2 = arg3.get()[num];
         int num3 = arg2.getIntExtra() + BlockPos.unpackLongX(longVal2);
         int num4 = arg2.getIntSub() + BlockPos.unpackLongY(longVal2);
         int num5 = arg2.getInt() + BlockPos.unpackLongZ(longVal2);
         if (longOpenHashSet != null) {
            longOpenHashSet.add(BlockPos.asLong(num3, num4, num5));
         }

         switch (arg.computeMain(num3, num4, num5)) {
            case sd:
               if (arg3.getAlt()[num]) {
                  return new Sweep.Clipped(num3, num5);
               }
               break;
            case se:
               return (Sweep)function0.invoke();
            case sc:
               if (arg.compute(num3, num4, num5) == Medium.tA) {
                  return (Sweep)function0.invoke();
               }
               break;
            case sf:
               return Sweep.Blocked.REF;
            default:
               throw new NoWhenBranchMatchedException();
         }
      }

      return Sweep.Clear.REF;
   }

   public final JumpArcProbe.SweepPlan compute(ArcSample arg, ArcPath arg2, double d) {
      LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
      LongOpenHashSet longOpenHashSet3 = new LongOpenHashSet();
      ArcSample arcSample = arg;
      ArcPath arcPath = arg2;
      double dVal2 = 0.0;
      double dVal3 = d;
      int num = 0;
      ArcSample arcSample2 = arcSample;
      ArcPath arcPath2 = arcPath;
      double dVal4 = dVal2;
      double dVal5 = dVal3;
      boolean flag2 = false;
      double[] dValArr = arcSample2.get();
      double[] dValArr2 = arcSample2.getNext();
      Box box = Probed.computeBox(arcPath2.computeDoubleAlt(0.0), dVal4, arcPath2.computeDouble(0.0), dVal5);
      double dVal6 = 0.0;
      double dVal7 = 0.0;
      int num2 = 0;

      for (int num3 = dValArr.length; num2 < num3; num2++) {
         double dVal8 = dValArr2[num2];
         double dVal9 = dValArr[num2];
         if (dVal6 < arcPath2.getDouble() && arcPath2.getDouble() < dVal8) {
            double dVal10 = dVal7 + (dVal9 - dVal7) * (arcPath2.getDouble() - dVal6) / (dVal8 - dVal6);
            Box box2 = Probed.computeBox(arcPath2.computeDoubleAlt(arcPath2.getDouble()), dVal4 + dVal10, arcPath2.computeDouble(arcPath2.getDouble()), dVal5);
            Box box3 = box.union(box2);
            Intrinsics.checkNotNullExpressionValue(box3, "");
            Box box4 = box3;
            boolean flag3 = false;
            Box box5 = box4;
            boolean flag4 = false;
            int num4 = MathHelper.floor(box5.minY - 0.5);

            for (int num5 = MathHelper.ceil(box5.maxY); num4 < num5; num4++) {
               int num6 = MathHelper.floor(box5.minZ);

               for (int num7 = MathHelper.ceil(box5.maxZ); num6 < num7; num6++) {
                  int num8 = MathHelper.floor(box5.minX);

                  for (int num9 = MathHelper.ceil(box5.maxX); num8 < num9; num8++) {
                     Box box6 = box5;
                     int num10 = num6;
                     int num11 = num4;
                     int num12 = num8;
                     boolean flag5 = false;
                     long longVal2 = BlockPos.asLong(num12, num11, num10);
                     longOpenHashSet2.add(longVal2);
                     if (box6.intersects(num12, num11, num10, num12 + 1.0, num11 + 1.0, num10 + 1.0)) {
                        longOpenHashSet3.add(longVal2);
                     }
                  }
               }
            }

            box = box2;
         }

         Box box7 = Probed.computeBox(arcPath2.computeDoubleAlt(dVal8), dVal4 + dVal9, arcPath2.computeDouble(dVal8), dVal5);
         Box box8 = box.union(box7);
         Intrinsics.checkNotNullExpressionValue(box8, "");
         Box box9 = box8;
         boolean flag6 = false;
         Box box10 = box9;
         boolean flag7 = false;
         int num13 = MathHelper.floor(box10.minY - 0.5);

         for (int num14 = MathHelper.ceil(box10.maxY); num13 < num14; num13++) {
            int num15 = MathHelper.floor(box10.minZ);

            for (int num16 = MathHelper.ceil(box10.maxZ); num15 < num16; num15++) {
               int num17 = MathHelper.floor(box10.minX);

               for (int num18 = MathHelper.ceil(box10.maxX); num17 < num18; num17++) {
                  Box box11 = box10;
                  int num19 = num15;
                  int num20 = num13;
                  int num21 = num17;
                  boolean flag8 = false;
                  long longVal3 = BlockPos.asLong(num21, num20, num19);
                  longOpenHashSet2.add(longVal3);
                  if (box11.intersects(num21, num20, num19, num21 + 1.0, num20 + 1.0, num19 + 1.0)) {
                     longOpenHashSet3.add(longVal3);
                  }
               }
            }
         }

         box = box7;
         dVal6 = dVal8;
         dVal7 = dVal9;
      }

      LongArrayList longArrayList = new LongArrayList();
      LongOpenHashSet longOpenHashSet4 = new LongOpenHashSet();
      ArcSample arcSample3 = arg;
      ArcPath arcPath3 = arg2;
      dVal3 = 0.0;
      double dVal11 = d;
      boolean flag9 = false;
      double[] dValArr3 = arcSample3.get();
      double[] dValArr4 = arcSample3.getNext();
      Box box12 = Probed.computeBox(arcPath3.computeDoubleAlt(0.0), dVal3, arcPath3.computeDouble(0.0), dVal11);
      double dVal12 = 0.0;
      double dVal13 = 0.0;
      int num22 = 0;

      for (int num23 = dValArr3.length; num22 < num23; num22++) {
         double dVal14 = dValArr4[num22];
         double dVal15 = dValArr3[num22];
         if (dVal12 < arcPath3.getDouble() && arcPath3.getDouble() < dVal14) {
            double dVal16 = dVal13 + (dVal15 - dVal13) * (arcPath3.getDouble() - dVal12) / (dVal14 - dVal12);
            Box box13 = Probed.computeBox(arcPath3.computeDoubleAlt(arcPath3.getDouble()), dVal3 + dVal16, arcPath3.computeDouble(arcPath3.getDouble()), dVal11);
            Box box14 = box12.union(box13);
            Intrinsics.checkNotNullExpressionValue(box14, "");
            Box box15 = box14;
            boolean flag10 = false;
            box14 = box15.expand(0.5);
            Intrinsics.checkNotNullExpressionValue(box14, "");
            Box box16 = box14;
            int num24 = (int)Math.floor(box16.minY);
            int num25 = (int)Math.floor(box16.maxY);
            if (num24 <= num25) {
               while (true) {
                  int num26 = (int)Math.floor(box16.minZ);
                  int num27 = (int)Math.floor(box16.maxZ);
                  if (num26 <= num27) {
                     while (true) {
                        int num28 = (int)Math.floor(box16.minX);
                        int num29 = (int)Math.floor(box16.maxX);
                        if (num28 <= num29) {
                           while (true) {
                              long longVal4 = BlockPos.asLong(num28, num24, num26);
                              if (longOpenHashSet2.contains(longVal4) && longOpenHashSet4.add(longVal4)) {
                                 longArrayList.add(longVal4);
                              }

                              if (num28 == num29) {
                                 break;
                              }

                              num28++;
                           }
                        }

                        if (num26 == num27) {
                           break;
                        }

                        num26++;
                     }
                  }

                  if (num24 == num25) {
                     break;
                  }

                  num24++;
               }
            }

            box12 = box13;
         }

         Box box17 = Probed.computeBox(arcPath3.computeDoubleAlt(dVal14), dVal3 + dVal15, arcPath3.computeDouble(dVal14), dVal11);
         Box box18 = box12.union(box17);
         Intrinsics.checkNotNullExpressionValue(box18, "");
         Box box19 = box18;
         boolean flag11 = false;
         box18 = box19.expand(0.5);
         Intrinsics.checkNotNullExpressionValue(box18, "");
         Box box20 = box18;
         int num30 = (int)Math.floor(box20.minY);
         int num31 = (int)Math.floor(box20.maxY);
         if (num30 <= num31) {
            while (true) {
               int num32 = (int)Math.floor(box20.minZ);
               int num33 = (int)Math.floor(box20.maxZ);
               if (num32 <= num33) {
                  while (true) {
                     int num34 = (int)Math.floor(box20.minX);
                     int num35 = (int)Math.floor(box20.maxX);
                     if (num34 <= num35) {
                        while (true) {
                           long longVal5 = BlockPos.asLong(num34, num30, num32);
                           if (longOpenHashSet2.contains(longVal5) && longOpenHashSet4.add(longVal5)) {
                              longArrayList.add(longVal5);
                           }

                           if (num34 == num35) {
                              break;
                           }

                           num34++;
                        }
                     }

                     if (num32 == num33) {
                        break;
                     }

                     num32++;
                  }
               }

               if (num30 == num31) {
                  break;
               }

               num30++;
            }
         }

         box12 = box17;
         dVal12 = dVal14;
         dVal13 = dVal15;
      }

      long[] longValArr = longArrayList.toLongArray();
      Intrinsics.checkNotNull(longValArr);
      int num36 = 0;
      int num37 = longValArr.length;
      boolean[] flagArr = new boolean[num37];
      long[] longValArr2 = longValArr;

      while (num36 < num37) {
         num = num36;
         flagArr[num] = longOpenHashSet3.contains(longValArr[num]);
         num36++;
      }

      boolean[] flagArr2 = flagArr;
      long[] longValArr3 = longValArr2;
      return new JumpArcProbe.SweepPlan(longValArr3, flagArr2);
   }

   public static final ArcSweep compute(Lazy<ArcSweep> lazy) {
      Lazy lazy2 = lazy;
      return (ArcSweep)lazy2.getValue();
   }

   public static final Sweep compute(
      boolean bl, double d, CoarseVoxelView arg, Stance arg2, LongOpenHashSet longOpenHashSet, Lazy<ArcSweep> lazy, JumpArcProbe.Candidate arg3
   ) {
      LaunchSolution launchSolution = arg3.get();
      if (!bl) {
         return ArcSweep.compute(compute(lazy), launchSolution.get(), launchSolution.getDoubleEx(), d, 0.0, arg3.getDouble(), 8, null);
      }

      JumpArcProbe jumpArcProbe = REF;
      CoarseVoxelView coarseVoxelView = arg;
      Stance stance = arg2;
      JumpArcProbe.SweepPlan sweepPlan = arg3.getAlt();
      LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
      boolean flag2 = false;
      int num = 0;
      int num2 = sweepPlan.get().length;

      while (true) {
         label36: {
            Sweep sweep;
            if (num < num2) {
               long longVal2 = sweepPlan.get()[num];
               int num3 = stance.getIntExtra() + BlockPos.unpackLongX(longVal2);
               int num4 = stance.getIntSub() + BlockPos.unpackLongY(longVal2);
               int num5 = stance.getInt() + BlockPos.unpackLongZ(longVal2);
               if (longOpenHashSet2 != null) {
                  longOpenHashSet2.add(BlockPos.asLong(num3, num4, num5));
               }

               switch (coarseVoxelView.computeMain(num3, num4, num5)) {
                  case sd:
                     if (!sweepPlan.getAlt()[num]) {
                        break label36;
                     }

                     sweep = new Sweep.Clipped(num3, num5);
                     break;
                  case se:
                     boolean flag3 = false;
                     sweep = ArcSweep.compute(compute(lazy), launchSolution.get(), launchSolution.getDoubleEx(), d, 0.0, arg3.getDouble(), 8, null);
                     break;
                  case sc:
                     if (coarseVoxelView.compute(num3, num4, num5) != Medium.tA) {
                        break label36;
                     }

                     boolean flag4 = false;
                     sweep = ArcSweep.compute(compute(lazy), launchSolution.get(), launchSolution.getDoubleEx(), d, 0.0, arg3.getDouble(), 8, null);
                     break;
                  case sf:
                     sweep = Sweep.Blocked.REF;
                     break;
                  default:
                     throw new NoWhenBranchMatchedException();
               }
            } else {
               sweep = Sweep.Clear.REF;
            }

            return sweep;
         }

         num++;
      }
   }

   public static final double computeDouble(Stance arg, double d, double e, double f, Footing.Holds arg2, double g) {
      return arg2.computeDouble(arg.getIntExtra() + 0.5 + d * g - e * f, arg.getInt() + 0.5 + e * g + d * f);
   }

   public static final List computeList(double d, List list, Stance arg, int i, int j, double e, boolean bl, JumpArcProbe.SolveKey arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      List list4;
      if (Math.abs(d) <= Double.MAX_VALUE) {
         Iterable items = list;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list5 = new ArrayList();
         boolean flag3 = false;

         for (Object obj : items2) {
            LaunchMode launchMode = (LaunchMode)obj;
            boolean flag4 = false;
            if (launchMode.checkNext()) {
               list5.add(obj);
            }
         }

         list4 = list5;
      } else {
         list4 = list;
      }

      List list6 = list4;
      Iterable items3 = LaunchSolver.computeList(
         LaunchSolver.REF, arg, arg.computeAlt(i, 0, j), list6, null, null, e, null, false, null, 0.0, d, null, null, 0, bl, 15320, null
      );
      boolean flag5 = false;
      Iterable items4 = items3;
      ArrayList list7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
      boolean flag6 = false;

      for (Object obj2 : items4) {
         LaunchSolution launchSolution = (LaunchSolution)obj2;
         ArrayList list8 = list7;
         boolean flag7 = false;
         list8.add(new JumpArcProbe.Candidate(launchSolution, i, j, list, e));
      }

      return list7;
   }

   public static final List computeListAlt(Function1 function1, Object object) {
      return (List<JumpArcProbe.Candidate>)function1.invoke(object);
   }

   public static final JumpArcProbe.Region compute(int i, int j, Long long_) {
      Intrinsics.checkNotNullParameter(long_, "");
      double dVal2 = Math.hypot(i, j);
      double dVal3 = dVal2 + VALUEMain;
      int num = (int)Math.ceil(dVal3 * 4);
      LinkedHashSet set = new LinkedHashSet();
      int num2 = 0;
      if (num2 <= num) {
         while (true) {
            double dVal4 = dVal3 * num2 / num;
            JumpArcProbe jumpArcProbe = REF;
            double dVal5 = 0.5 + i / dVal2 * dVal4;
            double dVal6 = 0.5 + j / dVal2 * dVal4;
            boolean flag2 = false;
            int num3 = (int)Math.floor(dVal5 - 0.3F);

            for (int num4 = (int)Math.ceil(dVal5 + 0.3F); num3 < num4; num3++) {
               int num5 = (int)Math.floor(dVal6 - 0.3F);

               for (int num6 = (int)Math.ceil(dVal6 + 0.3F); num5 < num6; num5++) {
                  int num7 = num5;
                  int num8 = num3;
                  boolean flag3 = false;
                  set.add(BlockPos.asLong(num8, 0, num7));
               }
            }

            if (num2 == num) {
               break;
            }

            num2++;
         }
      }

      return new JumpArcProbe.Region(CollectionsKt.toLongArray(set));
   }

   public static final JumpArcProbe.Region compute(Function1 function1, Object object) {
      return (JumpArcProbe.Region)function1.invoke(object);
   }

   public static final ArcSweep compute(CoarseVoxelView arg, Stance arg2, int i, int j, LongOpenHashSet longOpenHashSet) {
      return new ArcSweep(arg, arg2, i, j, longOpenHashSet);
   }

   public static final boolean matches(JumpArcProbe.LedgeKey arg, double d) {
      int num = LaunchSolver.REF.getList().indexOf(d);
      boolean flag2 = false;
      return num >= 0 && (arg.getInt() & 1 << num) != 0;
   }

   public static final List computeList(JumpArcProbe.LedgeKey arg, JumpArcProbe.LedgeKey arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      Stance stance = new Stance(0, 0, 0);
      return LaunchSolver.computeList(
         LaunchSolver.REF,
         stance,
         stance.computeAlt(arg.getIntNext(), 0, arg.getIntAlt()),
         arg.getList(),
         null,
         null,
         Double.longBitsToDouble(arg.getLongMain()),
         null,
         false,
         null,
         0.0,
         Double.longBitsToDouble(arg.getLong()),
         RangesKt.rangeTo(Double.longBitsToDouble(arg.getLongAlt()), Double.longBitsToDouble(arg.getLongCore())),
         dVal -> matches(arg, (Double)dVal),
         0,
         false,
         25560,
         null
      );
   }

   public static final List computeList(Function1 function1, Object object) {
      return (List<LaunchSolution>)function1.invoke(object);
   }

   static {
      double[] dValArr = new double[]{0.5, -0.5, 1.0, -1.0};
      VALUEARRAY = dValArr;
      Double[] dObjArr = new Double[]{0.0, 0.5, 1.0};
      LIST = CollectionsKt.listOf(dObjArr);
      Iterable items = (Iterable)(new IntRange(0, 13));
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list4 = new ArrayList();
      boolean flag3 = false;
      Iterator iter = items2.iterator();

      while (iter.hasNext()) {
         int num = ((IntIterator)iter).nextInt();
         int num2 = num;
         boolean flag4 = false;
         Double[] dObjArr2 = new Double[]{num2 * 0.0625, -num2 * 0.0625};
         Iterable items3 = CollectionsKt.listOf(dObjArr2);
         CollectionsKt.addAll(list4, items3);
      }

      LISTAlt = CollectionsKt.distinct(list4);
   }

   public static final class Bend {
      @NotNull
      public final LaunchSolution ref;
      @NotNull
      public final ArcPath refAlt;
      @NotNull
      public final JumpArcProbe.SweepPlan refNext;

      public Bend(@NotNull LaunchSolution arg, @NotNull ArcPath arg2, @NotNull JumpArcProbe.SweepPlan arg3) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         this.ref = arg;
         this.refAlt = arg2;
         this.refNext = arg3;
      }

      @NotNull
      public final LaunchSolution get() {
         return this.ref;
      }

      @NotNull
      public final ArcPath getNext() {
         return this.refAlt;
      }

      @NotNull
      public final JumpArcProbe.SweepPlan getAlt() {
         return this.refNext;
      }
   }

   public static final class Candidate {
      @NotNull
      public final LaunchSolution ref;
      public final int count;
      public final int countAlt;
      @NotNull
      public final List<LaunchMode> list;
      public final double value;
      public final double valueAlt;
      public final double valueNext;
      public final double valueMain;
      public final double valueSub;
      @NotNull
      public final Lazy lazy;
      @NotNull
      public final ConcurrentHashMap<Long, List<JumpArcProbe.Bend>> concurrentHashMap;

      public Candidate(@NotNull LaunchSolution arg, int i, int j, @NotNull List<? extends LaunchMode> list, double d) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         this.ref = arg;
         this.count = i;
         this.countAlt = j;
         this.list = (List<LaunchMode>)list;
         this.value = d;
         this.valueAlt = Math.hypot(this.count, this.countAlt);
         this.valueNext = this.count / this.valueAlt;
         this.valueMain = this.countAlt / this.valueAlt;
         this.valueSub = Math.abs(this.count) == 1 && Math.abs(this.countAlt) == 1 ? 0.3F : 0.2;
         this.lazy = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> compute(this));
         this.concurrentHashMap = new ConcurrentHashMap<>();
      }

      @NotNull
      public final LaunchSolution get() {
         return this.ref;
      }

      public final double getDouble() {
         return this.valueSub;
      }

      @NotNull
      public final JumpArcProbe.SweepPlan getAlt() {
         Lazy lazy2 = this.lazy;
         return (JumpArcProbe.SweepPlan)lazy2.getValue();
      }

      @NotNull
      public final List<JumpArcProbe.Bend> computeList(int i, int j) {
         Object obj = this.concurrentHashMap.computeIfAbsent(BlockPos.asLong(i, 0, j), l -> computeList(this, i, j, l));
         Intrinsics.checkNotNullExpressionValue(obj, "");
         return (List<JumpArcProbe.Bend>)obj;
      }

      public final List<JumpArcProbe.Bend> computeListAlt(int i, int j) {
         Via obj = this.compute(i, j);
         if (obj == null) {
            return CollectionsKt.emptyList();
         }

         Via via = obj;
         double dVal2 = Math.signum(via.getDoubleAlt() * this.valueNext - via.getDoubleNext() * this.valueMain);
         Iterable items = JumpArcProbe.LIST;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList obj2 = new ArrayList();
         boolean flag3 = false;
         Iterable items3 = items2;
         boolean flag4 = false;

         for (Object obj3 : items3) {
            Object obj4 = obj3;
            boolean flag5 = false;
            double dVal3 = ((Number)obj4).doubleValue();
            boolean flag6 = false;
            JumpArcProbe.Bend bend = this.compute(via, dVal2 * dVal3 * this.ref.getDoubleExtra());
            if (bend != null) {
               JumpArcProbe.Bend bend2 = bend;
               boolean flag7 = false;
               obj2.add(bend2);
            }
         }

         return obj2;
      }

      public final JumpArcProbe.Bend compute(Via arg, double d) {
         double dVal2 = 0.5 + this.count - this.valueMain * d;
         double items = 0.5 + this.countAlt + this.valueNext * d;
         double items2 = dVal2 - 0.5 - arg.getDoubleNext();
         double flag3 = items - 0.5 - arg.getDoubleAlt();
         if ((arg.getDoubleNext() * items2 + arg.getDoubleAlt() * flag3) / (Math.hypot(arg.getDoubleNext(), arg.getDoubleAlt()) * Math.hypot(items2, flag3)) < 0.5) {
            return null;
         }

         LaunchSolution obj = (LaunchSolution)CollectionsKt.firstOrNull(
            LaunchSolver.computeList(
               LaunchSolver.REF,
               new Stance(0, 0, 0),
               new Stance(this.count, 0, this.countAlt),
               this.list,
               null,
               null,
               this.value,
               null,
               false,
               arg,
               d,
               0.0,
               null,
               null,
               0,
               false,
               31960,
               null
            )
         );
         if (obj == null) {
            return null;
         }

         LaunchSolution flag4 = obj;
         ArcPath obj3 = ArcPath.REF.compute(0.5, 0.5, 0.5 + arg.getDoubleNext(), 0.5 + arg.getDoubleAlt(), dVal2, items, flag4.getDoubleEx());
         if (obj3 == null) {
            return null;
         }

         ArcPath arcPath = obj3;
         return new JumpArcProbe.Bend(
            flag4, arcPath, JumpArcProbe.REF.compute(flag4.get(), arcPath, this.valueSub).compute(0.5 + arg.getDoubleNext(), 0.5 + arg.getDoubleAlt())
         );
      }

      public final Via compute(int i, int j) {
         double via = Math.signum(computeDouble(this, i + 0.5, j + 0.5));
         if (via == 0.0) {
            return null;
         }

         int num = i;
         int items = j;
         double flag2 = Double.POSITIVE_INFINITY;
         int obj2 = i;
         int flag3 = i + 1;
         if (obj2 <= flag3) {
            while (true) {
               int items3 = j;
               int flag4 = j + 1;
               if (items3 <= flag4) {
                  while (true) {
                     double arcPath = via * computeDouble(this, obj2, items3);
                     if (arcPath < flag2) {
                        flag2 = arcPath;
                        num = obj2;
                        items = items3;
                     }

                     if (items3 == flag4) {
                        break;
                     }

                     items3++;
                  }
               }

               if (obj2 == flag3) {
                  break;
               }

               obj2++;
            }
         }

         if (flag2 < -1.0E-9) {
            return null;
         }

         double obj4 = num + (num == i ? -0.40000001192092893 : 0.40000001192092893) - 0.5;
         double flag5 = items + (items == j ? -0.40000001192092893 : 0.40000001192092893) - 0.5;
         double dVal3 = obj4 * this.valueNext + flag5 * this.valueMain;
         return dVal3 > 0.0 && dVal3 < this.valueAlt ? new Via(obj4, flag5) : null;
      }

      public static final double computeDouble(JumpArcProbe.Candidate arg, double d, double e) {
         return (e - 0.5) * arg.valueNext - (d - 0.5) * arg.valueMain;
      }

      public static final JumpArcProbe.SweepPlan compute(JumpArcProbe.Candidate arg) {
         return JumpArcProbe.REF
            .compute(
               arg.ref.get(),
               new ArcPath(
                  0.5 + arg.valueNext * arg.ref.getDoubleEx(),
                  0.5 + arg.valueMain * arg.ref.getDoubleEx(),
                  arg.valueNext,
                  arg.valueMain,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  0.0,
                  496,
                  null
               ),
               arg.valueSub
            );
      }

      public static final List computeList(JumpArcProbe.Candidate arg, int i, int j, Long long_) {
         Intrinsics.checkNotNullParameter(long_, "");
         return arg.computeListAlt(i, j);
      }

      public static final List computeList(Function1 function1, Object object) {
         return (List<JumpArcProbe.Bend>)function1.invoke(object);
      }
   }

   public static final class Footprint {
      @NotNull
      public final LaunchSolution ref;
      @NotNull
      public final List<VoxelPos> list;
      @NotNull
      public final List<VoxelPos> listAlt;
      @NotNull
      public final List<VoxelPos> listNext;

      public Footprint(@NotNull LaunchSolution arg, @NotNull List<VoxelPos> list, @NotNull List<VoxelPos> list2, @NotNull List<VoxelPos> list3) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(list2, "");
         Intrinsics.checkNotNullParameter(list3, "");
         this.ref = arg;
         this.list = list;
         this.listAlt = list2;
         this.listNext = list3;
      }

      public Footprint(LaunchSolution arg, List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, list, list2, ((i & 8) != 0 ? CollectionsKt.emptyList() : list3));
      }

      @NotNull
      public final LaunchSolution get() {
         return this.ref;
      }

      @NotNull
      public final List<VoxelPos> getListAlt() {
         return this.list;
      }

      @NotNull
      public final List<VoxelPos> getListNext() {
         return this.listAlt;
      }

      @NotNull
      public final List<VoxelPos> getList() {
         return this.listNext;
      }
   }

   public static final class LedgeKey {
      public final int count;
      public final int countAlt;
      @NotNull
      public final List<LaunchMode> list;
      public final long longVal;
      public final long longValAlt;
      public final long longValNext;
      public final int countNext;
      public final long longValMain;

      public LedgeKey(int i, int j, @NotNull List<? extends LaunchMode> list, long l, long m, long n, int k, long o) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         this.count = i;
         this.countAlt = j;
         this.list = (List<LaunchMode>)list;
         this.longVal = l;
         this.longValAlt = m;
         this.longValNext = n;
         this.countNext = k;
         this.longValMain = o;
      }

      public final int getIntNext() {
         return this.count;
      }

      public final int getIntAlt() {
         return this.countAlt;
      }

      @NotNull
      public final List<LaunchMode> getList() {
         return this.list;
      }

      public final long getLongMain() {
         return this.longVal;
      }

      public final long getLongAlt() {
         return this.longValAlt;
      }

      public final long getLongCore() {
         return this.longValNext;
      }

      public final int getInt() {
         return this.countNext;
      }

      public final long getLong() {
         return this.longValMain;
      }

      public final int getIntSub() {
         return this.count;
      }

      public final int getIntMain() {
         return this.countAlt;
      }

      @NotNull
      public final List<LaunchMode> getListAlt() {
         return this.list;
      }

      public final long getLongSub() {
         return this.longVal;
      }

      public final long getLongAux() {
         return this.longValAlt;
      }

      public final long getLongNext() {
         return this.longValNext;
      }

      public final int getIntExtra() {
         return this.countNext;
      }

      public final long getLongExtra() {
         return this.longValMain;
      }

      @NotNull
      public final JumpArcProbe.LedgeKey compute(int i, int j, @NotNull List<? extends LaunchMode> list, long l, long m, long n, int k, long o) {
         Intrinsics.checkNotNullParameter(list, "");
         return new JumpArcProbe.LedgeKey(i, j, list, l, m, n, k, o);
      }

      public static JumpArcProbe.LedgeKey compute(
         JumpArcProbe.LedgeKey arg, int i, int j, List list, long l, long m, long n, int k, long o, int p, Object object
      ) {
         if ((p & 1) != 0) {
            i = arg.count;
         }

         if ((p & 2) != 0) {
            j = arg.countAlt;
         }

         if ((p & 4) != 0) {
            list = arg.list;
         }

         if ((p & 8) != 0) {
            l = arg.longVal;
         }

         if ((p & 16) != 0) {
            m = arg.longValAlt;
         }

         if ((p & 32) != 0) {
            n = arg.longValNext;
         }

         if ((p & 64) != 0) {
            k = arg.countNext;
         }

         if ((p & 128) != 0) {
            o = arg.longValMain;
         }

         return arg.compute(i, j, list, l, m, n, k, o);
      }

      @NotNull
      @Override
      public String toString() {
         return "LedgeKey(dx="
            + this.count
            + ", dz="
            + this.countAlt
            + ", modes="
            + this.list
            + ", riseBits="
            + this.longVal
            + ", nearBits="
            + this.longValAlt
            + ", farBits="
            + this.longValNext
            + ", launchable="
            + this.countNext
            + ", headroomBits="
            + this.longValMain
            + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         num = num * 31 + Integer.hashCode(this.countAlt);
         num = num * 31 + this.list.hashCode();
         num = num * 31 + Long.hashCode(this.longVal);
         num = num * 31 + Long.hashCode(this.longValAlt);
         num = num * 31 + Long.hashCode(this.longValNext);
         num = num * 31 + Integer.hashCode(this.countNext);
         return num * 31 + Long.hashCode(this.longValMain);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof JumpArcProbe.LedgeKey ledgeKey)) {
            return false;
         } else if (this.count != ledgeKey.count) {
            return false;
         } else if (this.countAlt != ledgeKey.countAlt) {
            return false;
         } else if (!Intrinsics.areEqual(this.list, ledgeKey.list)) {
            return false;
         } else if (this.longVal != ledgeKey.longVal) {
            return false;
         } else if (this.longValAlt != ledgeKey.longValAlt) {
            return false;
         } else if (this.longValNext != ledgeKey.longValNext) {
            return false;
         } else {
            return this.countNext != ledgeKey.countNext ? false : this.longValMain == ledgeKey.longValMain;
         }
      }
   }

   public static final class Region {
      @NotNull
      public final long[] longValArray;
      @NotNull
      public final LongOpenHashSet longOpenHashSet;

      public Region(@NotNull long[] ls) {
         super();
         Intrinsics.checkNotNullParameter(ls, "");
         this.longValArray = ls;
         this.longOpenHashSet = new LongOpenHashSet(this.longValArray);
      }

      @NotNull
      public final long[] get() {
         return this.longValArray;
      }

      public final boolean matches(long l) {
         return this.longOpenHashSet.contains(l);
      }
   }

   public static final class SolveKey {
      public final int count;
      public final int countAlt;
      public final long longVal;
      @NotNull
      public final List<LaunchMode> list;
      public final long longValAlt;
      public final boolean flag;

      public SolveKey(int i, int j, long l, @NotNull List<? extends LaunchMode> list, long m, boolean bl) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         this.count = i;
         this.countAlt = j;
         this.longVal = l;
         this.list = (List<LaunchMode>)list;
         this.longValAlt = m;
         this.flag = bl;
      }

      public final int getInt() {
         return this.count;
      }

      public final int getIntNext() {
         return this.countAlt;
      }

      public final long getLong() {
         return this.longVal;
      }

      @NotNull
      public final List<LaunchMode> getList() {
         return this.list;
      }

      public final long getLongNext() {
         return this.longValAlt;
      }

      public final boolean checkAlt() {
         return this.flag;
      }

      public final int getIntAlt() {
         return this.count;
      }

      public final int getIntMain() {
         return this.countAlt;
      }

      public final long getLongAlt() {
         return this.longVal;
      }

      @NotNull
      public final List<LaunchMode> getListAlt() {
         return this.list;
      }

      public final long getLongMain() {
         return this.longValAlt;
      }

      public final boolean check() {
         return this.flag;
      }

      @NotNull
      public final JumpArcProbe.SolveKey compute(int i, int j, long l, @NotNull List<? extends LaunchMode> list, long m, boolean bl) {
         Intrinsics.checkNotNullParameter(list, "");
         return new JumpArcProbe.SolveKey(i, j, l, list, m, bl);
      }

      public static JumpArcProbe.SolveKey compute(JumpArcProbe.SolveKey arg, int i, int j, long l, List list, long m, boolean bl, int k, Object object) {
         if ((k & 1) != 0) {
            i = arg.count;
         }

         if ((k & 2) != 0) {
            j = arg.countAlt;
         }

         if ((k & 4) != 0) {
            l = arg.longVal;
         }

         if ((k & 8) != 0) {
            list = arg.list;
         }

         if ((k & 16) != 0) {
            m = arg.longValAlt;
         }

         if ((k & 32) != 0) {
            bl = arg.flag;
         }

         return arg.compute(i, j, l, list, m, bl);
      }

      @NotNull
      @Override
      public String toString() {
         return "SolveKey(dx="
            + this.count
            + ", dz="
            + this.countAlt
            + ", riseBits="
            + this.longVal
            + ", modes="
            + this.list
            + ", headroomBits="
            + this.longValAlt
            + ", everyLaunch="
            + this.flag
            + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         num = num * 31 + Integer.hashCode(this.countAlt);
         num = num * 31 + Long.hashCode(this.longVal);
         num = num * 31 + this.list.hashCode();
         num = num * 31 + Long.hashCode(this.longValAlt);
         return num * 31 + Boolean.hashCode(this.flag);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof JumpArcProbe.SolveKey solveKey)) {
            return false;
         } else if (this.count != solveKey.count) {
            return false;
         } else if (this.countAlt != solveKey.countAlt) {
            return false;
         } else if (this.longVal != solveKey.longVal) {
            return false;
         } else if (!Intrinsics.areEqual(this.list, solveKey.list)) {
            return false;
         } else {
            return this.longValAlt != solveKey.longValAlt ? false : this.flag == solveKey.flag;
         }
      }
   }

   public static final class SweepPlan {
      @NotNull
      public final long[] longValArray;
      @NotNull
      public final boolean[] flagArray;

      public SweepPlan(@NotNull long[] ls, @NotNull boolean[] bls) {
         super();
         Intrinsics.checkNotNullParameter(ls, "");
         Intrinsics.checkNotNullParameter(bls, "");
         this.longValArray = ls;
         this.flagArray = bls;
      }

      @NotNull
      public final long[] get() {
         return this.longValArray;
      }

      @NotNull
      public final boolean[] getAlt() {
         return this.flagArray;
      }

      @NotNull
      public final JumpArcProbe.SweepPlan compute(double d, double e) {
         Iterable items = (Iterable)ArraysKt.getIndices(this.longValArray);
         int num = 0;
         List list4 = CollectionsKt.sortedWith(items, new JumpArcProbe$SweepPlan$Part(this, d, e));
         int num2 = 0;
         num = this.longValArray.length;
         long[] longValArr = new long[num];

         while (num2 < num) {
            int num3 = num2;
            longValArr[num3] = this.longValArray[((Number)list4.get(num3)).intValue()];
            num2++;
         }

         int num4 = 0;
         num = this.longValArray.length;
         boolean[] flagArr = new boolean[num];
         long[] longValArr2 = longValArr;

         while (num4 < num) {
            int num5 = num4;
            flagArr[num5] = this.flagArray[((Number)list4.get(num5)).intValue()];
            num4++;
         }

         boolean[] flagArr2 = flagArr;
         long[] longValArr3 = longValArr2;
         return new JumpArcProbe.SweepPlan(longValArr3, flagArr2);
      }

      public static final double computeDoubleAlt(JumpArcProbe.SweepPlan arg, double d, double e, int i) {
         return Math.hypot(BlockPos.unpackLongX(arg.longValArray[i]) + 0.5 - d, BlockPos.unpackLongZ(arg.longValArray[i]) + 0.5 - e);
      }
   }
}
