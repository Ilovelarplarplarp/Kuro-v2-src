package kuro.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import kuro.core.io.IoComponent9;
import kuro.cosmetics.knife.KnifeComponent3;
import kuro.render.gui.GuiComponent18;
import kuro.ui.screen.ScreenScreen2;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {
   private static final String ARM_WITH_ITEM = "renderArmWithItem";
   private static final String RENDER_ITEM = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V";

   @Inject(method = "method_3228", at = @At("HEAD"), cancellable = true)
   private void kuro$slopBegin(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float f,
      float g,
      Hand hand,
      float h,
      ItemStack itemStack,
      float i,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int j,
      CallbackInfo callbackInfo
   ) {
      if (GuiComponent18.getScreen() instanceof ScreenScreen2) {
         callbackInfo.cancel();
      } else {
         KnifeComponent3.apply(abstractClientPlayerEntity, hand, h, matrixStack);
      }
   }

   @Inject(method = "method_3228", at = @At("RETURN"))
   private void kuro$slopEnd(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float f,
      float g,
      Hand hand,
      float h,
      ItemStack itemStack,
      float i,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int j,
      CallbackInfo callbackInfo
   ) {
      KnifeComponent3.apply(matrixStack);
   }

   @Inject(
      method = "method_3228",
      at = {
            @At(
               value = "INVOKE",
               target = "Lnet/minecraft/class_759;method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"
            ),
            @At(
               value = "INVOKE",
               target = "Lnet/minecraft/class_759;method_3219(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;IFFLnet/minecraft/class_1306;)V"
            ),
            @At(
               value = "INVOKE",
               target = "Lnet/minecraft/class_759;method_3222(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;IFLnet/minecraft/class_1306;FLnet/minecraft/class_1799;)V"
            ),
            @At(value = "INVOKE", target = "Lnet/minecraft/class_759;method_3231(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;IFFF)V")
      }
   )
   private void onRenderArmWithItem(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float f,
      float g,
      Hand hand,
      float h,
      ItemStack itemStack,
      float i,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int j,
      CallbackInfo callbackInfo
   ) {
      IoComponent9.apply(hand, matrixStack);
   }

   @Inject(
      method = "method_3228",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"
      )
   )
   private void kuro$aura(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float f,
      float g,
      Hand hand,
      float h,
      ItemStack itemStack,
      float i,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int j,
      CallbackInfo callbackInfo
   ) {
      KnifeComponent3.apply(matrixStack, orderedRenderCommandQueue);
   }

   @WrapOperation(
      method = "method_3228",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_759;method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"
      )
   )
   private void kuro$knife(
      HeldItemRenderer heldItemRenderer,
      LivingEntity livingEntity,
      ItemStack itemStack,
      ItemDisplayContext itemDisplayContext,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int i,
      Operation<Void> operation
   ) {
      if (!KnifeComponent3.matches(livingEntity, itemStack, itemDisplayContext, matrixStack, orderedRenderCommandQueue, i)) {
         operation.call(new Object[]{heldItemRenderer, livingEntity, itemStack, itemDisplayContext, matrixStack, orderedRenderCommandQueue, i});
      }
   }

   @Inject(method = "method_65816", at = @At("HEAD"), cancellable = true)
   private void onSwingArm(float f, MatrixStack matrixStack, int i, Arm arm, CallbackInfo callbackInfo) {
      if (IoComponent9.matches(f, matrixStack, arm)) {
         callbackInfo.cancel();
      }
   }
}
