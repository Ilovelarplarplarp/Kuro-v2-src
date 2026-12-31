package kuro.mixin;

import kuro.core.cfg.CfgComponent13;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent5;
import kuro.module.render.RenderComponent2;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin2 {
   @Inject(method = "method_1523", at = @At("HEAD"))
   private void kuro$beginFrame(boolean bl, CallbackInfo callbackInfo) {
      KuroEvent5.updateMain();
   }

   @Inject(method = "method_1523", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_276;method_1237()V", shift = Shift.AFTER), require = 1)
   private void kuro$renderOverlay(boolean bl, CallbackInfo callbackInfo) {
      MinecraftClient minecraftClient = (MinecraftClient)(Object)this;
      if (minecraftClient.getWindow() != null) {
         float fVal = minecraftClient.getWindow().getScaledWidth();
         float fVal2 = minecraftClient.getWindow().getScaledHeight();
         if (KuroEvent2.REF.matches(CfgComponent13.class) && RenderComponent2.check()) {
            RenderComponent2.get().apply(fVal, fVal2, 1.0F, 1.0F);

            try {
               KuroEvent5.apply(null, minecraftClient.getRenderTickCounter());
            } finally {
               RenderComponent2.get().updateNext();
            }
         }
      }
   }
}
