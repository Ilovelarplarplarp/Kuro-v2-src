package kuro.neo.pathing.rollout;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.SimulationEnvironmentException;
import kuro.neo.pathing.physics.SimulationSnapshotOutOfBoundsException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RolloutEvaluator {
   @NotNull
   public final HorizontalPoint2 ref;
   @NotNull
   public final MotionConstraints refAlt;
   public final boolean flag;
   @NotNull
   public final Function1<Vec3d, Boolean> function1;
   @NotNull
   public final Function1<MovementSimulationState, Boolean> function1Alt;
   @NotNull
   public final Function1<MovementSimulationState, FallRule> function1Next;
   @NotNull
   public final Function1<Box, Boolean> function1Main;
   public double value;
   public final int count;
   @NotNull
   public MovementSimulationState refNext;
   public double valueAlt;
   public int countAlt;
   @Nullable
   public TrajectoryDiagnostic refMain;

   public RolloutEvaluator(
      @NotNull MovementSimulationState arg,
      @NotNull List<HorizontalPoint2> list,
      @NotNull HorizontalPoint2 arg2,
      @NotNull MotionConstraints arg3,
      boolean bl,
      double d,
      @NotNull Function1<? super Vec3d, Boolean> function1,
      @NotNull Function1<? super MovementSimulationState, Boolean> function12,
      @NotNull Function1<? super MovementSimulationState, FallRule> function13,
      @NotNull Function1<? super Box, Boolean> function14
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(function1, "");
      Intrinsics.checkNotNullParameter(function12, "");
      Intrinsics.checkNotNullParameter(function13, "");
      Intrinsics.checkNotNullParameter(function14, "");
      this.ref = arg2;
      this.refAlt = arg3;
      this.flag = bl;
      this.function1 = (Function1<Vec3d,Boolean>)function1;
      this.function1Alt = (Function1<MovementSimulationState,Boolean>)function12;
      this.function1Next = (Function1<MovementSimulationState,FallRule>)function13;
      this.function1Main = (Function1<Box,Boolean>)function14;
      Iterable items = list;
      RolloutEvaluator rolloutEvaluator = this;
      Iterator iter = items.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      HorizontalPoint2 horizontalPoint2 = (HorizontalPoint2)iter.next();
      boolean flag2 = false;
      double dVal = horizontalPoint2.getDoubleSub();

      while (iter.hasNext()) {
         HorizontalPoint2 horizontalPoint22 = (HorizontalPoint2)iter.next();
         boolean flag3 = false;
         double dVal2 = horizontalPoint22.getDoubleSub();
         dVal = Math.min(dVal, dVal2);
      }

      double dVal3 = dVal;
      rolloutEvaluator.value = dVal3 - 0.6 - d;
      this.count = arg.getIntNext() >= this.refAlt.getIntAlt() ? this.refAlt.getIntAlt() : 0;
      this.refNext = arg;
      this.valueAlt = arg.getVec3d().y;
   }

   public RolloutEvaluator(
      MovementSimulationState arg,
      List list,
      HorizontalPoint2 arg2,
      MotionConstraints arg3,
      boolean bl,
      double d,
      Function1 function1,
      Function1 function12,
      Function1 function13,
      Function1 function14,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, list, arg2, arg3, ((i & 16) != 0 ? false : bl), ((i & 32) != 0 ? 0.0 : d), function1, ((i & 128) != 0 ? RolloutEvaluator::matches : function12), ((i & 256) != 0 ? RolloutEvaluator::compute : function13), ((i & 512) != 0 ? RolloutEvaluator::matches : function14));
   }

   @Nullable
   public final TrajectoryDiagnostic get() {
      return this.refMain;
   }

   @NotNull
   public final RolloutVerdict compute(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      MovementSimulationState movementSimulationState = this.refNext;
      this.refNext = arg;
      if (arg.checkExtra() || (Boolean)this.function1.invoke(arg.getVec3d()) || (Boolean)this.function1Alt.invoke(arg)) {
         this.valueAlt = arg.getVec3d().y;
      }

      if (arg.checkNext()) {
         boolean flag2 = arg.getVec3dNext().y > 0.0;
         double dVal = this.valueAlt - arg.getVec3d().y;
         if (this.refAlt.checkExtra() && !movementSimulationState.checkNext() && this.matches(arg, dVal)) {
            return new RolloutVerdict.Failed(new TrajectoryDiagnostic.UnsupportedPhysics(i, "landing over lava"));
         }

         if (!flag2 && dVal > this.refAlt.getDouble() && dVal > this.refAlt.computeDouble((FallRule)this.function1Next.invoke(arg))) {
            return new RolloutVerdict.Failed(new TrajectoryDiagnostic.HarmfulFall(i, dVal));
         }

         if (!flag2 && dVal > 0.5 && ((FallRule)this.function1Next.invoke(arg)).check()) {
            return new RolloutVerdict.Failed(new TrajectoryDiagnostic.HarmfulFall(i, dVal));
         }

         this.valueAlt = arg.getVec3d().y;
      } else {
         this.valueAlt = Math.max(this.valueAlt, arg.getVec3d().y);
      }

      if (arg.check_14() && arg.getIntNext() < this.count) {
         return new RolloutVerdict.Failed(new TrajectoryDiagnostic.Drowning(i, arg.getIntNext()));
      }

      if (this.refMain == null && arg.check_10() && movementSimulationState.getVec3dNext().y > 0.0 && !arg.checkNext()) {
         this.refMain = new TrajectoryDiagnostic.HeadBonk(i, arg.getVec3d());
      }

      if (arg.check_13() && arg.checkNext() && !this.flag && !arg.checkExt()) {
         return new RolloutVerdict.Failed(new TrajectoryDiagnostic.HorizontalCollision(i, arg.getVec3d()));
      }

      if (arg.getVec3d().y < this.value) {
         return new RolloutVerdict.Failed(new TrajectoryDiagnostic.FellBelowRoute(i, this.value - arg.getVec3d().y));
      }

      boolean flag3 = HorizontalPoint3.computeDouble(arg.getVec3d().x - this.ref.getDoubleExtra(), arg.getVec3d().z - this.ref.getDouble())
            <= this.refAlt.getDoubleCore()
         && Math.abs(arg.getVec3d().y - this.ref.getDoubleSub()) <= 0.05;
      boolean flag4 = arg.getVec3dNext().horizontalLength() <= 0.012;
      this.countAlt = flag3 && flag4 && arg.checkNext() ? this.countAlt + 1 : 0;
      return this.countAlt >= this.refAlt.getIntSub() ? new RolloutVerdict.Stopped(i) : RolloutVerdict.ContinueType.REF;
   }

   public final boolean matchesAlt(Box box) {
      return (Boolean)this.function1Main.invoke(new Box(box.minX, box.minY - 0.05, box.minZ, box.maxX, box.minY, box.maxZ));
   }

   public final boolean matches(MovementSimulationState arg, double d) {
      Box box2 = arg.getBox();
      if (d >= 0.5) {
         return this.matchesAlt(box2);
      }

      double dVal = arg.getVec3d().x;
      double dVal2 = arg.getVec3d().z;
      return (Boolean)this.function1Main.invoke(new Box(dVal - 1.0E-4, box2.minY - 0.05, dVal2 - 1.0E-4, dVal + 1.0E-4, box2.minY, dVal2 + 1.0E-4));
   }

   @NotNull
   public final TrajectoryDiagnostic compute(@NotNull TrajectoryRollout arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryRolloutTermination trajectoryRolloutTermination = arg.getNext();
      TrajectoryDiagnostic trajectoryDiagnostic;
      if (trajectoryRolloutTermination instanceof TrajectoryRolloutTermination.Blocked) {
         trajectoryDiagnostic = new TrajectoryDiagnostic.UnknownTerrain(
            ((TrajectoryRolloutTermination.Blocked)trajectoryRolloutTermination).getInt(), ((TrajectoryRolloutTermination.Blocked)trajectoryRolloutTermination).getAlt()
         );
      } else if (trajectoryRolloutTermination instanceof TrajectoryRolloutTermination.Rejected) {
         SimulationEnvironmentException simulationEnvironmentException = ((TrajectoryRolloutTermination.Rejected)trajectoryRolloutTermination).getAlt();
         if (simulationEnvironmentException instanceof SimulationSnapshotOutOfBoundsException) {
            trajectoryDiagnostic = new TrajectoryDiagnostic.OutsideSnapshot(
               ((TrajectoryRolloutTermination.Rejected)trajectoryRolloutTermination).getIntAlt(), ((SimulationSnapshotOutOfBoundsException)simulationEnvironmentException).getBlockPos()
            );
         } else {
            int num = ((TrajectoryRolloutTermination.Rejected)trajectoryRolloutTermination).getIntAlt();
            String str = simulationEnvironmentException.getMessage();
            if (str == null) {
               str = "unsupported";
            }

            trajectoryDiagnostic = new TrajectoryDiagnostic.UnsupportedPhysics(num, str);
            trajectoryDiagnostic = trajectoryDiagnostic;
         }
      } else {
         if (!Intrinsics.areEqual(trajectoryRolloutTermination, TrajectoryRolloutTermination.Completed.REF)) {
            throw new NoWhenBranchMatchedException();
         }

         trajectoryDiagnostic = this.refMain;
         if (this.refMain == null) {
            MovementSimulationState movementSimulationState = arg.getSub();
            boolean flag2 = false;
            trajectoryDiagnostic = new TrajectoryDiagnostic.NoStop(
               arg.getListNext().size(),
               Math.hypot(movementSimulationState.getVec3d().x - this.ref.getDoubleExtra(), movementSimulationState.getVec3d().z - this.ref.getDouble()),
               movementSimulationState.getVec3dNext().horizontalLength()
            );
         }
      }

      return trajectoryDiagnostic;
   }

   public static final boolean matches(MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return false;
   }

   public static final FallRule compute(MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return FallRule.REF.getExtra();
   }

   public static final boolean matches(Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      return false;
   }
}
