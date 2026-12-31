package kuro.mixin;

import kuro.config.QolConfig;
import kuro.util.text.TextComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerMixin {
   @Unique
   private Vec3d kuro$beforeTeleport;

   @Inject(method = "method_45729", at = @At("HEAD"), cancellable = true)
   private void kuro$interceptChatCommand(String string, CallbackInfo callbackInfo) {
      if (TextComponent.REF.matches(string)) {
         callbackInfo.cancel();
         TextComponent.REF.apply(string);
      }
   }

   @Inject(method = "method_45730", at = @At("HEAD"), cancellable = true)
   private void kuro$interceptSlashCommand(String string, CallbackInfo callbackInfo) {
      if (TextComponent.REF.matches("/" + string)) {
         callbackInfo.cancel();
         TextComponent.REF.apply("/" + string);
      }
   }

   @Inject(method = "method_71927", at = @At("HEAD"), cancellable = true)
   private void kuro$interceptUnattendedCommand(String string, Screen screen, CallbackInfo callbackInfo) {
      if (TextComponent.REF.matches(string)) {
         callbackInfo.cancel();
         TextComponent.REF.apply(string);
      }
   }

   @Inject(method = "method_11157", at = @At("HEAD"))
   private void kuro$beforeMove(PlayerPositionLookS2CPacket playerPositionLookS2CPacket, CallbackInfo callbackInfo) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      this.kuro$beforeTeleport = minecraftClient.isOnThread() && minecraftClient.player != null ? minecraftClient.player.getEntityPos() : null;
   }

   @Inject(method = "method_11157", at = @At("TAIL"))
   private void kuro$afterMove(PlayerPositionLookS2CPacket playerPositionLookS2CPacket, CallbackInfo callbackInfo) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (this.kuro$beforeTeleport != null && minecraftClient.player != null && minecraftClient.isOnThread()) {
         QolConfig.get().apply(minecraftClient.player.getEntityPos().distanceTo(this.kuro$beforeTeleport));
         this.kuro$beforeTeleport = null;
      }
   }

   @Inject(method = "method_11117", at = @At("TAIL"))
   private void kuro$respawn(PlayerRespawnS2CPacket playerRespawnS2CPacket, CallbackInfo callbackInfo) {
      QolConfig.get().updateAlt();
   }
}
