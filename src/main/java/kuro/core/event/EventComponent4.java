package kuro.core.event;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kuro.module.registry.RegistryComponent4;

public class EventComponent4 {
   public final AtomicBoolean atomicBoolean = new AtomicBoolean();
   public final AtomicBoolean atomicBooleanAlt = new AtomicBoolean();
   public final Map<RegistryComponent4, Integer> map = new HashMap<>();
   public final boolean flag;
   public RegistryComponent4 ref;
   public RegistryComponent4 refAlt;

   public EventComponent4() {
      this(false);
   }

   public EventComponent4(boolean bl) {
      this.flag = bl;
   }

   public void apply(RegistryComponent4 arg, int i) {
      this.map.put(arg, i);
   }

   public boolean matchesNext(RegistryComponent4 arg) {
      return this.ref != null && this.ref.equals(arg);
   }

   public boolean matchesAux(RegistryComponent4 arg) {
      return this.refAlt != null && this.refAlt.equals(arg);
   }

   public boolean check() {
      return this.atomicBooleanAlt.get();
   }

   public void update() {
      this.atomicBooleanAlt.set(false);
      this.refAlt = null;
   }

   public void apply(RegistryComponent4 arg) {
      this.atomicBooleanAlt.set(true);
      this.refAlt = arg;
   }

   public void apply(boolean bl) {
      this.atomicBoolean.set(bl);
   }

   public boolean checkAlt() {
      return this.atomicBoolean.get();
   }

   public void updateExtra() {
      this.atomicBoolean.set(true);
   }

   public void updateAlt() {
      this.atomicBoolean.set(false);
   }

   public boolean matchesCore(RegistryComponent4 arg) {
      int num = this.map.getOrDefault(arg, 0);
      int num2 = this.ref == null ? 0 : this.map.getOrDefault(this.ref, 0);
      return num > num2;
   }

   public boolean matchesAlt(RegistryComponent4 arg) {
      if (this.flag) {
         if (this.matchesAux(arg)) {
            this.update();
            return true;
         }

         if (!this.matchesNext(arg)) {
            return false;
         }
      }

      this.ref = null;
      this.atomicBoolean.set(false);
      return true;
   }

   public boolean matchesSub(RegistryComponent4 arg) {
      if (this.flag) {
         if (this.atomicBoolean.get() || this.check() && !this.matchesAux(arg)) {
            return false;
         }

         this.update();
      }

      this.ref = arg;
      this.atomicBoolean.set(true);
      return true;
   }

   public boolean matchesExtra(RegistryComponent4 arg) {
      if (this.matchesSub(arg)) {
         return true;
      }

      if (this.flag && this.checkAlt() && !this.matchesNext(arg)) {
         if (this.check() && !this.matchesAux(arg)) {
            return false;
         }

         if (!this.matchesCore(arg)) {
            return false;
         }

         this.apply(arg);
      }

      return false;
   }
}
