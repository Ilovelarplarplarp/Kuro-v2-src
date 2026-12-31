package kuro.module.misc;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public final class CartRefillModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Target Slot", "Hotbar slot to keep filled (1-9)", 1.0, 1.0, 9.0, 1.0);
   public final WorldComponent10 refAlt = new WorldComponent10("Delay", "Milliseconds between swaps", 250.0, 50.0, 2000.0, 10.0);
   public long longVal = 0L;

   public CartRefillModule() {
      super("Cart Refill", "Refills a hotbar slot with TNT minecarts", RegistryMode.REFExtra);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void update() {
      this.longVal = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         if (GuiComponent18.computeScreen(this.mc) instanceof HandledScreen handledScreen) {
            ScreenHandler screenHandler = handledScreen.getScreenHandler();
            long longVal2 = System.currentTimeMillis();
            if (longVal2 >= this.longVal) {
               int num = Math.max(0, Math.min(8, this.ref.getDoubleMain().intValue() - 1));
               ItemStack stack = this.mc.player.getInventory().getStack(num);
               if (stack.isEmpty() || stack.isOf(Items.TNT_MINECART)) {
                  if (stack.isEmpty()) {
                     for (Slot slot2 : screenHandler.slots) {
                        if (slot2.inventory instanceof PlayerInventory && slot2.id >= 9 && slot2.id <= 35 && slot2.getStack().isOf(Items.TNT_MINECART)) {
                           GuiComponent12.apply(screenHandler, slot2.id, num, SlotActionType.SWAP);
                           this.longVal = longVal2 + this.refAlt.getLong();
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
