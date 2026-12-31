package kuro.mixin;

import kuro.module.world.WorldComponent28;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelLoadingScreen.class)
public class LevelLoadingScreenMixin {
   @Inject(method = "method_25393", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$fastLoad(CallbackInfo callbackInfo) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (WorldComponent28.checkExtra() && minecraftClient.player != null && minecraftClient.world != null) {
         ((Screen)(Object)this).close();
         callbackInfo.cancel();
      }
   }
}
