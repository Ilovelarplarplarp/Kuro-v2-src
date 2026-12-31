package kuro.module.misc;

import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;

public final class AutoPickaxeModule extends RegistryComponent4 {
   public static final Item[] ITEMARRAY = new Item[]{
      Items.NETHERITE_PICKAXE, Items.DIAMOND_PICKAXE, Items.IRON_PICKAXE, Items.STONE_PICKAXE, Items.GOLDEN_PICKAXE, Items.WOODEN_PICKAXE
   };
   public int count = -1;

   public AutoPickaxeModule() {
      super("Auto Pickaxe", "Swaps to a pickaxe while mining the block below you", RegistryMode.REFExtra);
   }

   @Override
   public void updateAlt() {
      this.updateNext();
   }

   public void updateNext() {
      if (this.count != -1) {
         GuiComponent12.applyAlt(this.count);
         this.count = -1;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36()) {
         ClientPlayerEntity player2 = this.mc.player;
         if (player2 != null && this.mc.world != null) {
            boolean flag = this.mc.options.attackKey.isPressed()
               && this.mc.crosshairTarget instanceof BlockHitResult blockHitResult
               && blockHitResult.getBlockPos().equals(player2.getBlockPos().down())
               && !this.mc.world.getBlockState(blockHitResult.getBlockPos()).isAir();
            if (!flag) {
               this.updateNext();
            } else {
               int num = computeInt(player2);
               if (num != -1) {
                  if (this.count == -1) {
                     this.count = GuiComponent12.getInt();
                  }

                  if (num != GuiComponent12.getInt()) {
                     GuiComponent12.applyAlt(num);
                  }
               }
            }
         }
      }
   }

   public static int computeInt(ClientPlayerEntity clientPlayerEntity) {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = clientPlayerEntity.getInventory().getStack(num);
         if (!stack.isEmpty()) {
            for (Item item2 : ITEMARRAY) {
               if (stack.isOf(item2)) {
                  return num;
               }
            }
         }
      }

      return -1;
   }
}
