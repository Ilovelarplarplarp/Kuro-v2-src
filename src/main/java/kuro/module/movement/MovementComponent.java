package kuro.module.movement;

import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public abstract class MovementComponent extends RegistryComponent4 {
   public MovementComponent(String string, String string2) {
      super(string, string2, RegistryMode.REF_11);
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      MovementComponent3.apply(this);
   }
}
