package kuro.mixin;

import com.llamalad7.mixinextras.injector.WrapWithCondition;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import kuro.ui.menu.MenuComponent5;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TextFieldWidget.class)
public class TextFieldWidgetMixin {
   @WrapWithCondition(
      method = "method_48579",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_52706(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_2960;IIII)V")
   )
   private boolean kuro$menuFieldSprite(DrawContext drawContext, RenderPipeline renderPipeline, Identifier identifier, int i, int j, int k, int l) {
      return !MenuComponent5.matches(this);
   }
}
