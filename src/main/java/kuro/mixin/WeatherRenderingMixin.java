package kuro.mixin;

import kuro.render.particle.ParticleComponent2;
import net.minecraft.client.render.WeatherRendering;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WeatherRendering.class)
public class WeatherRenderingMixin {
   @Inject(method = "method_62320", at = @At("HEAD"), cancellable = true)
   private void kuro$hideVanillaWeather(CallbackInfo callbackInfo) {
      ParticleComponent2 particleComponent2 = ParticleComponent2.get();
      if (particleComponent2 != null && particleComponent2.check()) {
         callbackInfo.cancel();
      }
   }
}
