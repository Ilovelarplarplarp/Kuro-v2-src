package kuro.module.combat;

import kuro.core.cfg.CfgComponent11;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.module.render.RenderComponent15;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class MacePredictionModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Range", "Enemy search distance", 12.0, 3.0, 32.0, 1.0);
   public final WorldComponent10 refAlt = new WorldComponent10("Size", "Marker half-width in blocks", 1.5, 0.5, 4.0, 0.1);
   public final WorldComponent8 refNext = new WorldComponent8("Theme Color", "Follow the ClickGUI accent", true);
   public final WorldComponent6 refMain = new WorldComponent6("Color", "Marker colour", -6591489);
   public final WorldComponent10 refSub = new WorldComponent10("Steps", "Air prediction steps", 40.0, 5.0, 120.0, 5.0);

   public MacePredictionModule() {
      super("Mace Prediction", "Marks where a target will land", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub);
      this.refMain.compute(() -> !this.refNext.getBoolean());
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
            PlayerEntity player2 = this.getPlayerEntity();
            if (player2 == null) {
               RenderComponent9.apply(this);
            } else {
               Vec3d vec2 = this.computeVec3d(player2);
               if (vec2 == null) {
                  RenderComponent9.apply(this);
               } else {
                  int num = this.getIntAlt();
                  float fVal = (num >> 16 & 0xFF) / 255.0F;
                  float fVal2 = (num >> 8 & 0xFF) / 255.0F;
                  float fVal3 = (num & 0xFF) / 255.0F;
                  double dVal = this.refAlt.getDoubleMain();
                  float fVal4 = (float)(vec2.x - vec.x);
                  float fVal5 = (float)(vec2.z - vec.z);
                  float fVal6 = (float)(vec2.y + 0.02 - vec.y);
                  net.minecraft.client.util.math.MatrixStack.Entry mapEntry = new net.minecraft.client.util.math.MatrixStack.Entry();
                  RenderComponent5 renderComponent5 = new RenderComponent5();
                  RenderComponent5 renderComponent52 = new RenderComponent5();
                  float[] fValArr = compute(fVal4, fVal5, (float)dVal, (float)Math.min(dVal * 0.5, 0.6));

                  for (byte byteVal = 0; byteVal < fValArr.length; byteVal += 2) {
                     int num2 = (byteVal + 2) % fValArr.length;
                     float fVal7 = fValArr[byteVal];
                     float fVal8 = fValArr[byteVal + 1];
                     float fVal9 = fValArr[num2];
                     float fVal10 = fValArr[num2 + 1];
                     renderComponent52.vertex(mapEntry, fVal4, fVal6, fVal5).color(fVal, fVal2, fVal3, 0.22F);
                     renderComponent52.vertex(mapEntry, fVal7, fVal6, fVal8).color(fVal, fVal2, fVal3, 0.22F);
                     renderComponent52.vertex(mapEntry, fVal9, fVal6, fVal10).color(fVal, fVal2, fVal3, 0.22F);
                     renderComponent52.vertex(mapEntry, fVal9, fVal6, fVal10).color(fVal, fVal2, fVal3, 0.22F);
                     renderComponent5.vertex(mapEntry, fVal7, fVal6, fVal8).color(fVal, fVal2, fVal3, 1.0F).normal(0.0F, 1.0F, 0.0F).lineWidth(1.6F);
                     renderComponent5.vertex(mapEntry, fVal9, fVal6, fVal10).color(fVal, fVal2, fVal3, 1.0F).normal(0.0F, 1.0F, 0.0F).lineWidth(1.6F);
                  }

                  RenderComponent9.apply(this, RenderComponent15.getRenderLayerAlt(), renderComponent5);
                  RenderComponent9.apply(this, RenderComponent15.getRenderLayerMain(), renderComponent52);
               }
            }
         }
      }
   }

   public int getIntAlt() {
      if (!this.refNext.getBoolean()) {
         return this.refMain.getInteger() | 0xFF000000;
      }

      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      return clickGUIModule == null ? -11563777 : clickGUIModule.getIntAlt() | 0xFF000000;
   }

   public static float[] compute(float f, float g, float h, float i) {
      byte byteVal = 6;
      float[] fValArr = new float[4 * (byteVal + 1) * 2];
      float fVal = h - i;
      float[][] fValArr2 = new float[][]{{fVal, fVal, 0.0F}, {-fVal, fVal, 90.0F}, {-fVal, -fVal, 180.0F}, {fVal, -fVal, 270.0F}};
      int num = 0;

      for (float[] fValArr3 : fValArr2) {
         for (int num2 = 0; num2 <= byteVal; num2++) {
            double dVal = Math.toRadians(fValArr3[2] + 90.0 * num2 / byteVal);
            fValArr[num++] = f + fValArr3[0] + i * (float)Math.cos(dVal);
            fValArr[num++] = g + fValArr3[1] + i * (float)Math.sin(dVal);
         }
      }

      return fValArr;
   }

   public PlayerEntity getPlayerEntity() {
      double dVal = this.ref.getDoubleMain() * this.ref.getDoubleMain();
      PlayerEntity player2 = null;
      double dVal2 = Double.MAX_VALUE;

      for (PlayerEntity player3 : this.mc.world.getPlayers()) {
         if (player3 != this.mc.player && player3.isAlive()) {
            double dVal3 = player3.squaredDistanceTo(this.mc.player);
            if (dVal3 <= dVal && dVal3 < dVal2) {
               dVal2 = dVal3;
               player2 = player3;
            }
         }
      }

      return player2;
   }

   public Vec3d computeVec3d(PlayerEntity playerEntity) {
      Vec3d vec = playerEntity.getEntityPos();
      if (playerEntity.isOnGround()) {
         return vec;
      }

      Vec3d vec2 = playerEntity.getVelocity();
      int num = this.refSub.getDoubleMain().intValue();

      for (int num2 = 0; num2 < num; num2++) {
         Vec3d vec3 = vec.add(vec2);
         if (this.mc.world.getBlockState(BlockPos.ofFloored(vec3)).isSolid()) {
            return new Vec3d(vec3.x, BlockPos.ofFloored(vec3).getY() + 1.0, vec3.z);
         }

         vec = vec3;
         vec2 = new Vec3d(vec2.x * 0.99, (vec2.y - 0.08) * 0.98, vec2.z * 0.99);
         if (vec.y < this.mc.world.getBottomY()) {
            break;
         }
      }

      return vec;
   }
}
