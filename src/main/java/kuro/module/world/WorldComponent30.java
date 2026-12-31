package kuro.module.world;

import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public final class WorldComponent30 extends RegistryComponent4 {
   public boolean flag = true;

   public WorldComponent30() {
      super("No Bounce", "Disables view bobbing", RegistryMode.REFMain);
   }

   @Override
   public void update() {
      this.flag = (Boolean)this.mc.options.getBobView().getValue();
      this.mc.options.getBobView().setValue(false);
   }

   @Override
   public void updateAlt() {
      this.mc.options.getBobView().setValue(this.flag);
   }
}
