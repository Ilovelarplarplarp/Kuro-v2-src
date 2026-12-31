package kuro.neo.pathing.core;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.launch.BallisticProfile;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;

public final class HorizontalPoint {
   public static final double VALUE = 0.05;
   public static final double VALUEAlt = 0.06;
   public static final double VALUENext = BallisticProfile.REF.get().getDoubleNext();
   public static final double VALUEMain = 0.08;
   public static final double VALUESub = 0.08;
   public static final double VALUEExtra = 5.0;
   public static final double VALUECore = 0.3;

   public static final double getDouble() {
      return VALUENext;
   }

   public static final double computeDouble(@NotNull HorizontalPoint2 arg, @NotNull HorizontalPoint2 arg2, @NotNull MovementSimulationState arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      double dVal = arg2.getDoubleExtra() - arg.getDoubleExtra();
      double dVal2 = arg2.getDouble() - arg.getDouble();
      double dVal3 = Math.hypot(dVal, dVal2);
      if (dVal3 <= 1.0E-9) {
         return 0.0;
      }

      double dVal4 = arg3.getVec3d().x - arg.getDoubleExtra();
      double dVal5 = arg3.getVec3d().z - arg.getDouble();
      return (dVal * dVal5 - dVal2 * dVal4) / dVal3;
   }

   public static final double computeDoubleAlt(@NotNull HorizontalPoint2 arg, @NotNull HorizontalPoint2 arg2, @NotNull MovementSimulationState arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      double dVal = computeDouble(arg, arg2, arg3);
      if (Math.abs(dVal) < 0.08) {
         return 0.0;
      } else {
         return dVal > 0.0 ? 1.0 : -1.0;
      }
   }

   public static final double computeDouble(@NotNull HorizontalPoint2 arg, @NotNull MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return Math.toDegrees(Math.atan2(arg.getDouble() - arg2.getVec3d().z, arg.getDoubleExtra() - arg2.getVec3d().x)) - 90.0;
   }

   @NotNull
   public static final ControlProgram compute(double d, @NotNull Turning arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return (tick, st) -> computeAlt(arg, d, tick, st);
   }

   @NotNull
   public static final ControlProgram computeAlt(double d, @NotNull Turning arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return (tick, st) -> compute(arg, d, tick, st);
   }

   @NotNull
   public static final ControlProgram compute(@NotNull HorizontalPoint2 arg, double d, @NotNull Turning arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return (tick, st) -> compute(d, arg, arg2, tick, st);
   }

   @NotNull
   public static final Rotation compute(@NotNull HorizontalPoint2 arg, @NotNull MovementSimulationState arg2, @NotNull Turning arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      return Turning.compute(arg3, arg2, computeDouble(arg, arg2), 0.0, 4, null);
   }

   public static final boolean matches(@NotNull HorizontalPoint2 arg, @NotNull HorizontalPoint2 arg2, @NotNull MovementSimulationState arg3, double d, double e) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      double dVal = HorizontalPoint3.computeDouble(arg, arg2, arg3.getVec3d().x + arg3.getVec3dNext().x, arg3.getVec3d().z + arg3.getVec3dNext().z);
      double dVal2 = RangesKt.coerceAtLeast(dVal - d, 0.0);
      return e - d <= dVal2 + 0.05;
   }

   public static final MovementSimulationInput computeAlt(Turning arg, double d, int i, MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return new MovementSimulationInput(
         0.0, 0.0, false, false, false, false, Turning.compute(arg, arg2, new Rotation(d, arg2.getNext().getDouble()), 0.0, 4, null), null, null, 447, null
      );
   }

   public static final MovementSimulationInput compute(Turning arg, double d, int i, MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return new MovementSimulationInput(
         0.0,
         0.0,
         arg2.checkExtra(),
         false,
         false,
         false,
         Turning.compute(arg, arg2, new Rotation(d, arg2.getNext().getDouble()), 0.0, 4, null),
         null,
         null,
         443,
         null
      );
   }

   public static final MovementSimulationInput compute(double d, HorizontalPoint2 arg, Turning arg2, int i, MovementSimulationState arg3) {
      Intrinsics.checkNotNullParameter(arg3, "");
      boolean flag = arg3.getVec3d().y + arg3.getVec3dNext().y * 5.0 < d;
      double dVal = arg.getDoubleExtra() - (arg3.getVec3d().x + arg3.getVec3dNext().x * 5.0);
      double dVal2 = arg.getDouble() - (arg3.getVec3d().z + arg3.getVec3dNext().z * 5.0);
      MovementSimulationInput movementSimulationInput;
      if (!arg3.check_12() && !(Math.hypot(dVal, dVal2) <= 0.08)) {
         HorizontalPoint2 horizontalPoint2 = new HorizontalPoint2(arg3.getVec3d().x + dVal, arg3.getVec3d().y, arg3.getVec3d().z + dVal2);
         movementSimulationInput = new MovementSimulationInput(
            0.3,
            0.0,
            flag,
            false,
            false,
            false,
            Turning.compute(arg2, arg3, new Rotation(computeDouble(horizontalPoint2, arg3), 0.0), 0.0, 4, null),
            null,
            null,
            442,
            null
         );
      } else {
         movementSimulationInput = new MovementSimulationInput(
            0.0,
            0.0,
            flag,
            false,
            false,
            false,
            Turning.compute(arg2, arg3, new Rotation(arg3.getNext().getDoubleNext(), 0.0), 0.0, 4, null),
            null,
            null,
            443,
            null
         );
      }

      return movementSimulationInput;
   }
}
