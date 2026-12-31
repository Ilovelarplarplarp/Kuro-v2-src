package kuro.core.math;

public final class MathComponent3 {
   public static final float AMOUNT = 2048.0F;
   public static final float AMOUNTAlt = 1536.0F;
   public static final int COUNT = -7502088;
   public static final int COUNTAlt = -1;
   public static final int COUNTNext = -2104346;
   public static final int COUNTMain = -6907749;
   public static final int COUNTSub = -11315364;
   public static final int COUNTExtra = -871094;
   public static final int COUNTCore = -1089702;
   public static final int COUNTAux = -10497139;
   public static final int COUNT_8 = computeInt(0.86F, 10, 11, 13);
   public static final int COUNT_9 = computeInt(0.82F, 11, 12, 14);
   public static final int COUNT_10 = computeInt(0.66F, 16, 17, 19);
   public static final int COUNT_11 = computeInt(0.07F, 255, 255, 255);
   public static final int COUNT_12 = computeInt(0.1F, 255, 255, 255);
   public static final int COUNT_13 = computeInt(0.06F, 255, 255, 255);
   public static final float AMOUNTNext = 11.0F;
   public static final float AMOUNTMain = 11.0F;
   public static final float AMOUNTSub = 10.3F;
   public static final float AMOUNTExtra = 8.6F;
   public static final float AMOUNTCore = 10.8F;
   public static final float AMOUNTAux = 9.6F;
   public static final float AMOUNT_8 = 11.0F;
   public static final float AMOUNT_9 = 11.5F;
   public static final float AMOUNT_10 = 9.6F;
   public static final float AMOUNT_11 = 9.0F;
   public static final float AMOUNT_12 = 28.0F;
   public static final float AMOUNT_13 = 28.0F;
   public static final float AMOUNT_14 = 22.0F;
   public static final float AMOUNT_15 = 11.0F;
   public static final float AMOUNT_16 = 11.0F;
   public static final float AMOUNT_17 = 2.0F;

   public static int computeInt(float f, int i, int j, int k) {
      return (int)(f * 255.0F + 0.5F) << 24 | i << 16 | j << 8 | k;
   }
}
