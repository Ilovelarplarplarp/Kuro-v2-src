package kuro.module.movement;

import kuro.core.cfg.CfgComponent19;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.render.gui.GuiComponent12;
import kuro.render.gui.GuiComponent27;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class MinemenAntiVoidModule extends MovementComponent {
   public static final int COUNT = 20;
   public final WorldComponent10 ref = new WorldComponent10(
      "Fall Distance", "Blocks you must have fallen over empty space before you are pulled back", 5.0, 2.0, 30.0, 1.0
   );
   public Vec3d vec3d;
   public int count;

   public MinemenAntiVoidModule() {
      super("Minemen AntiVoid", "Teleport back to safe ground when you fall into the void, works with Minemen Disabler");
      this.apply(this.ref);
   }

   public void updateNext() {
      this.vec3d = null;
      this.count = 0;
   }

   @KuroEvent6
   public void apply(CfgComponent19 arg) {
      this.vec3d = null;
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.vec3d = null;
   }

   @KuroEvent6
   public void applyAlt(CfgComponent9 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (arg.checkNext() && player2 != null && this.mc.world != null && GuiComponent12.check()) {
         if (this.count > 0) {
            this.count--;
         }

         if (!player2.hasVehicle() && !player2.isSpectator()) {
            if (player2.isOnGround() && !player2.isTouchingWater() && !player2.isInLava()) {
               this.vec3d = player2.getEntityPos();
            } else if (this.vec3d != null && this.count <= 0) {
               if (!(player2.getVelocity().y >= 0.0) && !(player2.fallDistance < this.ref.getDoubleMain())) {
                  if (this.matches(player2)) {
                     GuiComponent12.applyMain(this.vec3d.x, this.vec3d.y, this.vec3d.z, true);
                     player2.setPosition(this.vec3d.x, this.vec3d.y, this.vec3d.z);
                     player2.setVelocity(Vec3d.ZERO);
                     player2.fallDistance = 0.0;
                     this.count = 20;
                     GuiComponent27.applyNext("AntiVoid: pulled back to safe ground");
                  }
               }
            }
         }
      }
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity) {
      double dVal = clientPlayerEntity.getY() - this.mc.world.getBottomY();
      return dVal > 0.0 && this.mc.world.isSpaceEmpty(clientPlayerEntity, clientPlayerEntity.getBoundingBox().stretch(0.0, -dVal, 0.0));
   }
}
