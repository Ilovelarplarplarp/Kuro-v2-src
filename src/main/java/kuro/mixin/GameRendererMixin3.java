package kuro.mixin;

import kuro.module.world.WorldComponent12;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin3 {
   @Inject(method = "method_3189(Lnet/minecraft/class_1799;)V", at = @At("HEAD"), require = 0)
   private void kuro$totemPop(ItemStack itemStack, CallbackInfo callbackInfo) {
      WorldComponent12.apply(itemStack);
   }
}
