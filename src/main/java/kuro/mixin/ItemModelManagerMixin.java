package kuro.mixin;

import kuro.module.render.RenderComponent19;
import kuro.module.world.WorldComponent31;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemModelManager.class)
public class ItemModelManagerMixin {
   @Inject(method = "method_65596", at = @At("TAIL"))
   private void kuro$gearSword(
      ItemRenderState itemRenderState,
      ItemStack itemStack,
      ItemDisplayContext itemDisplayContext,
      World world,
      HeldItemContext heldItemContext,
      int i,
      CallbackInfo callbackInfo
   ) {
      if (itemDisplayContext != ItemDisplayContext.GUI && WorldComponent31.computeInt(itemStack) >= 0) {
         RenderComponent19.apply(itemRenderState);
      }
   }
}
