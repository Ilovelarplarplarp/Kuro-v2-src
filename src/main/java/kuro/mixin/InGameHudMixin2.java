package kuro.mixin;

import kuro.module.world.WorldComponent29;
import kuro.ui.screen.RegionmapModule;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = InGameHud.class, priority = 2000)
public class InGameHudMixin2 {
   @Inject(method = "method_1736(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V", at = @At("HEAD"), cancellable = true)
   private void kuro$hideVanillaCrosshair(DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
      if (WorldComponent29.check()) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_1753(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V", at = @At("TAIL"))
   private void kuro$hudOnTop(DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
      RegionmapModule.applyAlt(drawContext);
   }
}
