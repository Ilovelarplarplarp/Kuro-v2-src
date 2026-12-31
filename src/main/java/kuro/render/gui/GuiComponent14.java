package kuro.render.gui;

import kuro.core.io.IoComponent12;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class GuiComponent14 {
   public static float computeFloat(EntityRenderState entityRenderState) {
      return computeFloatAlt(entityRenderState);
   }

   public static float computeFloatAlt(EntityRenderState entityRenderState) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (entityRenderState instanceof PlayerEntityRenderState playerEntityRenderState
         && IoComponent12.checkMain()
         && minecraftClient.gameRenderer != null
         && minecraftClient.player != null
         && playerEntityRenderState.id == minecraftClient.player.getId()) {
         Camera camera = GlComponent2.computeCamera(minecraftClient.gameRenderer);
         if (camera != null) {
            Vec3d vec = camera.getCameraPos();
            Box box = minecraftClient.player.getBoundingBox();
            double dVal = Math.clamp(vec.x, box.minX, box.maxX);
            double dVal2 = Math.clamp(vec.y, box.minY, box.maxY);
            double dVal3 = Math.clamp(vec.z, box.minZ, box.maxZ);
            double dVal4 = vec.distanceTo(new Vec3d(dVal, dVal2, dVal3));
            double dVal5 = 1.85;
            double dVal6 = 0.35;
            if (dVal4 <= dVal6) {
               return 0.0F;
            }

            if (dVal4 < dVal5) {
               float fVal = (float)Math.clamp((dVal4 - dVal6) / (dVal5 - dVal6), 0.0, 1.0);
               return fVal * fVal * (3.0F - 2.0F * fVal);
            }
         }
      }

      return 1.0F;
   }
}
