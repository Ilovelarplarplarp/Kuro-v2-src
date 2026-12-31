package kuro.core.io;

public final class IoComponent2 {
   public static volatile IoComponent2.Contract ref;

   public static void applyAlt(IoComponent2.Contract arg) {
      ref = arg;
   }

   public static void apply(IoComponent2.Contract arg) {
      if (ref == arg) {
         ref = null;
      }
   }

   public static boolean checkAlt() {
      IoComponent2.Contract contract = ref;
      return contract != null && contract.checkMain();
   }

   public static double computeDoubleAlt(double d) {
      IoComponent2.Contract contract = ref;
      return contract == null ? d : contract.computeDoubleMain(d);
   }

   public static boolean check() {
      IoComponent2.Contract contract = ref;
      return contract != null && contract.check();
   }

   public static double getDouble() {
      IoComponent2.Contract contract = ref;
      return contract == null ? 1.0 : contract.getDouble();
   }

   public static boolean matches(double d) {
      IoComponent2.Contract contract = ref;
      return contract != null && contract.matches(d);
   }

   public static boolean checkNext() {
      IoComponent2.Contract contract = ref;
      return contract != null && contract.checkNext();
   }

   public static double computeDouble(double d) {
      IoComponent2.Contract contract = ref;
      return contract == null ? d : contract.computeDoubleNext(d);
   }

   public interface Contract {
      boolean checkMain();

      double computeDoubleMain(double d);

      boolean check();

      double getDouble();

      boolean matches(double d);

      boolean checkNext();

      double computeDoubleNext(double d);
   }
}
