package kuro.mixin;

import kuro.module.render.RenderComponent11;
import kuro.module.render.RenderComponent14;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.command.RenderDispatcher;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin4 {
   @Shadow
   @Final
   private RenderDispatcher field_61734;
   @Shadow
   @Final
   private BufferBuilderStorage field_20948;

   @Inject(
      method = "method_3188",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_761;method_22710(Lnet/minecraft/class_9922;Lnet/minecraft/class_9779;ZLnet/minecraft/class_4184;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
         shift = Shift.AFTER
      )
   )
   private void kuro$atmosphere(CallbackInfo callbackInfo) {
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      if (RenderComponent11.check()) {
         RenderComponent11.apply(framebuffer, this.field_61734, this.field_20948);
      }

      RenderComponent14.apply(framebuffer);
   }
}
