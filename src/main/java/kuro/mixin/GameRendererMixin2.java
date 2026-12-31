package kuro.mixin;

import kuro.ui.theme.ThemeComponent15;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin2 {
   @Inject(method = "method_57796", at = @At("HEAD"))
   private void kuro$backdropBlur(CallbackInfo callbackInfo) {
      ThemeComponent15.checkCore();
   }
}
