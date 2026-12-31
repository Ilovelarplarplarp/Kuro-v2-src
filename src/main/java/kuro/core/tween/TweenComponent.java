package kuro.core.tween;

import java.util.Random;

public final class TweenComponent {
   public static float computeFloat(float f) {
      f %= 360.0F;
      if (f >= 180.0F) {
         f -= 360.0F;
      }

      if (f < -180.0F) {
         f += 360.0F;
      }

      return f;
   }

   public static double computeDouble(double d) {
      d %= 360.0;
      if (d >= 180.0) {
         d -= 360.0;
      }

      if (d < -180.0) {
         d += 360.0;
      }

      return d;
   }

   public static float computeFloat(float f, float g, float h) {
      return f < g ? g : (f > h ? h : f);
   }

   public static double computeDouble(double d, double e, double f) {
      return d < e ? e : (d > f ? f : d);
   }

   public static int computeInt(int i, int j, int k) {
      return i < j ? j : (i > k ? k : i);
   }

   public static int computeInt(Random random, int i, int j) {
      return random.nextInt(j - i) + i;
   }

   public static double computeDouble(double d, double e) {
      return Math.abs(computeDouble(d - e));
   }
}
