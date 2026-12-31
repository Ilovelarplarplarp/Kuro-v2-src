package kuro.core.io;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class IoComponent12 {
   public static final List<IoComponent12.Contract> LIST = new CopyOnWriteArrayList<>();
   public static volatile boolean flag = false;

   public static void apply(boolean bl) {
      flag = bl;
   }

   public static boolean checkAlt() {
      return flag;
   }

   public static void apply(IoComponent12.Contract arg) {
      if (arg != null && !LIST.contains(arg)) {
         LIST.add(arg);
      }
   }

   public static void applyAlt(IoComponent12.Contract arg) {
      LIST.remove(arg);
   }

   public static IoComponent12.Contract get() {
      for (int num = LIST.size() - 1; num >= 0; num--) {
         IoComponent12.Contract contract = LIST.get(num);
         if (contract != null && contract.checkNext()) {
            return contract;
         }
      }

      return null;
   }

   public static boolean checkMain() {
      return get() != null;
   }

   public static void apply(double d, double e) {
      IoComponent12.Contract contract = get();
      if (contract != null) {
         contract.apply(d, e);
      }
   }

   public static boolean checkNext() {
      IoComponent12.Contract contract = get();
      return contract != null && contract.check();
   }

   public static void update() {
      for (IoComponent12.Contract contract : LIST) {
         if (contract != null && contract.checkNext()) {
            contract.updateMain();
         }
      }
   }

   public static float getFloat() {
      IoComponent12.Contract contract = get();
      return contract == null ? Float.NaN : contract.getFloat();
   }

   public static float getFloatAlt() {
      IoComponent12.Contract contract = get();
      return contract == null ? Float.NaN : contract.getFloatAlt();
   }

   public static void apply(float f, float g) {
      IoComponent12.Contract contract = get();
      if (contract != null) {
         contract.apply(f, g);
      }
   }

   public static boolean check() {
      IoComponent12.Contract contract = get();
      return contract != null && contract.checkAlt();
   }

   public static double getDouble() {
      IoComponent12.Contract contract = get();
      return contract == null ? Double.NaN : contract.getDoubleNext();
   }

   public static double getDoubleNext() {
      IoComponent12.Contract contract = get();
      return contract == null ? Double.NaN : contract.getDoubleAlt();
   }

   public static double getDoubleAlt() {
      IoComponent12.Contract contract = get();
      return contract == null ? Double.NaN : contract.getDouble();
   }

   public interface Contract {
      boolean checkNext();

      void apply(double d, double e);

      void updateMain();

      float getFloat();

      float getFloatAlt();

      default boolean check() {
         return true;
      }

      default void apply(float f, float g) {
      }

      default boolean checkAlt() {
         return false;
      }

      default double getDoubleNext() {
         return 0.0;
      }

      default double getDoubleAlt() {
         return 0.0;
      }

      default double getDouble() {
         return 0.0;
      }
   }
}
