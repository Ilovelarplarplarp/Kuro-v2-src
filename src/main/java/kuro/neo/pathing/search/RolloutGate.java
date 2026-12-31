package kuro.neo.pathing.search;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.control.Toggling;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.physics.FallLimits2;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.physics.SimulationEnvironment2;
import kuro.neo.pathing.rollout.RolloutEvaluator;
import kuro.neo.pathing.rollout.RolloutVerdict;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import kuro.neo.pathing.rollout.TrajectoryRolloutEngine;
import kuro.neo.pathing.world.CoarseVoxelView2;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class RolloutGate {
   @NotNull
   public final PlayerPhysicsProfile fe;
   @NotNull
   public final SnapshotSimulationEnvironment ff;
   @NotNull
   public final MotionConstraints fg;
   @NotNull
   public final RouteState fh;

   public RolloutGate(@NotNull PlayerPhysicsProfile arg, @NotNull SnapshotSimulationEnvironment arg2, @NotNull MotionConstraints arg3, @NotNull RouteState arg4) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      this.fe = arg;
      this.ff = arg2;
      this.fg = arg3;
      this.fh = arg4;
   }

   @NotNull
   public final PlayerPhysicsProfile get() {
      return this.fe;
   }

   @NotNull
   public final GatedRollout compute(
      @NotNull MovementSimulationState arg,
      @NotNull List<HorizontalPoint2> list,
      @NotNull ControlProgram arg2,
      int i,
      double d,
      @NotNull SnapshotSimulationEnvironment arg3
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      RolloutEvaluator rolloutEvaluator = new RolloutEvaluator(
         arg, list, this.fh.getAlt(), this.fg, false, d, v -> matches(arg3, (Vec3d)v), st -> matches(arg3, (MovementSimulationState)st), st -> compute(arg3, (MovementSimulationState)st), b -> matches(arg3, (Box)b), 16, null
      );
      ObjectRef objectRef3 = new ObjectRef();
      ObjectRef objectRef4 = new ObjectRef();
      IntRef intRef2 = new IntRef();
      intRef2.element = -1;
      TrajectoryRollout trajectoryRollout = TrajectoryRolloutEngine.compute(TrajectoryRolloutEngine.REF, arg, this.fe, arg3, arg2, i, null, f -> matches(rolloutEvaluator, arg2, intRef2, objectRef3, objectRef4, (SimulatedTrajectoryFrame)f), 32, null);
      if (objectRef3.element == null && objectRef4.element == null && intRef2.element >= 0 && intRef2.element == CollectionsKt.getLastIndex(trajectoryRollout.getListNext())) {
         objectRef3.element = intRef2.element;
      }

      TrajectoryDiagnostic trajectoryDiagnostic;
      if (objectRef3.element != null) {
         trajectoryDiagnostic = null;
      } else {
         trajectoryDiagnostic = (TrajectoryDiagnostic)objectRef4.element;
         if ((TrajectoryDiagnostic)objectRef4.element == null) {
            trajectoryDiagnostic = rolloutEvaluator.compute(trajectoryRollout);
         }
      }

      TrajectoryDiagnostic trajectoryDiagnostic2 = trajectoryDiagnostic;
      return new GatedRollout(trajectoryRollout, (Integer)objectRef3.element, objectRef4.element != null, trajectoryDiagnostic2);
   }

   public static GatedRollout compute(
      RolloutGate arg, MovementSimulationState arg2, List list, ControlProgram arg3, int i, double d, SnapshotSimulationEnvironment arg4, int j, Object object
   ) {
      if ((j & 16) != 0) {
         d = 0.0;
      }

      if ((j & 32) != 0) {
         arg4 = arg.ff;
      }

      return arg.compute(arg2, list, arg3, i, d, arg4);
   }

   public static final boolean matches(SnapshotSimulationEnvironment arg, Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      return CoarseVoxelView2.matches(arg, vec3d);
   }

   public static final boolean matches(SnapshotSimulationEnvironment arg, MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return SimulationEnvironment2.matches(arg, arg2);
   }

   public static final FallRule compute(SnapshotSimulationEnvironment arg, MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return FallLimits2.compute(arg, arg2);
   }

   public static final boolean matches(SnapshotSimulationEnvironment arg, Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      return arg.matchesAlt(box);
   }

   public static final boolean matches(
      RolloutEvaluator arg, ControlProgram arg2, IntRef intRef, ObjectRef objectRef, ObjectRef objectRef2, SimulatedTrajectoryFrame arg3
   ) {
      Intrinsics.checkNotNullParameter(arg3, "");
      RolloutVerdict rolloutVerdict = arg.compute(arg3.getInt(), arg3.getAlt());
      boolean flag;
      if (rolloutVerdict instanceof RolloutVerdict.Stopped) {
         if ((arg2 instanceof Toggling ? (Toggling)arg2 : null) != null
            ? (arg2 instanceof Toggling ? (Toggling)arg2 : null).matches(((RolloutVerdict.Stopped)rolloutVerdict).getInt())
            : false) {
            intRef.element = arg3.getInt();
            flag = false;
         } else {
            objectRef.element = ((RolloutVerdict.Stopped)rolloutVerdict).getInt();
            flag = true;
         }
      } else if (rolloutVerdict instanceof RolloutVerdict.Failed) {
         objectRef2.element = ((RolloutVerdict.Failed)rolloutVerdict).getAlt();
         flag = true;
      } else {
         if (!(rolloutVerdict instanceof RolloutVerdict.ContinueType)) {
            throw new NoWhenBranchMatchedException();
         }

         flag = false;
      }

      return flag;
   }
}
