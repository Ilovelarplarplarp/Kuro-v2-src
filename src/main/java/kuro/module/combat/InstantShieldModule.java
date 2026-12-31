package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class InstantShieldModule extends RegistryComponent4 {
   public final WorldComponent ref = new WorldComponent("Key", "Hold to block", -1);
   public int count = -1;
   public boolean flag = false;

   public InstantShieldModule() {
      super("Instant Shield", "Blocks instantly from a bound key", RegistryMode.REF);
      this.apply(this.ref);
   }

   @Override
   public void updateAlt() {
      this.updateNext();
   }

   public void updateNext() {
      if (this.flag) {
         this.mc.options.useKey.setPressed(false);
         this.flag = false;
      }

      if (this.count != -1) {
         GuiComponent12.applyAlt(this.count);
         this.count = -1;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         if (GuiComponent18.matches(this.mc)) {
            this.updateNext();
         } else {
            boolean flag2 = this.ref.check();
            if (!flag2) {
               this.updateNext();
            } else if (this.mc.player.getOffHandStack().isOf(Items.SHIELD)) {
               this.mc.options.useKey.setPressed(true);
               this.flag = true;
            } else {
               if (!this.mc.player.getMainHandStack().isOf(Items.SHIELD)) {
                  int num = this.getIntAlt();
                  if (num == -1) {
                     return;
                  }

                  if (this.count == -1) {
                     this.count = GuiComponent12.getInt();
                  }

                  GuiComponent12.applyAlt(num);
               }

               this.mc.options.useKey.setPressed(true);
               this.flag = true;
            }
         }
      }
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.isOf(Items.SHIELD)) {
            return num;
         }
      }

      return -1;
   }
}
