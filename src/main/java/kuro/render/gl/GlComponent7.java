package kuro.render.gl;

import java.util.function.BiConsumer;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack.Entry;

public final class GlComponent7 {
   public static void apply(WorldRenderContext worldRenderContext, RenderLayer renderLayer, BiConsumer<Entry, VertexConsumer> biConsumer) {
      VertexConsumerProvider vertexConsumerProvider = worldRenderContext.consumers();
      biConsumer.accept(worldRenderContext.matrices().peek(), vertexConsumerProvider.getBuffer(renderLayer));
      if (vertexConsumerProvider instanceof Immediate immediate) {
         immediate.draw(renderLayer);
      }
   }

   public static void applyAlt(WorldRenderContext worldRenderContext, RenderLayer renderLayer, BiConsumer<Entry, VertexConsumer> biConsumer) {
      apply(worldRenderContext, renderLayer, biConsumer);
   }
}
