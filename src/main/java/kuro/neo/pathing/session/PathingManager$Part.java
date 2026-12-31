package kuro.neo.pathing.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.PacketEvent;
import kuro.neo.pathing.debug.ServerCorrections;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.Packet;

public final class PathingManager$Part implements Function1<PacketEvent.Receive.Pre, Unit> {
   @Override
   public Unit invoke(PacketEvent.Receive.Pre ev) {
      this.apply(ev);
      return Unit.INSTANCE;
   }
   public final void apply(Event arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      PacketEvent.Receive.Pre pre = (PacketEvent.Receive.Pre)arg;
      boolean flag = false;
      ServerCorrections serverCorrections = ServerCorrections.REF;
      Packet packet2 = pre.getPacketAlt();
      ClientPlayerEntity player2 = Lambda.REF.getMinecraftClient().player;
      serverCorrections.apply(packet2, player2 != null ? player2.getId() : null);
   }
}
