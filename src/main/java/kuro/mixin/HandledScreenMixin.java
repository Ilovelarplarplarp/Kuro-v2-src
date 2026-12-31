package kuro.mixin;

import kuro.module.registry.RegistryComponent;
import kuro.module.world.WorldComponent16;
import kuro.ui.model.TargetModule;
import kuro.ui.screen.RegionmapModule;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.collection.DefaultedList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
   @Shadow
   protected Slot field_2787;

   @Inject(method = "method_2380", at = @At("HEAD"), cancellable = true)
   private void kuroplus$onExtractTooltip(DrawContext drawContext, int i, int j, CallbackInfo callbackInfo) {
      WorldComponent16 worldComponent16 = RegistryComponent.REF.compute(WorldComponent16.class);
      if (worldComponent16 != null && worldComponent16.check()) {
         callbackInfo.cancel();
      }
   }

   @Inject(method = "method_2380", at = @At("TAIL"))
   private void kuroplus$shulkerPreview(DrawContext drawContext, int i, int j, CallbackInfo callbackInfo) {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      if (targetModule != null && targetModule.ref_34.getBoolean() && this.field_2787 != null && this.field_2787.hasStack()) {
         ItemStack stack = this.field_2787.getStack();
         if (stack.getItem() instanceof BlockItem blockItem && blockItem.getBlock() instanceof ShulkerBoxBlock) {
            ContainerComponent containerComponent = (ContainerComponent)stack.get(DataComponentTypes.CONTAINER);
            if (containerComponent != null) {
               DefaultedList defaultedList = DefaultedList.ofSize(27, ItemStack.EMPTY);
               containerComponent.copyTo(defaultedList);
               int num = i + 12;
               int num2 = j - 70;
               short shortVal = 170;
               byte byteVal = 62;
               if (num2 < 4) {
                  num2 = j + 16;
               }

               drawContext.fill(num, num2, num + shortVal, num2 + byteVal, -267383020);
               drawContext.fill(num, num2, num + shortVal, num2 + 1, -9790504);

               for (int num3 = 0; num3 < 27; num3++) {
                  int num4 = num + 4 + num3 % 9 * 18;
                  int num5 = num2 + 4 + num3 / 9 * 18;
                  drawContext.fill(num4, num5, num4 + 16, num5 + 16, 587202559);
                  ItemStack stack2 = (ItemStack)defaultedList.get(num3);
                  if (!stack2.isEmpty()) {
                     RegionmapModule.apply(drawContext, stack2, num4, num5);
                     if (stack2.getCount() > 1) {
                        String str = String.valueOf(stack2.getCount());
                        TextRenderer textRenderer2 = MinecraftClient.getInstance().textRenderer;
                        drawContext.drawText(textRenderer2, str, num4 + 17 - textRenderer2.getWidth(str), num5 + 9, -1, true);
                     }
                  }
               }
            }
         }
      }
   }
}
