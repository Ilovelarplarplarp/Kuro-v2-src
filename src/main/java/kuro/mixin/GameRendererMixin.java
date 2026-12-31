package kuro.mixin;

import kuro.module.render.RenderComponent16;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.command.RenderDispatcher;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
   @Shadow
   @Final
   private RenderDispatcher field_61734;
   @Shadow
   @Final
   private BufferBuilderStorage field_20948;

   @Inject(method = "method_3172", at = @At("HEAD"))
   private void kuro$beginHandCapture(CallbackInfo callbackInfo) {
      if (RenderComponent16.check()) {
         this.flushQueued();
         RenderComponent16.apply(MinecraftClient.getInstance().getFramebuffer());
      }
   }

   @Inject(method = "method_3172", at = @At("RETURN"))
   private void kuro$endHandCapture(CallbackInfo callbackInfo) {
      if (RenderComponent16.Dv) {
         this.flushQueued();
         RenderComponent16.applyAlt(MinecraftClient.getInstance().getFramebuffer());
      }
   }

   private void flushQueued() {
      this.field_61734.render();
      this.field_20948.getEntityVertexConsumers().draw();
   }
}
