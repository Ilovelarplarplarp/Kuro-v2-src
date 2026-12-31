package kuro.util.rotation;

public final class RotationComponent4 {
   public static volatile boolean flag = false;
   public static volatile boolean AT = false;
   public static volatile float amount = 0.0F;
   public static volatile float amountAlt = 1.0F;

   public static boolean check() {
      return !AT && flag;
   }
}
