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
import kuro.neo.pathing.physics.BlockUse;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;

public final class ClimbProgram implements ControlProgram {
   @NotNull
   public static final ClimbProgram.Companion REF = new ClimbProgram.Companion();
   @NotNull
   public final TrajectoryDecision.Climb ref;
   @NotNull
   public final Turning refAlt;
   @NotNull
   public final HorizontalPoint2 refNext;
   @NotNull
   public final HorizontalPoint2 refMain;
   public final boolean flag;
   @Deprecated
   public static final double VALUE = 0.03;
   @Deprecated
   public static final double VALUEAlt = 0.8F;
   @Deprecated
   public static final double VALUENext = 0.02;
   @Deprecated
   public static final double VALUEMain = 25.0;

   public ClimbProgram(@NotNull TrajectoryDecision.Climb arg, @NotNull ProgramContext arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2.getAlt().get();
      this.refNext = HorizontalPoint3.compute(arg2.getNext().getMain());
      this.refMain = HorizontalPoint3.compute(this.ref.getAlt());
      this.flag = this.ref.checkSub() && !this.ref.checkCore() && !this.ref.checkAux();
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Double dObj = this.ref.getDoubleAlt();
      if (dObj != null) {
         double dVal = dObj.doubleValue();
         boolean flag2 = false;
         dObj = Rotation.REF.computeDouble(dVal - arg.getNext().getDoubleNext());
      } else {
         dObj = null;
      }

      Double dObj2 = dObj;
      boolean flag3 = dObj2 == null || Math.abs(dObj2) <= 25.0;
      double dVal2;
      if (arg.checkNext()) {
         if (!flag3) {
            dVal2 = 0.0;
         } else if (this.flag) {
            double dVal3 = HorizontalPoint3.computeDouble(this.refNext, this.refMain, arg.getVec3d().x, arg.getVec3d().z);
            double dVal4 = arg.getVec3dNext().horizontalLength();
            dVal2 = dVal3 + (dVal4 + 0.06) * HorizontalPoint.getDouble() < 0.8F ? 1.0 : (dVal4 > 0.03 ? 0.0 : 1.0);
         } else {
            dVal2 = this.ref.checkSub() ? 1.0 : 0.0;
         }
      } else {
         dVal2 = this.ref.checkCore() ? 1.0 : (this.flag && arg.getVec3dNext().horizontalLength() > 0.02 ? -1.0 : 0.0);
      }

      Rotation rot;
      double dVal5;
      boolean flag4;
      boolean flag5;
      boolean flag6;
      boolean flag7;
      label42: {
         double dVal6 = dVal2;
         dVal2 = dVal6;
         dVal5 = 0.0;
         flag4 = this.ref.checkAux();
         flag5 = false;
         flag6 = false;
         flag7 = false;
         Double dObj3 = this.ref.getDoubleAlt();
         if (dObj3 != null) {
            double dVal7 = dObj3.doubleValue();
            boolean flag8 = false;
            boolean flag9 = false;
            boolean flag10 = false;
            boolean flag11 = flag4;
            double dVal8 = 0.0;
            double dVal9 = dVal6;
            boolean flag12 = false;
            Rotation rot2 = Turning.compute(this.refAlt, arg, dVal7, 0.0, 4, null);
            dVal2 = dVal9;
            dVal5 = dVal8;
            flag4 = flag11;
            flag5 = flag10;
            flag6 = flag9;
            flag7 = flag8;
            rot = rot2;
            if (rot2 != null) {
               break label42;
            }
         }

         rot = Turning.compute(this.refAlt, arg, arg.getNext(), 0.0, 4, null);
      }

      Object obj = null;
      short shortVal = 442;
      Object obj2 = null;
      Object obj3 = null;
      Rotation rot3 = rot;
      boolean flag13 = flag7;
      boolean flag14 = flag6;
      boolean flag15 = flag5;
      boolean flag16 = flag4;
      double dVal10 = dVal5;
      double dVal11 = dVal2;
      return new MovementSimulationInput(
         dVal11, dVal10, flag16, flag15, flag14, flag13, rot3, (BlockUse)obj3, (Rotation)obj2, shortVal, (DefaultConstructorMarker)obj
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
