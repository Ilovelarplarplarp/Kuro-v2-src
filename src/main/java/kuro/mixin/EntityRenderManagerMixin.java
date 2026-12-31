package kuro.mixin;

import kuro.core.track.CharacterModule;
import kuro.module.world.WorldComponent25;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderManager.class)
public class EntityRenderManagerMixin {
   @Inject(method = "method_3950", at = @At("HEAD"), cancellable = true)
   private void kuro$character(Entity entity, Frustum frustum, double d, double e, double f, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
      if (CharacterModule.matches(entity) || WorldComponent25.matches(entity)) {
         callbackInfoReturnable.setReturnValue(false);
      }
   }
}
