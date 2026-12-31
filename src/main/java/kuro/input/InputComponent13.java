package kuro.input;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class InputComponent13 {
   public static final double JU = Math.PI / 180.0;
   public static final double JV = 180.0 / Math.PI;

   public static Vec3d computeVec3d(InputComponent5 arg) {
      float fVal = MathHelper.cos(-arg.getFloat() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float fVal2 = MathHelper.sin(-arg.getFloat() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float fVal3 = -MathHelper.cos(-arg.getFloatAlt() * (float) (Math.PI / 180.0));
      float fVal4 = MathHelper.sin(-arg.getFloatAlt() * (float) (Math.PI / 180.0));
      return new Vec3d(fVal2 * fVal3, fVal4, fVal * fVal3);
   }

   public static InputComponent5 computeAlt(Vec3d vec3d, Vec3d vec3d2, float f, boolean bl) {
      double dVal = vec3d.x - vec3d2.x;
      double dVal2 = vec3d.y - vec3d2.y;
      double dVal3 = vec3d.z - vec3d2.z;
      double dVal4 = Math.atan2(dVal, -dVal3) * (180.0 / Math.PI);
      double dVal5 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      double dVal6 = Math.atan2(dVal2, dVal5) * (180.0 / Math.PI);
      double dVal7 = (int)((dVal4 - f) % 360.0);
      dVal7 = Math.abs(MathHelper.wrapDegrees((float)dVal7));
      if (bl && dVal7 > 90.0) {
         dVal6 = 90.0;
      }

      return new InputComponent5((float)dVal4, (float)dVal6);
   }

   public static InputComponent5 compute(Vec3d vec3d, Vec3d vec3d2, float f, boolean bl) {
      return computeAlt(vec3d, vec3d2, f, bl);
   }

   public static InputComponent5 compute(InputComponent5 arg, InputComponent5 arg2) {
      float fVal = MathHelper.wrapDegrees(arg2.getFloat()) - MathHelper.wrapDegrees(arg.getFloat());
      if (fVal <= -180.0F) {
         fVal += 360.0F;
      } else if (fVal > 180.0F) {
         fVal -= 360.0F;
      }

      return new InputComponent5(fVal, arg2.getFloatAlt() - arg.getFloatAlt());
   }

   public static InputComponent5 compute(Vec3d vec3d, Vec3d vec3d2, float f, float g) {
      double dVal = vec3d.x - vec3d2.x;
      double dVal2 = vec3d.y - vec3d2.y;
      double dVal3 = vec3d.z - vec3d2.z;
      double dVal4 = Math.atan2(dVal, -dVal3) * (180.0 / Math.PI);
      double dVal5 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      double dVal6 = Math.atan2(dVal2, dVal5) * (180.0 / Math.PI);
      float fVal = InputComponent6.KK.getFloatAlt();
      float fVal2 = fVal * 0.6F + 0.2F;
      float fVal3 = fVal2 * fVal2 * fVal2 * 8.0F * 0.15F;
      float fVal4 = MathHelper.wrapDegrees((float)(dVal4 - f));
      int num = Math.round(fVal4 / fVal3);
      float fVal5 = MathHelper.wrapDegrees((float)(dVal6 - g));
      int num2 = Math.round(fVal5 / fVal3);
      return new InputComponent5(f + fVal3 * num, Math.clamp(g + fVal3 * num2, -90.0F, 90.0F));
   }
}
