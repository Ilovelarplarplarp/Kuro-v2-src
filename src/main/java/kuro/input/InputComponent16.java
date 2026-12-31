package kuro.input;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kuro.module.registry.RegistryComponent4;

public class InputComponent16 {
   public final Map<RegistryComponent4, Integer> JT = new ConcurrentHashMap<>();
   public RegistryComponent4 ref;
   public RegistryComponent4 refAlt;

   public void apply(RegistryComponent4 arg, int i) {
      if (arg != null) {
         this.JT.put(arg, i);
      }
   }

   public int computeInt(RegistryComponent4 arg) {
      return arg == null ? 0 : this.JT.getOrDefault(arg, 0);
   }

   public boolean checkAlt() {
      return this.ref != null;
   }

   public RegistryComponent4 getNext() {
      return this.ref;
   }

   public RegistryComponent4 get() {
      return this.ref;
   }

   public boolean check() {
      return this.refAlt != null;
   }

   public RegistryComponent4 getAlt() {
      return this.refAlt;
   }

   public boolean matchesExtra(RegistryComponent4 arg) {
      return this.checkAlt() && this.ref == arg && this.refAlt == null;
   }

   public boolean matchesNext(RegistryComponent4 arg) {
      return this.ref == arg;
   }

   public boolean matches(RegistryComponent4 arg) {
      return this.refAlt == arg;
   }

   public boolean matchesCore(RegistryComponent4 arg) {
      return this.computeInt(arg) > this.computeInt(this.ref);
   }

   public boolean matches(RegistryComponent4 arg, RegistryComponent4 arg2) {
      return this.computeInt(arg) > this.computeInt(arg2);
   }

   public boolean matchesMain(RegistryComponent4 arg) {
      return this.checkAlt() && !this.matchesNext(arg) && !this.matchesCore(arg)
         ? true
         : this.check() && !this.matches(arg) && this.matches(this.refAlt, this.ref);
   }

   public boolean matchesAux(RegistryComponent4 arg) {
      if (this.ref != null && this.ref != arg) {
         this.refAlt = arg;
         return false;
      } else {
         this.ref = arg;
         this.refAlt = null;
         return true;
      }
   }

   public boolean matchesAlt(RegistryComponent4 arg) {
      return this.matches(arg, false);
   }

   public boolean matches(RegistryComponent4 arg, boolean bl) {
      if (bl
         && this.checkAlt()
         && !this.matchesNext(arg)
         && InputComponent6.KK.checkNext()
         && (this.matchesCore(arg) || ((InputComponent14)InputComponent6.KK.getAlt()).check_13())) {
         RegistryComponent4 registryComponent4 = this.ref;
         this.refAlt = null;
         this.matchesSub(registryComponent4);
      }

      return this.matchesAux(arg);
   }

   public boolean matchesSub(RegistryComponent4 arg) {
      if (this.ref == arg) {
         if (this.refAlt != null) {
            this.ref = this.refAlt;
            this.refAlt = null;
         } else {
            this.ref = null;
         }

         return true;
      } else {
         if (this.refAlt == arg) {
            this.refAlt = null;
         }

         return false;
      }
   }
}
