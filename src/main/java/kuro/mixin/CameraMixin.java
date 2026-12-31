package kuro.mixin;

import kuro.core.io.IoComponent12;
import kuro.core.io.IoComponent2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
   @Shadow
   protected abstract void method_19325(float f, float g);

   @Shadow
   protected abstract void method_19327(double d, double e, double f);

   @Inject(method = "method_19321", at = @At("HEAD"))
   private void kuro$beginCameraFrame(CallbackInfo callbackInfo) {
      IoComponent12.update();
   }

   @Inject(method = "method_19321", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19318(F)F"))
   private void kuro$applyOrbitRotation(CallbackInfo callbackInfo) {
      if (IoComponent12.checkMain() && !IoComponent12.check()) {
         float fVal = IoComponent12.getFloat();
         float fVal2 = IoComponent12.getFloatAlt();
         if (Float.isFinite(fVal) && Float.isFinite(fVal2)) {
            boolean flag = MinecraftClient.getInstance().options.getPerspective().isFrontView();
            this.method_19325(flag ? fVal + 180.0F : fVal, flag ? -fVal2 : fVal2);
         }
      }
   }

   @Inject(method = "method_19321", at = @At("TAIL"))
   private void kuro$applyFreeCamera(CallbackInfo callbackInfo) {
      if (IoComponent12.check()) {
         float fVal = IoComponent12.getFloat();
         float fVal2 = IoComponent12.getFloatAlt();
         if (Float.isFinite(fVal) && Float.isFinite(fVal2)) {
            this.method_19325(fVal, fVal2);
         }

         double dVal = IoComponent12.getDouble();
         double dVal2 = IoComponent12.getDoubleNext();
         double dVal3 = IoComponent12.getDoubleAlt();
         if (Double.isFinite(dVal) && Double.isFinite(dVal2) && Double.isFinite(dVal3)) {
            this.method_19327(dVal, dVal2, dVal3);
         }
      }
   }

   @ModifyVariable(method = "method_19318(F)F", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private float kuro$zoomMaxDistance(float f) {
      return IoComponent2.checkNext() ? (float)IoComponent2.computeDouble(f) : f;
   }
}
