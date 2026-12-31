package kuro.neo.pathing.actions.control;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.LaunchTrigger;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.MovementKeys;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HeadingFollowerProgram implements ControlProgram {
   @NotNull
   public final TrajectoryDecision.Heading ref;
   @NotNull
   public final Turning refAlt;
   @Nullable
   public final LaunchTrigger refNext;
   public boolean flag;

   public HeadingFollowerProgram(@NotNull TrajectoryDecision.Heading arg, @NotNull ProgramContext arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2.getAlt().get();
      this.refNext = arg2.getMain();
      this.flag = this.ref.checkExtra();
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Rotation rot = this.refAlt.compute(arg, this.ref.getDoubleAlt(), this.ref.getDoubleNext());
      if (this.flag && !this.refAlt.matches(rot, new Rotation(this.ref.getDoubleAlt(), rot.getDouble()))) {
         return new MovementSimulationInput(0.0, 0.0, false, false, false, false, rot, null, null, 447, null);
      }

      this.flag = false;
      MovementKeys movementKeys = arg.checkNext() ? this.ref.getNext() : this.ref.getMain();
      double dVal = movementKeys.getDoubleMain();
      double dVal2 = movementKeys.getDouble();
      boolean flag2 = this.ref.checkSub();
      boolean flag3 = this.refNext != null ? this.refNext.matches(arg) : false;
      return new MovementSimulationInput(dVal, dVal2, flag3, false, flag2, false, rot, null, null, 424, null);
   }
}
