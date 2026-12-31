package kuro.module.render;

import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import kuro.mixin.RenderLayerAccessor;
import kuro.render.gui.DebugModule;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.LayeringTransform;
import net.minecraft.client.render.OutputTarget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.RenderSetup.Builder;
import net.minecraft.client.render.RenderSetup.OutlineMode;
import net.minecraft.util.Identifier;

public final class RenderComponent15 {
   public static GpuDevice DD;
   public static RenderLayer DE;
   public static RenderLayer DF;
   public static RenderLayer DG;
   public static RenderLayer DH;
   public static RenderLayer DI;
   public static RenderLayer DJ;
   public static RenderLayer DK;
   public static RenderLayer DL;

   public static RenderLayer computeRenderLayer(boolean bl) {
      update();
      return bl ? DL : DK;
   }

   public static RenderLayer computeRenderLayerAlt(boolean bl) {
      update();
      RenderLayer renderLayer = bl ? DJ : DI;
      return renderLayer != null ? renderLayer : (bl ? getRenderLayerNext() : getRenderLayer());
   }

   public static RenderLayer getRenderLayerNext() {
      update();
      return DG != null ? DG : getRenderLayerMain();
   }

   public static RenderLayer getRenderLayer() {
      update();
      return DH != null ? DH : RenderLayers.debugQuads();
   }

   public static RenderLayer getRenderLayerMain() {
      update();
      return DE != null ? DE : RenderLayers.debugQuads();
   }

   public static RenderLayer getRenderLayerAlt() {
      update();
      return DF != null ? DF : RenderLayers.linesTranslucent();
   }

   public static synchronized void update() {
      GpuDevice gpuDevice2 = RenderSystem.getDevice();
      if (gpuDevice2 != null && gpuDevice2 != DD) {
         DD = gpuDevice2;
         DE = computeRenderLayer(gpuDevice2, "kuroplus_no_depth_quads", "kuroplus:no_depth_quads", RenderPipelines.DEBUG_QUADS, true);
         DF = computeRenderLayer(gpuDevice2, "kuroplus_no_depth_lines", "kuroplus:no_depth_lines", RenderPipelines.LINES_TRANSLUCENT, false);
         DG = computeRenderLayer(gpuDevice2, "kuroplus_no_depth_quads_ordered", "kuroplus:no_depth_quads_ordered", RenderPipelines.DEBUG_QUADS, false);
         DH = computeRenderLayer(gpuDevice2, "kuroplus_quads_ordered", "kuroplus:quads_ordered_depth_test", RenderPipelines.DEBUG_QUADS, false);
         DI = computeRenderLayer(gpuDevice2, "kuroplus_solid_quads_ordered", "kuroplus:quads_ordered_depth_write", RenderPipelines.DEBUG_QUADS, false);
         DJ = computeRenderLayer(gpuDevice2, "kuroplus_solid_quads_ordered_walls", "kuroplus:quads_ordered_depth_always_write", RenderPipelines.DEBUG_QUADS, false);
         DK = computeRenderLayer(gpuDevice2, "kuroplus_depth_only_quads", "kuroplus:quads_depth_only", RenderPipelines.DEBUG_QUADS, false);
         DL = computeRenderLayer(gpuDevice2, "kuroplus_depth_only_quads_walls", "kuroplus:quads_depth_only_always", RenderPipelines.DEBUG_QUADS, false);
      }
   }

   public static RenderLayer computeRenderLayer(GpuDevice gpuDevice, String string, String string2, RenderPipeline renderPipeline, boolean bl) {
      try {
         RenderPipeline renderPipeline2 = string2 == null ? renderPipeline : new RenderComponent15.Part(renderPipeline, Identifier.of(string2), computeInt(string2));
         CompiledRenderPipeline compiledRenderPipeline = gpuDevice.precompilePipeline(renderPipeline2);
         if (compiledRenderPipeline != null && compiledRenderPipeline.isValid()) {
            Builder builder2 = RenderSetup.builder(renderPipeline2)
               .layeringTransform(LayeringTransform.NO_LAYERING)
               .outputTarget(OutputTarget.MAIN_TARGET)
               .outlineMode(OutlineMode.NONE);
            if (bl) {
               builder2.translucent();
            }

            return RenderLayerAccessor.kuro$create(string, builder2.build());
         } else {
            DebugModule.applyAlt("Could not compile render pipeline " + string2);
            return null;
         }
      } catch (RuntimeException | LinkageError linkageError) {
         DebugModule.apply("Cannot create render pipeline " + string2, linkageError);
         return null;
      }
   }

   public static int computeInt(String string) {
      if (string.endsWith("_depth_only")) {
         return 4;
      } else if (string.endsWith("_depth_only_always")) {
         return 5;
      } else if (string.endsWith("_depth_test")) {
         return 1;
      } else if (string.endsWith("_depth_write")) {
         return 2;
      } else {
         return string.endsWith("_depth_always_write") ? 3 : 0;
      }
   }

   public static final class Part extends RenderPipeline {
      public Part(RenderPipeline renderPipeline, Identifier identifier, int i) {
         super(
            identifier,
            renderPipeline.getVertexShader(),
            renderPipeline.getFragmentShader(),
            renderPipeline.getShaderDefines(),
            renderPipeline.getSamplers(),
            renderPipeline.getUniforms(),
            renderPipeline.getBlendFunction(),
            i != 1 && i != 2 && i != 4 ? DepthTestFunction.NO_DEPTH_TEST : renderPipeline.getDepthTestFunction(),
            renderPipeline.getPolygonMode(),
            renderPipeline.isCull(),
            i < 4 && renderPipeline.isWriteColor(),
            i < 4 && renderPipeline.isWriteAlpha(),
            i >= 2,
            renderPipeline.getColorLogic(),
            renderPipeline.getVertexFormat(),
            renderPipeline.getVertexFormatMode(),
            renderPipeline.getDepthBiasScaleFactor(),
            renderPipeline.getDepthBiasConstant(),
            renderPipeline.getSortKey()
         );
      }
   }
}
