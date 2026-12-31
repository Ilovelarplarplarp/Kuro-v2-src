package kuro.core.anim;

import kuro.core.tween.TweenComponent;
import net.minecraft.util.math.Vec3d;

public final class AnimComponent7 {
   public static Vec3d computeVec3d(AnimComponent3 arg) {
      float fVal = (float)Math.cos(-arg.getFloat() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float fVal2 = (float)Math.sin(-arg.getFloat() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float fVal3 = -((float)Math.cos(-arg.getFloatAlt() * (float) (Math.PI / 180.0)));
      float fVal4 = (float)Math.sin(-arg.getFloatAlt() * (float) (Math.PI / 180.0));
      return new Vec3d(fVal2 * fVal3, fVal4, fVal * fVal3);
   }

   public static AnimComponent3 compute(Vec3d vec3d, Vec3d vec3d2, float f, boolean bl) {
      double dVal = vec3d.x - vec3d2.x;
      double dVal2 = vec3d.y - vec3d2.y;
      double dVal3 = vec3d.z - vec3d2.z;
      double dVal4 = Math.atan2(dVal, -dVal3);
      double dVal5 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      double dVal6 = Math.atan2(dVal2, dVal5);
      double dVal7 = dVal4 * (180.0 / Math.PI);
      double dVal8 = (int)((dVal7 - f) % 360.0);
      dVal8 = Math.abs(TweenComponent.computeDouble(dVal8));
      if (bl && dVal8 > 90.0) {
         dVal6 = Math.toRadians(90.0);
      }

      return new AnimComponent3((float)dVal7, (float)(dVal6 * (180.0 / Math.PI)));
   }

   public static AnimComponent3 compute(AnimComponent3 arg, AnimComponent3 arg2) {
      float fVal = TweenComponent.computeFloat(arg2.getFloat()) - TweenComponent.computeFloat(arg.getFloat());
      if (fVal <= -180.0F) {
         fVal += 360.0F;
      } else if (fVal > 180.0F) {
         fVal -= 360.0F;
      }

      return new AnimComponent3(fVal, arg2.getFloatAlt() - arg.getFloatAlt());
   }

   public static AnimComponent3 compute(Vec3d vec3d, Vec3d vec3d2, float f, float g) {
      double dVal = vec3d.x - vec3d2.x;
      double dVal2 = vec3d.y - vec3d2.y;
      double dVal3 = vec3d.z - vec3d2.z;
      double dVal4 = Math.atan2(dVal, -dVal3) * (180.0 / Math.PI);
      double dVal5 = Math.atan2(dVal2, Math.sqrt(dVal * dVal + dVal3 * dVal3)) * (180.0 / Math.PI);
      float fVal = AnimComponent.REF.getFloat();
      float fVal2 = fVal * 0.6F + 0.2F;
      float fVal3 = (float)(fVal2 * fVal2 * fVal2 * 8.0F * 0.15);
      int num = Math.round(TweenComponent.computeFloat((float)(dVal4 - f)) / fVal3);
      int num2 = Math.round(TweenComponent.computeFloat((float)(dVal5 - g)) / fVal3);
      return new AnimComponent3(f + fVal3 * num, g + fVal3 * num2);
   }
}
