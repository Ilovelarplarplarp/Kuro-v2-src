package kuro.module.world;

import kuro.core.cfg.CfgComponent11;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent20;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class WorldComponent35 extends RegistryComponent4 {
   public final kuro.core.world.WorldComponent6 ref = new kuro.core.world.WorldComponent6("Color", "Shield box colour", -12012289);
   public final kuro.core.world.WorldComponent10 refAlt = new kuro.core.world.WorldComponent10("Range", "Maximum distance to draw", 6.0, 1.0, 16.0, 0.5);
   public final kuro.core.world.WorldComponent10 refNext = new kuro.core.world.WorldComponent10("Width", "Outline width", 1.4, 0.5, 4.0, 0.1);

   public WorldComponent35() {
      super("Shield Renderer", "Boxes players who are blocking with a shield", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void updateAlt() {
      RenderComponent9.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent11 arg) {
      if (this.check_36() && this.mc.player != null && this.mc.world != null) {
         Camera camera = this.mc.gameRenderer == null ? null : GlComponent2.computeCamera(this.mc.gameRenderer);
         if (camera != null) {
            Vec3d vec = camera.getCameraPos();
            int num = this.ref.getInteger() | 0xFF000000;
            float fVal = (num >> 16 & 0xFF) / 255.0F;
            float fVal2 = (num >> 8 & 0xFF) / 255.0F;
            float fVal3 = (num & 0xFF) / 255.0F;
            double dVal = this.refAlt.getDoubleMain() * this.refAlt.getDoubleMain();
            net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
            RenderComponent5 renderComponent5 = new RenderComponent5();
            RenderComponent5 renderComponent52 = new RenderComponent5();
            boolean flag = false;

            for (PlayerEntity player2 : this.mc.world.getPlayers()) {
               if (player2 != this.mc.player && player2.isAlive() && player2.isBlocking() && !(player2.squaredDistanceTo(this.mc.player) > dVal)) {
                  Box box = player2.getBoundingBox();
                  double dVal2 = box.minX - vec.x - 0.03;
                  double dVal3 = box.minY - vec.y - 0.03;
                  double dVal4 = box.minZ - vec.z - 0.03;
                  double dVal5 = box.maxX - vec.x + 0.03;
                  double dVal6 = box.maxY - vec.y + 0.03;
                  double dVal7 = box.maxZ - vec.z + 0.03;
                  RenderComponent20.apply(mapEntry, renderComponent5, dVal2, dVal3, dVal4, dVal5, dVal6, dVal7, fVal, fVal2, fVal3, 1.0F, this.refNext.getFloat());
                  RenderComponent20.apply(mapEntry, renderComponent52, dVal2, dVal3, dVal4, dVal5, dVal6, dVal7, fVal, fVal2, fVal3, 0.15F);
                  flag = true;
               }
            }

            if (flag) {
               RenderComponent9.apply(this, RenderComponent15.getRenderLayerAlt(), renderComponent5);
               RenderComponent9.apply(this, RenderComponent15.getRenderLayerMain(), renderComponent52);
            } else {
               RenderComponent9.apply(this);
            }
         }
      }
   }
}
