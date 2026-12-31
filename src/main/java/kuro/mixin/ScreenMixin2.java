package kuro.mixin;

import kuro.module.world.WorldComponent28;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenMixin2 {
   @Inject(method = "method_25420", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$noTint(CallbackInfo callbackInfo) {
      if (WorldComponent28.checkNext() && MinecraftClient.getInstance().world != null && !this.getClass().getName().startsWith("kuro.")) {
         callbackInfo.cancel();
      }
   }
}
