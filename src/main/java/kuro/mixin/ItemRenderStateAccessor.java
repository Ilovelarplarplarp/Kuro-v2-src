package kuro.mixin;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ItemRenderState.class)
public interface ItemRenderStateAccessor {
   @Accessor("field_55340")
   LayerRenderState[] kuro$layers();

   @Accessor("field_55339")
   int kuro$activeLayerCount();
}
