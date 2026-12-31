package kuro.cosmetics.knife;

public final class KnifeComponent6 {
   public static final float HL = 34.0F;
   public static final int HM = -1590142;
   public static final int HN = -4619184;
   public static final int HO = -863326;
   public static final int HP = -2643601;
   public static final int HQ = -3567528;
   public static final int HR = -5080505;
   public static final int HS = -4617643;
   public static final int HT = -1851768;
   public static final int HU = -15331317;
   public static final int HV = -330002;
   public static final int HW = -15857402;
   public static final int HX = -14021369;
   public static final int HY = -3583910;
   public static final int HZ = -8762586;
   public static final int Ia = -12244977;
   public static final int Ib = -6658245;
   public static final float Ic = 5.0F;
   public static final float Id = 12.0F;
   public static final float Ie = 34.0F;

   public static float[][] compute(KnifeComponent2 arg, KnifeComponent6.Part arg2) {
      float fVal = arg2.amount - 1.8F * arg2.Ip;
      apply(arg, fVal, arg2.Iq);
      float[][] fValArr = new float[2][];

      for (byte byteVal = -1; byteVal <= 1; byteVal += 2) {
         fValArr[(byteVal + 1) / 2] = compute(arg, arg2, byteVal, fVal);
         apply(arg, arg2, byteVal);
      }

      return fValArr;
   }

   public static void apply(KnifeComponent2 arg, float f, float g) {
      KnifeComponent2.Part part = arg.compute(
         KnifeComponent2.compute(0.0F, 12.0F + f, 0.0F), KnifeComponent2.compute(0.0F, 34.0F + f, 0.0F), 5.0F, 5.0F, 20, -1590142, -863326, -4619184
      );
      float fVal = 34.0F + f;
      float[] fValArr = new float[]{4.45F, 3.65F, 3.35F, 2.6F, 2.3F, 1.5F, 1.2F, 0.4F};
      int[] numArr = new int[]{-863326, -2643601, -863326, -2643601, -863326, -2643601, -863326, -12244977};

      for (int num = 0; num < fValArr.length; num++) {
         arg.apply(part, fValArr[num], fVal, numArr[num]);
      }

      float[] fValArr2 = new float[]{-150.0F, -104.0F, -62.0F, 72.0F, 118.0F, 161.0F, -24.0F, 27.0F};

      for (int num2 = 0; num2 < fValArr2.length; num2++) {
         boolean flag = Math.abs(fValArr2[num2]) < 45.0F;
         apply(arg, part, g, f, (float)Math.toRadians(fValArr2[num2]) * 5.0F, flag ? 13.2F : 13.0F, flag ? 21.4F : 33.0F, num2);
      }

      apply(arg, part, g, f, 38.0F, 17.2F, 0.8F);
      apply(arg, part, g, f, 165.0F, 27.5F, 0.95F);
      apply(arg, part, g, f, -120.0F, 19.5F, 0.7F);
      apply(arg, part, g, f, -58.0F, 14.2F, 0.55F);

      for (byte byteVal = -1; byteVal <= 1; byteVal += 2) {
         apply(arg, part, g, f, byteVal * 2.14F, 28.72F, byteVal);
      }

      for (byte byteVal2 = -1; byteVal2 <= 1; byteVal2 += 2) {
         apply(arg, part, g, f, byteVal2);
      }

      apply(arg, part, g, f);
      float fVal2 = (float)Math.toRadians(128.0) + g;
      float fVal3 = (float)Math.toRadians(32.0);
      float fVal4 = (float)Math.sin(fVal2);
      float fVal5 = (float)Math.cos(fVal2);
      float[] fValArr3 = KnifeComponent2.compute(fVal4 * 3.9F, 25.2F + f, fVal5 * 3.9F);
      float[] fValArr4 = KnifeComponent2.compute(fVal4 * (float)Math.cos(fVal3), (float)Math.sin(fVal3), fVal5 * (float)Math.cos(fVal3));
      arg.compute(fValArr3, KnifeComponent2.computeAlt(fValArr3, fValArr4, 3.4F), 0.98F, 0.66F, 8, -1590142, -1851768, 0);
   }

   public static float[] compute(KnifeComponent2 arg, KnifeComponent6.Part arg2, int i, float f) {
      boolean flag = i == arg2.Io;
      float fVal = i < 0 ? arg2.Ih : arg2.Ii;
      float fVal2 = i < 0 ? arg2.Ij : arg2.Ik;
      float fVal3 = arg2.Ig;
      if (flag && arg2.In > 0.0F) {
         float fVal4 = (float)Math.sin(arg2.In * Math.PI);
         fVal2 += 1.7F * fVal4;
         fVal3 *= 1.0F - fVal4;
      }

      float[] fValArr = KnifeComponent2.compute(i * 5.0F, 22.6F + f, 0.1F);
      float[] fValArr2 = KnifeComponent2.compute(i * 6.55F, 18.2F + f + 0.45F * fVal, 1.5F + 0.25F * fVal);
      float fVal5 = (float)Math.toRadians(14.0F + 28.0F * fVal);
      float[] fValArr3 = KnifeComponent2.computeAlt(-i * 0.16F, (float)Math.sin(fVal5), (float)Math.cos(fVal5));
      float[] fValArr4 = KnifeComponent2.computeAlt(i * 0.22F, -((float)Math.cos(fVal2)), (float)Math.sin(fVal2));
      float[] fValArr5 = KnifeComponent2.computeAlt(fValArr, fValArr4, 4.7F);
      float fVal6 = fVal2 + 0.35F;
      float[] fValArr6 = KnifeComponent2.computeAlt(i * 0.1F, -((float)Math.cos(fVal6)), (float)Math.sin(fVal6));
      float[] fValArr7 = KnifeComponent2.compute(fValArr5, fValArr2, fVal3);
      float[] fValArr8 = KnifeComponent2.compute(KnifeComponent2.compute(fValArr6, fValArr3, fVal3));
      float[] fValArr9 = KnifeComponent2.computeAlt(fValArr7, fValArr8, 4.4F);
      arg.compute(fValArr, 0.68F, -3567528);
      arg.compute(fValArr, fValArr7, 0.62F, 0.55F, 7, -3567528, -3567528, 0);
      arg.compute(fValArr7, 0.6F, -3567528);
      arg.compute(fValArr7, fValArr9, 0.55F, 0.5F, 7, -3567528, -3567528, 0);
      float[] fValArr10 = KnifeComponent2.compute(
         KnifeComponent2.compute(Math.abs(fValArr8[1]) > 0.8F ? KnifeComponent2.compute(0.0F, 0.0F, 1.0F) : KnifeComponent2.compute(0.0F, 1.0F, 0.0F), fValArr8)
      );
      float[] fValArr11 = KnifeComponent2.compute(fValArr8, fValArr10);
      float[] fValArr12 = KnifeComponent2.computeAlt(fValArr9, fValArr8, 0.75F);
      arg.compute(fValArr12, fValArr10, fValArr11, fValArr8, 0.88F, 0.34F, 1.0F, -3567528);
      arg.compute(
         KnifeComponent2.computeAlt(KnifeComponent2.computeAlt(fValArr12, fValArr10, i * 0.95F), fValArr8, -0.2F), fValArr10, fValArr11, fValArr8, 0.26F, 0.26F, 0.6F, -3567528
      );
      if (flag) {
         float[] fValArr13 = KnifeComponent2.computeAlt(i * 0.18F, 1.0F, -0.32F);
         float[] fValArr14 = KnifeComponent2.computeAlt(i * 0.1F, (float)Math.sin(fVal6), (float)Math.cos(fVal6));
         float[] fValArr15 = KnifeComponent2.compute(KnifeComponent2.compute(fValArr14, fValArr13, fVal3));
         float[] fValArr16 = KnifeComponent2.computeAlt(fValArr12, fValArr11, 0.25F);
         arg.compute(KnifeComponent2.computeAlt(fValArr16, fValArr15, -1.6F), KnifeComponent2.computeAlt(fValArr16, fValArr15, -1.2F), 0.62F, 0.62F, 8, -4617643, -1851768, 0);
         arg.compute(KnifeComponent2.computeAlt(fValArr16, fValArr15, -1.2F), KnifeComponent2.computeAlt(fValArr16, fValArr15, 4.0F), 0.36F, 0.42F, 8, -4617643, -4617643, 0);
         arg.compute(KnifeComponent2.computeAlt(fValArr16, fValArr15, 4.0F), KnifeComponent2.computeAlt(fValArr16, fValArr15, 11.5F), 0.42F, 1.1F, 10, -4617643, -1851768, 0);
      }

      return fValArr12;
   }

   public static void apply(KnifeComponent2 arg, KnifeComponent6.Part arg2, int i) {
      float fVal = i < 0 ? arg2.Il : arg2.Im;
      float fVal2 = fVal + 0.55F * arg2.Ip;
      float fVal3 = fVal - Math.max(0.0F, -fVal) * 0.8F - 0.55F * arg2.Ip;
      float[] fValArr = KnifeComponent2.compute(i * 2.15F, 12.8F + arg2.amount * 0.5F - 1.8F * arg2.Ip, 0.0F);
      float[] fValArr2 = KnifeComponent2.computeAlt(fValArr, KnifeComponent2.computeAlt(0.0F, -((float)Math.cos(fVal2)), (float)Math.sin(fVal2)), 5.9F);
      float[] fValArr3 = KnifeComponent2.computeAlt(fValArr2, KnifeComponent2.computeAlt(0.0F, -((float)Math.cos(fVal3)), (float)Math.sin(fVal3)), 5.3F);
      arg.compute(fValArr, fValArr2, 0.74F, 0.64F, 7, -3567528, -3567528, 0);
      arg.compute(fValArr2, 0.66F, -3567528);
      arg.compute(fValArr2, fValArr3, 0.62F, 0.55F, 7, -3567528, -3567528, 0);
      float fVal4 = fVal3 * 0.5F;
      float[] fValArr4 = KnifeComponent2.compute(0.0F, (float)Math.cos(fVal4), -((float)Math.sin(fVal4)));
      float[] fValArr5 = KnifeComponent2.compute(0.0F, (float)Math.sin(fVal4), (float)Math.cos(fVal4));
      float[] fValArr6 = KnifeComponent2.computeAlt(KnifeComponent2.computeAlt(fValArr3, fValArr4, -0.95F), fValArr5, 0.9F);
      arg.compute(fValArr6, KnifeComponent2.compute(1.0F, 0.0F, 0.0F), fValArr4, fValArr5, 1.05F, 0.62F, 1.7F, -5080505);
   }

   public static void apply(KnifeComponent2 arg, KnifeComponent2.Part arg2, float f, float g, int i, float h, float[] fs) {
      arg.apply(arg2, 5.0F, f, g, i, h, fs);
   }

   public static void apply(KnifeComponent2 arg, KnifeComponent2.Part arg2, float f, float g, int i, float h, float[][] fs) {
      arg.apply(arg2, 5.0F, f, g, i, h, fs[0], fs[1]);
   }

   public static void apply(KnifeComponent2 arg, KnifeComponent2.Part arg2, float f, float g, float h, float i, int j) {
      apply(arg, arg2, f, g, -15331317, 0.2F, KnifeComponent2.compute(h, i, 1.74F, 1.8F, 22));
      apply(arg, arg2, f, g, -330002, 0.55F, KnifeComponent2.compute(h, i, 1.52F, 1.58F, 22));
      float fVal = h - j * 0.06F;
      float fVal2 = i + 0.03F;
      apply(arg, arg2, f, g, -15857402, 0.6F, KnifeComponent2.compute(fVal, fVal2, 0.37F, 0.39F, 14));
      apply(arg, arg2, f, g, -251658241, 1.0F, KnifeComponent2.compute(fVal - 0.12F, fVal2 + 0.13F, 0.11F, 0.11F, 8));
   }

   public static void apply(KnifeComponent2 arg, KnifeComponent2.Part arg2, float f, float g, int i) {
      float fVal = i > 0 ? 0.22F : 0.0F;
      float fVal2 = i * 3.85F;
      float fVal3 = 30.55F + fVal;
      float fVal4 = i * 2.35F;
      float fVal5 = 31.35F + fVal;
      float fVal6 = i * 0.55F;
      float fVal7 = 30.0F + fVal * 1.6F;
      byte byteVal = 12;
      float[] fValArr = new float[(byteVal + 1) * 2];
      float[] fValArr2 = new float[(byteVal + 1) * 2];

      for (int num = 0; num <= byteVal; num++) {
         float fVal8 = (float)num / byteVal;
         float fVal9 = 1.0F - fVal8;
         float fVal10 = fVal9 * fVal9 * fVal2 + 2.0F * fVal9 * fVal8 * fVal4 + fVal8 * fVal8 * fVal6;
         float fVal11 = fVal9 * fVal9 * fVal3 + 2.0F * fVal9 * fVal8 * fVal5 + fVal8 * fVal8 * fVal7;
         float fVal12 = 2.0F * fVal9 * (fVal4 - fVal2) + 2.0F * fVal8 * (fVal6 - fVal4);
         float fVal13 = 2.0F * fVal9 * (fVal5 - fVal3) + 2.0F * fVal8 * (fVal7 - fVal5);
         float fVal14 = (float)Math.sqrt(fVal12 * fVal12 + fVal13 * fVal13);
         float fVal15 = -fVal13 / fVal14;
         float fVal16 = fVal12 / fVal14;
         if (fVal16 < 0.0F) {
            fVal15 = -fVal15;
            fVal16 = -fVal16;
         }

         float fVal17 = (0.5F + 0.32F * fVal8) / 2.0F;
         fValArr[num * 2] = fVal10 + fVal15 * fVal17;
         fValArr[num * 2 + 1] = fVal11 + fVal16 * fVal17;
         fValArr2[num * 2] = fVal10 - fVal15 * fVal17;
         fValArr2[num * 2 + 1] = fVal11 - fVal16 * fVal17;
      }

      apply(arg, arg2, f, g, -15331317, 0.3F, new float[][]{fValArr, fValArr2});
   }

   public static void apply(KnifeComponent2 arg, KnifeComponent2.Part arg2, float f, float g) {
      apply(arg, arg2, f, g, -15331317, 0.3F, compute(0.17F));
      apply(arg, arg2, f, g, -14021369, 0.5F, compute(0.0F));
      byte byteVal = 12;
      float[] fValArr = new float[(byteVal + 1) * 2];
      float[] fValArr2 = new float[(byteVal + 1) * 2];

      for (int num = 0; num <= byteVal; num++) {
         float fVal = -1.8F + 3.6F * num / byteVal;
         float fVal2 = fVal / 1.8F;
         fValArr[num * 2] = fVal;
         fValArr[num * 2 + 1] = 23.6F + 0.88F * (float)Math.sqrt(Math.max(0.0F, 1.0F - fVal2 * fVal2));
         fValArr2[num * 2] = fVal;
         fValArr2[num * 2 + 1] = computeFloat(fVal, 0.0F) + 0.03F;
      }

      apply(arg, arg2, f, g, -3583910, 0.45F, new float[][]{fValArr, fValArr2});
   }

   public static float[][] compute(float f) {
      byte byteVal = 16;
      float fVal = 3.08F + f;
      float[] fValArr = new float[(byteVal + 1) * 2];
      float[] fValArr2 = new float[(byteVal + 1) * 2];

      for (int num = 0; num <= byteVal; num++) {
         float fVal2 = -fVal + 2.0F * fVal * num / byteVal;
         float fVal3 = fVal2 / fVal;
         fValArr[num * 2] = fVal2;
         fValArr[num * 2 + 1] = 25.35F + f + 0.38F * fVal3 * fVal3;
         fValArr2[num * 2] = fVal2;
         fValArr2[num * 2 + 1] = computeFloat(fVal2, f);
      }

      return new float[][]{fValArr, fValArr2};
   }

   public static float computeFloat(float f, float g) {
      float fVal = 3.11F + g;
      float fVal2 = f / fVal;
      return 25.5F - (1.95F + g) * (float)Math.sqrt(Math.max(0.0F, 1.0F - fVal2 * fVal2));
   }

   public static void apply(KnifeComponent2 arg, KnifeComponent2.Part arg2, float f, float g, float h, float i, float j) {
      float fVal = (float)Math.toRadians(h) * 5.0F;
      apply(arg, arg2, f, g, -8762586, 0.25F, KnifeComponent2.compute(fVal, i, j, j * 1.35F, 14));
      apply(arg, arg2, f, g, -12244977, 0.25F, KnifeComponent2.compute(fVal, i, j * 0.45F, j * 0.6F, 10));
   }

   public static void apply(KnifeComponent2 arg, KnifeComponent2.Part arg2, float f, float g, float h, float i, float j, int k) {
      byte byteVal = 10;
      float[] fValArr = new float[(byteVal + 1) * 2];
      float[] fValArr2 = new float[(byteVal + 1) * 2];

      for (int num = 0; num <= byteVal; num++) {
         float fVal = i + (j - i) * num / byteVal;
         float fVal2 = 0.32F * (float)Math.sin(fVal * 0.45F + k * 1.7F);
         float fVal3 = 0.09F + 0.06F * (float)Math.sin(num * 1.3F + k);
         fValArr[num * 2] = h + fVal2 - fVal3;
         fValArr[num * 2 + 1] = fVal;
         fValArr2[num * 2] = h + fVal2 + fVal3;
         fValArr2[num * 2 + 1] = fVal;
      }

      apply(arg, arg2, f, g, -6658245, 0.15F, new float[][]{fValArr, fValArr2});
   }

   public static final class Part {
      public float amount;
      public float Ig;
      public float Ih;
      public float Ii;
      public float Ij;
      public float Ik;
      public float Il;
      public float Im;
      public float In;
      public int Io;
      public float Ip;
      public float Iq;

      public static KnifeComponent6.Part compute(float f, int i) {
         KnifeComponent6.Part part = new KnifeComponent6.Part();
         float fVal = computeFloat(f);
         part.Ig = 1.0F;
         part.Ih = fVal;
         part.Ii = -fVal;
         part.amount = 0.35F * Math.abs(fVal);
         part.Io = i;
         return part;
      }

      public static float computeFloat(float f) {
         return (float)Math.sin(f * Math.PI * 2.0 * 2.1);
      }
   }
}
