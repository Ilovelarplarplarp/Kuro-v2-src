package kuro.input;

public class InputComponent15 {
   public float amount;
   public float amountAlt;

   public InputComponent15(float f, float g) {
      this.amount = f;
      this.amountAlt = g;
   }

   public float getFloatAlt() {
      return this.amount;
   }

   public void applyAlt(float f) {
      this.amount = f;
   }

   public float getFloat() {
      return this.amountAlt;
   }

   public void apply(float f) {
      this.amountAlt = f;
   }
}
