package kuro.module.world;

import java.util.ArrayList;
import kuro.module.render.RenderComponent5;
import net.minecraft.client.util.math.MatrixStack.Entry;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class WorldComponent27 {
   public static final Vector3f VECTOR3F = new Vector3f(0.35F, 0.85F, 0.4F).normalize();
   public static final float[][] AMOUNTARRAYARRAY;
   public static final float[][] AMOUNTARRAYARRAYAlt;
   public static final float[][] AMOUNTARRAYARRAYNext;
   public static boolean flag;
   public static final boolean FLAG = true;
   public static final Vector3f VECTOR3FAlt = new Vector3f();
   public static final Vector3f VECTOR3FNext = new Vector3f();
   public static final Vector3f VECTOR3FMain = new Vector3f();
   public static final Vector3f VECTOR3FSub;

   public static float[][] compute(float[][] fs) {
      ArrayList list = new ArrayList();

      for (float[] fValArr : fs) {
         float[] fValArr2 = compute(fValArr, 0, 3);
         float[] fValArr3 = compute(fValArr, 3, 6);
         float[] fValArr4 = compute(fValArr, 6, 0);
         list.add(new float[]{fValArr[0], fValArr[1], fValArr[2], fValArr2[0], fValArr2[1], fValArr2[2], fValArr4[0], fValArr4[1], fValArr4[2]});
         list.add(new float[]{fValArr[3], fValArr[4], fValArr[5], fValArr3[0], fValArr3[1], fValArr3[2], fValArr2[0], fValArr2[1], fValArr2[2]});
         list.add(new float[]{fValArr[6], fValArr[7], fValArr[8], fValArr4[0], fValArr4[1], fValArr4[2], fValArr3[0], fValArr3[1], fValArr3[2]});
         list.add(new float[]{fValArr2[0], fValArr2[1], fValArr2[2], fValArr3[0], fValArr3[1], fValArr3[2], fValArr4[0], fValArr4[1], fValArr4[2]});
      }

      return (float[][])list.toArray(new float[0][]);
   }

   public static void apply(float[] fs, int i) {
      float fVal = (float)Math.sqrt(fs[i] * fs[i] + fs[i + 1] * fs[i + 1] + fs[i + 2] * fs[i + 2]);
      fs[i] /= fVal;
      fs[i + 1] = fs[i + 1] / fVal;
      fs[i + 2] = fs[i + 2] / fVal;
   }

   public static float[] compute(float[] fs, int i, int j) {
      float[] fValArr = new float[]{(fs[i] + fs[j]) / 2.0F, (fs[i + 1] + fs[j + 1]) / 2.0F, (fs[i + 2] + fs[j + 2]) / 2.0F};
      apply(fValArr, 0);
      return fValArr;
   }

   public static void apply(RenderComponent5 arg, Entry entry, double d, double e, double f, float g, float h, float i, Quaternionf quaternionf, int j, float k) {
      Vector3f[] vector3fArr = new Vector3f[8];

      for (int num = 0; num < 8; num++) {
         vector3fArr[num] = quaternionf.transform(new Vector3f((num & 1) != 0 ? g : -g, (num & 2) != 0 ? h : -h, (num & 4) != 0 ? i : -i));
      }

      int[][] numArr = new int[][]{{1, 3, 7, 5}, {0, 4, 6, 2}, {2, 6, 7, 3}, {0, 1, 5, 4}, {4, 5, 7, 6}, {0, 2, 3, 1}};

      for (int[] numArr2 : numArr) {
         apply(arg, entry, d, e, f, VECTOR3FSub, j, k, vector3fArr[numArr2[0]], vector3fArr[numArr2[1]], vector3fArr[numArr2[2]], vector3fArr[numArr2[3]]);
      }
   }

   public static void apply(
      RenderComponent5 arg, Entry entry, double d, double e, double f, float g, float h, float i, boolean bl, int j, float k, float l, float m
   ) {
      float fVal = Math.max(g, Math.max(h, i));
      float[][] fValArr = flag
         ? (bl ? AMOUNTARRAYARRAYAlt : AMOUNTARRAYARRAY)
         : (bl ? AMOUNTARRAYARRAYNext : (fVal > 0.05F ? AMOUNTARRAYARRAYAlt : AMOUNTARRAYARRAY));

      for (float[] fValArr2 : fValArr) {
         Vector3f vector3f7 = computeVector3f(fValArr2, 0, g, h, i, l, m);
         Vector3f vector3f8 = computeVector3f(fValArr2, 3, g, h, i, l, m);
         Vector3f vector3f9 = computeVector3f(fValArr2, 6, g, h, i, l, m);
         Vector3f vector3f10 = new Vector3f(fValArr2[0] / g, fValArr2[1] / h, fValArr2[2] / i).normalize();
         Vector3f vector3f11 = new Vector3f(fValArr2[3] / g, fValArr2[4] / h, fValArr2[5] / i).normalize();
         Vector3f vector3f12 = new Vector3f(fValArr2[6] / g, fValArr2[7] / h, fValArr2[8] / i).normalize();
         apply(arg, entry, d, e, f, j, k, vector3f7, vector3f8, vector3f9, vector3f10, vector3f11, vector3f12);
      }
   }

   public static Vector3f computeVector3f(float[] fs, int i, float f, float g, float h, float j, float k) {
      float fVal = 1.0F;
      if (j > 0.0F) {
         fVal += j * (float)(Math.sin(fs[i] * 4.1 + k) * Math.sin(fs[i + 1] * 3.7 + k * 1.3) * Math.sin(fs[i + 2] * 4.3 + k * 0.7) * 2.2);
      }

      return new Vector3f(fs[i] * f * fVal, fs[i + 1] * g * fVal, fs[i + 2] * h * fVal);
   }

   public static void apply(RenderComponent5 arg, Entry entry, double d, double e, double f, float g, float h, Quaternionf quaternionf, int i, float j, float k) {
      Vector3f vector3f7 = quaternionf.transform(new Vector3f(0.0F, g, 0.0F));
      Vector3f vector3f8 = quaternionf.transform(new Vector3f(0.0F, -g * 0.5F, 0.0F));
      Vector3f[] vector3fArr = new Vector3f[6];

      for (int num = 0; num < 6; num++) {
         double dVal = num * Math.PI / 3.0 + k;
         float fVal = h * (0.75F + 0.25F * (float)Math.sin(k * 7.0F + num * 2.3));
         vector3fArr[num] = quaternionf.transform(
            new Vector3f((float)Math.cos(dVal) * fVal, g * 0.08F * (float)Math.sin(k * 5.0F + num), (float)Math.sin(dVal) * fVal)
         );
      }

      for (int num2 = 0; num2 < 6; num2++) {
         Vector3f vector3f9 = vector3fArr[num2];
         Vector3f vector3f10 = vector3fArr[(num2 + 1) % 6];
         int num3 = (num2 & 1) == 0 ? i : computeIntAlt(i, 0.18F);
         apply(arg, entry, d, e, f, VECTOR3FSub, num3, j, vector3f7, vector3f9, vector3f10, vector3f10);
         apply(arg, entry, d, e, f, VECTOR3FSub, num3, j, vector3f8, vector3f10, vector3f9, vector3f9);
      }
   }

   public static void applyAlt(
      RenderComponent5 arg, Entry entry, double d, double e, double f, float g, float h, Quaternionf quaternionf, int i, float j, float k
   ) {
      byte byteVal = 5;
      Vector3f[] vector3fArr = new Vector3f[byteVal];
      Vector3f[] vector3fArr2 = new Vector3f[byteVal];

      for (int num = 0; num < byteVal; num++) {
         double dVal = num * Math.PI * 2.0 / byteVal + k * 3.0F;
         float fVal = g * (0.65F + 0.4F * (float)Math.abs(Math.sin(k * 11.0F + num * 1.9)));
         float fVal2 = (float)Math.cos(dVal) * fVal;
         float fVal3 = (float)Math.sin(dVal) * fVal;
         vector3fArr[num] = quaternionf.transform(new Vector3f(fVal2, h, fVal3));
         vector3fArr2[num] = quaternionf.transform(new Vector3f(fVal2, -h, fVal3));
      }

      Vector3f vector3f7 = quaternionf.transform(new Vector3f(0.0F, h, 0.0F));
      Vector3f vector3f8 = quaternionf.transform(new Vector3f(0.0F, -h, 0.0F));
      int num2 = computeInt(i, 0.25F);

      for (int num3 = 0; num3 < byteVal; num3++) {
         int num4 = (num3 + 1) % byteVal;
         apply(arg, entry, d, e, f, VECTOR3FSub, i, j, vector3f7, vector3fArr[num3], vector3fArr[num4], vector3fArr[num4]);
         apply(arg, entry, d, e, f, VECTOR3FSub, i, j, vector3f8, vector3fArr2[num4], vector3fArr2[num3], vector3fArr2[num3]);
         apply(arg, entry, d, e, f, VECTOR3FSub, num2, j, vector3fArr[num3], vector3fArr2[num3], vector3fArr2[num4], vector3fArr[num4]);
      }
   }

   public static void apply(RenderComponent5 arg, Entry entry, double d, double e, double f, float g, int i, int j, float h, float k) {
      float[][] fValArr = new float[11][];

      for (int num = 0; num <= 6; num++) {
         double dVal = num / 6.0 * Math.PI / 2.0;
         fValArr[num] = new float[]{(float)Math.sin(dVal) * 0.75F, 0.25F + (float)Math.cos(dVal) * 0.75F};
      }

      fValArr[7] = new float[]{0.8F, -0.15F};
      fValArr[8] = new float[]{0.86F, -0.5F};
      fValArr[9] = new float[]{0.93F, -0.82F};
      fValArr[10] = new float[]{0.98F, -1.05F};
      int num2 = flag ? 9 : 18;
      float fVal = (float)Math.atan2(-d, -f);
      Vector3f[][] vector3fArr = new Vector3f[fValArr.length][num2];

      for (int num3 = 0; num3 < fValArr.length; num3++) {
         float fVal2 = Math.max(0.0F, -fValArr[num3][1]);
         float fVal3 = (float)Math.sin(k * 0.6F) * 0.12F * fVal2;

         for (int num4 = 0; num4 < num2; num4++) {
            double dVal2 = fVal + num4 * Math.PI * 2.0 / num2;
            float fVal4 = num3 == fValArr.length - 1 ? 0.16F * (float)Math.sin(num4 * Math.PI * 2.0 / num2 * 6.0 + k) : 0.0F;
            vector3fArr[num3][num4] = new Vector3f(
               (float)Math.sin(dVal2) * fValArr[num3][0] * g + fVal3 * g, (fValArr[num3][1] + fVal4) * g, (float)Math.cos(dVal2) * fValArr[num3][0] * g
            );
         }
      }

      for (int num5 = 0; num5 + 1 < fValArr.length; num5++) {
         for (int num6 = 0; num6 < num2; num6++) {
            int num7 = (num6 + 1) % num2;
            Vector3f vector3f7 = vector3fArr[num5][num6];
            Vector3f vector3f8 = vector3fArr[num5][num7];
            Vector3f vector3f9 = vector3fArr[num5 + 1][num7];
            Vector3f vector3f10 = vector3fArr[num5 + 1][num6];
            Vector3f vector3f11 = new Vector3f(0.0F, (vector3f7.y + vector3f9.y) / 2.0F, 0.0F);
            if (num5 < 6) {
               Vector3f vector3f12 = new Vector3f(0.0F, 0.25F * g, 0.0F);
               apply(
                  arg,
                  entry,
                  d,
                  e,
                  f,
                  i,
                  h,
                  vector3f7,
                  vector3f8,
                  vector3f9,
                  new Vector3f(vector3f7).sub(vector3f12).normalize(),
                  new Vector3f(vector3f8).sub(vector3f12).normalize(),
                  new Vector3f(vector3f9).sub(vector3f12).normalize()
               );
               apply(
                  arg,
                  entry,
                  d,
                  e,
                  f,
                  i,
                  h,
                  vector3f7,
                  vector3f9,
                  vector3f10,
                  new Vector3f(vector3f7).sub(vector3f12).normalize(),
                  new Vector3f(vector3f9).sub(vector3f12).normalize(),
                  new Vector3f(vector3f10).sub(vector3f12).normalize()
               );
            } else {
               apply(arg, entry, d, e, f, vector3f11, i, h, vector3f7, vector3f8, vector3f9, vector3f10);
            }
         }
      }

      for (byte byteVal = -1; byteVal <= 1; byteVal += 2) {
         double dVal3 = fVal + byteVal * 0.38;
         double dVal4 = d + Math.sin(dVal3) * 0.7 * g;
         double dVal5 = f + Math.cos(dVal3) * 0.7 * g;
         apply(arg, entry, dVal4, e + 0.32 * g, dVal5, 0.11F * g, 0.16F * g, 0.11F * g, false, j, 0.0F, 0.0F, 0.0F);
      }
   }

   public static void apply(
      RenderComponent5 arg,
      Entry entry,
      double d,
      double e,
      double f,
      Vector3f vector3f,
      int i,
      float g,
      Vector3f vector3f2,
      Vector3f vector3f3,
      Vector3f vector3f4,
      Vector3f vector3f5
   ) {
      Vector3f vector3f7 = new Vector3f(vector3f3).sub(vector3f2).cross(new Vector3f(vector3f4).sub(vector3f2));
      if (vector3f7.lengthSquared() < 1.0E-12F) {
         vector3f7 = new Vector3f(vector3f5).sub(vector3f2).cross(new Vector3f(vector3f4).sub(vector3f2));
      }

      if (!(vector3f7.lengthSquared() < 1.0E-12F)) {
         vector3f7.normalize();
         Vector3f vector3f8 = new Vector3f(vector3f2).add(vector3f3).add(vector3f4).add(vector3f5).mul(0.25F).sub(vector3f);
         if (vector3f7.dot(vector3f8) < 0.0F) {
            vector3f7.negate();
         }

         int num = computeInt(i, vector3f7, g, d, e, f, vector3f2);
         int num2 = computeInt(i, vector3f7, g, d, e, f, vector3f3);
         int num3 = computeInt(i, vector3f7, g, d, e, f, vector3f4);
         int num4 = computeInt(i, vector3f7, g, d, e, f, vector3f5);
         apply(arg, entry, d, e, f, vector3f2, num);
         apply(arg, entry, d, e, f, vector3f3, num2);
         apply(arg, entry, d, e, f, vector3f4, num3);
         apply(arg, entry, d, e, f, vector3f5, num4);
         apply(arg, entry, d, e, f, vector3f5, num4);
         apply(arg, entry, d, e, f, vector3f4, num3);
         apply(arg, entry, d, e, f, vector3f3, num2);
         apply(arg, entry, d, e, f, vector3f2, num);
      }
   }

   public static void apply(
      RenderComponent5 arg,
      Entry entry,
      double d,
      double e,
      double f,
      int i,
      float g,
      Vector3f vector3f,
      Vector3f vector3f2,
      Vector3f vector3f3,
      Vector3f vector3f4,
      Vector3f vector3f5,
      Vector3f vector3f6
   ) {
      int num = computeInt(i, vector3f4, g, d, e, f, vector3f);
      int num2 = computeInt(i, vector3f5, g, d, e, f, vector3f2);
      int num3 = computeInt(i, vector3f6, g, d, e, f, vector3f3);
      apply(arg, entry, d, e, f, vector3f, num);
      apply(arg, entry, d, e, f, vector3f2, num2);
      apply(arg, entry, d, e, f, vector3f3, num3);
      apply(arg, entry, d, e, f, vector3f3, num3);
      apply(arg, entry, d, e, f, vector3f3, num3);
      apply(arg, entry, d, e, f, vector3f3, num3);
      apply(arg, entry, d, e, f, vector3f2, num2);
      apply(arg, entry, d, e, f, vector3f, num);
   }

   public static int computeInt(int i, Vector3f vector3f, float f, double d, double e, double g, Vector3f vector3f2) {
      Vector3f vector3f7 = VECTOR3FAlt.set((float)(-(d + vector3f2.x)), (float)(-(e + vector3f2.y)), (float)(-(g + vector3f2.z)));
      if (vector3f7.lengthSquared() < 1.0E-8F) {
         vector3f7.set(0.0F, 0.0F, 1.0F);
      }

      vector3f7.normalize();
      float fVal = vector3f.dot(vector3f7);
      Vector3f vector3f8 = fVal < 0.0F ? VECTOR3FMain.set(vector3f).negate() : vector3f;
      float fVal2 = 0.36F + 0.58F * Math.max(0.0F, vector3f8.dot(VECTOR3F)) + 0.1F * Math.max(0.0F, vector3f8.y);
      fVal2 += (1.05F - fVal2) * Math.max(0.0F, Math.min(1.0F, f));
      float fVal3 = 0.0F;
      float fVal4 = 0.0F;
      if (!flag) {
         float fVal5 = Math.max(0.0F, vector3f8.dot(VECTOR3FNext.set(VECTOR3F).add(vector3f7).normalize()));
         float fVal6 = fVal5 * fVal5;
         fVal6 *= fVal6;
         float fVal7 = fVal6 * fVal6;
         fVal3 = fVal7 * fVal7 * fVal7 * fVal6 * 0.5F * (1.0F - f * 0.6F);
         float fVal8 = 1.0F - Math.abs(fVal);
         fVal4 = fVal8 * fVal8 * fVal8 * 0.18F;
      }

      int num = (int)Math.min(255.0F, (i >> 16 & 0xFF) * (fVal2 + fVal4) + 255.0F * fVal3);
      int num2 = (int)Math.min(255.0F, (i >> 8 & 0xFF) * (fVal2 + fVal4) + 255.0F * fVal3);
      int num3 = (int)Math.min(255.0F, (i & 0xFF) * (fVal2 + fVal4) + 255.0F * fVal3);
      return i & 0xFF000000 | num << 16 | num2 << 8 | num3;
   }

   public static void apply(RenderComponent5 arg, Entry entry, double d, double e, double f, Vector3f vector3f, int i) {
      arg.vertex(entry, (float)(d + vector3f.x), (float)(e + vector3f.y), (float)(f + vector3f.z)).color(i);
   }

   public static int computeInt(int i, Vector3f vector3f, float f) {
      float fVal = 0.4F + 0.6F * Math.max(0.0F, vector3f.dot(VECTOR3F)) + 0.08F * Math.max(0.0F, vector3f.y);
      fVal += (1.05F - fVal) * Math.max(0.0F, Math.min(1.0F, f));
      int num = Math.min(255, Math.round((i >> 16 & 0xFF) * fVal));
      int num2 = Math.min(255, Math.round((i >> 8 & 0xFF) * fVal));
      int num3 = Math.min(255, Math.round((i & 0xFF) * fVal));
      return i & 0xFF000000 | num << 16 | num2 << 8 | num3;
   }

   public static int computeIntAlt(int i, float f) {
      return computeInt(i, -1, f);
   }

   public static int computeInt(int i, float f) {
      return computeInt(i, -16777216, f);
   }

   public static int computeInt(int i, int j, float f) {
      int num = (int)((i >> 16 & 0xFF) + ((j >> 16 & 0xFF) - (i >> 16 & 0xFF)) * f);
      int num2 = (int)((i >> 8 & 0xFF) + ((j >> 8 & 0xFF) - (i >> 8 & 0xFF)) * f);
      int num3 = (int)((i & 0xFF) + ((j & 0xFF) - (i & 0xFF)) * f);
      return i & 0xFF000000 | num << 16 | num2 << 8 | num3;
   }

   public static Quaternionf computeQuaternionf(float f, float g) {
      Vector3f vector3f7 = new Vector3f((float)Math.sin(f * 12.9), (float)Math.cos(f * 7.3), (float)Math.sin(f * 4.1 + 1.0)).normalize();
      return new Quaternionf().rotateAxis(g + f * 6.28F, vector3f7.x, vector3f7.y, vector3f7.z);
   }

   static {
      float fVal = (1.0F + (float)Math.sqrt(5.0)) / 2.0F;
      float[][] fValArr = new float[][]{
         {-1.0F, fVal, 0.0F},
         {1.0F, fVal, 0.0F},
         {-1.0F, -fVal, 0.0F},
         {1.0F, -fVal, 0.0F},
         {0.0F, -1.0F, fVal},
         {0.0F, 1.0F, fVal},
         {0.0F, -1.0F, -fVal},
         {0.0F, 1.0F, -fVal},
         {fVal, 0.0F, -1.0F},
         {fVal, 0.0F, 1.0F},
         {-fVal, 0.0F, -1.0F},
         {-fVal, 0.0F, 1.0F}
      };
      int[][] numArr = new int[][]{
         {0, 11, 5},
         {0, 5, 1},
         {0, 1, 7},
         {0, 7, 10},
         {0, 10, 11},
         {1, 5, 9},
         {5, 11, 4},
         {11, 10, 2},
         {10, 7, 6},
         {7, 1, 8},
         {3, 9, 4},
         {3, 4, 2},
         {3, 2, 6},
         {3, 6, 8},
         {3, 8, 9},
         {4, 9, 5},
         {2, 4, 11},
         {6, 2, 10},
         {8, 6, 7},
         {9, 8, 1}
      };
      ArrayList list = new ArrayList();

      for (int[] numArr2 : numArr) {
         list.add(
            new float[]{
               fValArr[numArr2[0]][0],
               fValArr[numArr2[0]][1],
               fValArr[numArr2[0]][2],
               fValArr[numArr2[1]][0],
               fValArr[numArr2[1]][1],
               fValArr[numArr2[1]][2],
               fValArr[numArr2[2]][0],
               fValArr[numArr2[2]][1],
               fValArr[numArr2[2]][2]
            }
         );
      }

      for (float[] fValArr2 : (Iterable<float[]>)list) {
         for (byte byteVal = 0; byteVal < 9; byteVal += 3) {
            apply(fValArr2, byteVal);
         }
      }

      AMOUNTARRAYARRAY = (float[][])list.toArray(new float[0][]);
      AMOUNTARRAYARRAYAlt = compute(AMOUNTARRAYARRAY);
      AMOUNTARRAYARRAYNext = compute(AMOUNTARRAYARRAYAlt);
      VECTOR3FSub = new Vector3f();
   }
}
