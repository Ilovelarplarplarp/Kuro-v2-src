package kuro.core.cfg;

import kuro.event.Event;
import kuro.module.registry.RegistryComponent4;

public class CfgComponent14 extends Event {
   public final RegistryComponent4 ref;
   public final boolean flag;

   public CfgComponent14(RegistryComponent4 arg, boolean bl) {
      this.ref = arg;
      this.flag = bl;
   }

   public RegistryComponent4 get() {
      return this.ref;
   }

   public boolean checkAlt() {
      return this.flag;
   }
}
