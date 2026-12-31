package kuro.module.combat;

import kuro.core.cfg.CfgComponent10;
import kuro.core.cfg.CfgComponent22;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;

public final class AntiActionModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Ground Firework", "Do not fire fireworks while not gliding", true);
   public final WorldComponent8 refAlt = new WorldComponent8("Double Glowstone", "Do not charge an anchor that already has a charge", true);
   public final WorldComponent8 refNext = new WorldComponent8("Block Ender Chest", "Do not open an ender chest while holding a combat item", true);
   public final WorldComponent8 refMain = new WorldComponent8(
      "On Obsidian Only", "Only block ender chests that sit on obsidian (the ones used in crystal fights)", false
   );
   public final WorldComponent8 refSub = new WorldComponent8(
      "No Air Hits", "Don't swing at nothing with a weapon: an air swing resets your attack cooldown", false
   );
   public final WorldComponent8 refExtra = new WorldComponent8("No Mining", "Don't start breaking blocks while holding a sword or mace", false);
   public final WorldComponent8 refCore = new WorldComponent8("Untotem", "Block the swap-hands key while a totem is in your offhand", true);

   public AntiActionModule() {
      super("Anti Action", "Cancels item uses that would waste a fight item", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore);
      this.refMain.compute(this.refNext::getBoolean);
   }

   @KuroEvent6
   public void apply(CfgComponent22 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (this.ref.getBoolean()
            && this.mc.player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)
            && !this.mc.player.isGliding()
            && !this.mc.player.getOffHandStack().isOf(Items.CROSSBOW)) {
            arg.check();
         } else if (this.mc.crosshairTarget instanceof BlockHitResult blockHitResult) {
            BlockState state = this.mc.world.getBlockState(blockHitResult.getBlockPos());
            if (this.refAlt.getBoolean()
               && state.isOf(Blocks.RESPAWN_ANCHOR)
               && this.mc.player.getMainHandStack().isOf(Items.GLOWSTONE)
               && (Integer)state.get(RespawnAnchorBlock.CHARGES) > 0) {
               arg.check();
            } else {
               if (this.refNext.getBoolean()
                  && state.isOf(Blocks.ENDER_CHEST)
                  && (!this.refMain.getBoolean() || this.mc.world.getBlockState(blockHitResult.getBlockPos().down()).isOf(Blocks.OBSIDIAN))
                  && (matches(this.mc.player.getMainHandStack()) || matches(this.mc.player.getOffHandStack()))) {
                  arg.check();
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent10 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.crosshairTarget != null) {
         ItemStack stack = this.mc.player.getMainHandStack();
         Type type = this.mc.crosshairTarget.getType();
         if (!this.refSub.getBoolean()
            || type != Type.MISS
            || !stack.isEmpty() && !stack.isIn(ItemTags.SWORDS) && !stack.isIn(ItemTags.AXES) && !stack.isOf(Items.MACE)) {
            if (this.refExtra.getBoolean() && type == Type.BLOCK && (stack.isIn(ItemTags.SWORDS) || stack.isOf(Items.MACE))) {
               arg.check();
            }
         } else {
            arg.check();
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.refCore.getBoolean() && this.mc.player != null) {
         if (this.mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            while (this.mc.options.swapHandsKey.wasPressed()) {
            }
         }
      }
   }

   public static boolean matches(ItemStack itemStack) {
      return itemStack.isOf(Items.NETHERITE_SWORD)
         || itemStack.isOf(Items.DIAMOND_SWORD)
         || itemStack.isOf(Items.IRON_SWORD)
         || itemStack.isOf(Items.NETHERITE_AXE)
         || itemStack.isOf(Items.DIAMOND_AXE)
         || itemStack.isOf(Items.MACE)
         || itemStack.isOf(Items.TRIDENT)
         || itemStack.isOf(Items.BOW)
         || itemStack.isOf(Items.CROSSBOW);
   }
}
