package kuro.module.world;

import kuro.core.io.IoComponent13;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public class WorldComponent24 extends RegistryComponent4 {
   public WorldComponent24() {
      super("NoHurtCam", "Removes screen shake when taking damage", RegistryMode.REFMain);
   }

   @Override
   public void update() {
      IoComponent13.apply(true);
   }

   @Override
   public void updateAlt() {
      IoComponent13.apply(false);
   }
}
