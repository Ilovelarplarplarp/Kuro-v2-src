package kuro.module.world;

import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public final class WorldComponent6 extends RegistryComponent4 {
   public WorldComponent6() {
      super("Camera", "Turns every camera module below it on or off at once; bind a key to switch them all", RegistryMode.REFMain);
   }
}
