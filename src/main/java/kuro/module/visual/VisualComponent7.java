package kuro.module.visual;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import kuro.module.render.RenderApi;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryUtil;

public class VisualComponent7 implements RenderApi {
   public final VisualComponent4 Hh = VisualComponent4.getNext();
   public final Deque<Matrix4f> Hi = new ArrayDeque<>();
   public final Deque<Integer> Hj = new ArrayDeque<>();
   public Matrix4f Hk = new Matrix4f();
   public float Hl = 1.0F;
   public float Hm = 1.0F;
   public int CK = 0;
   public static final Map<String, Integer> Hn = new ConcurrentHashMap<>();

   public VisualComponent4 get() {
      return this.Hh;
   }

   public int computeInt(int i) {
      if (this.Hl >= 0.999F) {
         return i;
      }

      int num = i >> 24 & 0xFF;
      int num2 = i >> 16 & 0xFF;
      int num3 = i >> 8 & 0xFF;
      int num4 = i & 0xFF;
      num = Math.max(0, Math.min(255, (int)(num * this.Hl)));
      return num << 24 | num2 << 16 | num3 << 8 | num4;
   }

   @Override
   public void apply(float f, float g, float h, float i) {
      this.Hl = Math.max(0.0F, Math.min(1.0F, i));
      this.Hm = h;
      this.Hk = new Matrix4f().scale(h, h, 1.0F);
      this.Hi.clear();
      this.Hj.clear();
      this.CK = 0;
      Matrix4f mat = new Matrix4f().ortho(0.0F, f, g, 0.0F, -1000.0F, 1000.0F);
      this.Hh.apply(mat);
   }

   @Override
   public void updateNext() {
      this.Hh.updateMain();
   }

   @Override
   public void updateMain() {
      this.Hi.push(new Matrix4f(this.Hk));
      this.Hj.push(this.CK);
   }

   @Override
   public void updateAlt() {
      if (!this.Hi.isEmpty()) {
         this.Hk = this.Hi.pop();
      }

      if (!this.Hj.isEmpty()) {
         for (int num = this.Hj.pop(); this.CK > num; this.CK--) {
            this.Hh.updateSub();
         }
      }
   }

   @Override
   public void applyAlt(float f, float g, float h, float i) {
      if (!(h <= 0.0F) && !(i <= 0.0F)) {
         this.Hh.apply(f * this.Hm, g * this.Hm, h * this.Hm, i * this.Hm);
         this.CK++;
      }
   }

   @Override
   public void update() {
      if (this.CK > 0) {
         this.CK--;
         this.Hh.updateSub();
      }
   }

   @Override
   public void apply(float f, float g, float h, float i, int j) {
      this.Hh.apply(this.Hk, f, g, h, i, 0.0F, this.computeInt(j));
   }

   @Override
   public void applySub(float f, float g, float h, float i, float j, int k) {
      this.Hh.apply(this.Hk, f, g, h, i, j, this.computeInt(k));
   }

   @Override
   public void applyNext(float f, float g, float h, float i, float j, int k) {
      this.Hh.apply(this.Hk, f, g, h, i, j, j, 0.0F, 0.0F, this.computeInt(k));
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, float k, float l, float m, int n) {
      this.Hh.apply(this.Hk, f, g, h, i, j, k, l, m, this.computeInt(n));
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, int k) {
      int num = this.computeInt(k);
      this.apply(f, g, h, j, num);
      this.apply(f, g + i - j, h, j, num);
      this.apply(f, g + j, j, i - j * 2.0F, num);
      this.apply(f + h - j, g + j, j, i - j * 2.0F, num);
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, float k, int l) {
      this.Hh.apply(this.Hk, f, g, h, i, j, k, this.computeInt(l));
   }

   @Override
   public void apply(float f, float g, float h, int i) {
      this.Hh.apply(this.Hk, f - h, g - h, h * 2.0F, h * 2.0F, h, this.computeInt(i));
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, int k, int l, boolean bl) {
      int num = this.computeInt(k);
      int num2 = this.computeInt(l);
      if (bl) {
         this.Hh.apply(this.Hk, f, g, h, i, j, j, j, j, num, num, num2, num2);
      } else {
         this.Hh.apply(this.Hk, f, g, h, i, j, j, j, j, num, num2, num2, num);
      }
   }

   @Override
   public void applyMain(float f, float g, float h, float i, float j, int k) {
      float fVal = h - f;
      float fVal2 = i - g;
      float fVal3 = (float)Math.hypot(fVal, fVal2);
      if (!(fVal3 <= 0.001F)) {
         float fVal4 = (float)Math.atan2(fVal2, fVal);
         Matrix4f mat = new Matrix4f(this.Hk).translate(f, g, 0.0F).rotateZ(fVal4);
         this.Hh.apply(mat, 0.0F, -j * 0.5F, fVal3, j, j * 0.5F, this.computeInt(k));
      }
   }

   @Override
   public void apply(float f, float g, float h, float i, float j, int k, float l) {
      this.Hh.apply(this.Hk, f, g, h, i, j, this.computeInt(k), l);
   }

   @Override
   public void applyAlt(float f, float g, float h, float i, float j, int k) {
      int num = this.computeInt(k);
      this.Hh.applyAlt(this.Hk, f, g, h, i, j, 8.0F, num);
   }

   @Override
   public void apply(String string, float f, float g, float h, int i, int j) {
      if (string != null && !string.isEmpty()) {
         this.Hh.apply(this.Hk, string, f, g, h, this.computeInt(i), j);
      }
   }

   @Override
   public void apply(String string, float f, float g, float h, int i, int j, int k) {
      if (string != null && !string.isEmpty()) {
         this.Hh.apply(this.Hk, string, f + 0.75F, g + 0.75F, h, this.computeInt(j), k);
         this.Hh.apply(this.Hk, string, f, g, h, this.computeInt(i), k);
      }
   }

   @Override
   public float computeFloat(String string, float f) {
      return string != null && !string.isEmpty() ? this.Hh.get().computeFloat(string, f) : 0.0F;
   }

   @Override
   public void applyNext(float f, float g, float h, int i) {
      int num = this.computeInt(i);
      float fVal = h * 0.5F;
      float fVal2 = h * 0.35F;
      this.applyMain(f - fVal, g - fVal2, f, g + fVal2, 1.5F, num);
      this.applyMain(f, g + fVal2, f + fVal, g - fVal2, 1.5F, num);
   }

   @Override
   public void applyAlt(float f, float g, float h, int i) {
      int num = this.computeInt(i);
      float fVal = h * 0.5F;
      float fVal2 = h * 0.35F;
      this.applyMain(f - fVal2, g - fVal, f + fVal2, g, 1.5F, num);
      this.applyMain(f + fVal2, g, f - fVal2, g + fVal, 1.5F, num);
   }

   @Override
   public int computeInt(String string) {
      if (string != null && !string.isEmpty()) {
         Integer numObj = Hn.get(string);
         if (numObj != null) {
            return numObj;
         }

         try {
            InputStream inStream = VisualComponent7.class.getResourceAsStream(string);
            if (inStream == null && !string.startsWith("/")) {
               inStream = VisualComponent7.class.getResourceAsStream("/" + string);
            }

            if (inStream == null) {
               return 0;
            }

            BufferedImage bufferedImage = ImageIO.read(inStream);
            inStream.close();
            if (bufferedImage == null) {
               return 0;
            }

            int num = bufferedImage.getWidth();
            int num2 = bufferedImage.getHeight();
            int[] numArr = new int[num * num2];
            bufferedImage.getRGB(0, 0, num, num2, numArr, 0, num);
            ByteBuffer byteBuffer = MemoryUtil.memAlloc(num * num2 * 4);

            for (int num3 = 0; num3 < num2; num3++) {
               for (int num4 = 0; num4 < num; num4++) {
                  int num5 = numArr[num3 * num + num4];
                  byteBuffer.put((byte)(num5 >> 16 & 0xFF));
                  byteBuffer.put((byte)(num5 >> 8 & 0xFF));
                  byteBuffer.put((byte)(num5 & 0xFF));
                  byteBuffer.put((byte)(num5 >> 24 & 0xFF));
               }
            }

            byteBuffer.flip();
            int num6 = GL33.glGenTextures();
            GL33.glBindTexture(3553, num6);
            GL33.glTexParameteri(3553, 10241, 9729);
            GL33.glTexParameteri(3553, 10240, 9729);
            GL33.glTexParameteri(3553, 10242, 33071);
            GL33.glTexParameteri(3553, 10243, 33071);
            int num7 = GL33.glGetInteger(3315);
            int num8 = GL33.glGetInteger(3316);
            int num9 = GL33.glGetInteger(3317);
            GL33.glPixelStorei(3315, 0);
            GL33.glPixelStorei(3316, 0);
            GL33.glPixelStorei(3317, 1);
            GL33.glTexImage2D(3553, 0, 32856, num, num2, 0, 6408, 5121, byteBuffer);
            GL33.glPixelStorei(3315, num7);
            GL33.glPixelStorei(3316, num8);
            GL33.glPixelStorei(3317, num9);
            GL33.glBindTexture(3553, 0);
            MemoryUtil.memFree(byteBuffer);
            Hn.put(string, num6);
            return num6;
         } catch (Throwable err) {
            return 0;
         }
      } else {
         return 0;
      }
   }

   @Override
   public void apply(int i, float f, float g, float h, float j, float k) {
      if (i > 0 && !(k <= 0.001F)) {
         this.Hh.apply(this.Hk, i, f, g, h, j, 0.0F, k);
      }
   }

   @Override
   public void apply(int i, float f, float g, float h, float j, float k, float l, float m, float n, float o, float p) {
      if (i > 0 && !(p <= 0.001F)) {
         this.Hh.apply(this.Hk, i, f, g, h, j, k, l, m, n, o, p);
      }
   }
}
