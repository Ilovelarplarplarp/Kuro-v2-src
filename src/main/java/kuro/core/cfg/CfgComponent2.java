package kuro.core.cfg;

import kuro.event.Event;
import net.minecraft.network.packet.Packet;

public class CfgComponent2 extends Event {
   public final CfgComponent2.Mode ref;
   public final Packet<?> packet;

   public CfgComponent2(CfgComponent2.Mode arg, Packet<?> packet) {
      super(true);
      this.ref = arg;
      this.packet = packet;
   }

   public CfgComponent2.Mode get() {
      return this.ref;
   }

   public boolean checkNext() {
      return this.ref == CfgComponent2.Mode.REF;
   }

   public boolean checkAlt() {
      return this.ref == CfgComponent2.Mode.REFAlt;
   }

   public Packet<?> getPacket() {
      return this.packet;
   }

   public enum Mode {
      REF,
      REFAlt;
   }
}
