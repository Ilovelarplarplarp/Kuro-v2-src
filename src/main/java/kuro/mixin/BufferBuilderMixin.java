package kuro.mixin;

import kuro.core.io.IoComponent5;
import net.minecraft.client.render.BufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(BufferBuilder.class)
public class BufferBuilderMixin {
   @ModifyVariable(method = "method_60797", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private static int kuro$ghostColor(int i) {
      return IoComponent5.checkNext() ? IoComponent5.computeIntAlt(i) : i;
   }

   @ModifyVariable(method = "method_1336(IIII)Lnet/minecraft/class_4588;", at = @At("HEAD"), argsOnly = true, ordinal = 3)
   private int kuro$ghostAlpha(int i) {
      return IoComponent5.checkNext() ? IoComponent5.computeInt(i) : i;
   }
}
