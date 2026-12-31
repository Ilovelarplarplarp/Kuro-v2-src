package kuro.neo.pathing.graph;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface TailCost permits TailCost.Bounds, TailCost.Exact, TailCost.Unreachable {
   double getDoubleAlt();

   final class Bounds implements TailCost {
      public final double value;
      @Nullable
      public final Double doubleVal;

      public Bounds(double d, @Nullable Double double_) {
         this.value = d;
         this.doubleVal = double_;
      }

      @Override
      public double getDoubleAlt() {
         return this.value;
      }

      @Nullable
      public final Double getDoubleNext() {
         return this.doubleVal;
      }

      public final double getDouble() {
         return this.value;
      }

      @Nullable
      public final Double getDoubleMain() {
         return this.doubleVal;
      }

      @NotNull
      public final TailCost.Bounds compute(double d, @Nullable Double double_) {
         return new TailCost.Bounds(d, double_);
      }

      public static TailCost.Bounds compute(TailCost.Bounds arg, double d, Double double_, int i, Object object) {
         if ((i & 1) != 0) {
            d = arg.value;
         }

         if ((i & 2) != 0) {
            double_ = arg.doubleVal;
         }

         return arg.compute(d, double_);
      }

      @NotNull
      @Override
      public String toString() {
         return "Bounds(lowerBound=" + this.value + ", upperBound=" + this.doubleVal + ")";
      }

      @Override
      public int hashCode() {
         int num = Double.hashCode(this.value);
         return num * 31 + (this.doubleVal == null ? 0 : this.doubleVal.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof TailCost.Bounds bounds)) {
            return false;
         } else {
            return Double.compare(this.value, bounds.value) != 0 ? false : Intrinsics.areEqual(this.doubleVal, bounds.doubleVal);
         }
      }
   }

   final class Exact implements TailCost {
      public final double value;

      public Exact(double d) {
         this.value = d;
      }

      public final double getDouble() {
         return this.value;
      }

      @Override
      public double getDoubleAlt() {
         return this.value;
      }

      public final double getDoubleNext() {
         return this.value;
      }

      @NotNull
      public final TailCost.Exact compute(double d) {
         return new TailCost.Exact(d);
      }

      public static TailCost.Exact compute(TailCost.Exact arg, double d, int i, Object object) {
         if ((i & 1) != 0) {
            d = arg.value;
         }

         return arg.compute(d);
      }

      @NotNull
      @Override
      public String toString() {
         return "Exact(ticks=" + this.value + ")";
      }

      @Override
      public int hashCode() {
         return Double.hashCode(this.value);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof TailCost.Exact exact) ? false : Double.compare(this.value, exact.value) == 0;
         }
      }
   }

   final class Unreachable implements TailCost {
      @NotNull
      public static final TailCost.Unreachable REF = new TailCost.Unreachable();
      public static final double VALUE = Double.POSITIVE_INFINITY;

      @Override
      public double getDoubleAlt() {
         return VALUE;
      }

      @NotNull
      @Override
      public String toString() {
         return "Unreachable";
      }

      @Override
      public int hashCode() {
         return 576622833;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof TailCost.Unreachable;
      }
   }
}
