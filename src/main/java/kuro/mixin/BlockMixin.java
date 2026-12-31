package kuro.mixin;

import kuro.core.io.IoComponent5;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public class BlockMixin {
   @Inject(method = "method_9607(Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z", at = @At("HEAD"), cancellable = true)
   private static void kuro$xrayFace(BlockState blockState, BlockState blockState2, Direction direction, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
      Boolean flagObj = IoComponent5.computeBoolean(blockState, blockState2);
      if (flagObj != null) {
         callbackInfoReturnable.setReturnValue(flagObj);
      }
   }
}
