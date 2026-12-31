package kuro.neo.pathing.actions.control;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HoneySlideProgram implements ControlProgram {
   @NotNull
   public static final HoneySlideProgram.Companion REF = new HoneySlideProgram.Companion();
   @NotNull
   public final TrajectoryDecision.HoneySlide ref;
   @NotNull
   public final Turning refAlt;
   @NotNull
   public final HorizontalPoint2 refNext;
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final double valueSub;
   @Nullable
   public Integer integer;
   public boolean flag;
   @Deprecated
   public static final double VALUE = 0.5625;
   @Deprecated
   public static final double VALUEAlt = 0.001;

   public HoneySlideProgram(@NotNull TrajectoryDecision.HoneySlide arg, @NotNull ProgramContext arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2.getAlt().get();
      this.refNext = HorizontalPoint3.compute(arg2.getNext().getMain());
      this.value = Math.toRadians(this.ref.getDoubleSub());
      this.valueAlt = -Math.sin(this.value);
      this.valueNext = Math.cos(this.value);
      this.valueMain = Math.cos(this.value) * this.ref.getDouble();
      this.valueSub = Math.sin(this.value) * this.ref.getDouble();
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      double dVal = arg.getVec3d().x - this.refNext.getDoubleExtra();
      double dVal2 = arg.getVec3d().z - this.refNext.getDouble();
      boolean flag2 = this.integer == null && arg.checkNext() && dVal * this.valueAlt + dVal2 * this.valueNext >= this.ref.getDoubleNext();
      if (flag2) {
         this.integer = i;
      }

      Integer numObj = this.integer;
      double dVal3 = (arg.getBox().maxX - arg.getBox().minX) / 2.0;
      if (numObj != null && dVal * this.valueMain + dVal2 * this.valueSub >= 0.5625 - dVal3 - 0.001) {
         this.flag = true;
      }

      double dVal4 = numObj != null && !this.flag && !arg.checkNext() && i - numObj >= this.ref.getInt() ? this.ref.getDouble() : 0.0;
      return new MovementSimulationInput(
         1.0, dVal4, flag2, false, true, false, Turning.compute(this.refAlt, arg, this.ref.getDoubleSub(), 0.0, 4, null), null, null, 424, null
      );
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
