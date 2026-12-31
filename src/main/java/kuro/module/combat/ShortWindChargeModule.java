package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class ShortWindChargeModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Pitch", "Downward angle to throw at", 75.0, 40.0, 90.0, 1.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Auto Jump", "Jump on the throw tick", true);
   public final WorldComponent10 refNext = new WorldComponent10("Restore Delay", "Milliseconds before the slot is restored", 150.0, 0.0, 500.0, 10.0);
   public int count = -1;
   public long longVal = 0L;
   public boolean flag = false;

   public ShortWindChargeModule() {
      super("Short Wind Charge", "Throws a wind charge at a fixed pitch", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void update() {
      this.count = -1;
      this.longVal = 0L;
      this.flag = false;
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
         if (this.count != -1 && longVal2 >= this.longVal) {
            GuiComponent12.applyAlt(this.count);
            this.count = -1;
            this.applyExt(false);
         } else if (!this.flag) {
            int num = this.getIntAlt();
            if (num == -1) {
               this.applyExt(false);
            } else {
               if (this.refAlt.getBoolean() && this.mc.player.isOnGround()) {
                  this.mc.options.jumpKey.setPressed(true);
               }

               this.count = GuiComponent12.getInt();
               GuiComponent12.applyAlt(num);
               float fVal = this.mc.player.getPitch();
               this.mc.player.setPitch(this.ref.getFloat());
               GuiComponent12.applyAlt(Hand.MAIN_HAND);
               this.mc.player.setPitch(fVal);
               this.flag = true;
               this.longVal = longVal2 + this.refNext.getLong();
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
