package kuro.core.math;

import java.util.Locale;

public enum MathMode2 {
   REF,
   REFAlt,
   REFNext,
   REFMain,
   REFSub,
   REFExtra,
   REFCore,
   REFAux,
   REF_8,
   REF_9,
   REF_10,
   REF_11,
   REF_12,
   REF_13;

   public static MathMode2[] get() {
      return MathMode2.values();
   }

   public static MathMode2 compute(String string) {
      return Enum.valueOf(MathMode2.class, string);
   }

   public String getText() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   public String getTextAlt() {
      return "ability/icons/" + this.getText() + ".png";
   }
}
