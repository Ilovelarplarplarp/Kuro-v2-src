package kuro.ui.layout;

public final class LayoutComponent2 {
   public static final long PE = System.nanoTime();
   public static double PF = 0.0;
   public static double PG = Double.NaN;
   public static double value = 0.0;

   public static double getDoubleAlt() {
      return (System.nanoTime() - PE) / 1000000.0 + value;
   }

   public static void updateAlt() {
      PF = Double.isNaN(PG) ? getDoubleAlt() : PG;
   }

   public static double getDouble() {
      return PF;
   }

   public static void apply(double d) {
      PG = d;
      PF = d;
   }

   public static void update() {
      if (!Double.isNaN(PG)) {
         value = value + Math.max(0.0, PG - getDoubleAlt());
      }

      PG = Double.NaN;
   }

   public static boolean check() {
      return !Double.isNaN(PG);
   }
}
