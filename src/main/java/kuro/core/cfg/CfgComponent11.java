package kuro.core.cfg;

import kuro.event.Event;

public class CfgComponent11 extends Event {
   public final float amount;

   public CfgComponent11(float f) {
      this.amount = f;
   }

   public float getFloat() {
      return this.amount;
   }
}
