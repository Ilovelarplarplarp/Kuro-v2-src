package kuro.mixin;

import kuro.ui.menu.MenuComponent19;
import kuro.ui.menu.MenuComponent6;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.world.WorldListWidget.WorldEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldEntry.class)
public abstract class WorldListWidget_WorldEntryMixin2 {
   @Inject(method = "method_25343", at = @At("TAIL"))
   private void kuro$star(DrawContext drawContext, int i, int j, boolean bl, float f, CallbackInfo callbackInfo) {
      WorldEntry worldEntry = (WorldEntry)(Object)this;
      MenuComponent19.apply(drawContext, worldEntry.getContentX(), worldEntry.getContentY(), MenuComponent6.matches("favouriteWorlds", worldEntry.getLevel().getName()), bl);
   }

   @Inject(method = "method_25402", at = @At("HEAD"), cancellable = true)
   private void kuro$toggle(Click click, boolean bl, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
      WorldEntry worldEntry = (WorldEntry)(Object)this;
      if (MenuComponent19.matches(click.x(), click.y(), worldEntry.getContentX(), worldEntry.getContentY())) {
         MenuComponent6.apply("favouriteWorlds", worldEntry.getLevel().getName());
         callbackInfoReturnable.setReturnValue(true);
      }
   }
}
