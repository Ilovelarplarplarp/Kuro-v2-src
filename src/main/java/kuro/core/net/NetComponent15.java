package kuro.core.net;

public final class NetComponent15 {
   public static final double VALUE = 0.3;
   public static final double VALUEAlt = 0.22;

   public static boolean matches(double d, boolean bl, boolean bl2, boolean bl3) {
      return !bl && d > -0.05 && d <= (bl2 && bl3 ? 0.3 : 0.22);
   }

   public static boolean matches(double d, boolean bl, int i, boolean bl2) {
      return !bl && d > 0.0 && i <= 8 && bl2;
   }

   public static boolean matches(double d, double e) {
      return !(d <= Math.abs(e) + 0.12);
   }
}
