package kuro.input;

import net.minecraft.util.math.MathHelper;

public class InputComponent5 {
   public final float JR;
   public final float JS;

   public InputComponent5(float f, float g) {
      this.JR = f;
      this.JS = g;
   }

   public InputComponent5(double d, double e) {
      this((float)d, (float)e);
   }

   public float getFloat() {
      return this.JR;
   }

   public float getFloatAlt() {
      return this.JS;
   }

   public float getFloatMain() {
      return this.JR;
   }

   public float getFloatNext() {
      return this.JS;
   }

   public InputComponent5 computeAlt(InputComponent5 arg) {
      return new InputComponent5(this.JR + arg.JR, this.JS + arg.JS);
   }

   public InputComponent5 compute(InputComponent5 arg) {
      return new InputComponent5(this.JR - arg.JR, this.JS - arg.JS);
   }

   public InputComponent5 computeNext(InputComponent5 arg) {
      return this.compute(arg);
   }

   public InputComponent5 get() {
      return new InputComponent5(MathHelper.wrapDegrees(this.JR), this.JS);
   }

   public InputComponent5 getAlt() {
      return this.get();
   }

   public double getDouble() {
      return Math.abs(this.JR) + Math.abs(this.JS);
   }

   public double getDoubleAlt() {
      return this.getDouble();
   }

   public boolean matches(InputComponent5 arg) {
      float fVal = Math.abs(MathHelper.wrapDegrees(this.JR) - MathHelper.wrapDegrees(arg.JR));
      return fVal < 0.1F || fVal > 359.9F;
   }

   public boolean matchesNext(InputComponent5 arg) {
      return this.matches(arg);
   }

   public boolean matchesMain(InputComponent5 arg) {
      return this.matches(arg) && Math.abs(this.JS - arg.JS) < 0.1F;
   }

   public boolean matchesAlt(InputComponent5 arg) {
      return this.matchesMain(arg);
   }

   public boolean matches(InputComponent5 arg, float f) {
      float fVal = Math.abs(MathHelper.wrapDegrees(this.JR) - MathHelper.wrapDegrees(arg.JR));
      float fVal2 = Math.abs(this.JS - arg.JS);
      return (fVal < f || fVal > 360.0F - f) && fVal2 < f;
   }

   public boolean matchesAlt(InputComponent5 arg, float f) {
      return this.matches(arg, f);
   }
}
