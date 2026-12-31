package kuro.render.gl;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kuro.module.render.RenderComponent15;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Quaternionfc;

public final class GlComponent8 {
   public static volatile Constructor<?> constructor = null;
   public static volatile Method method = null;
   public static volatile Method methodAlt = null;
   public static volatile boolean flag = false;

   public static Framebuffer computeFramebuffer(MinecraftClient minecraftClient) {
      return minecraftClient.getFramebuffer();
   }

   public static void applyAlt(MatrixStack matrixStack, Quaternionfc quaternionfc) {
      matrixStack.multiply(quaternionfc);
   }

   public static RenderLayer computeRenderLayer(Identifier identifier) {
      if (identifier == null) {
         return null;
      }

      try {
         if (RenderLayers.class.getMethod("entityTranslucentCull", Identifier.class).invoke(null, identifier) instanceof RenderLayer renderLayer2) {
            return renderLayer2;
         }
      } catch (Throwable err) {
      }

      try {
         return RenderLayers.entityTranslucent(identifier);
      } catch (Throwable err2) {
         return null;
      }
   }

   public static RenderLayer getRenderLayer() {
      try {
         RenderLayer renderLayer2 = RenderComponent15.getRenderLayerAlt();
         if (renderLayer2 != null) {
            return renderLayer2;
         }
      } catch (Throwable err) {
      }

      try {
         return RenderLayers.linesTranslucent();
      } catch (Throwable err2) {
         return null;
      }
   }

   public static BufferBuilder computeBufferBuilder(BufferAllocator bufferAllocator, RenderLayer renderLayer) {
      if (bufferAllocator != null && renderLayer != null) {
         apply(renderLayer);

         try {
            Constructor constructor2 = constructor;
            Method method2 = method;
            Method method3 = methodAlt;
            if (constructor2 != null
               && method2 != null
               && method3 != null
               && constructor2.newInstance(bufferAllocator, method2.invoke(renderLayer), method3.invoke(renderLayer)) instanceof BufferBuilder bufferBuilder) {
               return bufferBuilder;
            }
         } catch (Throwable err) {
         }

         throw new IllegalStateException("no linkable BufferBuilder shape for " + renderLayer.getClass());
      } else {
         throw new IllegalArgumentException("null buffer/type");
      }
   }

   public static synchronized void apply(RenderLayer renderLayer) {
      if (!flag) {
         flag = true;

         try {
            Method method2 = RenderLayer.class.getMethod("primitiveTopology");
            Method method3 = RenderLayer.class.getMethod("format");
            Constructor constructor2 = BufferBuilder.class.getConstructor(BufferAllocator.class, method2.getReturnType(), method3.getReturnType());
            method = method2;
            methodAlt = method3;
            constructor = constructor2;
         } catch (Throwable err) {
            try {
               Method method4 = RenderLayer.class.getMethod("mode");
               Method method5 = RenderLayer.class.getMethod("format");
               Constructor constructor3 = BufferBuilder.class.getConstructor(BufferAllocator.class, method4.getReturnType(), method5.getReturnType());
               method = method4;
               methodAlt = method5;
               constructor = constructor3;
            } catch (Throwable err2) {
            }
         }
      }
   }

   public static void update() {
      try {
         MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
         if (minecraftClient2.world != null && minecraftClient2.worldRenderer != null && minecraftClient2.gameRenderer != null) {
            WorldRenderer worldRenderer2 = minecraftClient2.worldRenderer;
            boolean flag2 = false;

            for (Method method2 : worldRenderer2.getClass().getMethods()) {
               if (method2.getName().equals("invalidateCompiledGeometry") && method2.getParameterCount() == 4) {
                  method2.invoke(worldRenderer2, minecraftClient2.world, minecraftClient2.options, GlComponent2.computeCamera(minecraftClient2.gameRenderer), minecraftClient2.getBlockColors());
                  flag2 = true;
                  break;
               }
            }

            for (Method method3 : worldRenderer2.getClass().getMethods()) {
               if (method3.getName().equals("resetLevelRenderData") && method3.getParameterCount() == 0) {
                  method3.invoke(worldRenderer2);
                  flag2 = true;
                  break;
               }
            }

            if (flag2) {
               return;
            }
         }
      } catch (Throwable err) {
         return;
      }

      try {
         MinecraftClient minecraftClient3 = MinecraftClient.getInstance();
         if (minecraftClient3.worldRenderer != null) {
            minecraftClient3.worldRenderer.getClass().getMethod("allChanged").invoke(minecraftClient3.worldRenderer);
         }
      } catch (Throwable err2) {
      }
   }

   public static void apply(MatrixStack matrixStack, Quaternionfc quaternionfc) {
      if (matrixStack != null && quaternionfc != null) {
         try {
            matrixStack.getClass().getMethod("rotate", Quaternionfc.class).invoke(matrixStack, quaternionfc);
         } catch (Throwable err) {
            try {
               matrixStack.multiply(quaternionfc, 0.0F, 0.0F, 0.0F);
            } catch (Throwable err2) {
            }
         }
      }
   }
}
