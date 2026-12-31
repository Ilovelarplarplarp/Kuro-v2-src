package kuro.mixin;

import kuro.module.registry.RegistryComponent;
import kuro.ui.model.TargetModule;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.screen.ScreenComponent27;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemCooldownManager.class)
public class ItemCooldownManagerMixin {
   @Inject(method = "method_7903", at = @At("HEAD"))
   private void kuro$cooldownTick(CallbackInfo callbackInfo) {
      ScreenComponent27.apply((ItemCooldownManager)(Object)this);
   }

   @Inject(method = "method_7906(Lnet/minecraft/class_2960;I)V", at = @At("TAIL"))
   private void kuro$cooldownAdd(Identifier identifier, int i, CallbackInfo callbackInfo) {
      ScreenComponent27.apply((ItemCooldownManager)(Object)this, identifier, i);
   }

   @Inject(method = "method_7900", at = @At("TAIL"))
   private void kuro$cooldownRemove(Identifier identifier, CallbackInfo callbackInfo) {
      ScreenComponent27.apply((ItemCooldownManager)(Object)this, identifier);
   }

   @Inject(method = "method_7901", at = @At("TAIL"))
   private void kuro$cooldownNotification(Identifier identifier, CallbackInfo callbackInfo) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.player != null && minecraftClient.player.getItemCooldownManager() == (Object)this) {
         TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
         if (targetModule != null && targetModule.check_36() && targetModule.ref_8.getBoolean()) {
            NotifyComponent.applyExtra("Cooldown expired", identifier.getPath().replace('_', ' '));
         }
      }
   }
}
