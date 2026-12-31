package kuro.input;

import net.minecraft.util.math.MathHelper;

public final class InputComponent17 {
   public static volatile float amount = Float.NaN;
   public static volatile float amountAlt = Float.NaN;
   public static volatile boolean Md = false;

   public static void apply(float f, float g, boolean bl) {
      amount = f;
      amountAlt = Math.clamp(g, -90.0F, 90.0F);
      Md = bl;
   }

   public static boolean checkAlt() {
      return !Float.isNaN(amount);
   }

   public static boolean check() {
      return Md && checkAlt();
   }

   public static float getFloatAlt() {
      return amount;
   }

   public static float getFloat() {
      return amountAlt;
   }

   public static boolean matches(float f, float g, float h) {
      return !checkAlt() ? false : Math.abs(MathHelper.wrapDegrees(f - amount)) <= h && Math.abs(g - amountAlt) <= h;
   }

   public static void update() {
      amount = Float.NaN;
      amountAlt = Float.NaN;
      Md = false;
   }
}
