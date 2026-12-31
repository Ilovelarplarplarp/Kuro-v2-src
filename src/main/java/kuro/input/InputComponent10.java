package kuro.input;

public final class InputComponent10 {
   public static final ThreadLocal<Boolean> Mh = ThreadLocal.withInitial(() -> Boolean.FALSE);

   public static boolean check() {
      return Mh.get();
   }

   public static void apply(boolean bl) {
      Mh.set(bl);
   }
}
