package kuro.module.combat.hunter;

import kuro.render.gui.GuiComponent30;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class HunterComponent2 {
   public static boolean check() {
      return getVec3d() != null;
   }

   public static Vec3d getVec3d() {
      return GuiComponent30.getVec3d() != null ? GuiComponent30.getVec3d() : null;
   }

   public static Vector4f computeVector4f(double d, double e, double f) {
      if (GuiComponent30.getVec3d() != null && GuiComponent30.getMatrix4fAlt() != null && GuiComponent30.getMatrix4f() != null) {
         Vec3d vec = GuiComponent30.getVec3d();
         Matrix4f mat = GuiComponent30.getMatrix4fAlt();
         Matrix4f mat2 = GuiComponent30.getMatrix4f();
         Vector4f vector4f = new Vector4f((float)(d - vec.x), (float)(e - vec.y), (float)(f - vec.z), 1.0F);
         mat.transform(vector4f);
         mat2.transform(vector4f);
         return vector4f;
      } else {
         return null;
      }
   }

   public static float[] compute(double d, double e, double f) {
      Window window = MinecraftClient.getInstance().getWindow();
      Vector4f vector4f = computeVector4f(d, e, f);
      return vector4f != null && !(vector4f.w <= 0.05F)
         ? new float[]{(vector4f.x / vector4f.w * 0.5F + 0.5F) * window.getScaledWidth(), (0.5F - vector4f.y / vector4f.w * 0.5F) * window.getScaledHeight()}
         : null;
   }

   public static float[] computeAlt(double d, double e, double f) {
      Window window = MinecraftClient.getInstance().getWindow();
      float fVal = window.getScaledWidth();
      float fVal2 = window.getScaledHeight();
      Vector4f vector4f = computeVector4f(d, e, f);
      if (vector4f == null) {
         return new float[]{fVal / 2.0F, 0.0F};
      }

      if (vector4f.w > 0.05F) {
         return new float[]{(vector4f.x / vector4f.w * 0.5F + 0.5F) * fVal, (0.5F - vector4f.y / vector4f.w * 0.5F) * fVal2};
      }

      float fVal3 = vector4f.x;
      float fVal4 = -vector4f.y;
      float fVal5 = Math.max(1.0E-4F, (float)Math.hypot(fVal3, fVal4));
      float fVal6 = (float)Math.hypot(fVal, fVal2);
      return new float[]{fVal / 2.0F + fVal3 / fVal5 * fVal6, fVal2 / 2.0F + fVal4 / fVal5 * fVal6};
   }
}
