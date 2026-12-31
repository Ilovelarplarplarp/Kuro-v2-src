package kuro.mixin;

import kuro.module.render.RenderComponent4;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(targets = "net/minecraft/class_630$class_628")
public class Class_630_class_628Mixin {
   @ModifyArg(
      method = "method_32089(Lnet/minecraft/class_4587$class_4665;Lnet/minecraft/class_4588;III)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4588;method_23919(FFFIFFIIFFF)V"),
      index = 6
   )
   private int kuro$faceNumber(int i) {
      return RenderComponent4.computeInt(i);
   }
}
