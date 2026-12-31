package kuro.util.timer;

public class TimerComponent3 {
   public float amount;
   public float amountAlt;

   public TimerComponent3(float f, float g) {
      this.amount = f;
      this.amountAlt = g;
   }

   public void apply(TimerComponent3 arg) {
      this.amount = arg.getFloatAlt();
      this.amountAlt = arg.getFloatMain();
   }

   public float getFloatAlt() {
      return this.amount;
   }

   public void apply(float f) {
      this.amount = f;
   }

   public float getFloatMain() {
      return this.amountAlt;
   }

   public void applyAlt(float f) {
      this.amountAlt = f;
   }

   public float getFloat() {
      return Math.abs(this.amount) + Math.abs(this.amountAlt);
   }

   public float getFloatNext() {
      return (float)Math.sqrt(this.amount * this.amount + this.amountAlt * this.amountAlt);
   }

   @Override
   public String toString() {
      return "Rotation{yaw=" + this.amount + ", pitch=" + this.amountAlt + "}";
   }
}
