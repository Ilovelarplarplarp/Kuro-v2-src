package kuro.core.cfg;

import kuro.event.Event;

public class CfgComponent16 extends Event {
   public final CfgComponent16.Mode ref;
   public double value;
   public double valueAlt;
   public double valueNext;
   public float amount;
   public float amountAlt;
   public boolean flag;

   public CfgComponent16(CfgComponent16.Mode arg, double d, double e, double f, float g, float h, boolean bl) {
      super(true);
      this.ref = arg;
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.amount = g;
      this.amountAlt = h;
      this.flag = bl;
   }

   public CfgComponent16.Mode get() {
      return this.ref;
   }

   public double getDoubleNext() {
      return this.value;
   }

   public double getDoubleAlt() {
      return this.valueAlt;
   }

   public double getDouble() {
      return this.valueNext;
   }

   public float getFloat() {
      return this.amount;
   }

   public float getFloatAlt() {
      return this.amountAlt;
   }

   public boolean checkAlt() {
      return this.flag;
   }

   public void applyNext(double d) {
      this.value = d;
   }

   public void apply(double d) {
      this.valueAlt = d;
   }

   public void applyAlt(double d) {
      this.valueNext = d;
   }

   public void apply(float f) {
      this.amount = f;
   }

   public void applyAlt(float f) {
      this.amountAlt = f;
   }

   public void apply(boolean bl) {
      this.flag = bl;
   }

   public enum Mode {
      REF,
      REFAlt;
   }
}
