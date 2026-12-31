package kuro.render.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class GuiComponent6 {
   public static final MinecraftClient axP = MinecraftClient.getInstance();

   public static float computeFloat(Vec3d vec3d, Box box, Entity entity) {
      return computeFloat(vec3d, box, entity, null);
   }

   public static float computeFloat(Vec3d vec3d, Box box, Entity entity, BlockPos blockPos) {
      if (vec3d != null && box != null && entity != null && axP.world != null) {
         double dVal = 1.0 / (box.getLengthX() * 2.0 + 1.0);
         double dVal2 = 1.0 / (box.getLengthY() * 2.0 + 1.0);
         double dVal3 = 1.0 / (box.getLengthZ() * 2.0 + 1.0);
         if (!(dVal < 0.0) && !(dVal2 < 0.0) && !(dVal3 < 0.0)) {
            double dVal4 = (1.0 - Math.floor(1.0 / dVal) * dVal) / 2.0;
            double dVal5 = (1.0 - Math.floor(1.0 / dVal3) * dVal3) / 2.0;
            int num = 0;
            int num2 = 0;

            for (double dVal6 = 0.0; dVal6 <= 1.0; dVal6 += dVal) {
               for (double dVal7 = 0.0; dVal7 <= 1.0; dVal7 += dVal2) {
                  for (double dVal8 = 0.0; dVal8 <= 1.0; dVal8 += dVal3) {
                     Vec3d vec = new Vec3d(
                        MathHelper.lerp(dVal6, box.minX, box.maxX) + dVal4,
                        MathHelper.lerp(dVal7, box.minY, box.maxY),
                        MathHelper.lerp(dVal8, box.minZ, box.maxZ) + dVal5
                     );
                     if (matches(vec, vec3d, entity, blockPos)) {
                        num++;
                     }

                     num2++;
                  }
               }
            }

            return num2 == 0 ? 0.0F : (float)num / num2;
         } else {
            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   public static boolean matches(Vec3d vec3d, Vec3d vec3d2, Entity entity, BlockPos blockPos) {
      if (blockPos == null) {
         BlockHitResult blockHitResult = axP.world.raycast(new RaycastContext(vec3d, vec3d2, ShapeType.COLLIDER, FluidHandling.NONE, entity));
         return blockHitResult.getType() == Type.MISS;
      }

      Vec3d vec = vec3d;

      for (int num = 0; num < 200; num++) {
         BlockHitResult blockHitResult2 = axP.world.raycast(new RaycastContext(vec, vec3d2, ShapeType.COLLIDER, FluidHandling.NONE, entity));
         if (blockHitResult2.getType() == Type.MISS) {
            return true;
         }

         if (!blockHitResult2.getBlockPos().equals(blockPos)) {
            return false;
         }

         Vec3d vec2 = blockHitResult2.getPos();
         Vec3d vec3 = vec3d2.subtract(vec);
         if (vec3.lengthSquared() < 1.0E-6) {
            return true;
         }

         vec = vec2.add(vec3.normalize().multiply(0.01));
         if (vec.squaredDistanceTo(vec3d) >= vec3d2.squaredDistanceTo(vec3d)) {
            return true;
         }
      }

      return false;
   }

   public static float computeFloat(LivingEntity livingEntity, Vec3d vec3d, float f) {
      if (livingEntity != null && vec3d != null && axP.world != null) {
         double dVal = livingEntity.getEntityPos().distanceTo(vec3d);
         double dVal2 = f * 2.0;
         if (dVal > dVal2) {
            return 0.0F;
         }

         double dVal3 = 1.0 - dVal / dVal2;
         float fVal = computeFloat(vec3d, livingEntity.getBoundingBox(), livingEntity);
         dVal3 *= fVal;
         float fVal2 = (float)((dVal3 * dVal3 + dVal3) / 2.0 * 7.0 * dVal2 + 1.0);
         return Math.max(0.0F, fVal2);
      } else {
         return 0.0F;
      }
   }
}
