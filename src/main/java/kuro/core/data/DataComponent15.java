package kuro.core.data;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;

public final class DataComponent15 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static int count = 0;

   public static void apply(ClientPlayerEntity clientPlayerEntity) {
      if (clientPlayerEntity != null) {
         if (clientPlayerEntity.isOnGround()) {
            count = 0;
         } else {
            count++;
         }
      }
   }

   public static boolean check() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return false;
      }

      Vec3d vec = player2.getVelocity();
      return vec.x != 0.0 || vec.z != 0.0;
   }

   public static boolean checkAlt() {
      ClientPlayerEntity player2 = MC.player;
      return player2 != null && (DataComponent.computeFloat(player2.input) != 0.0 || DataComponent.computeFloatAlt(player2.input) != 0.0);
   }

   public static void update() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         player2.setVelocity(0.0, player2.getVelocity().y, 0.0);
      }
   }

   public static float getFloat() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return 0.0F;
      }

      float fVal = player2.getYaw();
      Input input2 = player2.input;
      float fVal2 = 1.0F;
      float fVal3 = DataComponent.computeFloat(input2);
      float fVal4 = DataComponent.computeFloatAlt(input2);
      if (fVal3 < 0.0F) {
         fVal += 180.0F;
      }

      if (fVal3 < 0.0F) {
         fVal2 = -0.5F;
      } else if (fVal3 > 0.0F) {
         fVal2 = 0.5F;
      }

      if (fVal4 > 0.0F) {
         fVal -= 90.0F * fVal2;
      }

      if (fVal4 < 0.0F) {
         fVal += 90.0F * fVal2;
      }

      return (fVal % 360.0F + 360.0F) % 360.0F;
   }

   public static void apply(Double double_) {
      if (double_ != null) {
         apply(double_.doubleValue());
      }
   }

   public static void apply(double d) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         Vec3d vec = player2.getVelocity();
         player2.setVelocity(vec.x, d, vec.z);
      }
   }

   public static void apply(double d, double e) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         Vec3d vec = player2.getVelocity();
         player2.setVelocity(d, vec.y, e);
      }
   }

   public static float getFloatNext() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return 0.0F;
      }

      Vec3d vec = player2.getVelocity();
      return (float)computeDouble(vec.x, vec.z);
   }

   public static double computeDouble(double d, double e) {
      return Math.sqrt(d * d + e * e);
   }

   public static Vec3d computeVec3d(float f) {
      double dVal = Math.toRadians(f);
      return computeVec3d(-Math.sin(dVal), Math.cos(dVal));
   }

   public static float getFloatAlt() {
      ClientPlayerEntity player2 = MC.player;
      Vec3d vec = player2 != null ? player2.getVelocity() : Vec3d.ZERO;
      return computeDouble(vec.x, vec.z) == 0.0 ? getFloat() : computeFloat(vec.x, vec.z);
   }

   public static float computeFloat(double d, double e) {
      return computeDouble(d, e) == 0.0 ? 0.0F : (float)((Math.toDegrees(Math.atan2(-d, e)) + 360.0) % 360.0);
   }

   public static Vec3d computeVec3d(double d, double e) {
      double dVal = computeDouble(d, e);
      return dVal == 0.0 ? Vec3d.ZERO : new Vec3d(d / dVal, 0.0, e / dVal);
   }

   public static Vec3d computeVec3d(double d) {
      return computeVec3d(getFloat()).multiply(d);
   }

   public static void apply(Float float_) {
      ClientPlayerEntity player2 = MC.player;
      if (player2 != null) {
         if (checkAlt()) {
            Vec3d vec = computeVec3d((double)float_.floatValue());
            apply(vec.x, vec.z);
         } else {
            update();
         }
      }
   }

   public static boolean checkNext() {
      return matches(2.0);
   }

   public static boolean matches(double d) {
      ClientPlayerEntity player2 = MC.player;
      ClientWorld world2 = MC.world;
      if (player2 != null && world2 != null) {
         double dVal = player2.getY() - 0.01;
         double dVal2 = player2.getX();
         double dVal3 = player2.getZ();
         int num = (int)Math.ceil(Math.max(0.0, d));

         for (int num2 = 0; num2 <= num; num2++) {
            double dVal4 = dVal - num2;
            BlockPos blockPos = BlockPos.ofFloored(dVal2, dVal4, dVal3);
            BlockState state = world2.getBlockState(blockPos);
            if (!state.isAir() && !state.isOf(Blocks.WATER) && !state.isOf(Blocks.LAVA)) {
               VoxelShape voxelShape = state.getCollisionShape(world2, blockPos);
               if (!voxelShape.isEmpty()) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
