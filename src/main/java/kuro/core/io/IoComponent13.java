package kuro.core.io;

public final class IoComponent13 {
   public static volatile boolean flag = false;

   public static boolean check() {
      return flag;
   }

   public static void apply(boolean bl) {
      flag = bl;
   }
}
