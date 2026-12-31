package kuro.render.gl;

import io.netty.buffer.Unpooled;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.Handler;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public final class GlComponent6 {
   public static PlayerInteractEntityC2SPacket computePlayerInteractEntityC2SPacket(int i) {
      PacketByteBuf packetByteBuf = new PacketByteBuf(Unpooled.buffer());

      try {
         packetByteBuf.writeVarInt(i);
         packetByteBuf.writeVarInt(1);
         packetByteBuf.writeBoolean(false);
         return (PlayerInteractEntityC2SPacket)PlayerInteractEntityC2SPacket.CODEC.decode(packetByteBuf);
      } finally {
         packetByteBuf.release();
      }
   }

   public static int computeInt(PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket) {
      PacketByteBuf packetByteBuf = new PacketByteBuf(Unpooled.buffer());

      try {
         PlayerInteractEntityC2SPacket.CODEC.encode(packetByteBuf, playerInteractEntityC2SPacket);
         return packetByteBuf.readVarInt();
      } finally {
         packetByteBuf.release();
      }
   }

   public static boolean matches(PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket) {
      boolean[] flagArr = new boolean[]{false};
      playerInteractEntityC2SPacket.handle(new Part(flagArr));
      return flagArr[0];
   }

   public static class Part implements Handler {
      public final boolean[] flag;

      public Part(boolean[] flag) {
         this.flag = flag;
      }

      public void interact(Hand hand) {
      }

      public void interactAt(Hand hand, Vec3d pos) {
      }

      public void attack() {
         this.flag[0] = true;
      }
   }
}
