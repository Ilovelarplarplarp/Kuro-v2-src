package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent18;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.AbstractWindChargeEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;

public final class WindChargeAuraModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Reach", "Maximum attack distance", 3.0, 1.0, 5.0, 0.1);
   public final WorldComponent10 refAlt = new WorldComponent10("Cooldown", "Milliseconds between attacks", 110.0, 40.0, 400.0, 10.0);
   public final WorldComponent8 refNext = new WorldComponent8("In Air Only", "Only deflect while airborne", false);
   public long longVal = 0L;

   public WindChargeAuraModule() {
      super("Wind Charge Aura", "Deflects incoming wind charges", RegistryMode.REF);
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @Override
   public void update() {
      this.longVal = 0L;
   }

   @Override
   public void updateAlt() {
      InputComponent11.updateCore();
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null && this.mc.world != null) {
         if (!GuiComponent18.matches(this.mc) && !this.mc.player.isUsingItem()) {
            if (!this.refNext.getBoolean() || !this.mc.player.isOnGround()) {
               long longVal2 = System.currentTimeMillis();
               if (longVal2 >= this.longVal) {
                  AbstractWindChargeEntity abstractWindChargeEntity = null;
                  double dVal = Double.MAX_VALUE;

                  for (Entity entity2 : this.mc.world.getOtherEntities((Entity)null, this.mc.player.getBoundingBox().expand(6.0))) {
                     if (entity2 instanceof AbstractWindChargeEntity abstractWindChargeEntity2 && abstractWindChargeEntity2.isAlive() && abstractWindChargeEntity2.getOwner() != this.mc.player) {
                        double dVal2 = abstractWindChargeEntity2.squaredDistanceTo(this.mc.player);
                        if (!(dVal2 > this.ref.getDoubleMain() * this.ref.getDoubleMain()) && dVal2 < dVal) {
                           dVal = dVal2;
                           abstractWindChargeEntity = abstractWindChargeEntity2;
                        }
                     }
                  }

                  if (abstractWindChargeEntity != null) {
                     Vec3d vec = abstractWindChargeEntity.getBoundingBox().getCenter();
                     float[] fValArr = this.compute(vec);
                     InputComponent11.apply(fValArr[0], fValArr[1], 150.0F);
                     if (this.mc.interactionManager != null) {
                        this.mc.interactionManager.attackEntity(this.mc.player, abstractWindChargeEntity);
                        GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
                     }

                     this.longVal = longVal2 + this.refAlt.getLong();
                  }
               }
            }
         }
      }
   }

   public float[] compute(Vec3d vec3d) {
      Vec3d vec = this.mc.player.getEyePos();
      double dVal = vec3d.x - vec.x;
      double dVal2 = vec3d.y - vec.y;
      double dVal3 = vec3d.z - vec.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = (float)(Math.toDegrees(Math.atan2(dVal3, dVal)) - 90.0);
      float fVal2 = (float)(-Math.toDegrees(Math.atan2(dVal2, dVal4)));
      return new float[]{fVal, fVal2};
   }
}
