package kuro.mixin;

import kuro.ui.layout.LayoutComponent2;
import kuro.ui.theme.ThemeComponent19;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin5 {
   @Inject(method = "method_3192", at = @At("HEAD"))
   private void kuroUi$frameTime(CallbackInfo callbackInfo) {
      LayoutComponent2.updateAlt();
   }

   @Inject(method = "method_3192", at = @At("TAIL"))
   private void kuroUi$frameEnd(CallbackInfo callbackInfo) {
      ThemeComponent19.update();
   }
}
