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
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potions;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public final class PotionRefillModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Delay", "Milliseconds between moves", 200.0, 50.0, 1000.0, 10.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Healing Only", "Only move instant health potions", false);
   public long longVal = 0L;

   public PotionRefillModule() {
      super("Potion Refill", "Fills empty hotbar slots with potions", RegistryMode.REFExtra);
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
               if (matches(this.mc.player.getInventory())) {
                  for (Slot slot2 : screenHandler.slots) {
                     if (slot2.inventory instanceof PlayerInventory && slot2.id >= 9 && slot2.id <= 35) {
                        ItemStack stack = slot2.getStack();
                        if (matchesAlt(stack) && (!this.refAlt.getBoolean() || matches(stack))) {
                           GuiComponent12.apply(screenHandler, slot2.id, 0, SlotActionType.QUICK_MOVE);
                           this.longVal = longVal2 + this.ref.getLong();
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean matches(PlayerInventory playerInventory) {
      for (int num = 0; num < 9; num++) {
         if (playerInventory.getStack(num).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public static boolean matchesAlt(ItemStack itemStack) {
      return itemStack.get(DataComponentTypes.POTION_CONTENTS) != null;
   }

   public static boolean matches(ItemStack itemStack) {
      PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.get(DataComponentTypes.POTION_CONTENTS);
      return potionContentsComponent != null && potionContentsComponent.matches(Potions.HEALING);
   }
}
