package kuro.core.io;

public final class IoComponent4 {
   public static final float AMOUNT = 16.0F;
   public static volatile boolean flag = false;

   public static boolean check() {
      return flag;
   }

   public static void apply(boolean bl) {
      flag = bl;
   }

   public static float computeFloat(float f) {
      return flag ? Math.max(f, 16.0F) : f;
   }
}
