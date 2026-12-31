package kuro.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.VertexSorter;
import kuro.core.io.IoComponent5;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.chunk.BlockBufferAllocatorStorage;
import net.minecraft.client.render.chunk.ChunkRendererRegion;
import net.minecraft.client.render.chunk.SectionBuilder;
import net.minecraft.client.render.chunk.SectionBuilder.RenderData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(SectionBuilder.class)
public class SectionBuilderMixin {
   @WrapMethod(method = "method_60904")
   private RenderData kuro$compileSection(
      ChunkSectionPos chunkSectionPos,
      ChunkRendererRegion chunkRendererRegion,
      VertexSorter vertexSorter,
      BlockBufferAllocatorStorage blockBufferAllocatorStorage,
      Operation<RenderData> operation
   ) {
      IoComponent5.Contract contract = IoComponent5.getAlt();

      try {
         return (RenderData)operation.call(new Object[]{chunkSectionPos, chunkRendererRegion, vertexSorter, blockBufferAllocatorStorage});
      } finally {
         IoComponent5.applyAlt(contract);
      }
   }

   @WrapOperation(method = "method_60904", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2680;method_26217()Lnet/minecraft/class_2464;"))
   private BlockRenderType kuro$filterModels(
      BlockState blockState,
      Operation<BlockRenderType> operation,
      @Local(argsOnly = true) ChunkRendererRegion chunkRendererRegion,
      @Local(ordinal = 2) BlockPos blockPos
   ) {
      if (!IoComponent5.check()) {
         return (BlockRenderType)operation.call(new Object[]{blockState});
      }

      IoComponent5.apply(IoComponent5.matches(chunkRendererRegion, blockPos, blockState));
      return IoComponent5.matchesNext(chunkRendererRegion, blockPos, blockState)
         ? BlockRenderType.INVISIBLE
         : (BlockRenderType)operation.call(new Object[]{blockState});
   }

   @WrapOperation(
      method = "method_60904",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_853;method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;")
   )
   private BlockEntity kuro$filterBlockEntities(ChunkRendererRegion chunkRendererRegion, BlockPos blockPos, Operation<BlockEntity> operation) {
      return IoComponent5.check() && IoComponent5.matchesAlt(chunkRendererRegion, blockPos, chunkRendererRegion.getBlockState(blockPos))
         ? null
         : (BlockEntity)operation.call(new Object[]{chunkRendererRegion, blockPos});
   }

   @ModifyVariable(method = "method_60903", at = @At("HEAD"), argsOnly = true)
   private BlockRenderLayer kuro$ghostLayer(BlockRenderLayer blockRenderLayer) {
      return IoComponent5.checkNext() ? BlockRenderLayer.TRANSLUCENT : blockRenderLayer;
   }
}
