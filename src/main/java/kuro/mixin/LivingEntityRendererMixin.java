package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import kuro.module.render.RenderComponent8;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
   @Inject(method = "method_24302(Lnet/minecraft/class_10042;ZZZ)Lnet/minecraft/class_1921;", at = @At("RETURN"), cancellable = true)
   private void kuro$spiritType(
      LivingEntityRenderState livingEntityRenderState, boolean bl, boolean bl2, boolean bl3, CallbackInfoReturnable<RenderLayer> callbackInfoReturnable
   ) {
      RenderComponent8.Entry mapEntry = RenderComponent8.compute(livingEntityRenderState);
      if (mapEntry != null) {
         callbackInfoReturnable.setReturnValue(
            (RenderLayer)RenderComponent8.computeObject(((LivingEntityRenderer)(Object)this).getTexture(livingEntityRenderState), mapEntry)
         );
      }
   }

   @ModifyExpressionValue(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_922;method_62483(Lnet/minecraft/class_10042;)Z")
   )
   private boolean kuro$spiritLayers(boolean bl, @Local(argsOnly = true) LivingEntityRenderState livingEntityRenderState) {
      return bl && RenderComponent8.compute(livingEntityRenderState) == null;
   }
}
