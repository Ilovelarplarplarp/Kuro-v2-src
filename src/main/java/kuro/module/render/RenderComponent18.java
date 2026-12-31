package kuro.module.render;

import kuro.module.registry.RegistryComponent;
import kuro.module.world.WorldComponent8;
import kuro.render.gui.GuiComponent27;
import kuro.render.gui.GuiComponent30;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class RenderComponent18 {
   public static SimpleFramebuffer Cp;
   public static Object Cs;
   public static MappableRingBuffer Ct;
   public static boolean Cu;
   public static final long CM = System.nanoTime();
   public static final int CN = 160;

   public static void apply(Framebuffer framebuffer) {
      WorldComponent8 worldComponent8 = RegistryComponent.REF.compute(WorldComponent8.class);
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (worldComponent8 != null && !Cu && framebuffer != null && minecraftClient.world != null && minecraftClient.player != null) {
         Box box = worldComponent8.getBox();
         if (box != null) {
            try {
               if (getObject() == null) {
                  return;
               }

               Matrix4f mat = GuiComponent30.getMatrix4f();
               Matrix4f mat2 = GuiComponent30.getMatrix4fAlt();
               Vec3d vec = GuiComponent30.getVec3d();
               if (vec == null) {
                  return;
               }

               Matrix4f mat3 = new Matrix4f(mat).mul(mat2).invert();
               float fVal = (float)(System.nanoTime() - CM) / 1.0E9F % 3600.0F;
               float[] fValArr = worldComponent8.get();
               Cp = RenderComponent6.computeSimpleFramebuffer(Cp, "Kuro block skin copy", framebuffer, false);
               RenderComponent6.applyAlt(framebuffer, Cp);
               RenderComponent6.apply(
                  Ct,
                  std140Builder -> {
                     std140Builder.putMat4f(mat3);
                     std140Builder.putVec4(
                        (float)(box.minX - vec.x), (float)(box.minY - vec.y), (float)(box.minZ - vec.z), RenderComponent6.check() ? 1.0F : 0.0F
                     );
                     std140Builder.putVec4((float)(box.maxX - vec.x), (float)(box.maxY - vec.y), (float)(box.maxZ - vec.z), fVal);

                     for (byte elem = 0; elem < 16; elem += 4) {
                        std140Builder.putVec4(fValArr[elem], fValArr[elem + 1], fValArr[elem + 2], fValArr[elem + 3]);
                     }
                  }
               );
               RenderComponent6.apply(
                  "Kuro block skin",
                  Cs,
                  framebuffer,
                  "BlockSkinConfig",
                  Ct,
                  new RenderComponent6.Entry("SceneSampler", Cp, false, true),
                  new RenderComponent6.Entry("DepthSampler", framebuffer, true, false)
               );
            } catch (Throwable err) {
               Cu = true;
               GuiComponent27.applyAlt("Block Overlay turned off: " + err);
            }
         }
      }
   }

   public static Object getObject() {
      if (Cs == null && !Cu) {
         Object obj = RenderComponent6.computeObjectAlt("pipeline/block_skin", "post/block_skin", "BlockSkinConfig", "SceneSampler", "DepthSampler");
         if (obj == null) {
            Cu = true;
            GuiComponent27.applyAlt("Block Overlay turned off: its shader did not compile");
            return null;
         }

         Cs = obj;
         Ct = RenderComponent6.computeMappableRingBuffer("Kuro block skin config", 160);
      }

      return Cs;
   }

   public static void update() {
      Cu = false;
      if (Cp != null) {
         Cp.delete();
         Cp = null;
      }
   }
}
