package kuro.module.movement;

import kuro.core.util.UtilComponent7;
import kuro.module.registry.RegistryComponent4;

public final class MovementComponent3 {
   public static void apply(RegistryComponent4 arg) {
      if (arg.check_36() && !UtilComponent7.check()) {
         arg.applyExt(false);
      }
   }
}
