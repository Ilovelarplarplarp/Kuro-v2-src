package kuro.module.misc;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;

public final class AutoToolModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("Only While Mining", "Swap only while the attack key is held", true);
   public int count = -1;

   public AutoToolModule() {
      super("Auto Tool", "Switches to the best tool for the block you are mining", RegistryMode.REFExtra);
      this.apply(this.ref);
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
            boolean flag = !this.ref.getBoolean() || this.mc.options.attackKey.isPressed();
            if (flag && this.mc.crosshairTarget instanceof BlockHitResult blockHitResult2) {
               int num = this.computeInt(player2, blockHitResult2);
               if (num != -1 && num != GuiComponent12.getInt()) {
                  if (this.count == -1) {
                     this.count = GuiComponent12.getInt();
                  }

                  GuiComponent12.applyAlt(num);
               } else {
                  if (!flag) {
                     this.updateNext();
                  }
               }
            } else {
               this.updateNext();
            }
         }
      }
   }

   public int computeInt(ClientPlayerEntity clientPlayerEntity, BlockHitResult blockHitResult) {
      BlockState state = this.mc.world.getBlockState(blockHitResult.getBlockPos());
      int num = -1;
      float fVal = 1.0F;

      for (int num2 = 0; num2 < 9; num2++) {
         ItemStack stack = clientPlayerEntity.getInventory().getStack(num2);
         if (!stack.isEmpty() && (!stack.isDamageable() || stack.getMaxDamage() - stack.getDamage() > 10)) {
            float fVal2 = stack.getMiningSpeedMultiplier(state);
            if (fVal2 > fVal) {
               fVal = fVal2;
               num = num2;
            }
         }
      }

      return num;
   }
}
