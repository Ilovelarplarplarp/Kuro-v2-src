package kuro.module.movement;

import kuro.core.cfg.CfgComponent8;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class MinemenGlideModule extends MovementComponent {
   public final WorldComponent10 ref = new WorldComponent10("Fall Speed", "Fastest downward blocks per tick while gliding", 0.1, 0.0, 1.0, 0.01);
   public final WorldComponent8 refAlt = new WorldComponent8("Sneak Drops", "Hold shift to fall at the normal speed again", true);

   public MinemenGlideModule() {
      super("Minemen Glide", "Cap your fall speed, works with Minemen Disabler");
      this.apply(this.ref, this.refAlt);
   }

   @KuroEvent6
   public void apply(CfgComponent8 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 != null && this.mc.world != null && !player2.hasVehicle() && !player2.isSpectator()) {
         if (!GuiComponent18.matches(this.mc) && !player2.isOnGround() && !player2.isTouchingWater() && !player2.isInLava() && !player2.isClimbing()) {
            if (!this.refAlt.getBoolean() || !player2.isSneaking()) {
               Vec3d vec = player2.getVelocity();
               double dVal = -this.ref.getDoubleMain();
               if (vec.y < dVal) {
                  player2.setVelocity(vec.x, dVal, vec.z);
               }
            }
         }
      }
   }
}
