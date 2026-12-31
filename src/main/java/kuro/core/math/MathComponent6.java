package kuro.core.math;

import java.util.Locale;

public final class MathComponent6 {
   public static float amount = 0.016666668F;

   public static float computeFloat(float f, float g, float h) {
      return Math.abs(g - f) < 0.01F ? g : f + (g - f) * (1.0F - (float)Math.exp(-h * amount));
   }

   public static float computeFloat(float f) {
      f = Math.max(0.0F, Math.min(1.0F, f));
      float fVal = 1.0F - f;
      return 1.0F - fVal * fVal * fVal;
   }

   public static int computeInt(int i, float f) {
      int num = Math.round((i >>> 24) / 255.0F * f * 255.0F);
      return num << 24 | i & 16777215;
   }

   public static void apply(MathApi2 arg, float f, float g, float h, float i) {
      arg.apply(f, g, h, i, 9.0F, MathComponent3.COUNT_9);
   }

   public static void apply(MathApi2 arg, float f, float g) {
      arg.apply(f, g - 5.0F, 1.0F, 10.0F, MathComponent3.COUNT_12);
   }

   public static void apply(MathApi2 arg, float f, float g, float h) {
      arg.apply(f + 11.0F, g, h - 22.0F, 1.0F, MathComponent3.COUNT_12);
   }

   public static float computeFloat(MathApi2 arg, MathMode2 arg2, String string, String string2, float f, float g, float h) {
      float fVal = g + 14.0F;
      arg.apply(arg2, f + 11.0F + 5.5F, fVal, 11.0F, -7502088);
      arg.apply(MathMode.REFNext, string, f + 11.0F + 11.0F + 7.0F, fVal, 11.0F, -1);
      if (string2 != null) {
         computeFloat(arg, string2, f + h - 11.0F, fVal, -6907749);
      }

      apply(arg, f, g + 28.0F - 1.0F, h);
      return g + 28.0F + 3.0F;
   }

   public static float computeFloat(MathApi2 arg, String string, String string2) {
      float fVal = 29.0F + arg.computeFloat(MathMode.REFNext, string, 11.0F) + 11.0F;
      return string2 == null ? fVal : fVal + 10.0F + computeFloat(arg, string2);
   }

   public static float computeFloat(int i) {
      return 31.0F + Math.max(1, i) * 22.0F + 5.0F;
   }

   public static float computeFloat(MathApi2 arg, String string, float f, float g, int i) {
      float fVal = computeFloat(arg, string);
      float fVal2 = 13.0F;
      float fVal3 = f - fVal;
      arg.apply(fVal3, g - fVal2 / 2.0F, fVal, fVal2, 3.5F, MathComponent3.COUNT_11);
      arg.apply(MathMode.REFAlt, string, fVal3 + 5.0F, g, 8.6F, i);
      return fVal3;
   }

   public static float computeFloat(MathApi2 arg, String string) {
      return arg.computeFloat(MathMode.REFAlt, string, 8.6F) + 10.0F;
   }

   public static void apply(MathApi2 arg, float f, float g, float h, float i, int j) {
      arg.apply(f, g, h, 2.0F, 1.0F, MathComponent3.COUNT_11);
      applyAlt(arg, f, g, h, i, j);
   }

   public static void applyAlt(MathApi2 arg, float f, float g, float h, float i, int j) {
      i = Math.max(0.0F, Math.min(1.0F, i));
      if (i > 0.0F) {
         arg.apply(f, g, Math.max(2.0F, h * i), 2.0F, 1.0F, j);
      }
   }

   public static void apply(MathApi2 arg, String string, float f, float g) {
      arg.apply(MathMode.REF, string, f + 11.0F, g + 11.0F, 10.3F, -6907749);
   }

   public static float computeFloat(MathApi2 arg, MathMode arg2, String string, String string2, float f, float g, float h, int i) {
      return computeFloat(arg, arg2, string, string2, f, g, h, i, h);
   }

   public static float computeFloat(MathApi2 arg, MathMode arg2, String string, String string2, float f, float g, float h, int i, float j) {
      arg.apply(arg2, string, f, g, h, i);
      float fVal = arg.computeFloat(arg2, string, h);
      if (string2 != null && string2.length() > 0) {
         arg.apply(MathMode.REF, string2, f + fVal, g, j, -6907749);
         fVal += arg.computeFloat(MathMode.REF, string2, j);
      }

      return fVal;
   }

   public static float computeFloat(MathApi2 arg, MathMode arg2, String string, String string2, float f) {
      return computeFloat(arg, arg2, string, string2, f, f);
   }

   public static float computeFloat(MathApi2 arg, MathMode arg2, String string, String string2, float f, float g) {
      float fVal = arg.computeFloat(arg2, string, f);
      if (string2 != null && string2.length() > 0) {
         fVal += arg.computeFloat(MathMode.REF, string2, g);
      }

      return fVal;
   }

   public static String formatText(int i) {
      if (i < 0) {
         i = 0;
      }

      return i / 60 + ":" + (i % 60 < 10 ? "0" : "") + i % 60;
   }

   public static String formatTextAlt(int i) {
      String[] strArr = new String[]{"", "", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};
      return i < strArr.length ? strArr[Math.max(0, i)] : String.valueOf(i);
   }

   public static String formatText(float f) {
      String str = String.format(Locale.US, "%.1f", f);
      return str.endsWith(".0") ? str.substring(0, str.length() - 2) : str;
   }

   public static String formatText(MathApi2 arg, MathMode arg2, String string, float f, float g) {
      if (arg.computeFloat(arg2, string, f) <= g) {
         return string;
      }

      String str = string;

      while (str.length() > 1 && arg.computeFloat(arg2, str + "…", f) > g) {
         str = str.substring(0, str.length() - 1);
      }

      return str + "…";
   }
}
