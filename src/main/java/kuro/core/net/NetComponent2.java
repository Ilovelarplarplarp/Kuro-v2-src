package kuro.core.net;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;

public final class NetComponent2 {
   public static int computeIntAlt(PlayerInventory playerInventory) {
      int num = -1;

      for (int num2 = 0; num2 < 9; num2++) {
         ItemStack stack = playerInventory.getStack(num2);
         if (stack.isOf(Items.GOLDEN_APPLE)) {
            return num2;
         }

         if (num == -1 && stack.isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
            num = num2;
         }
      }

      return num;
   }

   public static int computeInt(PlayerInventory playerInventory) {
      int num = -1;
      int num2 = 0;

      for (int num3 = 0; num3 < 9; num3++) {
         ItemStack stack = playerInventory.getStack(num3);
         if (!stack.isEmpty() && !matches(stack) && !matchesAlt(stack)) {
            FoodComponent foodComponent = (FoodComponent)stack.get(DataComponentTypes.FOOD);
            if (foodComponent != null && foodComponent.nutrition() > num2) {
               num2 = foodComponent.nutrition();
               num = num3;
            }
         }
      }

      return num;
   }

   public static int computeInt(PlayerInventory playerInventory, RegistryEntry<StatusEffect> registryEntry) {
      int num = -1;

      for (int num2 = 0; num2 < 9; num2++) {
         ItemStack stack = playerInventory.getStack(num2);
         boolean flag = stack.isOf(Items.SPLASH_POTION);
         if ((flag || stack.isOf(Items.POTION)) && matches(stack, registryEntry)) {
            if (flag) {
               return num2;
            }

            if (num == -1) {
               num = num2;
            }
         }
      }

      return num;
   }

   public static int computeInt(PlayerInventory playerInventory, Item item) {
      for (int num = 0; num < 9; num++) {
         if (playerInventory.getStack(num).isOf(item)) {
            return num;
         }
      }

      return -1;
   }

   public static boolean matches(ItemStack itemStack) {
      return itemStack.isOf(Items.GOLDEN_APPLE) || itemStack.isOf(Items.ENCHANTED_GOLDEN_APPLE);
   }

   public static boolean matchesAlt(ItemStack itemStack) {
      return itemStack.isOf(Items.ROTTEN_FLESH)
         || itemStack.isOf(Items.SPIDER_EYE)
         || itemStack.isOf(Items.POISONOUS_POTATO)
         || itemStack.isOf(Items.PUFFERFISH)
         || itemStack.isOf(Items.CHICKEN)
         || itemStack.isOf(Items.CHORUS_FRUIT)
         || itemStack.isOf(Items.SUSPICIOUS_STEW)
         || itemStack.isOf(Items.HONEY_BOTTLE);
   }

   public static boolean matches(ItemStack itemStack, RegistryEntry<StatusEffect> registryEntry) {
      PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.get(DataComponentTypes.POTION_CONTENTS);
      if (potionContentsComponent == null) {
         return false;
      }

      boolean flag = false;

      for (StatusEffectInstance statusEffectInstance : potionContentsComponent.getEffects()) {
         if (!((StatusEffect)statusEffectInstance.getEffectType().value()).isBeneficial()) {
            return false;
         }

         if (statusEffectInstance.getEffectType().equals(registryEntry)) {
            flag = true;
         }
      }

      return flag;
   }
}
