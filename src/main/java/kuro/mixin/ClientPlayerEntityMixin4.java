package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kuro.core.io.IoComponent7;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin4 {
   @ModifyExpressionValue(method = "method_76762", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_55755()D"))
   private double kuro$extendReach(double d) {
      return Math.max(IoComponent7.getDouble(), d);
   }

   @Inject(method = "method_76762", at = @At("RETURN"), cancellable = true)
   private void kuro$verticalCheck(float f, Entity entity, CallbackInfoReturnable<HitResult> callbackInfoReturnable) {
      if (IoComponent7.check()) {
         ClientPlayerEntity player = (ClientPlayerEntity)(Object)this;
         if (callbackInfoReturnable.getReturnValue() instanceof EntityHitResult entityHitResult) {
            Entity entity2 = entityHitResult.getEntity();
            boolean flag = player.getCameraPosVec(f).squaredDistanceTo(entityHitResult.getPos()) > player.getEntityInteractionRange() * player.getEntityInteractionRange();
            if (flag && Math.abs(entity2.getY() - player.getY()) > 0.2) {
               callbackInfoReturnable.setReturnValue(BlockHitResult.createMissed(player.getEyePos(), Direction.UP, BlockPos.ORIGIN));
            }
         }
      }
   }
}
