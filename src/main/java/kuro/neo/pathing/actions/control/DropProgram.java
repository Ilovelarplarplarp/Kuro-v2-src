package kuro.neo.pathing.actions.control;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;

public final class DropProgram implements ControlProgram {
   @NotNull
   public static final DropProgram.Companion REF = new DropProgram.Companion();
   @NotNull
   public final LaunchSolution ref;
   public final boolean flag;
   @NotNull
   public final HorizontalPoint2 refAlt;
   @NotNull
   public final HorizontalPoint2 refNext;
   @NotNull
   public final HorizontalPoint2 refMain;
   @NotNull
   public final Turning refSub;
   public final double value;
   public final double valueAlt;
   public boolean flagAlt;
   public boolean flagNext;
   public boolean flagMain;
   public int count;
   public double valueNext;
   public double valueMain;
   public double valueSub;
   @Deprecated
   public static final double VALUE = 0.015;
   @Deprecated
   public static final double VALUEAlt = 1.0E-4;
   @Deprecated
   public static final int COUNT = 2;
   @Deprecated
   public static final double VALUENext = 0.9;
   @Deprecated
   public static final double VALUEMain = 0.1;
   @Deprecated
   public static final double VALUESub = 0.5;

   public DropProgram(@NotNull TrajectoryDecision.Drop arg, @NotNull ProgramContext arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg.getNext();
      this.flag = arg.checkAlt();
      this.refAlt = HorizontalPoint3.compute(arg2.getNext().getMain());
      this.refNext = HorizontalPoint3.compute(
         HorizontalPoint3.compute(arg2.getNext().getMain()), HorizontalPoint3.compute(arg.getAlt()), this.ref.getDoubleEx()
      );
      this.refMain = HorizontalPoint3.compute(
         HorizontalPoint3.compute(arg2.getNext().getMain()), HorizontalPoint3.compute(arg.getAlt()), this.ref.getDouble_17()
      );
      this.refSub = arg2.getAlt().get();
      this.value = HorizontalPoint3.computeDouble(this.refNext, this.refMain);
      this.valueAlt = HorizontalPoint3.computeDoubleAlt(this.refAlt, HorizontalPoint3.compute(arg.getAlt()));
      this.valueNext = Double.POSITIVE_INFINITY;
      this.valueMain = Double.NaN;
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!arg.checkNext()) {
         this.flagAlt = true;
      } else if (this.flagAlt) {
         this.flagNext = true;
      }

      boolean flag2 = HorizontalPoint3.computeDouble(this.refNext, this.refMain, arg.getVec3d().x, arg.getVec3d().z) >= this.value;
      Rotation rot = flag2 ? Turning.compute(this.refSub, arg, this.valueAlt, 0.0, 4, null) : HorizontalPoint.compute(this.refMain, arg, this.refSub);
      boolean flag3 = !this.flagAlt && this.matchesAlt(arg);
      double dVal = this.flagNext ? 0.0 : (this.flagAlt ? this.computeDouble(arg) : (this.flagMain && !this.ref.checkNext() ? 0.0 : 1.0));
      double dVal2 = this.flagAlt && !this.flagNext ? HorizontalPoint.computeDoubleAlt(this.refNext, this.refMain, arg) : 0.0;
      boolean flag4 = this.ref.checkAlt() && dVal > 0.0 && !flag3;
      boolean flag5 = this.flag && !this.flagNext && HorizontalPoint3.computeDouble(this.refAlt, this.refMain, arg.getVec3d().x, arg.getVec3d().z) < 0.5;
      return new MovementSimulationInput(dVal, dVal2, flag5, flag3, flag4, false, rot, null, null, 416, null);
   }

   public final boolean matchesAlt(MovementSimulationState arg) {
      if (this.flagMain) {
         return false;
      } else if (!this.matches(arg)) {
         return false;
      } else {
         double dVal = arg.getVec3dNext().horizontalLength();
         if (dVal <= this.ref.getDouble_10() + 0.015) {
            this.flagMain = true;
            return false;
         } else if (this.count >= 2 && dVal > this.valueNext - 1.0E-4) {
            this.flagMain = true;
            return false;
         } else {
            int num = this.count++;
            this.valueNext = Math.min(this.valueNext, dVal);
            return true;
         }
      }
   }

   public final boolean matches(MovementSimulationState arg) {
      double dVal = HorizontalPoint3.computeDouble(this.refNext, this.refMain, arg.getVec3d().x, arg.getVec3d().z);
      double dVal2 = Double.isNaN(this.valueMain) ? 0.0 : dVal - this.valueMain;
      this.valueMain = dVal;
      this.valueSub = Math.max(dVal2, this.valueSub * 0.9);
      double dVal3 = Math.max(this.valueSub, arg.getVec3dNext().horizontalLength());
      return -dVal <= dVal3 + 0.1;
   }

   public final double computeDouble(MovementSimulationState arg) {
      if (!this.ref.checkNext() && !this.flag) {
         return 0.0;
      }

      double dVal = HorizontalPoint3.computeDouble(this.refNext, this.refMain, arg.getVec3d().x, arg.getVec3d().z);
      return dVal < this.value ? 1.0 : 0.0;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
