package kuro.module.combat;

import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.mixin.MinecraftClientAccessor2;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public final class NoMissDelayModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Hold", "Milliseconds the penalty stays cleared", 150.0, 0.0, 500.0, 10.0);
   public long longVal = 0L;

   public NoMissDelayModule() {
      super("No Miss Delay", "Clears the miss cooldown after a whiffed swing", RegistryMode.REF);
      this.apply(this.ref);
   }

   @Override
   public void update() {
      this.longVal = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36()) {
         if (arg.getLivingEntity() == null) {
            this.longVal = System.currentTimeMillis() + this.ref.getLong();
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36()) {
         if (System.currentTimeMillis() <= this.longVal) {
            try {
               ((MinecraftClientAccessor2)this.mc).setMissTime(0);
            } catch (Throwable err) {
            }
         }
      }
   }
}
