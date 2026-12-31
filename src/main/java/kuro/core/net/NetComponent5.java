package kuro.core.net;

public final class NetComponent5 {
   public static double computeDoubleAlt(double d, double e, double f, double g) {
      double dVal = Math.max(0.0, g);
      return Math.max(0.0, d - e * dVal - 0.5 * f * dVal * dVal);
   }

   public static double computeDoubleNext(double d, double e, double f, double g) {
      double dVal = d - e;
      if (dVal <= 0.0) {
         return 0.0;
      }

      if (Math.abs(g) < 1.0E-9) {
         return f > 1.0E-9 ? dVal / f : Double.POSITIVE_INFINITY;
      }

      double dVal2 = f * f + 2.0 * g * dVal;
      if (dVal2 < 0.0) {
         return Double.POSITIVE_INFINITY;
      }

      double dVal3 = Math.sqrt(dVal2);
      double dVal4 = (-f + dVal3) / g;
      double dVal5 = (-f - dVal3) / g;
      double dVal6 = Double.POSITIVE_INFINITY;
      if (dVal4 > 0.0) {
         dVal6 = Math.min(dVal6, dVal4);
      }

      if (dVal5 > 0.0) {
         dVal6 = Math.min(dVal6, dVal5);
      }

      return dVal6;
   }

   public static double computeDouble(double d, double e, int i) {
      if (i > 0 && !(d <= 0.0)) {
         double dVal = Math.clamp(e, 0.0, 0.999);
         return d * (1.0 - Math.pow(dVal, i)) / (1.0 - dVal);
      } else {
         return 0.0;
      }
   }

   public static double computeDouble(double d, double e, double f, double g) {
      return computeDoubleAlt(d, e, f, g);
   }
}
