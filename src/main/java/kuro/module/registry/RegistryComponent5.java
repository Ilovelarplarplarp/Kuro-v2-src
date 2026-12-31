package kuro.module.registry;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent9;
import kuro.event.KuroEvent2;
import kuro.render.gui.DebugModule;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;

public final class RegistryComponent5 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public static final Set<String> SET = Set.of(
      "Scaffold",
      "Anchor",
      "AnchorMacro",
      "AutoCart",
      "AutoCrystal",
      "AutoDrain",
      "AutoElytra",
      "AutoMace",
      "AutoPot",
      "BreachSwap",
      "Grapple",
      "InstantLunge",
      "InstantShield",
      "KeyWindCharge",
      "KillAura",
      "MaceKiller",
      "MacePot",
      "MaceSwap",
      "PredictDoubleHand",
      "ShortWindCharge",
      "StunWeb",
      "SwapHit",
      "SwordBot",
      "CrystalAura",
      "SafeAnchor",
      "AutoPickaxe",
      "AutoTool",
      "InvItems",
      "TotemHand",
      "DiveBomb",
      "KeyPearlMacro",
      "PearlCatch",
      "AutoMine",
      "AutoTrap",
      "PatternBuilder"
   );
   public static final Map<RegistryComponent4, Integer> MAP = new WeakHashMap<>();
   public static int count = -1;
   public static int countAlt = -1;
   public static int countNext = -1;
   public static final List<Runnable> LIST = new CopyOnWriteArrayList<>();

   public static void applyAlt(RegistryComponent4 arg) {
      boolean flag = arg.getMain() == RegistryMode.REF;
      if (flag) {
         arg.refNext = new WorldComponent5(
            "Held Items",
            "Only run while holding one of these: sword, axe, mace, spear, bow, crossbow, trident, totem, shield, block, fist, or an item id. Empty = anything",
            ""
         );
         arg.refMain = new WorldComponent5("Hotbar Slots", "Only run on these slots, e.g. 1-3,5. Empty = any", "");
         arg.refNext.compute("Conditions");
         arg.refMain.compute("Conditions");
         arg.apply(arg.refNext, arg.refMain);
      }

      if (SET.contains(arg.getClass().getSimpleName()) && arg.computeMain("Return To") == null) {
         arg.refSub = new WorldComponent12("Return To", "Original", "Original", "Slot", "Item");
         arg.refExtra = new WorldComponent10("Return Slot", "Hotbar slot to go back to", 1.0, 1.0, 9.0, 1.0);
         arg.refCore = new WorldComponent5("Return Item", "Go back to the first slot holding this (same words as Held Items)", "sword");
         WorldComponent12 worldComponent12 = arg.refSub;
         arg.refExtra.compute(() -> worldComponent12.matches("Slot"));
         arg.refCore.compute(() -> worldComponent12.matches("Item"));
         arg.refSub.compute("Return");
         arg.refExtra.compute("Return");
         arg.refCore.compute("Return");
         arg.apply(arg.refSub, arg.refExtra, arg.refCore);
      }

      boolean flag2 = false;

      for (WorldComponent9 worldComponent9 : arg.getListNext()) {
         if (worldComponent9 instanceof WorldComponent10 worldComponent10 && matches(worldComponent10)) {
            flag2 = true;
         }
      }

      if (flag2) {
         arg.refAux = new WorldComponent10("Delay Variation", "Randomise every delay of this module by up to this many percent", 0.0, 0.0, 100.0, 5.0)
            .computeAlt("%");
         arg.refAux.compute("Timing");
         WorldComponent10 worldComponent102 = arg.refAux;

         for (WorldComponent9 worldComponent92 : arg.getListNext()) {
            if (worldComponent92 instanceof WorldComponent10 worldComponent103 && matches(worldComponent103)) {
               worldComponent103.apply(() -> worldComponent102.getDoubleMain() / 100.0);
            }
         }

         arg.apply(new WorldComponent9[]{arg.refAux});
      }
   }

   public static boolean matches(WorldComponent10 arg) {
      String str = arg.getTextAlt().toLowerCase(Locale.ROOT);
      return str.contains("delay") && !str.contains("variation");
   }

   public static RegistryComponent4 get() {
      return KuroEvent2.THREADLOCAL.get() instanceof RegistryComponent4 registryComponent4 ? registryComponent4 : null;
   }

   public static void update() {
      for (Runnable task : LIST) {
         try {
            task.run();
         } catch (RuntimeException err) {
            DebugModule.apply("Module sync failed", err);
         }
      }

      if (MC.player == null) {
         countNext = -1;
         countAlt = -1;
         count = -1;
      } else {
         int num = GuiComponent12.getInt();
         if (count == -1) {
            count = num;
         }

         if (num != countAlt && num != countNext) {
            count = num;
            MAP.clear();
         }

         countAlt = num;
      }
   }

   public static int getInt() {
      return count == -1 && MC.player != null ? GuiComponent12.getInt() : count;
   }

   public static int computeIntAlt(int i) {
      RegistryComponent4 registryComponent4 = get();
      if (registryComponent4 != null && MC.player != null) {
         int num = GuiComponent12.getInt();
         Integer numObj = MAP.get(registryComponent4);
         if (numObj == null) {
            if (i != num) {
               MAP.put(registryComponent4, num);
            }

            return computeInt(i);
         } else if (i != numObj) {
            return computeInt(i);
         } else {
            MAP.remove(registryComponent4);
            if (registryComponent4.refSub != null && !registryComponent4.refSub.matches("Original")) {
               int num2 = registryComponent4.refSub.matches("Slot") ? registryComponent4.refExtra.getDoubleMain().intValue() - 1 : computeInt(registryComponent4.refCore.getText());
               return computeInt(num2 >= 0 && num2 <= 8 ? num2 : i);
            } else {
               return computeInt(i);
            }
         }
      } else {
         return computeInt(i);
      }
   }

   public static int computeInt(int i) {
      countNext = i;
      return i;
   }

   public static void apply(RegistryComponent4 arg) {
      MAP.remove(arg);
   }

   public static boolean matches(RegistryComponent4 arg) {
      if (MC.player == null) {
         return true;
      } else {
         int num = getInt();
         if (arg.refMain != null && !matches(arg.refMain.getText(), num)) {
            return false;
         } else if (arg.refNext != null && !arg.refNext.getText().isBlank()) {
            ItemStack stack = num >= 0 && num <= 8 ? MC.player.getInventory().getStack(num) : MC.player.getMainHandStack();
            return matchesAlt(arg.refNext.getText(), stack);
         } else {
            return true;
         }
      }
   }

   public static boolean matches(String string, int i) {
      if (string != null && !string.isBlank()) {
         Set set = computeSet(string);
         return set.isEmpty() || set.contains(i + 1);
      } else {
         return true;
      }
   }

   public static Set<Integer> computeSet(String string) {
      HashSet set = new HashSet();

      for (String str : string.split("[,\\s]+")) {
         if (!str.isBlank()) {
            try {
               String[] strArr = str.split("-");
               int num = Integer.parseInt(strArr[0].trim());
               int num2 = strArr.length > 1 ? Integer.parseInt(strArr[1].trim()) : num;

               for (int num3 = Math.min(num, num2); num3 <= Math.max(num, num2); num3++) {
                  if (num3 >= 1 && num3 <= 9) {
                     set.add(num3);
                  }
               }
            } catch (NumberFormatException numberFormatException) {
            }
         }
      }

      return set;
   }

   public static boolean matchesAlt(String string, ItemStack itemStack) {
      for (String str : string.toLowerCase(Locale.ROOT).split("[,\\s]+")) {
         String str2 = str.trim();
         if (!str2.isEmpty() && matches(str2, itemStack)) {
            return true;
         }
      }

      return false;
   }

   public static boolean matches(String string, ItemStack itemStack) {
      return switch (string) {
         case "fist", "hand", "empty", "air" -> itemStack.isEmpty();
         case "sword", "swords" -> itemStack.isIn(ItemTags.SWORDS);
         case "axe", "axes" -> itemStack.isIn(ItemTags.AXES);
         case "pickaxe", "pickaxes" -> itemStack.isIn(ItemTags.PICKAXES);
         case "shovel" -> itemStack.isIn(ItemTags.SHOVELS);
         case "hoe" -> itemStack.isIn(ItemTags.HOES);
         case "spear", "spears" -> itemStack.isIn(ItemTags.SPEARS);
         case "mace" -> itemStack.isOf(Items.MACE);
         case "bow" -> itemStack.isOf(Items.BOW);
         case "crossbow" -> itemStack.isOf(Items.CROSSBOW);
         case "trident" -> itemStack.isOf(Items.TRIDENT);
         case "totem" -> itemStack.isOf(Items.TOTEM_OF_UNDYING);
         case "shield" -> itemStack.isOf(Items.SHIELD);
         case "block", "blocks" -> itemStack.getItem() instanceof BlockItem;
         default -> {
            if (itemStack.isEmpty()) {
               yield false;
            } else {
               Identifier id = Registries.ITEM.getId(itemStack.getItem());
               String str = id.getPath();
               yield string.equals(str) || string.equals(id.toString());
            }
         }
      };
   }

   public static int computeInt(String string) {
      if (MC.player != null && string != null && !string.isBlank()) {
         for (int num = 0; num < 9; num++) {
            if (matchesAlt(string, MC.player.getInventory().getStack(num))) {
               return num;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }
}
