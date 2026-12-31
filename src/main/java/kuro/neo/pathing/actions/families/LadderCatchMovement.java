package kuro.neo.pathing.actions.families;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CellCondition;
import kuro.neo.pathing.actions.CellPredicate;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.LaunchTrigger;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.actions.StanceRules;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.SegmentFollowerProgram;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.launch.AirPlan;
import kuro.neo.pathing.launch.LaunchMode;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.launch.LaunchSolver;
import org.jetbrains.annotations.NotNull;

public final class LadderCatchMovement implements Movement {
   @NotNull
   public static final LadderCatchMovement REF = new LadderCatchMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getText();
   public static final int COUNT = 2;
   public static final double VALUE = 1.0E-9;
   public static final double VALUEAlt = Math.hypot(2.0, 2.0);
   public static final double VALUENext = Math.hypot(3.0, 1.0);
   public static final double VALUEMain = Math.hypot(3.0, 3.0);
   public static final int COUNTAlt = -2;
   public static final int COUNTNext = 1;

   @NotNull
   @Override
   public String getText() {
      return TEXT;
   }

   @NotNull
   @Override
   public List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list = CollectionsKt.createListBuilder();
      List list2 = list;
      boolean flag = false;
      SimpleMoveOptions simpleMoveOptions = arg.getAlt();
      if (simpleMoveOptions.check_16()) {
         int num = Math.max(simpleMoveOptions.getIntNext(), 2);
         int num2 = -num;
         if (num2 <= num) {
            while (true) {
               int num3 = -num;
               if (num3 <= num) {
                  while (true) {
                     if (Math.max(Math.abs(num2), Math.abs(num3)) >= 2
                        && (num2 == 0 || num3 == 0 || simpleMoveOptions.check_20())
                        && (Math.abs(num2) == Math.abs(num3) || num2 == 0 || num3 == 0 || simpleMoveOptions.checkExt())) {
                        double dVal = Math.hypot(Math.abs(num2) - 1, Math.abs(num3) - 1);

                        for (int num4 = -2; num4 < 2; num4++) {
                           if (!(dVal > REF.computeDouble(num4, simpleMoveOptions.check_18()) + 1.0E-9)) {
                              Double dObj = arg.get().computeDouble(Math.hypot(num2, num3), num4);
                              if (dObj != null) {
                                 double dVal2 = dObj;
                                 String str = REF.getText();
                                 CellCondition[] cellConditionArr = new CellCondition[]{
                                    new CellCondition(num2, num4, num3, CellPredicate.REF.get_12()),
                                    new CellCondition(num2, num4 + 1, num3, CellPredicate.REF.getEx())
                                 };
                                 List list3 = CollectionsKt.plus(CollectionsKt.listOf(cellConditionArr), StanceRules.REF.computeList(num2, Math.max(0, num4), num3, true));
                                 CellPredicate cellPredicate = CellPredicate.REF.get();
                                 MotionTemplate.ArcSpec arcSpec = new MotionTemplate.ArcSpec(null, null, 0, null, false, null, false, 127, null);
                                 list2.add(new TemplateSpec(num2, num4, num3, str, dVal2, list3, arcSpec, null, null, cellPredicate, 0.0, 1408, null));
                              }
                           }
                        }
                     }

                     if (num3 == num) {
                        break;
                     }

                     num3++;
                  }
               }

               if (num2 == num) {
                  break;
               }

               num2++;
            }
         }
      }

      return CollectionsKt.build(list);
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseEdge coarseEdge = arg.getNext();
      double dVal = DecisionContext.computeDouble(arg);
      List list = LaunchSolver.computeList(
         LaunchSolver.REF,
         coarseEdge.getSub(),
         coarseEdge.getCore(),
         null,
         lm -> computeDouble(dVal, (LaunchMode)lm),
         null,
         0.0,
         null,
         true,
         null,
         0.0,
         0.0,
         null,
         null,
         0,
         false,
         32628,
         null
      );
      LaunchSolution[] launchSolutionArr = new LaunchSolution[]{(LaunchSolution)CollectionsKt.firstOrNull(list), coarseEdge.getExt()};
      Iterable items = CollectionsKt.plus(CollectionsKt.listOfNotNull(launchSolutionArr), CollectionsKt.drop(list, 1));
      boolean flag = false;
      HashSet set = new HashSet();
      ArrayList list2 = new ArrayList();

      for (Object obj : items) {
         LaunchSolution launchSolution = (LaunchSolution)obj;
         boolean flag2 = false;
         Pair pair = TuplesKt.to(launchSolution.getMain(), launchSolution.getDoubleEx());
         if (set.add(pair)) {
            list2.add(obj);
         }
      }

      ArrayList list3 = list2;
      flag = false;
      Iterable items2 = list3;
      list2 = new ArrayList();
      boolean flag3 = false;

      for (Object obj2 : items2) {
         LaunchSolution launchSolution2 = (LaunchSolution)obj2;
         boolean flag4 = false;
         if (arg.getSub().getList().contains(launchSolution2.checkAlt())) {
            list2.add(obj2);
         }
      }

      List list4 = list2;
      Iterable items3 = list4;
      flag = false;
      items2 = items3;
      list2 = new ArrayList();
      flag3 = false;

      for (Object obj3 : items2) {
         LaunchSolution launchSolution3 = (LaunchSolution)obj3;
         boolean flag5 = false;
         Iterable items4 = REF.computeList(arg, launchSolution3);
         boolean flag6 = false;
         Iterable items5 = items4;
         ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items4, 10));
         boolean flag7 = false;

         for (Object obj4 : items5) {
            int num = ((Number)obj4).intValue();
            ArrayList list6 = list5;
            boolean flag8 = false;
            list6.add(new TrajectoryDecision.Launch(coarseEdge.getCore(), num, launchSolution3, REF.getText(), null));
         }

         ArrayList list7 = list5;
         CollectionsKt.addAll(list2, list7);
      }

      return list2;
   }

   public final List<Integer> computeList(DecisionContext2 arg, LaunchSolution arg2) {
      int num = DecisionContext.computeInt(arg, arg2);
      if (num == 0) {
         return CollectionsKt.listOf(0);
      }

      Integer[] numObjArr = new Integer[]{num, num - 1, num + 1};
      return CollectionsKt.listOf(numObjArr);
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      Intrinsics.checkNotNull(trajectoryDecision);
      TrajectoryDecision.Launch launch2 = (TrajectoryDecision.Launch)trajectoryDecision;
      AirPlan airPlan = AirPlan.REF.compute(arg.getNext().getMain(), launch2.getAlt(), launch2.getNext(), 0.0);
      return new SegmentFollowerProgram(arg.getList(), launch2.getNext().checkAlt(), 1, arg.getMain(), arg.getAlt().get(), false, 0, airPlan, true, null, 608, null);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      LaunchTrigger launchTrigger = arg.getMain();
      return (launchTrigger != null ? launchTrigger.check() : true) && Intrinsics.areEqual(arg.get(), arg.getNext().getAlt());
   }

   @Override
   public boolean check() {
      return true;
   }

   @Override
   public double computeDouble(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return 1.0;
   }

   public final double computeDouble(int i, boolean bl) {
      return i >= 1 ? VALUEAlt : (i < 0 && bl ? VALUEMain : VALUENext);
   }

   public static final double computeDouble(double d, LaunchMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return d;
   }
}
