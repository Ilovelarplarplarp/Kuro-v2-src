package kuro.module.movement;

import kuro.core.cfg.CfgComponent8;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.render.gui.GuiComponent15;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class MinemenSpiderModule extends MovementComponent {
   public final WorldComponent10 ref = new WorldComponent10("Climb Speed", "Upward blocks per tick while you press against a wall", 0.3, 0.05, 1.0, 0.05);
   public final WorldComponent8 refAlt = new WorldComponent8("Require Movement", "Only climb while a movement key is held", true);
   public final WorldComponent8 refNext = new WorldComponent8("Sneak Holds", "Hold shift against the wall to stay where you are", true);

   public MinemenSpiderModule() {
      super("Minemen Spider", "Climb walls by pushing into them, works with Minemen Disabler");
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   @KuroEvent6
   public void apply(CfgComponent8 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 != null && this.mc.world != null && !player2.hasVehicle() && !player2.isSpectator()) {
         if (!GuiComponent18.matches(this.mc) && !player2.isTouchingWater() && !player2.isInLava() && !player2.isClimbing()) {
            if (player2.horizontalCollision) {
               if (!this.refAlt.getBoolean() || GuiComponent15.matches(player2)) {
                  Vec3d vec = player2.getVelocity();
                  double dVal = this.refNext.getBoolean() && player2.isSneaking() ? 0.0 : this.ref.getDoubleMain();
                  player2.setVelocity(vec.x, dVal, vec.z);
               }
            }
         }
      }
   }
}
