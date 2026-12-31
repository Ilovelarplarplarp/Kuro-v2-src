package kuro.mixin;

import kuro.module.render.RenderComponent4;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public class ClientWorldMixin {
   @Inject(method = "method_2945(ILnet/minecraft/class_1297$class_5529;)V", at = @At("HEAD"), cancellable = true)
   private void kuro$holdBody(int i, RemovalReason removalReason, CallbackInfo callbackInfo) {
      if (RenderComponent4.matches(i, removalReason)) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_53875(Lnet/minecraft/class_1297;)V", at = @At("HEAD"))
   private void kuro$replaceBody(Entity entity, CallbackInfo callbackInfo) {
      RenderComponent4.apply((ClientWorld)(Object)this, entity.getId());
   }
}
