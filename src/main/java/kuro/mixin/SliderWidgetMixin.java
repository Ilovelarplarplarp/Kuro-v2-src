package kuro.mixin;

import kuro.ui.menu.MenuComponent5;
import net.minecraft.client.gui.widget.SliderWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SliderWidget.class)
public class SliderWidgetMixin {
   @Inject(method = "method_48579", at = @At("HEAD"), cancellable = true)
   private void kuro$menuSlider(CallbackInfo callbackInfo) {
      if (MenuComponent5.matches(this)) {
         callbackInfo.cancel();
      }
   }
}
