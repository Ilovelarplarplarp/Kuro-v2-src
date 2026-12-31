package kuro.module.combat;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.input.InputComponent11;
import kuro.input.InputComponent17;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gl.GlComponent5;
import kuro.render.gui.GuiComponent18;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class HitFixModule extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Tolerance", "Degrees of aim error still counted as on target", 6.0, 1.0, 20.0, 0.5);
   public final WorldComponent10 refAlt = new WorldComponent10("Range", "Maximum hit distance", 3.2, 1.0, 5.0, 0.1);

   public HitFixModule() {
      super("Hit Fix", "Waits for the aim to be sent before swinging", RegistryMode.REF);
      this.apply(this.ref, this.refAlt);
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36() && this.mc.player != null) {
         if (!GuiComponent18.matches(this.mc)) {
            if (this.mc.options.attackKey.isPressed()) {
               if (this.mc.crosshairTarget instanceof EntityHitResult entityHitResult) {
                  if (entityHitResult.getEntity() instanceof LivingEntity living) {
                     if (!(this.mc.player.distanceTo(living) > this.refAlt.getDoubleMain())) {
                        float[] fValArr = this.compute(living);
                        if (!InputComponent17.checkAlt()) {
                           InputComponent11.apply(fValArr[0], fValArr[1], 140.0F);
                        } else {
                           float fVal = Math.abs(InputComponent11.computeFloat(fValArr[0], InputComponent17.getFloatAlt()));
                           float fVal2 = Math.abs(fValArr[1] - InputComponent17.getFloat());
                           if (!(fVal > this.ref.getDoubleMain()) && !(fVal2 > this.ref.getDoubleMain())) {
                              if (this.mc.interactionManager != null) {
                                 this.mc.interactionManager.attackEntity(this.mc.player, living);
                                 GlComponent5.apply(this.mc.player, Hand.MAIN_HAND);
                              }
                           } else {
                              InputComponent11.apply(fValArr[0], fValArr[1], 140.0F);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public float[] compute(LivingEntity livingEntity) {
      Vec3d vec = this.mc.player.getEyePos();
      Box box = livingEntity.getBoundingBox();
      Vec3d vec2 = box.getCenter();
      double dVal = vec2.x - vec.x;
      double dVal2 = vec2.y - vec.y;
      double dVal3 = vec2.z - vec.z;
      double dVal4 = Math.sqrt(dVal * dVal + dVal3 * dVal3);
      float fVal = (float)(Math.toDegrees(Math.atan2(dVal3, dVal)) - 90.0);
      float fVal2 = (float)(-Math.toDegrees(Math.atan2(dVal2, dVal4)));
      return new float[]{fVal, fVal2};
   }
}
