package kuro.render.draw;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class DrawComponent2 {
   public static final int atu = 2048;
   public static final int atv = 4;
   public static final int atw = 1;
   public int Wn;
   public int atx;
   public int aty = 1;
   public int atz = 1;
   public int atA = 0;
   public final Map<Long, DrawComponent2.Entry> atB = new HashMap<>();
   public final Map<String, Integer> atC = new HashMap<>();

   public void update() {
      this.Wn = GL33C.glGenTextures();
      GL33C.glBindTexture(3553, this.Wn);
      DrawComponent8.update();
      ByteBuffer byteBuffer = MemoryUtil.memCalloc(4194304);
      GL33C.glTexImage2D(3553, 0, 33321, 2048, 2048, 0, 6403, 5121, byteBuffer);
      MemoryUtil.memFree(byteBuffer);
      GL33C.glTexParameteri(3553, 10241, 9728);
      GL33C.glTexParameteri(3553, 10240, 9728);
      GL33C.glTexParameteri(3553, 10242, 33071);
      GL33C.glTexParameteri(3553, 10243, 33071);
      GL33C.glTexParameteriv(3553, 36422, new int[]{6403, 6403, 6403, 6403});
   }

   public int computeInt(DrawComponent4 arg, double d) {
      String str = arg.asT + "@" + Math.round(d * 64.0);
      return this.atC.computeIfAbsent(str, string -> this.atC.size());
   }

   public static int computeInt(DrawData arg) {
      double dVal = 0.2126 * arg.asJAlt() + 0.7152 * arg.getDoubleNext() + 0.0722 * arg.getDouble();
      double dVal2 = Math.max(0.65, Math.min(1.0, 1.17 - 0.5 * dVal));
      return (int)Math.round(dVal2 * 40.0);
   }

   public DrawComponent2.Entry compute(DrawComponent4 arg, int i, double d, int j, int k) {
      long longVal = (long)this.computeInt(arg, d) << 40 | (long)k << 32 | (long)i << 2 | j;
      if (this.atB.containsKey(longVal)) {
         return this.atB.get(longVal);
      }

      DrawComponent2.Entry mapEntry = this.compute(arg, i, d, j, k / 40.0);
      this.atB.put(longVal, mapEntry);
      return mapEntry;
   }

   public DrawComponent2.Entry compute(DrawComponent4 arg, int i, double d, int j, double e) {
      float fVal = STBTruetype.stbtt_ScaleForMappingEmToPixels(arg.asV, (float)d);
      float fVal2 = j / 4.0F;
      MemoryStack memoryStack = MemoryStack.stackPush();

      int num;
      int num2;
      int num3;
      int num4;
      try {
         IntBuffer intBuffer = memoryStack.mallocInt(1);
         IntBuffer intBuffer2 = memoryStack.mallocInt(1);
         IntBuffer intBuffer3 = memoryStack.mallocInt(1);
         IntBuffer intBuffer4 = memoryStack.mallocInt(1);
         STBTruetype.stbtt_GetGlyphBitmapBoxSubpixel(arg.asV, i, fVal, fVal, fVal2, 0.0F, intBuffer, intBuffer2, intBuffer3, intBuffer4);
         num = intBuffer.get(0);
         num2 = intBuffer2.get(0);
         num3 = intBuffer3.get(0);
         num4 = intBuffer4.get(0);
      } catch (Throwable err) {
         if (memoryStack != null) {
            try {
               memoryStack.close();
            } catch (Throwable err2) {
               err.addSuppressed(err2);
            }
         }

         throw err;
      }

      if (memoryStack != null) {
         memoryStack.close();
      }

      int num5 = num3 - num;
      int num6 = num4 - num2;
      if (num5 > 0 && num6 > 0) {
         if (this.aty + num5 + 1 > 2048) {
            this.aty = 1;
            this.atz = this.atz + this.atA + 1;
            this.atA = 0;
         }

         if (this.atz + num6 + 1 > 2048) {
            this.updateAlt();
         }

         int num7 = this.aty;
         int num8 = this.atz;
         this.aty += num5 + 1;
         this.atA = Math.max(this.atA, num6);
         ByteBuffer byteBuffer = MemoryUtil.memCalloc(num5 * num6);
         STBTruetype.stbtt_MakeGlyphBitmapSubpixel(arg.asV, byteBuffer, num5, num6, num5, fVal, fVal, fVal2, 0.0F, i);
         if (e != 1.0) {
            for (int num9 = 0; num9 < num5 * num6; num9++) {
               int num10 = byteBuffer.get(num9) & 255;
               if (num10 != 0 && num10 != 255) {
                  byteBuffer.put(num9, (byte)Math.round(Math.pow(num10 / 255.0, e) * 255.0));
               }
            }
         }

         int num11 = GL33C.glGetInteger(32873);
         GL33C.glBindTexture(3553, this.Wn);
         DrawComponent8.update();
         GL33C.glTexSubImage2D(3553, 0, num7, num8, num5, num6, 6403, 5121, byteBuffer);
         GL33C.glBindTexture(3553, num11);
         MemoryUtil.memFree(byteBuffer);
         return new DrawComponent2.Entry(num7, num8, num5, num6, num, num2);
      } else {
         return null;
      }
   }

   public void updateAlt() {
      this.atB.clear();
      this.aty = 1;
      this.atz = 1;
      this.atA = 0;
   }

   public record Entry(int atD, int atE, int atF, int atG, int atH, int atI) {

      public int atIAlt() {
         return this.atD;
      }

      public int getInt() {
         return this.atE;
      }

      public int getIntSub() {
         return this.atF;
      }

      public int getIntNext() {
         return this.atG;
      }

      public int getIntAlt() {
         return this.atH;
      }

      public int getIntMain() {
         return this.atI;
      }
   }
}
