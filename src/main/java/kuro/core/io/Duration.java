package kuro.core.io;

import java.util.List;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.module.registry.RegistryComponent4;

public final class Duration {
   public static final WorldComponent10 REF = new WorldComponent10("Duration", "Seconds each notification stays up", 2.5, 1.0, 10.0, 0.5);
   public static final WorldComponent10 REFAlt = new WorldComponent10("Max Display", "Most notifications on screen at once", 3.0, 1.0, 10.0, 1.0);
   public static final WorldComponent8 REFNext = new WorldComponent8("Module Toggles", "Pop up when a module is turned on or off", true);
   public static final WorldComponent8 REFMain = new WorldComponent8("Sound", "Click when a notification arrives", false);

   public static List<WorldComponent9<?>> getList() {
      return List.of(REF, REFAlt, REFNext, REFMain);
   }

   public static void apply(RegistryComponent4 arg) {
      arg.applyAlt(REF, REFAlt, REFNext, REFMain);
   }
}
