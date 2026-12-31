package kuro.cosmetics.knife;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.Identifier;

public final class KnifeComponent {
   public static final Identifier Iu = Identifier.of("kuroplus", "textures/slop/white.png");

   public static RenderLayer getRenderLayer() {
      return RenderLayers.entityCutoutNoCull(Iu);
   }

   public static int computeInt(int i, int j) {
      return (i & 15) << 4 | (j & 15) << 20;
   }
}
