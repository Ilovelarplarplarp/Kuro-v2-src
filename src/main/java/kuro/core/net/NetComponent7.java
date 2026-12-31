package kuro.core.net;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;

public final class NetComponent7 {
   public static final int COUNT = 3;

   public static NetComponent7.Mode compute(World world, double d, double e, double f) {
      BlockPos blockPos2 = BlockPos.ofFloored(d, e + 0.01, f);
      BlockState state = world.getBlockState(blockPos2);
      if (!matches(state) && !matches(world.getBlockState(blockPos2.up()))) {
         double dVal = computeDouble(world, blockPos2);
         if (!Double.isNaN(dVal) && dVal - e > 0.6) {
            if (!(dVal - e > 1.25) && !matches(world, blockPos2.up()) && !matches(world, blockPos2.up(2))) {
               return matches(world.getBlockState(blockPos2.up())) ? NetComponent7.Mode.REFMain : NetComponent7.Mode.REFAlt;
            } else {
               return NetComponent7.Mode.REFNext;
            }
         } else {
            if (!Double.isNaN(dVal)) {
               return NetComponent7.Mode.REF;
            }

            for (int num = 1; num <= 4; num++) {
               BlockPos blockPos3 = blockPos2.down(num);
               if (blockPos3.getY() < world.getBottomY()) {
                  return NetComponent7.Mode.REFExtra;
               }

               BlockState state2 = world.getBlockState(blockPos3);
               if (matches(state2)) {
                  return NetComponent7.Mode.REFSub;
               }

               if (state2.getFluidState().isIn(FluidTags.WATER)) {
                  return NetComponent7.Mode.REF;
               }

               if (!Double.isNaN(computeDouble(world, blockPos3))) {
                  return num <= 3 ? NetComponent7.Mode.REF : NetComponent7.Mode.REFExtra;
               }
            }

            return NetComponent7.Mode.REFExtra;
         }
      } else {
         return NetComponent7.Mode.REFMain;
      }
   }

   public static boolean matches(NetComponent7.Mode arg) {
      return arg == NetComponent7.Mode.REFMain || arg == NetComponent7.Mode.REFSub || arg == NetComponent7.Mode.REFExtra;
   }

   public static NetComponent7.Entry compute(World world, Vec3d vec3d, Vec3d vec3d2, double d) {
      for (double dVal = 0.5; dVal <= d + 1.0E-6; dVal += 0.5) {
         NetComponent7.Mode mode = compute(world, vec3d.x + vec3d2.x * dVal, vec3d.y, vec3d.z + vec3d2.z * dVal);
         if (mode != NetComponent7.Mode.REF) {
            return new NetComponent7.Entry(mode, dVal);
         }
      }

      return null;
   }

   public static boolean matches(World world, Vec3d vec3d, Vec3d vec3d2, double d, double e) {
      for (double dVal = d; dVal <= e + 1.0E-6; dVal += 0.5) {
         if (compute(world, vec3d.x + vec3d2.x * dVal, vec3d.y, vec3d.z + vec3d2.z * dVal) != NetComponent7.Mode.REF) {
            return false;
         }
      }

      return true;
   }

   public static boolean matches(World world, Vec3d vec3d) {
      return !matches(world, BlockPos.ofFloored(vec3d.x, vec3d.y + 2.1, vec3d.z));
   }

   public static double computeDouble(World world, Vec3d vec3d, int i) {
      BlockPos blockPos2 = BlockPos.ofFloored(vec3d.x, vec3d.y - 0.01, vec3d.z);

      for (int num = 0; num <= i; num++) {
         BlockPos blockPos3 = blockPos2.down(num);
         if (world.getFluidState(blockPos3).isIn(FluidTags.WATER)) {
            return vec3d.y - (blockPos3.getY() + 1.0);
         }

         double dVal = computeDouble(world, blockPos3);
         if (!Double.isNaN(dVal)) {
            return vec3d.y - dVal;
         }
      }

      return Double.NaN;
   }

   public static boolean matchesAlt(World world, BlockPos blockPos) {
      double dVal = computeDouble(world, blockPos);
      return !Double.isNaN(dVal) && dVal >= blockPos.getY() + 0.99;
   }

   public static boolean matches(BlockState blockState) {
      return blockState.isAir()
         ? false
         : blockState.getFluidState().isIn(FluidTags.LAVA)
            || blockState.isIn(BlockTags.FIRE)
            || blockState.isIn(BlockTags.CAMPFIRES)
            || blockState.isOf(Blocks.MAGMA_BLOCK)
            || blockState.isOf(Blocks.CACTUS)
            || blockState.isOf(Blocks.SWEET_BERRY_BUSH)
            || blockState.isOf(Blocks.COBWEB)
            || blockState.isOf(Blocks.POWDER_SNOW)
            || blockState.isOf(Blocks.WITHER_ROSE)
            || blockState.isOf(Blocks.POINTED_DRIPSTONE);
   }

   public static boolean matches(World world, BlockPos blockPos) {
      return !Double.isNaN(computeDouble(world, blockPos));
   }

   public static double computeDouble(World world, BlockPos blockPos) {
      BlockState state = world.getBlockState(blockPos);
      if (state.isAir()) {
         return Double.NaN;
      }

      VoxelShape voxelShape = state.getCollisionShape(world, blockPos);
      return voxelShape.isEmpty() ? Double.NaN : blockPos.getY() + voxelShape.getMax(Axis.Y);
   }

   public record Entry(NetComponent7.Mode ref, double value) {

      public NetComponent7.Mode refAlt() {
         return this.ref;
      }

      public double valueAlt() {
         return this.value;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext,
      REFMain,
      REFSub,
      REFExtra;
   }
}
