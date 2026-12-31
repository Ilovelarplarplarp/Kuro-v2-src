package kuro.core.world;

import kuro.module.registry.RegistryComponent4;

public class WorldComponent4 extends WorldComponent8 {
   public final RegistryComponent4 ref;

   public WorldComponent4(String string, String string2, RegistryComponent4 arg) {
      super(string, string2, false);
      this.ref = arg;
   }

   @Override
   public Boolean getBoolean() {
      return this.ref.check_36();
   }

   @Override
   public void apply(Boolean boolean_) {
      if (boolean_ != null) {
         this.ref.applyExt(boolean_);
         this.applyAlt(boolean_);
      }
   }
}
