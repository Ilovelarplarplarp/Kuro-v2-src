package kuro.mixin;

import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import java.util.Set;
import kuro.core.cfg.CfgComponent2;
import kuro.event.KuroEvent5;
import kuro.input.InputComponent17;
import kuro.input.InputComponent6;
import kuro.render.gui.GuiComponent19;
import net.minecraft.entity.EntityPosition;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRotationS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public class ClientConnectionMixin {
   @Unique
   private static float kuro$lastSentYaw = Float.NaN;
   @Unique
   private static float kuro$lastSentPitch = Float.NaN;

   @Inject(method = "method_10770", at = @At("HEAD"), cancellable = true)
   private void onPacketRecv(ChannelHandlerContext channelHandlerContext, Packet<?> packet, CallbackInfo callbackInfo) {
      kuro$trackForcedRotation(packet);
      CfgComponent2 cfgComponent2 = KuroEvent5.computeAlt(packet);
      if (cfgComponent2.checkSub()) {
         callbackInfo.cancel();
      }
   }

   @Unique
   private static void kuro$trackForcedRotation(Packet<?> packet) {
      try {
         if (packet instanceof PlayerPositionLookS2CPacket || packet instanceof PlayerRotationS2CPacket) {
            GuiComponent19.update();
         }

         if (packet instanceof PlayerPositionLookS2CPacket playerPositionLookS2CPacket) {
            EntityPosition entityPosition = playerPositionLookS2CPacket.change();
            Set set = playerPositionLookS2CPacket.relatives();
            float fVal = entityPosition.yaw() + (set != null && set.contains(PositionFlag.Y_ROT) && !Float.isNaN(kuro$lastSentYaw) ? kuro$lastSentYaw : 0.0F);
            float fVal2 = Math.clamp(
               entityPosition.pitch() + (set != null && set.contains(PositionFlag.X_ROT) && !Float.isNaN(kuro$lastSentPitch) ? kuro$lastSentPitch : 0.0F),
               -90.0F,
               90.0F
            );
            kuro$lastSentYaw = fVal;
            kuro$lastSentPitch = fVal2;
            InputComponent17.apply(fVal, fVal2, false);
         } else if (packet instanceof PlayerRotationS2CPacket playerRotationS2CPacket) {
            float fVal3 = playerRotationS2CPacket.yaw() + (playerRotationS2CPacket.relativeYaw() && !Float.isNaN(kuro$lastSentYaw) ? kuro$lastSentYaw : 0.0F);
            float fVal4 = Math.clamp(playerRotationS2CPacket.pitch() + (playerRotationS2CPacket.relativePitch() && !Float.isNaN(kuro$lastSentPitch) ? kuro$lastSentPitch : 0.0F), -90.0F, 90.0F);
            kuro$lastSentYaw = fVal3;
            kuro$lastSentPitch = fVal4;
            InputComponent17.apply(fVal3, fVal4, false);
         }
      } catch (LinkageError linkageError) {
      }
   }

   @Inject(method = "method_52906(Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("HEAD"), cancellable = true)
   private void onPacketSend(Packet<?> packet, ChannelFutureListener channelFutureListener, boolean bl, CallbackInfo callbackInfo) {
      CfgComponent2 cfgComponent2 = KuroEvent5.compute(packet);
      if (cfgComponent2.checkSub()) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_52906(Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;Z)V", at = @At("TAIL"))
   private void kuro$trackSentRotation(Packet<?> packet, ChannelFutureListener channelFutureListener, boolean bl, CallbackInfo callbackInfo) {
      try {
         if (packet instanceof PlayerMoveC2SPacket playerMoveC2SPacket && playerMoveC2SPacket.changesLook()) {
            float fVal = playerMoveC2SPacket.getYaw(0.0F);
            float fVal2 = Math.clamp(playerMoveC2SPacket.getPitch(0.0F), -90.0F, 90.0F);
            kuro$lastSentYaw = fVal;
            kuro$lastSentPitch = fVal2;
            boolean flag = InputComponent6.get() != null;
            InputComponent17.apply(fVal, fVal2, flag);
         }
      } catch (LinkageError linkageError) {
      }

      try {
         GuiComponent19.apply(packet);
      } catch (Throwable err) {
      }
   }
}
