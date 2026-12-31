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
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public final class ChestStealerModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Delay", "Milliseconds between slot moves", 120.0, 20.0, 1000.0, 10.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Ignore Junk", "Skip common filler items", true);
   public final WorldComponent8 refNext = new WorldComponent8("Close When Done", "Close the screen once the container is empty", true).get();
   public long longVal = 0L;

   public ChestStealerModule() {
      super("Chest Stealer", "Takes everything out of the container you have open", RegistryMode.REFExtra);
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void update() {
      this.longVal = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null && GuiComponent18.computeScreen(this.mc) != null) {
         if (GuiComponent18.computeScreen(this.mc) instanceof HandledScreen handledScreen) {
            ScreenHandler screenHandler = handledScreen.getScreenHandler();
            long longVal2 = System.currentTimeMillis();
            if (longVal2 >= this.longVal) {
               boolean flag = false;

               for (Slot slot2 : screenHandler.slots) {
                  if (!(slot2.inventory instanceof PlayerInventory)) {
                     ItemStack stack = slot2.getStack();
                     if (!stack.isEmpty() && (!this.refAlt.getBoolean() || !matches(stack))) {
                        GuiComponent12.apply(screenHandler, slot2.id, 0, SlotActionType.QUICK_MOVE);
                        this.longVal = longVal2 + this.ref.getLong();
                        flag = true;
                        break;
                     }
                  }
               }

               if (!flag && this.refNext.getBoolean()) {
                  this.mc.player.closeHandledScreen();
               }
            }
         }
      }
   }

   public static boolean matches(ItemStack itemStack) {
      return itemStack.isOf(Items.ROTTEN_FLESH)
         || itemStack.isOf(Items.POISONOUS_POTATO)
         || itemStack.isOf(Items.SPIDER_EYE)
         || itemStack.isOf(Items.PUFFERFISH)
         || itemStack.isOf(Items.SUSPICIOUS_STEW)
         || itemStack.isOf(Items.BONE);
   }
}
