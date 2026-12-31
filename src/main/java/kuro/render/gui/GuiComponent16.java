package kuro.render.gui;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.component.type.ToolComponent;
import net.minecraft.component.type.AttributeModifiersComponent.Entry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.LingeringPotionItem;
import net.minecraft.item.PotionItem;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.potion.Potion;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.Slot;

public class GuiComponent16 {
   public static final MinecraftClient azb = MinecraftClient.getInstance();

   public static void apply(int i) {
      if (i >= 0 && i <= 8) {
         GuiComponent12.applyAlt(i);
      }
   }

   public static boolean matchesAlt(Predicate<ItemStack> predicate) {
      if (azb.player == null) {
         return false;
      }

      PlayerInventory playerInventory = azb.player.getInventory();

      for (int num = 0; num < 9; num++) {
         if (predicate.test(playerInventory.getStack(num))) {
            GuiComponent12.applyAlt(num);
            return true;
         }
      }

      return false;
   }

   public static boolean matches(Predicate<Item> predicate) {
      if (azb.player == null) {
         return false;
      }

      PlayerInventory playerInventory = azb.player.getInventory();

      for (int num = 0; num < 9; num++) {
         if (predicate.test(playerInventory.getStack(num).getItem())) {
            GuiComponent12.applyAlt(num);
            return true;
         }
      }

      return false;
   }

   public static boolean matches(Item item) {
      return matches(item2 -> item2 == item);
   }

   public static int getInt() {
      if (azb.player == null) {
         return -1;
      }

      PlayerInventory playerInventory = azb.player.getInventory();

      for (int num = 9; num < 36; num++) {
         if (playerInventory.getStack(num).getItem() == Items.TOTEM_OF_UNDYING) {
            return num;
         }
      }

      return -1;
   }

   public static int getIntAlt() {
      if (azb.player == null) {
         return -1;
      }

      PlayerInventory playerInventory = azb.player.getInventory();
      ArrayList list = new ArrayList();

      for (int num = 9; num < 36; num++) {
         if (playerInventory.getStack(num).getItem() == Items.TOTEM_OF_UNDYING) {
            list.add(num);
         }
      }

      return list.isEmpty() ? -1 : (Integer)list.get(new Random().nextInt(list.size()));
   }

   public static int computeInt(Item item) {
      return computeInt(item2 -> item2 == item);
   }

   public static int computeInt(Predicate<Item> predicate) {
      if (azb.player == null) {
         return 0;
      }

      PlayerInventory playerInventory = azb.player.getInventory();
      int num = 0;

      for (int num2 = 9; num2 < 36; num2++) {
         ItemStack stack = playerInventory.getStack(num2);
         if (predicate.test(stack.getItem())) {
            num += stack.getCount();
         }
      }

      return num;
   }

   public static boolean matches(RegistryEntry<StatusEffect> registryEntry, ItemStack itemStack) {
      if (!itemStack.isEmpty() && itemStack.getItem() instanceof SplashPotionItem) {
         PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.get(DataComponentTypes.POTION_CONTENTS);
         if (potionContentsComponent == null) {
            return false;
         }

         for (StatusEffectInstance statusEffectInstance : potionContentsComponent.getEffects()) {
            if (statusEffectInstance.getEffectType().equals(registryEntry)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static int computeInt(RegistryEntry<StatusEffect> registryEntry) {
      if (azb.player == null) {
         return -1;
      }

      PlayerInventory playerInventory = azb.player.getInventory();

      for (int num = 0; num < 9; num++) {
         if (matches(registryEntry, playerInventory.getStack(num))) {
            return num;
         }
      }

      return -1;
   }

   public static int computeIntAlt(RegistryEntry<StatusEffect> registryEntry) {
      if (azb.player == null) {
         return -1;
      }

      PlayerInventory playerInventory = azb.player.getInventory();

      for (int num = 9; num < 36; num++) {
         if (matches(registryEntry, playerInventory.getStack(num))) {
            return num;
         }
      }

      return -1;
   }

   public static int computeIntAlt(Predicate<RegistryEntry<Potion>> predicate) {
      if (azb.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         ItemStack stack = azb.player.getInventory().getStack(num);
         if (stack.getItem() == Items.SPLASH_POTION) {
            PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
            if (potionContentsComponent != null) {
               Optional opt = potionContentsComponent.potion();
               if (opt.isPresent() && predicate.test((RegistryEntry)opt.get())) {
                  return num;
               }
            }
         }
      }

      return -1;
   }

   public static int computeIntNext(Predicate<ItemStack> predicate) {
      if (azb.player == null) {
         return -1;
      }

      for (int num = 0; num < 9; num++) {
         if (predicate.test(azb.player.getInventory().getStack(num))) {
            return num;
         }
      }

      return -1;
   }

   public static boolean matchesNext(Predicate<RegistryEntry<Potion>> predicate) {
      if (azb.player == null) {
         return false;
      }

      ItemStack stack = azb.player.getOffHandStack();
      if (stack.getItem() != Items.SPLASH_POTION) {
         return false;
      }

      PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
      if (potionContentsComponent == null) {
         return false;
      }

      Optional opt = potionContentsComponent.potion();
      return opt.isPresent() && predicate.test((RegistryEntry)opt.get());
   }

   public static boolean matchesNext(ItemStack itemStack) {
      if (itemStack.isEmpty()) {
         return false;
      }

      Item item3 = itemStack.getItem();
      boolean flag = itemStack.isIn(ItemTags.SWORDS)
         || item3 == Items.WOODEN_SWORD
         || item3 == Items.STONE_SWORD
         || item3 == Items.IRON_SWORD
         || item3 == Items.GOLDEN_SWORD
         || item3 == Items.DIAMOND_SWORD
         || item3 == Items.NETHERITE_SWORD;
      return itemStack.get(DataComponentTypes.TOOL) != null || flag || computeEquipmentSlot(itemStack) != null;
   }

   public static boolean check() {
      if (azb.player == null) {
         return false;
      }

      for (int num = 0; num < 36; num++) {
         if (azb.player.getInventory().getStack(num).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public static List<Slot> computeList(HandledScreen<?> handledScreen) {
      ArrayList list = new ArrayList();

      for (Slot slot2 : handledScreen.getScreenHandler().slots) {
         if (!slot2.getStack().isEmpty() && slot2.inventory != azb.player.getInventory()) {
            list.add(slot2);
         }
      }

      return list;
   }

   public static int computeIntAlt(HandledScreen<?> handledScreen) {
      return handledScreen.getScreenHandler().slots.size() - 36;
   }

   public static int computeInt(HandledScreen<?> handledScreen) {
      int num = computeIntAlt(handledScreen);

      for (int num2 = 0; num2 < num; num2++) {
         if (((Slot)handledScreen.getScreenHandler().slots.get(num2)).getStack().isEmpty()) {
            return num2;
         }
      }

      return -1;
   }

   public static double computeDoubleAlt(ItemStack itemStack) {
      if (itemStack.isEmpty()) {
         return 0.0;
      }

      double dVal = 0.0;
      AttributeModifiersComponent attributeModifiersComponent = (AttributeModifiersComponent)itemStack.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      if (attributeModifiersComponent != null) {
         for (Entry mapEntry : attributeModifiersComponent.modifiers()) {
            if (mapEntry.attribute().matches(EntityAttributes.ATTACK_DAMAGE) || mapEntry.attribute().matches(EntityAttributes.ARMOR)) {
               dVal += mapEntry.modifier().value();
            } else if (mapEntry.attribute().matches(EntityAttributes.ARMOR_TOUGHNESS)) {
               dVal += mapEntry.modifier().value() * 0.5;
            }
         }
      }

      ToolComponent toolComponent = (ToolComponent)itemStack.get(DataComponentTypes.TOOL);
      if (toolComponent != null) {
         dVal += toolComponent.defaultMiningSpeed();
      }

      ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)itemStack.get(DataComponentTypes.ENCHANTMENTS);
      if (itemEnchantmentsComponent != null) {
         for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry mapEntry2 : itemEnchantmentsComponent.getEnchantmentEntries()) {
            dVal += mapEntry2.getIntValue() * 0.5;
         }
      }

      return dVal;
   }

   public static double computeDouble(ItemStack itemStack) {
      if (itemStack.isEmpty()) {
         return 0.0;
      }

      double dVal = 0.0;
      AttributeModifiersComponent attributeModifiersComponent = (AttributeModifiersComponent)itemStack.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      if (attributeModifiersComponent != null) {
         for (Entry mapEntry : attributeModifiersComponent.modifiers()) {
            if (mapEntry.attribute().matches(EntityAttributes.ARMOR)) {
               dVal += mapEntry.modifier().value();
            } else if (mapEntry.attribute().matches(EntityAttributes.ARMOR_TOUGHNESS)) {
               dVal += mapEntry.modifier().value() * 0.5;
            }
         }
      }

      ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)itemStack.get(DataComponentTypes.ENCHANTMENTS);
      if (itemEnchantmentsComponent != null) {
         for (it.unimi.dsi.fastutil.objects.Object2IntMap.Entry mapEntry2 : itemEnchantmentsComponent.getEnchantmentEntries()) {
            dVal += mapEntry2.getIntValue();
         }
      }

      return dVal;
   }

   public static EquipmentSlot computeEquipmentSlot(ItemStack itemStack) {
      if (itemStack.isEmpty()) {
         return null;
      }

      EquippableComponent equippableComponent = (EquippableComponent)itemStack.get(DataComponentTypes.EQUIPPABLE);
      if (equippableComponent == null) {
         return null;
      }

      EquipmentSlot equipmentSlot = equippableComponent.slot();
      return equipmentSlot.isArmorSlot() ? equipmentSlot : null;
   }

   public static boolean matches(ItemStack itemStack) {
      if (itemStack.isEmpty()) {
         return false;
      }

      Item item3 = itemStack.getItem();
      return item3 == Items.DIRT
         || item3 == Items.GRAVEL
         || item3 == Items.SAND
         || item3 == Items.COBBLESTONE
         || item3 == Items.NETHERRACK
         || item3 == Items.ROTTEN_FLESH
         || item3 == Items.POISONOUS_POTATO
         || item3 == Items.BONE
         || item3 == Items.STICK
         || item3 == Items.SPIDER_EYE
         || item3 == Items.STRING
         || item3 == Items.WHEAT_SEEDS;
   }

   public static boolean matchesAlt(ItemStack itemStack) {
      if (itemStack.isEmpty()) {
         return false;
      } else {
         Item item3 = itemStack.getItem();
         if (matches(itemStack)) {
            return false;
         } else {
            return !(item3 instanceof BlockItem)
                  && !(item3 instanceof PotionItem)
                  && !(item3 instanceof SplashPotionItem)
                  && !(item3 instanceof LingeringPotionItem)
                  && item3 != Items.GOLDEN_APPLE
                  && item3 != Items.ENCHANTED_GOLDEN_APPLE
                  && item3 != Items.ENDER_PEARL
                  && item3 != Items.ENDER_EYE
                  && item3 != Items.TOTEM_OF_UNDYING
                  && item3 != Items.WATER_BUCKET
                  && item3 != Items.TRIDENT
                  && item3 != Items.MACE
                  && item3 != Items.BOW
                  && item3 != Items.CROSSBOW
                  && item3 != Items.ARROW
                  && item3 != Items.ELYTRA
                  && item3 != Items.SHIELD
                  && item3 != Items.IRON_INGOT
                  && item3 != Items.DIAMOND
                  && item3 != Items.EMERALD
                  && item3 != Items.GOLD_INGOT
                  && item3 != Items.NETHERITE_INGOT
                  && item3 != Items.EXPERIENCE_BOTTLE
               ? computeDoubleAlt(itemStack) > 0.0 || computeEquipmentSlot(itemStack) != null
               : true;
         }
      }
   }
}
