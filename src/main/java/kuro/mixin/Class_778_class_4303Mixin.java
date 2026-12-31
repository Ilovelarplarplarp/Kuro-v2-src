package kuro.mixin;

import kuro.core.io.IoComponent5;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.chunk.ChunkRendererRegion;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net/minecraft/class_778$class_4303")
public class Class_778_class_4303Mixin {
   private static final int FULL_BRIGHT = 15728880;

   @Inject(method = "method_20549", at = @At("HEAD"), cancellable = true)
   private void kuro$xrayLight(
      BlockState blockState, BlockRenderView blockRenderView, BlockPos blockPos, CallbackInfoReturnable<Integer> callbackInfoReturnable
   ) {
      if (blockRenderView instanceof ChunkRendererRegion && IoComponent5.checkAlt()) {
         callbackInfoReturnable.setReturnValue(15728880);
      }
   }
}
