package kuro.module.misc;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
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
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public final class CartStealerModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Delay", "Milliseconds between moves", 120.0, 20.0, 1000.0, 10.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Auto Close", "Close the screen once nothing is left to take", true);
   public long longVal = 0L;

   public CartStealerModule() {
      super("Cart Stealer", "Takes TNT minecarts out of the shulker you have open", RegistryMode.REFExtra);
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
            if (handledScreen.getScreenHandler() instanceof ShulkerBoxScreenHandler shulkerBoxScreenHandler) {
               long longVal2 = System.currentTimeMillis();
               if (longVal2 >= this.longVal) {
                  if (computeInt(shulkerBoxScreenHandler) <= 1) {
                     if (this.refAlt.getBoolean()) {
                        this.mc.player.closeHandledScreen();
                     }
                  } else {
                     for (Slot slot2 : shulkerBoxScreenHandler.slots) {
                        ItemStack stack = slot2.getStack();
                        if (!stack.isEmpty() && stack.isOf(Items.TNT_MINECART)) {
                           GuiComponent12.apply(shulkerBoxScreenHandler, slot2.id, 0, SlotActionType.QUICK_MOVE);
                           this.longVal = longVal2 + this.ref.getLong();
                           return;
                        }
                     }

                     if (this.refAlt.getBoolean()) {
                        this.mc.player.closeHandledScreen();
                     }
                  }
               }
            }
         }
      }
   }

   public static int computeInt(ScreenHandler screenHandler) {
      int num = 0;

      for (Slot slot2 : screenHandler.slots) {
         if (slot2.inventory instanceof PlayerInventory && slot2.id >= 9 && slot2.getStack().isEmpty()) {
            num++;
         }
      }

      return num;
   }
}
