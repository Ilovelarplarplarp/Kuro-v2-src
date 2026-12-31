package kuro.mixin;

import kuro.module.render.RenderComponent4;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Model.class)
public class ModelMixin {
   @Inject(method = "method_62100(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V", at = @At("HEAD"))
   private void kuro$countFaces(MatrixStack matrixStack, VertexConsumer vertexConsumer, int i, int j, int k, CallbackInfo callbackInfo) {
      RenderComponent4.apply(j);
   }
}
