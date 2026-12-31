package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin3 {
   @ModifyExpressionValue(require = 0, method = "method_6043", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_36454()F"))
   private float neopathfinder$jumpYaw(float f) {
      Float fObj = RotationManager.REF.getFloatExtra();
      return fObj != null ? fObj : f;
   }
}
