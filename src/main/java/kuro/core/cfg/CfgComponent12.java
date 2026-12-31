package kuro.core.cfg;

import kuro.event.Event;

public class CfgComponent12 extends Event {
   public final CfgComponent12.Mode ref;
   public double value;
   public double valueAlt;

   public CfgComponent12(CfgComponent12.Mode arg, double d, double e) {
      this.ref = arg;
      this.value = d;
      this.valueAlt = e;
   }

   public CfgComponent12.Mode get() {
      return this.ref;
   }

   public boolean checkAlt() {
      return this.ref == CfgComponent12.Mode.REF;
   }

   public boolean checkNext() {
      return this.ref == CfgComponent12.Mode.REFAlt;
   }

   public double getDoubleAlt() {
      return this.value;
   }

   public double getDouble() {
      return this.valueAlt;
   }

   public void apply(double d) {
      this.value = d;
   }

   public void applyAlt(double d) {
      this.valueAlt = d;
   }

   public enum Mode {
      REF,
      REFAlt;
   }
}
