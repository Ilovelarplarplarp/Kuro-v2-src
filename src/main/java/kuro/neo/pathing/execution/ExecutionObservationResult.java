package kuro.neo.pathing.execution;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface ExecutionObservationResult
   permits ExecutionObservationResult.Accepted,
   ExecutionObservationResult.Complete,
   ExecutionObservationResult.Rejected {
   final class Accepted implements ExecutionObservationResult {
      @NotNull
      public static final ExecutionObservationResult.Accepted REF = new ExecutionObservationResult.Accepted();

      @NotNull
      @Override
      public String toString() {
         return "Accepted";
      }

      @Override
      public int hashCode() {
         return -665421440;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof ExecutionObservationResult.Accepted;
      }
   }

   final class Complete implements ExecutionObservationResult {
      @NotNull
      public static final ExecutionObservationResult.Complete REF = new ExecutionObservationResult.Complete();

      @NotNull
      @Override
      public String toString() {
         return "Complete";
      }

      @Override
      public int hashCode() {
         return 881658642;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof ExecutionObservationResult.Complete;
      }
   }

   final class Rejected implements ExecutionObservationResult {
      public final int count;
      @NotNull
      public final ExecutionDeviation ref;

      public Rejected(int i, @NotNull ExecutionDeviation arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.count = i;
         this.ref = arg;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final ExecutionDeviation getAlt() {
         return this.ref;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final ExecutionDeviation get() {
         return this.ref;
      }

      @NotNull
      public final ExecutionObservationResult.Rejected compute(int i, @NotNull ExecutionDeviation arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new ExecutionObservationResult.Rejected(i, arg);
      }

      public static ExecutionObservationResult.Rejected compute(ExecutionObservationResult.Rejected arg, int i, ExecutionDeviation arg2, int j, Object object) {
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
         return "Rejected(frame=" + this.count + ", deviation=" + this.ref + ")";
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
         } else if (!(object instanceof ExecutionObservationResult.Rejected rejected)) {
            return false;
         } else {
            return this.count != rejected.count ? false : Intrinsics.areEqual(this.ref, rejected.ref);
         }
      }
   }
}
