package kuro.mixin;

import kuro.ui.menu.MenuComponent5;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenMixin {
   @Inject(method = "method_25420", at = @At("HEAD"), cancellable = true)
   private void kuro$menuBackdrop(DrawContext drawContext, int i, int j, float f, CallbackInfo callbackInfo) {
      Screen screen2 = (Screen)(Object)this;
      if (MenuComponent5.matchesAlt(screen2)) {
         MenuComponent5.apply(screen2, drawContext, i, j);
         callbackInfo.cancel();
      }
   }
}
