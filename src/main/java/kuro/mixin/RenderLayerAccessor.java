package kuro.mixin;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RenderLayer.class)
public interface RenderLayerAccessor {
   @Invoker("method_75940")
   static RenderLayer kuro$create(String string, RenderSetup renderSetup) {
      throw new AssertionError();
   }
}
