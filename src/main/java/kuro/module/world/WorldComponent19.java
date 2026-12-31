package kuro.module.world;

import kuro.module.render.RenderComponent3;
import kuro.module.render.RenderComponent5;
import kuro.module.render.RenderComponent9;
import kuro.render.fx.FxComponent;
import kuro.render.fx.FxComponent2;
import kuro.render.fx.FxComponent3;
import kuro.render.fx.FxComponent4;
import kuro.render.gl.GlComponent2;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public class WorldComponent19 extends FxComponent4 {
   public final kuro.core.world.WorldComponent12 ref = this.compute("Style", "Orbit", "Halo", "Flame", "Arcane", "Vortex", "Storm");
   public final kuro.core.world.WorldComponent8 refAlt = this.compute("Ground Ring", true);
   public final kuro.core.world.WorldComponent6 refNext = this.compute("Color");
   public final kuro.core.world.WorldComponent10 refMain = this.compute("Lights", 6.0, 1.0, 16.0);
   public final kuro.core.world.WorldComponent10 refSub = this.compute("Radius", 0.9, 0.4, 2.5);
   public final kuro.core.world.WorldComponent10 refExtra = this.compute("Speed", 1.0, 0.0, 4.0);
   public final Object obj = new Object();
   public float amount;

   public WorldComponent19() {
      super("Aura", "An aura around you (orbs, halo, flames, runes, vortex or storm) with an optional ground ring");
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      RenderComponent9.apply(this.obj);
   }

   @Override
   public void apply(FxComponent3 arg) {
      Vec3d vec = this.computeVec3d(this.mc.player);
      float fVal = this.refSub.getFloat();
      float fVal2 = this.getFloatAlt() * this.refExtra.getFloat();
      this.amount = Math.max(0.0F, this.amount - this.getFloat() * 2.5F);
      FxComponent.Entry mapEntry = FxComponent.compute(this.refNext.getInteger());
      RenderComponent3.update();
      RenderLayer renderLayer = RenderComponent3.getRenderLayer();
      if (renderLayer == null) {
         this.apply(arg, vec, fVal, fVal2, mapEntry);
      } else {
         RenderComponent3.amount = fVal2;
         RenderComponent3.CD = this.ref.getList().indexOf(this.ref.getTextMain());
         RenderComponent3.amountAlt = this.amount;
         RenderComponent3.CE = this.refAlt.getBoolean() ? 1.0F : 0.0F;
         RenderComponent3.CG = mapEntry.aBmAlt();
         RenderComponent3.CH = mapEntry.getInt();
         RenderComponent3.CF = fVal;
         RenderComponent5 renderComponent5 = new RenderComponent5();
         this.apply(
            renderComponent5, RenderComponent3.computeVector3f(vec, GlComponent2.computeCamera(this.mc.gameRenderer).getCameraPos()), fVal, fVal2, (int)RenderComponent3.CD
         );
         RenderComponent9.apply(this.obj, renderLayer, renderComponent5);
      }
   }

   public void apply(RenderComponent5 arg, Vector3f vector3f, float f, float g, int i) {
      int num = this.refMain.getInt();
      float fVal = this.mc.player.getHeight();
      if (this.refAlt.getBoolean() || i >= 2) {
         RenderComponent3.applyAlt(arg, vector3f.x, vector3f.y + 0.02F, vector3f.z, f * 1.6F, 0, 0, -1);
      }

      switch (i) {
         case 1:
            RenderComponent3.applyAlt(arg, vector3f.x, vector3f.y + fVal + 0.28F, vector3f.z, 0.42F, 4, 0, -1);

            for (int num2 = 0; num2 < 3; num2++) {
               float fVal2 = g * 0.7F + (float) (Math.PI * 2) * num2 / 3.0F;
               RenderComponent3.apply(
                  arg, vector3f.x + (float)Math.cos(fVal2) * 0.42F, vector3f.y + fVal + 0.28F, vector3f.z + (float)Math.sin(fVal2) * 0.42F, 0.08F, 1, num2, -1
               );
            }
            break;
         case 2:
            for (int num3 = 0; num3 < num; num3++) {
               float fVal3 = g * 0.45F + (float) (Math.PI * 2) * num3 / num;
               float fVal4 = 0.6F + 0.2F * (float)Math.sin(g * 2.3F + num3 * 1.9F);
               RenderComponent3.applyAlt(
                  arg, vector3f.x + (float)Math.cos(fVal3) * f, vector3f.y, vector3f.z + (float)Math.sin(fVal3) * f, 0.2F, fVal4, 2, num3, -1
               );
            }
            break;
         case 3:
         default:
            boolean flag = i == 3;

            for (int num4 = 0; num4 < num; num4++) {
               float fVal5 = g * (flag ? 0.6F : 1.6F) + (float) (Math.PI * 2) * num4 / num;
               float fVal6 = 0.9F + 0.55F * (float)Math.sin(g * 1.1F + num4 * 1.7F);
               RenderComponent3.apply(
                  arg,
                  vector3f.x + (float)Math.cos(fVal5) * f,
                  vector3f.y + fVal6,
                  vector3f.z + (float)Math.sin(fVal5) * f,
                  flag ? 0.12F : 0.16F,
                  1,
                  num4,
                  -1
               );
            }
            break;
         case 4:
         case 5:
            if (vector3f.x * vector3f.x + vector3f.z * vector3f.z > f * f * 1.3F) {
               RenderComponent3.applyAlt(arg, vector3f.x, vector3f.y, vector3f.z, f, fVal * 1.25F, 3, 0, -1);
            }

            for (int num5 = 0; num5 < num; num5++) {
               float fVal7;
               float fVal8;
               float fVal9;
               if (i == 4) {
                  float fVal10 = (g * 0.35F + (float)num5 / num) % 1.0F;
                  fVal7 = g * 2.2F + (float) (Math.PI * 2) * num5 / num + fVal10 * 4.0F;
                  fVal8 = fVal10 * fVal * 1.2F;
                  fVal9 = f * (1.0F - fVal10 * 0.55F);
               } else {
                  fVal7 = g * 2.6F + (float) (Math.PI * 2) * num5 / num;
                  fVal8 = 0.9F + 0.4F * (float)Math.sin(g * 1.7F + num5 * 2.1F);
                  fVal9 = f;
               }

               RenderComponent3.apply(
                  arg, vector3f.x + (float)Math.cos(fVal7) * fVal9, vector3f.y + fVal8, vector3f.z + (float)Math.sin(fVal7) * fVal9, 0.11F, 1, num5, -1
               );
            }
      }
   }

   public void apply(FxComponent3 arg, Vec3d vec3d, float f, float g, FxComponent.Entry arg2) {
      if (this.refAlt.getBoolean()) {
         arg.applyAlt(
            vec3d.x,
            vec3d.y + 0.03,
            vec3d.z,
            f * (1.0F + 0.06F * FxComponent.computeFloat(g, 0.5F) + 0.35F * this.amount),
            0.05F + 0.05F * this.amount,
            FxComponent.computeIntNext(FxComponent.computeInt(arg2.aBmAlt(), arg2.getInt(), FxComponent.computeFloat(g, 0.25F)), 0.75F)
         );
      }

      int num = this.refMain.getInt();

      for (int num2 = 0; num2 < num; num2++) {
         float fVal = g * 1.6F + (float) (Math.PI * 2) * num2 / num;
         float fVal2 = 0.9F + 0.55F * (float)Math.sin(g * 1.1F + num2 * 1.7F);
         double dVal = vec3d.x + Math.cos(fVal) * f;
         double dVal2 = vec3d.z + Math.sin(fVal) * f;
         int num3 = FxComponent.computeInt(arg2.aBmAlt(), arg2.getInt(), FxComponent.computeFloat((float)num2 / num, 1.0F));
         arg.apply(dVal, vec3d.y + fVal2, dVal2, 0.11F, num3);
         arg.apply(
            dVal, vec3d.y + fVal2, dVal2, (float)(-Math.sin(fVal)) * 0.35F, 0.0F, (float)Math.cos(fVal) * 0.35F, 0.05F, FxComponent.computeIntNext(num3, 0.6F)
         );
      }
   }

   @Override
   public void apply(LivingEntity livingEntity) {
      this.amount = 1.0F;
      FxComponent.Entry mapEntry = FxComponent.compute(this.refNext.getInteger());

      for (int num = 0; num < 12; num++) {
         this.compute(livingEntity.getX(), livingEntity.getY() + livingEntity.getHeight() * 0.6, livingEntity.getZ())
            .compute(3.5, 1.5)
            .computeNext(8.0)
            .compute(1.5)
            .computeAlt(0.45 + Math.random() * 0.3)
            .computeAlt(0.05, 0.0)
            .compute(mapEntry.getIntAlt(), mapEntry.getIntNext())
            .compute(FxComponent2.Mode.aBC);
      }
   }
}
