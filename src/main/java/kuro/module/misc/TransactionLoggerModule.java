package kuro.module.misc;

import kuro.core.cfg.CfgComponent2;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent27;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;

public class TransactionLoggerModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Limit", "Stop logging after this many (0 = never stop)", 20.0, 0.0, 500.0, 1.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Show Step", "Also show how far each id moved from the last one", true);
   public int count;
   public Integer integer;

   public TransactionLoggerModule() {
      super("Transaction Logger", "Logs transaction packets to chat; useful for working out a server's anticheat", RegistryMode.REFExtra);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void update() {
      this.count = 0;
      this.integer = null;
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (arg.checkAlt() && arg.getPacket() instanceof CommonPingS2CPacket commonPingS2CPacket) {
         int num = commonPingS2CPacket.getParameter();
         MinecraftClient.getInstance()
            .execute(
               () -> {
                  int elem = this.ref.getDoubleMain().intValue();
                  if (elem <= 0 || this.count < elem) {
                     this.count++;
                     String str = this.refAlt.getBoolean() && this.integer != null
                        ? "  (" + (num - this.integer >= 0 ? "+" : "") + (num - this.integer) + ")"
                        : "";
                     this.integer = num;
                     GuiComponent27.applyNext("Transaction: " + num + str);
                  }
               }
            );
      }
   }
}
