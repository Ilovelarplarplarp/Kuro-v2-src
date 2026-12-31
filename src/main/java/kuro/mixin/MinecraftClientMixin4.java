package kuro.mixin;

import kuro.render.gui.GuiComponent18;
import kuro.ui.menu.Connecting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin4 {
   @Inject(method = "method_73360", at = @At("HEAD"), cancellable = true)
   private void kuro$animateLeave(Text text, CallbackInfo callbackInfo) {
      MinecraftClient minecraftClient = (MinecraftClient)(Object)this;
      if (GuiComponent18.computeScreen(minecraftClient) != null) {
         if (Connecting.matches("Leaving world", () -> minecraftClient.disconnect(text))) {
            callbackInfo.cancel();
         }
      }
   }
}
