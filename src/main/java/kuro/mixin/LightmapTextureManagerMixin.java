package kuro.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import kuro.core.io.IoComponent4;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LightmapTextureManager.class)
public class LightmapTextureManagerMixin {
   @ModifyExpressionValue(method = "method_3313", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(FF)F"))
   private float kuro$fullbright(float f) {
      return IoComponent4.computeFloat(f);
   }
}
