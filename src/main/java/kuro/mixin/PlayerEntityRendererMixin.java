package kuro.mixin;

import kuro.input.InputComponent2;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
   @Inject(method = "method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V", at = @At("RETURN"))
   private void kuro$applyThirdPersonRotations(
      PlayerLikeEntity playerLikeEntity, PlayerEntityRenderState playerEntityRenderState, float f, CallbackInfo callbackInfo
   ) {
      if (playerLikeEntity instanceof AbstractClientPlayerEntity abstractClientPlayerEntity) {
         if (abstractClientPlayerEntity.isMainPlayer()) {
            if (InputComponent2.check()) {
               float fVal = InputComponent2.getFloatAlt();
               float fVal2 = InputComponent2.getFloat();
               float fVal3 = MathHelper.lerpAngleDegrees(f, abstractClientPlayerEntity.lastBodyYaw, abstractClientPlayerEntity.bodyYaw);
               playerEntityRenderState.relativeHeadYaw = MathHelper.wrapDegrees(fVal - fVal3);
               playerEntityRenderState.bodyYaw = fVal3;
               playerEntityRenderState.pitch = fVal2;
            }
         }
      }
   }
}
