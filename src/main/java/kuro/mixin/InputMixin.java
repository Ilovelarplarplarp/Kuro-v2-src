package kuro.mixin;

import kuro.core.io.IoComponent11;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Input.class)
public abstract class InputMixin {
   @Inject(method = "method_20622", at = @At("HEAD"), cancellable = true)
   private void kuro$keepSprintWhileCorrecting(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
      if (IoComponent11.checkAlt() && IoComponent11.checkSub()) {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient.player != null && (Object)this == minecraftClient.player.input) {
            callbackInfoReturnable.setReturnValue(true);
         }
      }
   }
}
