package kuro.mixin;

import kuro.module.world.WorldComponent28;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public class WorldMixin {
   @Inject(method = "method_8430(F)F", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$noRain(CallbackInfoReturnable<Float> callbackInfoReturnable) {
      if ((Object)this instanceof ClientWorld && WorldComponent28.checkAlt()) {
         callbackInfoReturnable.setReturnValue(0.0F);
      }
   }

   @Inject(method = "method_8478(F)F", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$noThunder(CallbackInfoReturnable<Float> callbackInfoReturnable) {
      if ((Object)this instanceof ClientWorld && WorldComponent28.checkAlt()) {
         callbackInfoReturnable.setReturnValue(0.0F);
      }
   }
}
