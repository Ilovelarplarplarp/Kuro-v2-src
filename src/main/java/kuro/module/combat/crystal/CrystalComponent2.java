package kuro.module.combat.crystal;

import kuro.input.InputComponent15;
import kuro.input.InputComponent17;
import kuro.input.InputComponent7;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent13;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class CrystalComponent2 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public int count = -1;

   public boolean checkNext() {
      return this.count != -1;
   }

   public int getIntMain() {
      for (int num = 0; num < 9; num++) {
         if (MC.player.getInventory().getStack(num).isOf(Items.END_CRYSTAL)) {
            return num;
         }
      }

      return -1;
   }

   public boolean check() {
      return MC.player == null ? false : this.getIntMain() != -1 || MC.player.getOffHandStack().isOf(Items.END_CRYSTAL);
   }

   public boolean checkAlt() {
      return MC.player == null ? false : this.getIntAlt() != -1 || MC.player.getOffHandStack().isOf(Blocks.OBSIDIAN.asItem());
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         if (MC.player.getInventory().getStack(num).isOf(Blocks.OBSIDIAN.asItem())) {
            return num;
         }
      }

      return -1;
   }

   public int getInt() {
      for (int num = 0; num < 9; num++) {
         if (matches(MC.player.getInventory().getStack(num))) {
            return num;
         }
      }

      return -1;
   }

   public int getIntNext() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = MC.player.getInventory().getStack(num);
         if (matches(stack) && CrystalComponent.computeInt(stack) > 0) {
            return num;
         }
      }

      return -1;
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, CrystalData arg, boolean bl) {
      if (arg.blockHitResultAlt() == null) {
         return false;
      }

      BlockHitResult blockHitResult2 = GuiComponent12.computeBlockHitResult(arg.blockHitResultAlt());
      if (blockHitResult2 == null || !GuiComponent12.matchesAlt(blockHitResult2)) {
         return false;
      }

      if (!matches(blockHitResult2)) {
         return false;
      }

      int num = this.getIntMain();
      Hand hand = Hand.MAIN_HAND;
      if (num != -1) {
         if (bl) {
            if (!this.matchesAlt(clientPlayerEntity, num)) {
               return false;
            }
         } else if (GuiComponent12.getInt() != num) {
            return false;
         }
      } else {
         if (!clientPlayerEntity.getOffHandStack().isOf(Items.END_CRYSTAL)) {
            return false;
         }

         hand = Hand.OFF_HAND;
      }

      return GuiComponent12.matches(blockHitResult2, hand);
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, CrystalData arg, boolean bl) {
      if (arg.blockHitResultAlt() == null) {
         return false;
      }

      BlockHitResult blockHitResult2 = GuiComponent12.computeBlockHitResult(arg.blockHitResultAlt());
      if (blockHitResult2 == null || !GuiComponent12.matchesAlt(blockHitResult2)) {
         return false;
      }

      if (!matches(blockHitResult2)) {
         return false;
      }

      int num = this.getIntAlt();
      Hand hand = Hand.MAIN_HAND;
      if (num != -1) {
         if (bl) {
            if (!this.matchesAlt(clientPlayerEntity, num)) {
               return false;
            }
         } else if (GuiComponent12.getInt() != num) {
            return false;
         }
      } else {
         if (!clientPlayerEntity.getOffHandStack().isOf(Blocks.OBSIDIAN.asItem())) {
            return false;
         }

         hand = Hand.OFF_HAND;
      }

      return GuiComponent12.matches(blockHitResult2, hand);
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, EndCrystalEntity endCrystalEntity, boolean bl, boolean bl2) {
      if (endCrystalEntity != null && endCrystalEntity.isAlive()) {
         if (bl && this.matches(clientPlayerEntity)) {
            int num = this.getInt();
            if (num == -1) {
               return false;
            }

            if (bl2) {
               this.matchesAlt(clientPlayerEntity, num);
            }

            if (GuiComponent12.getInt() != num || this.matches(clientPlayerEntity)) {
               return false;
            }
         }

         GuiComponent12.applyAlt(endCrystalEntity);
         return true;
      } else {
         return false;
      }
   }

   public float computeFloat(ClientPlayerEntity clientPlayerEntity, int i) {
      return InputComponent7.computeFloat(clientPlayerEntity, i);
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, int i) {
      return this.computeFloat(clientPlayerEntity, i) >= 0.95F;
   }

   public static boolean matches(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d) {
      if (clientPlayerEntity == null || livingEntity == null || !livingEntity.isAlive()) {
         return false;
      }

      if (!InputComponent17.checkAlt()) {
         return false;
      }

      Vec3d vec = clientPlayerEntity.getEyePos();
      Vec3d vec2 = GuiComponent13.computeVec3d(new InputComponent15(InputComponent17.getFloatAlt(), InputComponent17.getFloat()));
      Box box = livingEntity.getBoundingBox().expand(0.12);
      return box.contains(vec) ? true : box.raycast(vec, vec.add(vec2.multiply(d))).isPresent();
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, Entity entity, int i, boolean bl) {
      if (i < 0 || i > 8) {
         return false;
      } else if (bl && !this.matchesAlt(clientPlayerEntity, i)) {
         return false;
      } else if (GuiComponent12.getInt() != i) {
         return false;
      } else if (clientPlayerEntity.getAttackCooldownProgress(0.0F) < 0.95F) {
         return false;
      } else if (entity != null && entity.isAlive()) {
         GuiComponent12.applyAlt(entity);
         return true;
      } else {
         return false;
      }
   }

   public static boolean matches(BlockHitResult blockHitResult) {
      if (blockHitResult == null) {
         return false;
      }

      if (!InputComponent17.checkAlt()) {
         return false;
      }

      BlockHitResult blockHitResult2 = GuiComponent13.computeBlockHitResult(new InputComponent15(InputComponent17.getFloatAlt(), InputComponent17.getFloat()), 6.0);
      return blockHitResult2 != null
         && blockHitResult2.getType() == Type.BLOCK
         && blockHitResult2.getBlockPos().equals(blockHitResult.getBlockPos())
         && blockHitResult2.getSide() == blockHitResult.getSide();
   }

   public boolean matchesAlt(ClientPlayerEntity clientPlayerEntity, int i) {
      if (clientPlayerEntity != null && i >= 0 && i <= 8) {
         int num = GuiComponent12.getInt();
         if (num == i) {
            return true;
         }

         if (this.count == -1) {
            this.count = num;
         }

         GuiComponent12.applyAlt(i);
         return true;
      } else {
         return false;
      }
   }

   public void apply(ClientPlayerEntity clientPlayerEntity) {
      if (this.count != -1 && clientPlayerEntity != null) {
         GuiComponent12.applyAlt(this.count);
      }

      this.count = -1;
   }

   public boolean matchesNext(BlockPos blockPos) {
      if (MC.world == null) {
         return false;
      }

      BlockState state = MC.world.getBlockState(blockPos);
      return state.isOf(Blocks.OBSIDIAN) || !state.isAir() && !state.isReplaceable();
   }

   public boolean matchesAlt(BlockPos blockPos) {
      return this.computeEntity(blockPos) != null;
   }

   public boolean matches(BlockPos blockPos) {
      return this.computeEntity(blockPos) instanceof EndCrystalEntity;
   }

   public boolean matchesAlt(Entity entity) {
      return entity == null || !entity.isAlive() || entity.isRemoved();
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity) {
      StatusEffectInstance statusEffectInstance = clientPlayerEntity.getStatusEffect(StatusEffects.WEAKNESS);
      if (statusEffectInstance == null) {
         return false;
      }

      StatusEffectInstance statusEffectInstance2 = clientPlayerEntity.getStatusEffect(StatusEffects.STRENGTH);
      return statusEffectInstance2 != null && statusEffectInstance2.getAmplifier() > statusEffectInstance.getAmplifier() ? false : !matches(clientPlayerEntity.getMainHandStack());
   }

   public static boolean matches(ItemStack itemStack) {
      return itemStack != null && !itemStack.isEmpty()
         ? itemStack.isIn(ItemTags.SWORDS)
            || itemStack.isIn(ItemTags.AXES)
            || itemStack.isIn(ItemTags.PICKAXES)
            || itemStack.isIn(ItemTags.SHOVELS)
            || itemStack.isIn(ItemTags.HOES)
         : false;
   }

   public Entity computeEntity(BlockPos blockPos) {
      if (MC.world == null) {
         return null;
      }

      BlockPos blockPos2 = blockPos.up();

      for (Entity entity2 : MC.world
         .getOtherEntities(null, new Box(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ(), blockPos2.getX() + 1.0, blockPos2.getY() + 2.0, blockPos2.getZ() + 1.0))) {
         if (!CrystalComponent4.matches(entity2) && (entity2 instanceof EndCrystalEntity || matches(entity2)) && entity2.isAlive()) {
            return entity2;
         }
      }

      return null;
   }

   public static boolean matches(Entity entity) {
      if (entity == null) {
         return false;
      }

      String str = entity.getClass().getSimpleName();
      return "Slime".equals(str) || "MagmaCube".equals(str);
   }

   public boolean checkMain() {
      return MC.world != null && MC.player != null
         ? MC.world
            .getPlayers()
            .stream()
            .filter(abstractClientPlayerEntity -> abstractClientPlayerEntity != MC.player)
            .filter(abstractClientPlayerEntity -> abstractClientPlayerEntity.squaredDistanceTo(MC.player) <= 36.0)
            .anyMatch(LivingEntity::isDead)
         : false;
   }
}
