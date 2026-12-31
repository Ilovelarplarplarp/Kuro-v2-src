package kuro.mixin;

import kuro.config.QolConfig;
import kuro.core.id.IdComponent3;
import kuro.event.KuroEvent5;
import kuro.render.gl.GlComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.ui.menu.MenuScreen;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public class KeyboardMixin {
   @Unique
   private boolean kuro$replaying;

   @Shadow
   private void method_1466(long l, int i, KeyInput keyInput) {
   }

   @Inject(method = "method_1466", at = @At("HEAD"), cancellable = true)
   private void onKey(long l, int i, KeyInput keyInput, CallbackInfo callbackInfo) {
      if (!this.kuro$replaying) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (i == 1 && minecraftClient.options.screenshotKey.matchesKey(keyInput) && QolConfig.get().matches(() -> {
            this.kuro$replaying = true;

            try {
               this.method_1466(l, i, keyInput);
            } finally {
               this.kuro$replaying = false;
            }
         })) {
            callbackInfo.cancel();
         } else {
            if (GlComponent3.computeIntNext(keyInput.key()) != -1) {
               KuroEvent5.compute(GlComponent3.computeIntNext(keyInput.key()), i);
            }

            if (i == 2) {
               int num = GlComponent3.computeIntNext(keyInput.key());
               Screen screen2 = GuiComponent18.computeScreen(minecraftClient);
               if (num == IdComponent3.getInt() || screen2 instanceof MenuScreen menuScreen && menuScreen.matchesAlt(num)) {
                  callbackInfo.cancel();
               }
            }
         }
      }
   }
}
