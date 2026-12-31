package kuro.core.event;

import kuro.module.registry.RegistryComponent4;

public class EventComponent5 extends EventComponent4 {
   public EventComponent5() {
      super(true);
   }

   @Override
   public boolean checkAlt() {
      return super.checkAlt();
   }

   public boolean matches(RegistryComponent4 arg) {
      boolean flag = false;
      if (this.checkAlt() && !this.matchesNext(arg) && !this.matchesCore(arg)) {
         flag = true;
      }

      if (this.check() && !this.matchesAux(arg) && this.matchesCore(this.refAlt)) {
         flag = true;
      }

      return flag;
   }

   public boolean matchesMain(RegistryComponent4 arg) {
      return this.checkAlt() && this.matchesNext(arg) && !this.check();
   }

   public RegistryComponent4 get() {
      return this.ref;
   }

   @Override
   public boolean matchesAlt(RegistryComponent4 arg) {
      return super.matchesAlt(arg);
   }

   public boolean matchesEx(RegistryComponent4 arg) {
      return this.matches(arg, false);
   }

   public boolean matches(RegistryComponent4 arg, boolean bl) {
      return this.matchesExtra(arg);
   }
}
