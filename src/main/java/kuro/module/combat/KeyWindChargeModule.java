package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class KeyWindChargeModule extends RegistryComponent4 {
   public final WorldComponent ref = new WorldComponent("Key", "Key that throws the charge", -1);
   public final WorldComponent10 refAlt = new WorldComponent10("Restore Delay", "Milliseconds before the previous slot is restored", 120.0, 0.0, 400.0, 10.0);
   public int count = -1;
   public long longVal = 0L;

   public KeyWindChargeModule() {
      super("Key Wind Charge", "Throws a wind charge from a bound key", RegistryMode.REF);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void update() {
      this.count = -1;
      this.longVal = 0L;
   }

   @Override
   public void updateAlt() {
      if (this.count != -1) {
         GuiComponent12.applyAlt(this.count);
         this.count = -1;
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         long longVal2 = System.currentTimeMillis();
         if (this.count != -1) {
            if (longVal2 >= this.longVal) {
               GuiComponent12.applyAlt(this.count);
               this.count = -1;
               this.applyExt(false);
            }
         } else if (!GuiComponent18.matches(this.mc)) {
            if (this.ref.check()) {
               int num = this.getIntAlt();
               if (num == -1) {
                  this.applyExt(false);
               } else {
                  if (num != GuiComponent12.getInt()) {
                     this.count = GuiComponent12.getInt();
                     GuiComponent12.applyAlt(num);
                  }

                  GuiComponent12.applyAlt(Hand.MAIN_HAND);
                  this.longVal = longVal2 + this.refAlt.getLong();
                  if (this.count == -1) {
                     this.applyExt(false);
                  }
               }
            }
         }
      }
   }

   public int getIntAlt() {
      for (int num = 0; num < 9; num++) {
         ItemStack stack = this.mc.player.getInventory().getStack(num);
         if (!stack.isEmpty() && stack.isOf(Items.WIND_CHARGE)) {
            return num;
         }
      }

      return -1;
   }
}
