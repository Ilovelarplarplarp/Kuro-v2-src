package kuro.mixin;

import kuro.module.render.RenderComponent19;
import kuro.module.render.RenderComponent4;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RenderLayers.class)
public class RenderLayersMixin {
   @Inject(method = "method_75966", at = @At("HEAD"), cancellable = true)
   private static void kuro$gearArmour(Identifier identifier, CallbackInfoReturnable<RenderLayer> callbackInfoReturnable) {
      if (RenderComponent4.CQ != null) {
         callbackInfoReturnable.setReturnValue((RenderLayer)RenderComponent4.computeObject(identifier, RenderComponent4.CQ));
      } else {
         Object obj = RenderComponent19.computeObject(identifier);
         if (obj != null) {
            callbackInfoReturnable.setReturnValue((RenderLayer)obj);
         }
      }
   }

   @Inject(
      method = {
            "method_75982(Lnet/minecraft/class_2960;)Lnet/minecraft/class_1921;",
            "method_75990(Lnet/minecraft/class_2960;)Lnet/minecraft/class_1921;",
            "entityCutoutCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;",
            "entityCutoutZOffset(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;",
            "method_76000(Lnet/minecraft/class_2960;)Lnet/minecraft/class_1921;",
            "entityTranslucentCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"
      },
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private static void kuro$deathLayer(Identifier identifier, CallbackInfoReturnable<RenderLayer> callbackInfoReturnable) {
      if (RenderComponent4.CQ != null) {
         callbackInfoReturnable.setReturnValue((RenderLayer)RenderComponent4.computeObject(identifier, RenderComponent4.CQ));
      }
   }

   @Inject(
      method = {
            "entityCutout(Lnet/minecraft/resources/Identifier;Z)Lnet/minecraft/client/renderer/rendertype/RenderType;",
            "entityCutoutZOffset(Lnet/minecraft/resources/Identifier;Z)Lnet/minecraft/client/renderer/rendertype/RenderType;",
            "method_75980(Lnet/minecraft/class_2960;Z)Lnet/minecraft/class_1921;"
      },
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private static void kuro$deathLayerOutline(Identifier identifier, boolean bl, CallbackInfoReturnable<RenderLayer> callbackInfoReturnable) {
      kuro$deathLayer(identifier, callbackInfoReturnable);
   }
}
