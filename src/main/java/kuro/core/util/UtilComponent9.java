package kuro.core.util;

import kuro.core.cfg.CfgComponent2;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;

public final class UtilComponent9 extends RegistryComponent4 {
   public UtilComponent9() {
      super("AntiHunger", "Stops sprinting from draining hunger. Your hits lose the extra sprint knockback", RegistryMode.REFNext);
   }

   @Override
   public void update() {
      this.apply(false);
   }

   @Override
   public void updateAlt() {
      this.apply(true);
   }

   public void apply(boolean bl) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 != null && player2.isSprinting()) {
         GuiComponent12.apply(new ClientCommandC2SPacket(player2, bl ? Mode.START_SPRINTING : Mode.STOP_SPRINTING));
      }
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && arg.checkNext()) {
         if (arg.getPacket() instanceof ClientCommandC2SPacket clientCommandC2SPacket && clientCommandC2SPacket.getMode() == Mode.START_SPRINTING) {
            arg.check();
         }
      }
   }
}
