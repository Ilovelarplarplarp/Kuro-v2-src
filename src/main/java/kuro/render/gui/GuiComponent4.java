package kuro.render.gui;

import kuro.render.gl.GlComponent5;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class GuiComponent4 {
   public static final MinecraftClient axC = MinecraftClient.getInstance();
   public static final double axD = 1.0E-4;
   public static final double axE = 0.49;
   public static final double[][] axF = new double[][]{{0.0, 0.0}, {0.49, 0.49}, {0.49, -0.49}, {-0.49, 0.49}, {-0.49, -0.49}};

   public static boolean matches(BlockPos blockPos, Block block) {
      return axC.world != null && blockPos != null ? axC.world.getBlockState(blockPos).getBlock() == block : false;
   }

   public static boolean matchesSub(BlockPos blockPos) {
      return matches(blockPos, Blocks.RESPAWN_ANCHOR) && (Integer)axC.world.getBlockState(blockPos).get(RespawnAnchorBlock.CHARGES) != 0;
   }

   public static boolean matchesNext(BlockPos blockPos) {
      return matches(blockPos, Blocks.RESPAWN_ANCHOR) && (Integer)axC.world.getBlockState(blockPos).get(RespawnAnchorBlock.CHARGES) == 0;
   }

   public static ActionResult computeActionResult(BlockHitResult blockHitResult, boolean bl) {
      if (axC.player != null && axC.interactionManager != null && blockHitResult != null) {
         ActionResult actionResult = axC.interactionManager.interactBlock(axC.player, Hand.MAIN_HAND, blockHitResult);
         if (actionResult.isAccepted() && bl && actionResult instanceof Success success2 && matches(success2)) {
            GlComponent5.apply(axC.player, Hand.MAIN_HAND);
         }

         return actionResult;
      } else {
         return ActionResult.PASS;
      }
   }

   public static boolean matches(Success success) {
      try {
         return success.swingSource() != SwingSource.NONE;
      } catch (LinkageError linkageError) {
         try {
            if (Success.class.getMethod("shouldSwing").invoke(success) instanceof Boolean flagObj) {
               return flagObj;
            }
         } catch (Throwable err) {
         }

         return true;
      }
   }

   public static boolean matches(BlockPos blockPos, BlockState blockState) {
      if (axC.world != null && blockPos != null && blockState != null) {
         Box box2 = new Box(blockPos);

         for (LivingEntity living : axC.world.getEntitiesByClass(LivingEntity.class, box2, livingEntity -> livingEntity != axC.player)) {
            if (living.getBoundingBox().intersects(box2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean matchesAlt(BlockPos blockPos, Block block) {
      return matches(blockPos, block.getDefaultState());
   }

   public static boolean matchesEx(BlockPos blockPos) {
      return axC.player != null && blockPos != null && axC.player.getBoundingBox().intersects(new Box(blockPos));
   }

   public static boolean matchesCore(BlockPos blockPos) {
      return blockPos != null && axC.world != null ? matchesAlt(new Box(blockPos)) : false;
   }

   public static boolean matchesAlt(Box box) {
      if (box != null && axC.world != null) {
         for (Entity entity2 : axC.world.getOtherEntities(null, box)) {
            if (matches(entity2) && entity2.getBoundingBox().intersects(box)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean matches(Entity entity) {
      return entity != null && entity != axC.player ? !entity.isRemoved() && entity.intersectionChecked : false;
   }

   public static BlockPos getBlockPos() {
      HitResult hitResult = axC.crosshairTarget;
      if (hitResult != null && hitResult.getType() == Type.BLOCK) {
         BlockHitResult blockHitResult2 = (BlockHitResult)hitResult;
         return blockHitResult2.getBlockPos().offset(blockHitResult2.getSide());
      } else {
         return null;
      }
   }

   public static boolean matchesMain(BlockPos blockPos) {
      if (blockPos != null && axC.world != null) {
         BlockState state = axC.world.getBlockState(blockPos);
         return state.isAir() || state.isReplaceable();
      } else {
         return false;
      }
   }

   public static boolean matches(BlockPos blockPos) {
      if (blockPos != null && axC.world != null) {
         for (Direction dir : Direction.values()) {
            BlockPos blockPos3 = blockPos.offset(dir);
            if (axC.world.getBlockState(blockPos3).isSideSolidFullSquare(axC.world, blockPos3, dir.getOpposite())) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean matchesExtra(BlockPos blockPos) {
      if (axC.world != null && blockPos != null) {
         BlockPos blockPos3 = blockPos.up();
         if (!axC.world.isAir(blockPos3)) {
            return false;
         }

         double dVal = blockPos3.getX();
         double dVal2 = blockPos3.getY();
         double dVal3 = blockPos3.getZ();
         Box box2 = new Box(dVal, dVal2, dVal3, dVal + 1.0, dVal2 + 2.0, dVal3 + 1.0);
         return !axC.world.getOtherEntities(null, box2).isEmpty();
      } else {
         return false;
      }
   }

   public static boolean matchesAlt(BlockPos blockPos) {
      return computeAlt(blockPos, true) != null;
   }

   public static GuiComponent4.Entry2 computeAlt(BlockPos blockPos, boolean bl) {
      if (blockPos != null && axC.world != null && axC.player != null) {
         float fVal = axC.getRenderTickCounter().getTickProgress(false);
         Vec3d vec = axC.player.getCameraPosVec(fVal);
         GuiComponent4.Entry2 entry2 = null;
         double dVal = Double.MAX_VALUE;

         for (Direction dir : Direction.values()) {
            BlockPos blockPos3 = blockPos.offset(dir);
            Direction dir2 = dir.getOpposite();
            if (axC.world.getBlockState(blockPos3).isSideSolidFullSquare(axC.world, blockPos3, dir2)) {
               GuiComponent4.Entry2 entry22 = compute(vec, blockPos, blockPos3, dir, dir2, bl);
               if (entry22 != null) {
                  double dVal2 = vec.squaredDistanceTo(entry22.axIAlt().getPos());
                  if (dVal2 < dVal) {
                     dVal = dVal2;
                     entry2 = entry22;
                  }
               }
            }
         }

         return entry2;
      } else {
         return null;
      }
   }

   public static GuiComponent4.Entry2 compute(Vec3d vec3d, BlockPos blockPos, BlockPos blockPos2, Direction direction, Direction direction2, boolean bl) {
      for (double[] dValArr : axF) {
         Vec3d vec = computeVec3d(blockPos2, direction2, dValArr[0], dValArr[1]);
         BlockHitResult blockHitResult2 = new BlockHitResult(vec, direction2, blockPos2, false);
         if (!bl || matches(vec3d, blockHitResult2, direction)) {
            return new GuiComponent4.Entry2(blockPos, blockHitResult2);
         }
      }

      return null;
   }

   public static boolean matches(Vec3d vec3d, BlockHitResult blockHitResult, Direction direction) {
      Vec3d vec = blockHitResult.getPos();
      Vec3d vec2 = vec.add(direction.getOffsetX() * 1.0E-4, direction.getOffsetY() * 1.0E-4, direction.getOffsetZ() * 1.0E-4);
      BlockHitResult blockHitResult2 = axC.world.raycast(new RaycastContext(vec3d, vec2, ShapeType.OUTLINE, FluidHandling.NONE, axC.player));
      if (blockHitResult2.getType() != Type.BLOCK) {
         return false;
      } else {
         return !blockHitResult2.getBlockPos().equals(blockHitResult.getBlockPos()) ? false : blockHitResult2.getSide() == blockHitResult.getSide();
      }
   }

   public static Vec3d computeVec3d(BlockPos blockPos, Direction direction, double d, double e) {
      Vec3d vec = Vec3d.ofCenter(blockPos).add(direction.getOffsetX() * 0.5, direction.getOffsetY() * 0.5, direction.getOffsetZ() * 0.5);

      return switch (direction.getAxis()) {
         case X -> vec.add(0.0, d, e);
         case Y -> vec.add(d, 0.0, e);
         case Z -> vec.add(d, e, 0.0);
         default -> throw new MatchException(null, null);
      };
   }

   public static ActionResult computeActionResultAlt(BlockHitResult blockHitResult, boolean bl) {
      return computeActionResult(blockHitResult, bl);
   }

   public static boolean matches_10(BlockPos blockPos) {
      return matchesMain(blockPos);
   }

   public static boolean matches_11(BlockPos blockPos) {
      return matches(blockPos);
   }

   public static boolean matches_12(BlockPos blockPos) {
      return matchesEx(blockPos);
   }

   public static boolean matchesExt(BlockPos blockPos) {
      return matchesCore(blockPos);
   }

   public static GuiComponent4.Entry compute(BlockPos blockPos, boolean bl) {
      GuiComponent4.Entry2 entry2 = computeAlt(blockPos, bl);
      return entry2 != null ? new GuiComponent4.Entry(entry2.axHAlt(), entry2.axIAlt()) : null;
   }

   public static boolean matchesNext(BlockPos blockPos, Block block) {
      return matches(blockPos, block);
   }

   public static boolean matches(Box box) {
      return matchesAlt(box);
   }

   public static boolean matchesAux(BlockPos blockPos) {
      return matchesExtra(blockPos);
   }

   public record Entry(BlockPos axJ, BlockHitResult axK) {

      public BlockPos axJAlt() {
         return this.axJ;
      }

      public BlockHitResult axKAlt() {
         return this.axK;
      }
   }

   public record Entry2(BlockPos axH, BlockHitResult axI) {

      public BlockPos axHAlt() {
         return this.axH;
      }

      public BlockHitResult axIAlt() {
         return this.axI;
      }
   }
}
