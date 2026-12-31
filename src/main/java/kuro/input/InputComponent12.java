package kuro.input;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class InputComponent12 {
   public static float amount = 0.0F;
   public static float amountAlt = 0.0F;
   public static float Me = 0.0F;
   public static float Mf = 0.0F;
   public static float Mg = 0.0F;
   public static boolean flag = false;

   public static float getFloat() {
      return amount;
   }

   public static void apply(float f) {
      amount = f;
   }

   public static float getFloatAlt() {
      return amountAlt;
   }

   public static void applyNext(float f) {
      amountAlt = f;
   }

   public static float getFloatSub() {
      return Me;
   }

   public static float getFloatNext() {
      return Mf;
   }

   public static float getFloatMain() {
      return Mg;
   }

   public static void applyAlt(float f) {
      Mg = f;
   }

   public static boolean check() {
      return flag;
   }

   public static void apply(boolean bl) {
      flag = bl;
   }

   public static void applyAlt(float f, float g) {
      Me = amount;
      Mf = amountAlt;
      amount = amount + MathHelper.wrapDegrees(f - amount);
      amountAlt = Math.clamp(g, -90.0F, 90.0F);
      Mg = 0.0F;
   }

   public static void applyNext(float f, float g) {
      Me = amount;
      Mf = amountAlt;
      Mg = MathHelper.wrapDegrees(f - amount);
      amount = f;
      amountAlt = Math.clamp(g, -90.0F, 90.0F);
   }

   public static void update() {
      Mg = 0.0F;
      flag = false;
   }

   public static void apply(float f, float g) {
      Me = amount;
      Mf = amountAlt;
      amount = amount + MathHelper.wrapDegrees(f - amount);
      amountAlt = Math.clamp(g, -90.0F, 90.0F);
      Mg = 0.0F;
      flag = false;
   }

   public static Vec3d computeVec3d(float f, float g) {
      float fVal = f * (float) (Math.PI / 180.0);
      float fVal2 = -g * (float) (Math.PI / 180.0);
      float fVal3 = MathHelper.cos(fVal);
      float fVal4 = MathHelper.sin(fVal);
      float fVal5 = MathHelper.cos(fVal2);
      float fVal6 = MathHelper.sin(fVal2);
      return new Vec3d(fVal6 * fVal3, -fVal4, fVal5 * fVal3);
   }
}
