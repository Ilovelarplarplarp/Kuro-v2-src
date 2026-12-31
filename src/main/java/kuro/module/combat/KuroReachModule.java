package kuro.module.combat;

import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kuro.core.cfg.CfgComponent18;
import kuro.core.cfg.CfgComponent2;
import kuro.core.cfg.CfgComponent21;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.DamageTiltS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;

public final class KuroReachModule extends RegistryComponent4 {
   public static final long LONGVAL = 5000L;
   public static final MinecraftClient MC = MinecraftClient.getInstance();
   public final Queue<Packet<?>> queue = new ConcurrentLinkedQueue<>();
   public volatile long longVal;

   public KuroReachModule() {
      super("KuroReach", "Found and made by Pixel", RegistryMode.REF);
   }

   @Override
   public void update() {
      this.queue.clear();
      this.longVal = 0L;
   }

   @Override
   public void updateAlt() {
      this.updateNext();
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (!arg.checkNext() && !arg.checkSub() && MC.player != null && MC.world != null) {
         Packet packet2 = arg.getPacket();
         if (packet2 != null) {
            if (packet2 instanceof DisconnectS2CPacket) {
               this.updateNext();
            } else if (System.currentTimeMillis() < this.longVal) {
               this.queue.add(packet2);
               arg.check();
            } else {
               int num = MC.player.getId();
               boolean flag = packet2 instanceof EntityDamageS2CPacket entityDamageS2CPacket && entityDamageS2CPacket.entityId() == num
                  || packet2 instanceof DamageTiltS2CPacket damageTiltS2CPacket && damageTiltS2CPacket.id() == num;
               if (flag) {
                  this.longVal = System.currentTimeMillis() + 5000L;
               }
            }
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent18 arg) {
      if (this.longVal != 0L && System.currentTimeMillis() >= this.longVal) {
         this.updateNext();
      }
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.queue.clear();
      this.longVal = 0L;
   }

   public void updateNext() {
      this.longVal = 0L;
      ClientPlayNetworkHandler clientPlayNetworkHandler = MC.getNetworkHandler();
      if (clientPlayNetworkHandler == null) {
         this.queue.clear();
      } else {
         Iterator iter = this.queue.iterator();

         while (iter.hasNext()) {
            Packet packet2 = (Packet)iter.next();
            iter.remove();

            try {
               packet2.apply(clientPlayNetworkHandler);
            } catch (Throwable err) {
            }
         }
      }
   }
}
