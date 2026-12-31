package kuro.core.cfg;

import kuro.event.Event;

public class CfgComponent9 extends Event {
   public final CfgComponent9.Mode ref;

   public CfgComponent9(CfgComponent9.Mode arg) {
      this.ref = arg;
   }

   public CfgComponent9.Mode get() {
      return this.ref;
   }

   public boolean checkNext() {
      return this.ref == CfgComponent9.Mode.REF;
   }

   public boolean checkAlt() {
      return this.ref == CfgComponent9.Mode.REFAlt;
   }

   public enum Mode {
      REF,
      REFAlt;
   }
}
