package kuro.mixin;

import kuro.module.world.WorldComponent28;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleManager.class)
public class ParticleManagerMixin {
   @Inject(method = "method_3058(Lnet/minecraft/class_703;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$noParticles(CallbackInfo callbackInfo) {
      if (WorldComponent28.checkSub()) {
         callbackInfo.cancel();
      }
   }
}
