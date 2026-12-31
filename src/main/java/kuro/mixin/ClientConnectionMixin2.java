package kuro.mixin;

import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import kuro.neo.lambda.event.EventFlow;
import kuro.neo.lambda.event.events.PacketEvent;
import kuro.util.rotation.RotationComponent;
import kuro.util.rotation.RotationComponent2;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public abstract class ClientConnectionMixin2 {
   @Inject(require = 0, method = "method_10770(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/class_2596;)V", at = @At("HEAD"))
   private void neopathfinder$packetReceive(ChannelHandlerContext channelHandlerContext, Packet<?> packet, CallbackInfo callbackInfo) {
      if (RotationComponent.flag) {
         EventFlow.REF.apply(new PacketEvent.Receive.Pre(packet));
      }
   }

   @Inject(require = 0, method = "method_10764(Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("HEAD"))
   private void neopathfinder$packetSend(Packet<?> packet, ChannelFutureListener channelFutureListener, boolean bl, CallbackInfo callbackInfo) {
      RotationComponent2.apply(packet);
   }
}
