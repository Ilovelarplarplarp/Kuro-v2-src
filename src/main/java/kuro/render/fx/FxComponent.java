package kuro.render.fx;

public final class FxComponent {
   public static final float aBi = (float) (Math.PI * 2);

   public static int computeIntNext(int i, float f) {
      int num = Math.round((i >>> 24) * Math.clamp(f, 0.0F, 1.0F));
      return num << 24 | i & 16777215;
   }

   public static int computeInt(int i, int j, float f) {
      f = Math.clamp(f, 0.0F, 1.0F);
      int num = 0;

      for (byte byteVal = 0; byteVal <= 24; byteVal += 8) {
         int num2 = i >>> byteVal & 0xFF;
         int num3 = j >>> byteVal & 0xFF;
         num |= Math.round(num2 + (num3 - num2) * f) << byteVal;
      }

      return num;
   }

   public static int computeInt(float f) {
      float fVal = (f - (float)Math.floor(f)) * 6.0F;
      float fVal2 = 1.0F - Math.abs(fVal % 2.0F - 1.0F);
      float fVal3 = fVal < 1.0F ? 1.0F : (fVal < 2.0F ? fVal2 : (fVal < 4.0F ? 0.0F : (fVal < 5.0F ? fVal2 : 1.0F)));
      float fVal4 = fVal < 1.0F ? fVal2 : (fVal < 3.0F ? 1.0F : (fVal < 4.0F ? fVal2 : 0.0F));
      float fVal5 = fVal < 2.0F ? 0.0F : (fVal < 3.0F ? fVal2 : (fVal < 5.0F ? 1.0F : fVal2));
      return 0xFF000000 | Math.round(fVal3 * 255.0F) << 16 | Math.round(fVal4 * 255.0F) << 8 | Math.round(fVal5 * 255.0F);
   }

   public static FxComponent.Entry compute(int i) {
      return new FxComponent.Entry(i, computeInt(i, i | 16777215, 0.55F), computeInt(computeIntAlt(i, -22.0F), 0.62F), computeIntAlt(i, 30.0F));
   }

   public static int computeIntAlt(int i, float f) {
      float fVal = (i >> 16 & 0xFF) / 255.0F;
      float fVal2 = (i >> 8 & 0xFF) / 255.0F;
      float fVal3 = (i & 0xFF) / 255.0F;
      float fVal4 = Math.max(fVal, Math.max(fVal2, fVal3));
      float fVal5 = Math.min(fVal, Math.min(fVal2, fVal3));
      float fVal6 = fVal4 - fVal5;
      if (fVal6 < 1.0E-4F) {
         return i;
      }

      float fVal7 = fVal4 == fVal ? (fVal2 - fVal3) / fVal6 % 6.0F : (fVal4 == fVal2 ? (fVal3 - fVal) / fVal6 + 2.0F : (fVal - fVal2) / fVal6 + 4.0F);
      fVal7 = ((fVal7 * 60.0F + f) % 360.0F + 360.0F) % 360.0F / 60.0F;
      float fVal8 = fVal6 * (1.0F - Math.abs(fVal7 % 2.0F - 1.0F));
      float fVal9 = fVal7 < 1.0F ? fVal6 : (fVal7 < 2.0F ? fVal8 : (fVal7 < 4.0F ? 0.0F : (fVal7 < 5.0F ? fVal8 : fVal6)));
      float fVal10 = fVal7 < 1.0F ? fVal8 : (fVal7 < 3.0F ? fVal6 : (fVal7 < 4.0F ? fVal8 : 0.0F));
      float fVal11 = fVal7 < 2.0F ? 0.0F : (fVal7 < 3.0F ? fVal8 : (fVal7 < 5.0F ? fVal6 : fVal8));
      return i & 0xFF000000 | Math.round((fVal9 + fVal5) * 255.0F) << 16 | Math.round((fVal10 + fVal5) * 255.0F) << 8 | Math.round((fVal11 + fVal5) * 255.0F);
   }

   public static int computeInt(int i, float f) {
      return computeInt(i & 0xFF000000, i, f);
   }

   public static float computeFloat(float f) {
      f = Math.clamp(f, 0.0F, 1.0F) - 1.0F;
      return 1.0F + 2.2F * f * f * f + 1.2F * f * f;
   }

   public static float computeFloat(float f, float g, float h) {
      float fVal = Math.clamp((h - f) / (g - f), 0.0F, 1.0F);
      return fVal * fVal * (3.0F - 2.0F * fVal);
   }

   public static float computeFloatAlt(float f) {
      f = 1.0F - Math.clamp(f, 0.0F, 1.0F);
      return 1.0F - f * f * f;
   }

   public static float computeFloat(float f, float g) {
      return 0.5F + 0.5F * (float)Math.sin(f * g * (float) (Math.PI * 2));
   }

   public record Entry(int aBj, int aBk, int aBl, int aBm) {

      public int aBmAlt() {
         return this.aBj;
      }

      public int getIntAlt() {
         return this.aBk;
      }

      public int getIntNext() {
         return this.aBl;
      }

      public int getInt() {
         return this.aBm;
      }
   }
}
