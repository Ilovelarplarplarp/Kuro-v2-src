package kuro.module.world;

import kuro.core.cfg.CfgComponent2;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent12;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket.Status;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;

public final class WorldComponent7 extends RegistryComponent4 {
   public WorldComponent7() {
      super("Anti Resource Pack", "Refuses server resource packs", RegistryMode.REFMain);
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (this.check_36() && arg.checkAlt()) {
         if (arg.getPacket() instanceof ResourcePackSendS2CPacket resourcePackSendS2CPacket) {
            arg.check();
            GuiComponent12.apply(new ResourcePackStatusC2SPacket(resourcePackSendS2CPacket.id(), Status.ACCEPTED));
            GuiComponent12.apply(new ResourcePackStatusC2SPacket(resourcePackSendS2CPacket.id(), Status.SUCCESSFULLY_LOADED));
         }
      }
   }
}
