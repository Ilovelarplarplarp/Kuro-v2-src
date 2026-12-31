package kuro.module.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.OptionalInt;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.ShaderLoader;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;

public final class RenderComponent6 {
   public static boolean DW;

   public static GpuTextureView computeGpuTextureView(RenderComponent6.Entry arg) {
      if (arg.EbAlt() != null) {
         return (GpuTextureView)arg.EbAlt();
      } else {
         return arg.EaAlt() ? arg.DYAlt().getDepthAttachmentView() : arg.DYAlt().getColorAttachmentView();
      }
   }

   public static SimpleFramebuffer computeSimpleFramebuffer(SimpleFramebuffer simpleFramebuffer, String string, Framebuffer framebuffer, boolean bl) {
      return computeSimpleFramebuffer(simpleFramebuffer, string, framebuffer, bl, 1);
   }

   public static SimpleFramebuffer computeSimpleFramebuffer(SimpleFramebuffer simpleFramebuffer, String string, Framebuffer framebuffer, boolean bl, int i) {
      return computeSimpleFramebuffer(
         simpleFramebuffer, string, framebuffer, bl, Math.max(1, framebuffer.textureWidth / i), Math.max(1, framebuffer.textureHeight / i)
      );
   }

   public static SimpleFramebuffer computeSimpleFramebuffer(
      SimpleFramebuffer simpleFramebuffer, String string, Framebuffer framebuffer, boolean bl, int i, int j
   ) {
      if (simpleFramebuffer == null) {
         return new SimpleFramebuffer(string, i, j, bl);
      }

      if (simpleFramebuffer.textureWidth != i || simpleFramebuffer.textureHeight != j) {
         simpleFramebuffer.resize(i, j);
      }

      return simpleFramebuffer;
   }

   public static void apply(Framebuffer framebuffer) {
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      commandEncoder.clearColorAndDepthTextures(framebuffer.getColorAttachment(), 0, framebuffer.getDepthAttachment(), 1.0);
   }

   public static void applyAlt(Framebuffer framebuffer, Framebuffer framebuffer2) {
      RenderSystem.getDevice()
         .createCommandEncoder()
         .copyTextureToTexture(
            framebuffer.getColorAttachment(), framebuffer2.getColorAttachment(), 0, 0, 0, 0, 0, framebuffer.textureWidth, framebuffer.textureHeight
         );
   }

   public static void apply(Framebuffer framebuffer, Framebuffer framebuffer2) {
      framebuffer.drawBlit(framebuffer2.getColorAttachmentView());
   }

   public static boolean check() {
      return false;
   }

   public static MappableRingBuffer computeMappableRingBuffer(String string, int i) {
      short shortVal = 130;
      return new MappableRingBuffer(() -> string, shortVal, i);
   }

   public static void apply(MappableRingBuffer mappableRingBuffer, Consumer<Std140Builder> consumer) {
      MappedView mappedView = RenderSystem.getDevice().createCommandEncoder().mapBuffer(mappableRingBuffer.getBlocking(), false, true);

      try {
         consumer.accept(Std140Builder.intoBuffer(mappedView.data()));
      } catch (Throwable err) {
         if (mappedView != null) {
            try {
               mappedView.close();
            } catch (Throwable err2) {
               err.addSuppressed(err2);
            }
         }

         throw err;
      }

      if (mappedView != null) {
         mappedView.close();
      }
   }

   public static Object computeObject(String string, String string2, String string3, String... strings) {
      DW = true;

      try {
         return computeObjectAlt(string, string2, string3, strings);
      } finally {
         DW = false;
      }
   }

   public static Object computeObjectAlt(String string, String string2, String string3, String... strings) {
      Identifier id = Identifier.of("kuroplus", string);
      Identifier id2 = Identifier.of("kuroplus", string2);
      Builder builder2 = RenderPipeline.builder(new Snippet[]{RenderPipelines.POST_EFFECT_PROCESSOR_SNIPPET})
         .withLocation(id)
         .withVertexShader("core/screenquad")
         .withFragmentShader(id2)
         .withUniform(string3, UniformType.UNIFORM_BUFFER);

      for (String str : strings) {
         builder2.withSampler(str);
      }

      if (!DW) {
         builder2.withBlend(BlendFunction.TRANSLUCENT);
      }

      RenderPipeline renderPipeline = builder2.build();
      ShaderLoader shaderLoader = MinecraftClient.getInstance().getShaderLoader();
      return RenderSystem.getDevice().precompilePipeline(renderPipeline, shaderLoader::getSource).isValid() ? renderPipeline : null;
   }

   public static void apply(
      String string, Object object, Framebuffer framebuffer, String string2, MappableRingBuffer mappableRingBuffer, RenderComponent6.Entry... args
   ) {
      apply(string, object, framebuffer.getColorAttachmentView(), string2, mappableRingBuffer, args);
   }

   public static void apply(
      String string, Object object, GpuTextureView gpuTextureView, String string2, MappableRingBuffer mappableRingBuffer, RenderComponent6.Entry... args
   ) {
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      RenderPass renderPass = commandEncoder.createRenderPass(() -> string, gpuTextureView, OptionalInt.empty());

      try {
         renderPass.setPipeline((RenderPipeline)object);
         RenderSystem.bindDefaultUniforms(renderPass);
         renderPass.setUniform(string2, mappableRingBuffer.getBlocking());

         for (RenderComponent6.Entry mapEntry : args) {
            renderPass.bindTexture(
               mapEntry.DXAlt(), computeGpuTextureView(mapEntry), RenderSystem.getSamplerCache().get(mapEntry.check() ? FilterMode.LINEAR : FilterMode.NEAREST)
            );
         }

         renderPass.draw(0, 3);
      } catch (Throwable err) {
         if (renderPass != null) {
            try {
               renderPass.close();
            } catch (Throwable err2) {
               err.addSuppressed(err2);
            }
         }

         throw err;
      }

      if (renderPass != null) {
         renderPass.close();
      }

      mappableRingBuffer.rotate();
   }

   public record Entry(String DX, Framebuffer DY, boolean DZ, boolean Ea, Object Eb) {

      public Entry(String string, Framebuffer framebuffer, boolean bl, boolean bl2) {
         this(string, framebuffer, bl, bl2, null);
      }

      public String DXAlt() {
         return this.DX;
      }

      public Framebuffer DYAlt() {
         return this.DY;
      }

      public boolean EaAlt() {
         return this.DZ;
      }

      public boolean check() {
         return this.Ea;
      }

      public Object EbAlt() {
         return this.Eb;
      }
   }
}
