package kuro.core.data;

import java.util.Random;

public final class DataComponent11 {
   public static final Random RANDOM = new Random();

   public static int computeInt(int i, int j) {
      return j - i <= 0 ? i : i + RANDOM.nextInt(j - i);
   }

   public static double computeDouble(double d, double e) {
      return d != e && !(e - d <= 0.0) ? d + (e - d) * RANDOM.nextDouble() : d;
   }

   public static float computeFloat(float f, float g) {
      return f != g && !(g - f <= 0.0F) ? f + (g - f) * RANDOM.nextFloat() : f;
   }
}
