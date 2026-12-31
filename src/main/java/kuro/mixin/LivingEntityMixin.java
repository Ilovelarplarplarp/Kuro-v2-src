package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kuro.core.io.IoComponent11;
import kuro.event.KuroEvent5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
   @ModifyExpressionValue(method = "method_6043", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_36454()F"))
   private float kuro$jumpBoostYaw(float f) {
      return (Object)this != MinecraftClient.getInstance().player ? f : IoComponent11.computeFloat(f);
   }

   @Inject(method = "method_5711", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_76773()V"))
   private void kuro$onKineticHit(CallbackInfo callbackInfo) {
      if ((Object)this == MinecraftClient.getInstance().player) {
         KuroEvent5.get();
      }
   }
}
