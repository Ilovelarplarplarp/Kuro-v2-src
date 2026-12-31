package kuro.mixin;

import kuro.core.io.IoComponent8;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TextRenderer.class)
public class TextRendererMixin {
   @ModifyVariable(
      method = "method_71795(Lnet/minecraft/class_5481;FFIZZI)Lnet/minecraft/class_327$class_11465;",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private OrderedText kuro$protectNameSequence(OrderedText orderedText) {
      return IoComponent8.computeOrderedText(orderedText);
   }

   @ModifyVariable(method = "method_71796(Ljava/lang/String;FFIZI)Lnet/minecraft/class_327$class_11465;", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private String kuro$protectNameString(String string) {
      return IoComponent8.formatText(string);
   }
}
