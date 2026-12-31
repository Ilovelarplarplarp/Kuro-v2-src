package kuro.module.combat.crystal;

import java.util.ArrayList;
import java.util.List;
import kuro.input.InputComponent11;
import kuro.input.InputComponent13;
import kuro.input.InputComponent5;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public final class CrystalComponent5 {
   public static final double VALUE = 0.1;
   public static final int COUNT = 16;
   public static final double VALUEAlt = 0.3;

   public static Vec3d computeVec3dAlt(BlockPos blockPos) {
      return new Vec3d(blockPos.getX() + 0.5, blockPos.getY() + 1.0, blockPos.getZ() + 0.5);
   }

   public static Vec3d computeVec3d(BlockPos blockPos) {
      return new Vec3d(blockPos.getX() + 0.5, blockPos.getY() + 1.0 + 0.1, blockPos.getZ() + 0.5);
   }

   public static Vec3d computeVec3d(BlockPos blockPos, Direction direction) {
      return new Vec3d(
         blockPos.getX() + 0.5 + direction.getOffsetX() * 0.5,
         blockPos.getY() + 0.5 + direction.getOffsetY() * 0.5,
         blockPos.getZ() + 0.5 + direction.getOffsetZ() * 0.5
      );
   }

   public static List<Vec3d> computeList(BlockPos blockPos, Direction direction) {
      double dVal = blockPos.getX() + 0.5 + direction.getOffsetX() * 0.5;
      double dVal2 = blockPos.getY() + 0.5 + direction.getOffsetY() * 0.5;
      double dVal3 = blockPos.getZ() + 0.5 + direction.getOffsetZ() * 0.5;
      double dVal4;
      double dVal5;
      double dVal6;
      double dVal7;
      double dVal8;
      double dVal9;
      if (direction.getOffsetY() != 0) {
         dVal4 = 1.0;
         dVal5 = 0.0;
         dVal6 = 0.0;
         dVal7 = 0.0;
         dVal8 = 0.0;
         dVal9 = 1.0;
      } else if (direction.getOffsetX() != 0) {
         dVal4 = 0.0;
         dVal5 = 1.0;
         dVal6 = 0.0;
         dVal7 = 0.0;
         dVal8 = 0.0;
         dVal9 = 1.0;
      } else {
         dVal4 = 1.0;
         dVal5 = 0.0;
         dVal6 = 0.0;
         dVal7 = 0.0;
         dVal8 = 1.0;
         dVal9 = 0.0;
      }

      ArrayList list = new ArrayList(5);
      list.add(new Vec3d(dVal, dVal2, dVal3));
      list.add(new Vec3d(dVal + dVal4 * 0.3, dVal2 + dVal5 * 0.3, dVal3 + dVal6 * 0.3));
      list.add(new Vec3d(dVal - dVal4 * 0.3, dVal2 - dVal5 * 0.3, dVal3 - dVal6 * 0.3));
      list.add(new Vec3d(dVal + dVal7 * 0.3, dVal2 + dVal8 * 0.3, dVal3 + dVal9 * 0.3));
      list.add(new Vec3d(dVal - dVal7 * 0.3, dVal2 - dVal8 * 0.3, dVal3 - dVal9 * 0.3));
      return list;
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Vec3d vec3d2, Box box, double d) {
      double dVal = d / 16.0;
      Vec3d vec = null;
      double dVal2 = Double.MAX_VALUE;

      for (int num = 0; num <= 16; num++) {
         Vec3d vec2 = vec3d.add(vec3d2.multiply(num * dVal));
         Vec3d vec3 = new Vec3d(Math.clamp(vec2.x, box.minX, box.maxX), Math.clamp(vec2.y, box.minY, box.maxY), Math.clamp(vec2.z, box.minZ, box.maxZ));
         double dVal3 = vec2.squaredDistanceTo(vec3);
         if (dVal3 < dVal2) {
            dVal2 = dVal3;
            vec = vec3;
         }
      }

      return vec != null ? vec : box.getCenter();
   }

   public static Vec3d computeVec3d(Entity entity, BlockPos blockPos) {
      return new Vec3d(entity.getX(), blockPos.getY() + 1.6, entity.getZ());
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Vec3d vec3d2, LivingEntity livingEntity, double d) {
      return computeVec3d(vec3d, vec3d2, livingEntity, d, 0.0);
   }

   public static Vec3d computeVec3d(Vec3d vec3d, Vec3d vec3d2, LivingEntity livingEntity, double d, double e) {
      Vec3d vec = e > 0.0 ? livingEntity.getVelocity().multiply(e) : Vec3d.ZERO;
      Box box2 = livingEntity.getBoundingBox().offset(vec);
      boolean flag = box2.contains(vec3d) || box2.raycast(vec3d, vec3d.add(vec3d2.multiply(d))).isPresent();
      if (flag) {
         Vec3d vec2 = computeVec3d(vec3d, vec3d2, box2, d);
         if (vec2 != null) {
            return vec2;
         }
      }

      Vec3d vec3 = livingEntity.getEntityPos().add(vec);
      return new Vec3d(vec3.x, vec3.y + livingEntity.getHeight() * 0.6, vec3.z);
   }

   public static InputComponent5 compute(Vec3d vec3d, Vec3d vec3d2, float f, float g) {
      return InputComponent13.compute(vec3d, vec3d2, f, g);
   }

   public static double computeDouble(Vec3d vec3d, Vec3d vec3d2, float f, float g) {
      InputComponent5 inputComponent5 = InputComponent13.computeAlt(vec3d, vec3d2, f, false);
      return Math.abs(InputComponent11.computeFloat(inputComponent5.getFloat(), f)) + Math.abs(inputComponent5.getFloatAlt() - g);
   }

   public static boolean matches(Vec3d vec3d, Vec3d vec3d2, float f, float g, double d) {
      return computeDouble(vec3d, vec3d2, f, g) <= d;
   }
}
