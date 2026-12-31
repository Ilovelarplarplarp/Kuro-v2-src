package kuro.module.world;

import kuro.core.io.IoComponent4;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public final class WorldComponent14 extends RegistryComponent4 {
   public WorldComponent14() {
      super("Fullbright", "Lights up the world as if everything were at full brightness", RegistryMode.REFMain);
   }

   @Override
   public void update() {
      IoComponent4.apply(true);
   }

   @Override
   public void updateAlt() {
      IoComponent4.apply(false);
   }
}
