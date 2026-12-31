package kuro.neo.pathing.rollout;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.physics.SimulationEnvironmentException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface TrajectoryRolloutTermination
   permits TrajectoryRolloutTermination.Blocked,
   TrajectoryRolloutTermination.Completed,
   TrajectoryRolloutTermination.Rejected {
   final class Blocked implements TrajectoryRolloutTermination {
      public final int count;
      @NotNull
      public final PathingSection ref;

      public Blocked(int i, @NotNull PathingSection arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.count = i;
         this.ref = arg;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final PathingSection getAlt() {
         return this.ref;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final PathingSection get() {
         return this.ref;
      }

      @NotNull
      public final TrajectoryRolloutTermination.Blocked compute(int i, @NotNull PathingSection arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new TrajectoryRolloutTermination.Blocked(i, arg);
      }

      public static TrajectoryRolloutTermination.Blocked compute(TrajectoryRolloutTermination.Blocked arg, int i, PathingSection arg2, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            arg2 = arg.ref;
         }

         return arg.compute(i, arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Blocked(frame=" + this.count + ", section=" + this.ref + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + this.ref.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryRolloutTermination.Blocked blocked)) {
            return false;
         } else {
            return this.count != blocked.count ? false : Intrinsics.areEqual(this.ref, blocked.ref);
         }
      }
   }

   final class Completed implements TrajectoryRolloutTermination {
      @NotNull
      public static final TrajectoryRolloutTermination.Completed REF = new TrajectoryRolloutTermination.Completed();

      @NotNull
      @Override
      public String toString() {
         return "Completed";
      }

      @Override
      public int hashCode() {
         return 1569600866;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof TrajectoryRolloutTermination.Completed;
      }
   }

   final class Rejected implements TrajectoryRolloutTermination {
      public final int count;
      @NotNull
      public final SimulationEnvironmentException ref;

      public Rejected(int i, @NotNull SimulationEnvironmentException arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.count = i;
         this.ref = arg;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final SimulationEnvironmentException getAlt() {
         return this.ref;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final SimulationEnvironmentException get() {
         return this.ref;
      }

      @NotNull
      public final TrajectoryRolloutTermination.Rejected compute(int i, @NotNull SimulationEnvironmentException arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new TrajectoryRolloutTermination.Rejected(i, arg);
      }

      public static TrajectoryRolloutTermination.Rejected compute(
         TrajectoryRolloutTermination.Rejected arg, int i, SimulationEnvironmentException arg2, int j, Object object
      ) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         if ((j & 2) != 0) {
            arg2 = arg.ref;
         }

         return arg.compute(i, arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Rejected(frame=" + this.count + ", failure=" + this.ref + ")";
      }

      @Override
      public int hashCode() {
         int num = Integer.hashCode(this.count);
         return num * 31 + this.ref.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TrajectoryRolloutTermination.Rejected rejected)) {
            return false;
         } else {
            return this.count != rejected.count ? false : Intrinsics.areEqual(this.ref, rejected.ref);
         }
      }
   }
}
