package kuro.ui.layout;

public final class LayoutComponent {
   public static boolean flag = true;

   public static boolean check() {
      return flag;
   }

   public static void apply(boolean bl) {
      flag = bl;
   }

   public static double computeDouble(double d) {
      return flag ? d : 0.01;
   }

   public static double computeDoubleAlt(double d) {
      return flag ? d : 0.0;
   }
}
