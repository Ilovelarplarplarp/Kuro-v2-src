package kuro.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import kuro.render.particle.ParticleComponent2;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.client.render.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public class FogRendererMixin {
   @Inject(
      method = "method_3211",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;getDevice()Lcom/mojang/blaze3d/systems/GpuDevice;")
   )
   private void kuro$whiteout(CallbackInfoReturnable<Vector4f> callbackInfoReturnable, @Local FogData fogData) {
      ParticleComponent2 particleComponent2 = ParticleComponent2.get();
      if (particleComponent2 != null) {
         particleComponent2.apply(fogData);
      }
   }
}
