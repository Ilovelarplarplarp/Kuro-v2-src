package kuro.core.net;

public final class NetComponent14 {
   public static double computeDouble(NetComponent14.Entry arg) {
      double dVal = 0.0;
      dVal += Math.clamp(arg.value_10Alt(), -20.0, 20.0) / 20.0 * 1.2;
      dVal += (Math.clamp(arg.getDoubleEx(), 0.0, 1.0) - Math.clamp(arg.getDoubleSub(), 0.0, 1.0)) * 1.4;
      if (arg.flagSubAlt()) {
         dVal += 0.25;
      }

      if (arg.check()) {
         dVal += 0.8;
      }

      if (arg.checkNext()) {
         dVal -= 0.8;
      }

      if (arg.checkAlt()) {
         dVal += arg.check() ? 0.3 : -0.35;
      }

      if (arg.checkMain()) {
         dVal -= 0.5;
      }

      if (arg.getDoubleExt() >= arg.getDoubleMain() - 0.35 && arg.getDoubleExt() <= arg.getDoubleMain() + 0.35) {
         dVal += 0.15;
      }

      if (arg.getDoubleExt() < 2.0) {
         dVal -= 0.3;
      }

      if (arg.getDoubleAlt() > 0.12 && arg.getDoubleEx() < 0.92) {
         dVal -= 0.35;
      }

      dVal -= Math.clamp(arg.getDouble(), 0.0, 1.0) * 0.3;
      dVal -= Math.clamp(arg.getDoubleCore(), 0.0, 1.0) * 0.3;
      dVal += Math.clamp(arg.getDoubleNext(), 0.0, 1.0) * 0.4;
      if (arg.checkAlt()) {
         dVal -= Math.clamp(arg.getDoubleExtra(), 0.0, 1.0) * 0.3;
      }

      return dVal - Math.min(Math.max(arg.getDoubleAux(), 0.0), 4.0) * 0.05;
   }

   public static NetComponent14.Mode2 compute(NetComponent14.Entry arg) {
      return compute(arg, 0.0);
   }

   public static NetComponent14.Mode2 compute(NetComponent14.Entry arg, double d) {
      double dVal = computeDouble(arg) + Math.clamp(d, -1.0, 1.0) * 0.45;
      if (dVal >= 0.1) {
         return NetComponent14.Mode2.REF;
      } else {
         return dVal <= -0.45 ? NetComponent14.Mode2.REFNext : NetComponent14.Mode2.REFAlt;
      }
   }

   public static double computeDouble(double d, NetComponent14.Mode2 arg, double e) {
      double dVal = switch (arg) {
         case REF -> d - 0.1;
         case REFAlt -> d;
         case REFNext -> d + 0.3;
      };
      if (e > 0.08) {
         dVal += 0.1;
      }

      return Math.clamp(dVal, 1.9, 2.85);
   }

   public static boolean matches(NetComponent14.Entry arg, boolean bl) {
      return matches(arg, bl, 0.0);
   }

   public static boolean matches(NetComponent14.Entry arg, boolean bl, double d) {
      return compute(arg, d) == NetComponent14.Mode2.REFNext ? false : bl || !(arg.getDouble() > 0.75) || !(arg.getDoubleSub() > 0.92);
   }

   public static NetComponent14.Mode compute(double d, boolean bl, double e, double f, double g) {
      if (bl) {
         return NetComponent14.Mode.REFNext;
      } else if (g >= 3.0 && f < 0.25) {
         return NetComponent14.Mode.REFNext;
      } else if (d < 2.0) {
         return NetComponent14.Mode.REFAlt;
      } else {
         return d < 2.35 && e > 0.65 ? NetComponent14.Mode.REFAlt : NetComponent14.Mode.REF;
      }
   }

   public static int computeInt(double d) {
      if (d > 0.35) {
         return -1;
      } else {
         return d < -0.35 ? 1 : 0;
      }
   }

   public static boolean matches(boolean bl, int i) {
      return bl && i <= 3;
   }

   public static double computeDouble(double d, double e, boolean bl, double f) {
      if (bl && !(e <= d)) {
         double dVal = Math.clamp(0.4 + 0.3 * (f + 1.0), 0.0, 1.0);
         return d + (e - d) * dVal;
      } else {
         return d;
      }
   }

   public record Entry(
      double value,
      double valueAlt,
      double valueNext,
      double valueMain,
      double valueSub,
      double valueExtra,
      boolean flag,
      boolean flagAlt,
      boolean flagNext,
      boolean flagMain,
      boolean flagSub,
      double valueCore,
      double valueAux,
      double value_8,
      double value_9,
      double value_10
   ) {

      public double value_10Alt() {
         return this.value;
      }

      public double getDoubleEx() {
         return this.valueAlt;
      }

      public double getDoubleSub() {
         return this.valueNext;
      }

      public double getDoubleExt() {
         return this.valueMain;
      }

      public double getDoubleMain() {
         return this.valueSub;
      }

      public double getDoubleAlt() {
         return this.valueExtra;
      }

      public boolean flagSubAlt() {
         return this.flag;
      }

      public boolean checkAlt() {
         return this.flagAlt;
      }

      public boolean checkMain() {
         return this.flagNext;
      }

      public boolean check() {
         return this.flagMain;
      }

      public boolean checkNext() {
         return this.flagSub;
      }

      public double getDouble() {
         return this.valueCore;
      }

      public double getDoubleCore() {
         return this.valueAux;
      }

      public double getDoubleNext() {
         return this.value_8;
      }

      public double getDoubleExtra() {
         return this.value_9;
      }

      public double getDoubleAux() {
         return this.value_10;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext;
   }
}
