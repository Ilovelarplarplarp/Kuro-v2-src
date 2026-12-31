package kuro.ui.widget;

public final class WidgetComponent {
   public static void applyEx(float f, float g, float h, int i) {
      float fVal = h * 0.32F;
      float fVal2 = f - h * 0.08F;
      float fVal3 = g - h * 0.08F;
      WidgetComponent6.apply(fVal2, fVal3, fVal, 1.5F, i);
      WidgetComponent6.applyExtra(fVal2 + fVal * 0.707F, fVal3 + fVal * 0.707F, f + h * 0.42F, g + h * 0.42F, 1.8F, i);
   }

   public static void apply_10(long l, float f, float g, float h, int i) {
      applyEx(f, g, h, i);
   }

   public static void apply_19(float f, float g, float h, int i) {
      float fVal = h * 0.34F;
      WidgetComponent6.applyExtra(f - fVal, g - fVal, f + fVal, g + fVal, 1.6F, i);
      WidgetComponent6.applyExtra(f + fVal, g - fVal, f - fVal, g + fVal, 1.6F, i);
   }

   public static void apply_13(long l, float f, float g, float h, int i) {
      apply_19(f, g, h, i);
   }

   public static void apply_23(float f, float g, float h, int i) {
      float fVal = h * 0.38F;
      WidgetComponent6.applyExtra(f - fVal * 0.85F, g + fVal * 0.05F, f - fVal * 0.15F, g + fVal * 0.7F, 1.7F, i);
      WidgetComponent6.applyExtra(f - fVal * 0.15F, g + fVal * 0.7F, f + fVal * 0.9F, g - fVal * 0.65F, 1.7F, i);
   }

   public static void applyAlt(long l, float f, float g, float h, int i) {
      apply_23(f, g, h, i);
   }

   public static void apply_20(float f, float g, float h, int i) {
      float fVal = h * 0.44F;
      float fVal2 = f + fVal * 0.85F;
      float fVal3 = g - fVal * 0.85F;
      float fVal4 = f - fVal * 0.15F;
      float fVal5 = g + fVal * 0.15F;
      float fVal6 = f - fVal * 0.6F;
      float fVal7 = g + fVal * 0.6F;
      float fVal8 = fVal * 0.35F;
      float fVal9 = fVal4 - fVal8;
      float fVal10 = fVal5 - fVal8;
      float fVal11 = fVal4 + fVal8;
      float fVal12 = fVal5 + fVal8;
      WidgetComponent6.applyExtra(fVal4, fVal5, fVal2, fVal3, 2.0F, i);
      WidgetComponent6.applyExtra(fVal9, fVal10, fVal11, fVal12, 1.8F, i);
      WidgetComponent6.applyExtra(fVal4, fVal5, fVal6, fVal7, 1.6F, i);
      WidgetComponent6.apply(fVal6 - fVal * 0.08F, fVal7 + fVal * 0.08F, 1.3F, i);
   }

   public static void applySub(long l, float f, float g, float h, int i) {
      apply_20(f, g, h, i);
   }

   public static void applyExtra(float f, float g, float h, int i) {
      float fVal = h * 0.44F;
      float fVal2 = g - fVal * 0.52F;
      float fVal3 = g;
      float fVal4 = g + fVal * 0.52F;
      WidgetComponent6.applyExtra(f - fVal * 0.45F, fVal2, f + fVal * 0.85F, fVal2, 1.6F, i);
      WidgetComponent6.applyExtra(f - fVal * 0.85F, fVal3, f + fVal * 0.45F, fVal3, 1.6F, i);
      WidgetComponent6.applyExtra(f - fVal * 0.65F, fVal4, f + fVal * 0.7F, fVal4, 1.6F, i);
   }

   public static void applyEx(long l, float f, float g, float h, int i) {
      applyExtra(f, g, h, i);
   }

   public static void apply(float f, float g, float h, int i) {
      float fVal = h * 0.46F;
      float fVal2 = h * 0.28F;
      WidgetComponent6.apply(f, g, fVal2 * 1.1F, 1.4F, i);
      WidgetComponent6.apply(f, g, fVal2 * 0.55F, i);
   }

   public static void apply_11(long l, float f, float g, float h, int i) {
      apply(f, g, h, i);
   }

   public static void apply_13(float f, float g, float h, int i) {
      float fVal = h * 0.42F;
      WidgetComponent6.applySub(f - fVal * 0.7F, g - fVal * 0.7F, fVal * 1.4F, fVal * 1.4F, 1.3F, i);
      WidgetComponent6.applyExtra(f, g - fVal * 0.7F, f, g + fVal * 0.7F, 1.2F, i);
      WidgetComponent6.applyExtra(f - fVal * 0.7F, g, f + fVal * 0.7F, g, 1.2F, i);
   }

   public static void applyNext(long l, float f, float g, float h, int i) {
      apply_13(f, g, h, i);
   }

   public static void applyAux(float f, float g, float h, int i) {
      float fVal = h * 0.44F;
      float fVal2 = h * 0.28F;
      float fVal3 = 2.0F;
      float fVal4 = g - fVal2;
      float fVal5 = g + fVal2;
      float fVal6 = f - fVal * 0.3F;
      float fVal7 = f + fVal * 0.3F;
      WidgetComponent6.applyExtra(f - fVal, fVal4, f + fVal, fVal4, 1.4F, i);
      WidgetComponent6.apply(fVal6, fVal4, fVal3, i);
      WidgetComponent6.applyExtra(f - fVal, fVal5, f + fVal, fVal5, 1.4F, i);
      WidgetComponent6.apply(fVal7, fVal5, fVal3, i);
   }

   public static void apply(long l, float f, float g, float h, int i) {
      applyAux(f, g, h, i);
   }

   public static void apply_17(float f, float g, float h, int i) {
      float fVal = h * 0.44F;
      float fVal2 = h * 0.34F;
      float fVal3 = g - fVal2 + h * 0.26F;
      WidgetComponent6.apply(f - fVal, g - fVal2, fVal * 2.0F, fVal2 * 2.0F, 2.0F, 1.3F, i);
      WidgetComponent6.applyExtra(f - fVal, fVal3, f + fVal, fVal3, 1.1F, i);
   }

   public static void applyAux(long l, float f, float g, float h, int i) {
      apply_17(f, g, h, i);
   }

   public static void applyAlt(float f, float g, float h, int i) {
      float fVal = h * 0.2F;
      float fVal2 = g - h * 0.22F;
      WidgetComponent6.apply(f, fVal2, fVal, i);
      float fVal3 = h * 0.34F;
      float fVal4 = g + h * 0.16F;
      WidgetComponent6.apply(f - fVal3, fVal4 - h * 0.06F, fVal3 * 2.0F, h * 0.34F, h * 0.16F, 1.5F, i);
   }

   public static void applyExtra(long l, float f, float g, float h, int i) {
      applyAlt(f, g, h, i);
   }

   public static void applyExt(float f, float g, float h, int i) {
      float fVal = h * 0.44F;
      float fVal2 = h * 0.32F;
      WidgetComponent6.apply(f - fVal, g - fVal2 + 2.0F, fVal * 2.0F, fVal2 * 2.0F - 2.0F, 2.0F, 1.3F, i);
   }

   public static void applyMain(long l, float f, float g, float h, int i) {
      applyExt(f, g, h, i);
   }

   public static void apply_25(float f, float g, float h, int i) {
      float fVal = h * 0.4F;
      WidgetComponent6.apply(f, g, fVal, 1.4F, i);
      WidgetComponent6.apply(f, g - fVal * 0.4F, 1.1F, i);
      WidgetComponent6.applyExtra(f, g - fVal * 0.05F, f, g + fVal * 0.45F, 1.5F, i);
   }

   public static void applyExt(long l, float f, float g, float h, int i) {
      apply_25(f, g, h, i);
   }

   public static void apply_12(float f, float g, float h, int i) {
      float fVal = h * 0.42F;
      WidgetComponent6.apply(f - fVal, g - fVal, fVal * 2.0F, fVal * 2.0F, 2.0F, 1.5F, i);
      WidgetComponent6.applyExtra(f, g - fVal * 0.35F, f, g + fVal * 0.15F, 1.5F, i);
      WidgetComponent6.apply(f, g + fVal * 0.48F, 1.1F, i);
   }

   public static void apply_12(long l, float f, float g, float h, int i) {
      apply_12(f, g, h, i);
   }

   public static void apply_21(float f, float g, float h, int i) {
      float fVal = h * 0.22F;
      float fVal2 = h * 0.22F;
      float fVal3 = h * 0.44F;
      WidgetComponent6.apply(f, g, fVal, 1.4F, i);

      for (int num = 0; num < 6; num++) {
         double dVal = num * Math.PI / 3.0;
         float fVal4 = (float)Math.cos(dVal);
         float fVal5 = (float)Math.sin(dVal);
         WidgetComponent6.applyExtra(f + fVal2 * fVal4, g + fVal2 * fVal5, f + fVal3 * fVal4, g + fVal3 * fVal5, 2.0F, i);
      }
   }

   public static void applyCore(long l, float f, float g, float h, int i) {
      apply_21(f, g, h, i);
   }

   public static void apply_22(float f, float g, float h, int i) {
      float fVal = h * 0.44F;
      float fVal2 = Math.max(1.1F, h * 0.09F);
      float fVal3 = g - h * 0.06F;
      WidgetComponent6.applyExtra(f - fVal, fVal3, f, g - h * 0.44F, fVal2, i);
      WidgetComponent6.applyExtra(f, g - h * 0.44F, f + fVal, fVal3, fVal2, i);
      WidgetComponent6.applyExtra(f - fVal * 0.72F, fVal3, f - fVal * 0.72F, g + h * 0.42F, fVal2, i);
      WidgetComponent6.applyExtra(f + fVal * 0.72F, fVal3, f + fVal * 0.72F, g + h * 0.42F, fVal2, i);
      WidgetComponent6.applyExtra(f - fVal * 0.72F, g + h * 0.42F, f + fVal * 0.72F, g + h * 0.42F, fVal2, i);
   }

   public static void applyCore(float f, float g, float h, int i) {
      float fVal = h * 0.3F;
      float fVal2 = h * 0.1F;
      float fVal3 = fVal * 0.28F;

      for (int num = 0; num < 2; num++) {
         for (int num2 = 0; num2 < 2; num2++) {
            WidgetComponent6.applyAlt(f - fVal - fVal2 * 0.5F + num * (fVal + fVal2), g - fVal - fVal2 * 0.5F + num2 * (fVal + fVal2), fVal, fVal, fVal3, i);
         }
      }
   }

   public static void applySub(float f, float g, float h, int i) {
      float fVal = h * 0.46F;
      float fVal2 = Math.max(1.1F, h * 0.09F);
      WidgetComponent6.applyExtra(f - fVal, g - h * 0.3F, f + fVal, g - h * 0.3F, fVal2, i);
      WidgetComponent6.applyExtra(f - fVal, g, f + fVal, g, fVal2, i);
      WidgetComponent6.applyExtra(f - fVal, g + h * 0.3F, f + fVal, g + h * 0.3F, fVal2, i);
   }

   public static void apply_16(float f, float g, float h, int i) {
      float fVal = h * 0.34F;
      float fVal2 = Math.max(1.1F, h * 0.1F);
      WidgetComponent6.apply(f, g, fVal, fVal2, i);
      WidgetComponent6.applyExtra(f + fVal * 0.25F, g - fVal, f + fVal + fVal2, g - fVal - fVal2, fVal2, i);
      WidgetComponent6.applyExtra(f + fVal + fVal2, g - fVal - fVal2, f + fVal * 0.95F, g - fVal * 0.29F, fVal2, i);
   }

   public static void apply_18(float f, float g, float h, int i) {
      float fVal = h * 0.46F;
      float fVal2 = fVal * 0.24F;
      WidgetComponent6.applyExtra(f, g - fVal, f, g + fVal, 1.8F, i);
      WidgetComponent6.applyExtra(f - fVal, g, f + fVal, g, 1.8F, i);
      WidgetComponent6.applyExtra(f - fVal2, g - fVal2, f + fVal2, g + fVal2, 1.2F, i);
      WidgetComponent6.applyExtra(f - fVal2, g + fVal2, f + fVal2, g - fVal2, 1.2F, i);
      WidgetComponent6.apply(f, g, fVal2 * 0.8F, i);
   }

   public static void applyMain(float f, float g, float h, int i) {
      float fVal = h * 0.4F;
      WidgetComponent6.apply(f, g, fVal, 1.3F, i);
      WidgetComponent6.applyExtra(f - fVal, g, f + fVal, g, 1.2F, i);
      WidgetComponent6.apply(f, g, fVal * 0.48F, 1.1F, i);
   }

   public static void apply_10(float f, float g, float h, int i) {
      float fVal = h * 0.44F;
      float fVal2 = h * 0.3F;
      float fVal3 = g - h * 0.08F;
      WidgetComponent6.apply(f - fVal, fVal3 - fVal2, fVal * 2.0F, fVal2 * 2.0F, 2.0F, 1.3F, i);
      WidgetComponent6.applyExtra(f, fVal3 + fVal2, f, g + h * 0.35F, 1.3F, i);
      WidgetComponent6.applyExtra(f - h * 0.22F, g + h * 0.35F, f + h * 0.22F, g + h * 0.35F, 1.3F, i);
   }

   public static void apply_14(float f, float g, float h, int i) {
      float fVal = h * 0.18F;
      float fVal2 = 1.0F;
      float fVal3 = g + h * 0.35F;
      WidgetComponent6.applyAlt(f - h * 0.35F, fVal3 - h * 0.45F, fVal, h * 0.45F, fVal2, i);
      WidgetComponent6.applyAlt(f - fVal * 0.5F, fVal3 - h * 0.75F, fVal, h * 0.75F, fVal2, i);
      WidgetComponent6.applyAlt(f + h * 0.35F - fVal, fVal3 - h * 0.55F, fVal, h * 0.55F, fVal2, i);
   }

   public static void apply_11(float f, float g, float h, int i) {
      float fVal = h * 0.4F;
      float fVal2 = h * 0.42F;
      float fVal3 = 1.3F;
      WidgetComponent6.applyExtra(f + fVal * 0.2F, g - fVal2, f - fVal, g - fVal2, fVal3, i);
      WidgetComponent6.applyExtra(f - fVal, g - fVal2, f - fVal, g + fVal2, fVal3, i);
      WidgetComponent6.applyExtra(f - fVal, g + fVal2, f + fVal * 0.2F, g + fVal2, fVal3, i);
      WidgetComponent6.applyExtra(f - fVal * 0.3F, g, f + fVal, g, fVal3, i);
      WidgetComponent6.applyExtra(f + fVal * 0.6F, g - fVal2 * 0.35F, f + fVal, g, fVal3, i);
      WidgetComponent6.applyExtra(f + fVal * 0.6F, g + fVal2 * 0.35F, f + fVal, g, fVal3, i);
   }

   public static void apply_24(float f, float g, float h, int i) {
      float fVal = h * 0.35F;
      WidgetComponent6.applyExtra(f - fVal, g, f + fVal, g, 1.4F, i);
      WidgetComponent6.applyExtra(f, g - fVal, f, g + fVal, 1.4F, i);
   }

   public static void apply_15(float f, float g, float h, int i) {
      float fVal = h * 0.35F;
      WidgetComponent6.applyExtra(f - fVal, g, f + fVal, g, 1.4F, i);
   }

   public static void applyNext(float f, float g, float h, int i) {
      float fVal = h * 0.35F;
      WidgetComponent6.apply(f - fVal, g - fVal, fVal * 2.0F, fVal * 2.0F, 1.5F, 1.3F, i);
   }
}
