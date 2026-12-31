package kuro.input;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public class InputComponent2 {
   public static final MinecraftClient Ll = MinecraftClient.getInstance();
   public static boolean Lm = false;
   public static float amount = 0.0F;
   public static float amountAlt = 0.0F;
   public static float IU = 0.0F;
   public static float IV = 0.0F;

   public static float[] compute(Vec3d vec3d, Vec3d vec3d2) {
      double dVal = vec3d2.x - vec3d.x;
      double dVal2 = vec3d2.y - vec3d.y;
      double dVal3 = vec3d2.z - vec3d.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = (float)(Math.atan2(dVal3, dVal) * 180.0 / Math.PI) - 90.0F;
      float fVal2 = (float)(-(Math.atan2(dVal2, dVal4) * 180.0 / Math.PI));
      return new float[]{fVal, fVal2};
   }

   public static float[] compute(Entity entity) {
      return Ll.player == null ? new float[]{0.0F, 0.0F} : compute(Ll.player.getEyePos(), entity.getEntityPos().add(0.0, entity.getHeight() / 2.0F, 0.0));
   }

   public static float[] compute(Vec3d vec3d) {
      return Ll.player == null ? new float[]{0.0F, 0.0F} : compute(Ll.player.getEyePos(), vec3d);
   }

   public static void apply(float f, float g) {
      if (Ll.player != null) {
         amount = computeFloat(f);
         amountAlt = Math.clamp(g, -90.0F, 90.0F);
         Lm = true;
         InputComponent11.apply(amount, amountAlt, 10.0F);
         InputComponent12.applyNext(amount, amountAlt);
      }
   }

   public static void update() {
      Lm = false;
      amount = 0.0F;
      amountAlt = 0.0F;
      InputComponent11.updateCore();
      InputComponent12.update();
   }

   public static float getFloatAlt() {
      if (InputComponent12.check()) {
         return InputComponent12.getFloat();
      }

      if (InputComponent11.checkAlt()) {
         return InputComponent11.getFloatAux();
      }

      try {
         if (InputComponent6.KK.checkSub()) {
            return InputComponent6.KK.getFloat();
         }
      } catch (Throwable err) {
      }

      if (Lm) {
         return amount;
      } else {
         return Ll.player != null ? Ll.player.getYaw() : 0.0F;
      }
   }

   public static float getFloat() {
      if (InputComponent12.check()) {
         return InputComponent12.getFloatAlt();
      }

      if (InputComponent11.checkAlt()) {
         return InputComponent11.getFloatSub();
      }

      try {
         if (InputComponent6.KK.checkSub()) {
            return InputComponent6.KK.getFloatMain();
         }
      } catch (Throwable err) {
      }

      if (Lm) {
         return amountAlt;
      } else {
         return Ll.player != null ? Ll.player.getPitch() : 0.0F;
      }
   }

   public static boolean check() {
      if (!Lm && !InputComponent11.checkAlt() && !InputComponent12.check()) {
         try {
            return InputComponent6.KK.checkSub();
         } catch (Throwable err) {
            return false;
         }
      } else {
         return true;
      }
   }

   public static float computeFloat(float f) {
      f %= 360.0F;
      if (f >= 180.0F) {
         f -= 360.0F;
      }

      if (f < -180.0F) {
         f += 360.0F;
      }

      return f;
   }

   public static float computeFloat(float f, float g) {
      float fVal = Math.abs(f - g) % 360.0F;
      if (fVal > 180.0F) {
         fVal = 360.0F - fVal;
      }

      return fVal;
   }

   public static float computeFloat(float f, float g, float h) {
      float fVal = computeFloat(g - f);
      if (Math.abs(fVal) <= h) {
         return g;
      } else {
         return fVal > 0.0F ? f + h : f - h;
      }
   }

   public static float[] compute(float f, float g, float h, float i, float j) {
      float fVal = computeFloat(f, h, j);
      float fVal2 = computeFloat(g, i, j);
      return new float[]{fVal, fVal2};
   }

   public static boolean matches(Vec3d vec3d, float f) {
      if (Ll.player == null) {
         return false;
      }

      float[] fValArr = compute(vec3d);
      float fVal = computeFloat(Ll.player.getYaw(), fValArr[0]);
      float fVal2 = computeFloat(Ll.player.getPitch(), fValArr[1]);
      return fVal <= f && fVal2 <= f;
   }

   public static boolean matches(Entity entity, float f) {
      if (Ll.player == null) {
         return false;
      }

      float[] fValArr = compute(entity);
      float fVal = computeFloat(Ll.player.getYaw(), fValArr[0]);
      float fVal2 = computeFloat(Ll.player.getPitch(), fValArr[1]);
      return fVal <= f && fVal2 <= f;
   }

   public static float computeFloat(Vec3d vec3d) {
      if (Ll.player == null) {
         return 0.0F;
      }

      float[] fValArr = compute(vec3d);
      float fVal = computeFloat(Ll.player.getYaw(), fValArr[0]);
      float fVal2 = computeFloat(Ll.player.getPitch(), fValArr[1]);
      return (float)Math.sqrt(fVal * fVal + fVal2 * fVal2);
   }
}
