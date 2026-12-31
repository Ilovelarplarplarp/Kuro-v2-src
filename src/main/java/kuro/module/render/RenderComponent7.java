package kuro.module.render;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.system.MemoryUtil;

public final class RenderComponent7 implements RenderApi {
   public static final NVGColor DM = NVGColor.create();
   public static final NVGColor DN = NVGColor.create();
   public static final NVGPaint NVGPAINT = NVGPaint.create();
   public static final int DP = 500;
   public final Deque<Integer> DQ = new ArrayDeque<>();
   public final Map<String, Integer> DR = new HashMap<>();
   public final Map<Integer, Integer> DS = new HashMap<>();
   public DrawComponent8 DT;
   public int DU;
   public int count;

   public static DrawData compute(int i) {
      return new DrawData((i >> 16 & 0xFF) / 255.0, (i >> 8 & 0xFF) / 255.0, (i & 0xFF) / 255.0, (i >>> 24) / 255.0);
   }

   public static NVGColor computeNVGColor(NVGColor nVGColor, int i) {
      return NanoVG.nvgRGBA((byte)(i >> 16), (byte)(i >> 8), (byte)i, (byte)(i >>> 24), nVGColor);
   }

   public static DrawData2 compute(float f) {
      return DrawData2.compute(f, 500);
   }

   @Override
   public void apply(float f, float g, float h, float i) {
      if (this.count++ <= 0) {
         Window window = MinecraftClient.getInstance().getWindow();
         int num = window.getFramebufferWidth();
         int num2 = window.getFramebufferHeight();
         this.DT = new DrawComponent8().get();
         GL33C.glBindFramebuffer(36160, 0);
         GL33C.glViewport(0, 0, num, num2);
         DrawComponent9.updateNext();
         DrawComponent9.apply(num, num2);
         DrawComponent9.updateSub();
         double dVal = num / Math.max(1.0, f) * h;
         DrawComponent9.applyAlt(dVal, dVal);
         DrawComponent9.apply(Math.max(0.0F, Math.min(1.0F, i)));
         this.DQ.clear();
         this.DU = 0;
      }
   }

   @Override
   public void updateNext() {
      if (this.count != 0 && --this.count <= 0) {
         try {
            while (this.DU > 0) {
               this.update();
            }

            DrawComponent9.update();
         } finally {
            if (this.DT != null) {
               this.DT.updateAlt();
            }

            this.DT = null;
         }
      }
   }

   @Override
   public void updateMain() {
      this.DQ.push(this.DU);
      DrawComponent9.updateAlt();
   }

   @Override
   public void apply(float f, float g, float h) {
      if (h != 1.0F) {
         DrawComponent9.apply(f, g);
         DrawComponent9.applyAlt(h, h);
         DrawComponent9.apply(-f, -g);
      }
   }

   @Override
   public void updateAlt() {
      if (!this.DQ.isEmpty()) {
         int num = this.DQ.pop();

         while (this.DU > num) {
            this.update();
         }

         DrawComponent9.updateMain();
      }
   }

   @Override
   public void applyAlt(float f, float g, float h, float i) {
      if (!(h <= 0.0F) && !(i <= 0.0F)) {
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(f, g, h, i);
         this.DU++;
      }
   }

   @Override
   public void update() {
      if (this.DU > 0) {
         this.DU--;
         DrawComponent9.updateMain();
      }
   }

   @Override
   public void apply(float f, float g, float h, float i, int j) {
      DrawComponent9.apply(f, g, h, i, 0.0, compute(j));
   }

   @Override
   public void applySub(float f, float g, float h, float i, float j, int k) {
      DrawComponent9.apply(f, g, h, i, j, compute(k));
   }

   @Override
   public void applyNext(float f, float g, float h, float i, float j, int k) {
      DrawComponent9.apply(f, g, h, i, j, j, 0.0, 0.0, compute(k));
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, float k, float l, float m, int n) {
      DrawComponent9.apply(f, g, h, i, j, k, l, m, compute(n));
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, int k) {
      DrawComponent9.apply(f, g, h, i, 0.0, j, compute(k));
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, float k, int l) {
      DrawComponent9.apply(f, g, h, i, j, k, compute(l));
   }

   @Override
   public void apply(float f, float g, float h, int i) {
      DrawComponent9.apply(f, g, h, compute(i));
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, int k, int l, boolean bl) {
      if (!(h <= 0.0F) && !(i <= 0.0F)) {
         long longVal = DrawComponent9.getLong();
         NanoVG.nvgSave(longVal);
         if (bl) {
            NanoVG.nvgLinearGradient(longVal, f, g, f, g + i, computeNVGColor(DM, k), computeNVGColor(DN, l), NVGPAINT);
         } else {
            NanoVG.nvgLinearGradient(longVal, f, g, f + h, g, computeNVGColor(DM, k), computeNVGColor(DN, l), NVGPAINT);
         }

         NanoVG.nvgBeginPath(longVal);
         float fVal = Math.max(0.0F, Math.min(j, Math.min(h, i) / 2.0F));
         if (fVal > 0.0F) {
            NanoVG.nvgRoundedRect(longVal, f, g, h, i, fVal);
         } else {
            NanoVG.nvgRect(longVal, f, g, h, i);
         }

         NanoVG.nvgFillPaint(longVal, NVGPAINT);
         NanoVG.nvgFill(longVal);
         NanoVG.nvgRestore(longVal);
      }
   }

   @Override
   public void applyAlt(float f, float g, float h, float i, float j, int k) {
      DrawComponent9.apply(f, g, h, i, j, 0.0, 2.0, 10.0, 0.0, compute(k));
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, int k, float l) {
      DrawData drawData = compute(k);
      DrawComponent9.apply(f, g, h, i, j, 0.0, 6.0, 18.0, 0.0, DrawData.compute(0, 0, 0, 0.28 * drawData.getDoubleAlt()));
      DrawComponent9.apply(f, g, h, i, j, drawData);
      DrawComponent9.apply(f, g, h, i, j, 1.0, DrawData.compute(255, 255, 255, 0.07 * Math.min(1.0, drawData.getDoubleAlt() * 2.0)));
   }

   @Override
   public void apply(String string, float f, float g, float h, int i, int j) {
      if (string != null && !string.isEmpty() && !(h <= 0.0F)) {
         DrawData2 drawData2 = compute(h);
         double dVal = drawData2.computeDouble(string);
         double dVal2 = (j & 2) != 0 ? f - dVal / 2.0 : ((j & 4) != 0 ? f - dVal : f);
         double dVal3;
         if ((j & 16) != 0) {
            dVal3 = g + h * 0.36;
         } else if ((j & 32) != 0) {
            dVal3 = g - drawData2.getDoubleSub();
         } else {
            dVal3 = g + drawData2.auSAlt();
         }

         DrawComponent9.computeDouble(drawData2, string, dVal2, dVal3, compute(i));
      }
   }

   @Override
   public void apply(String string, float f, float g, float h, int i, int j, int k) {
      if (string != null && !string.isEmpty()) {
         this.apply(string, f + 0.6F, g + 0.6F, h, j, k);
         this.apply(string, f, g, h, i, k);
      }
   }

   @Override
   public float computeFloat(String string, float f) {
      return string != null && !string.isEmpty() && !(f <= 0.0F) ? (float)compute(f).computeDouble(string) : 0.0F;
   }

   @Override
   public void applyNext(float f, float g, float h, int i) {
      float fVal = h * 0.5F;
      float fVal2 = h * 0.3F;
      DrawData drawData = compute(i);
      DrawComponent9.applyAlt(f - fVal, g - fVal2, f, g + fVal2, 1.5, drawData);
      DrawComponent9.applyAlt(f, g + fVal2, f + fVal, g - fVal2, 1.5, drawData);
   }

   @Override
   public void applyAlt(float f, float g, float h, int i) {
      float fVal = h * 0.5F;
      float fVal2 = h * 0.3F;
      DrawData drawData = compute(i);
      DrawComponent9.applyAlt(f - fVal2, g - fVal, f + fVal2, g, 1.5, drawData);
      DrawComponent9.applyAlt(f + fVal2, g, f - fVal2, g + fVal, 1.5, drawData);
   }

   @Override
   public void applyMain(float f, float g, float h, float i, float j, int k) {
      DrawComponent9.applyAlt(f, g, h, i, j, compute(k));
   }

   @Override
   public int computeInt(String string) {
      if (string != null && !string.isEmpty()) {
         Integer numObj = this.DR.get(string);
         if (numObj != null) {
            return numObj;
         }

         int num = 0;
         String str = string.startsWith("/") ? string : "/" + string;

         try (InputStream inStream = RenderComponent7.class.getResourceAsStream(str)) {
            if (inStream != null) {
               DrawComponent9.updateNext();
               byte[] byteValArr = inStream.readAllBytes();
               ByteBuffer byteBuffer = MemoryUtil.memAlloc(byteValArr.length).put(byteValArr).flip();

               try {
                  int num2 = NanoVG.nvgCreateImageMem(DrawComponent9.getLong(), 0, byteBuffer);
                  if (num2 > 0) {
                     num = -num2;
                  }
               } finally {
                  MemoryUtil.memFree(byteBuffer);
               }
            }
         } catch (Exception err) {
         }

         this.DR.put(string, num);
         return num;
      } else {
         return 0;
      }
   }

   public int computeInt(int i) {
      return i < 0 ? -i : this.DS.computeIfAbsent(i, integer -> NanoVGGL3.nvglCreateImageFromHandle(DrawComponent9.getLong(), integer, 1, 1, 65536));
   }

   @Override
   public void apply(int i, float f, float g, float h, float j, float k) {
      this.apply(i, f, g, h, j, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, k);
   }

   @Override
   public void apply(int i, float f, float g, float h, float j, float k, float l, float m, float n, float o, float p) {
      if (i != 0 && !(p <= 0.001F) && !(h <= 0.0F) && !(j <= 0.0F) && !(m <= 0.0F) && !(n <= 0.0F)) {
         int num = this.computeInt(i);
         if (num > 0) {
            long longVal = DrawComponent9.getLong();
            float fVal = h / m;
            float fVal2 = j / n;
            NanoVG.nvgSave(longVal);
            NanoVG.nvgImagePattern(longVal, f - k * fVal, g - l * fVal2, fVal, fVal2, 0.0F, num, p, NVGPAINT);
            NanoVG.nvgBeginPath(longVal);
            float fVal3 = Math.max(0.0F, Math.min(o, Math.min(h, j) / 2.0F));
            if (fVal3 > 0.0F) {
               NanoVG.nvgRoundedRect(longVal, f, g, h, j, fVal3);
            } else {
               NanoVG.nvgRect(longVal, f, g, h, j);
            }

            NanoVG.nvgFillPaint(longVal, NVGPAINT);
            NanoVG.nvgFill(longVal);
            NanoVG.nvgRestore(longVal);
         }
      }
   }

   public static boolean matches(float[] fs, boolean bl) {
      if (fs != null && fs.length >= 4) {
         long longVal = DrawComponent9.getLong();
         NanoVG.nvgBeginPath(longVal);
         NanoVG.nvgMoveTo(longVal, fs[0], fs[1]);

         for (byte byteVal = 2; byteVal + 1 < fs.length; byteVal += 2) {
            NanoVG.nvgLineTo(longVal, fs[byteVal], fs[byteVal + 1]);
         }

         if (bl) {
            NanoVG.nvgClosePath(longVal);
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void apply(float[] fs, int i) {
      if (i >>> 24 != 0 && matches(fs, true)) {
         long longVal = DrawComponent9.getLong();
         NanoVG.nvgFillColor(longVal, computeNVGColor(DM, i));
         NanoVG.nvgFill(longVal);
      }
   }

   @Override
   public void apply(float[] fs, boolean bl, float f, int i) {
      if (i >>> 24 != 0 && !(f <= 0.0F) && matches(fs, bl)) {
         long longVal = DrawComponent9.getLong();
         NanoVG.nvgLineJoin(longVal, 1);
         NanoVG.nvgLineCap(longVal, 1);
         NanoVG.nvgStrokeWidth(longVal, f);
         NanoVG.nvgStrokeColor(longVal, computeNVGColor(DM, i));
         NanoVG.nvgStroke(longVal);
      }
   }
}
