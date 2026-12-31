package kuro.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import kuro.core.cfg.CfgComponent10;
import kuro.core.cfg.CfgComponent22;
import kuro.core.perf.PerfComponent4;
import kuro.core.perf.PerfComponent5;
import kuro.event.KuroEvent5;
import kuro.input.InputComponent6;
import kuro.module.mining.AutoMineModule;
import kuro.render.gui.GuiComponent18;
import kuro.render.gui.GuiComponent23;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin3 {
   @Unique
   private ClientWorld kuro$previousLevel;

   @Inject(method = "method_18097(Lnet/minecraft/class_638;Z)V", at = @At("TAIL"))
   private void kuro$onLevelChange(ClientWorld clientWorld, boolean bl, CallbackInfo callbackInfo) {
      if (clientWorld != this.kuro$previousLevel) {
         ClientWorld world2 = this.kuro$previousLevel;
         this.kuro$previousLevel = clientWorld;
         if (world2 != null) {
            GuiComponent23.update();
            KuroEvent5.getNext();
         }

         if (clientWorld != null) {
            KuroEvent5.getAlt();
         }
      }
   }

   @Inject(method = "method_1574", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_310;method_1508()V", shift = Shift.BEFORE), require = 0)
   private void kuro$onHandleKeybindsEarly(CallbackInfo callbackInfo) {
      KuroEvent5.update();
   }

   @WrapMethod(method = "method_1583", require = 0)
   private void kuro$wrapStartUseItem(Operation<Void> operation) {
      MinecraftClient minecraftClient = (MinecraftClient)(Object)this;
      if (minecraftClient.player != null && minecraftClient.world != null && !GuiComponent18.matches(minecraftClient)) {
         CfgComponent22 cfgComponent22 = KuroEvent5.getMain();
         if (!cfgComponent22.checkSub()) {
            boolean flag = InputComponent6.KK.matches(minecraftClient);

            try {
               operation.call(new Object[0]);
            } finally {
               if (flag) {
                  InputComponent6.KK.apply(minecraftClient);
               }
            }
         }
      } else {
         operation.call(new Object[0]);
      }
   }

   @WrapMethod(method = "method_1536", require = 0)
   private boolean kuro$wrapStartAttack(Operation<Boolean> operation) {
      MinecraftClient minecraftClient = (MinecraftClient)(Object)this;
      if (minecraftClient.player != null && minecraftClient.world != null && !GuiComponent18.matches(minecraftClient)) {
         CfgComponent10 cfgComponent10 = KuroEvent5.getCore();
         if (cfgComponent10.checkSub()) {
            return false;
         }

         boolean flag = InputComponent6.KK.matches(minecraftClient);

         try {
            return (Boolean)operation.call(new Object[0]);
         } finally {
            if (flag) {
               InputComponent6.KK.apply(minecraftClient);
            }
         }
      } else {
         return (Boolean)operation.call(new Object[0]);
      }
   }

   @ModifyVariable(method = "method_1590", at = @At("HEAD"), argsOnly = true, require = 0)
   private boolean kuro$anchorHunterAttack(boolean bl) {
      return bl || PerfComponent4.check() || PerfComponent5.checkNext();
   }

   @WrapMethod(method = "method_1590", require = 0)
   private void kuro$wrapContinueAttack(boolean bl, Operation<Void> operation) {
      if (!AutoMineModule.checkAlt()) {
         MinecraftClient minecraftClient = (MinecraftClient)(Object)this;
         if (bl && minecraftClient.player != null && minecraftClient.world != null && !GuiComponent18.matches(minecraftClient)) {
            boolean flag = InputComponent6.KK.matches(minecraftClient);

            try {
               operation.call(new Object[]{bl});
            } finally {
               if (flag) {
                  InputComponent6.KK.apply(minecraftClient);
               }
            }
         } else {
            operation.call(new Object[]{bl});
         }
      }
   }
}
