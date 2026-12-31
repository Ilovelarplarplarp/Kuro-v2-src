package kuro.module.combat;

import kuro.core.cfg.CfgComponent15;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public final class KeepSprintModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Restore Delay", "Milliseconds between the hit and sprinting again", 90.0, 0.0, 400.0, 10.0);
   public long longVal = 0L;
   public boolean flag = false;

   public KeepSprintModule() {
      super("Keep Sprint", "Restores sprint shortly after a hit", RegistryMode.REF);
      this.apply(this.ref);
   }

   @Override
   public void update() {
      this.flag = false;
      this.longVal = 0L;
   }

   @KuroEvent6
   public void apply(CfgComponent15 arg) {
      if (this.check_36() && this.mc.player != null) {
         if (arg.getLivingEntity() != null) {
            if (this.mc.player.isSprinting()) {
               if (this.mc.player.input != null && this.mc.player.input.playerInput.forward()) {
                  this.flag = true;
                  this.longVal = System.currentTimeMillis() + this.ref.getLong();
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.flag && this.check_36()) {
         if (System.currentTimeMillis() >= this.longVal) {
            this.flag = false;
            if (this.mc.player != null) {
               if (this.mc.player.input != null && this.mc.player.input.playerInput.forward()) {
                  this.mc.options.sprintKey.setPressed(true);
               }
            }
         }
      }
   }
}
