package kuro.module.combat;

import kuro.core.cfg.CfgComponent2;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.combat.mode.ModeComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;

public final class CrystalOptimizerModule extends RegistryComponent4 {
   public final WorldComponent8 ref = new WorldComponent8("No Bobbing", "Disable item bobbing animation when placing crystals", true);
   public final ModeComponent refAlt = new ModeComponent();

   public CrystalOptimizerModule() {
      super("Crystal Optimizer", "Makes placing and breaking crystals feel faster", RegistryMode.REF);
      this.apply(this.ref);
   }

   public boolean check() {
      return this.check_36() && this.ref.getBoolean();
   }

   public void apply(Entity entity) {
      if (this.check_36() && entity != null) {
         if (this.refAlt.check()) {
            entity.discard();
            entity.setRemoved(RemovalReason.KILLED);
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36()) {
         this.refAlt.apply(arg, this);
      }
   }
}
