package kuro.neo.pathing.execution;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.MouseLook;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.search.TrajectoryPlan2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TrajectoryExecutionCursor {
   @NotNull
   public static final TrajectoryExecutionCursor.Companion REF = new TrajectoryExecutionCursor.Companion();
   @NotNull
   public final TrajectoryPlan2 ref;
   public int count;
   @NotNull
   public double[] valueArray;
   public final double value;
   public boolean flag;
   public int countAlt;
   @Nullable
   public ExecutionDeviation refAlt;
   @Deprecated
   public static final double VALUE = 5.0E-4;
   @Deprecated
   public static final double VALUEAlt = 1.0E-4;
   @Deprecated
   public static final double VALUENext = 5.0E-4;
   @Deprecated
   public static final double VALUEMain = 0.001;
   @Deprecated
   public static final double VALUESub = 1.0E-6;
   @Deprecated
   public static final int COUNT = 3;

   public TrajectoryExecutionCursor(@NotNull TrajectoryPlan2 arg, int i) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.ref = arg;
      this.count = i;
      PlayerPhysicsProfile playerPhysicsProfile = this.ref.getAlt();
      TrajectoryExecutionCursor trajectoryExecutionCursor = this;
      boolean flag2 = false;
      double[] dValArr = new double[]{
         playerPhysicsProfile.getDouble_21() - playerPhysicsProfile.getDouble_26(), playerPhysicsProfile.getDouble_21() - playerPhysicsProfile.getDouble_29(), playerPhysicsProfile.getDouble_26() - playerPhysicsProfile.getDouble_29()
      };
      trajectoryExecutionCursor.valueArray = dValArr;
      MouseLook mouseLook = this.ref.getAlt().getAlt();
      this.value = mouseLook != null ? RangesKt.coerceAtLeast(mouseLook.getDoubleNext(), 0.001) : 0.001;
      if (0 <= i ? i > this.ref.get().getInt() : true) {
         boolean flag3 = false;
         String str = "Cannot resume outside the tape";
         throw new IllegalArgumentException(str.toString());
      }
   }

   public TrajectoryExecutionCursor(TrajectoryPlan2 arg, int i, int j, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, ((j & 2) != 0 ? 0 : i));
   }

   @NotNull
   public final TrajectoryPlan2 get() {
      return this.ref;
   }

   public final int getInt() {
      return this.count;
   }

   public final boolean check() {
      return this.flag;
   }

   @NotNull
   public final ExecutionInputResult compute(@NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ExecutionDeviation executionDeviation = this.refAlt;
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation2 = executionDeviation;
         boolean flag2 = false;
         return new ExecutionInputResult.Rejected(this.count, executionDeviation2);
      }

      if (this.flag) {
         return this.computeAlt(new ExecutionDeviation.Protocol("Previous input has not been observed"));
      }

      MovementSimulationState movementSimulationState = this.count == 0 ? this.ref.getNext() : this.ref.getListMain().get(this.count - 1).getAlt();
      ExecutionDeviation executionDeviation3 = this.compute(movementSimulationState, arg);
      if (executionDeviation3 != null) {
         ExecutionDeviation executionDeviation4 = executionDeviation3;
         boolean flag3 = false;
         return this.computeAlt(executionDeviation4);
      }

      if (this.count >= this.ref.get().getInt()) {
         return ExecutionInputResult.Complete.REF;
      }

      MovementSimulationInput movementSimulationInput = this.ref.get().compute(this.count);
      boolean flag4 = false;
      MovementSimulationInput movementSimulationInput2 = this.matches(movementSimulationInput, movementSimulationState)
         ? MovementSimulationInput.compute(movementSimulationInput, 0.0, 0.0, false, false, true, false, null, null, null, 495, null)
         : movementSimulationInput;
      if (!this.matchesAlt(movementSimulationInput2, movementSimulationState)) {
         ExecutionDeviation executionDeviation5 = this.compute("sprinting", movementSimulationState.check(), arg.check());
         if (executionDeviation5 != null) {
            ExecutionDeviation executionDeviation6 = executionDeviation5;
            boolean flag5 = false;
            return this.computeAlt(executionDeviation6);
         }
      }

      this.flag = true;
      return new ExecutionInputResult.Apply(this.count, movementSimulationInput2);
   }

   public final boolean matches(@NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.compute(
            this.ref.getNext(),
            MovementSimulationState.compute(
               arg,
               null,
               this.ref.getNext().getNext(),
               null,
               null,
               false,
               false,
               false,
               false,
               0,
               null,
               false,
               false,
               false,
               null,
               0,
               false,
               false,
               0.0,
               false,
               false,
               false,
               0,
               null,
               8388605,
               null
            )
         )
         == null;
   }

   @NotNull
   public final ExecutionObservationResult computeAlt(@NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ExecutionDeviation executionDeviation = this.refAlt;
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation2 = executionDeviation;
         boolean flag2 = false;
         return new ExecutionObservationResult.Rejected(this.count, executionDeviation2);
      } else if (!this.flag) {
         return this.compute(new ExecutionDeviation.Protocol("No input is awaiting observation"));
      } else {
         executionDeviation = this.compute(this.ref.getListMain().get(this.count).getAlt(), arg);
         if (executionDeviation != null) {
            ExecutionDeviation executionDeviation3 = executionDeviation;
            boolean flag3 = false;
            return this.compute(executionDeviation3);
         } else {
            int num = this.count++;
            this.flag = false;
            return this.count == this.ref.get().getInt() ? ExecutionObservationResult.Complete.REF : ExecutionObservationResult.Accepted.REF;
         }
      }
   }

   public final ExecutionDeviation compute(MovementSimulationState arg, MovementSimulationState arg2) {
      double dVal = 5.0E-4 + 1.0E-4 * this.count;
      ExecutionDeviation executionDeviation = this.compute("x", arg.getVec3d().x, arg2.getVec3d().x, dVal);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation2 = executionDeviation;
         boolean flag2 = false;
         return executionDeviation2;
      }

      executionDeviation = this.compute("y", arg.getVec3d().y, arg2.getVec3d().y, dVal);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation3 = executionDeviation;
         boolean flag3 = false;
         return executionDeviation3;
      }

      executionDeviation = this.compute("z", arg.getVec3d().z, arg2.getVec3d().z, dVal);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation4 = executionDeviation;
         boolean flag4 = false;
         return executionDeviation4;
      }

      executionDeviation = this.compute("x", arg.getVec3dNext().x, arg2.getVec3dNext().x);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation5 = executionDeviation;
         boolean flag5 = false;
         return executionDeviation5;
      }

      executionDeviation = this.compute("y", arg.getVec3dNext().y, arg2.getVec3dNext().y);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation6 = executionDeviation;
         boolean flag6 = false;
         return executionDeviation6;
      }

      executionDeviation = this.compute("z", arg.getVec3dNext().z, arg2.getVec3dNext().z);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation7 = executionDeviation;
         boolean flag7 = false;
         return executionDeviation7;
      }

      executionDeviation = this.compute("box.minX", arg.getBox().minX, arg2.getBox().minX, dVal);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation8 = executionDeviation;
         boolean flag8 = false;
         return executionDeviation8;
      }

      executionDeviation = this.compute("box.minY", arg.getBox().minY, arg2.getBox().minY, dVal);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation9 = executionDeviation;
         boolean flag9 = false;
         return executionDeviation9;
      }

      executionDeviation = this.compute("box.minZ", arg.getBox().minZ, arg2.getBox().minZ, dVal);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation10 = executionDeviation;
         boolean flag10 = false;
         return executionDeviation10;
      }

      executionDeviation = this.compute("box.maxX", arg.getBox().maxX, arg2.getBox().maxX, dVal);
      if (executionDeviation != null) {
         ExecutionDeviation executionDeviation11 = executionDeviation;
         boolean flag11 = false;
         return executionDeviation11;
      }

      executionDeviation = this.compute("box.maxY", arg.getBox().maxY, arg2.getBox().maxY, dVal);
      if (executionDeviation != null) {
         if (!this.matches(arg, arg2) || this.countAlt >= 3) {
            return executionDeviation;
         }

         int num = this.countAlt++;
      } else {
         this.countAlt = 0;
      }

      ExecutionDeviation executionDeviation12 = this.compute("box.maxZ", arg.getBox().maxZ, arg2.getBox().maxZ, dVal);
      if (executionDeviation12 != null) {
         ExecutionDeviation executionDeviation13 = executionDeviation12;
         boolean flag12 = false;
         return executionDeviation13;
      } else if (Math.abs(Rotation.REF.computeDouble(arg.getNext().getDoubleNext() - arg2.getNext().getDoubleNext())) > this.value) {
         return new ExecutionDeviation.Rotation("yaw", arg.getNext().getDoubleNext(), arg2.getNext().getDoubleNext());
      } else {
         executionDeviation12 = this.compute("onGround", arg.checkNext(), arg2.checkNext());
         if (executionDeviation12 != null) {
            ExecutionDeviation executionDeviation14 = executionDeviation12;
            boolean flag13 = false;
            return executionDeviation14;
         } else {
            executionDeviation12 = this.compute("horizontalCollision", arg.check_13(), arg2.check_13());
            if (executionDeviation12 != null) {
               ExecutionDeviation executionDeviation15 = executionDeviation12;
               boolean flag14 = false;
               return executionDeviation15;
            } else {
               executionDeviation12 = this.compute("verticalCollision", arg.check_10(), arg2.check_10());
               if (executionDeviation12 != null) {
                  ExecutionDeviation executionDeviation16 = executionDeviation12;
                  boolean flag15 = false;
                  return executionDeviation16;
               } else {
                  executionDeviation12 = this.compute("jumping", arg.checkCore(), arg2.checkCore());
                  if (executionDeviation12 != null) {
                     ExecutionDeviation executionDeviation17 = executionDeviation12;
                     boolean flag16 = false;
                     return executionDeviation17;
                  } else {
                     executionDeviation12 = this.compute("sneaking", arg.checkExt(), arg2.checkExt());
                     if (executionDeviation12 != null) {
                        ExecutionDeviation executionDeviation18 = executionDeviation12;
                        boolean flag17 = false;
                        return executionDeviation18;
                     } else if (!Intrinsics.areEqual(arg.getBlockPosNext(), arg2.getBlockPosNext())) {
                        return new ExecutionDeviation.BlockPosition("velocityAffectingPos", arg.getBlockPosNext(), arg2.getBlockPosNext());
                     } else {
                        return !Intrinsics.areEqual(arg.getBlockPosAlt(), arg2.getBlockPosAlt())
                           ? new ExecutionDeviation.SupportingBlock(arg.getBlockPosAlt(), arg2.getBlockPosAlt())
                           : null;
                     }
                  }
               }
            }
         }
      }
   }

   public final boolean matches(MovementSimulationInput arg, MovementSimulationState arg2) {
      return arg2.check() && !arg.checkSub() && !arg.checkMain() && arg.getDoubleAlt() > 1.0E-5F;
   }

   public final boolean matchesAlt(MovementSimulationInput arg, MovementSimulationState arg2) {
      boolean flag2 = arg.getDoubleAlt() > 1.0E-5F;
      boolean flag3 = !flag2 || arg2.check_13() && !arg2.check_15();
      boolean flag4 = arg.checkSub() && flag2 && !arg.checkMain();
      return flag3 || flag4;
   }

   public final ExecutionDeviation compute(String string, double d, double e, double f) {
      return Math.abs(d - e) <= f ? null : new ExecutionDeviation.Position(string, d, e);
   }

   public final ExecutionDeviation compute(String string, double d, double e) {
      return Math.abs(d - e) <= 5.0E-4 ? null : new ExecutionDeviation.Velocity(string, d, e);
   }

   public final ExecutionDeviation compute(String string, boolean bl, boolean bl2) {
      return bl == bl2 ? null : new ExecutionDeviation.Flag(string, bl, bl2);
   }

   public final ExecutionInputResult.Rejected computeAlt(ExecutionDeviation arg) {
      this.refAlt = arg;
      return new ExecutionInputResult.Rejected(this.count, arg);
   }

   public final ExecutionObservationResult.Rejected compute(ExecutionDeviation arg) {
      this.refAlt = arg;
      return new ExecutionObservationResult.Rejected(this.count, arg);
   }

   public final boolean matches(MovementSimulationState arg, MovementSimulationState arg2) {
      if (arg.checkExt() != arg2.checkExt()) {
         return false;
      }

      double dVal = arg.getBox().maxY - arg.getBox().minY;
      double dVal2 = arg2.getBox().maxY - arg2.getBox().minY;
      double dVal3 = Math.abs(dVal - dVal2);
      double[] dValArr = this.valueArray;
      boolean flag2 = false;
      int num = 0;
      int num2 = dValArr.length;

      boolean flag3;
      while (true) {
         if (num >= num2) {
            flag3 = false;
            break;
         }

         double dVal4 = dValArr[num];
         double dVal5 = dVal4;
         boolean flag4 = false;
         if (Math.abs(dVal3 - dVal5) < 1.0E-6) {
            flag3 = true;
            break;
         }

         num++;
      }

      return flag3;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
