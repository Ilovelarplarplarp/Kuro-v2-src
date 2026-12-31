package kuro.cosmetics.knife;

import kuro.core.track.CharacterModule;
import kuro.core.track.TrackComponent;
import kuro.core.track.TrackComponent3;
import kuro.module.registry.RegistryComponent;
import kuro.render.gl.GlComponent7;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class KnifeComponent7 {
   public static Vector3f getVector3f() {
      return new Vector3f(-0.35F, 0.85F, 0.4F).normalize();
   }

   public static void apply(WorldRenderContext worldRenderContext, Vec3d vec3d, float f) {
      CharacterModule characterModule = RegistryComponent.REF.compute(CharacterModule.class);
      TrackComponent trackComponent = RegistryComponent.REF.compute(TrackComponent.class);
      TrackComponent3 trackComponent3 = RegistryComponent.REF.compute(TrackComponent3.class);
      boolean flag = characterModule != null && characterModule.check_36() || trackComponent != null && trackComponent.check_36() || trackComponent3 != null && trackComponent3.check_36();
      if (flag) {
         if (characterModule != null && characterModule.check_36()) {
            RenderLayer renderLayer = KnifeComponent.getRenderLayer();
            GlComponent7.apply(worldRenderContext, renderLayer, (entry, vertexConsumer) -> characterModule.apply(vertexConsumer, entry.getPositionMatrix(), vec3d, f));
         }

         boolean flag2 = trackComponent != null && trackComponent.check_36() || trackComponent3 != null && trackComponent3.check_36();
         if (flag2) {
            RenderLayer renderLayer2 = RenderLayers.debugQuads();
            GlComponent7.apply(worldRenderContext, renderLayer2, (entry, vertexConsumer) -> {
               if (trackComponent != null && trackComponent.check_36()) {
                  trackComponent.apply(vertexConsumer, entry.getPositionMatrix(), vec3d, f);
               }

               if (trackComponent3 != null && trackComponent3.check_36()) {
                  trackComponent3.apply(vertexConsumer, entry.getPositionMatrix(), vec3d, f);
               }
            });
         }
      }
   }
}
