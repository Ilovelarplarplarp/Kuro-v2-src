package kuro.core.io;

public final class IoComponent7 {
   public static IoComponent7.Contract ref;

   public static void apply(IoComponent7.Contract arg) {
      ref = arg;
   }

   public static double getDouble() {
      return ref == null ? 0.0 : ref.getDouble();
   }

   public static boolean check() {
      return ref != null && ref.checkNext();
   }

   public interface Contract {
      double getDouble();

      boolean checkNext();
   }
}
