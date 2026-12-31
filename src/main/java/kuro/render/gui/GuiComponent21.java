package kuro.render.gui;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class GuiComponent21 {
   public static final MinecraftClient axA = MinecraftClient.getInstance();

   public static Vec3d computeVec3d(BlockPos blockPos, float f) {
      if (blockPos == null) {
         return null;
      }

      if (axA.player != null && axA.world != null) {
         Vec3d vec = axA.player.getCameraPosVec(f);
         Vec3d vec2 = Vec3d.ofCenter(blockPos);
         Vec3d vec3 = vec.subtract(vec2);
         Direction[] dirArr = (Direction[])Direction.values().clone();
         Arrays.sort(dirArr, (direction, direction2) -> Double.compare(computeDouble(direction2, vec3), computeDouble(direction, vec3)));

         for (Direction dir : dirArr) {
            if (!(computeDouble(dir, vec3) <= 0.0)) {
               Vec3d vec4 = computeVec3d(vec, blockPos, vec2, dir);
               if (vec4 != null) {
                  return vec4;
               }
            }
         }

         return vec2;
      } else {
         return Vec3d.ofCenter(blockPos);
      }
   }

   public static boolean matches(Vec3d vec3d, Vec3d vec3d2, BlockPos blockPos) {
      if (axA.world != null && axA.player != null) {
         Vec3d vec = vec3d2.subtract(vec3d);
         if (vec.lengthSquared() < 1.0E-8) {
            return true;
         }

         Vec3d vec2 = vec3d.add(vec.normalize().multiply(axA.player.getBlockInteractionRange()));
         BlockHitResult blockHitResult = axA.world.raycast(new RaycastContext(vec3d, vec2, ShapeType.OUTLINE, FluidHandling.NONE, axA.player));
         return blockHitResult.getType() == Type.BLOCK && blockHitResult.getBlockPos().equals(blockPos);
      } else {
         return false;
      }
   }

   public static double computeDouble(Direction direction, Vec3d vec3d) {
      return direction.getOffsetX() * vec3d.x + direction.getOffsetY() * vec3d.y + direction.getOffsetZ() * vec3d.z;
   }

   public static Vec3d computeVec3d(Vec3d vec3d, BlockPos blockPos, Vec3d vec3d2, Direction direction) {
      double dVal = vec3d2.x + direction.getOffsetX() * 0.5;
      double dVal2 = vec3d2.y + direction.getOffsetY() * 0.5;
      double dVal3 = vec3d2.z + direction.getOffsetZ() * 0.5;
      Axis axis2 = direction.getAxis();
      double dVal4;
      double dVal5;
      switch (axis2) {
         case X:
            dVal4 = vec3d.y >= vec3d2.y ? 1.0 : -1.0;
            dVal5 = vec3d.z >= vec3d2.z ? 1.0 : -1.0;
            break;
         case Y:
            dVal4 = vec3d.x >= vec3d2.x ? 1.0 : -1.0;
            dVal5 = vec3d.z >= vec3d2.z ? 1.0 : -1.0;
            break;
         default:
            dVal4 = vec3d.x >= vec3d2.x ? 1.0 : -1.0;
            dVal5 = vec3d.y >= vec3d2.y ? 1.0 : -1.0;
      }

      double dVal6 = 0.3 + ThreadLocalRandom.current().nextDouble() * 0.1;
      double[][] dValArr = new double[][]{
         {dVal4 * dVal6, dVal5 * dVal6},
         {dVal4 * 0.25, dVal5 * 0.25},
         {dVal4 * 0.2, dVal5 * 0.2},
         {dVal4 * 0.15, dVal5 * 0.15},
         {dVal4 * 0.1, dVal5 * 0.1},
         {dVal4 * 0.3, 0.0},
         {0.0, dVal5 * 0.3},
         {0.0, 0.0},
         {-dVal4 * 0.3, dVal5 * 0.3},
         {dVal4 * 0.3, -dVal5 * 0.3},
         {-dVal4 * 0.3, -dVal5 * 0.3},
         {-dVal4 * 0.3, 0.0},
         {0.0, -dVal5 * 0.3}
      };

      for (double[] dValArr2 : dValArr) {
         Vec3d vec = computeVec3d(axis2, dVal, dVal2, dVal3, dValArr2[0], dValArr2[1]);
         if (matches(vec3d, vec, blockPos)) {
            return vec;
         }
      }

      return null;
   }

   public static Vec3d computeVec3d(Axis axis, double d, double e, double f, double g, double h) {
      return switch (axis) {
         case X -> new Vec3d(d, e + g, f + h);
         case Y -> new Vec3d(d + g, e, f + h);
         case Z -> new Vec3d(d + g, e + h, f);
         default -> throw new MatchException(null, null);
      };
   }
}
