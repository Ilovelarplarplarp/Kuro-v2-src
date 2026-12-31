package kuro.neo.pathing.launch;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ArcPath {
   @NotNull
   public static final ArcPath.Companion REF = new ArcPath.Companion();
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final double valueSub;
   public final double valueExtra;
   public final double valueCore;
   public final double valueAux;
   public final double value_8;

   public ArcPath(double d, double e, double f, double g, double h, double i, double j, double k, double l) {
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.valueMain = g;
      this.valueSub = h;
      this.valueExtra = i;
      this.valueCore = j;
      this.valueAux = k;
      this.value_8 = l;
   }

   public ArcPath(
      double d, double e, double f, double g, double h, double i, double j, double k, double l, int m, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(d, e, f, g, ((m & 16) != 0 ? Double.POSITIVE_INFINITY : h), ((m & 32) != 0 ? d : i), ((m & 64) != 0 ? e : j), ((m & 128) != 0 ? f : k), ((m & 256) != 0 ? g : l));
   }

   public final double getDouble() {
      return this.valueSub;
   }

   public final double computeDoubleAlt(double d) {
      return d <= this.valueSub ? this.value + this.valueNext * d : this.valueExtra + this.valueAux * (d - this.valueSub);
   }

   public final double computeDouble(double d) {
      return d <= this.valueSub ? this.valueAlt + this.valueMain * d : this.valueCore + this.value_8 * (d - this.valueSub);
   }

   @NotNull
   public final ArcPath compute(double d, double e) {
      return new ArcPath(
         this.value + d, this.valueAlt + e, this.valueNext, this.valueMain, this.valueSub, this.valueExtra + d, this.valueCore + e, this.valueAux, this.value_8
      );
   }

   public static final class Companion {
      public Companion() {
      }

      @Nullable
      public final ArcPath compute(double d, double e, double f, double g, double h, double i, double j) {
         double dVal = f - d;
         double dVal2 = g - e;
         double dVal3 = Math.hypot(dVal, dVal2);
         double dVal4 = h - f;
         double dVal5 = i - g;
         double dVal6 = Math.hypot(dVal4, dVal5);
         if (dVal3 <= 1.0E-9 || dVal6 <= 1.0E-9) {
            return null;
         } else if (j >= dVal3) {
            double dVal7 = j - dVal3;
            return new ArcPath(f + dVal4 / dVal6 * dVal7, g + dVal5 / dVal6 * dVal7, dVal4 / dVal6, dVal5 / dVal6, 0.0, 0.0, 0.0, 0.0, 0.0, 496, null);
         } else {
            return new ArcPath(d + dVal / dVal3 * j, e + dVal2 / dVal3 * j, dVal / dVal3, dVal2 / dVal3, dVal3 - j, f, g, dVal4 / dVal6, dVal5 / dVal6);
         }
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
