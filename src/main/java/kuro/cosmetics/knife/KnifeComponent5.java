package kuro.cosmetics.knife;

public final class KnifeComponent5 {
   public static final String[] Hr = new String[]{"Karambit", "Bayonet"};
   public static final String[] Hs = new String[]{"Fade", "Doppler", "Gold", "Crimson", "Night"};
   public static final int Ht = -14934750;
   public static final int Hu = -13355459;
   public static final int Hv = -4604217;

   public static float[][] compute(KnifeComponent2 arg, String string, String string2) {
      arg.Hy = 0.0045F;
      int[] numArr = compute(string2);
      return "Bayonet".equals(string) ? computeAlt(arg, numArr) : compute(arg, numArr);
   }

   public static int computeInt(String string) {
      int[] numArr = compute(string);
      return numArr[numArr.length / 2];
   }

   public static int[] compute(String string) {
      return switch (string) {
         case "Doppler" -> new int[]{-15594962, -12968049, -4039681, -14413742};
         case "Gold" -> new int[]{-5407209, -7558, -2052038};
         case "Crimson" -> new int[]{-11926260, -3073497, -8779246};
         case "Night" -> new int[]{-15724268, -12763063, -15066336};
         default -> new int[]{-8766209, -45136, -11172};
      };
   }

   public static int computeInt(int[] is, float f) {
      float fVal = Math.max(0.0F, Math.min(1.0F, f)) * (is.length - 1);
      int num = Math.min(is.length - 2, (int)fVal);
      return KnifeComponent2.computeInt(is[num], is[num + 1], fVal - num);
   }

   public static float[][] computeAlt(KnifeComponent2 arg, int[] is) {
      byte byteVal = 14;
      float fVal = 0.3F;
      float[][] fValArr = new float[byteVal + 1][];
      int[] numArr = new int[byteVal + 1];

      for (int num = 0; num <= byteVal; num++) {
         float fVal2 = (float)num / byteVal;
         float fVal3 = 0.012F + fVal * fVal2;
         float fVal4 = Math.max(0.0F, (fVal2 - 0.72F) / 0.28F);
         float fVal5 = 0.074F * (float)Math.pow(1.0F - fVal4, 0.9) + 0.003F;
         float fVal6 = -0.037F + 0.034F * fVal4;
         float fVal7 = 0.011F * (1.0F - 0.6F * fVal2);
         fValArr[num] = compute(fVal6, fVal3, fVal5, fVal7, 1.0F, 0.0F);
         numArr[num] = computeInt(is, fVal2);
      }

      arg.compute(fValArr, numArr, true);
      arg.compute(KnifeComponent2.compute(0.0F, 0.004F, 0.0F), 0.055F, 0.009F, 0.02F, -4604217);
      apply(arg, -0.2F);
      arg.compute(KnifeComponent2.compute(0.0F, -0.207F, 0.0F), 0.026F, 0.009F, 0.024F, -4604217);
      return new float[][]{KnifeComponent2.compute(0.0F, 0.012F + fVal, 0.0F), KnifeComponent2.compute(0.0F, 0.012F + fVal * 0.5F, 0.0F)};
   }

   public static float[][] compute(KnifeComponent2 arg, int[] is) {
      byte byteVal = 16;
      float fVal = 0.16F;
      float[][] fValArr = new float[byteVal + 1][];
      int[] numArr = new int[byteVal + 1];

      for (int num = 0; num <= byteVal; num++) {
         float fVal2 = (float)num / byteVal;
         float fVal3 = 1.75F * fVal2;
         float fVal4 = fVal * (1.0F - (float)Math.cos(fVal3));
         float fVal5 = 0.01F + fVal * (float)Math.sin(fVal3);
         float fVal6 = (float)Math.cos(fVal3);
         float fVal7 = -((float)Math.sin(fVal3));
         float fVal8 = 0.06F * (float)Math.pow(1.0F - fVal2, 0.7) + 0.004F;
         float fVal9 = 0.01F * (1.0F - 0.6F * fVal2);
         float fVal10 = fVal4 - fVal6 * fVal8 * 0.4F;
         float fVal11 = fVal5 - fVal7 * fVal8 * 0.4F;
         fValArr[num] = compute(fVal10, fVal11, fVal8, fVal9, fVal6, fVal7);
         numArr[num] = computeInt(is, fVal2);
      }

      arg.compute(fValArr, numArr, true);
      arg.compute(KnifeComponent2.compute(0.0F, 0.004F, 0.0F), 0.03F, 0.008F, 0.018F, -4604217);
      apply(arg, -0.17F);
      byte byteVal2 = 16;
      float fVal12 = 0.038F;
      float fVal13 = -0.215F;

      for (int num2 = 0; num2 < byteVal2; num2++) {
         double dVal = (Math.PI * 2) * num2 / byteVal2;
         double dVal2 = (Math.PI * 2) * (num2 + 1) / byteVal2;
         arg.compute(
            KnifeComponent2.compute(fVal12 * (float)Math.cos(dVal), fVal13 + fVal12 * (float)Math.sin(dVal), 0.0F),
            KnifeComponent2.compute(fVal12 * (float)Math.cos(dVal2), fVal13 + fVal12 * (float)Math.sin(dVal2), 0.0F),
            0.008F,
            0.008F,
            6,
            -4604217,
            -4604217,
            0
         );
      }

      float fVal14 = 1.75F;
      float[] fValArr2 = KnifeComponent2.compute(fVal * (1.0F - (float)Math.cos(fVal14)), 0.01F + fVal * (float)Math.sin(fVal14), 0.0F);
      float fVal15 = 0.9F;
      float[] fValArr3 = KnifeComponent2.compute(fVal * (1.0F - (float)Math.cos(fVal15)), 0.01F + fVal * (float)Math.sin(fVal15), 0.0F);
      return new float[][]{fValArr2, fValArr3};
   }

   public static void apply(KnifeComponent2 arg, float f) {
      arg.compute(KnifeComponent2.compute(0.0F, f, 0.0F), KnifeComponent2.compute(0.0F, -0.005F, 0.0F), 0.021F, 0.024F, 10, -14934750, -14934750, 0);

      for (int num = 1; num <= 3; num++) {
         float fVal = f * num / 4.0F;
         arg.compute(
            KnifeComponent2.compute(0.0F, fVal - 0.006F, 0.0F), KnifeComponent2.compute(0.0F, fVal + 0.006F, 0.0F), 0.026F, 0.026F, 10, -13355459, -13355459, 0
         );
      }
   }

   public static float[] compute(float f, float g, float h, float i, float j, float k) {
      float fVal = f + j * h * 0.55F;
      float fVal2 = g + k * h * 0.55F;
      float fVal3 = f + j * h;
      float fVal4 = g + k * h;
      return new float[]{f, g, i, fVal, fVal2, i * 0.55F, fVal3, fVal4, 0.0F, fVal, fVal2, -i * 0.55F, f, g, -i};
   }
}
