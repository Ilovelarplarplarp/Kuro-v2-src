package kuro.cosmetics.knife;

import java.util.ArrayList;
import java.util.List;

public final class KnifeComponent2 {
   public static final int Hw = -15331317;
   public final List<KnifeComponent2.Part> Hx = new ArrayList<>();
   public float Hy = 0.3F;
   public float Hz = 1.0F;
   public static final int[][] HA = new int[][]{
      {1, -1, -1, 1, 1, -1, 1, 1, 1, 1, -1, 1},
      {-1, -1, -1, -1, -1, 1, -1, 1, 1, -1, 1, -1},
      {-1, 1, -1, -1, 1, 1, 1, 1, 1, 1, 1, -1},
      {-1, -1, -1, 1, -1, -1, 1, -1, 1, -1, -1, 1},
      {-1, -1, 1, 1, -1, 1, 1, 1, 1, -1, 1, 1},
      {-1, -1, -1, -1, 1, -1, 1, 1, -1, 1, -1, -1}
   };

   public void update() {
      this.Hx.clear();
   }

   public KnifeComponent2.Part compute(float[] fs, float[] gs, float f, float g, int i, int j, int k, int l) {
      KnifeComponent2.Part part = new KnifeComponent2.Part();
      apply(part.HH, fs, gs, f, g, i, j, k, l, 0.0F);
      if (this.Hy > 0.0F) {
         apply(part.HI, fs, gs, f, g, i, -15331317, -15331317, 0, this.Hy);
      }

      this.Hx.add(part);
      return part;
   }

   public static void apply(List<KnifeComponent2.Entry> list, float[] fs, float[] gs, float f, float g, int i, int j, int k, int l, float h) {
      float[] fValArr = computeAlt(gs[0] - fs[0], gs[1] - fs[1], gs[2] - fs[2]);
      float[] fValArr2 = compute(compute(fValArr, Math.abs(fValArr[1]) < 0.9F ? compute(0.0F, 1.0F, 0.0F) : compute(1.0F, 0.0F, 0.0F)));
      float[] fValArr3 = compute(fValArr, fValArr2);
      float[] fValArr4 = computeAlt(fs, fValArr, -h);
      float[] fValArr5 = computeAlt(gs, fValArr, h);
      float fVal = f + h;
      float fVal2 = g + h;
      float[] fValArr6 = new float[i * 3];
      float[] fValArr7 = new float[i * 3];

      for (int num = 0; num < i; num++) {
         double dVal = (Math.PI * 2) * num / i;
         float fVal3 = (float)Math.cos(dVal);
         float fVal4 = (float)Math.sin(dVal);

         for (int num2 = 0; num2 < 3; num2++) {
            float fVal5 = fValArr2[num2] * fVal3 + fValArr3[num2] * fVal4;
            fValArr6[num * 3 + num2] = fValArr4[num2] + fVal5 * fVal;
            fValArr7[num * 3 + num2] = fValArr5[num2] + fVal5 * fVal2;
         }
      }

      for (int num3 = 0; num3 < i; num3++) {
         int num4 = (num3 + 1) % i;
         double dVal2 = (Math.PI * 2) * (num3 + 0.5) / i;
         float fVal6 = (float)Math.cos(dVal2);
         float fVal7 = (float)Math.sin(dVal2);
         int num5 = l != 0 ? computeInt(j, l, 0.06F + 0.26F * computeFloat(num3)) : j;
         list.add(
            new KnifeComponent2.Entry(
               new float[]{
                  fValArr6[num3 * 3],
                  fValArr6[num3 * 3 + 1],
                  fValArr6[num3 * 3 + 2],
                  fValArr6[num4 * 3],
                  fValArr6[num4 * 3 + 1],
                  fValArr6[num4 * 3 + 2],
                  fValArr7[num4 * 3],
                  fValArr7[num4 * 3 + 1],
                  fValArr7[num4 * 3 + 2],
                  fValArr7[num3 * 3],
                  fValArr7[num3 * 3 + 1],
                  fValArr7[num3 * 3 + 2]
               },
               num5,
               fValArr2[0] * fVal6 + fValArr3[0] * fVal7,
               fValArr2[1] * fVal6 + fValArr3[1] * fVal7,
               fValArr2[2] * fVal6 + fValArr3[2] * fVal7,
               0.0F
            )
         );
      }

      list.add(new KnifeComponent2.Entry(fValArr6, k, -fValArr[0], -fValArr[1], -fValArr[2], 0.0F));
      list.add(new KnifeComponent2.Entry(fValArr7, k, fValArr[0], fValArr[1], fValArr[2], 0.0F));
   }

   public KnifeComponent2.Part compute(float[] fs, float f, int i) {
      KnifeComponent2.Part part = new KnifeComponent2.Part();
      apply(part.HH, fs, f, i);
      if (this.Hy > 0.0F) {
         apply(part.HI, fs, f + this.Hy, -15331317);
      }

      this.Hx.add(part);
      return part;
   }

   public static void apply(List<KnifeComponent2.Entry> list, float[] fs, float f, int i) {
      byte byteVal = 4;
      byte byteVal2 = 8;

      for (int num = 0; num < byteVal; num++) {
         double dVal = Math.PI * num / byteVal - (Math.PI / 2);
         double dVal2 = Math.PI * (num + 1) / byteVal - (Math.PI / 2);
         double dVal3 = (dVal + dVal2) / 2.0;

         for (int num2 = 0; num2 < byteVal2; num2++) {
            double dVal4 = (Math.PI * 2) * num2 / byteVal2;
            double dVal5 = (Math.PI * 2) * (num2 + 1) / byteVal2;
            double dVal6 = (dVal4 + dVal5) / 2.0;
            boolean flag = num == 0;
            boolean flag2 = num == byteVal - 1;
            float[] fValArr = new float[!flag && !flag2 ? 12 : 9];
            int num3 = 0;
            apply(fValArr, num3++, fs, f, dVal, dVal4);
            if (!flag) {
               apply(fValArr, num3++, fs, f, dVal, dVal5);
            }

            apply(fValArr, num3++, fs, f, dVal2, dVal5);
            if (!flag2) {
               apply(fValArr, num3, fs, f, dVal2, dVal4);
            }

            list.add(
               new KnifeComponent2.Entry(
                  fValArr, i, (float)(Math.cos(dVal3) * Math.cos(dVal6)), (float)Math.sin(dVal3), (float)(Math.cos(dVal3) * Math.sin(dVal6)), 0.0F
               )
            );
         }
      }
   }

   public static void apply(float[] fs, int i, float[] gs, float f, double d, double e) {
      fs[i * 3] = gs[0] + f * (float)(Math.cos(d) * Math.cos(e));
      fs[i * 3 + 1] = gs[1] + f * (float)Math.sin(d);
      fs[i * 3 + 2] = gs[2] + f * (float)(Math.cos(d) * Math.sin(e));
   }

   public KnifeComponent2.Part compute(float[] fs, float[] gs, float[] hs, float[] is, float f, float g, float h, int i) {
      KnifeComponent2.Part part = new KnifeComponent2.Part();
      apply(part.HH, fs, gs, hs, is, f, g, h, i);
      if (this.Hy > 0.0F) {
         apply(part.HI, fs, gs, hs, is, f + this.Hy, g + this.Hy, h + this.Hy, -15331317);
      }

      this.Hx.add(part);
      return part;
   }

   public KnifeComponent2.Part compute(float[] fs, float f, float g, float h, int i) {
      return this.compute(fs, compute(1.0F, 0.0F, 0.0F), compute(0.0F, 1.0F, 0.0F), compute(0.0F, 0.0F, 1.0F), f, g, h, i);
   }

   public static void apply(List<KnifeComponent2.Entry> list, float[] fs, float[] gs, float[] hs, float[] is, float f, float g, float h, int i) {
      for (int num = 0; num < 6; num++) {
         int[] numArr = HA[num];
         float[] fValArr = new float[12];

         for (int num2 = 0; num2 < 4; num2++) {
            for (int num3 = 0; num3 < 3; num3++) {
               fValArr[num2 * 3 + num3] = fs[num3]
                  + gs[num3] * f * numArr[num2 * 3]
                  + hs[num3] * g * numArr[num2 * 3 + 1]
                  + is[num3] * h * numArr[num2 * 3 + 2];
            }
         }

         float[] fValArr2 = num < 2 ? gs : (num < 4 ? hs : is);
         float fVal = num % 2 == 0 ? 1.0F : -1.0F;
         list.add(new KnifeComponent2.Entry(fValArr, i, fValArr2[0] * fVal, fValArr2[1] * fVal, fValArr2[2] * fVal, 0.0F));
      }
   }

   public KnifeComponent2.Part compute(float[][] fs, int[] is, boolean bl) {
      KnifeComponent2.Part part = new KnifeComponent2.Part();
      int num = fs[0].length / 3;

      for (int num2 = 0; num2 + 1 < fs.length; num2++) {
         float[] fValArr = fs[num2];
         float[] fValArr2 = fs[num2 + 1];
         float[] fValArr3 = computeNext(fValArr, fValArr2);
         int num3 = computeInt(is[num2], is[num2 + 1], 0.5F);

         for (int num4 = 0; num4 < num; num4++) {
            int num5 = (num4 + 1) % num;
            float[] fValArr4 = new float[]{
               fValArr[num4 * 3],
               fValArr[num4 * 3 + 1],
               fValArr[num4 * 3 + 2],
               fValArr[num5 * 3],
               fValArr[num5 * 3 + 1],
               fValArr[num5 * 3 + 2],
               fValArr2[num5 * 3],
               fValArr2[num5 * 3 + 1],
               fValArr2[num5 * 3 + 2],
               fValArr2[num4 * 3],
               fValArr2[num4 * 3 + 1],
               fValArr2[num4 * 3 + 2]
            };
            part.HH.add(compute(fValArr4, fValArr3, num3));
         }
      }

      if (bl) {
         float[] fValArr5 = fs[0];
         float[] fValArr6 = fs[fs.length - 1];
         part.HH.add(compute(fValArr5, computeNext(fs[Math.min(1, fs.length - 1)], null), is[0]));
         part.HH.add(compute(fValArr6, computeNext(fs[Math.max(0, fs.length - 2)], null), is[is.length - 1]));
      }

      this.Hx.add(part);
      return part;
   }

   public static KnifeComponent2.Entry compute(float[] fs, float[] gs, int i) {
      float[] fValArr = computeAlt(fs);
      float fVal = 0.0F;
      float fVal2 = 0.0F;
      float fVal3 = 0.0F;
      int num = fs.length / 3;

      for (int num2 = 0; num2 < num; num2++) {
         fVal += fs[num2 * 3];
         fVal2 += fs[num2 * 3 + 1];
         fVal3 += fs[num2 * 3 + 2];
      }

      fVal /= num;
      fVal2 /= num;
      fVal3 /= num;
      if (fValArr[0] * (fVal - gs[0]) + fValArr[1] * (fVal2 - gs[1]) + fValArr[2] * (fVal3 - gs[2]) < 0.0F) {
         fValArr[0] = -fValArr[0];
         fValArr[1] = -fValArr[1];
         fValArr[2] = -fValArr[2];
      }

      return new KnifeComponent2.Entry(fs, i, fValArr[0], fValArr[1], fValArr[2], 0.0F);
   }

   public static float[] computeAlt(float[] fs) {
      float fVal = 0.0F;
      float fVal2 = 0.0F;
      float fVal3 = 0.0F;
      int num = fs.length / 3;

      for (int num2 = 0; num2 < num; num2++) {
         int num3 = (num2 + 1) % num;
         fVal += (fs[num2 * 3 + 1] - fs[num3 * 3 + 1]) * (fs[num2 * 3 + 2] + fs[num3 * 3 + 2]);
         fVal2 += (fs[num2 * 3 + 2] - fs[num3 * 3 + 2]) * (fs[num2 * 3] + fs[num3 * 3]);
         fVal3 += (fs[num2 * 3] - fs[num3 * 3]) * (fs[num2 * 3 + 1] + fs[num3 * 3 + 1]);
      }

      return computeAlt(fVal, fVal2, fVal3);
   }

   public static float[] computeNext(float[] fs, float[] gs) {
      float fVal = 0.0F;
      float fVal2 = 0.0F;
      float fVal3 = 0.0F;
      int num = 0;

      for (float[] fValArr : gs == null ? new float[][]{fs} : new float[][]{fs, gs}) {
         for (byte byteVal = 0; byteVal + 2 < fValArr.length; byteVal += 3) {
            fVal += fValArr[byteVal];
            fVal2 += fValArr[byteVal + 1];
            fVal3 += fValArr[byteVal + 2];
            num++;
         }
      }

      return compute(fVal / num, fVal2 / num, fVal3 / num);
   }

   public void apply(KnifeComponent2.Part arg, float f, float g, float h, int i, float j, float[] fs) {
      arg.HJ.add(compute(fs, f + (0.05F + 0.04F * arg.Et++) * this.Hz, f, g, h, i, j));
   }

   public void apply(KnifeComponent2.Part arg, float f, float g, float h, int i, float j, float[] fs, float[] gs) {
      float fVal = f + (0.05F + 0.04F * arg.Et++) * this.Hz;
      int num = fs.length / 2;

      for (int num2 = 0; num2 + 1 < num; num2++) {
         float[] fValArr = new float[]{
            fs[num2 * 2], fs[num2 * 2 + 1], fs[num2 * 2 + 2], fs[num2 * 2 + 3], gs[num2 * 2 + 2], gs[num2 * 2 + 3], gs[num2 * 2], gs[num2 * 2 + 1]
         };
         arg.HJ.add(compute(fValArr, fVal, f, g, h, i, j));
      }
   }

   public static KnifeComponent2.Entry compute(float[] fs, float f, float g, float h, float i, int j, float k) {
      int num = fs.length / 2;
      float[] fValArr = new float[num * 3];
      float fVal = 0.0F;

      for (int num2 = 0; num2 < num; num2++) {
         float fVal2 = fs[num2 * 2] / g + h;
         fValArr[num2 * 3] = f * (float)Math.sin(fVal2);
         fValArr[num2 * 3 + 1] = fs[num2 * 2 + 1] + i;
         fValArr[num2 * 3 + 2] = f * (float)Math.cos(fVal2);
         fVal += fVal2;
      }

      fVal /= num;
      return new KnifeComponent2.Entry(fValArr, j, (float)Math.sin(fVal), 0.0F, (float)Math.cos(fVal), k);
   }

   public void apply(KnifeComponent2.Part arg, float f, float g, int i) {
      byte byteVal = 20;
      float[] fValArr = new float[byteVal * 3];
      float fVal = g + (0.02F + 0.03F * arg.Et++) * this.Hz;

      for (int num = 0; num < byteVal; num++) {
         double dVal = (Math.PI * 2) * num / byteVal;
         fValArr[num * 3] = f * (float)Math.cos(dVal);
         fValArr[num * 3 + 1] = fVal;
         fValArr[num * 3 + 2] = f * (float)Math.sin(dVal);
      }

      arg.HJ.add(new KnifeComponent2.Entry(fValArr, i, 0.0F, 1.0F, 0.0F, 0.0F));
   }

   public static float[] compute(float f, float g, float h, float i, int j) {
      float[] fValArr = new float[j * 2];

      for (int num = 0; num < j; num++) {
         double dVal = (Math.PI * 2) * num / j;
         fValArr[num * 2] = f + h * (float)Math.cos(dVal);
         fValArr[num * 2 + 1] = g + i * (float)Math.sin(dVal);
      }

      return fValArr;
   }

   public static float[] computeAlt(float[] fs, float[] gs) {
      float[] fValArr = new float[fs.length + gs.length];
      System.arraycopy(fs, 0, fValArr, 0, fs.length);

      for (int num = 0; num < gs.length / 2; num++) {
         int num2 = gs.length / 2 - 1 - num;
         fValArr[fs.length + num * 2] = gs[num2 * 2];
         fValArr[fs.length + num * 2 + 1] = gs[num2 * 2 + 1];
      }

      return fValArr;
   }

   public static float[] compute(float f, float g, float h) {
      return new float[]{f, g, h};
   }

   public static float[] computeAlt(float[] fs, float[] gs, float f) {
      return new float[]{fs[0] + gs[0] * f, fs[1] + gs[1] * f, fs[2] + gs[2] * f};
   }

   public static float[] compute(float[] fs, float[] gs, float f) {
      return new float[]{fs[0] + (gs[0] - fs[0]) * f, fs[1] + (gs[1] - fs[1]) * f, fs[2] + (gs[2] - fs[2]) * f};
   }

   public static float[] compute(float[] fs, float[] gs) {
      return new float[]{fs[1] * gs[2] - fs[2] * gs[1], fs[2] * gs[0] - fs[0] * gs[2], fs[0] * gs[1] - fs[1] * gs[0]};
   }

   public static float[] compute(float[] fs) {
      return computeAlt(fs[0], fs[1], fs[2]);
   }

   public static float[] computeAlt(float f, float g, float h) {
      float fVal = (float)Math.sqrt(f * f + g * g + h * h);
      return fVal < 1.0E-6F ? new float[]{0.0F, 1.0F, 0.0F} : new float[]{f / fVal, g / fVal, h / fVal};
   }

   public static int computeInt(int i, int j, float f) {
      int num = 0;

      for (byte byteVal = 0; byteVal < 32; byteVal += 8) {
         int num2 = i >>> byteVal & 0xFF;
         int num3 = j >>> byteVal & 0xFF;
         num |= Math.round(num2 + (num3 - num2) * f) << byteVal;
      }

      return num;
   }

   public static int computeInt(int i, float f) {
      int num = Math.min(255, Math.round((i >> 16 & 0xFF) * f));
      int num2 = Math.min(255, Math.round((i >> 8 & 0xFF) * f));
      int num3 = Math.min(255, Math.round((i & 0xFF) * f));
      return i & 0xFF000000 | num << 16 | num2 << 8 | num3;
   }

   public static float computeFloat(int i) {
      double dVal = Math.sin(i * 12.9898 + 4.1) * 43758.5453;
      return (float)(dVal - Math.floor(dVal));
   }

   public record Entry(float[] HB, int HC, float HD, float HE, float HF, float HG) {

      public float[] HBAlt() {
         return this.HB;
      }

      public int HCAlt() {
         return this.HC;
      }

      public float HGAlt() {
         return this.HD;
      }

      public float getFloat() {
         return this.HE;
      }

      public float getFloatAlt() {
         return this.HF;
      }

      public float getFloatNext() {
         return this.HG;
      }
   }

   public static final class Part {
      public final List<KnifeComponent2.Entry> HH = new ArrayList<>();
      public final List<KnifeComponent2.Entry> HI = new ArrayList<>();
      public final List<KnifeComponent2.Entry> HJ = new ArrayList<>();
      public float HK;
      public int Et;
   }
}
