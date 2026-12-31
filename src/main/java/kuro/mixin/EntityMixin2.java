package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin2 {
   @ModifyExpressionValue(require = 0, method = "method_5724", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_36454()F"))
   private float neopathfinder$movementYaw(float f) {
      Float fObj = RotationManager.REF.getFloatExtra();
      return fObj != null ? fObj : f;
   }
}
