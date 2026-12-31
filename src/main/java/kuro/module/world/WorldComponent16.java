package kuro.module.world;

import kuro.core.cfg.CfgComponent13;
import kuro.event.KuroEvent6;
import kuro.mixin.HandledScreenAccessor;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent18;
import kuro.ui.menu.MenuScreen;
import kuro.ui.screen.ScreenComponent28;
import kuro.ui.screen.ScreenScreen2;
import kuro.ui.screen.ScreenScreen3;
import kuro.ui.theme.ThemeScreen;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Arm;

public class WorldComponent16 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent8 ref = new kuro.core.world.WorldComponent8("Hotbar", "Cover hotbar slots on HUD and in containers", true);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8(
      "Inventory", "Cover all slots in opened inventories and chests", true
   );
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8(
      "Skin Showcase", "Cover the player character preview in inventory", true
   );
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8(
      "Carried Item", "Cover item currently dragged with mouse cursor", true
   );
   public final kuro.core.world.WorldComponent8 refSub = new kuro.core.world.WorldComponent8(
      "Hide Tooltips", "Hide item tooltips when hovering over protected slots", true
   );
   public final kuro.core.world.WorldComponent8 refExtra = new kuro.core.world.WorldComponent8("Rounded", "Slightly round the corners of slot covers", true);
   public final kuro.core.world.WorldComponent10 refCore = new kuro.core.world.WorldComponent10(
      "Corner Radius", "Corner roundness for slot covers", 2.0, 0.0, 8.0, 1.0
   );
   public int count = 0;

   public WorldComponent16() {
      super("Inventory Protect", "Covers inventory slots, hotbar, and skin showcase with streamer protect image", RegistryMode.REFAlt);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore);
   }

   public boolean check() {
      return this.check_36() && this.refAlt.getBoolean() && this.refSub.getBoolean();
   }

   @Override
   public void updateAlt() {
   }

   @KuroEvent6
   public void apply(CfgComponent13 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.getWindow() != null) {
         Screen screen2 = GuiComponent18.computeScreen(this.mc);
         if (!(screen2 instanceof ThemeScreen)
            && !(screen2 instanceof ScreenScreen3)
            && !(screen2 instanceof MenuScreen)
            && !(screen2 instanceof ScreenComponent28)
            && !(screen2 instanceof ScreenScreen2)) {
            if (this.count == 0) {
               this.count = WidgetComponent6.computeInt("/assets/kuroplus/textures/protect.png");
               if (this.count == 0) {
                  this.count = WidgetComponent6.computeInt("assets/kuroplus/textures/protect.png");
               }
            }

            float fVal = this.refExtra.getBoolean() ? this.refCore.getDoubleMain().floatValue() : 0.0F;
            if (screen2 instanceof HandledScreen handledScreen) {
               HandledScreenAccessor handledScreenAccessor = (HandledScreenAccessor)handledScreen;
               int num = handledScreenAccessor.getLeftPos();
               int num2 = handledScreenAccessor.getTopPos();
               if (this.refAlt.getBoolean()) {
                  for (Slot slot2 : handledScreen.getScreenHandler().slots) {
                     if (slot2.isEnabled()) {
                        float fVal2 = num + slot2.x;
                        float fVal3 = num2 + slot2.y;
                        this.apply(fVal2, fVal3, 16.0F, 16.0F, fVal);
                     }
                  }
               }

               if (this.refNext.getBoolean() && screen2 instanceof InventoryScreen) {
                  float fVal4 = num + 26.0F;
                  float fVal5 = num2 + 8.0F;
                  float fVal6 = 49.0F;
                  float fVal7 = 70.0F;
                  float fVal8 = this.refExtra.getBoolean() ? Math.min(fVal + 1.0F, 4.0F) : 0.0F;
                  if (fVal8 > 0.0F) {
                     WidgetComponent6.applyAlt(fVal4, fVal5, fVal6, fVal7, fVal8, -16777216);
                  } else {
                     WidgetComponent6.applyAlt(fVal4, fVal5, fVal6, fVal7, -16777216);
                  }

                  float fVal9 = fVal6;
                  float fVal10 = fVal5 + (fVal7 - fVal9) / 2.0F;
                  this.apply(fVal4, fVal10, fVal9, fVal9, fVal8);
               }

               if (this.refMain.getBoolean()) {
                  ItemStack stack = handledScreen.getScreenHandler().getCursorStack();
                  if (stack != null && !stack.isEmpty()) {
                     double dVal = this.mc.getWindow().getScaledWidth();
                     double dVal2 = this.mc.getWindow().getScaledHeight();
                     double dVal3 = this.mc.mouse.getX() * dVal / this.mc.getWindow().getWidth();
                     double dVal4 = this.mc.mouse.getY() * dVal2 / this.mc.getWindow().getHeight();
                     this.apply((float)dVal3 - 8.0F, (float)dVal4 - 8.0F, 16.0F, 16.0F, fVal);
                  }
               }
            }

            if (this.ref.getBoolean() && !(screen2 instanceof HandledScreen)) {
               float fVal11 = this.mc.getWindow().getScaledWidth();
               float fVal12 = this.mc.getWindow().getScaledHeight();
               float fVal13 = (fVal11 - 182.0F) / 2.0F;
               float fVal14 = fVal12 - 22.0F;

               for (int num3 = 0; num3 < 9; num3++) {
                  float fVal15 = fVal13 + 3.0F + num3 * 20.0F;
                  float fVal16 = fVal14 + 3.0F;
                  this.apply(fVal15, fVal16, 16.0F, 16.0F, fVal);
               }

               if (this.mc.player != null && !this.mc.player.getOffHandStack().isEmpty()) {
                  boolean flag = this.mc.player.getMainArm() == Arm.LEFT;
                  float fVal17 = flag ? fVal13 + 182.0F + 2.0F : fVal13 - 29.0F;
                  float fVal18 = fVal12 - 23.0F;
                  this.apply(fVal17 + 3.0F, fVal18 + 3.0F, 16.0F, 16.0F, fVal);
               }
            }
         }
      }
   }

   public void apply(float f, float g, float h, float i, float j) {
      if (this.count != 0) {
         WidgetComponent6.apply(this.count, f, g, h, i, 0.0F, 0.0F, 1.0F, 1.0F, j, 1.0F);
      } else {
         if (j > 0.0F) {
            WidgetComponent6.applyAlt(f, g, h, i, j, -16777216);
         } else {
            WidgetComponent6.applyAlt(f, g, h, i, -16777216);
         }

         WidgetComponent6.apply("K+", f + h * 0.5F, g + i * 0.5F, Math.max(7.0F, h * 0.55F), -1, 18);
      }
   }
}
