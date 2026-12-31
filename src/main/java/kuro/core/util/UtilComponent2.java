package kuro.core.util;

import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.network.ClientPlayerEntity;

public final class UtilComponent2 extends RegistryComponent4 {
   public UtilComponent2() {
      super("Sprint", "Holds sprint while you move forward", RegistryMode.REFNext);
   }

   @Override
   public void updateAlt() {
      if (this.mc.options != null) {
         this.mc.options.sprintKey.setPressed(false);
      }
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36()) {
         ClientPlayerEntity player2 = this.mc.player;
         if (player2 != null && player2.input != null) {
            boolean flag = player2.input.playerInput.forward();
            this.mc.options.sprintKey.setPressed(flag && !player2.isUsingItem());
         }
      }
   }
}
