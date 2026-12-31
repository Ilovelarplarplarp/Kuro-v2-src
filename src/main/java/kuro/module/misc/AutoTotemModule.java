package kuro.module.misc;

import java.util.List;
import kuro.core.cfg.CfgComponent16;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent18;
import kuro.ui.notify.NotifyComponent;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class AutoTotemModule extends RegistryComponent4 {
   public static final int COUNT = 40;
   public static final int COUNTAlt = 9;
   public final WorldComponent12 ref = new WorldComponent12(
      "Mode",
      "How the totem leaves the inventory",
      AutoTotemModule.Mode3.REF.toString(),
      List.of(AutoTotemModule.Mode3.REF.toString(), AutoTotemModule.Mode3.REFAlt.toString(), AutoTotemModule.Mode3.REFNext.toString())
   );
   public final WorldComponent12 refAlt = new WorldComponent12(
      "Selection",
      "Which inventory slot to move from",
      AutoTotemModule.Mode2.REF.toString(),
      List.of(AutoTotemModule.Mode2.REF.toString(), AutoTotemModule.Mode2.REFAlt.toString())
   );
   public final WorldComponent8 refNext = new WorldComponent8("Auto Close", "Close the inventory again after a transfer", true);
   public final WorldComponent10 refMain = new WorldComponent10("Close Delay", "Milliseconds to wait before closing the inventory", 100.0, 0.0, 500.0, 25.0);
   public final WorldComponent10 refSub = new WorldComponent10("Silent Move Delay", "Milliseconds between silent transfers", 200.0, 0.0, 500.0, 25.0);
   public final WorldComponent8 refExtra = new WorldComponent8("Random Slot", "Pick a random matching slot instead of the first", false);
   public final WorldComponent10 refCore = new WorldComponent10("Delay", "Milliseconds between transfers", 100.0, 0.0, 500.0, 25.0);
   public final WorldComponent8 refAux = new WorldComponent8("Refill Hotbar", "Also keep a spare totem in a hotbar slot", true).get();
   public final WorldComponent10 ref_8 = new WorldComponent10("Slot to Refill Totem", "Preferred hotbar slot for the spare totem", 9.0, 1.0, 9.0, 1.0);
   public final WorldComponent8 ref_9 = new WorldComponent8(
      "Health Swap", "Hold a totem only while your health is low and put your offhand item back once you heal", false
   );
   public final WorldComponent10 ref_10 = new WorldComponent10(
      "Equip Below", "Swap a totem into your offhand at or below this health. Absorption is not counted", 8.0, 1.0, 19.0, 1.0
   );
   public final WorldComponent10 ref_11 = new WorldComponent10(
      "Restore Above", "Put the restore item back once your health is above this", 12.0, 1.0, 20.0, 1.0
   );
   public final WorldComponent12 ref_12 = new WorldComponent12(
      "Restore Item",
      "Previous puts back whatever the totem replaced, Shield always puts a shield back",
      AutoTotemModule.Mode.REF.toString(),
      List.of(AutoTotemModule.Mode.REF.toString(), AutoTotemModule.Mode.REFAlt.toString())
   );
   public Item item;
   public long longVal;
   public long longValAlt;
   public boolean flag;
   public int count = -1;
   public long longValNext;

   public AutoTotemModule() {
      super("Auto Totem", "Automatically equips a totem in your offhand", RegistryMode.REFExtra);
      this.refAlt.compute(() -> !this.checkAlt());
      this.refNext.compute(() -> !this.checkAlt());
      this.refMain.compute(() -> !this.checkAlt() && this.refNext.getBoolean());
      this.refSub.compute(this::checkAlt);
      this.refExtra.compute(() -> !this.checkAlt() && this.checkSub());
      this.ref_8.compute(() -> this.refAux.getBoolean());
      this.ref_10.compute(() -> this.ref_9.getBoolean());
      this.ref_11.compute(() -> this.ref_9.getBoolean());
      this.ref_12.compute(() -> this.ref_9.getBoolean());
      this.apply(
         this.ref,
         this.refAlt,
         this.refNext,
         this.refMain,
         this.refSub,
         this.refExtra,
         this.refCore,
         this.refAux,
         this.ref_8,
         this.ref_9,
         this.ref_10,
         this.ref_11,
         this.ref_12
      );
   }

   @Override
   public void update() {
      this.updateMain();
   }

   @Override
   public void updateAlt() {
      this.updateMain();
      if (this.mc.player != null) {
         if (this.flag) {
            this.updateCore();
         }

         this.applyAlt(Long.MAX_VALUE);
      }
   }

   public void updateMain() {
      this.item = null;
      this.longVal = 0L;
      this.longValAlt = 0L;
      this.flag = false;
      this.count = -1;
      this.longValNext = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (this.mc.player != null && this.mc.world != null && this.mc.interactionManager != null) {
            if (this.mc.player.isDead()) {
               this.updateMain();
            } else if (!MiscComponent.flag) {
               long longVal2 = System.currentTimeMillis();
               this.apply(longVal2);
               this.applyAlt(longVal2);
               if (this.flag && !(GuiComponent18.computeScreen(this.mc) instanceof InventoryScreen)) {
                  this.flag = false;
               }

               if (longVal2 >= this.longVal) {
                  Item item2 = this.getItem();
                  if (item2 != null) {
                     if (this.ref_9.getBoolean() && !this.matchesAlt(item2)) {
                        if (this.matches(item2)) {
                           return;
                        }
                     } else if (this.matchesMain(item2)) {
                        return;
                     }
                  }

                  if (this.refAux.getBoolean()) {
                     this.updateExtra();
                  }
               }
            }
         }
      }
   }

   public Item getItem() {
      ItemStack stack = this.mc.player.getOffHandStack();
      if (!this.ref_9.getBoolean()) {
         return stack.isOf(Items.TOTEM_OF_UNDYING) ? null : Items.TOTEM_OF_UNDYING;
      }

      if (this.check()) {
         if (!stack.isOf(Items.TOTEM_OF_UNDYING) && this.checkExt()) {
            if (!stack.isEmpty()) {
               this.item = stack.getItem();
            }

            return Items.TOTEM_OF_UNDYING;
         } else {
            return null;
         }
      } else {
         if (this.checkMain() && this.item != null && stack.isOf(this.item)) {
            this.item = null;
         }

         Item item2 = this.getItemAlt();
         if (item2 != null) {
            return item2;
         } else {
            return this.matches(stack) && this.checkExt() ? Items.TOTEM_OF_UNDYING : null;
         }
      }
   }

   public Item getItemAlt() {
      if (!this.checkMain()) {
         return null;
      }

      ItemStack stack = this.mc.player.getOffHandStack();
      if (!stack.isEmpty() && !stack.isOf(Items.TOTEM_OF_UNDYING)) {
         return null;
      }

      Item item2 = this.checkExtra() ? Items.SHIELD : this.item;
      return item2 != null && this.matchesNext(item2) ? item2 : null;
   }

   public boolean matches(ItemStack itemStack) {
      return itemStack.isOf(Items.TOTEM_OF_UNDYING) ? false : this.check() || itemStack.isEmpty() && this.getItemAlt() == null;
   }

   public boolean check() {
      return this.mc.player.getHealth() <= this.ref_10.getFloat();
   }

   public boolean checkMain() {
      return this.mc.player.getHealth() > Math.max(this.ref_11.getFloat(), this.ref_10.getFloat());
   }

   public boolean checkExt() {
      int num = GuiComponent12.getInt();

      for (int num2 = 0; num2 < 36; num2++) {
         if (num2 != num && this.mc.player.getInventory().getStack(num2).isOf(Items.TOTEM_OF_UNDYING)) {
            return true;
         }
      }

      return false;
   }

   public boolean matchesNext(Item item) {
      for (int num = 0; num < 36; num++) {
         if (this.mc.player.getInventory().getStack(num).isOf(item)) {
            return true;
         }
      }

      return false;
   }

   public boolean matches(Item item) {
      if (this.checkNext()) {
         return false;
      }

      if (item != Items.TOTEM_OF_UNDYING && this.mc.player.getMainHandStack().isOf(item)) {
         this.updateNext();
         return true;
      }

      int num = this.computeInt(item);
      if (num == -1) {
         return false;
      }

      this.count = GuiComponent12.getInt();
      GuiComponent12.applyAlt(num);
      this.updateNext();
      this.longValNext = System.currentTimeMillis() + Math.max(this.refCore.getLong(), 100L);
      return true;
   }

   public void applyAlt(long l) {
      if (this.longValNext != 0L && l >= this.longValNext) {
         this.longValNext = 0L;
         if (this.count >= 0) {
            GuiComponent12.applyAlt(this.count);
            this.count = -1;
         }
      }
   }

   public int computeInt(Item item) {
      if (GuiComponent18.matches(this.mc)) {
         return -1;
      }

      int num = GuiComponent12.getInt();

      for (int num2 = 0; num2 < 9; num2++) {
         if (num2 != num && this.mc.player.getInventory().getStack(num2).isOf(item)) {
            return num2;
         }
      }

      return -1;
   }

   public void updateNext() {
      if (this.mc.getNetworkHandler() != null) {
         this.mc.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
      }

      this.longVal = System.currentTimeMillis() + this.refCore.getLong();
      this.apply(this.mc.player.getMainHandStack().getItem());
   }

   public boolean checkNext() {
      return this.mc.player.isUsingItem() && this.mc.player.getActiveHand() == Hand.MAIN_HAND;
   }

   public boolean matchesAlt(Item item) {
      return this.computeInt(item) == -1 && (item == Items.TOTEM_OF_UNDYING || !this.mc.player.getMainHandStack().isOf(item));
   }

   public boolean matchesMain(Item item) {
      if (this.checkAlt()) {
         if (GuiComponent18.matches(this.mc)) {
            return false;
         }

         int num = this.computeInt(item, 40);
         if (num == -1) {
            return false;
         }

         this.apply(this.computeInt(num), 40);
         this.longVal = System.currentTimeMillis() + this.refSub.getLong();
         this.apply(item);
         return true;
      } else if (GuiComponent18.computeScreen(this.mc) instanceof InventoryScreen inventoryScreen2) {
         int num2 = this.computeInt(inventoryScreen2, item, 40);
         if (num2 == -1) {
            return false;
         }

         this.apply(num2, 40);
         this.longVal = System.currentTimeMillis() + this.refCore.getLong();
         this.apply(item);
         this.updateEx();
         return true;
      } else if (!this.checkAux() && this.computeInt(item, 40) != -1) {
         this.updateSub();
         return true;
      } else {
         return false;
      }
   }

   public void updateExtra() {
      int num = this.ref_8.getInt() - 1;
      if (num >= 0 && num < 9) {
         if (!this.mc.player.getInventory().getStack(num).isOf(Items.TOTEM_OF_UNDYING)) {
            if (this.checkExt()) {
               if (!this.checkAlt()) {
                  if (GuiComponent18.computeScreen(this.mc) instanceof InventoryScreen inventoryScreen2) {
                     int num2 = this.computeInt(inventoryScreen2, Items.TOTEM_OF_UNDYING, num);
                     if (num2 != -1) {
                        this.apply(num2, num);
                        this.longVal = System.currentTimeMillis() + this.refCore.getLong();
                        this.updateEx();
                     }
                  } else if (!this.checkAux() && this.computeInt(Items.TOTEM_OF_UNDYING, num) != -1) {
                     this.updateSub();
                  }
               } else if (!GuiComponent18.matches(this.mc)) {
                  int num3 = this.computeInt(Items.TOTEM_OF_UNDYING, num);
                  if (num3 != -1) {
                     this.apply(this.computeInt(num3), num);
                     this.longVal = System.currentTimeMillis() + this.refSub.getLong();
                  }
               }
            }
         }
      }
   }

   public int computeInt(Item item, int i) {
      int num = GuiComponent12.getInt();
      boolean flag2 = this.ref_9.getBoolean() && item == Items.TOTEM_OF_UNDYING;
      int num2 = -1;
      int num3 = 0;

      for (int num4 = 0; num4 < 36; num4++) {
         if ((!flag2 || num4 != num) && this.matches(num4, i) && this.mc.player.getInventory().getStack(num4).isOf(item)) {
            num3++;
            if (num2 == -1) {
               num2 = num4;
            }

            if (!this.refExtra.getBoolean()) {
               return num2;
            }
         }
      }

      if (num2 == -1) {
         return -1;
      }

      if (!this.refExtra.getBoolean()) {
         return num2;
      }

      int num5 = 1 + (int)(Math.random() * num3);

      for (int num6 = 0; num6 < 36; num6++) {
         if ((!flag2 || num6 != num) && this.matches(num6, i) && this.mc.player.getInventory().getStack(num6).isOf(item)) {
            if (--num5 == 0) {
               return num6;
            }
         }
      }

      return num2;
   }

   public int computeInt(InventoryScreen inventoryScreen, Item item, int i) {
      if (this.checkEx()) {
         Slot slot2 = GuiComponent18.computeSlot(inventoryScreen);
         if (slot2 != null && slot2.getStack().isOf(item)) {
            int num = ((PlayerScreenHandler)inventoryScreen.getScreenHandler()).slots.indexOf(slot2);
            if (num < 0) {
               return -1;
            } else {
               return slot2.inventory instanceof PlayerInventory && !this.matches(slot2.id, i) ? -1 : num;
            }
         } else {
            return -1;
         }
      } else {
         int num2 = this.computeInt(item, i);
         return num2 == -1 ? -1 : this.computeInt(num2);
      }
   }

   public boolean matches(int i, int j) {
      return i < 0 || i >= 36 ? false : j < 0 || j >= 9 || i != j;
   }

   public int computeInt(int i) {
      return i < 9 ? 36 + i : i;
   }

   public void apply(int i, int j) {
      PlayerScreenHandler playerScreenHandler2 = this.mc.player.playerScreenHandler;
      if (playerScreenHandler2 != null) {
         GuiComponent12.apply(playerScreenHandler2, i, j, SlotActionType.SWAP);
      }
   }

   public void updateSub() {
      GuiComponent18.apply(new InventoryScreen(this.mc.player));
      this.flag = true;
      this.longVal = System.currentTimeMillis() + this.refSub.getLong();
   }

   public void updateEx() {
      if (this.refNext.getBoolean()) {
         this.longValAlt = System.currentTimeMillis() + this.refMain.getLong();
      }
   }

   public void apply(long l) {
      if (this.longValAlt != 0L && l >= this.longValAlt) {
         this.longValAlt = 0L;
         if (GuiComponent18.computeScreen(this.mc) instanceof InventoryScreen) {
            this.updateCore();
         }
      }
   }

   public void updateCore() {
      this.flag = false;
      this.longValAlt = 0L;
      if (this.mc.player != null) {
         this.mc.player.closeHandledScreen();
      }
   }

   public boolean checkAlt() {
      return AutoTotemModule.Mode3.REFAlt.toString().equals(this.ref.getTextMain());
   }

   public boolean checkAux() {
      return AutoTotemModule.Mode3.REFNext.toString().equals(this.ref.getTextMain());
   }

   public boolean checkEx() {
      return AutoTotemModule.Mode2.REFAlt.toString().equals(this.refAlt.getTextMain());
   }

   public boolean checkSub() {
      return AutoTotemModule.Mode2.REF.toString().equals(this.refAlt.getTextMain());
   }

   public boolean checkExtra() {
      return AutoTotemModule.Mode.REFAlt.toString().equals(this.ref_12.getTextMain());
   }

   public void apply(Item item) {
      if (item == Items.TOTEM_OF_UNDYING) {
         NotifyComponent.applyNext("Auto Totem", "Swapped a totem into your offhand");
      } else {
         String str = new ItemStack(item).getName().getString();
         NotifyComponent.applyNext("Auto Totem", "Put your " + str + " back");
      }
   }

   public enum Mode {
      REF("Previous"),
      REFAlt("Shield");

      public final String text;

      Mode(String string2) {
         this.text = string2;
      }

      @Override
      public String toString() {
         return this.text;
      }
   }

   public enum Mode2 {
      REF("Automatic"),
      REFAlt("Hover");

      public final String text;

      Mode2(String string2) {
         this.text = string2;
      }

      @Override
      public String toString() {
         return this.text;
      }
   }

   public enum Mode3 {
      REF("Open Inventory"),
      REFAlt("Silent Open"),
      REFNext("Don't Open");

      public final String text;

      Mode3(String string2) {
         this.text = string2;
      }

      @Override
      public String toString() {
         return this.text;
      }
   }
}
