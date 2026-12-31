package kuro.module.render;

import java.util.ArrayList;
import java.util.List;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

public final class RenderComponent9 {
   public static final List<RenderComponent9.Part> Fc = new ArrayList<>();

   public static void apply(Object object, RenderLayer renderLayer, RenderComponent5 arg) {
      if (object != null && renderLayer != null && arg != null && !arg.check()) {
         Vec3d vec = getVec3d();

         for (int num = 0; num < Fc.size(); num++) {
            RenderComponent9.Part part = Fc.get(num);
            if (part.Fd == object && part.Fe == renderLayer) {
               Fc.remove(num);
               break;
            }
         }

         Fc.add(new RenderComponent9.Part(object, renderLayer, arg, vec));
      }
   }

   public static void apply(Object object) {
      if (object != null) {
         Fc.removeIf(arg -> arg.Fd == object);
      }
   }

   public static boolean check() {
      return !Fc.isEmpty();
   }

   public static void apply(OrderedRenderCommandQueue orderedRenderCommandQueue, Vec3d vec3d) {
      if (orderedRenderCommandQueue != null && !Fc.isEmpty()) {
         ArrayList list = new ArrayList<>(Fc);
         Fc.clear();

         for (RenderComponent9.Part part : (Iterable<RenderComponent9.Part>)list) {
            try {
               MatrixStack matrixStack = new MatrixStack();
               if (part.Fg != null && vec3d != null) {
                  matrixStack.translate((float)(part.Fg.x - vec3d.x), (float)(part.Fg.y - vec3d.y), (float)(part.Fg.z - vec3d.z));
               }

               RenderComponent5 renderComponent5 = part.Ff;
               orderedRenderCommandQueue.submitCustom(matrixStack, part.Fe, (entry, vertexConsumer) -> renderComponent5.apply(entry, vertexConsumer));
            } catch (Throwable err) {
            }
         }
      }
   }

   public static Vec3d getVec3d() {
      try {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient == null || minecraftClient.gameRenderer == null) {
            return null;
         }

         Camera camera = GlComponent2.computeCamera(minecraftClient.gameRenderer);
         if (camera != null) {
            return camera.getCameraPos();
         }
      } catch (Throwable err) {
      }

      return null;
   }

   public static final class Part {
      public final Object Fd;
      public final RenderLayer Fe;
      public final RenderComponent5 Ff;
      public final Vec3d Fg;

      public Part(Object object, RenderLayer renderLayer, RenderComponent5 arg, Vec3d vec3d) {
         this.Fd = object;
         this.Fe = renderLayer;
         this.Ff = arg;
         this.Fg = vec3d;
      }
   }
}
