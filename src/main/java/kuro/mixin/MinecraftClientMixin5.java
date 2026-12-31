package kuro.mixin;

import kuro.ui.menu.MenuComponent2;
import kuro.ui.menu.MenuComponent20;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin5 {
   @Inject(method = "method_1523", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_276;method_1237()V", shift = Shift.AFTER))
   private void kuro$brandLayer(boolean bl, CallbackInfo callbackInfo) {
      MenuComponent2.update();
   }

   @ModifyVariable(method = "method_1507", at = @At("HEAD"), argsOnly = true)
   private Screen kuro$kuroTitleScreen(Screen screen) {
      return MenuComponent20.computeScreen(screen);
   }
}
