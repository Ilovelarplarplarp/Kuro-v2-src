package kuro.mixin;

import kuro.ui.menu.MenuComponent5;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.GameMenuScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameMenuScreen.class)
public class GameMenuScreenMixin {
   @Inject(method = "extractBackground", at = @At("HEAD"), cancellable = true)
   private void kuro$menuBackdrop(DrawContext drawContext, int i, int j, float f, CallbackInfo callbackInfo) {
      GameMenuScreen gameMenuScreen = (GameMenuScreen)(Object)this;
      if (gameMenuScreen.shouldShowMenu() && MenuComponent5.matchesAlt(gameMenuScreen)) {
         MenuComponent5.apply(gameMenuScreen, drawContext, i, j);
         callbackInfo.cancel();
      }
   }
}
