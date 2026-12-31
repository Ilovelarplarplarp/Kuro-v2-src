package kuro.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import kuro.core.io.IoComponent5;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.FluidRenderer;
import net.minecraft.client.render.chunk.ChunkRendererRegion;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FluidRenderer.class)
public class FluidRendererMixin {
   @Inject(method = "method_3347", at = @At("HEAD"), cancellable = true)
   private void kuro$hideFluid(
      BlockRenderView blockRenderView,
      BlockPos blockPos,
      VertexConsumer vertexConsumer,
      BlockState blockState,
      FluidState fluidState,
      CallbackInfo callbackInfo
   ) {
      if (blockRenderView instanceof ChunkRendererRegion) {
         if (IoComponent5.check()) {
            IoComponent5.apply(false);
         }

         if (IoComponent5.matches(fluidState)) {
            callbackInfo.cancel();
         }
      }
   }

   @WrapOperation(
      method = "method_3347",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_775;method_3344(Lnet/minecraft/class_2350;FLnet/minecraft/class_2680;)Z")
   )
   private boolean kuro$fluidOcclusion(
      Direction direction, float f, BlockState blockState, Operation<Boolean> operation, @Local(argsOnly = true) BlockRenderView blockRenderView
   ) {
      return blockRenderView instanceof ChunkRendererRegion && IoComponent5.matches(blockState)
         ? false
         : (Boolean)operation.call(new Object[]{direction, f, blockState});
   }

   @Inject(method = "method_3343", at = @At("HEAD"), cancellable = true)
   private void kuro$fluidLight(BlockRenderView blockRenderView, BlockPos blockPos, CallbackInfoReturnable<Integer> callbackInfoReturnable) {
      if (blockRenderView instanceof ChunkRendererRegion && IoComponent5.checkAlt()) {
         callbackInfoReturnable.setReturnValue(15728880);
      }
   }
}
