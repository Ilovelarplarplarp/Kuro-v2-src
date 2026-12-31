package kuro.mixin;

import kuro.module.render.RenderComponent4;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin3 {
   @Inject(method = "method_62355(Lnet/minecraft/class_1309;Lnet/minecraft/class_10042;F)V", at = @At("TAIL"))
   private void kuro$deathState(LivingEntity livingEntity, LivingEntityRenderState livingEntityRenderState, float f, CallbackInfo callbackInfo) {
      RenderComponent4.Entry mapEntry = RenderComponent4.compute(livingEntity);
      ((RenderComponent4.Contract)livingEntityRenderState).kuro$death(mapEntry);
      if (mapEntry != null) {
         livingEntityRenderState.deathTime = 0.0F;
         livingEntityRenderState.hurt = false;
      }
   }

   @Inject(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At("HEAD")
   )
   private void kuro$deathBegin(
      LivingEntityRenderState livingEntityRenderState,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState,
      CallbackInfo callbackInfo
   ) {
      RenderComponent4.CQ = ((RenderComponent4.Contract)livingEntityRenderState).kuro$death();
   }

   @Inject(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At("RETURN")
   )
   private void kuro$deathEnd(
      LivingEntityRenderState livingEntityRenderState,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState,
      CallbackInfo callbackInfo
   ) {
      RenderComponent4.CQ = null;
   }

   @Inject(method = "method_23622(Lnet/minecraft/class_10042;F)I", at = @At("RETURN"), cancellable = true)
   private static void kuro$deathOverlay(LivingEntityRenderState livingEntityRenderState, float f, CallbackInfoReturnable<Integer> callbackInfoReturnable) {
      if (((RenderComponent4.Contract)livingEntityRenderState).kuro$death() != null) {
         callbackInfoReturnable.setReturnValue(1515847680);
      }
   }

   @Inject(method = "method_24302(Lnet/minecraft/class_10042;ZZZ)Lnet/minecraft/class_1921;", at = @At("RETURN"), cancellable = true)
   private void kuro$deathType(
      LivingEntityRenderState livingEntityRenderState, boolean bl, boolean bl2, boolean bl3, CallbackInfoReturnable<RenderLayer> callbackInfoReturnable
   ) {
      RenderComponent4.Entry mapEntry = ((RenderComponent4.Contract)livingEntityRenderState).kuro$death();
      if (mapEntry != null && callbackInfoReturnable.getReturnValue() != null) {
         callbackInfoReturnable.setReturnValue(
            (RenderLayer)RenderComponent4.computeObject(((LivingEntityRenderer)(Object)this).getTexture(livingEntityRenderState), mapEntry)
         );
      }
   }
}
