package kuro.ui.screen;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.util.Identifier;
import org.lwjgl.opengl.GL33C;

public final class ScreenComponent26 extends AbstractTexture {
   public final Identifier afb;
   public final List<ScreenComponent.Entry2> afc = new ArrayList<>();
   public int count;
   public int xB;
   public int afd;
   public int afe;
   public float aff = 1.0F;
   public boolean afg = true;
   public int afh;
   public int afi;
   public int afj;
   public int afk;
   public GpuTexture afl;

   public ScreenComponent26(String string) {
      this.afb = Identifier.of("kuroplus", "kuro_vg/" + string);
      this.sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
      MinecraftClient.getInstance().getTextureManager().registerTexture(this.afb, this);
   }

   public void apply(int i, int j) {
      float fVal = Math.max(1.0F, Math.min(2.0F, 2560.0F / Math.max(i, j)));
      int num = Math.max(i, Math.round(i * fVal));
      int num2 = Math.max(j, Math.round(j * fVal));
      if (this.glTexture == null || this.count != num || this.xB != num2) {
         this.close();
         this.afd = i;
         this.afe = j;
         this.aff = fVal;
         i = num;
         j = num2;
         GpuDevice gpuDevice = RenderSystem.getDevice();
         byte byteVal = 12;
         this.glTexture = gpuDevice.createTexture(() -> "kuro " + this.afb.getPath(), byteVal, TextureFormat.RGBA8, i, j, 1, 1);
         this.glTextureView = gpuDevice.createTextureView(this.glTexture);
         this.afg = true;
         this.count = i;
         this.xB = j;
      }
   }

   public int getInt() {
      if (this.afh == 0) {
         this.afh = GL33C.glGenFramebuffers();
      }

      GL33C.glBindFramebuffer(36160, this.afh);
      if (this.afl != this.glTexture) {
         GL33C.glFramebufferTexture2D(36160, 36064, 3553, ((GlTexture)this.glTexture).getGlId(), 0);
         this.afl = this.glTexture;
      }

      if (this.afi == 0 || this.afj != this.count || this.afk != this.xB) {
         int num = GL33C.glGetInteger(36007);
         if (this.afi == 0) {
            this.afi = GL33C.glGenRenderbuffers();
         }

         GL33C.glBindRenderbuffer(36161, this.afi);
         GL33C.glRenderbufferStorage(36161, 35056, this.count, this.xB);
         GL33C.glBindRenderbuffer(36161, num);
         GL33C.glFramebufferRenderbuffer(36160, 33306, 36161, this.afi);
         this.afj = this.count;
         this.afk = this.xB;
      }

      return this.afh;
   }
}
