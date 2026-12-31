package kuro.mixin;

import kuro.ui.menu.MenuComponent6;
import net.minecraft.client.option.InactivityFpsLimiter;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InactivityFpsLimiter.class)
public class InactivityFpsLimiterMixin {
   @Shadow
   private int field_52732;
   @Shadow
   private long field_52733;

   @Inject(method = "<init>", at = @At("TAIL"))
   private void kuro$startInputClock(CallbackInfo callbackInfo) {
      this.field_52733 = Util.getMeasuringTimeMs();
   }

   @ModifyConstant(method = "method_61937", constant = @Constant(intValue = 60))
   private int kuro$menuFramerate(int i) {
      return MenuComponent6.checkAlt() ? Math.max(i, this.field_52732) : i;
   }
}
