package kuro.mixin;

import kuro.render.gui.GuiComponent14;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.equipment.EquipmentModel.LayerType;
import net.minecraft.client.render.entity.feature.CapeFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CapeFeatureRenderer.class)
public abstract class CapeFeatureRendererMixin {
   @Shadow
   private BipedEntityModel<PlayerEntityRenderState> field_53206;

   @Shadow
   private native boolean method_64257(ItemStack itemStack, LayerType layerType);

   @Inject(method = "method_4177(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10055;FF)V", at = @At("HEAD"), cancellable = true)
   private void kuro$submitCapeDissolve(
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int i,
      PlayerEntityRenderState playerEntityRenderState,
      float f,
      float g,
      CallbackInfo callbackInfo
   ) {
      float fVal = GuiComponent14.computeFloat(playerEntityRenderState);
      if (fVal <= 0.005F) {
         callbackInfo.cancel();
      } else {
         if (fVal < 0.999F) {
            if (playerEntityRenderState.invisible || !playerEntityRenderState.capeVisible) {
               return;
            }

            if (playerEntityRenderState.skinTextures == null || playerEntityRenderState.skinTextures.cape() == null) {
               return;
            }

            if (this.method_64257(playerEntityRenderState.equippedChestStack, LayerType.WINGS)) {
               return;
            }

            matrixStack.push();
            if (this.method_64257(playerEntityRenderState.equippedChestStack, LayerType.HUMANOID)) {
               matrixStack.translate(0.0F, -0.053125F, 0.06875F);
            }

            RenderLayer renderLayer = RenderLayers.itemEntityTranslucentCull(playerEntityRenderState.skinTextures.cape().texturePath());
            int num = (int)(fVal * 255.0F);
            int num2 = num << 24 | 16777215;
            orderedRenderCommandQueue.submitModel(
               this.field_53206,
               playerEntityRenderState,
               matrixStack,
               renderLayer,
               i,
               OverlayTexture.DEFAULT_UV,
               num2,
               null,
               playerEntityRenderState.outlineColor,
               null
            );
            matrixStack.pop();
            callbackInfo.cancel();
         }
      }
   }
}
