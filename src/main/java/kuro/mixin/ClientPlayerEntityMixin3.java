package kuro.mixin;

import kuro.neo.lambda.event.EventFlow;
import kuro.neo.lambda.event.events.MovementEvent;
import kuro.neo.lambda.event.events.TickEvent;
import kuro.neo.lambda.interaction.managers.rotating.RotationManager;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin3 {
   @Inject(require = 0, method = "method_6007", at = @At("HEAD"))
   private void neopathfinder$beginSilentRotation(CallbackInfo callbackInfo) {
      RotationManager.update_11();
   }

   @Inject(require = 0, method = "method_6007", at = @At("RETURN"))
   private void neopathfinder$endSilentRotation(CallbackInfo callbackInfo) {
      RotationManager.updateExt();
   }

   @Redirect(require = 0, method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_744;method_3129()V"))
   private void neopathfinder$wrapInputTick(Input input) {
      EventFlow.REF.apply(TickEvent.Input.Pre.REF);
      input.tick();
      EventFlow.REF.apply(new MovementEvent.InputUpdate(input));
      RotationManager.updateCore();
      EventFlow.REF.apply(TickEvent.Input.Post.REF);
   }
}
