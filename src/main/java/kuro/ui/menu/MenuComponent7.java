package kuro.ui.menu;

public final class MenuComponent7 {
   public static final double VT = 8.0;

   public static long getLong() {
      return System.nanoTime();
   }

   public static void apply(String string, long l) {
      double dVal = (System.nanoTime() - l) / 1000000.0;
      if (dVal > 8.0) {
         System.out.println("[Kuro+] perf " + string + " " + Math.round(dVal) + " ms");
      }
   }
}
