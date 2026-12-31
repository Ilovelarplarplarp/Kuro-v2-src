package kuro.mixin;

import kuro.render.gui.GuiComponent18;
import kuro.ui.menu.MenuComponent20;
import kuro.ui.menu.MenuComponent6;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
   protected TitleScreenMixin(Text text) {
      super(text);
   }

   @Inject(method = "method_25426", at = @At("TAIL"))
   private void kuro$backToKuroMenu(CallbackInfo callbackInfo) {
      if (!MenuComponent6.checkAlt()) {
         this.addDrawableChild(ButtonWidget.builder(Text.literal("Kuro+ menu"), buttonWidget -> {
            MenuComponent6.apply(false);
            GuiComponent18.apply(this.client, new MenuComponent20());
         }).dimensions(this.width - 8 - 80, 8, 80, 20).build());
      }
   }
}
