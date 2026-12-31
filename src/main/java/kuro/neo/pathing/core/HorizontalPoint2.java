package kuro.neo.pathing.core;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HorizontalPoint2 {
   public final double value;
   public final double valueAlt;
   public final double valueNext;

   public HorizontalPoint2(double d, double e, double f) {
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
   }

   public final double getDoubleExtra() {
      return this.value;
   }

   public final double getDoubleSub() {
      return this.valueAlt;
   }

   public final double getDouble() {
      return this.valueNext;
   }

   public final double getDoubleNext() {
      return this.value;
   }

   public final double getDoubleMain() {
      return this.valueAlt;
   }

   public final double getDoubleAlt() {
      return this.valueNext;
   }

   @NotNull
   public final HorizontalPoint2 compute(double d, double e, double f) {
      return new HorizontalPoint2(d, e, f);
   }

   public static HorizontalPoint2 compute(HorizontalPoint2 arg, double d, double e, double f, int i, Object object) {
      if ((i & 1) != 0) {
         d = arg.value;
      }

      if ((i & 2) != 0) {
         e = arg.valueAlt;
      }

      if ((i & 4) != 0) {
         f = arg.valueNext;
      }

      return arg.compute(d, e, f);
   }

   @NotNull
   @Override
   public String toString() {
      return "HorizontalPoint(x=" + this.value + ", y=" + this.valueAlt + ", z=" + this.valueNext + ")";
   }

   @Override
   public int hashCode() {
      int num = Double.hashCode(this.value);
      num = num * 31 + Double.hashCode(this.valueAlt);
      return num * 31 + Double.hashCode(this.valueNext);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof HorizontalPoint2 horizontalPoint2)) {
         return false;
      } else if (Double.compare(this.value, horizontalPoint2.value) != 0) {
         return false;
      } else {
         return Double.compare(this.valueAlt, horizontalPoint2.valueAlt) != 0 ? false : Double.compare(this.valueNext, horizontalPoint2.valueNext) == 0;
      }
   }
}
