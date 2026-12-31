package kuro.module.misc;

import kuro.core.cfg.CfgComponent16;
import kuro.core.io.IoComponent11;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent3;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.LingeringPotionItem;
import net.minecraft.item.PotionItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Identifier;

public final class InvItemsModule extends RegistryComponent4 {
   public final WorldComponent3<InvItemsModule.Mode> ref = new WorldComponent3<>("Item", "Item to move into the slot", InvItemsModule.Mode.REF);
   public final WorldComponent5 refAlt = new WorldComponent5("Custom Item", "Item registry name when Custom is selected", "minecraft:shield");
   public final WorldComponent10 refNext = new WorldComponent10("Slot", "Hotbar slot to move the item into (1-9)", 1.0, 1.0, 9.0, 1.0);
   public final WorldComponent8 refMain = new WorldComponent8("Use Item", "Right-click the item once after the swap (potions, pearls…)", false);
   public final WorldComponent8 refSub = new WorldComponent8("Auto Switch", "Select the target slot after swapping", true);
   public final WorldComponent8 refExtra = new WorldComponent8("Swap Back", "Put the item back when the key is released", true);
   public boolean flag = false;
   public int count = -1;
   public boolean flagAlt = false;

   public InvItemsModule() {
      super("InvItems", "Quickly moves useful items into your hotbar", RegistryMode.REFExtra);
      this.refAlt.compute(() -> this.ref.getEnum() == InvItemsModule.Mode.REF_17);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra);
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      this.flag = false;
      this.flagAlt = false;
      this.updateMain();
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (this.mc.player == null || this.mc.world == null) {
            this.flag = false;
            this.count = -1;
         } else if (!GuiComponent18.matches(this.mc)) {
            boolean flag2 = this.check();
            if (flag2 && !this.flag) {
               this.flag = true;
               this.flagAlt = false;
               this.updateNext();
            } else if (!flag2 && this.flag) {
               this.flag = false;
               this.updateMain();
            }

            MiscComponent.flag = this.flag;
         }
      }
   }

   public boolean check() {
      int num = this.getInt();
      return num != -1 && num != -1 ? GuiComponent3.matchesAlt(num) : this.check_36();
   }

   public void updateNext() {
      if (this.mc.player != null) {
         int num = this.refNext.getInt() - 1;
         if (num >= 0 && num <= 8) {
            if (!this.matches(this.mc.player.getInventory().getStack(num))) {
               int num2 = this.computeInt(num);
               if (num2 == -1) {
                  return;
               }

               GuiComponent12.updateExtra();
               IoComponent11.apply(2);
               GuiComponent12.apply(this.mc.player.playerScreenHandler, num2, num, SlotActionType.SWAP);
               this.count = num2;
            }

            if (this.refSub.getBoolean()) {
               GuiComponent12.applyAlt(num);
            }

            if (this.refMain.getBoolean() && !this.flagAlt) {
               this.flagAlt = true;
               GuiComponent3.apply(this.mc.options.useKey);
            }
         }
      }
   }

   public void updateMain() {
      MiscComponent.flag = false;
      if (this.mc.player != null && this.count != -1) {
         int num = this.refNext.getInt() - 1;
         if (num >= 0 && num <= 8) {
            if (this.refExtra.getBoolean()) {
               GuiComponent12.updateExtra();
               IoComponent11.apply(2);
               GuiComponent12.apply(this.mc.player.playerScreenHandler, this.count, num, SlotActionType.SWAP);
            }

            this.count = -1;
         }
      } else {
         this.count = -1;
      }
   }

   public int computeInt(int i) {
      if (this.mc.player == null) {
         return -1;
      }

      PlayerInventory playerInventory = this.mc.player.getInventory();

      for (int num = 0; num < 9; num++) {
         if (num != i && this.matches(playerInventory.getStack(num))) {
            return 36 + num;
         }
      }

      for (int num2 = 9; num2 < 36; num2++) {
         if (this.matches(playerInventory.getStack(num2))) {
            return num2;
         }
      }

      return -1;
   }

   public boolean matches(ItemStack itemStack) {
      if (itemStack != null && !itemStack.isEmpty()) {
         Item item2 = itemStack.getItem();

         return switch ((InvItemsModule.Mode)this.ref.getEnum()) {
            case REF -> item2 instanceof ShieldItem || itemStack.isOf(Items.SHIELD);
            case REFAlt -> itemStack.isIn(ItemTags.AXES);
            case REFNext -> itemStack.isIn(ItemTags.SWORDS);
            case REFMain -> itemStack.isOf(Items.MACE);
            case REFSub -> itemStack.isOf(Items.BOW);
            case REFExtra -> itemStack.isOf(Items.CROSSBOW);
            case REFCore -> itemStack.isOf(Items.TRIDENT);
            case REFAux -> itemStack.isOf(Items.GOLDEN_APPLE) || itemStack.isOf(Items.ENCHANTED_GOLDEN_APPLE);
            case REF_8 -> item2 instanceof EnderPearlItem || itemStack.isOf(Items.ENDER_PEARL);
            case REF_9 -> itemStack.isOf(Items.WIND_CHARGE);
            case REF_10 -> itemStack.isOf(Items.TOTEM_OF_UNDYING);
            case REF_11 -> item2 instanceof SplashPotionItem || item2 instanceof PotionItem || item2 instanceof LingeringPotionItem;
            case REF_12 -> itemStack.isOf(Items.COBWEB);
            case REF_13 -> itemStack.isOf(Items.OBSIDIAN);
            case REF_14 -> itemStack.isOf(Items.RESPAWN_ANCHOR);
            case REF_15 -> itemStack.isOf(Items.GLOWSTONE);
            case REF_16 -> itemStack.isOf(Items.END_CRYSTAL);
            case REF_17 -> {
               String str = this.refAlt.getText().trim().toLowerCase();
               if (str.isEmpty()) {
                  yield false;
               } else {
                  Identifier id = Registries.ITEM.getId(item2);
                  yield id.toString().equalsIgnoreCase(str) || id.getPath().equalsIgnoreCase(str);
               }
            }
         };
      } else {
         return false;
      }
   }

   public enum Mode {
      REF("Shield"),
      REFAlt("Axe"),
      REFNext("Sword"),
      REFMain("Mace"),
      REFSub("Bow"),
      REFExtra("Crossbow"),
      REFCore("Trident"),
      REFAux("Gapple"),
      REF_8("Ender Pearl"),
      REF_9("Wind Charge"),
      REF_10("Totem"),
      REF_11("Potion"),
      REF_12("Cobweb"),
      REF_13("Obsidian"),
      REF_14("Respawn Anchor"),
      REF_15("Glowstone"),
      REF_16("End Crystal"),
      REF_17("Custom");

      public final String text;

      Mode(String string2) {
         this.text = string2;
      }

      @Override
      public String toString() {
         return this.text;
      }
   }
}
