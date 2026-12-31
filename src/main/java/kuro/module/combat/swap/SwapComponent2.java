package kuro.module.combat.swap;

import kuro.module.combat.SafeAnchorModule;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent12;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class SwapComponent2 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public static Vec3d computeVec3d(BlockPos blockPos, Direction direction) {
      return Vec3d.ofCenter(blockPos).add(direction.getOffsetX() * 0.5, direction.getOffsetY() * 0.5, direction.getOffsetZ() * 0.5);
   }

   public static BlockHitResult computeBlockHitResult(BlockPos blockPos) {
      if (MC.player != null && MC.world != null && blockPos != null) {
         Vec3d vec = MC.player.getEyePos();
         Vec3d vec2 = Vec3d.ofCenter(blockPos);
         BlockHitResult blockHitResult2 = MC.world.raycast(new RaycastContext(vec, vec2, ShapeType.OUTLINE, FluidHandling.NONE, MC.player));
         if (blockHitResult2 != null && blockHitResult2.getType() == Type.BLOCK && blockHitResult2.getBlockPos().equals(blockPos)) {
            Direction dir = blockHitResult2.getSide();
            Vec3d vec3 = new Vec3d(dir.getOffsetX(), dir.getOffsetY(), dir.getOffsetZ());
            if (vec.subtract(blockHitResult2.getPos()).dotProduct(vec3) > 0.0) {
               return blockHitResult2;
            }
         }

         double dVal = Double.MAX_VALUE;
         BlockHitResult blockHitResult3 = null;

         for (Direction dir2 : Direction.values()) {
            Vec3d vec4 = computeVec3d(blockPos, dir2);
            Vec3d vec5 = new Vec3d(dir2.getOffsetX(), dir2.getOffsetY(), dir2.getOffsetZ());
            if (!(vec.subtract(vec4).dotProduct(vec5) <= 0.0)) {
               BlockHitResult blockHitResult4 = MC.world.raycast(new RaycastContext(vec, vec4, ShapeType.OUTLINE, FluidHandling.NONE, MC.player));
               if (blockHitResult4 != null && blockHitResult4.getType() == Type.BLOCK && blockHitResult4.getBlockPos().equals(blockPos)) {
                  double dVal2 = vec.squaredDistanceTo(blockHitResult4.getPos());
                  if (dVal2 < dVal) {
                     dVal = dVal2;
                     blockHitResult3 = blockHitResult4;
                  }
               }
            }
         }

         if (blockHitResult3 != null) {
            return blockHitResult3;
         }

         Direction dir3 = null;
         double dVal3 = Double.MAX_VALUE;

         for (Direction dir4 : Direction.values()) {
            Vec3d vec6 = computeVec3d(blockPos, dir4);
            Vec3d vec7 = new Vec3d(dir4.getOffsetX(), dir4.getOffsetY(), dir4.getOffsetZ());
            if (!(vec.subtract(vec6).dotProduct(vec7) <= 0.0)) {
               double dVal4 = vec.squaredDistanceTo(vec6);
               if (dVal4 < dVal3) {
                  dVal3 = dVal4;
                  dir3 = dir4;
               }
            }
         }

         if (dir3 == null) {
            dir3 = Direction.UP;
         }

         return new BlockHitResult(computeVec3d(blockPos, dir3), dir3, blockPos, false);
      } else {
         return null;
      }
   }

   public static BlockHitResult computeBlockHitResult(BlockPos blockPos, BlockPos blockPos2) {
      if (MC.player != null && MC.world != null) {
         Vec3d vec = MC.player.getEyePos();
         double dVal = -Double.MAX_VALUE;
         Direction dir = null;
         BlockPos blockPos3 = null;
         BlockHitResult blockHitResult2 = null;

         for (Direction dir2 : Direction.values()) {
            BlockPos blockPos4 = blockPos.offset(dir2);
            if ((blockPos2 == null || !blockPos4.equals(blockPos2)) && !matchesNext(blockPos4)) {
               Direction dir3 = dir2.getOpposite();
               Vec3d vec2 = computeVec3d(blockPos4, dir3);
               Vec3d vec3 = vec.subtract(vec2);
               Vec3d vec4 = new Vec3d(dir3.getOffsetX(), dir3.getOffsetY(), dir3.getOffsetZ());
               double dVal2 = vec3.normalize().dotProduct(vec4);
               if (!(dVal2 <= 0.05)) {
                  BlockHitResult blockHitResult3 = MC.world.raycast(new RaycastContext(vec, vec2, ShapeType.OUTLINE, FluidHandling.NONE, MC.player));
                  boolean flag = blockHitResult3 != null && blockHitResult3.getType() == Type.BLOCK && blockHitResult3.getBlockPos().equals(blockPos4) && blockHitResult3.getSide() == dir3;
                  double dVal3 = dVal2 + (dir2 == Direction.DOWN ? 0.35 : 0.0) + (flag ? 1.0 : 0.0);
                  if (dVal3 > dVal) {
                     dVal = dVal3;
                     dir = dir2;
                     blockPos3 = blockPos4;
                     blockHitResult2 = flag ? blockHitResult3 : null;
                  }
               }
            }
         }

         if (dir == null || blockPos3 == null) {
            return null;
         }

         if (blockHitResult2 != null) {
            return blockHitResult2;
         }

         Direction dir4 = dir.getOpposite();
         Vec3d vec5 = computeVec3d(blockPos3, dir4);
         return new BlockHitResult(vec5, dir4, blockPos3, false);
      } else {
         return null;
      }
   }

   public static boolean matches(BlockPos blockPos, BlockPos blockPos2, double d) {
      if (blockPos == null || MC.player == null) {
         return false;
      } else if (!matchesNext(blockPos)) {
         return false;
      } else if (blockPos2 != null && blockPos.equals(blockPos2)) {
         return false;
      } else {
         BlockPos blockPos3 = MC.player.getBlockPos();
         if (!blockPos.equals(blockPos3) && !blockPos.equals(blockPos3.up())) {
            return MC.player.getEyePos().distanceTo(Vec3d.ofCenter(blockPos)) > d ? false : computeBlockHitResult(blockPos, blockPos2) != null;
         } else {
            return false;
         }
      }
   }

   public static BlockPos computeBlockPos(BlockPos blockPos, double d) {
      if (MC.player != null && blockPos != null) {
         double dVal = MC.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(blockPos));
         if (dVal <= 2.25) {
            return null;
         }

         Vec3d vec = MC.player.getEntityPos();
         Vec3d vec2 = Vec3d.ofCenter(blockPos);
         Vec3d vec3 = vec.add(0.0, 0.5, 0.0).add(vec2).multiply(0.5);
         BlockPos blockPos3 = BlockPos.ofFloored(vec3.x, vec3.y, vec3.z);
         if (MC.player.getBlockY() > blockPos.getY()) {
            int num = (MC.player.getBlockY() + blockPos.getY()) / 2;
            blockPos3 = new BlockPos((int)Math.floor(vec3.x), num, (int)Math.floor(vec3.z));
         }

         if (matches(blockPos3, blockPos, d)) {
            return blockPos3;
         }

         Vec3d vec4 = vec.subtract(vec2);
         Direction dir = null;
         double dVal2 = -Double.MAX_VALUE;

         for (Direction dir2 : Direction.values()) {
            double dVal3 = dir2.getOffsetX() * vec4.x + dir2.getOffsetY() * vec4.y + dir2.getOffsetZ() * vec4.z;
            if (dVal3 > dVal2) {
               dVal2 = dVal3;
               dir = dir2;
            }
         }

         if (dir != null) {
            BlockPos blockPos4 = blockPos.offset(dir);
            if (matches(blockPos4, blockPos, d)) {
               return blockPos4;
            }
         }

         if (matches(blockPos3.down(), blockPos, d)) {
            return blockPos3.down();
         } else {
            return matches(blockPos3.up(), blockPos, d) ? blockPos3.up() : null;
         }
      } else {
         return null;
      }
   }

   public static boolean matchesNext(BlockPos blockPos) {
      if (MC.world != null && blockPos != null) {
         BlockState state = MC.world.getBlockState(blockPos);
         return state.isAir()
            ? true
            : state.isOf(Blocks.SHORT_GRASS)
               || state.isOf(Blocks.TALL_GRASS)
               || state.isOf(Blocks.FERN)
               || state.isOf(Blocks.LARGE_FERN)
               || state.isOf(Blocks.DEAD_BUSH)
               || state.isOf(Blocks.VINE)
               || state.isOf(Blocks.FIRE)
               || state.isOf(Blocks.SOUL_FIRE)
               || state.isOf(Blocks.WATER)
               || state.isOf(Blocks.LAVA)
               || state.isOf(Blocks.SNOW)
               || state.isOf(Blocks.SEAGRASS)
               || state.isOf(Blocks.TALL_SEAGRASS)
               || state.isOf(Blocks.KELP)
               || state.isReplaceable();
      } else {
         return false;
      }
   }

   public static boolean matches(BlockPos blockPos) {
      if (MC.world != null && blockPos != null) {
         BlockState state = MC.world.getBlockState(blockPos);
         return state.isOf(Blocks.RESPAWN_ANCHOR) && (Integer)state.get(RespawnAnchorBlock.CHARGES) > 0;
      } else {
         return false;
      }
   }

   public static boolean matches(Item item) {
      if (MC.player == null) {
         return false;
      }

      for (int num = 0; num < 9; num++) {
         if (MC.player.getInventory().getStack(num).isOf(item)) {
            return true;
         }
      }

      return MC.player.getOffHandStack().isOf(item);
   }

   public static boolean matchesAlt(Item item) {
      if (MC.player == null) {
         return false;
      }

      for (int num = 0; num < 9; num++) {
         if (MC.player.getInventory().getStack(num).isOf(item)) {
            GuiComponent12.applyAlt(num);
            return true;
         }
      }

      return MC.player.getOffHandStack().isOf(item);
   }

   public static Hand computeHand(Item item) {
      if (MC.player == null) {
         return Hand.MAIN_HAND;
      } else if (MC.player.getMainHandStack().isOf(item)) {
         return Hand.MAIN_HAND;
      } else {
         return MC.player.getOffHandStack().isOf(item) ? Hand.OFF_HAND : Hand.MAIN_HAND;
      }
   }

   public static int computeInt(int i) {
      if (MC.player == null) {
         return i;
      }

      ItemStack stack = MC.player.getInventory().getStack(i);
      if (!stack.isOf(Items.GLOWSTONE) && !stack.isOf(Items.RESPAWN_ANCHOR)) {
         return i;
      }

      for (int num = 0; num < 9; num++) {
         if (MC.player.getInventory().getStack(num).isEmpty()) {
            return num;
         }
      }

      for (int num2 = 0; num2 < 9; num2++) {
         ItemStack stack2 = MC.player.getInventory().getStack(num2);
         if (!stack2.isOf(Items.GLOWSTONE) && !stack2.isOf(Items.RESPAWN_ANCHOR)) {
            return num2;
         }
      }

      return i;
   }

   public static boolean matchesAlt(BlockPos blockPos) {
      if (MC.world != null && blockPos != null) {
         Box box = new Box(blockPos).expand(1.5);

         for (Entity entity2 : MC.world.getOtherEntities((Entity)null, box, entity -> entity instanceof ItemEntity)) {
            if (entity2 instanceof ItemEntity itemEntity) {
               ItemStack stack = itemEntity.getStack();
               if (!stack.isEmpty()) {
                  Item item2 = stack.getItem();
                  EquippableComponent equippableComponent = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
                  boolean flag = equippableComponent != null && equippableComponent.slot().isArmorSlot();
                  boolean flag2 = item2 == Items.WOODEN_SWORD
                     || item2 == Items.STONE_SWORD
                     || item2 == Items.IRON_SWORD
                     || item2 == Items.GOLDEN_SWORD
                     || item2 == Items.DIAMOND_SWORD
                     || item2 == Items.NETHERITE_SWORD;
                  if (flag || flag2 || item2 == Items.TOTEM_OF_UNDYING) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static BlockHitResult computeBlockHitResult(double d) {
      if (MC.player != null && MC.world != null) {
         Vec3d vec = MC.player.getEyePos();
         Vec3d vec2 = MC.player.getRotationVec(1.0F);
         Vec3d vec3 = vec.add(vec2.multiply(d));
         BlockHitResult blockHitResult2 = MC.world.raycast(new RaycastContext(vec, vec3, ShapeType.OUTLINE, FluidHandling.NONE, MC.player));
         return blockHitResult2 != null && blockHitResult2.getType() == Type.BLOCK ? blockHitResult2 : null;
      } else {
         return null;
      }
   }

   public static void apply(BlockHitResult blockHitResult, Hand hand, SafeAnchorModule.Mode arg) {
      if (MC.player != null && MC.interactionManager != null && blockHitResult != null) {
         boolean flag = MC.player.isSneaking();
         if (!flag) {
            MC.player.setSneaking(true);
         }

         try {
            if (arg == SafeAnchorModule.Mode.REF) {
               GuiComponent12.matches(blockHitResult, hand);
            } else if (MC.interactionManager.interactBlock(MC.player, hand, blockHitResult).isAccepted()) {
               GlComponent5.apply(MC.player, hand);
            }
         } finally {
            if (!flag) {
               MC.player.setSneaking(false);
            }
         }
      }
   }
}
