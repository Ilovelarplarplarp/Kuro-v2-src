package kuro.mixin;

import kuro.core.io.IoComponent5;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.render.chunk.ChunkRendererRegion;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractBlockState.class)
public class AbstractBlock_AbstractBlockStateMixin {
   @Inject(method = "method_26210", at = @At("HEAD"), cancellable = true)
   private void kuro$noOcclusionShade(BlockView blockView, BlockPos blockPos, CallbackInfoReturnable<Float> callbackInfoReturnable) {
      if (blockView instanceof ChunkRendererRegion && IoComponent5.checkAlt()) {
         callbackInfoReturnable.setReturnValue(1.0F);
      }
   }
}
