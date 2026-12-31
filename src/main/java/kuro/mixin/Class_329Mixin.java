package kuro.mixin;

import kuro.render.gui.GuiComponent18;
import kuro.ui.screen.ScreenScreen2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/class_329")
public abstract class Class_329Mixin {
   @Inject(method = "method_1753", at = @At("HEAD"), cancellable = true)
   private void kuro$overview(CallbackInfo callbackInfo) {
      if (GuiComponent18.getScreen() instanceof ScreenScreen2) {
         callbackInfo.cancel();
      }
   }
}
