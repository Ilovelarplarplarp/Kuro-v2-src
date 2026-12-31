package kuro.neo.pathing.actions.control;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.MovementKeys;
import kuro.neo.pathing.launch.AirPlan;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FallProgram implements ControlProgram {
   public final boolean flag;
   @NotNull
   public final LaunchSolution ref;
   @NotNull
   public final HorizontalPoint2 refAlt;
   @NotNull
   public final HorizontalPoint2 refNext;
   @NotNull
   public final Turning refMain;
   @Nullable
   public final AirPlan refSub;
   public boolean flagAlt;
   public int count;
   public double value;

   public FallProgram(@NotNull TrajectoryDecision.Fall arg, @NotNull ProgramContext arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.flag = arg.checkAlt();
      this.ref = arg.getNext();
      this.refAlt = HorizontalPoint3.compute(arg2.getNext().getMain());
      this.refNext = HorizontalPoint3.compute(arg.getAlt());
      this.refMain = arg2.getAlt().get();
      this.refSub = AirPlan.REF.compute(arg2.getNext().getMain(), arg.getAlt(), this.ref, 0.0);
      this.value = Double.NaN;
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!arg.checkNext()) {
         this.flagAlt = true;
      }

      if (this.flagAlt && arg.checkExtra()) {
         if (Double.isNaN(this.value)) {
            this.value = arg.getNext().getDoubleNext();
         }

         return new MovementSimulationInput(
            this.flag ? 1.0 : 0.0,
            0.0,
            true,
            false,
            false,
            false,
            Turning.compute(this.refMain, arg, new Rotation(this.value, arg.getNext().getDouble()), 0.0, 4, null),
            null,
            null,
            442,
            null
         );
      } else {
         Rotation rot = HorizontalPoint.compute(this.refNext, arg, this.refMain);
         if (this.flagAlt && !arg.checkNext()) {
            int num = this.count++;
            MovementKeys movementKeys = this.refSub != null ? this.refSub.compute(arg, rot.getDoubleNext(), this.count) : null;
            double dVal = movementKeys != null ? movementKeys.getDoubleMain() : (this.count <= this.ref.getInt() ? 1.0 : 0.0);
            return new MovementSimulationInput(
               dVal, movementKeys != null ? movementKeys.getDouble() : 0.0, false, false, this.ref.checkAlt() && dVal > 0.0, false, rot, null, null, 428, null
            );
         } else {
            double dVal2 = HorizontalPoint3.computeDouble(this.refAlt, this.refNext, arg.getVec3d().x, arg.getVec3d().z);
            boolean flag2 = this.ref.checkMain() && !this.flagAlt && HorizontalPoint.matches(this.refAlt, this.refNext, arg, dVal2, this.ref.getDoubleEx());
            double dVal3 = this.flagAlt ? 0.0 : 1.0;
            boolean flag3 = this.ref.checkAlt() && !this.flagAlt;
            return new MovementSimulationInput(dVal3, 0.0, flag2, false, flag3, false, rot, null, null, 426, null);
         }
      }
   }
}
