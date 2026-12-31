package kuro.mixin;

import java.util.List;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LayerRenderState.class)
public interface ItemRenderState_LayerRenderStateAccessor {
   @Accessor("field_56964")
   List kuro$quads();
}
