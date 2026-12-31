package kuro.module.movement;

import kuro.core.cfg.CfgComponent8;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.combat.KillAuraModule;
import kuro.render.gui.GuiComponent15;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class MinemenTargetStrafeModule extends MovementComponent {
   public final WorldComponent10 ref = new WorldComponent10("Speed", "Blocks per tick along the circle", 0.45, 0.1, 2.0, 0.05);
   public final WorldComponent10 refAlt = new WorldComponent10("Radius", "Distance in blocks to keep from the target", 2.6, 1.0, 6.0, 0.1);
   public final WorldComponent10 refNext = new WorldComponent10("Range", "Only strafe when the target is this close", 6.0, 2.0, 12.0, 0.5);
   public final WorldComponent8 refMain = new WorldComponent8("Require Movement", "Only orbit while a movement key is held, so you keep control", true);
   public final WorldComponent8 refSub = new WorldComponent8("Void Check", "Turn around instead of stepping off the edge", true);
   public final WorldComponent10 refExtra = new WorldComponent10("Void Depth", "Blocks of ground you need below the next step", 4.0, 1.0, 10.0, 1.0);
   public int count = 1;

   public MinemenTargetStrafeModule() {
      super("Minemen Target Strafe", "Circle your KillAura target, works with Minemen Disabler");
      this.refExtra.compute(this.refSub::getBoolean);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra);
   }

   public void updateNext() {
      this.count = 1;
   }

   @KuroEvent6
   public void apply(CfgComponent8 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      LivingEntity living = KillAuraModule.livingEntity;
      if (player2 != null && this.mc.world != null && living != null && living.isAlive()) {
         if (!player2.hasVehicle() && !player2.isSpectator() && !GuiComponent18.matches(this.mc)) {
            if (!this.refMain.getBoolean() || GuiComponent15.matches(player2)) {
               double dVal = player2.getX() - living.getX();
               double dVal2 = player2.getZ() - living.getZ();
               double dVal3 = Math.sqrt(dVal * dVal + dVal2 * dVal2);
               if (!(dVal3 < 0.001) && !(dVal3 > this.refNext.getDoubleMain())) {
                  if (player2.horizontalCollision) {
                     this.count = -this.count;
                  }

                  Vec3d vec = this.computeVec3d(player2, living, dVal, dVal2, dVal3);
                  if (this.refSub.getBoolean() && !this.matches(player2, vec.x * 3.0, vec.z * 3.0)) {
                     this.count = -this.count;
                     vec = this.computeVec3d(player2, living, dVal, dVal2, dVal3);
                     if (!this.matches(player2, vec.x * 3.0, vec.z * 3.0)) {
                        return;
                     }
                  }

                  player2.setVelocity(vec.x, player2.getVelocity().y, vec.z);
               }
            }
         }
      }
   }

   public Vec3d computeVec3d(ClientPlayerEntity clientPlayerEntity, LivingEntity livingEntity, double d, double e, double f) {
      double dVal = Math.atan2(e, d) + this.count * this.ref.getDoubleMain() / Math.max(f, 0.5);
      double dVal2 = f + Math.clamp(this.refAlt.getDoubleMain() - f, -this.ref.getDoubleMain() * 0.5, this.ref.getDoubleMain() * 0.5);
      double dVal3 = livingEntity.getX() + Math.cos(dVal) * dVal2 - clientPlayerEntity.getX();
      double dVal4 = livingEntity.getZ() + Math.sin(dVal) * dVal2 - clientPlayerEntity.getZ();
      double dVal5 = Math.sqrt(dVal3 * dVal3 + dVal4 * dVal4);
      return dVal5 < 1.0E-4 ? Vec3d.ZERO : new Vec3d(dVal3 / dVal5 * this.ref.getDoubleMain(), 0.0, dVal4 / dVal5 * this.ref.getDoubleMain());
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity, double d, double e) {
      Box box = clientPlayerEntity.getBoundingBox().offset(d, 0.0, e).stretch(0.0, -this.refExtra.getDoubleMain(), 0.0);
      return !this.mc.world.isSpaceEmpty(clientPlayerEntity, box);
   }
}
