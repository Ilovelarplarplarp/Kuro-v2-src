package kuro.neo.pathing.core;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Via {
   public final double value;
   public final double valueAlt;

   public Via(double d, double e) {
      this.value = d;
      this.valueAlt = e;
   }

   public final double getDoubleNext() {
      return this.value;
   }

   public final double getDoubleAlt() {
      return this.valueAlt;
   }

   public final double computeDouble(int i, int j, double d) {
      double dVal = Math.hypot(i, j);
      double dVal2 = i - j / dVal * d;
      double dVal3 = j + i / dVal * d;
      return Math.hypot(this.value, this.valueAlt) + Math.hypot(dVal2 - this.value, dVal3 - this.valueAlt) - dVal;
   }

   public static double computeDouble(Via arg, int i, int j, double d, int k, Object object) {
      if ((k & 4) != 0) {
         d = 0.0;
      }

      return arg.computeDouble(i, j, d);
   }

   public final double getDouble() {
      return this.value;
   }

   public final double getDoubleMain() {
      return this.valueAlt;
   }

   @NotNull
   public final Via compute(double d, double e) {
      return new Via(d, e);
   }

   public static Via compute(Via arg, double d, double e, int i, Object object) {
      if ((i & 1) != 0) {
         d = arg.value;
      }

      if ((i & 2) != 0) {
         e = arg.valueAlt;
      }

      return arg.compute(d, e);
   }

   @NotNull
   @Override
   public String toString() {
      return "Via(x=" + this.value + ", z=" + this.valueAlt + ")";
   }

   @Override
   public int hashCode() {
      int num = Double.hashCode(this.value);
      return num * 31 + Double.hashCode(this.valueAlt);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof Via via)) {
         return false;
      } else {
         return Double.compare(this.value, via.value) != 0 ? false : Double.compare(this.valueAlt, via.valueAlt) == 0;
      }
   }
}
