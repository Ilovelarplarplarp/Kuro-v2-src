package kuro.neo.pathing.actions.control;

import java.util.Collection;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RunUpLaunchProgram implements ControlProgram {
   @NotNull
   public final HorizontalPoint2 ref;
   @NotNull
   public final HorizontalPoint2 refAlt;
   @NotNull
   public final LaunchSolution refNext;
   public final double value;
   public final int count;
   @Nullable
   public final Double doubleVal;
   @NotNull
   public final Turning refMain;
   @NotNull
   public final ArrayDeque<Double> arrayDeque;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   @Nullable
   public Integer integer;
   @Nullable
   public HorizontalPoint2 refSub;

   public RunUpLaunchProgram(
      @NotNull HorizontalPoint2 arg,
      @NotNull HorizontalPoint2 arg2,
      @NotNull LaunchSolution arg3,
      double d,
      @Nullable Double double_,
      int i,
      @Nullable Double double2,
      @NotNull Turning arg4
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.value = d;
      this.count = i;
      this.doubleVal = double2;
      this.refMain = arg4;
      Double[] dObjArr = new Double[]{double_, this.refNext.getDoubleEx()};
      this.arrayDeque = new ArrayDeque(CollectionsKt.listOfNotNull(dObjArr));
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      double dVal = HorizontalPoint3.computeDouble(this.ref, this.refAlt, arg.getVec3d().x, arg.getVec3d().z);
      if (this.flagAlt && arg.checkNext() && dVal > this.refNext.getDoubleEx()) {
         this.flagNext = true;
      }

      Rotation rot = HorizontalPoint.compute(this.refAlt, arg, this.refMain);
      if (this.flagNext) {
         return new MovementSimulationInput(0.0, 0.0, false, false, false, false, rot, null, null, 447, null);
      }

      if (this.flagAlt && !arg.checkNext()) {
      MovementSimulationInput movementSimulationInput;
         double dVal2 = this.refNext.checkNext() ? 1.0 : 0.0;
         HorizontalPoint2 horizontalPoint2 = this.refSub;
         if (this.refSub == null) {
            horizontalPoint2 = this.ref;
         }

         movementSimulationInput = new MovementSimulationInput(
            dVal2,
            HorizontalPoint.computeDoubleAlt(horizontalPoint2, this.refAlt, arg),
            false,
            false,
            this.refNext.checkAlt() && this.refNext.checkNext(),
            false,
            rot,
            null,
            null,
            428,
            null
         );
         return movementSimulationInput;
      } else {
         if (!this.flag) {
            if (dVal > this.value && arg.checkNext()) {
               return new MovementSimulationInput(-1.0, 0.0, false, false, false, false, rot, null, null, 446, null);
            }

            this.flag = true;
         }

         double dVal3 = HorizontalPoint3.computeDouble(this.ref, this.refAlt, arg.getVec3d().x + arg.getVec3dNext().x, arg.getVec3d().z + arg.getVec3dNext().z)
            - dVal;
         boolean flag2 = false;
         if (arg.checkNext() && !((Collection)this.arrayDeque).isEmpty()) {
            boolean flag3 = this.arrayDeque.size() == 1;
            boolean flag4 = flag3 && this.doubleVal != null
               ? dVal > this.doubleVal
               : (
                  !flag3 && this.count != 0
                     ? dVal3 >= 0.0 && HorizontalPoint.matches(this.ref, this.refAlt, arg, dVal, ((Number)this.arrayDeque.first()).doubleValue())
                     : HorizontalPoint.matches(this.ref, this.refAlt, arg, dVal, ((Number)this.arrayDeque.first()).doubleValue())
               );
            if (flag4) {
               flag2 = true;
               if (flag3) {
                  this.flagAlt = true;
                  if (this.doubleVal != null) {
                     this.refSub = HorizontalPoint2.compute(this.ref, arg.getVec3d().x, 0.0, arg.getVec3d().z, 2, null);
                  }
               } else {
                  this.integer = i;
               }

               this.arrayDeque.removeFirst();
            }
         }

         boolean flag5;
         if (this.integer != null) {
            int num = this.integer.intValue();
            boolean flag6 = false;
            flag5 = i - num >= this.count;
         } else {
            flag5 = true;
         }

         boolean flag7 = flag5;
         double dVal4 = flag7 ? 1.0 : 0.0;
         boolean flag8 = this.refNext.checkAlt();
         boolean flag9 = flag2;
         return new MovementSimulationInput(dVal4, 0.0, flag9, false, flag8, false, rot, null, null, 426, null);
      }
   }
}
