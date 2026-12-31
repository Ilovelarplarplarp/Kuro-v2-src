package kuro.util.rotation;

import kuro.neo.NeoComponent;
import kuro.util.timer.TimerComponent3;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class RotationComponent6 {
   public static final MinecraftClient AD = MinecraftClient.getInstance();
   public static final double AE = Math.random() * 0.3 - 0.15;

   public static TimerComponent3 get() {
      return AD.player == null ? new TimerComponent3(0.0F, 0.0F) : new TimerComponent3(getFloat(), AD.player.getPitch());
   }

   public static float computeFloatAlt(float f) {
      return (f % 360.0F + 360.0F) % 360.0F;
   }

   public static float computeFloat(float f) {
      return MathHelper.wrapDegrees(f);
   }

   public static float getFloat() {
      return AD.player == null ? 0.0F : computeFloatAlt(AD.player.getYaw());
   }

   public static float computeFloatMain(float f, float g) {
      return computeFloatAlt(g - f);
   }

   public static float computeFloat(float f, float g) {
      return computeFloatAlt(f - g);
   }

   public static float computeFloatAlt(float f, float g) {
      return Math.min(computeFloatMain(f, g), computeFloat(f, g));
   }

   public static Vec3d computeVec3d(float f, float g) {
      float fVal = MathHelper.cos(-g * (float) (Math.PI / 180.0) - (float) Math.PI);
      float fVal2 = MathHelper.sin(-g * (float) (Math.PI / 180.0) - (float) Math.PI);
      float fVal3 = -MathHelper.cos(-f * (float) (Math.PI / 180.0));
      float fVal4 = MathHelper.sin(-f * (float) (Math.PI / 180.0));
      return new Vec3d(fVal2 * fVal3, fVal4, fVal * fVal3);
   }

   public static Vec3d computeVec3d(float f) {
      return new Vec3d(
         -MathHelper.sin(-f * (float) (Math.PI / 180.0) - (float) Math.PI), 0.0, -MathHelper.cos(-f * (float) (Math.PI / 180.0) - (float) Math.PI)
      );
   }

   public static TimerComponent3 compute(Vec3d vec3d) {
      return AD.player == null ? new TimerComponent3(0.0F, 0.0F) : compute(AD.player.getEyePos(), vec3d);
   }

   public static TimerComponent3 compute(Entity entity) {
      return AD.player == null
         ? new TimerComponent3(0.0F, 0.0F)
         : compute(AD.player.getEyePos(), entity.getEntityPos().add(0.0, Math.min(entity.getHeight() * 0.85 + AE, 1.7), 0.0));
   }

   public static TimerComponent3 compute(BlockPos blockPos) {
      return AD.player == null ? new TimerComponent3(0.0F, 0.0F) : compute(AD.player.getEyePos(), Vec3d.ofCenter(blockPos));
   }

   public static TimerComponent3 compute(Vec3d vec3d, BlockPos blockPos) {
      return compute(vec3d, Vec3d.ofCenter(blockPos));
   }

   public static TimerComponent3 compute(Vec3d vec3d, Vec3d vec3d2) {
      double dVal = vec3d2.x - vec3d.x;
      double dVal2 = vec3d2.y - vec3d.y;
      double dVal3 = vec3d2.z - vec3d.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = (float)Math.toDegrees(Math.atan2(dVal3, dVal)) - 90.0F;
      float fVal2 = (float)(-Math.toDegrees(Math.atan2(dVal2, dVal4)));
      return new TimerComponent3(fVal, fVal2);
   }

   public static float computeFloat(Vec3d vec3d) {
      return AD.player == null ? 0.0F : (float)(-Math.toDegrees(Math.atan2(vec3d.x - AD.player.getX(), vec3d.z - AD.player.getZ())));
   }

   public static float computeFloatAlt(Vec3d vec3d, Vec3d vec3d2) {
      return (float)(-Math.toDegrees(Math.atan2(vec3d2.x - vec3d.x, vec3d2.z - vec3d.z)));
   }

   public static float computeFloatAlt(Vec3d vec3d) {
      if (AD.player == null) {
         return 0.0F;
      }

      float fVal = (float)(-Math.toDegrees(Math.atan2(vec3d.x - AD.player.getX(), vec3d.z - AD.player.getZ())));
      return fVal < 0.0F ? fVal + 360.0F : fVal;
   }

   public static float computeFloat(Vec3d vec3d, Vec3d vec3d2) {
      float fVal = (float)(-Math.toDegrees(Math.atan2(vec3d2.x - vec3d.x, vec3d2.z - vec3d.z)));
      return fVal < 0.0F ? fVal + 360.0F : fVal;
   }

   public static float computeFloatNext(float f, float g) {
      return computeFloat(g - f);
   }

   public static TimerComponent3 compute(TimerComponent3 arg, TimerComponent3 arg2) {
      float fVal = computeFloat(computeFloat(arg2.getFloatAlt()) - computeFloat(arg.getFloatAlt()));
      return new TimerComponent3(fVal, arg2.getFloatMain() - arg.getFloatMain());
   }

   public static boolean matchesAlt(Vec3d vec3d, float f) {
      NeoComponent.LOGGER.debug("PlayerAngle: {}", get());
      NeoComponent.LOGGER.debug("RotationForVec: {}", compute(vec3d));
      TimerComponent3 timerComponent3 = compute(get(), compute(vec3d));
      NeoComponent.LOGGER.debug("Change: {}, Dist: {}", timerComponent3, f);
      return Math.abs(timerComponent3.getFloatAlt()) <= f && Math.abs(timerComponent3.getFloatMain()) <= f;
   }

   public static boolean matches(Vec3d vec3d, float f) {
      TimerComponent3 timerComponent3 = compute(get(), compute(vec3d));
      return Math.abs(timerComponent3.getFloatAlt()) <= f && Math.abs(timerComponent3.getFloatMain()) <= f;
   }
}
