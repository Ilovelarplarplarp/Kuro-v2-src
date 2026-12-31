package kuro.mixin;

import kuro.module.world.WorldComponent28;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
   @Inject(method = "method_55803", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$noScoreboard(CallbackInfo callbackInfo) {
      if (WorldComponent28.checkAux()) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_55801", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$noTitle(CallbackInfo callbackInfo) {
      if (WorldComponent28.checkMain()) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_55800", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$noHotbarText(CallbackInfo callbackInfo) {
      if (WorldComponent28.check()) {
         callbackInfo.cancel();
      }
   }
}
