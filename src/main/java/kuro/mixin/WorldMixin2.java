package kuro.mixin;

import kuro.neo.lambda.event.EventFlow;
import kuro.neo.lambda.event.events.WorldEvent;
import kuro.util.rotation.RotationComponent;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(World.class)
public abstract class WorldMixin2 {
   @Inject(require = 0, method = "method_66016", at = @At("TAIL"))
   private void neopathfinder$blockChanged(BlockPos blockPos, BlockState blockState, BlockState blockState2, CallbackInfo callbackInfo) {
      if (RotationComponent.AS) {
         if (blockState != blockState2) {
            EventFlow.REF.apply(new WorldEvent.BlockUpdate.Client((World)(Object)this, blockPos, blockState, blockState2));
         }
      }
   }
}
