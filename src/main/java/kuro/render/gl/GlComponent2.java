package kuro.render.gl;

import java.lang.reflect.Method;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;

public final class GlComponent2 {
   public static volatile Boolean booleanVal = null;
   public static volatile Method method = null;

   public static void apply(MinecraftClient minecraftClient, Perspective perspective) {
      Perspective perspective2 = minecraftClient.options.getPerspective();
      if (perspective2 != perspective) {
         minecraftClient.options.setPerspective(perspective);
         if (perspective2.isFirstPerson() != perspective.isFirstPerson()) {
            minecraftClient.gameRenderer.onCameraEntitySet(perspective.isFirstPerson() ? minecraftClient.getCameraEntity() : null);
         }

         apply(minecraftClient);
      }
   }

   public static void apply(MinecraftClient minecraftClient) {
      if (minecraftClient != null && minecraftClient.worldRenderer != null) {
         minecraftClient.worldRenderer.scheduleTerrainUpdate();
      }
   }

   public static Camera computeCamera(GameRenderer gameRenderer) {
      if (gameRenderer == null) {
         return null;
      }

      try {
         return gameRenderer.getCamera();
      } catch (LinkageError linkageError) {
         try {
            Method method2 = method;
            if (method2 == null) {
               method2 = GameRenderer.class.getMethod("getMainCamera");
               method = method2;
            }

            if (method2.invoke(gameRenderer) instanceof Camera camera) {
               return camera;
            }
         } catch (Throwable err) {
         }

         return null;
      }
   }
}
