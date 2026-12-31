package kuro.module.render;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;

public final class RenderComponent5 implements VertexConsumer {
   public static final byte Dj = 0;
   public static final byte Dk = 1;
   public static final byte Dl = 2;
   public static final byte Dm = 3;
   public static final byte Dn = 4;
   public static final byte BYTEVAL = 5;
   public static final byte Dp = 6;
   public static final byte Dq = 7;
   public byte[] Dr = new byte[512];
   public float[] Ds = new float[2048];
   public int Dt;
   public int Du;

   public boolean check() {
      return this.Dt == 0;
   }

   public void update() {
      this.Dt = 0;
      this.Du = 0;
   }

   public void apply(int i, float f) {
      this.apply(i, 1);
      this.Ds[this.Du++] = f;
   }

   public void apply(int i, float f, float g) {
      this.apply(i, 2);
      this.Ds[this.Du++] = f;
      this.Ds[this.Du++] = g;
   }

   public void apply(int i, float f, float g, float h) {
      this.apply(i, 3);
      this.Ds[this.Du++] = f;
      this.Ds[this.Du++] = g;
      this.Ds[this.Du++] = h;
   }

   public void apply(int i, float f, float g, float h, float j) {
      this.apply(i, 4);
      this.Ds[this.Du++] = f;
      this.Ds[this.Du++] = g;
      this.Ds[this.Du++] = h;
      this.Ds[this.Du++] = j;
   }

   public void apply(int i, int j) {
      if (this.Dt == this.Dr.length) {
         byte[] byteValArr = new byte[this.Dr.length * 2];
         System.arraycopy(this.Dr, 0, byteValArr, 0, this.Dr.length);
         this.Dr = byteValArr;
      }

      this.Dr[this.Dt++] = (byte)i;
      if (this.Du + j > this.Ds.length) {
         int num = this.Ds.length;

         while (this.Du + j > num) {
            num *= 2;
         }

         float[] fValArr = new float[num];
         System.arraycopy(this.Ds, 0, fValArr, 0, this.Ds.length);
         this.Ds = fValArr;
      }
   }

   public VertexConsumer vertex(float x, float y, float z) {
      this.apply(0, x, y, z);
      return this;
   }

   public VertexConsumer color(int red, int green, int blue, int alpha) {
      this.apply(1, red, green, blue, alpha);
      return this;
   }

   public VertexConsumer color(int argb) {
      this.apply(1, argb >> 16 & 0xFF, argb >> 8 & 0xFF, argb & 0xFF, argb >>> 24 & 0xFF);
      return this;
   }

   public VertexConsumer normal(float x, float y, float z) {
      this.apply(2, x, y, z);
      return this;
   }

   public VertexConsumer lineWidth(float width) {
      this.apply(3, width);
      return this;
   }

   public VertexConsumer texture(float u, float v) {
      this.apply(4, u, v);
      return this;
   }

   public VertexConsumer overlay(int u, int v) {
      this.apply(5, u, v);
      return this;
   }

   public VertexConsumer light(int u, int v) {
      this.apply(6, u, v);
      return this;
   }

   public void apply(Entry entry, VertexConsumer vertexConsumer) {
      int num = 0;

      for (int num2 = 0; num2 < this.Dt; num2++) {
         if (this.Dr[num2] == 0) {
            num++;
         }
      }

      float[] fValArr = new float[num * 3];
      int num3 = 0;
      int num4 = 0;

      for (int num5 = 0; num5 < this.Dt; num5++) {
         if (this.Dr[num5] == 0) {
            fValArr[num4 * 3] = this.Ds[num3];
            fValArr[num4 * 3 + 1] = this.Ds[num3 + 1];
            fValArr[num4 * 3 + 2] = this.Ds[num3 + 2];
            num4++;
         }

         num3 += computeInt(this.Dr[num5]);
      }

      num3 = 0;
      num4 = -1;
      boolean flag = true;
      boolean flag2 = true;

      for (int num6 = 0; num6 < this.Dt; num6++) {
         switch (this.Dr[num6]) {
            case 0:
               if (num4 >= 0) {
                  apply(entry, vertexConsumer, fValArr, num4, num, flag, flag2);
               }

               vertexConsumer.vertex(entry, this.Ds[num3], this.Ds[num3 + 1], this.Ds[num3 + 2]);
               num4++;
               flag = false;
               flag2 = false;
               break;
            case 1:
               vertexConsumer.color((int)this.Ds[num3], (int)this.Ds[num3 + 1], (int)this.Ds[num3 + 2], (int)this.Ds[num3 + 3]);
               break;
            case 2:
               vertexConsumer.normal(this.Ds[num3], this.Ds[num3 + 1], this.Ds[num3 + 2]);
               flag = true;
               break;
            case 3:
               vertexConsumer.lineWidth(this.Ds[num3]);
               flag2 = true;
               break;
            case 4:
               vertexConsumer.texture(this.Ds[num3], this.Ds[num3 + 1]);
               break;
            case 5:
               vertexConsumer.overlay((int)this.Ds[num3], (int)this.Ds[num3 + 1]);
               break;
            case 6:
               vertexConsumer.light((int)this.Ds[num3], (int)this.Ds[num3 + 1]);
         }

         num3 += computeInt(this.Dr[num6]);
      }

      if (num4 >= 0) {
         apply(entry, vertexConsumer, fValArr, num4, num, flag, flag2);
      }
   }

   public void apply(RenderComponent5.Contract arg) {
      float[] fValArr = new float[12];
      int[] numArr = new int[4];
      int num = 0;
      int num2 = -1;

      for (int num3 = 0; num3 < this.Dt; num3++) {
         if (this.Dr[num3] == 0) {
            if (num2 == 3) {
               arg.quad(fValArr, numArr);
               num2 = -1;
            }

            System.arraycopy(this.Ds, num, fValArr, ++num2 * 3, 3);
            numArr[num2] = -1;
         } else if (this.Dr[num3] == 1 && num2 >= 0) {
            numArr[num2] = (int)this.Ds[num + 3] << 24 | (int)this.Ds[num] << 16 | (int)this.Ds[num + 1] << 8 | (int)this.Ds[num + 2];
         }

         num += computeInt(this.Dr[num3]);
      }

      if (num2 == 3) {
         arg.quad(fValArr, numArr);
      }
   }

   public static int computeInt(int i) {
      return switch (i) {
         case 0, 2 -> 3;
         case 1 -> 4;
         case 3 -> 1;
         case 4, 5, 6, 7 -> 2;
         default -> 0;
      };
   }

   public static void apply(Entry entry, VertexConsumer vertexConsumer, float[] fs, int i, int j, boolean bl, boolean bl2) {
      if (!bl) {
         int num = (i & 1) == 0 ? i + 1 : i - 1;
         float fVal = 0.0F;
         float fVal2 = 1.0F;
         float fVal3 = 0.0F;
         if (num >= 0 && num < j) {
            float fVal4 = fs[num * 3] - fs[i * 3];
            float fVal5 = fs[num * 3 + 1] - fs[i * 3 + 1];
            float fVal6 = fs[num * 3 + 2] - fs[i * 3 + 2];
            if ((i & 1) == 1) {
               fVal4 = -fVal4;
               fVal5 = -fVal5;
               fVal6 = -fVal6;
            }

            float fVal7 = (float)Math.sqrt(fVal4 * fVal4 + fVal5 * fVal5 + fVal6 * fVal6);
            if (fVal7 > 1.0E-6F) {
               fVal = fVal4 / fVal7;
               fVal2 = fVal5 / fVal7;
               fVal3 = fVal6 / fVal7;
            }
         }

         vertexConsumer.normal(entry, fVal, fVal2, fVal3);
      }

      if (!bl2) {
         vertexConsumer.lineWidth(1.0F);
      }
   }

   public interface Contract {
      void quad(float[] fs, int[] is);
   }
}
