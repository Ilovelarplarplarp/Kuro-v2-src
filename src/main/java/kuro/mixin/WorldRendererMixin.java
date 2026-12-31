package kuro.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import kuro.render.gui.GuiComponent30;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.memory.ObjectAllocator;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
abstract class WorldRendererMixin {
   @Inject(method = "method_22710", at = @At("HEAD"))
   private void kuro$captureMatrices(
      ObjectAllocator objectAllocator,
      RenderTickCounter renderTickCounter,
      boolean bl,
      Camera camera,
      Matrix4f matrix4f,
      Matrix4f matrix4f2,
      Matrix4f matrix4f3,
      GpuBufferSlice gpuBufferSlice,
      Vector4f vector4f,
      boolean bl2,
      CallbackInfo callbackInfo
   ) {
      GuiComponent30.apply(matrix4f, matrix4f2, camera.getCameraPos());
   }
}
