package kuro.mixin;

import kuro.module.misc.SkinProtectModule;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityMixin {
   @Inject(method = "method_52814", at = @At("HEAD"), cancellable = true)
   private void kuro$skinProtect(CallbackInfoReturnable<SkinTextures> callbackInfoReturnable) {
      if (SkinProtectModule.check() && ((AbstractClientPlayerEntity)(Object)this).isMainPlayer()) {
         callbackInfoReturnable.setReturnValue(SkinProtectModule.getSkinTextures());
      }
   }
}
