package kuro.mixin;

import kuro.ui.menu.MenuComponent5;
import net.minecraft.client.gui.widget.AbstractTextWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractTextWidget.class)
public class AbstractTextWidgetMixin {
   @Inject(method = "method_48579", at = @At("HEAD"), cancellable = true)
   private void kuro$menuTitle(CallbackInfo callbackInfo) {
      if (MenuComponent5.matches((ClickableWidget)(Object)this)) {
         callbackInfo.cancel();
      }
   }
}
