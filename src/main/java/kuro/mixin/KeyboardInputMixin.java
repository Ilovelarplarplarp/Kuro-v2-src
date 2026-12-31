package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kuro.core.io.IoComponent11;
import kuro.core.pool.Scaffold;
import kuro.event.KuroEvent5;
import kuro.render.gui.GuiComponent18;
import kuro.ui.menu.MenuScreen;
import kuro.ui.screen.ScreenScreen2;
import kuro.ui.screen.ScreenScreen3;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends Input {
   @ModifyExpressionValue(method = "method_3129", at = @At(value = "NEW", target = "(ZZZZZZZ)Lnet/minecraft/class_10185;"))
   private PlayerInput kuro$modifyMovementInput(PlayerInput playerInput) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.player != null && minecraftClient.player.input == this) {
         Screen screen2 = GuiComponent18.computeScreen(minecraftClient);
         if (screen2 instanceof MenuScreen || screen2 instanceof ScreenScreen3 || screen2 instanceof ScreenScreen2) {
            return PlayerInput.DEFAULT;
         }
      }

      PlayerInput playerInput2 = IoComponent11.computePlayerInput(playerInput);
      return KuroEvent5.computePlayerInput(playerInput2);
   }

   @Inject(method = "method_3129", at = @At("TAIL"))
   private void kuro$scaffoldInputHooks(CallbackInfo callbackInfo) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      Input input2 = this;
      if (minecraftClient.player != null && minecraftClient.player.input == input2) {
         Scaffold.applyAlt(input2);
         Scaffold.applySub(input2);
         Scaffold.applyMain(input2);
      }
   }
}
