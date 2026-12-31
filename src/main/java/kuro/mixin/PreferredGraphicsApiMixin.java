package kuro.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net/minecraft/client/PreferredGraphicsApi")
public abstract class PreferredGraphicsApiMixin {
   @Inject(method = "getBackendsToTry", at = @At("RETURN"), cancellable = true)
   private void kuro$preferOpenGl(CallbackInfoReturnable<Object[]> callbackInfoReturnable) {
      if (((Enum)(Object)this).name().equals("DEFAULT")) {
         Object[] objArr = (Object[])callbackInfoReturnable.getReturnValue();

         for (int num = 1; num < objArr.length; num++) {
            if (objArr[num].getClass().getPackageName().endsWith(".opengl")) {
               Object[] objArr2 = (Object[])objArr.clone();
               System.arraycopy(objArr, 0, objArr2, 1, num);
               objArr2[0] = objArr[num];
               callbackInfoReturnable.setReturnValue(objArr2);
               return;
            }
         }
      }
   }
}
