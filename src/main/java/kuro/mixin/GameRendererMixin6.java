package kuro.mixin;

import kuro.core.io.IoComponent13;
import kuro.core.io.IoComponent2;
import kuro.event.KuroEvent5;
import kuro.module.world.WorldComponent8;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin6 {
   @Inject(method = "method_3198", at = @At("HEAD"), cancellable = true)
   private void onBobHurt(MatrixStack matrixStack, float f, CallbackInfo callbackInfo) {
      if (IoComponent13.check()) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_3202", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$hideBlockOutline(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
      if (WorldComponent8.check()) {
         callbackInfoReturnable.setReturnValue(false);
      }
   }

   @Inject(method = "method_3188", at = @At("TAIL"))
   private void kuro$onRender3D(CallbackInfo callbackInfo) {
      try {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient.world != null && minecraftClient.gameRenderer != null) {
            float fVal = minecraftClient.getRenderTickCounter().getTickProgress(false);
            KuroEvent5.apply(fVal);
         }
      } catch (Throwable err) {
      }
   }

   @Inject(method = "method_3196", at = @At("RETURN"), cancellable = true)
   private void kuro$zoomFov(Camera camera, float f, boolean bl, CallbackInfoReturnable<Float> callbackInfoReturnable) {
      if (bl && !((GameRenderer)(Object)this).isRenderingPanorama() && IoComponent2.checkAlt()) {
         callbackInfoReturnable.setReturnValue((float)IoComponent2.computeDoubleAlt(((Float)callbackInfoReturnable.getReturnValue()).floatValue()));
      }
   }
}
