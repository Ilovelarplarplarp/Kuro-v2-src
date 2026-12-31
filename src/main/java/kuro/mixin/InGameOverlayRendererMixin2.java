package kuro.mixin;

import kuro.module.world.WorldComponent28;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererMixin2 {
   @Inject(method = "method_23070", at = @At("HEAD"), cancellable = true, require = 0)
   private static void kuro$noFire(CallbackInfo callbackInfo) {
      if (WorldComponent28.checkEx()) {
         callbackInfo.cancel();
      }
   }
}
