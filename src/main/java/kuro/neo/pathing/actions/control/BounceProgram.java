package kuro.neo.pathing.actions.control;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.launch.BounceSolution;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;

public final class BounceProgram implements ControlProgram {
   @NotNull
   public static final BounceProgram.Companion REF = new BounceProgram.Companion();
   @NotNull
   public final HorizontalPoint2 ref;
   @NotNull
   public final HorizontalPoint2 refAlt;
   @NotNull
   public final BounceSolution refNext;
   @NotNull
   public HorizontalPoint2 refMain;
   @NotNull
   public final Turning refSub;
   public final boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public boolean flagMain;
   public int count;
   public boolean flagSub;
   public int countAlt;
   public boolean flagExtra;
   @Deprecated
   public static final double VALUE = 0.05;
   @Deprecated
   public static final double VALUEAlt = 0.5;
   @Deprecated
   public static final double VALUENext = 0.33;
   @Deprecated
   public static final double VALUEMain = 0.12;
   @Deprecated
   public static final double VALUESub = 0.15;

   public BounceProgram(@NotNull TrajectoryDecision.Bounce arg, @NotNull ProgramContext arg2) {
      super();
      HorizontalPoint2 horizontalPoint2;
      BounceProgram bounceProgram;
      label16: {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.ref = HorizontalPoint3.compute(arg2.getNext().getMain());
         this.refAlt = HorizontalPoint3.compute(arg.getAlt());
         this.refNext = arg.get();
         bounceProgram = this;
         Via via = this.refNext.getNext();
         if (via != null) {
            Via via2 = via;
            BounceProgram bounceProgram2 = this;
            boolean flag2 = false;
            horizontalPoint2 = HorizontalPoint3.compute(this.ref, via2);
            bounceProgram = bounceProgram2;
            if (horizontalPoint2 != null) {
               break label16;
            }
         }

         horizontalPoint2 = this.refAlt;
      }

      bounceProgram.refMain = horizontalPoint2;
      this.refSub = arg2.getAlt().get();
      this.flag = this.refNext.getDoubleExtra() <= 0.02;
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!arg.checkNext()) {
         this.flagAlt = true;
         int num = this.count++;
      } else if (this.flagAlt) {
         if (arg.getVec3dNext().y <= 0.1) {
            this.flagNext = true;
         } else if (!this.flagExtra) {
            int num2 = this.countAlt++;
         }
      }

      this.flagExtra = arg.checkNext();
      HorizontalPoint2 horizontalPoint2 = this.countAlt == 0 ? this.refMain : this.refAlt;
      HorizontalPoint2 horizontalPoint22 = this.countAlt != 0 && this.refNext.getNext() != null ? this.refMain : this.ref;
      Rotation rot = HorizontalPoint.compute(horizontalPoint2, arg, this.refSub);
      boolean flag2 = false;
      double dVal = 0.0;
      if (this.flagNext) {
         dVal = 0.0;
      } else if (this.flagAlt) {
         dVal = !this.refNext.checkCore() || this.count >= this.refNext.getIntAlt() && (this.refNext.getNext() == null || this.countAlt <= 0) ? 0.0 : 1.0;
      } else if (this.flag) {
         double dVal2 = HorizontalPoint3.computeDouble(this.ref, this.refMain, arg.getVec3d().x, arg.getVec3d().z);
         double dVal3 = arg.getVec3dNext().horizontalLength();
         double dVal4 = (dVal3 + 0.06) * HorizontalPoint.getDouble();
         if (dVal2 + dVal4 < this.refNext.getDouble()) {
            dVal = 1.0;
         } else if (dVal3 > this.refNext.getDoubleCore() && !this.flagMain) {
            double dVal5 = dVal3 * HorizontalPoint.getDouble();
            boolean flag3 = dVal2 + dVal5 > this.refNext.getDouble() + 0.15;
            dVal = dVal3 > 0.12 && flag3 ? -1.0 : 0.0;
         } else {
            this.flagMain = true;
            flag2 = this.refNext.checkAlt();
            dVal = this.refNext.checkCore() ? 1.0 : 0.0;
         }
      } else {
         if (this.refNext.checkAlt()) {
            double dVal6 = HorizontalPoint3.computeDouble(this.ref, this.refMain, arg.getVec3d().x, arg.getVec3d().z);
            if (HorizontalPoint.matches(this.ref, this.refMain, arg, dVal6, this.refNext.getDouble())) {
               flag2 = true;
            }
         }

         dVal = flag2
            ? (this.refNext.checkCore() ? 1.0 : 0.0)
            : (arg.getVec3dNext().horizontalLength() >= this.refNext.getDoubleExtra() + this.refNext.getDoubleCore() ? 0.0 : 1.0);
      }

      boolean flag4 = !this.refNext.checkAux() && !this.flagAlt && this.flagSub && dVal == 0.0 && arg.getInt() > 0;
      this.flagSub = dVal > 0.0;
      boolean flag5 = this.refNext.checkAux() && dVal > 0.0 && (!this.flag || this.flagMain || this.flagAlt);
      double dVal7;
      if (this.flagAlt && !this.flagNext) {
         double dVal8 = RangesKt.coerceIn(HorizontalPoint.computeDouble(horizontalPoint22, horizontalPoint2, arg) / 0.5, -1.0, 1.0);
         double dVal9 = dVal > 0.0 ? 0.33 : 1.0;
         dVal7 = Math.abs(dVal8) < 0.1 ? 0.0 : RangesKt.coerceIn(dVal8, -dVal9, dVal9);
      } else {
         dVal7 = 0.0;
      }

      double dVal10 = dVal7;
      if (this.refNext.getNext() != null && this.countAlt > 0 && this.flagAlt && !this.flagNext) {
         double dVal11 = this.refAlt.getDoubleExtra() - arg.getVec3d().x;
         double dVal12 = this.refAlt.getDouble() - arg.getVec3d().z;
         double dVal13 = Math.hypot(dVal11, dVal12);
         if (dVal13 > 1.0E-9) {
            double dVal14 = Math.toRadians(rot.getDoubleNext());
            double dVal15 = (-dVal11 * Math.sin(dVal14) + dVal12 * Math.cos(dVal14)) / dVal13;
            double dVal16 = (dVal11 * Math.cos(dVal14) + dVal12 * Math.sin(dVal14)) / dVal13;
            return new MovementSimulationInput(dVal15, dVal16, false, false, this.refNext.checkAux() && dVal15 > 0.0, false, rot, null, null, 428, null);
         }
      }

      return new MovementSimulationInput(dVal, dVal10, flag2, flag4, flag5, false, rot, null, null, 416, null);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
