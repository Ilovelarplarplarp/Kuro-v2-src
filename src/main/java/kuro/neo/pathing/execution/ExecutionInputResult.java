package kuro.neo.pathing.execution;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.MovementSimulationInput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface ExecutionInputResult permits ExecutionInputResult.Apply, ExecutionInputResult.Complete, ExecutionInputResult.Rejected {
   final class Apply implements ExecutionInputResult {
      public final int count;
      @NotNull
      public final MovementSimulationInput ref;

      public Apply(int i, @NotNull MovementSimulationInput arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.count = i;
         this.ref = arg;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final MovementSimulationInput get() {
         return this.ref;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final MovementSimulationInput getAlt() {
         return this.ref;
      }

      @NotNull
      public final ExecutionInputResult.Apply compute(int i, @NotNull MovementSimulationInput arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new ExecutionInputResult.Apply(i, arg);
      }

      public static ExecutionInputResult.Apply compute(ExecutionInputResult.Apply arg, int i, MovementSimulationInput arg2, int j, Object object) {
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
         return "Apply(frame=" + this.count + ", input=" + this.ref + ")";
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
         } else if (!(object instanceof ExecutionInputResult.Apply apply)) {
            return false;
         } else {
            return this.count != apply.count ? false : Intrinsics.areEqual(this.ref, apply.ref);
         }
      }
   }

   final class Complete implements ExecutionInputResult {
      @NotNull
      public static final ExecutionInputResult.Complete REF = new ExecutionInputResult.Complete();

      @NotNull
      @Override
      public String toString() {
         return "Complete";
      }

      @Override
      public int hashCode() {
         return -1218065740;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof ExecutionInputResult.Complete;
      }
   }

   final class Rejected implements ExecutionInputResult {
      public final int count;
      @NotNull
      public final ExecutionDeviation ref;

      public Rejected(int i, @NotNull ExecutionDeviation arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.count = i;
         this.ref = arg;
      }

      public final int getIntAlt() {
         return this.count;
      }

      @NotNull
      public final ExecutionDeviation getAlt() {
         return this.ref;
      }

      public final int getInt() {
         return this.count;
      }

      @NotNull
      public final ExecutionDeviation get() {
         return this.ref;
      }

      @NotNull
      public final ExecutionInputResult.Rejected compute(int i, @NotNull ExecutionDeviation arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new ExecutionInputResult.Rejected(i, arg);
      }

      public static ExecutionInputResult.Rejected compute(ExecutionInputResult.Rejected arg, int i, ExecutionDeviation arg2, int j, Object object) {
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
         } else if (!(object instanceof ExecutionInputResult.Rejected rejected)) {
            return false;
         } else {
            return this.count != rejected.count ? false : Intrinsics.areEqual(this.ref, rejected.ref);
         }
      }
   }
}
