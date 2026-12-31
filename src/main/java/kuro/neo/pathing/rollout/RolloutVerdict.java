package kuro.neo.pathing.rollout;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface RolloutVerdict permits RolloutVerdict.ContinueType, RolloutVerdict.Failed, RolloutVerdict.Stopped {
   final class ContinueType implements RolloutVerdict {
      @NotNull
      public static final RolloutVerdict.ContinueType REF = new RolloutVerdict.ContinueType();

      @NotNull
      @Override
      public String toString() {
         return "Continue";
      }

      @Override
      public int hashCode() {
         return 805044930;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof RolloutVerdict.ContinueType;
      }
   }

   final class Failed implements RolloutVerdict {
      @NotNull
      public final TrajectoryDiagnostic ref;

      public Failed(@NotNull TrajectoryDiagnostic arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref = arg;
      }

      @NotNull
      public final TrajectoryDiagnostic getAlt() {
         return this.ref;
      }

      @NotNull
      public final TrajectoryDiagnostic get() {
         return this.ref;
      }

      @NotNull
      public final RolloutVerdict.Failed compute(@NotNull TrajectoryDiagnostic arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new RolloutVerdict.Failed(arg);
      }

      public static RolloutVerdict.Failed compute(RolloutVerdict.Failed arg, TrajectoryDiagnostic arg2, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.ref;
         }

         return arg.compute(arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Failed(diagnostic=" + this.ref + ")";
      }

      @Override
      public int hashCode() {
         return this.ref.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof RolloutVerdict.Failed failed) ? false : Intrinsics.areEqual(this.ref, failed.ref);
         }
      }
   }

   final class Stopped implements RolloutVerdict {
      public final int count;

      public Stopped(int i) {
         this.count = i;
      }

      public final int getInt() {
         return this.count;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final RolloutVerdict.Stopped compute(int i) {
         return new RolloutVerdict.Stopped(i);
      }

      public static RolloutVerdict.Stopped compute(RolloutVerdict.Stopped arg, int i, int j, Object object) {
         if ((j & 1) != 0) {
            i = arg.count;
         }

         return arg.compute(i);
      }

      @NotNull
      @Override
      public String toString() {
         return "Stopped(frame=" + this.count + ")";
      }

      @Override
      public int hashCode() {
         return Integer.hashCode(this.count);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof RolloutVerdict.Stopped stopped) ? false : this.count == stopped.count;
         }
      }
   }
}
