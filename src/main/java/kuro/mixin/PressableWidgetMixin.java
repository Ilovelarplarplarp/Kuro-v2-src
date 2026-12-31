package kuro.mixin;

import kuro.ui.menu.MenuComponent5;
import net.minecraft.client.font.DrawnTextConsumer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.PressableWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PressableWidget.class)
public class PressableWidgetMixin {
   @Inject(method = "method_75794", at = @At("HEAD"), cancellable = true)
   private void kuro$menuButtonSprite(DrawContext drawContext, CallbackInfo callbackInfo) {
      if (MenuComponent5.matches(this)) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_75793", at = @At("HEAD"), cancellable = true)
   private void kuro$menuButtonLabel(DrawnTextConsumer drawnTextConsumer, CallbackInfo callbackInfo) {
      if (MenuComponent5.matches(this)) {
         callbackInfo.cancel();
      }
   }
}
