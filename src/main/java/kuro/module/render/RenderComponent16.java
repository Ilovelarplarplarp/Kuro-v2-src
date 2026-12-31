package kuro.module.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import kuro.module.registry.RegistryComponent;
import kuro.module.world.WorldComponent21;
import kuro.render.gui.GuiComponent27;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.SimpleFramebuffer;

public final class RenderComponent16 {
   public static volatile boolean Dv;
   public static SimpleFramebuffer Dw;
   public static SimpleFramebuffer Dx;
   public static Object Cs;
   public static Object Dy;
   public static MappableRingBuffer Ct;
   public static boolean Cu;
   public static final long Dz = System.nanoTime();
   public static final int DA = 128;
   public static GpuTextureView DB;
   public static GpuTextureView DC;

   public static Framebuffer getFramebuffer() {
      return Dw;
   }

   public static boolean check() {
      WorldComponent21 worldComponent21 = get();
      return worldComponent21 != null && worldComponent21.check_36() && !Cu;
   }

   public static WorldComponent21 get() {
      return RegistryComponent.REF.compute(WorldComponent21.class);
   }

   public static void apply(Framebuffer framebuffer) {
      WorldComponent21 worldComponent21 = get();
      if (worldComponent21 != null && worldComponent21.check_36() && !Cu && framebuffer != null) {
         try {
            Dw = RenderComponent6.computeSimpleFramebuffer(Dw, "Kuro hand glow", framebuffer, true);
            RenderComponent6.apply(Dw);
            DB = RenderSystem.outputColorTextureOverride;
            DC = RenderSystem.outputDepthTextureOverride;
            RenderSystem.outputColorTextureOverride = Dw.getColorAttachmentView();
            RenderSystem.outputDepthTextureOverride = Dw.getDepthAttachmentView();
            Dv = true;
         } catch (Throwable err) {
            apply(err);
         }
      }
   }

   public static void applyAlt(Framebuffer framebuffer) {
      if (Dv) {
         Dv = false;
         RenderSystem.outputColorTextureOverride = DB;
         RenderSystem.outputDepthTextureOverride = DC;
         WorldComponent21 worldComponent21 = get();

         try {
            if (worldComponent21 == null || getObject() == null) {
               RenderComponent6.apply(Dw, framebuffer);
               return;
            }

            Dx = RenderComponent6.computeSimpleFramebuffer(Dx, "Kuro hand glow halo", framebuffer, false, 2);
            RenderComponent6.apply(Ct, std140Builder -> apply(std140Builder, worldComponent21));
            RenderComponent6.apply("Kuro hand glow halo", Dy, Dx, "HandGlowConfig", Ct, new RenderComponent6.Entry("HandSampler", Dw, false, true));
            RenderComponent6.apply(Ct, std140Builder -> apply(std140Builder, worldComponent21));
            RenderComponent6.apply(
               "Kuro hand glow",
               Cs,
               framebuffer,
               "HandGlowConfig",
               Ct,
               new RenderComponent6.Entry("HandSampler", Dw, false, true),
               new RenderComponent6.Entry("HaloSampler", Dx, false, true)
            );
         } catch (Throwable err) {
            apply(err);

            try {
               RenderComponent6.apply(Dw, framebuffer);
            } catch (Throwable err2) {
            }
         }
      }
   }

   public static Object getObject() {
      if (Cs == null && !Cu) {
         Object obj = RenderComponent6.computeObjectAlt("pipeline/hand_glow", "post/hand_glow", "HandGlowConfig", "HandSampler", "HaloSampler");
         Dy = RenderComponent6.computeObjectAlt("pipeline/hand_halo", "post/hand_halo", "HandGlowConfig", "HandSampler");
         if (obj == null || Dy == null) {
            apply(new IllegalStateException("hand_glow shader did not compile"));
            return null;
         }

         Cs = obj;
         Ct = RenderComponent6.computeMappableRingBuffer("Kuro hand glow config", 128);
      }

      return Cs;
   }

   public static void apply(Std140Builder std140Builder, WorldComponent21 arg) {
      float fVal = (float)(System.nanoTime() - Dz) / 1.0E9F % 3600.0F;
      apply(std140Builder, arg.getIntExtra());
      apply(std140Builder, arg.getIntSub());
      apply(std140Builder, arg.getIntAlt());
      std140Builder.putVec4(fVal, arg.getIntNext(), arg.getFloat_11(), arg.getFloatExtra());
      std140Builder.putVec4(arg.getFloatNext(), arg.getFloat_10(), arg.getFloatExt(), arg.getFloatCore());
      std140Builder.putVec4(arg.check() ? 1.0F : 0.0F, arg.checkMain() ? 1.0F : 0.0F, arg.checkAlt() ? 1.0F : 0.0F, arg.checkNext() ? 1.0F : 0.0F);
      std140Builder.putVec4(arg.getFloat(), arg.getFloatMain(), arg.getFloatEx(), 0.0F);
      std140Builder.putVec4(arg.getFloatAlt(), arg.getFloatSub(), arg.getFloatAux(), 0.0F);
   }

   public static void apply(Std140Builder std140Builder, int i) {
      std140Builder.putVec4((i >> 16 & 0xFF) / 255.0F, (i >> 8 & 0xFF) / 255.0F, (i & 0xFF) / 255.0F, (i >>> 24 & 0xFF) / 255.0F);
   }

   public static void apply(Throwable throwable) {
      Dv = false;
      if (!Cu) {
         Cu = true;
         GuiComponent27.applyAlt("Hand Glow turned off: " + throwable);
      }
   }

   public static void update() {
      Dv = false;
      Cu = false;
      if (Dw != null) {
         Dw.delete();
         Dw = null;
      }

      if (Dx != null) {
         Dx.delete();
         Dx = null;
      }
   }
}
