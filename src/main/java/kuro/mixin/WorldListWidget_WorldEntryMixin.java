package kuro.mixin;

import kuro.ui.menu.Connecting;
import net.minecraft.client.gui.screen.world.WorldListWidget.WorldEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldEntry.class)
public class WorldListWidget_WorldEntryMixin {
   @Inject(method = "method_20164", at = @At("HEAD"), cancellable = true)
   private void kuro$animateJoin(CallbackInfo callbackInfo) {
      WorldEntry worldEntry = (WorldEntry)(Object)this;
      if (Connecting.matches("Loading world", worldEntry::play)) {
         callbackInfo.cancel();
      }
   }
}
