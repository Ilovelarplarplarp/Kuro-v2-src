package kuro.mixin;

import kuro.ui.menu.Connecting;
import kuro.ui.menu.MenuComponent11;
import kuro.ui.menu.MenuComponent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import net.minecraft.resource.ResourceReload;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
public class SplashOverlayMixin {
   @Shadow
   @Final
   private MinecraftClient field_18217;
   @Shadow
   @Final
   private ResourceReload field_17767;
   @Shadow
   @Final
   private boolean field_18219;
   @Shadow
   private long field_17771;
   @Shadow
   private long field_18220;

   @Inject(method = "method_25394", at = @At("HEAD"), cancellable = true)
   private void kuro$banner(DrawContext drawContext, int i, int j, float f, CallbackInfo callbackInfo) {
      if (MenuComponent11.matches(this.field_18219)) {
         MenuComponent11.apply(this.field_17767.getProgress());
         callbackInfo.cancel();
      } else if (this.field_18219 && MenuComponent6.checkAlt()) {
         if (this.field_18220 == -1L) {
            this.field_18220 = Util.getMeasuringTimeMs();
         }

         Connecting.apply(this.field_17767.getProgress());
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_74217", at = @At("TAIL"))
   private void kuro$handOver(CallbackInfo callbackInfo) {
      if (this.field_18219 && MenuComponent6.checkAlt() && this.field_17771 != -1L) {
         Connecting.update();
         this.field_18217.setOverlay(null);
      } else if (MenuComponent11.matches(this.field_18219) && this.field_17771 != -1L) {
         MenuComponent11.updateNext();
         if (MenuComponent11.checkMain()) {
            MenuComponent11.updateAlt();
            this.field_18217.setOverlay(null);
         }
      }
   }
}
