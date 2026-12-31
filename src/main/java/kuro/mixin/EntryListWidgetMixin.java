package kuro.mixin;

import kuro.ui.menu.MenuComponent5;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.EntryListWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntryListWidget.class)
public class EntryListWidgetMixin {
   @Inject(method = "method_57715", at = @At("HEAD"), cancellable = true)
   private void kuro$menuListBackground(DrawContext drawContext, CallbackInfo callbackInfo) {
      if (MenuComponent5.matches(this)) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_57713", at = @At("HEAD"), cancellable = true)
   private void kuro$menuListSeparators(DrawContext drawContext, CallbackInfo callbackInfo) {
      if (MenuComponent5.matches(this)) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_44398", at = @At("HEAD"), cancellable = true)
   private void kuro$menuListSelection(CallbackInfo callbackInfo) {
      if (MenuComponent5.matches(this)) {
         callbackInfo.cancel();
      }
   }
}
