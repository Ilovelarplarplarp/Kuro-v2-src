package kuro.ui.theme;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import kuro.module.render.RenderComponent6;
import kuro.render.draw.DrawComponent5;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.util.Identifier;

public final class ThemeComponent9 extends AbstractTexture {
   public final Identifier asj;
   public final DrawComponent5 ask = new DrawComponent5(true, false);
   public boolean flag;
   public int Wo;
   public int Wp;

   public ThemeComponent9(String string) {
      this.asj = Identifier.of("kuroplus", string);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void apply(int i, int j) {
      int num;
      if (!this.flag) {
         MinecraftClient.getInstance().getTextureManager().registerTexture(this.asj, this);
         this.flag = true;
         if (this.glTexture != null && i == this.Wo && j == this.Wp) {
            return;
         }

         num = -1134175652 ^ -1044489561;
      } else {
         num = -589496383 - 2003908213;
      }

      label41:
      while (true) {
         switch (num) {
            case 808052802:
            default:
               break label41;
            case 1701562700:
               if (this.glTexture != null && i == this.Wo && j == this.Wp) {
                  return;
               }

               num = -1134175652 ^ -1044489561;
               continue;
            case 2111537403:
         }

         if (this.glTexture != null) {
            this.glTextureView.close();
            this.glTexture.close();
            break;
         }

         num = 845488227 + -37435425;
      }

      this.Wo = i;
      this.Wp = j;
      GpuDevice gpuDevice = RenderSystem.getDevice();
      this.glTexture = gpuDevice.createTexture(() -> "Kuro+ " + this.asj.getPath(), 14, TextureFormat.RGBA8, this.Wo, this.Wp, 1, 1);
      this.glTextureView = gpuDevice.createTextureView(this.glTexture);
      this.sampler = RenderSystem.getSamplerCache().get(FilterMode.NEAREST);
      this.ask.apply(((GlTexture)this.glTexture).getGlId(), this.Wo, this.Wp);
   }

   public int getIntNext() {
      return this.ask.Wn;
   }

   public int getIntAlt() {
      return this.Wo;
   }

   public int getInt() {
      return this.Wp;
   }

   public DrawComponent5 get() {
      return this.ask;
   }

   public RenderComponent6.Entry compute(String string) {
      return new RenderComponent6.Entry(string, null, false, true, this.glTextureView);
   }

   public boolean matches(String string, Object object, String string2, MappableRingBuffer mappableRingBuffer, RenderComponent6.Entry... args) {
      if (this.glTexture == null) {
         return false;
      }

      RenderComponent6.apply(string, object, this.glTextureView, string2, mappableRingBuffer, args);
      return true;
   }

   public void apply(DrawContext drawContext) {
      if (this.glTexture != null) {
         int num = MinecraftClient.getInstance().getWindow().getScaleFactor();
         drawContext.getMatrices().pushMatrix();
         drawContext.getMatrices().scale(1.0F / num, 1.0F / num);
         drawContext.drawTexture(
            RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA, this.asj, 0, 0, 0.0F, this.Wp, this.Wo, this.Wp, this.Wo, -this.Wp, this.Wo, this.Wp
         );
         drawContext.getMatrices().popMatrix();
      }
   }
}
