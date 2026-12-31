package kuro.neo.pathing.rollout;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SimulatedTrajectoryFrame {
   public final int count;
   @NotNull
   public final MovementSimulationInput ref;
   @NotNull
   public final MovementSimulationState refAlt;

   public SimulatedTrajectoryFrame(int i, @NotNull MovementSimulationInput arg, @NotNull MovementSimulationState arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.count = i;
      this.ref = arg;
      this.refAlt = arg2;
   }

   public final int getInt() {
      return this.count;
   }

   @NotNull
   public final MovementSimulationInput get() {
      return this.ref;
   }

   @NotNull
   public final MovementSimulationState getAlt() {
      return this.refAlt;
   }

   public final int getIntAlt() {
      return this.count;
   }

   @NotNull
   public final MovementSimulationInput getMain() {
      return this.ref;
   }

   @NotNull
   public final MovementSimulationState getNext() {
      return this.refAlt;
   }

   @NotNull
   public final SimulatedTrajectoryFrame compute(int i, @NotNull MovementSimulationInput arg, @NotNull MovementSimulationState arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return new SimulatedTrajectoryFrame(i, arg, arg2);
   }

   public static SimulatedTrajectoryFrame compute(
      SimulatedTrajectoryFrame arg, int i, MovementSimulationInput arg2, MovementSimulationState arg3, int j, Object object
   ) {
      if ((j & 1) != 0) {
         i = arg.count;
      }

      if ((j & 2) != 0) {
         arg2 = arg.ref;
      }

      if ((j & 4) != 0) {
         arg3 = arg.refAlt;
      }

      return arg.compute(i, arg2, arg3);
   }

   @NotNull
   @Override
   public String toString() {
      return "SimulatedTrajectoryFrame(index=" + this.count + ", input=" + this.ref + ", state=" + this.refAlt + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.count);
      num = num * 31 + this.ref.hashCode();
      return num * 31 + this.refAlt.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof SimulatedTrajectoryFrame simulatedTrajectoryFrame)) {
         return false;
      } else if (this.count != simulatedTrajectoryFrame.count) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.ref, simulatedTrajectoryFrame.ref) ? false : Intrinsics.areEqual(this.refAlt, simulatedTrajectoryFrame.refAlt);
      }
   }
}
