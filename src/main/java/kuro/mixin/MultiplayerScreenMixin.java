package kuro.mixin;

import kuro.ui.menu.Connecting;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiplayerScreen.class)
public class MultiplayerScreenMixin {
   @Inject(method = "method_2548", at = @At("HEAD"), cancellable = true)
   private void kuro$animateJoin(ServerInfo serverInfo, CallbackInfo callbackInfo) {
      MultiplayerScreen multiplayerScreen = (MultiplayerScreen)(Object)this;
      if (Connecting.matches("Connecting", () -> multiplayerScreen.connect(serverInfo))) {
         callbackInfo.cancel();
      }
   }
}
