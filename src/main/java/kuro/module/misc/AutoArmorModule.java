package kuro.module.misc;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public final class AutoArmorModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Delay", "Milliseconds between moves", 150.0, 50.0, 1000.0, 10.0);
   public long longVal = 0L;

   public AutoArmorModule() {
      super("Auto Armor", "Equips the best armour you are carrying", RegistryMode.REFExtra);
      this.apply(this.ref);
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
               for (Slot slot2 : screenHandler.slots) {
                  if (slot2.id >= 5 && slot2.id <= 8 && slot2.inventory instanceof PlayerInventory && slot2.getStack().isEmpty()) {
                     EquipmentSlot equipmentSlot = computeEquipmentSlot(slot2.id);
                     if (equipmentSlot != null) {
                        Slot slot3 = null;
                        int num = -1;

                        for (Slot slot4 : screenHandler.slots) {
                           if (slot4 != slot2 && slot4.inventory instanceof PlayerInventory && (slot4.id < 5 || slot4.id > 8)) {
                              ItemStack stack = slot4.getStack();
                              EquippableComponent equippableComponent = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
                              if (equippableComponent != null && equippableComponent.slot() == equipmentSlot) {
                                 int num2 = computeInt(stack);
                                 if (num2 > num) {
                                    num = num2;
                                    slot3 = slot4;
                                 }
                              }
                           }
                        }

                        if (slot3 != null) {
                           GuiComponent12.apply(screenHandler, slot3.id, 0, SlotActionType.QUICK_MOVE);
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

   public static EquipmentSlot computeEquipmentSlot(int i) {
      return switch (i) {
         case 5 -> EquipmentSlot.HEAD;
         case 6 -> EquipmentSlot.CHEST;
         case 7 -> EquipmentSlot.LEGS;
         case 8 -> EquipmentSlot.FEET;
         default -> null;
      };
   }

   public static int computeInt(ItemStack itemStack) {
      AttributeModifiersComponent attributeModifiersComponent = (AttributeModifiersComponent)itemStack.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      int num = itemStack.getMaxDamage() / 10;
      return attributeModifiersComponent == null ? num : num + attributeModifiersComponent.modifiers().size();
   }
}
