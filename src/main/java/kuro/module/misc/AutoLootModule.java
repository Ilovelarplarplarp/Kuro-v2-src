package kuro.module.misc;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public final class AutoLootModule extends RegistryComponent4 {
   public final WorldComponent ref = new WorldComponent("Loot Key", "Hold this key to throw surplus", -1);
   public final WorldComponent10 refAlt = new WorldComponent10("Keep Totems", "Totems to leave in the inventory", 2.0, 0.0, 10.0, 1.0);
   public final WorldComponent10 refNext = new WorldComponent10("Keep Pearls", "Pearls to leave in the inventory", 8.0, 0.0, 64.0, 1.0);
   public final WorldComponent10 refMain = new WorldComponent10("Delay", "Milliseconds between throws", 150.0, 30.0, 1000.0, 10.0);
   public long longVal = 0L;

   public AutoLootModule() {
      super("Auto Loot", "Throws surplus totems and pearls while a key is held", RegistryMode.REFExtra);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain);
   }

   @Override
   public void update() {
      this.longVal = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         if (this.ref.check()) {
            if (GuiComponent18.computeScreen(this.mc) instanceof HandledScreen handledScreen) {
               ScreenHandler screenHandler2 = handledScreen.getScreenHandler();
               long longVal2 = System.currentTimeMillis();
               if (longVal2 >= this.longVal) {
                  if (!this.matches(screenHandler2, Items.TOTEM_OF_UNDYING, this.refAlt.getDoubleMain().intValue(), longVal2)) {
                     this.matches(screenHandler2, Items.ENDER_PEARL, this.refNext.getDoubleMain().intValue(), longVal2);
                  }
               }
            }
         }
      }
   }

   public boolean matches(ScreenHandler screenHandler, Item item, int i, long l) {
      int num = 0;
      Slot slot2 = null;

      for (Slot slot3 : screenHandler.slots) {
         if (slot3.inventory instanceof PlayerInventory && slot3.id >= 9 && slot3.id <= 35) {
            ItemStack stack = slot3.getStack();
            if (!stack.isEmpty() && stack.isOf(item)) {
               num += stack.getCount();
               if (slot2 == null) {
                  slot2 = slot3;
               }
            }
         }
      }

      if (num > i && slot2 != null) {
         GuiComponent12.apply(screenHandler, slot2.id, 1, SlotActionType.THROW);
         this.longVal = l + this.refMain.getLong();
         return true;
      } else {
         return false;
      }
   }
}
