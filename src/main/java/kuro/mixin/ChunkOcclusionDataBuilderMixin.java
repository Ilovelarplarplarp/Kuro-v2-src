package kuro.mixin;

import kuro.core.io.IoComponent5;
import net.minecraft.client.render.chunk.ChunkOcclusionDataBuilder;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkOcclusionDataBuilder.class)
public class ChunkOcclusionDataBuilderMixin {
   @Inject(method = "method_3682", at = @At("HEAD"), cancellable = true)
   private void kuro$keepSectionsOpen(BlockPos blockPos, CallbackInfo callbackInfo) {
      if (IoComponent5.check()) {
         callbackInfo.cancel();
      }
   }
}
