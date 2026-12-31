package kuro.core.math;

public abstract class MathComponent4 {
   public boolean flag = true;
   public MathComponent4.Mode2 ref = MathComponent4.Mode2.REF;
   public MathComponent4.Mode refAlt = MathComponent4.Mode.REF;
   public float amount;
   public float amountAlt;
   public float amountNext;
   public float amountMain;
   public float amountSub;
   public float amountExtra;
   public float amountCore;

   public MathComponent4 compute(MathComponent4.Mode2 arg, MathComponent4.Mode arg2, float f, float g) {
      this.ref = arg;
      this.refAlt = arg2;
      this.amount = f;
      this.amountAlt = g;
      return this;
   }

   public abstract void apply(MathApi2 arg, MathApi arg2);

   public abstract void apply(MathApi2 arg, MathApi arg2, float f, float g);

   public final float computeFloat(float f) {
      switch (this.ref) {
         case REF:
            return this.amount;
         case REFAlt:
            return f / 2.0F - this.amountNext / 2.0F + this.amount;
         default:
            return f - this.amountNext - this.amount;
      }
   }

   public final float computeFloatAlt(float f) {
      switch (this.refAlt) {
         case REF:
            return this.amountAlt;
         case REFAlt:
            return f / 2.0F + this.amountAlt;
         default:
            return f - this.amountMain - this.amountAlt;
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;

      public static MathComponent4.Mode[] getAlt() {
         return MathComponent4.Mode.values();
      }

      public static MathComponent4.Mode compute(String string) {
         return Enum.valueOf(MathComponent4.Mode.class, string);
      }
   }

   public enum Mode2 {
      REF,
      REFAlt,
      REFNext;

      public static MathComponent4.Mode2[] getAlt() {
         return MathComponent4.Mode2.values();
      }

      public static MathComponent4.Mode2 compute(String string) {
         return Enum.valueOf(MathComponent4.Mode2.class, string);
      }
   }
}
