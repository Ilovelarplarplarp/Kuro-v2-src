package kuro.neo.pathing.actions.families.jump;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.DecisionPrice;
import kuro.neo.pathing.actions.LaunchTrigger;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.RunUpLaunchProgram;
import kuro.neo.pathing.actions.control.SegmentFollowerProgram;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.launch.AirPlan;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;

public final class JumpMovement implements Movement {
   @NotNull
   public static final JumpMovement REF = new JumpMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getText_10();
   public static final int COUNT = 50;
   public static final int COUNTAlt = 10;
   public static final int COUNTNext = 12;
   public static final double VALUE = 1.0;
   public static final double VALUEAlt = 0.08;
   public static final double VALUENext = 0.75;

   @NotNull
   @Override
   public String getText() {
      return TEXT;
   }

   @NotNull
   @Override
   public List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return JumpTemplates.REF.computeList(arg);
   }

   @Override
   public boolean matches(@NotNull CoarseEdge arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getCore().getIntSub() >= arg.getSub().getIntSub()
         && !MovementId.REF.getSet().contains(MovementId.compute(arg.getText()))
         && !MovementId.matches(arg.getText(), MovementId.REF.getText_13());
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Collection coll = JumpDecisions.REF.computeList(arg);
      boolean flag = false;
      Collection coll2 = coll;
      ArrayList list = new ArrayList();
      boolean flag2 = false;

      for (Object obj : coll2) {
         LaunchSolution launchSolution = (LaunchSolution)obj;
         boolean flag3 = false;
         if (arg.getSub().getList().contains(launchSolution.checkAlt())) {
            list.add(obj);
         }
      }

      coll = list;
      flag = false;
      coll2 = new HashSet();
      list = new ArrayList();

      for (Object obj2 : coll) {
         LaunchSolution launchSolution2 = (LaunchSolution)obj2;
         boolean flag4 = false;
         Triple triple = new Triple(launchSolution2.getMain(), TuplesKt.to(launchSolution2.getDoubleEx(), launchSolution2.getDoubleSub()), launchSolution2.getExtra());
         if (coll2.add(triple)) {
            list.add(obj2);
         }
      }

      coll = list;
      flag = false;
      List list2 = CollectionsKt.sortedWith(coll, new JumpMovement$Part());
      Iterable items = list2;
      boolean flag5 = false;
      Iterable items2 = items;
      ArrayList list3 = new ArrayList();
      boolean flag6 = false;

      for (Object obj3 : items2) {
         LaunchSolution launchSolution3 = (LaunchSolution)obj3;
         boolean flag7 = false;
         Iterable items3 = JumpDecisions.REF.computeList(arg, launchSolution3);
         boolean flag8 = false;
         Iterable items4 = items3;
         ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
         boolean flag9 = false;

         for (Object obj4 : items4) {
            int num = ((Number)obj4).intValue();
            ArrayList list5 = list4;
            boolean flag10 = false;
            list5.add(new TrajectoryDecision.Launch(arg.getNext().getCore(), num, launchSolution3, null, 8, null));
         }

         ArrayList list6 = list4;
         CollectionsKt.addAll(list3, list6);
      }

      coll = list3;
      coll2 = list2;
      boolean flag11 = false;
      Iterable items5 = coll2;
      ArrayList list7 = new ArrayList();
      boolean flag12 = false;

      for (Object obj5 : items5) {
         LaunchSolution launchSolution4 = (LaunchSolution)obj5;
         boolean flag13 = false;
         if (launchSolution4.getExtra() == null) {
            list7.add(obj5);
         }
      }

      List list8 = list7;
      List list9 = JumpDecisions.REF.computeListAlt(arg, list8);
      return !arg.check() ? CollectionsKt.plus(coll, list9) : CollectionsKt.plus(CollectionsKt.plus(coll, list9), JumpDecisions.REF.computeList(arg, list8));
   }

   @NotNull
   @Override
   public DecisionPrice compute(@NotNull TrajectoryDecision arg, @NotNull DecisionContext2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      LaunchSolution launchSolution = arg instanceof TrajectoryDecision.RunUpLaunch
         ? ((TrajectoryDecision.RunUpLaunch)arg).getNext()
         : ((TrajectoryDecision.Launch)arg).getNext();
      double dVal = 1.0 - RangesKt.coerceIn(launchSolution.getDoubleCore() / 0.08, 0.0, 1.0);
      DecisionPrice decisionPrice = new DecisionPrice(0.0, Math.max(dVal, DecisionContext.computeDouble(arg2, launchSolution)), 1, null);
      return !(arg instanceof TrajectoryDecision.RunUpLaunch) ? decisionPrice : decisionPrice.compute(new DecisionPrice(this.computeInt(arg), 0.75));
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      if (trajectoryDecision instanceof TrajectoryDecision.RunUpLaunch) {
         HorizontalPoint2 horizontalPoint2 = HorizontalPoint3.compute(arg.getNext().getMain());
         HorizontalPoint2 horizontalPoint22 = this.compute(
            HorizontalPoint3.compute(((TrajectoryDecision.RunUpLaunch)trajectoryDecision).getAlt()), horizontalPoint2, ((TrajectoryDecision.RunUpLaunch)trajectoryDecision).getNext().getDoubleSub()
         );
         return new RunUpLaunchProgram(
            horizontalPoint2,
            horizontalPoint22,
            ((TrajectoryDecision.RunUpLaunch)trajectoryDecision).getNext(),
            ((TrajectoryDecision.RunUpLaunch)trajectoryDecision).getDoubleAlt(),
            ((TrajectoryDecision.RunUpLaunch)trajectoryDecision).getDoubleMain(),
            ((TrajectoryDecision.RunUpLaunch)trajectoryDecision).getInt(),
            ((TrajectoryDecision.RunUpLaunch)trajectoryDecision).getDoubleExtra(),
            arg.getAlt().get()
         );
      }

      Intrinsics.checkNotNull(trajectoryDecision);
      TrajectoryDecision.Launch launch2 = (TrajectoryDecision.Launch)trajectoryDecision;
      LaunchSolution launchSolution = launch2.getNext();
      Stance stance = launch2.getAlt();
      List list;
      if (launchSolution.getDoubleSub() != 0.0) {
         HorizontalPoint2 horizontalPoint23 = HorizontalPoint3.compute(arg.getNext().getMain());
         Iterable items = arg.getList();
         boolean flag = false;
         Iterable items2 = items;
         ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag2 = false;

         for (Object obj : items2) {
            HorizontalPoint2 horizontalPoint24 = (HorizontalPoint2)obj;
            ArrayList list3 = list2;
            boolean flag3 = false;
            list3.add(
               horizontalPoint24.getDoubleExtra() == stance.getIntExtra() + 0.5 && horizontalPoint24.getDouble() == stance.getInt() + 0.5
                  ? REF.compute(horizontalPoint24, horizontalPoint23, launchSolution.getDoubleSub())
                  : horizontalPoint24
            );
         }

         list = list2;
      } else {
         list = arg.getList();
      }

      List list4 = list;
      list = list4;
      boolean flag4 = launchSolution.checkAlt();
      byte byteVal = 1;
      LaunchTrigger launchTrigger = arg.getMain();
      Turning turning = arg.getAlt().get();
      boolean flag5 = false;
      int num = launchSolution.getInt();
      AirPlan airPlan = arg.check() ? null : AirPlan.REF.compute(arg.getNext().getMain(), stance, launchSolution, launchSolution.getDoubleSub());
      boolean flag6 = false;
      Via via = launchSolution.getExtra();
      HorizontalPoint2 horizontalPoint25;
      if (via != null) {
         Via via2 = via;
         boolean flag7 = false;
         AirPlan airPlan2 = airPlan;
         int num2 = num;
         boolean flag8 = false;
         Turning turning2 = turning;
         LaunchTrigger launchTrigger2 = launchTrigger;
         byte byteVal2 = 1;
         boolean flag9 = flag4;
         List list5 = list4;
         boolean flag10 = false;
         HorizontalPoint2 horizontalPoint26 = HorizontalPoint3.compute((HorizontalPoint2)CollectionsKt.first(list4), via2);
         list = list5;
         flag4 = flag9;
         byteVal = byteVal2;
         launchTrigger = launchTrigger2;
         turning = turning2;
         flag5 = flag8;
         num = num2;
         airPlan = airPlan2;
         flag6 = flag7;
         horizontalPoint25 = horizontalPoint26;
      } else {
         horizontalPoint25 = null;
      }

      Object obj2 = null;
      short shortVal = 288;
      HorizontalPoint2 horizontalPoint27 = horizontalPoint25;
      boolean flag11 = flag6;
      AirPlan airPlan3 = airPlan;
      int num3 = num;
      boolean flag12 = flag5;
      Turning turning3 = turning;
      LaunchTrigger launchTrigger3 = launchTrigger;
      byte byteVal3 = byteVal;
      boolean flag13 = flag4;
      List list6 = list;
      return new SegmentFollowerProgram(list6, flag13, byteVal3, launchTrigger3, turning3, flag12, num3, airPlan3, flag11, horizontalPoint27, shortVal, (DefaultConstructorMarker)obj2);
   }

   public final HorizontalPoint2 compute(HorizontalPoint2 arg, HorizontalPoint2 arg2, double d) {
      if (d == 0.0) {
         return arg;
      }

      Pair pair = HorizontalPoint3.computePair(arg2, arg);
      if (pair == null) {
         return arg;
      }

      Pair pair2 = pair;
      double dVal = ((Number)pair2.component1()).doubleValue();
      double dVal2 = ((Number)pair2.component2()).doubleValue();
      return HorizontalPoint2.compute(arg, arg.getDoubleExtra() - dVal2 * d, 0.0, arg.getDouble() + dVal * d, 2, null);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getNext();
      if (trajectoryDecision instanceof TrajectoryDecision.RunUpLaunch) {
         if (!arg.check()) {
            return false;
         }

         HorizontalPoint2 horizontalPoint2 = HorizontalPoint3.compute(arg.getSub().getMain());
         HorizontalPoint2 horizontalPoint22 = HorizontalPoint3.compute(((TrajectoryDecision.RunUpLaunch)trajectoryDecision).getAlt());
         double dVal = HorizontalPoint3.computeDouble(horizontalPoint2, horizontalPoint22, arg.getAlt().getVec3d().x, arg.getAlt().getVec3d().z);
         return dVal > ((TrajectoryDecision.RunUpLaunch)trajectoryDecision).getNext().getDoubleEx() + 1.0;
      } else {
         LaunchTrigger launchTrigger = arg.getMain();
         return (launchTrigger != null ? launchTrigger.check() : false) && arg.check();
      }
   }

   @Override
   public int computeInt(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision.RunUpLaunch runUpLaunch = arg instanceof TrajectoryDecision.RunUpLaunch ? (TrajectoryDecision.RunUpLaunch)arg : null;
      if ((arg instanceof TrajectoryDecision.RunUpLaunch ? (TrajectoryDecision.RunUpLaunch)arg : null) == null) {
         return 0;
      }

      TrajectoryDecision.RunUpLaunch runUpLaunch2 = runUpLaunch;
      double dVal = RangesKt.coerceAtLeast(-runUpLaunch2.getDoubleAlt(), 0.0) * 10;
      int num = runUpLaunch2.getDoubleMain() != null ? 12 : 0;
      return 50 + (int)dVal + num + runUpLaunch2.getNext().getIntNext();
   }
}
