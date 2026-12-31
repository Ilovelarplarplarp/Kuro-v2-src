package kuro.neo.pathing.actions.families;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.DecisionPrice;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.FallProgram;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.launch.FallReach;
import kuro.neo.pathing.launch.LaunchMode;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.launch.LaunchSolver;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import org.jetbrains.annotations.NotNull;

public final class FallMovement implements Movement {
   @NotNull
   public static final FallMovement REF = new FallMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getTextSub();
   public static final int COUNT = 4;
   public static final int COUNTAlt = 1;
   public static final double VALUE = 1.0;
   public static final int COUNTNext = 30;

   @NotNull
   @Override
   public String getText() {
      return TEXT;
   }

   @NotNull
   @Override
   public List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return CollectionsKt.emptyList();
   }

   @Override
   public boolean matches(@NotNull SimpleMoveOptions arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.check();
   }

   @Override
   public boolean check() {
      return true;
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseEdge coarseEdge = arg.getNext();
      CoarseVoxelView coarseVoxelView = arg.getMain();
      Stance stance = coarseEdge.getSub();
      Stance stance2 = coarseEdge.getCore();
      if (coarseVoxelView.compute(stance.getIntExtra(), stance.getIntSub(), stance.getInt()) == Medium.tB) {
         return CollectionsKt.listOf(
            new TrajectoryDecision.Dive(
               stance2,
               null,
               false,
               false,
               !DiveMovement.REF.matchesSub(coarseVoxelView, stance2.getIntExtra(), stance2.getIntSub(), stance2.getInt()),
               stance2,
               stance.getIntSub() - stance2.getIntSub(),
               14,
               null
            )
         );
      }

      boolean flag = coarseVoxelView.compute(stance2.getIntExtra(), stance2.getIntSub(), stance2.getInt()) == Medium.tB;
      double dVal = stance.getIntSub() + coarseVoxelView.computeDouble(stance.getIntExtra(), stance.getIntSub() - 1, stance.getInt());
      double dVal2 = flag ? stance2.getIntSub() + 1.0 : stance2.getIntSub() + coarseVoxelView.computeDouble(stance2.getIntExtra(), stance2.getIntSub() - 1, stance2.getInt());
      double dVal3 = dVal2 - dVal;
      int num = flag ? this.computeInt(arg) : 0;
      Iterable items = (Iterable)LaunchMode.getEnumEntries();
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         LaunchMode launchMode = (LaunchMode)obj;
         boolean flag4 = false;
         if (arg.getSub().getList().contains(launchMode.checkAlt())) {
            list.add(obj);
         }
      }

      List list2 = list;
      double dVal4 = DecisionContext.computeDouble(arg);
      boolean flag5 = flag && this.matches(arg);
      Iterable items3 = LaunchSolver.computeList(
         LaunchSolver.REF,
         stance,
         stance2,
         list2,
         lm -> computeDouble(dVal4, (LaunchMode)lm),
         lm -> computeDoubleAlt(dVal4, (LaunchMode)lm),
         dVal3,
         null,
         false,
         null,
         0.0,
         0.0,
         null,
         null,
         1200,
         false,
         24512,
         null
      );
      boolean flag6 = false;
      Iterable items4 = items3;
      ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
      boolean flag7 = false;

      for (Object obj2 : items4) {
         LaunchSolution launchSolution = (LaunchSolution)obj2;
         ArrayList list4 = list3;
         boolean flag8 = false;
         FallReach.Plunge plunge;
         if (!flag) {
            plunge = null;
         } else {
            FallReach.Flight flight = FallReach.REF.compute(launchSolution.checkMain(), -dVal3);
            if (flight != null) {
               FallReach.Flight flight2 = flight;
               boolean flag9 = false;
               plunge = FallReach.REF.computeAlt(flight2.getDoubleAlt(), num);
            } else {
               plunge = null;
            }
         }

         FallReach.Plunge plunge2 = plunge;
         list4.add(
            new TrajectoryDecision.Fall(stance2, launchSolution, flag, plunge2 != null ? plunge2.getDouble() : 0.0, plunge2 != null ? plunge2.getInt() : 0, null, flag5, 32, null)
         );
      }

      List list5 = list3;
      if (flag && list5.isEmpty()) {
         Iterable items5 = arg.getSub().getList();
         flag6 = false;
         items4 = items5;
         list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items5, 10));
         flag7 = false;

         for (Object obj3 : items4) {
            boolean flag10 = (Boolean)obj3;
            ArrayList list6 = list3;
            boolean flag11 = false;
            list6.add(new TrajectoryDecision.Swim(stance2, flag10, MovementId.REF.getTextAux(), null, false, 24, null));
         }

         return list3;
      } else {
         return list5;
      }
   }

   public final boolean matches(DecisionContext2 arg) {
      Stance stance = arg.getNext().getSub();
      Stance stance2 = arg.getNext().getCore();
      double dVal = Math.hypot(stance2.getIntExtra() - stance.getIntExtra(), stance2.getInt() - stance.getInt());
      if (dVal == 0.0) {
         return false;
      }

      int num = (int)Math.floor(stance2.getIntExtra() + 0.5 + (stance2.getIntExtra() - stance.getIntExtra()) / dVal);
      int num2 = (int)Math.floor(stance2.getInt() + 0.5 + (stance2.getInt() - stance.getInt()) / dVal);
      return arg.getMain().compute(num, stance2.getIntSub(), num2) == Medium.tB;
   }

   public final int computeInt(DecisionContext2 arg) {
      Stance stance = arg.getNext().getCore();
      int num = 0;

      while (num < 5 && arg.getMain().compute(stance.getIntExtra(), stance.getIntSub() - num, stance.getInt()) == Medium.tB) {
         num++;
      }

      return num;
   }

   @NotNull
   @Override
   public DecisionPrice compute(@NotNull TrajectoryDecision arg, @NotNull DecisionContext2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      TrajectoryDecision.Fall fall = (TrajectoryDecision.Fall)arg;
      return new DecisionPrice(0.0, fall.check() ? 0.0 : DecisionContext.computeDouble(arg2, fall.getNext()), 1, null);
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      Intrinsics.checkNotNull(trajectoryDecision);
      return new FallProgram((TrajectoryDecision.Fall)trajectoryDecision, arg);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!arg.check()) {
         return false;
      } else {
         TrajectoryDecision trajectoryDecision = arg.getNext();
         Intrinsics.checkNotNull(trajectoryDecision);
         TrajectoryDecision.Fall fall = (TrajectoryDecision.Fall)trajectoryDecision;
         Stance stance = fall.getAlt();
         if (Math.abs(arg.get().getIntExtra() - stance.getIntExtra()) > 1 || Math.abs(arg.get().getInt() - stance.getInt()) > 1) {
            return false;
         } else {
            return !fall.check()
               ? arg.get().getIntSub() == stance.getIntSub() && arg.getAlt().checkNext()
               : arg.getAlt().checkExtra()
                  && arg.get().getIntSub() <= stance.getIntSub()
                  && arg.get().getIntSub() >= stance.getIntSub() - (int)Math.ceil(fall.getDouble());
         }
      }
   }

   @Override
   public double computeDouble(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision.Fall fall = (TrajectoryDecision.Fall)arg;
      return fall.check() ? fall.getDouble() + 1.0 : 0.0;
   }

   @Override
   public int computeInt(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision.Fall fall = (TrajectoryDecision.Fall)arg;
      return fall.getNext().getIntNext() + fall.getIntAlt() + 30;
   }

   public static final double computeDouble(double d, LaunchMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return d;
   }

   public static final double computeDoubleAlt(double d, LaunchMode arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return d;
   }
}
