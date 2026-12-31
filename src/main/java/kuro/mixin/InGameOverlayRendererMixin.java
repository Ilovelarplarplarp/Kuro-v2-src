package kuro.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import kuro.module.world.WorldComponent12;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererMixin {
   @ModifyVariable(method = "method_70939", at = @At("HEAD"), argsOnly = true, require = 0)
   private float kuro$speed(float f) {
      return WorldComponent12.computeFloat(f);
   }

   @Inject(method = "method_70939", at = @At("HEAD"), cancellable = true, require = 0)
   private void kuro$begin(CallbackInfo callbackInfo, @Local(argsOnly = true) MatrixStack matrixStack) {
      if (!WorldComponent12.matches(matrixStack)) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_70939", at = @At("RETURN"), require = 0)
   private void kuro$end(CallbackInfo callbackInfo, @Local(argsOnly = true) MatrixStack matrixStack) {
      WorldComponent12.apply(matrixStack);
   }
}
