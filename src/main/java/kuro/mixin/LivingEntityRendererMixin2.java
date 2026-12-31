package kuro.mixin;

import kuro.input.InputComponent11;
import kuro.render.gl.GlComponent8;
import kuro.render.gui.GuiComponent14;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin2 {
   @Unique
   private float kuro$originalYaw;
   @Unique
   private float kuro$originalYawO;
   @Unique
   private float kuro$originalPitch;
   @Unique
   private float kuro$originalPitchO;
   @Unique
   private float kuro$originalHeadYaw;
   @Unique
   private float kuro$originalHeadYawO;
   @Unique
   private float kuro$originalBodyYaw;
   @Unique
   private float kuro$originalBodyYawO;

   @Inject(method = "method_62355", at = @At("HEAD"))
   private void onExtractRenderStateHead(LivingEntity livingEntity, LivingEntityRenderState livingEntityRenderState, float f, CallbackInfo callbackInfo) {
      if (livingEntity == MinecraftClient.getInstance().player && InputComponent11.checkNext()) {
         float fVal = InputComponent11.getFloatEx();
         float fVal2 = InputComponent11.getFloatNext();
         float fVal3 = InputComponent11.getFloatExt();
         float fVal4 = InputComponent11.getFloat_10();
         this.kuro$originalYaw = livingEntity.getYaw();
         this.kuro$originalYawO = livingEntity.lastYaw;
         this.kuro$originalPitch = livingEntity.getPitch();
         this.kuro$originalPitchO = livingEntity.lastPitch;
         this.kuro$originalHeadYaw = livingEntity.headYaw;
         this.kuro$originalHeadYawO = livingEntity.lastHeadYaw;
         this.kuro$originalBodyYaw = livingEntity.bodyYaw;
         this.kuro$originalBodyYawO = livingEntity.lastBodyYaw;
         livingEntity.setYaw(fVal);
         livingEntity.lastYaw = fVal2;
         livingEntity.setPitch(fVal3);
         livingEntity.lastPitch = fVal4;
         livingEntity.headYaw = fVal;
         livingEntity.lastHeadYaw = fVal2;
         livingEntity.bodyYaw = InputComponent11.getFloat();
         livingEntity.lastBodyYaw = InputComponent11.getFloatCore();
      }
   }

   @Inject(method = "method_62355", at = @At("RETURN"))
   private void onExtractRenderStateReturn(LivingEntity livingEntity, LivingEntityRenderState livingEntityRenderState, float f, CallbackInfo callbackInfo) {
      if (livingEntity == MinecraftClient.getInstance().player && InputComponent11.checkNext()) {
         livingEntity.setYaw(this.kuro$originalYaw);
         livingEntity.lastYaw = this.kuro$originalYawO;
         livingEntity.setPitch(this.kuro$originalPitch);
         livingEntity.lastPitch = this.kuro$originalPitchO;
         livingEntity.headYaw = this.kuro$originalHeadYaw;
         livingEntity.lastHeadYaw = this.kuro$originalHeadYawO;
         livingEntity.bodyYaw = this.kuro$originalBodyYaw;
         livingEntity.lastBodyYaw = this.kuro$originalBodyYawO;
      }
   }

   @Inject(method = "method_24302", at = @At("RETURN"), cancellable = true)
   private void kuro$translucentRenderType(
      LivingEntityRenderState livingEntityRenderState, boolean bl, boolean bl2, boolean bl3, CallbackInfoReturnable<RenderLayer> callbackInfoReturnable
   ) {
      float fVal = GuiComponent14.computeFloat(livingEntityRenderState);
      if (fVal < 0.999F && fVal > 0.005F) {
         Identifier id = ((LivingEntityRenderer)(Object)this).getTexture(livingEntityRenderState);
         RenderLayer renderLayer = GlComponent8.computeRenderLayer(id);
         if (renderLayer != null) {
            callbackInfoReturnable.setReturnValue(renderLayer);
         }
      }
   }

   @Inject(
      method = "method_4054(Lnet/minecraft/class_10042;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void kuro$cullIfTooClose(
      LivingEntityRenderState livingEntityRenderState,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState,
      CallbackInfo callbackInfo
   ) {
      float fVal = GuiComponent14.computeFloat(livingEntityRenderState);
      if (fVal <= 0.005F) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_62484", at = @At("RETURN"), cancellable = true)
   private void kuro$cameraProximityFade(LivingEntityRenderState livingEntityRenderState, CallbackInfoReturnable<Integer> callbackInfoReturnable) {
      float fVal = GuiComponent14.computeFloat(livingEntityRenderState);
      if (fVal < 0.999F) {
         int num = (int)(fVal * 255.0F);
         int num2 = (Integer)callbackInfoReturnable.getReturnValue();
         callbackInfoReturnable.setReturnValue(num << 24 | num2 & 16777215);
      }
   }
}
