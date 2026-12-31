package kuro.mixin;

import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin2 {
   @Inject(require = 0, method = "method_5773", at = @At("RETURN"))
   private void neopathfinder$applyVisibleRotation(CallbackInfo callbackInfo) {
      if ((Object)this instanceof ClientPlayerEntity player) {
         RotationManager.applyAlt(player);
      }
   }

   @ModifyVariable(require = 0, method = "method_6031", at = @At("HEAD"), argsOnly = true)
   private float neopathfinder$bodyYaw(float f) {
      Float fObj = RotationManager.getFloatAux();
      return fObj != null ? fObj : f;
   }

   @Redirect(require = 0, method = "method_6031", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_36454()F"))
   private float neopathfinder$headYaw(LivingEntity livingEntity) {
      Float fObj = RotationManager.getFloatNext();
      return fObj != null ? fObj : livingEntity.getYaw();
   }
}
