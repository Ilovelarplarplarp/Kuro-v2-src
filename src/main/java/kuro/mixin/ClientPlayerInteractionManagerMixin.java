package kuro.mixin;

import kuro.core.cfg.CfgComponent15;
import kuro.event.KuroEvent5;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerMixin {
   @Inject(method = "method_2918", at = @At("HEAD"), cancellable = true)
   private void kuro$onAttackEntity(PlayerEntity playerEntity, Entity entity, CallbackInfo callbackInfo) {
      if (entity instanceof LivingEntity living) {
         CfgComponent15 cfgComponent15 = KuroEvent5.compute(living);
         if (cfgComponent15.checkSub()) {
            callbackInfo.cancel();
         }
      }
   }
}
