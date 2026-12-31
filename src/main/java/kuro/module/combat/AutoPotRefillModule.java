package kuro.module.combat;

import dev.kuroplus.api.GameplayService.InventorySwap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.module.registry.RegistryComponent3;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public final class AutoPotRefillModule extends RegistryComponent3 {
   public final WorldComponent3<AutoPotRefillModule.Mode> ref = new WorldComponent3<>("Mode", "Refill mode", AutoPotRefillModule.Mode.REF);
   public final WorldComponent8 refAlt = new WorldComponent8("Refill Buff Potions", true);
   public final WorldComponent7 refNext = new WorldComponent7("Delay", 0.0, 400.0, 10.0, 50.0, 5.0);
   public long longVal = System.nanoTime();

   public AutoPotRefillModule() {
      super("AutoPotRefill", "autopotrefill", RegistryMode.REF, "Moves potions to empty hotbar slots");
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public RegistryComponent3.Entry get() {
      if (!(GuiComponent18.computeScreen(this.mc) instanceof InventoryScreen inventoryScreen2)) {
         return null;
      } else {
         AutoPotRefillModule.Mode mode = this.ref.getEnum();
         int num = computeInt(inventoryScreen2);
         boolean flag = this.check();
         if (mode == AutoPotRefillModule.Mode.REFNext || num >= 9 && num <= 35 && (mode != AutoPotRefillModule.Mode.REFAlt || flag)) {
            PlayerScreenHandler playerScreenHandler = (PlayerScreenHandler)inventoryScreen2.getScreenHandler();
            ArrayList list = new ArrayList();

            for (int num2 = 0; num2 < 9; num2++) {
               if (this.mc.player.getInventory().getStack(num2).isEmpty()) {
                  list.add(num2);
               }
            }

            if (list.isEmpty()) {
               return null;
            }

            ArrayList list2 = new ArrayList();
            HashMap map2 = new HashMap();

            for (int num3 = 9; num3 < 45; num3++) {
               if (num3 >= 36 || mode == AutoPotRefillModule.Mode.REFNext || num3 == num) {
                  ItemStack stack = playerScreenHandler.getSlot(num3).getStack();
                  PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
                  if (stack.isOf(Items.SPLASH_POTION) && potionContentsComponent != null) {
                     ArrayList list3 = new ArrayList();
                     boolean flag2 = false;

                     for (StatusEffectInstance statusEffectInstance2 : potionContentsComponent.getEffects()) {
                        StatusEffect statusEffect = (StatusEffect)statusEffectInstance2.getEffectType().value();
                        if (statusEffect.isBeneficial()) {
                           if (GlComponent.matches(statusEffect)) {
                              flag2 = true;
                           } else {
                              statusEffectInstance2.getEffectType().getKey().ifPresent(registryKey -> list3.add(registryKey.getValue().toString()));
                           }
                        }
                     }

                     int num4 = num3 < 36 ? num3 : num3 - 36;
                     list2.add(Map.of("slot", num4, "healing", flag2, "buffs", list3.stream().distinct().limit(12L).toList()));
                     if (num3 < 36) {
                        map2.put(num3, stack.copy());
                     }
                  }
               }
            }

            if (map2.isEmpty()) {
               return null;
            }

            List list4 = this.mc
               .player
               .getStatusEffects()
               .stream()
               .flatMap(statusEffectInstance -> statusEffectInstance.getEffectType().getKey().stream())
               .map(registryKey -> registryKey.getValue().toString())
               .limit(36L)
               .toList();
            boolean flag3 = this.refAlt.getBoolean();
            WorldComponent7.Entry mapEntry = this.refNext.get();
            return new RegistryComponent3.Entry(
               Map.of(
                  "mode",
                  mode.name(),
                  "refillBuffs",
                  flag3,
                  "hovered",
                  num >= 9 && num <= 35 ? num : -1,
                  "shiftClick",
                  flag,
                  "emptyHotbar",
                  list,
                  "potions",
                  list2,
                  "activeBuffs",
                  list4,
                  "delayMin",
                  (int)mapEntry.valueAltAlt(),
                  "delayMax",
                  (int)mapEntry.getDouble(),
                  "elapsed",
                  Math.min(400L, TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.longVal))
               ),
               decision -> {
                  InventorySwap elem = decision.swap();
                  if (elem != null
                     && GuiComponent18.computeScreen(this.mc) == inventoryScreen2
                     && this.ref.getEnum() == mode
                     && this.refAlt.getBoolean() == flag3
                     && mapEntry.equals(this.refNext.get())
                     && map2.containsKey(elem.source())
                     && list.contains(elem.hotbar())
                     && ItemStack.areEqual((ItemStack)map2.get(elem.source()), playerScreenHandler.getSlot(elem.source()).getStack())
                     && this.mc.player.getInventory().getStack(elem.hotbar()).isEmpty()
                     && (mode == AutoPotRefillModule.Mode.REFNext || computeInt(inventoryScreen2) == elem.source())
                     && (mode != AutoPotRefillModule.Mode.REFAlt || this.check())) {
                     GuiComponent12.apply(playerScreenHandler, elem.source(), elem.hotbar(), SlotActionType.SWAP);
                     this.longVal = System.nanoTime();
                  }
               }
            );
         } else {
            return null;
         }
      }
   }

   public static int computeInt(InventoryScreen inventoryScreen) {
      Slot slot2 = GuiComponent18.computeSlot(inventoryScreen);
      return slot2 == null ? -1 : slot2.id;
   }

   public boolean check() {
      long longVal2 = this.mc.getWindow().getHandle();
      return GlComponent3.computeIntAlt(longVal2, 340) == 1 && GlComponent3.computeInt(longVal2, 0) == 1;
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }
}
