package kuro.module.misc;

import kuro.core.cfg.CfgComponent16;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent16;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public final class InvTotemModule extends RegistryComponent4 {
   public final WorldComponent3<InvTotemModule.Mode> ref = new WorldComponent3<>("Mode", "Pattern mode for toteming", InvTotemModule.Mode.REF);
   public final WorldComponent10 refAlt = new WorldComponent10("Delay", "Delay before equipping totem", 0.0, 0.0, 20.0, 1.0);
   public final WorldComponent8 refNext = new WorldComponent8("Hotbar", "Equip totem into hotbar as well", true);
   public final WorldComponent10 refMain = new WorldComponent10("Totem Slot", "Preferred hotbar slot for totem", 1.0, 1.0, 9.0, 1.0);
   public final WorldComponent8 refSub = new WorldComponent8("Auto Switch", "Switch to totem slot inside inventory", false);
   public final WorldComponent8 refExtra = new WorldComponent8("Force Totem", "Replace non-totem item in preferred slot", false);
   public final WorldComponent8 refCore = new WorldComponent8("Auto Open", "Automatically open and close inventory", false);
   public final WorldComponent8 refAux = new WorldComponent8("Silent", "Swap totem without opening the inventory screen", false);
   public final WorldComponent10 ref_8 = new WorldComponent10("Stay Open For", "Ticks to stay open after toteming", 0.0, 0.0, 20.0, 1.0);
   public static boolean flag = false;
   public int count = -1;
   public int countAlt = -1;
   public boolean flagAlt = false;

   public InvTotemModule() {
      super("Inv Totem", "Moves totems into your offhand directly from your inventory", RegistryMode.REFExtra);
      this.refAux.compute(() -> this.refCore.getBoolean());
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
   }

   @Override
   public void update() {
      super.update();
      this.count = -1;
      this.countAlt = -1;
      this.flagAlt = this.refAux.getBoolean();
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      this.count = -1;
      this.countAlt = -1;
   }

   @KuroEvent6
   public void apply(CfgComponent16 arg) {
      if (arg.get() == CfgComponent16.Mode.REF) {
         if (this.mc.player != null) {
            if (!flag && !MiscComponent.flag) {
               if (!this.refCore.getBoolean() && this.refAux.getBoolean()) {
                  this.refAux.apply(false);
               }

               boolean flag2 = this.refCore.getBoolean() && this.refAux.getBoolean();
               if (flag2 != this.flagAlt) {
                  this.flagAlt = flag2;
                  this.count = -1;
                  this.countAlt = -1;
               }

               if (flag2) {
                  this.updateNext();
               } else {
                  this.updateMain();
               }
            }
         }
      }
   }

   public void updateNext() {
      if (GuiComponent18.matches(this.mc)) {
         this.count = -1;
         this.countAlt = -1;
      } else if (!this.checkAlt()) {
         this.count = -1;
         this.countAlt = -1;
      } else {
         this.apply(this.mc.player.playerScreenHandler);
      }
   }

   public void updateMain() {
      if (this.refCore.getBoolean() && !GuiComponent18.matches(this.mc) && this.checkAlt()) {
         GuiComponent18.apply(this.mc, new GuiScreen(this.mc.player));
      }

      if (!(GuiComponent18.computeScreen(this.mc) instanceof InventoryScreen)) {
         this.count = -1;
         this.countAlt = -1;
      } else {
         this.apply(((InventoryScreen)GuiComponent18.computeScreen(this.mc)).getScreenHandler());
         if (this.refCore.getBoolean() && this.check()) {
            if (this.countAlt == -1) {
               this.countAlt = this.ref_8.getDoubleMain().intValue();
            }

            if (this.countAlt > 0) {
               this.countAlt--;
               return;
            }

            if (GuiComponent18.computeScreen(this.mc) != null) {
               GuiComponent18.computeScreen(this.mc).close();
            }

            this.countAlt = -1;
         }
      }
   }

   public void apply(ScreenHandler screenHandler) {
      if (this.count == -1) {
         this.count = this.refAlt.getDoubleMain().intValue();
      }

      if (this.count > 0) {
         this.count--;
      } else {
         PlayerInventory playerInventory = this.mc.player.getInventory();
         if (this.refSub.getBoolean()) {
            GuiComponent12.applyAlt(this.refMain.getDoubleMain().intValue() - 1);
         }

         if (!this.mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            int num = this.ref.getEnum() == InvTotemModule.Mode.REF ? GuiComponent16.getInt() : GuiComponent16.getIntAlt();
            if (num != -1) {
               GuiComponent12.apply(screenHandler, num, 40, SlotActionType.SWAP);
               return;
            }
         }

         if (this.refNext.getBoolean()) {
            int num2 = this.refMain.getDoubleMain().intValue() - 1;
            ItemStack stack = playerInventory.getStack(num2);
            if (stack.isEmpty() || this.refExtra.getBoolean() && !stack.isOf(Items.TOTEM_OF_UNDYING)) {
               int num3 = this.ref.getEnum() == InvTotemModule.Mode.REF ? GuiComponent16.getInt() : GuiComponent16.getIntAlt();
               if (num3 != -1) {
                  GuiComponent12.apply(screenHandler, num3, num2, SlotActionType.SWAP);
                  return;
               }
            }
         }
      }
   }

   public boolean check() {
      if (this.mc.player == null) {
         return false;
      } else {
         return this.refNext.getBoolean()
            ? this.mc.player.getInventory().getStack(this.refMain.getDoubleMain().intValue() - 1).isOf(Items.TOTEM_OF_UNDYING)
               && this.mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
               && GuiComponent18.computeScreen(this.mc) instanceof GuiScreen
            : this.mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) && GuiComponent18.computeScreen(this.mc) instanceof GuiScreen;
      }
   }

   public boolean checkAlt() {
      if (this.mc.player == null) {
         return false;
      } else {
         return this.refNext.getBoolean()
            ? (
                  !this.mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
                     || !this.mc.player.getInventory().getStack(this.refMain.getDoubleMain().intValue() - 1).isOf(Items.TOTEM_OF_UNDYING)
               )
               && !(GuiComponent18.computeScreen(this.mc) instanceof GuiScreen)
               && GuiComponent16.computeInt(item -> item == Items.TOTEM_OF_UNDYING) != 0
            : !this.mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
               && !(GuiComponent18.computeScreen(this.mc) instanceof GuiScreen)
               && GuiComponent16.computeInt(item -> item == Items.TOTEM_OF_UNDYING) != 0;
      }
   }

   public enum Mode {
      REF,
      REFAlt;
   }
}
