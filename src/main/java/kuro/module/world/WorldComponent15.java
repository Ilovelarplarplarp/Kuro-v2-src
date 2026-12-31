package kuro.module.world;

import kuro.module.render.RenderComponent15;
import net.minecraft.client.render.RenderLayer;

public final class WorldComponent15 {
   public static RenderLayer getRenderLayer() {
      return RenderComponent15.getRenderLayerMain();
   }

   public static RenderLayer getRenderLayerAlt() {
      return RenderComponent15.getRenderLayerAlt();
   }
}
