package kuro.core.net;

public final class NetComponent11 {
   public static final int COUNT = 1;
   public static final int COUNTAlt = 2;
   public static final int COUNTNext = 3;

   public static boolean matches(boolean bl, double d, int i, int j) {
      return bl && d <= 2.0 && i <= j + 2;
   }

   public static boolean matches(double d, double e, double f, double g) {
      return d > e + 0.55 || f <= g + 1.0;
   }

   public static boolean matchesNext(int i, int j, int k) {
      return i >= 3 && (j * 2 >= i || j * 4 >= i && j > k);
   }

   public static boolean matchesNext(int i, int j) {
      return i >= (j <= 8 ? 6 : 3);
   }

   public static boolean matchesNext(int i, double d, double e) {
      return i + Math.max(7.0, d) <= e;
   }

   public static boolean matches(int i, double d, double e, double f, boolean bl) {
      return !(e <= 4.0) && bl ? i <= 4 && f > 0.0 && d >= 2.4 && d < 3.1 : false;
   }

   public static boolean matchesAlt(int i, double d, double e) {
      return i >= (int)(d * Math.min(e, 100.0) / 100.0) - 1;
   }

   public static boolean matches(boolean bl, double d, boolean bl2, float f, float g, double e) {
      return e < 2.7 && bl && bl2 && d > 0.1 && (!(f <= 12.0F) || !(f < g)) && f - g < 6.0F;
   }

   public static boolean matches(boolean bl, double d, double e, boolean bl2, int i) {
      return bl && i <= 8 && (d <= 0.0 ? e <= 0.17 : bl2);
   }

   public static boolean matchesNext(int i, double d) {
      return i >= 2 && i < 12 && d > 2.8;
   }

   public static boolean matches(double d, int i) {
      return d < 8.0 && i >= 8;
   }

   public static boolean matchesAlt(boolean bl, int i) {
      return bl && i >= 200;
   }

   public static boolean matches(boolean bl, boolean bl2, boolean bl3, int i, int j) {
      return bl && !bl2 && !bl3 && i < 8 && j < 3;
   }

   public static boolean matches(int i, double d, double e) {
      return i >= 60 && e > 2.5 && d <= 2.0 + Math.min(3, i / 50);
   }

   public static boolean matches(int i, int j, int k, int l, double d) {
      return d > 0.1 && k <= 40 && Math.abs(i - k) <= 8 && Math.abs(j - l) <= 8;
   }

   public static int computeInt(int i) {
      return Math.clamp((i - 100) / 80, 0, 2);
   }

   public static boolean matchesAlt(double d, double e, int i) {
      return i > 60 && e > 0.1 && d >= 5.0 && d <= 8.0;
   }

   public static double computeDouble(double d, int i, double e) {
      return Math.clamp(d * i + Math.max(0.0, e) * 2.0, 0.0, 0.3);
   }

   public static double computeDouble(double d) {
      return 15.0 + 4.0 * Math.clamp(d, 0.0, 1.0);
   }

   public static int computeInt(double d, double e, double f, boolean bl, double g, int i, int j, boolean bl2) {
      if (i <= 20 || j <= 30 || !bl || g > 25.0 || bl2) {
         return 0;
      } else if (d > 3.05 && d < 3.5 && e > 0.12) {
         return 1;
      } else if (d >= 3.7 && d <= 4.4 && e <= 0.12 && f > 0.15) {
         return 2;
      } else {
         return d >= 3.2 && d <= 4.6 && g < 6.0 && i > 60 ? 3 : 0;
      }
   }

   public static boolean matches(int i, int j, int k) {
      return i < 3 || k <= j;
   }

   public static boolean matches(boolean bl, int i) {
      return bl && i > 0;
   }

   public static boolean matches(float f, boolean bl, boolean bl2, boolean bl3, double d, int i, int j) {
      return (bl3 || f < 0.9F && bl2) && bl && d <= 3.6 && i < 5 && (i > 0 || j > 40);
   }

   public static boolean matches(float f, double d, boolean bl, int i) {
      return f >= 0.6F && f < 0.9F && d > 0.25 && bl && i > 60;
   }

   public static boolean matches(double d, double e, double f) {
      return d < -0.05 && e > 0.1 && e < 1.0 && f > 0.03;
   }

   public static boolean matches(int i, double d) {
      return i > 40 && d > 6.0 && d < 16.0;
   }

   public static boolean matchesAlt(int i, double d) {
      return d <= 3.0 || i > 10;
   }

   public static boolean matches(double d, double e, int i) {
      return d >= i - 1 && d < e;
   }

   public static double computeDouble(double d, int i) {
      if (i >= 6 && i <= 30) {
         return d <= 0.0 ? i : d + (i - d) * 0.3;
      } else {
         return d;
      }
   }

   public static boolean matches(int i, int j, boolean bl) {
      return i >= 2 && j > 0 && j < 40 && !bl;
   }

   public static boolean matches(boolean bl, int i, double d) {
      return bl && i <= 4 && d <= 3.5;
   }

   public static boolean matches(int i, double d, float f) {
      return i < 132 && d < 4.5 && f > 6.0F;
   }

   public static boolean matches(int i, float f, float g) {
      return i > 0 && i <= 30 && f <= g - 8.0F;
   }

   public static boolean matches(int i) {
      return i >= 3;
   }

   public static boolean matchesAlt(int i, boolean bl) {
      return i == 4 && bl;
   }

   public static boolean matchesAlt(float f, float g) {
      return g - f >= 0.1F;
   }

   public static boolean matches(float f) {
      return f >= 0.15F;
   }

   public static boolean matches(float f, double d, double e) {
      return f > 120.0F && d <= 3.2 && e > 4.5;
   }

   public static boolean matchesNext(int i, boolean bl) {
      return bl || i > 30;
   }

   public static boolean matches(float f, float g, boolean bl, double d) {
      return bl && f <= 8.0F && f + 8.0F > g && d <= 4.5;
   }

   public static boolean matches(float f, float g, double d) {
      return f > 100.0F && g < 30.0F && d <= 4.0;
   }

   public static boolean matchesAlt(int i, int j, int k) {
      return i - j >= 4 && k > 200;
   }

   public static boolean matches(float f, float g, int i) {
      return f < 0.15F && g >= 0.3F && i >= 8;
   }

   public static boolean matches(int i, int j, float f) {
      return i >= 1 && j > 200 && f > 6.0F;
   }

   public static boolean matches(float f, float g, float h) {
      return f >= 8.0F && h > g + 2.0F;
   }

   public static boolean matchesMain(int i, double d, double e) {
      return i > 100 && d <= 0.02 && e > 3.6 && e < 7.0;
   }

   public static boolean matches(double d, boolean bl) {
      return bl && d < 1.6;
   }

   public static boolean matchesAlt(float f, float g, float h) {
      return f >= 0.8F || g >= h;
   }

   public static boolean matchesAlt(int i) {
      return i > 10;
   }

   public static boolean matchesAlt(boolean bl, double d) {
      return bl && d > 0.02;
   }

   public static boolean matches(int i, int j) {
      return i >= 2 && j * 2 > i;
   }

   public static boolean matches(boolean bl, int i, double d, double e, double f) {
      return bl && i <= 12 && d >= 3.0 && d <= 6.0 && e >= 2.5 && e <= f;
   }

   public static boolean matches(int i, double d, double e, double f) {
      return i <= 14 && d <= 3.0 && e >= 2.5 && e <= f + 0.3;
   }

   public static boolean matches(boolean bl, double d) {
      return bl && d < -0.05;
   }

   public static boolean matchesNext(float f, float g, float h) {
      if (f > 8.0F) {
         return false;
      } else {
         return Float.isNaN(g) ? true : g > h && g >= f - 1.0F;
      }
   }

   public static boolean matches(float f, float g) {
      return f <= 6.0F && g - f >= 4.0F;
   }

   public static boolean matchesAlt(int i, int j) {
      return j <= i;
   }

   public static boolean matches(int i, boolean bl) {
      return i != 0 || !bl;
   }

   public static boolean matchesAlt(int i, int j, boolean bl) {
      return i >= 6 && i <= 16 && j >= 8 && bl;
   }

   public static boolean matches(double d) {
      return d >= 5.0;
   }

   public static boolean matches(double d, boolean bl, double e) {
      return d >= 3.0 || !bl || e < -0.05;
   }

   public static float computeFloat(double d) {
      return (float)Math.clamp(d * 0.25, 2.5, 9.2);
   }

   public static boolean matches(float f, float g, float h, float i) {
      float fVal = ((f - h) % 360.0F + 540.0F) % 360.0F - 180.0F;
      return Math.abs(fVal) <= 25.0F && Math.abs(g - i) <= 20.0F;
   }

   public static double computeDouble(double d, double e, double f) {
      return e > f ? (e + f) * 0.5 : Math.max(e, Math.min(f, d));
   }

   public static boolean matches(double d, double e) {
      return d <= e + 3.0;
   }

   public static String formatText(boolean bl, boolean bl2, boolean bl3) {
      if (bl) {
         return bl2 ? "18rod" : "18";
      } else {
         return bl2 ? "rod" : (bl3 ? "smp" : "sword");
      }
   }

   public static float computeFloat(double d, double e, double f, double g, double h) {
      return (float)computeDouble((d - e * Math.tan(Math.toRadians(f))) / Math.max(0.1, g), h, 0.8);
   }

   public static float computeFloat(double d, double e) {
      return (float)Math.max(-89.0, Math.min(89.0, -Math.toDegrees(Math.atan2(d, Math.max(0.5, e)))));
   }
}
