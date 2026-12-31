package kuro.render.draw;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.system.MemoryUtil;

public final class DrawComponent3 {
   public final Map<String, DrawComponent3.Entry> auxx = new HashMap<>();

   public static double computeDouble(double d) {
      return d / 2.0;
   }

   public DrawComponent3.Entry compute(long l, double d, double e, double f, double g) {
      int num = (int)Math.ceil(d);
      int num2 = (int)Math.ceil(e);
      String str = Math.round(d * 4.0) + "x" + Math.round(e * 4.0) + "r" + Math.round(f * 4.0) + "s" + Math.round(g * 8.0);
      DrawComponent3.Entry mapEntry = this.auxx.get(str);
      if (mapEntry != null) {
         return mapEntry;
      }

      int num3 = (int)Math.ceil(g * 3.0) + 2;
      int num4 = num + num3 * 2;
      int num5 = num2 + num3 * 2;
      if (num > 0 && num2 > 0 && num4 <= 4096 && num5 <= 4096) {
         float[] fValArr = new float[num4 * num5];

         for (int num6 = 0; num6 < num5; num6++) {
            for (int num7 = 0; num7 < num4; num7++) {
               int num8 = 0;

               for (int num9 = 0; num9 < 4; num9++) {
                  for (int num10 = 0; num10 < 4; num10++) {
                     double dVal = num7 + (num10 + 0.5) / 4.0 - num3;
                     double dVal2 = num6 + (num9 + 0.5) / 4.0 - num3;
                     if (matches(dVal, dVal2, d, e, f)) {
                        num8++;
                     }
                  }
               }

               fValArr[num6 * num4 + num7] = num8 / 16.0F;
            }
         }

         float[] fValArr2 = compute(compute(fValArr, num4, num5, g, true), num4, num5, g, false);
         ByteBuffer byteBuffer = MemoryUtil.memAlloc(num4 * num5);

         for (float fVal : fValArr2) {
            byteBuffer.put((byte)Math.round(Math.min(1.0F, Math.max(0.0F, fVal)) * 255.0F));
         }

         byteBuffer.flip();
         int num11 = GL33C.glGetInteger(32873);
         int num12 = GL33C.glGenTextures();
         GL33C.glBindTexture(3553, num12);
         DrawComponent8.update();
         GL33C.glTexImage2D(3553, 0, 33321, num4, num5, 0, 6403, 5121, byteBuffer);
         GL33C.glTexParameteri(3553, 10241, 9729);
         GL33C.glTexParameteri(3553, 10240, 9729);
         GL33C.glTexParameteri(3553, 10242, 33071);
         GL33C.glTexParameteri(3553, 10243, 33071);
         GL33C.glTexParameteriv(3553, 36422, new int[]{6403, 6403, 6403, 6403});
         GL33C.glBindTexture(3553, num11);
         MemoryUtil.memFree(byteBuffer);
         int num13 = NanoVGGL3.nvglCreateImageFromHandle(l, num12, num4, num5, 16);
         mapEntry = new DrawComponent3.Entry(num13, num12, num4, num5, num3);
         if (this.auxx.size() > 256) {
            this.auxx.clear();
         }

         this.auxx.put(str, mapEntry);
         return mapEntry;
      } else {
         return null;
      }
   }

   public static boolean matches(double d, double e, double f, double g, double h) {
      if (!(d < 0.0) && !(e < 0.0) && !(d > f) && !(e > g)) {
         h = Math.min(h, Math.min(f, g) / 2.0);
         double dVal = d < h ? h : (d > f - h ? f - h : d);
         double dVal2 = e < h ? h : (e > g - h ? g - h : e);
         double dVal3 = d - dVal;
         double dVal4 = e - dVal2;
         return dVal3 * dVal3 + dVal4 * dVal4 <= h * h;
      } else {
         return false;
      }
   }

   public static float[] compute(float[] fs, int i, int j, double d, boolean bl) {
      if (d < 0.05) {
         return fs;
      }

      int num = (int)Math.ceil(d * 3.0);
      double[] dValArr = new double[num * 2 + 1];
      double dVal = 0.0;

      for (int num2 = -num; num2 <= num; num2++) {
         dVal += dValArr[num2 + num] = Math.exp(-(num2 * num2) / (2.0 * d * d));
      }

      for (int num3 = 0; num3 < dValArr.length; num3++) {
         dValArr[num3] /= dVal;
      }

      float[] fValArr = new float[fs.length];

      for (int num4 = 0; num4 < j; num4++) {
         for (int num5 = 0; num5 < i; num5++) {
            double dVal2 = 0.0;

            for (int num6 = -num; num6 <= num; num6++) {
               int num7 = bl ? num5 + num6 : num5;
               int num8 = bl ? num4 : num4 + num6;
               if (num7 >= 0 && num8 >= 0 && num7 < i && num8 < j) {
                  dVal2 += fs[num8 * i + num7] * dValArr[num6 + num];
               }
            }

            fValArr[num4 * i + num5] = (float)dVal2;
         }
      }

      return fValArr;
   }

   public record Entry(int auy, int auz, int auA, int auB, int auC) {

      public int auCAlt() {
         return this.auy;
      }

      public int getIntAlt() {
         return this.auz;
      }

      public int getIntMain() {
         return this.auA;
      }

      public int getIntNext() {
         return this.auB;
      }

      public int getInt() {
         return this.auC;
      }
   }
}
