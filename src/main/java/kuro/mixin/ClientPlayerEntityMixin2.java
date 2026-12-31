package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kuro.core.cfg.CfgComponent16;
import kuro.core.cfg.CfgComponent8;
import kuro.core.io.IoComponent11;
import kuro.core.perf.PerfComponent4;
import kuro.core.util.NoFallModule;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent5;
import kuro.input.InputComponent10;
import kuro.input.InputComponent11;
import kuro.input.InputComponent12;
import kuro.input.InputComponent6;
import kuro.module.registry.RegistryComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public class ClientPlayerEntityMixin2 {
   @Inject(method = "method_76762", at = @At("HEAD"), cancellable = true)
   private void kuro$silentMouseOver(float f, Entity entity, CallbackInfoReturnable<HitResult> callbackInfoReturnable) {
      if (!InputComponent10.check()) {
         if (entity == (Object)this) {
            float[] fValArr = InputComponent6.get();
            if (fValArr != null) {
               ClientPlayerEntity player2 = (ClientPlayerEntity)(Object)this;
               float fVal = player2.getYaw();
               float fVal2 = player2.getPitch();
               float fVal3 = player2.lastYaw;
               float fVal4 = player2.lastPitch;
               float fVal5 = player2.headYaw;
               float fVal6 = Math.clamp(fValArr[1], -90.0F, 90.0F);
               player2.setYaw(fValArr[0]);
               player2.headYaw = fValArr[0];
               player2.setPitch(fVal6);
               player2.lastYaw = fValArr[0];
               player2.lastPitch = fVal6;
               InputComponent10.apply(true);

               try {
                  callbackInfoReturnable.setReturnValue(player2.getCrosshairTarget(f, entity));
               } finally {
                  InputComponent10.apply(false);
                  player2.setYaw(fVal);
                  player2.headYaw = fVal5;
                  player2.setPitch(fVal2);
                  player2.lastYaw = fVal3;
                  player2.lastPitch = fVal4;
               }
            }
         }
      }
   }

   @Inject(method = "method_3136", at = @At("RETURN"))
   private void onSendPositionPost(CallbackInfo callbackInfo) {
      ClientPlayerEntity player2 = (ClientPlayerEntity)(Object)this;
      InputComponent6.KK.apply(player2);
      if (InputComponent12.check()) {
         InputComponent11.apply(player2, InputComponent12.getFloat());
         player2.headYaw = InputComponent12.getFloat();
         player2.bodyYaw = InputComponent11.getFloat();
      } else if (InputComponent11.checkAlt()) {
         InputComponent11.apply(player2, InputComponent11.getFloatAux());
         player2.headYaw = InputComponent11.getFloatEx();
         player2.bodyYaw = InputComponent11.getFloat();
      }

      InputComponent11.updateExtra();
      KuroEvent5.computeAlt(player2);
   }

   @ModifyExpressionValue(method = "method_3136", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_24828()Z"))
   private boolean kuro$fallDamageGroundState(boolean bl) {
      if (bl) {
         return true;
      }

      NoFallModule noFallModule = RegistryComponent.REF.compute(NoFallModule.class);
      return noFallModule != null && noFallModule.matches((ClientPlayerEntity)(Object)this);
   }

   @ModifyExpressionValue(
      method = {"method_3136", "method_5773"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_36454()F"),
      require = 0
   )
   private float hookSilentRotationYaw(float f) {
      if (InputComponent12.check()) {
         return InputComponent12.getFloat();
      } else {
         return InputComponent11.checkAlt() ? InputComponent11.getFloatAux() : f;
      }
   }

   @ModifyExpressionValue(
      method = {"method_3136", "method_5773"},
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_36455()F"),
      require = 0
   )
   private float hookSilentRotationPitch(float f) {
      if (InputComponent12.check()) {
         return InputComponent12.getFloatAlt();
      } else {
         return InputComponent11.checkAlt() ? InputComponent11.getFloatSub() : f;
      }
   }

   @Inject(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_744;method_3129()V", shift = Shift.AFTER))
   private void onInputTick(CallbackInfo callbackInfo) {
      KuroEvent2.REF.computeEvent(new CfgComponent8());
   }

   @ModifyExpressionValue(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_10185;comp_3165()Z"), require = 0)
   private boolean kuro$anchorHunterSprint(boolean bl) {
      return bl || PerfComponent4.checkAlt();
   }

   @Inject(method = "method_66282", at = @At("TAIL"), require = 0)
   private void respectB2$pinHandRotation(CallbackInfo callbackInfo) {
      IoComponent11.applySub((ClientPlayerEntity)(Object)this);
   }

   @Inject(method = "method_6007", at = @At("RETURN"))
   private void onAiStepReturn(CallbackInfo callbackInfo) {
      IoComponent11.applyAlt((ClientPlayerEntity)(Object)this);
   }

   @Inject(method = "method_6007", at = @At("HEAD"), cancellable = true)
   private void onAiStepPre(CallbackInfo callbackInfo) {
      ClientPlayerEntity player2 = (ClientPlayerEntity)(Object)this;
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.interactionManager != null && minecraftClient.world != null && minecraftClient.player == player2) {
         InputComponent6.KK.applyAlt(player2);
         InputComponent11.updateSub();
         InputComponent11.applyAlt(player2.getYaw(), player2.getPitch());
         if (!InputComponent12.check()) {
            InputComponent12.applyAlt(player2.getYaw(), Math.clamp(player2.getPitch(), -90.0F, 90.0F));
         }

         CfgComponent16 cfgComponent16 = KuroEvent5.compute(player2);
         if (minecraftClient.interactionManager == null || minecraftClient.world == null || minecraftClient.player != player2) {
            callbackInfo.cancel();
         } else if (cfgComponent16 != null) {
            if (!InputComponent12.check() && (cfgComponent16.getFloat() != InputComponent11.getFloatMain() || cfgComponent16.getFloatAlt() != InputComponent11.getFloatExtra())) {
               InputComponent11.apply(cfgComponent16.getFloat(), cfgComponent16.getFloatAlt(), 10.0F);
            }

            if (InputComponent11.checkAlt() && player2.input != null) {
               float fVal = (player2.input.playerInput.forward() ? 1.0F : 0.0F) - (player2.input.playerInput.backward() ? 1.0F : 0.0F);
               float fVal2 = (player2.input.playerInput.left() ? 1.0F : 0.0F) - (player2.input.playerInput.right() ? 1.0F : 0.0F);
               if (fVal != 0.0F || fVal2 != 0.0F) {
                  double dVal = Math.atan2(-fVal2, fVal);
                  float fVal3 = (float)Math.toDegrees(dVal);
                  if (Math.abs(fVal3) > 35.0F && player2.isSprinting() && !IoComponent11.checkExtra()) {
                     player2.setSprinting(false);
                  }
               }
            }

            IoComponent11.apply(player2);
         }
      } else {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_5773", at = @At("RETURN"))
   private void onPlayerTickReturn(CallbackInfo callbackInfo) {
      ClientPlayerEntity player2 = (ClientPlayerEntity)(Object)this;
      if (InputComponent12.check()) {
         player2.headYaw = InputComponent12.getFloat();
         player2.bodyYaw = InputComponent11.getFloat();
      } else if (InputComponent11.checkNext()) {
         player2.headYaw = InputComponent11.getFloatEx();
         player2.bodyYaw = InputComponent11.getFloat();
      } else {
         InputComponent11.updateAlt();
      }

      InputComponent6.KK.applyMain(player2);
   }
}
