package kuro.render.gui;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class GuiComponent11 {
   public static final double azf = 0.1;

   public static Vec3d computeVec3d(PlayerEntity playerEntity, float f) {
      double dVal = MathHelper.lerp(f, playerEntity.lastX, playerEntity.getX());
      double dVal2 = MathHelper.lerp(f, playerEntity.lastY, playerEntity.getY()) + playerEntity.getStandingEyeHeight() - 0.1;
      double dVal3 = MathHelper.lerp(f, playerEntity.lastZ, playerEntity.getZ());
      return new Vec3d(dVal, dVal2, dVal3);
   }

   public static Vec3d computeVec3dAlt(PlayerEntity playerEntity, float f) {
      return Vec3d.fromPolar(playerEntity.getPitch(f), playerEntity.getYaw(f)).normalize();
   }

   public static Vec3d computeVec3d(PlayerEntity playerEntity, float f, float g) {
      return Vec3d.fromPolar(playerEntity.getPitch(g) + f, playerEntity.getYaw(g)).normalize();
   }

   public static Vec3d computeVec3d(PlayerEntity playerEntity) {
      Vec3d vec = playerEntity.getVelocity();
      return playerEntity.isOnGround() ? new Vec3d(vec.x, 0.0, vec.z) : vec;
   }
}
