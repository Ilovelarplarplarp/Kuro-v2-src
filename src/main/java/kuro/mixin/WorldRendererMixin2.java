package kuro.mixin;

import kuro.core.io.IoComponent12;
import kuro.core.io.IoComponent5;
import kuro.module.render.RenderComponent9;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.WorldRenderer.BrightnessGetter;
import net.minecraft.client.render.chunk.ChunkRendererRegion;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockRenderView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = WorldRenderer.class, priority = 2000)
public class WorldRendererMixin2 {
   @ModifyVariable(
      method = "method_74752(Lnet/minecraft/class_4184;Lnet/minecraft/class_4604;Z)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private boolean kuro$freecamSpectatorCull(boolean bl) {
      return bl || IoComponent12.check();
   }

   @Inject(method = "method_62208", at = @At("TAIL"), require = 0)
   private void kuro$submitWorldGeometry(
      MatrixStack matrixStack, WorldRenderState worldRenderState, OrderedRenderCommandQueueImpl orderedRenderCommandQueueImpl, CallbackInfo callbackInfo
   ) {
      if (RenderComponent9.check()) {
         try {
            RenderComponent9.apply(
               orderedRenderCommandQueueImpl,
               worldRenderState != null && worldRenderState.cameraRenderState != null ? worldRenderState.cameraRenderState.pos : null
            );
         } catch (Throwable err) {
         }
      }
   }

   @Inject(
      method = "method_23793(Lnet/minecraft/class_761$class_10948;Lnet/minecraft/class_1920;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;)I",
      at = @At("HEAD"),
      cancellable = true
   )
   private static void kuro$xrayFullbright(
      BrightnessGetter brightnessGetter,
      BlockRenderView blockRenderView,
      BlockState blockState,
      BlockPos blockPos,
      CallbackInfoReturnable<Integer> callbackInfoReturnable
   ) {
      if (blockRenderView instanceof ChunkRendererRegion && IoComponent5.checkAlt()) {
         callbackInfoReturnable.setReturnValue(15728880);
      }
   }
}
