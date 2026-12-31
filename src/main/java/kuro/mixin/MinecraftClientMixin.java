package kuro.mixin;

import kuro.module.render.RenderComponent12;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
   @Shadow
   private int field_1735;

   @Inject(method = "method_1523", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_276;method_1237()V", shift = Shift.AFTER), require = 0)
   private void kuro$renderOverlayPostBlit(boolean bl, CallbackInfo callbackInfo) {
      RenderComponent12.apply((MinecraftClient)(Object)this, this.field_1735, 1);
   }
}
