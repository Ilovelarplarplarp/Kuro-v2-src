package kuro.neo.pathing.actions.control;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;

public final class SwimProgram implements ControlProgram {
   @NotNull
   public static final SwimProgram.Companion REF = new SwimProgram.Companion();
   @NotNull
   public final TrajectoryDecision.Swim ref;
   @NotNull
   public final Turning refAlt;
   @NotNull
   public final PursuitTracker refNext;
   @Deprecated
   public static final double VALUE = -30.0;
   @Deprecated
   public static final double VALUEAlt = -60.0;
   @Deprecated
   public static final double VALUENext = 0.2;
   @Deprecated
   public static final double VALUEMain = 75.0;
   @Deprecated
   public static final double VALUESub = 0.35;

   public SwimProgram(@NotNull TrajectoryDecision.Swim arg, @NotNull ProgramContext arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2.getAlt().get();
      this.refNext = new PursuitTracker(arg2.getList());
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.refNext.apply(arg);
      if (this.ref.checkSub()) {
         boolean flag = !arg.check_12();
         Turning turning = this.refAlt;
         Double dObj = this.ref.getDouble();
         Rotation rot = Turning.compute(turning, arg, new Rotation(dObj != null ? dObj : arg.getNext().getDoubleNext(), -30.0), 0.0, 4, null);
         return new MovementSimulationInput(1.0, 0.0, false, flag, true, false, rot, null, null, 422, null);
      } else {
         Double dObj2 = this.ref.getDouble();
         double dVal = dObj2 != null ? dObj2 : HorizontalPoint.computeDouble(this.refNext.computeAlt(1), arg);
         if (arg.check_12()) {
            boolean flag2 = MovementId.matches(this.ref.getTextAlt(), MovementId.REF.getText_12()) && this.ref.getAlt().getIntSub() - arg.getVec3d().y > 0.2;
            boolean flag3 = this.ref.check();
            Rotation rot2 = Turning.compute(this.refAlt, arg, new Rotation(dVal, flag2 ? -60.0 : this.computeDouble(arg)), 0.0, 4, null);
            return new MovementSimulationInput(1.0, 0.0, flag2, false, flag3, false, rot2, null, null, 426, null);
         } else {
            return new MovementSimulationInput(
               1.0,
               0.0,
               arg.checkExtra(),
               false,
               this.ref.check() && !arg.check_14(),
               false,
               Turning.compute(this.refAlt, arg, dVal, 0.0, 4, null),
               null,
               null,
               426,
               null
            );
         }
      }
   }

   public final double computeDouble(MovementSimulationState arg) {
      if (!MovementId.matches(this.ref.getTextAlt(), MovementId.REF.getText_12())) {
         return -30.0;
      }

      double dVal = this.ref.getAlt().getIntExtra() + 0.5 - arg.getVec3d().x;
      double dVal2 = this.ref.getAlt().getInt() + 0.5 - arg.getVec3d().z;
      double dVal3 = this.ref.getAlt().getIntSub() - arg.getVec3d().y;
      return RangesKt.coerceIn(-Math.toDegrees(Math.atan2(dVal3, Math.max(Math.hypot(dVal, dVal2), 0.35))), -75.0, 75.0);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
