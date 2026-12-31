package kuro.mixin;

import kuro.core.io.IoComponent12;
import kuro.core.io.IoComponent2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
   @ModifyVariable(method = "method_5872(DD)V", at = @At("HEAD"), ordinal = 0, argsOnly = true)
   private double kuro$zoomScaleTurnX(double d) {
      return (Object)this == MinecraftClient.getInstance().player && !IoComponent12.checkAlt() && IoComponent2.check() ? d * IoComponent2.getDouble() : d;
   }

   @ModifyVariable(method = "method_5872(DD)V", at = @At("HEAD"), ordinal = 1, argsOnly = true)
   private double kuro$zoomScaleTurnY(double d) {
      return (Object)this == MinecraftClient.getInstance().player && !IoComponent12.checkAlt() && IoComponent2.check() ? d * IoComponent2.getDouble() : d;
   }

   @Inject(method = "method_5872(DD)V", at = @At("HEAD"), cancellable = true)
   private void kuro$freeLookTurn(double d, double e, CallbackInfo callbackInfo) {
      if ((Object)this == MinecraftClient.getInstance().player) {
         if (IoComponent12.checkNext() && !IoComponent12.checkAlt()) {
            IoComponent12.apply(d, e);
            callbackInfo.cancel();
         }
      }
   }
}
