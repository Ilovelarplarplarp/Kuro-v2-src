package kuro.render.gui;

public final class DebugModule {
   public static void applyNext(String string) {
      System.out.println("[Kuro+] " + string);
   }

   public static void apply(String string, String string2) {
      System.out.println("[Kuro+][" + string + "] " + string2);
   }

   public static void applyAlt(String string) {
      System.out.println("[Kuro+] WARN: " + string);
   }

   public static void applyAlt(String string, String string2) {
      System.out.println("[Kuro+][" + string + "] WARN: " + string2);
   }

   public static void applyMain(String string) {
      System.err.println("[Kuro+] ERROR: " + string);
   }

   public static void apply(String string, Throwable throwable) {
      System.err.println("[Kuro+] ERROR: " + string);
      if (throwable != null) {
         throwable.printStackTrace(System.err);
      }
   }

   public static void applyMain(String string, String string2) {
      System.err.println("[Kuro+][" + string + "] ERROR: " + string2);
   }

   public static void apply(String string, String string2, Throwable throwable) {
      System.err.println("[Kuro+][" + string + "] ERROR: " + string2);
      if (throwable != null) {
         throwable.printStackTrace(System.err);
      }
   }

   public static void apply(String string) {
      if (Boolean.getBoolean("kuroplus.debug")) {
         System.out.println("[Kuro+][debug] " + string);
      }
   }

   public static void applyNext(String string, String string2) {
      if (Boolean.getBoolean("kuroplus.debug") || Boolean.getBoolean("kuroplus.debug." + string)) {
         System.out.println("[Kuro+][" + string + "][debug] " + string2);
      }
   }
}
