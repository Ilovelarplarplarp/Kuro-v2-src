package kuro.neo.pathing.actions.families.jump;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.DecisionContext;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.launch.ArcSample;
import kuro.neo.pathing.launch.BallisticProfile;
import kuro.neo.pathing.launch.LaunchMode;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.launch.LaunchSolver;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.CoarseVoxelView2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class JumpDecisions {
   @NotNull
   public static final JumpDecisions REF = new JumpDecisions();
   @NotNull
   public static final BallisticProfile REFAlt = BallisticProfile.REF.get();
   @NotNull
   public static final ConcurrentHashMap<JumpDecisions.SolveKey, List<LaunchSolution>> CONCURRENTHASHMAP = new ConcurrentHashMap<>();
   public static final double VALUE = 0.75;
   public static final double VALUEAlt = 0.5;
   public static final double VALUENext = 0.97;
   public static final double VALUEMain = 0.02;
   @NotNull
   public static final List<Double> LIST;
   public static final int COUNT = 4;
   public static final int COUNTAlt = 6;
   public static final double VALUESub = 4.0;
   public static final double VALUEExtra = 0.1;
   public static final int COUNTNext = 4;
   public static final double VALUECore = 3.0;
   public static final int COUNTMain = 8;
   public static final double VALUEAux = 0.03;
   public static final double VALUE_8 = 0.02;
   public static final int COUNTSub = 2;
   public static final int COUNTExtra = 2;
   public static final int COUNTCore = 8;
   public static final int COUNTAux = 80;
   public static final int COUNT_8;
   public static final int COUNT_9 = 2;
   public static final int COUNT_10 = 3;
   @NotNull
   public static final List<Integer> LISTAlt;
   public static final double VALUE_9 = 0.3;
   public static final int COUNT_11 = 32768;
   public static final double VALUE_10 = BallisticProfile.REF.get().computeDouble(true);
   public static final double VALUE_11 = 0.91F;

   @NotNull
   public final List<LaunchSolution> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ClosedFloatingPointRange closedFloatingPointRange2 = this.computeClosedFloatingPointRange(arg);
      LaunchSolution launchSolution = arg.getNext().getExt();
      double dVal = launchSolution != null ? launchSolution.getDoubleSub() : 0.0;
      Via via = arg.getNext().getAlt();
      if (via == null) {
         JumpDecisions jumpDecisions = this;
         boolean flag = false;
         List list2 = jumpDecisions.computeList(arg, closedFloatingPointRange2, null, 0.0, arg.getNext().getExt());
         if (dVal == 0.0) {
            return list2;
         }

         Iterable items = list2;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag3 = false;

         for (Object obj : items2) {
            LaunchSolution launchSolution2 = (LaunchSolution)obj;
            ArrayList list4 = list3;
            boolean flag4 = false;
            list4.add(
               launchSolution2.getDoubleSub() == 0.0
                  ? LaunchSolution.compute(launchSolution2, null, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, false, null, dVal, 0, null, 0.0, 7679, null)
                  : launchSolution2
            );
         }

         ArrayList list5 = list3;
         items = list2;
         Collection coll = list5;
         flag2 = false;
         items2 = items;
         list3 = new ArrayList();
         flag3 = false;

         for (Object obj2 : items2) {
            LaunchSolution launchSolution3 = (LaunchSolution)obj2;
            boolean flag5 = false;
            if (launchSolution3.getDoubleSub() == 0.0) {
               list3.add(obj2);
            }
         }

         return CollectionsKt.plus(coll, list3);
      } else {
         Via via2 = via;
         List list6 = this.computeList(arg, closedFloatingPointRange2, via2, dVal, arg.getNext().getExt());
         if (dVal == 0.0) {
            return list6;
         }

         Collection coll2 = list6;
         Iterable items3 = this.computeList(arg, closedFloatingPointRange2, null, 0.0, null);
         Collection coll3 = coll2;
         boolean flag6 = false;
         Iterable items4 = items3;
         ArrayList list7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
         boolean flag7 = false;

         for (Object obj3 : items4) {
            LaunchSolution launchSolution4 = (LaunchSolution)obj3;
            ArrayList list8 = list7;
            boolean flag8 = false;
            list8.add(LaunchSolution.compute(launchSolution4, null, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, false, null, dVal, 0, null, 0.0, 7679, null));
         }

         return CollectionsKt.plus(coll3, list7);
      }
   }

   public final List<LaunchSolution> computeList(
      DecisionContext2 arg, ClosedFloatingPointRange<Double> closedFloatingPointRange, Via arg2, double d, LaunchSolution arg3
   ) {
      LaunchSolution launchSolution;
      label27: {
         if (closedFloatingPointRange != null) {
            ClosedFloatingPointRange closedFloatingPointRange2 = closedFloatingPointRange;
            boolean flag = false;
            launchSolution = (LaunchSolution)CollectionsKt.firstOrNull(
               REF.computeList(new JumpDecisions.SolveKey(arg.getNext().getSub(), arg.getNext().getCore(), closedFloatingPointRange2, arg2, d, REF.computeDouble(arg), null))
            );
            if (launchSolution != null) {
               break label27;
            }
         }

         launchSolution = arg3;
         if (arg3 == null) {
            launchSolution = this.compute(arg);
         }
      }

      LaunchSolution launchSolution2 = launchSolution;
      LaunchSolution launchSolution3 = (LaunchSolution)CollectionsKt.firstOrNull(
         LaunchSolver.computeList(
            LaunchSolver.REF,
            arg.getNext().getSub(),
            arg.getNext().getCore(),
            JumpTemplates.REF.getList(),
            lm -> computeDoubleAlt((LaunchMode)lm),
            lm -> computeDouble((LaunchMode)lm),
            0.0,
            closedFloatingPointRange,
            false,
            arg2,
            d,
            this.computeDouble(arg),
            null,
            null,
            0,
            false,
            30880,
            null
         )
      );
      boolean flag2 = launchSolution2 != null && arg.getAlt().getDouble() < launchSolution2.getDouble_10() - launchSolution2.getDoubleCore();
      List list2 = !flag2
         ? CollectionsKt.emptyList()
         : LaunchSolver.computeList(
            LaunchSolver.REF,
            arg.getNext().getSub(),
            arg.getNext().getCore(),
            JumpTemplates.REF.getList(),
            lm -> computeDoubleAlt((LaunchMode)lm),
            lm -> computeDouble((LaunchMode)lm),
            0.0,
            closedFloatingPointRange,
            false,
            arg2,
            d,
            this.computeDouble(arg),
            null,
            null,
            0,
            false,
            30880,
            null
         );
      return CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.listOfNotNull(launchSolution2), list2), CollectionsKt.listOfNotNull(launchSolution3));
   }

   public final ClosedFloatingPointRange<Double> computeClosedFloatingPointRange(DecisionContext2 arg) {
      Stance stance = (Stance)CollectionsKt.getOrNull(arg.get().computeList(arg.getNext().getCore(), null, 2), 1);
      if (stance == null) {
         return null;
      }

      Stance stance2 = stance;
      if (Intrinsics.areEqual(stance2, arg.getNext().getCore())) {
         return null;
      }

      if (Math.hypot(stance2.getIntExtra() - arg.getNext().getCore().getIntExtra(), stance2.getInt() - arg.getNext().getCore().getInt()) < 2.0) {
         return null;
      }

      List list2 = this.computeList(new JumpDecisions.SolveKey(arg.getNext().getCore(), stance2, null, null, 0.0, Double.POSITIVE_INFINITY, null));
      if (list2.isEmpty()) {
         return null;
      }

      Iterator iter = list2.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      LaunchSolution launchSolution = (LaunchSolution)iter.next();
      boolean flag = false;
      double dVal = launchSolution.getDouble_10() - launchSolution.getDoubleCore();

      while (iter.hasNext()) {
         LaunchSolution launchSolution2 = (LaunchSolution)iter.next();
         boolean flag2 = false;
         double dVal2 = launchSolution2.getDouble_10() - launchSolution2.getDoubleCore();
         dVal = Math.min(dVal, dVal2);
      }

      Iterable items = list2;
      double dVal3 = dVal;
      iter = items.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      launchSolution = (LaunchSolution)iter.next();
      flag = false;
      dVal = launchSolution.getDouble_10() + launchSolution.getDoubleCore();

      while (iter.hasNext()) {
         LaunchSolution launchSolution3 = (LaunchSolution)iter.next();
         boolean flag3 = false;
         double dVal4 = launchSolution3.getDouble_10() + launchSolution3.getDoubleCore();
         dVal = Math.max(dVal, dVal4);
      }

      double dVal5 = dVal;
      ClosedFloatingPointRange closedFloatingPointRange2 = RangesKt.rangeTo(dVal3, dVal5);
      return REFAlt.computeClosedFloatingPointRange(closedFloatingPointRange2, 3, true);
   }

   public final LaunchSolution compute(DecisionContext2 arg) {
      CoarseEdge coarseEdge = arg.getNext();
      if (coarseEdge.getCore().getIntSub() < coarseEdge.getSub().getIntSub()) {
         return null;
      }

      double dVal = DecisionContext.computeDouble(arg);
      return dVal > VALUE_10
         ? (LaunchSolution)CollectionsKt.firstOrNull(
            LaunchSolver.computeList(
               LaunchSolver.REF,
               coarseEdge.getSub(),
               coarseEdge.getCore(),
               JumpTemplates.REF.getList(),
               lm -> computeDouble((LaunchMode)lm),
               null,
               0.0,
               null,
               false,
               null,
               0.0,
               this.computeDouble(arg),
               null,
               null,
               0,
               false,
               31728,
               null
            )
         )
         : (LaunchSolution)CollectionsKt.firstOrNull(
            this.computeList(new JumpDecisions.SolveKey(coarseEdge.getSub(), coarseEdge.getCore(), null, null, 0.0, this.computeDouble(arg), dVal))
         );
   }

   public final List<LaunchSolution> computeList(JumpDecisions.SolveKey arg) {
      List list2 = CONCURRENTHASHMAP.get(arg);
      if (list2 != null) {
         List list3 = list2;
         boolean flag = false;
         return list3;
      }

      if (CONCURRENTHASHMAP.size() > 32768) {
         CONCURRENTHASHMAP.clear();
      }

      Object obj = CONCURRENTHASHMAP.computeIfAbsent(arg, k -> computeList(arg, k));
      Intrinsics.checkNotNullExpressionValue(obj, "");
      return (List<LaunchSolution>)obj;
   }

   public final double computeDouble(DecisionContext2 arg) {
      LaunchSolution launchSolution = arg.getNext().getExt();
      return launchSolution != null ? launchSolution.getDouble_12() : Double.POSITIVE_INFINITY;
   }

   @NotNull
   public final List<Integer> computeList(@NotNull DecisionContext2 arg, @NotNull LaunchSolution arg2) {
      CoarseEdge coarseEdge;
      HorizontalPoint2 horizontalPoint2;
      HorizontalPoint2 horizontalPoint22;
      label121: {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         coarseEdge = arg.getNext();
         horizontalPoint2 = HorizontalPoint3.compute(coarseEdge.getSub());
         Via via = arg2.getExtra();
         if (via != null) {
            Via via2 = via;
            boolean flag = false;
            horizontalPoint22 = HorizontalPoint3.compute(horizontalPoint2, via2);
            if (horizontalPoint22 != null) {
               break label121;
            }
         }

         horizontalPoint22 = HorizontalPoint3.compute(coarseEdge.getCore());
      }

      HorizontalPoint2 horizontalPoint23 = horizontalPoint22;
      Pair pair = HorizontalPoint3.computePair(horizontalPoint2, horizontalPoint23);
      if (pair == null) {
         return CollectionsKt.emptyList();
      }

      Pair pair2 = pair;
      double dVal = ((Number)pair2.component1()).doubleValue();
      double dVal2 = ((Number)pair2.component2()).doubleValue();
      BallisticProfile ballisticProfile = BallisticProfile.REF.get();
      double dVal3 = ballisticProfile.computeDoubleAlt(arg2.checkAlt());
      double dVal4 = ballisticProfile.getDouble_11();
      MovementSimulationState movementSimulationState = arg.getAlt().getAlt();
      double dVal5 = movementSimulationState.getVec3dNext().x;
      double dVal6 = movementSimulationState.getVec3dNext().z;
      double dVal7 = HorizontalPoint3.computeDouble(horizontalPoint2, horizontalPoint23, movementSimulationState.getVec3d().x, movementSimulationState.getVec3d().z);
      double dVal8 = (movementSimulationState.getVec3d().x - horizontalPoint2.getDoubleExtra()) * -dVal2 + (movementSimulationState.getVec3d().z - horizontalPoint2.getDouble()) * dVal;
      double dVal9 = Math.toDegrees(Math.atan2(-(horizontalPoint23.getDoubleExtra() - horizontalPoint2.getDoubleExtra()), horizontalPoint23.getDouble() - horizontalPoint2.getDouble()));
      double dVal10 = movementSimulationState.getNext().getDoubleNext();
      double dVal11 = 0.5 * (Math.abs(dVal) + Math.abs(dVal2));
      double dVal12 = dVal11 + 0.3;
      double dVal13 = arg2.getDoubleCore() > 0.0 ? arg2.getDoubleAux() / arg2.getDoubleCore() : Double.POSITIVE_INFINITY;
      double dVal14 = 1.0 + dVal4 * (1.0 - Math.pow(0.91F, RangesKt.coerceAtLeast(arg2.getIntNext() - 1, 0))) / 0.089999974F;
      ArrayList list2 = new ArrayList();
      Integer numObj = null;

      for (int num = 0; num < 9; num++) {
         if (dVal7 > dVal12) {
            numObj = num;
            break;
         }

         double dVal15 = dVal5 * dVal + dVal6 * dVal2;
         double dVal16 = Math.min(Math.abs(dVal15 - arg2.getDouble_10()), Math.abs(dVal15 - arg2.getDouble_10() + (dVal7 - arg2.getDoubleEx()) / dVal13));
         double dVal17 = dVal8 + (dVal5 * -dVal2 + dVal6 * dVal) * dVal14 - arg2.getDoubleSub();
         boolean flag2 = arg2.getExtra() == null && Math.abs(dVal17) > dVal11 + 0.3F;
         if (dVal16 <= arg2.getDoubleCore() && !flag2) {
            double dVal18 = Math.abs(dVal7 - arg2.getDoubleEx());
            list2.add(new JumpDecisions$Part6(num, num + dVal18 / ballisticProfile.computeDouble(arg2.checkAlt()), dVal18, dVal16));
         }

         double dVal19 = Rotation.REF.computeDouble(dVal9 - dVal10);
         dVal10 += RangesKt.coerceIn(dVal19, -arg.getSub().getDoubleExtra(), arg.getSub().getDoubleExtra());
         double dVal20 = Math.toRadians(dVal10);
         double dVal21 = -Math.sin(dVal20);
         double dVal22 = Math.cos(dVal20);
         dVal5 = (dVal5 + dVal3 * dVal21) * dVal4;
         dVal6 = (dVal6 + dVal3 * dVal22) * dVal4;
         dVal7 += (dVal5 * dVal + dVal6 * dVal2) / dVal4;
         dVal8 += (dVal5 * -dVal2 + dVal6 * dVal) / dVal4;
      }

      boolean flag3 = !arg.getMain().computeNext(coarseEdge.getSub().getIntExtra(), coarseEdge.getSub().getIntSub() + 2, coarseEdge.getSub().getInt()).checkNext();
      List list3;
      if (flag3 && numObj != null) {
         Integer[] numObjArr = new Integer[]{numObj, numObj + 1};
         list3 = CollectionsKt.listOf(numObjArr);
      } else {
         list3 = CollectionsKt.emptyList();
      }

      List list4 = list3;
      if (list2.isEmpty()) {
         int num2 = DecisionContext.computeInt(arg, arg2);
         ClosedFloatingPointRange closedFloatingPointRange2 = RangesKt.rangeTo(arg2.getDouble_10() - arg2.getDoubleCore(), arg2.getDouble_10() + arg2.getDoubleCore());
         Iterable items = LISTAlt;
         boolean flag4 = false;
         Iterable items2 = items;
         ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag5 = false;

         for (Object obj : items2) {
            int num3 = ((Number)obj).intValue();
            ArrayList list6 = list5;
            boolean flag6 = false;
            list6.add(RangesKt.coerceAtLeast(num2 + num3, 0));
         }

         items = CollectionsKt.distinct(list5);
         flag4 = false;
         items2 = items;
         list5 = new ArrayList();
         flag5 = false;

         for (Object obj2 : items2) {
            int num4 = ((Number)obj2).intValue();
            boolean flag7 = false;
            ClosedFloatingPointRange closedFloatingPointRange3 = ballisticProfile.computeClosedFloatingPointRange(
               movementSimulationState.getVec3dNext().x, movementSimulationState.getVec3dNext().z, dVal, dVal2, num4, arg2.checkAlt()
            );
            if (!(((Number)closedFloatingPointRange3.getEndInclusive()).doubleValue() < ((Number)closedFloatingPointRange2.getStart()).doubleValue())
               && !(((Number)closedFloatingPointRange3.getStart()).doubleValue() > ((Number)closedFloatingPointRange2.getEndInclusive()).doubleValue())) {
               list5.add(obj2);
            }
         }

         return CollectionsKt.distinct(CollectionsKt.plus(list5, list4));
      } else {
         Iterable items3 = list2;
         boolean flag8 = false;
         items3 = CollectionsKt.sortedWith(items3, new JumpDecisions$Part5());
         flag8 = false;
         Iterable items4 = items3;
         ArrayList list7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
         boolean flag9 = false;

         for (Object obj3 : items4) {
            JumpDecisions$Part6 part6 = (JumpDecisions$Part6)obj3;
            ArrayList list8 = list7;
            boolean flag10 = false;
            list8.add(part6.getInt());
         }

         List list9 = list7;
         Iterable items5 = list2;
         boolean flag11 = false;
         Iterable items6 = CollectionsKt.sortedWith(items5, new JumpDecisions$Part3());
         boolean flag12 = false;
         Iterable items7 = items6;
         ArrayList list10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items6, 10));
         boolean flag13 = false;

         for (Object obj4 : items7) {
            JumpDecisions$Part6 part62 = (JumpDecisions$Part6)obj4;
            ArrayList list11 = list10;
            boolean flag14 = false;
            list11.add(part62.getInt());
         }

         items3 = list10;
         items4 = list2;
         boolean flag15 = false;
         items4 = CollectionsKt.sortedWith(items4, new JumpDecisions$Part());
         boolean flag16 = false;
         Iterable items8 = items4;
         ArrayList list12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items4, 10));
         boolean flag17 = false;

         for (Object obj5 : items8) {
            JumpDecisions$Part6 part63 = (JumpDecisions$Part6)obj5;
            ArrayList list13 = list12;
            boolean flag18 = false;
            list13.add(part63.getInt());
         }

         List list14 = list12;
         return CollectionsKt.distinct(
            CollectionsKt.plus(
               CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.take(list9, 2), CollectionsKt.take(items3, 2)), CollectionsKt.take(list14, 2)), list4
            )
         );
      }
   }

   @NotNull
   public final List<TrajectoryDecision> computeListAlt(@NotNull DecisionContext2 arg, @NotNull List<LaunchSolution> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      CoarseEdge coarseEdge = arg.getNext();
      double dVal = DecisionContext.computeDoubleAlt(arg);
      List<LaunchSolution> list2 = list;
      boolean flag = false;
      boolean flag2;
      if (list2 instanceof Collection && list2.isEmpty()) {
         flag2 = false;
      } else {
         label85: {
            for (Object obj : list2) {
               LaunchSolution launchSolution = (LaunchSolution)obj;
               boolean flag3 = false;
               if (REFAlt.computeDouble(dVal, DecisionContext.computeInt(arg, launchSolution), launchSolution.checkAlt()) >= REF.computeDouble(launchSolution)) {
                  flag2 = true;
                  break label85;
               }
            }

            flag2 = false;
         }
      }

      boolean flag4 = flag2;
      if (flag4) {
         return CollectionsKt.emptyList();
      }

      ArrayList<TrajectoryDecision> var7List = new ArrayList<>();

      for (LaunchSolution launchSolution2 : list) {
         Double dObj = BallisticProfile.computeDouble(REFAlt, launchSolution2.getDouble_10(), launchSolution2.checkAlt(), 0, 4, null);
         if (dObj != null) {
            double dVal2 = launchSolution2.getDoubleEx() - (dObj + 0.75);
            if (this.matches(arg, -dVal2)) {
               var7List.add(new TrajectoryDecision.RunUpLaunch(coarseEdge.getCore(), launchSolution2, dVal2, null, 0, null, null, 112, null));
            }
         } else {
            LaunchMode launchMode = launchSolution2.checkAlt() ? LaunchMode.REFAlt : LaunchMode.REFNext;
            double dVal3 = REFAlt.computeDouble(launchSolution2.checkAlt());
            ArcSample arcSample = BallisticProfile.compute(REFAlt, launchMode, dVal3, 0.0, false, 0, 0, 0.0, 120, null);
            if (arcSample != null) {
               ArcSample arcSample2 = arcSample;
               if (!(arcSample2.getDoubleNext() < this.computeDouble(launchSolution2) - 0.02)) {
                  Double dObj2 = BallisticProfile.computeDouble(REFAlt, dVal3 * 0.97, launchSolution2.checkAlt(), 0, 4, null);
                  if (dObj2 != null) {
                     double dVal4 = dObj2;
                     Iterator iter = LIST.iterator();

                     while (iter.hasNext()) {
                        double dVal5 = ((Number)iter.next()).doubleValue();
                        double dVal6 = launchSolution2.getDoubleEx() - arcSample2.getDoubleAlt() - dVal5;
                        double dVal7 = dVal6 - dVal4 - 0.75;
                        if (this.matches(arg, -dVal7)) {
                           var7List.add(new TrajectoryDecision.RunUpLaunch(coarseEdge.getCore(), launchSolution2, dVal7, dVal6, 0, null, null, 112, null));
                        }
                     }
                  }
               }
            }
         }
      }

      return CollectionsKt.take(var7List, 4);
   }

   @NotNull
   public final List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg, @NotNull List<LaunchSolution> list) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      CoarseEdge coarseEdge = arg.getNext();
      if (Math.hypot(coarseEdge.getCore().getIntExtra() - coarseEdge.getSub().getIntExtra(), coarseEdge.getCore().getInt() - coarseEdge.getSub().getInt()) < 4.0) {
         return CollectionsKt.emptyList();
      }

      MovementSimulationState movementSimulationState = arg.getAlt().getAlt();
      if (movementSimulationState.checkNext() && this.matches(arg.getMain(), movementSimulationState.getVec3d().x, coarseEdge.getSub().getIntSub(), movementSimulationState.getVec3d().z)) {
         HorizontalPoint2 horizontalPoint2 = HorizontalPoint3.compute(coarseEdge.getSub());
         ArrayList list2 = new ArrayList();

         for (LaunchSolution launchSolution : list) {
            Pair pair = this.computePair(arg, launchSolution);
            if (pair != null) {
               Pair pair2 = pair;
               double dVal = ((Number)pair2.component1()).doubleValue();
               double dVal2 = ((Number)pair2.component2()).doubleValue();
               double dVal3 = (movementSimulationState.getVec3d().x - horizontalPoint2.getDoubleExtra()) * dVal + (movementSimulationState.getVec3d().z - horizontalPoint2.getDouble()) * dVal2;
               double dVal4 = movementSimulationState.getVec3dNext().x * dVal + movementSimulationState.getVec3dNext().z * dVal2;
               double dVal5 = dVal3 - this.computeDouble(arg, movementSimulationState.getVec3d().x, movementSimulationState.getVec3d().z, -dVal, -dVal2) + 0.03;
               double dVal6 = dVal3 + this.computeDouble(arg, movementSimulationState.getVec3d().x, movementSimulationState.getVec3d().z, dVal, dVal2);
               if (!(dVal6 <= launchSolution.getDoubleEx())) {
                  double dVal7 = (HorizontalPoint3.compute(coarseEdge.getCore()).getDoubleExtra() - horizontalPoint2.getDoubleExtra()) * dVal
                     + (HorizontalPoint3.compute(coarseEdge.getCore()).getDouble() - horizontalPoint2.getDouble()) * dVal2;
                  double dVal8 = coarseEdge.getCore().getIntSub() - coarseEdge.getSub().getIntSub();
                  ArcSample arcSample = BallisticProfile.compute(REFAlt, launchSolution.getMain(), 0.0, dVal8, launchSolution.checkNext(), 0, launchSolution.getIntMain(), 0.0, 80, null);
                  if (arcSample != null) {
                     double dVal9 = arcSample.getDoubleAlt();
                     ArcSample arcSample2 = BallisticProfile.compute(REFAlt, launchSolution.getMain(), 1.0, dVal8, launchSolution.checkNext(), 0, launchSolution.getIntMain(), 0.0, 80, null);
                     if (arcSample2 != null) {
                        double dVal10 = arcSample2.getDoubleAlt();
                        ArrayList list3 = new ArrayList();
                        ArrayList list4 = new ArrayList();
                        Iterator iter = this.computeList(dVal3, dVal4, dVal5).iterator();

                        while (true) {
                           if (!iter.hasNext()) {
                              Iterable items = list3;
                              boolean flag = false;
                              Iterable items2 = CollectionsKt.take(CollectionsKt.sortedWith(items, new JumpDecisions$Part2()), 2);
                              flag = false;

                              for (Object obj : items2) {
                                 Pair pair3 = (Pair)obj;
                                 boolean flag2 = false;
                                 list2.add(pair3.getFirst());
                              }

                              Iterable items3 = list4;
                              flag = false;
                              Iterable items4 = CollectionsKt.sortedWith(items3, new JumpDecisions$Part4());
                              flag = false;
                              HashSet set = new HashSet();
                              ArrayList list5 = new ArrayList();

                              for (Object obj2 : items4) {
                                 Pair pair4 = (Pair)obj2;
                                 boolean flag3 = false;
                                 Integer numObj = ((TrajectoryDecision.RunUpLaunch)pair4.getFirst()).getInt();
                                 if (set.add(numObj)) {
                                    list5.add(obj2);
                                 }
                              }

                              Iterable items5 = CollectionsKt.take(list5, 2);
                              flag = false;

                              for (Object obj3 : items5) {
                                 Pair pair5 = (Pair)obj3;
                                 boolean flag4 = false;
                                 list2.add(pair5.getFirst());
                              }
                           }

                           double dVal11 = ((Number)iter.next()).doubleValue();

                           for (int num = 0; num < 9; num++) {
                              Double dObj = num == 0 ? null : dVal11;
                              pair = this.computePair(dVal3, dVal4, dVal11, dObj, num, dVal6, dVal5, launchSolution.checkAlt());
                              if (pair != null) {
                                 Pair pair6 = pair;
                                 double dVal12 = ((Number)pair6.component1()).doubleValue();
                                 double dVal13 = ((Number)pair6.component2()).doubleValue();
                                 double dVal14 = Math.abs(dVal12 + dVal9 + dVal13 * (dVal10 - dVal9) - dVal7);
                                 TrajectoryDecision.RunUpLaunch runUpLaunch = new TrajectoryDecision.RunUpLaunch(
                                    coarseEdge.getCore(), launchSolution, dVal11, dObj, num, dVal6, null, 64, null
                                 );
                                 if (dObj == null) {
                                    list3.add(TuplesKt.to(runUpLaunch, dVal14));
                                 } else {
                                    list4.add(TuplesKt.to(runUpLaunch, dVal14));
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         Iterable items6 = list2;
         boolean flag5 = false;
         HashSet set2 = new HashSet();
         ArrayList list6 = new ArrayList();

         for (Object obj4 : items6) {
            TrajectoryDecision.RunUpLaunch runUpLaunch2 = (TrajectoryDecision.RunUpLaunch)obj4;
            boolean flag6 = false;
            LaunchSolution launchSolution2 = runUpLaunch2.getNext();
            Object[] objArr = new Object[]{
               launchSolution2.checkAlt(),
               launchSolution2.checkNext(),
               launchSolution2.getDoubleSub(),
               launchSolution2.getDoubleEx(),
               runUpLaunch2.getDoubleAlt(),
               runUpLaunch2.getDoubleMain(),
               runUpLaunch2.getInt(),
               runUpLaunch2.getDoubleExtra()
            };
            List list7 = CollectionsKt.listOf(objArr);
            if (set2.add(list7)) {
               list6.add(obj4);
            }
         }

         return CollectionsKt.take(list6, 6);
      } else {
         return CollectionsKt.emptyList();
      }
   }

   public final double computeDouble(LaunchSolution arg) {
      return arg.getDouble_10() - arg.getDoubleCore() * 0.5;
   }

   public final boolean matches(DecisionContext2 arg, double d) {
      if (d <= 0.0) {
         return true;
      }

      CoarseEdge coarseEdge = arg.getNext();
      HorizontalPoint2 horizontalPoint2 = HorizontalPoint3.compute(coarseEdge.getSub());
      HorizontalPoint2 horizontalPoint22 = HorizontalPoint3.compute(coarseEdge.getCore());
      Pair pair = HorizontalPoint3.computePair(horizontalPoint2, horizontalPoint22);
      if (pair == null) {
         return false;
      }

      Pair pair2 = pair;
      double dVal = ((Number)pair2.component1()).doubleValue();
      double dVal2 = ((Number)pair2.component2()).doubleValue();
      CoarseVoxelView coarseVoxelView = arg.getMain();

      for (double dVal3 = 1.0; dVal3 <= d + 1.0; dVal3++) {
         int num = (int)Math.floor(horizontalPoint2.getDoubleExtra() - dVal * dVal3);
         int num2 = (int)Math.floor(horizontalPoint2.getDouble() - dVal2 * dVal3);
         if (!CoarseVoxelView2.matches(coarseVoxelView, num, coarseEdge.getSub().getIntSub(), num2)) {
            return false;
         }
      }

      return true;
   }

   public final Pair<Double, Double> computePair(DecisionContext2 arg, LaunchSolution arg2) {
      HorizontalPoint2 horizontalPoint2 = HorizontalPoint3.compute(arg.getNext().getSub());
      HorizontalPoint2 horizontalPoint22 = HorizontalPoint3.compute(arg.getNext().getCore());
      Pair pair = HorizontalPoint3.computePair(horizontalPoint2, horizontalPoint22);
      if (pair == null) {
         return null;
      }

      Pair pair2 = pair;
      double dVal = ((Number)pair2.component1()).doubleValue();
      double dVal2 = ((Number)pair2.component2()).doubleValue();
      double dVal3 = arg2.getDoubleSub();
      return HorizontalPoint3.computePair(
         horizontalPoint2, HorizontalPoint2.compute(horizontalPoint22, horizontalPoint22.getDoubleExtra() - dVal2 * dVal3, 0.0, horizontalPoint22.getDouble() + dVal * dVal3, 2, null)
      );
   }

   public final double computeDouble(DecisionContext2 arg, double d, double e, double f, double g) {
      int num = arg.getNext().getSub().getIntSub();
      double dVal = 0.0;

      while (dVal < 3.0 && matches(arg, d, f, num, e, g, dVal + 0.1)) {
         dVal += 0.1;
      }

      if (dVal >= 3.0) {
         return dVal;
      }

      double dVal2 = 0.0;
      dVal2 = dVal + 0.1;
      byte byteVal = 4;

      for (int num2 = 0; num2 < byteVal; num2++) {
         boolean flag = false;
         double dVal3 = 0.5 * (dVal + dVal2);
         if (matches(arg, d, f, num, e, g, dVal3)) {
            dVal = dVal3;
         } else {
            dVal2 = dVal3;
         }
      }

      return dVal;
   }

   public final List<Double> computeList(double d, double e, double f) {
      Double[] dObjArr = new Double[]{d};
      ArrayList list2 = CollectionsKt.arrayListOf(dObjArr);
      double dVal = 0.0;
      dVal = d;
      double dVal2 = 0.0;
      dVal2 = e;
      byte byteVal = 8;

      for (int num = 0; num < byteVal; num++) {
         boolean flag = false;
         double dVal3 = dVal2 - REFAlt.computeDoubleAlt(false);
         double dVal4 = dVal + dVal3;
         dVal2 = dVal3 * REFAlt.getDouble_11();
         if (dVal4 < f) {
            return list2;
         }

         if (dVal4 < dVal && dVal4 < d) {
            list2.add(0.5 * (dVal + dVal4));
         }

         dVal = dVal4;
      }

      return list2;
   }

   public final Pair<Double, Double> computePair(double d, double e, double f, Double double_, int i, double g, double h, boolean bl) {
      double dVal = d;
      double dVal2 = e;
      boolean flag = true;
      boolean flag2 = double_ != null;
      int num = -1;
      int num2 = 0;

      for (int num3 = 0; num3 < 80; num3++) {
         boolean flag3 = num2 == 0;
         if (flag3 && flag && dVal > f) {
            double dVal3 = dVal2 - REFAlt.computeDoubleAlt(false);
            dVal += dVal3;
            dVal2 = dVal3 * REFAlt.getDouble_11();
            if (dVal < h) {
               return null;
            }
         } else {
            flag = false;
            boolean flag4 = false;
            if (flag3) {
               if (flag2 && dVal > g) {
                  return null;
               }

               if (flag2) {
                  if (dVal2 >= 0.0) {
                     Intrinsics.checkNotNull(double_);
                     if (double_ - dVal <= dVal2 + 0.05) {
                        flag4 = true;
                        flag2 = false;
                        num = num3;
                     }
                  }
               } else if (dVal > g) {
                  return TuplesKt.to(dVal, dVal2);
               }
            }

            boolean flag5 = num < 0 || num3 - num >= i;
            if (flag3) {
               double dVal4 = dVal2 + (flag5 ? REFAlt.computeDoubleAlt(bl) : 0.0);
               dVal += dVal4;
               dVal2 = dVal4 * REFAlt.getDouble_11();
               if (flag4) {
                  num2 = COUNT_8;
               }
            } else {
               double dVal5 = dVal;
               double dVal6 = dVal2 + (flag5 ? this.computeDouble(bl) : 0.0);
               dVal += dVal6;
               dVal2 = dVal6 * 0.91F;
               if (--num2 == 0 && dVal5 > g) {
                  return null;
               }
            }
         }
      }

      return null;
   }

   public final double computeDouble(boolean bl) {
      return bl ? 0.02547999919623134 : 0.01959999994337558;
   }

   public final boolean matches(CoarseVoxelView arg, double d, int i, double e) {
      double dVal = 0.320000011920929;
      int num = (int)Math.floor(d - dVal);
      int num2 = (int)Math.floor(d + dVal);
      if (num <= num2) {
         while (true) {
            int num3 = (int)Math.floor(e - dVal);
            int num4 = (int)Math.floor(e + dVal);
            if (num3 <= num4) {
               while (true) {
                  if (!arg.computeNext(num, i, num3).checkNext() || !arg.computeNext(num, i + 1, num3).checkNext()) {
                     return false;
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

      num = (int)Math.floor(d - 0.3F);
      num2 = (int)Math.floor(d + 0.3F);
      if (num <= num2) {
         while (true) {
            int num5 = (int)Math.floor(e - 0.3F);
            int num6 = (int)Math.floor(e + 0.3F);
            if (num5 <= num6) {
               while (true) {
                  if (arg.computeDoubleAlt(num, i - 1, num5) != null) {
                     return true;
                  }

                  if (num5 == num6) {
                     break;
                  }

                  num5++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      return false;
   }

   public static final boolean matches(DecisionContext2 arg, double d, double e, int i, double f, double g, double h) {
      return REF.matches(arg.getMain(), d + e * h, i, f + g * h);
   }

   public static final double computeDoubleAlt(DecisionContext2 arg, LaunchMode arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.getAlt().getDouble();
   }

   public static final double computeDouble(DecisionContext2 arg, LaunchMode arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.getAlt().getDouble();
   }

   public static final double computeDoubleAlt(LaunchMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return REFAlt.computeDouble(arg.checkAlt());
   }

   public static final double computeDouble(LaunchMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return REFAlt.computeDouble(arg.checkAlt());
   }

   public static final double computeDouble(double d, LaunchMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return d;
   }

   public static final double computeDouble(Double double_, LaunchMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return double_;
   }

   public static final List computeList(JumpDecisions.SolveKey arg, JumpDecisions.SolveKey arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      Double dObj = arg.getDoubleExtra();
      return dObj == null
         ? LaunchSolver.computeList(
            LaunchSolver.REF,
            arg.getAlt(),
            arg.getMain(),
            JumpTemplates.REF.getList(),
            null,
            null,
            0.0,
            arg.getClosedFloatingPointRangeAlt(),
            false,
            arg.getSub(),
            arg.getDoubleNext(),
            arg.getDoubleSub(),
            null,
            null,
            0,
            false,
            30904,
            null
         )
         : LaunchSolver.computeList(
            LaunchSolver.REF,
            arg.getAlt(),
            arg.getMain(),
            JumpTemplates.REF.getList(),
            lm -> computeDouble((LaunchMode)lm),
            null,
            0.0,
            arg.getClosedFloatingPointRangeAlt(),
            false,
            arg.getSub(),
            arg.getDoubleNext(),
            arg.getDoubleSub(),
            null,
            null,
            0,
            false,
            30896,
            null
         );
   }

   public static final List computeList(Function1 function1, Object object) {
      return (List<LaunchSolution>)function1.invoke(object);
   }

   static {
      Double[] dObjArr = new Double[]{-0.35, -0.1, 0.2};
      LIST = CollectionsKt.listOf(dObjArr);
      ArcSample arcSample = BallisticProfile.compute(BallisticProfile.REF.get(), LaunchMode.REFNext, 0.0, 0.0, false, 0, 0, 0.0, 112, null);
      Intrinsics.checkNotNull(arcSample);
      COUNT_8 = arcSample.getInt();
      Integer[] numObjArr = new Integer[]{0, -1, 1};
      LISTAlt = CollectionsKt.listOf(numObjArr);
   }

   public static final class SolveKey {
      @NotNull
      public final Stance ref;
      @NotNull
      public final Stance refAlt;
      @Nullable
      public final ClosedFloatingPointRange<Double> closedFloatingPointRange;
      @Nullable
      public final Via refNext;
      public final double value;
      public final double valueAlt;
      @Nullable
      public final Double doubleVal;

      public SolveKey(
         @NotNull Stance arg,
         @NotNull Stance arg2,
         @Nullable ClosedFloatingPointRange<Double> closedFloatingPointRange,
         @Nullable Via arg3,
         double d,
         double e,
         @Nullable Double double_
      ) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.ref = arg;
         this.refAlt = arg2;
         this.closedFloatingPointRange = closedFloatingPointRange;
         this.refNext = arg3;
         this.value = d;
         this.valueAlt = e;
         this.doubleVal = double_;
      }

      @NotNull
      public final Stance getAlt() {
         return this.ref;
      }

      @NotNull
      public final Stance getMain() {
         return this.refAlt;
      }

      @Nullable
      public final ClosedFloatingPointRange<Double> getClosedFloatingPointRangeAlt() {
         return this.closedFloatingPointRange;
      }

      @Nullable
      public final Via getSub() {
         return this.refNext;
      }

      public final double getDoubleNext() {
         return this.value;
      }

      public final double getDoubleSub() {
         return this.valueAlt;
      }

      @Nullable
      public final Double getDoubleExtra() {
         return this.doubleVal;
      }

      @NotNull
      public final Stance getExtra() {
         return this.ref;
      }

      @NotNull
      public final Stance getNext() {
         return this.refAlt;
      }

      @Nullable
      public final ClosedFloatingPointRange<Double> getClosedFloatingPointRange() {
         return this.closedFloatingPointRange;
      }

      @Nullable
      public final Via get() {
         return this.refNext;
      }

      public final double getDoubleMain() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }

      @Nullable
      public final Double getDouble() {
         return this.doubleVal;
      }

      @NotNull
      public final JumpDecisions.SolveKey compute(
         @NotNull Stance arg,
         @NotNull Stance arg2,
         @Nullable ClosedFloatingPointRange<Double> closedFloatingPointRange,
         @Nullable Via arg3,
         double d,
         double e,
         @Nullable Double double_
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         return new JumpDecisions.SolveKey(arg, arg2, closedFloatingPointRange, arg3, d, e, double_);
      }

      public static JumpDecisions.SolveKey compute(
         JumpDecisions.SolveKey arg,
         Stance arg2,
         Stance arg3,
         ClosedFloatingPointRange closedFloatingPointRange,
         Via arg4,
         double d,
         double e,
         Double double_,
         int i,
         Object object
      ) {
         if ((i & 1) != 0) {
            arg2 = arg.ref;
         }

         if ((i & 2) != 0) {
            arg3 = arg.refAlt;
         }

         if ((i & 4) != 0) {
            closedFloatingPointRange = arg.closedFloatingPointRange;
         }

         if ((i & 8) != 0) {
            arg4 = arg.refNext;
         }

         if ((i & 16) != 0) {
            d = arg.value;
         }

         if ((i & 32) != 0) {
            e = arg.valueAlt;
         }

         if ((i & 64) != 0) {
            double_ = arg.doubleVal;
         }

         return arg.compute(arg2, arg3, closedFloatingPointRange, arg4, d, e, double_);
      }

      @NotNull
      @Override
      public String toString() {
         return "SolveKey(from="
            + this.ref
            + ", to="
            + this.refAlt
            + ", exitSpeedWindow="
            + this.closedFloatingPointRange
            + ", via="
            + this.refNext
            + ", landingShift="
            + this.value
            + ", headroom="
            + this.valueAlt
            + ", maxEntrySpeed="
            + this.doubleVal
            + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ref.hashCode();
         num = num * 31 + this.refAlt.hashCode();
         num = num * 31 + (this.closedFloatingPointRange == null ? 0 : this.closedFloatingPointRange.hashCode());
         num = num * 31 + (this.refNext == null ? 0 : this.refNext.hashCode());
         num = num * 31 + Double.hashCode(this.value);
         num = num * 31 + Double.hashCode(this.valueAlt);
         return num * 31 + (this.doubleVal == null ? 0 : this.doubleVal.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof JumpDecisions.SolveKey solveKey)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ref, solveKey.ref)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refAlt, solveKey.refAlt)) {
            return false;
         } else if (!Intrinsics.areEqual(this.closedFloatingPointRange, solveKey.closedFloatingPointRange)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refNext, solveKey.refNext)) {
            return false;
         } else if (Double.compare(this.value, solveKey.value) != 0) {
            return false;
         } else {
            return Double.compare(this.valueAlt, solveKey.valueAlt) != 0 ? false : Intrinsics.areEqual(this.doubleVal, solveKey.doubleVal);
         }
      }
   }
}
