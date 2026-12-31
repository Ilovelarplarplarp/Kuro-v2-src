package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kuro.core.io.IoComponent11;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin3 {
   @ModifyExpressionValue(method = "method_5724", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_36454()F"))
   private float kuro$movementBasisYaw(float f) {
      return (Object)this != MinecraftClient.getInstance().player ? f : IoComponent11.computeFloat(f);
   }
}
