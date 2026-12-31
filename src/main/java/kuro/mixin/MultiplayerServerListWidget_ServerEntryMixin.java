package kuro.mixin;

import kuro.ui.menu.MenuComponent19;
import kuro.ui.menu.MenuComponent6;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget.ServerEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerEntry.class)
public abstract class MultiplayerServerListWidget_ServerEntryMixin {
   @Inject(method = "method_25343", at = @At("TAIL"))
   private void kuro$star(DrawContext drawContext, int i, int j, boolean bl, float f, CallbackInfo callbackInfo) {
      ServerEntry serverEntry = (ServerEntry)(Object)this;
      MenuComponent19.apply(drawContext, serverEntry.getContentX(), serverEntry.getContentY(), MenuComponent6.matches("favouriteServers", serverEntry.getServer().address), bl);
   }

   @Inject(method = "method_25402", at = @At("HEAD"), cancellable = true)
   private void kuro$toggle(Click click, boolean bl, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
      ServerEntry serverEntry = (ServerEntry)(Object)this;
      if (MenuComponent19.matches(click.x(), click.y(), serverEntry.getContentX(), serverEntry.getContentY())) {
         MenuComponent6.apply("favouriteServers", serverEntry.getServer().address);
         callbackInfoReturnable.setReturnValue(true);
      }
   }
}
