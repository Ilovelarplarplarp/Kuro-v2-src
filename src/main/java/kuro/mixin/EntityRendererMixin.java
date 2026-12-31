package kuro.mixin;

import kuro.core.io.IoComponent10;
import kuro.core.io.IoComponent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class EntityRendererMixin {
   @Inject(
      method = "method_3926(Lnet/minecraft/class_10017;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void kuro$customNameTags(
      EntityRenderState entityRenderState,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState,
      CallbackInfo callbackInfo
   ) {
      IoComponent10.Contract contract = IoComponent10.get();
      if (contract != null && contract.check()) {
         if (entityRenderState instanceof PlayerEntityRenderState playerEntityRenderState) {
            MinecraftClient minecraftClient = MinecraftClient.getInstance();
            if (minecraftClient.world != null && minecraftClient.player != null) {
               if (minecraftClient.world.getEntityById(playerEntityRenderState.id) instanceof PlayerEntity player2) {
                  if (contract.matches(player2, player2 == minecraftClient.player)) {
                     callbackInfo.cancel();
                  }
               }
            }
         }
      }
   }

   @Inject(method = "method_62354(Lnet/minecraft/class_1297;Lnet/minecraft/class_10017;F)V", at = @At("TAIL"))
   private void kuro$espOutline(Entity entity, EntityRenderState entityRenderState, float f, CallbackInfo callbackInfo) {
      int num = IoComponent6.outlineColor(entity);
      if (num != 0) {
         entityRenderState.outlineColor = num;
      }
   }
}
