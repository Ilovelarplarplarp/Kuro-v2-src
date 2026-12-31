package kuro.mixin;

import kuro.module.render.RenderComponent8;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin3 {
   @Inject(method = "method_72916(Lnet/minecraft/class_4587;Lnet/minecraft/class_11658;Lnet/minecraft/class_11659;)V", at = @At("TAIL"))
   private void kuro$spirits(
      MatrixStack matrixStack, WorldRenderState worldRenderState, OrderedRenderCommandQueue orderedRenderCommandQueue, CallbackInfo callbackInfo
   ) {
      RenderComponent8.apply(matrixStack, worldRenderState.cameraRenderState, orderedRenderCommandQueue);
   }
}
