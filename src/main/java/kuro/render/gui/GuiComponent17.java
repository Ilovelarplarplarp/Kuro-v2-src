package kuro.render.gui;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public class GuiComponent17 {
   public static final Random azg = new Random(System.currentTimeMillis());

   public static int computeInt(int i, int j) {
      return azg.nextInt(i, j);
   }

   public static double computeDoubleAlt(double d, double e, double f) {
      d = Math.max(0.0, Math.min(1.0, d));
      double dVal = d * d * (3.0 - 2.0 * d);
      return e + (f - e) * dVal;
   }

   public static float computeFloat(float f, float g, float h) {
      return f + (g - f) * h;
   }

   public static float computeFloatNext(float f, float g, float h) {
      return f < g ? g : Math.min(f, h);
   }

   public static float computeFloatAlt(float f, float g, float h) {
      return f - (f - g) * computeFloatNext(h, 0.0F, 1.0F);
   }

   public static double computeDouble(double d, double e, double f) {
      return d - (d - e) * Math.max(0.0, Math.min(1.0, f));
   }

   public static float computeFloat(float f, int i) {
      return i >= 0 ? BigDecimal.valueOf(f).setScale(i, RoundingMode.FLOOR).floatValue() : -1.0F;
   }
}
