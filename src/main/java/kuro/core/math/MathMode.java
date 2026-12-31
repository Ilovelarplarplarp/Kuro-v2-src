package kuro.core.math;

public enum MathMode {
   REF,
   REFAlt,
   REFNext;

   public static MathMode[] getAlt() {
      return MathMode.values();
   }

   public static MathMode compute(String string) {
      return Enum.valueOf(MathMode.class, string);
   }
}
