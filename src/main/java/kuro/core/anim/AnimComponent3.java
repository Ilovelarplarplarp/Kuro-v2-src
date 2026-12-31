package kuro.core.anim;

import kuro.core.tween.TweenComponent;

public class AnimComponent3 {
   public static final double VALUE = Math.PI / 180.0;
   public static final double VALUEAlt = 180.0 / Math.PI;
   public final float amount;
   public final float amountAlt;

   public AnimComponent3(float f, float g) {
      this.amount = f;
      this.amountAlt = g;
   }

   public AnimComponent3(double d, double e) {
      this((float)d, (float)e);
   }

   public float getFloat() {
      return this.amount;
   }

   public float getFloatAlt() {
      return this.amountAlt;
   }

   public boolean matchesAlt(AnimComponent3 arg) {
      float fVal = Math.abs(TweenComponent.computeFloat(this.amount) - TweenComponent.computeFloat(arg.amount));
      return fVal < 0.1 || fVal > 359.9;
   }

   public boolean matches(AnimComponent3 arg) {
      return this.matchesAlt(arg) && Math.abs(this.amountAlt - arg.amountAlt) < 0.1;
   }

   public boolean matches(AnimComponent3 arg, float f) {
      float fVal = Math.abs(TweenComponent.computeFloat(this.amount) - TweenComponent.computeFloat(arg.amount));
      float fVal2 = Math.abs(this.amountAlt - arg.amountAlt);
      return (fVal < f || fVal > 360.0F - f) && fVal2 < f;
   }

   public AnimComponent3 compute(AnimComponent3 arg) {
      return new AnimComponent3(this.amount + arg.amount, this.amountAlt + arg.amountAlt);
   }

   public AnimComponent3 computeAlt(AnimComponent3 arg) {
      return new AnimComponent3(this.amount - arg.amount, this.amountAlt - arg.amountAlt);
   }

   public AnimComponent3 get() {
      return new AnimComponent3(TweenComponent.computeFloat(this.amount), this.amountAlt);
   }

   public double getDouble() {
      return Math.abs(this.amount) + Math.abs(this.amountAlt);
   }
}
