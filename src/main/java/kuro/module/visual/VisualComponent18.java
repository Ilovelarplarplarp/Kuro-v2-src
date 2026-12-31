package kuro.module.visual;

import kuro.render.gl.GlComponent8;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;

public class VisualComponent18 {
   public int Ft = -1;

   public VisualComponent18() {
   }

   public VisualComponent18(int i) {
      this.Ft = i;
   }

   public static VisualComponent18 compute(Framebuffer framebuffer) {
      VisualComponent18 visualComponent18 = new VisualComponent18();

      try {
         if (framebuffer != null && framebuffer.getColorAttachment() instanceof GlTexture glTexture) {
            visualComponent18.Ft = glTexture.getGlId();
         }
      } catch (LinkageError linkageError) {
      }

      return visualComponent18;
   }

   public static VisualComponent18 get() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient == null) {
         return new VisualComponent18();
      }

      try {
         return compute(GlComponent8.computeFramebuffer(minecraftClient));
      } catch (Throwable err) {
         return new VisualComponent18();
      }
   }
}
