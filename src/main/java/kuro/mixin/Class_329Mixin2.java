package kuro.mixin;

import kuro.ui.menu.MenuComponent20;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(targets = "net/minecraft/class_329")
public class Class_329Mixin2 {
   @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
   private Screen kuro$kuroTitleScreen(Screen screen) {
      return MenuComponent20.computeScreen(screen);
   }
}
