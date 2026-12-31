package kuro.ui.menu;

public final class MenuComponent16 {
   public static final double ZJ = 8.0;
   public static final double ZK = 0.72;
   public static final double ZL = 0.8;

   public static double computeDouble(double d, double e, double f) {
      double dVal = (d - 16.0 - e) / f;
      return Math.max(0.72, Math.min(1.0, dVal));
   }
}
