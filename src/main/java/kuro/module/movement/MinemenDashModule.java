package kuro.module.movement;

import kuro.core.cfg.CfgComponent8;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent3;
import kuro.event.KuroEvent6;
import kuro.module.combat.KillAuraModule;
import kuro.render.gui.GuiComponent15;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

public final class MinemenDashModule extends MovementComponent {
   public final WorldComponent3<MinemenDashModule.Mode> ref = new WorldComponent3<>(
      "Direction", "MOVEMENT follows your keys (look direction when none are held). TARGET goes at the KillAura target", MinemenDashModule.Mode.REF
   );
   public final WorldComponent10 refAlt = new WorldComponent10("Speed", "Horizontal blocks per tick during the dash", 1.5, 0.3, 5.0, 0.1);
   public final WorldComponent10 refNext = new WorldComponent10("Ticks", "How many ticks the dash lasts", 4.0, 1.0, 20.0, 1.0);
   public int count;
   public double value;
   public double valueAlt;

   public MinemenDashModule() {
      super("Minemen Dash", "Burst of speed in one direction, works with Minemen Disabler");
      this.apply(this.ref, this.refAlt, this.refNext);
   }

   public void updateNext() {
      ClientPlayerEntity player2 = this.mc.player;
      this.count = 0;
      if (player2 != null) {
         double dVal = player2.getYaw();
         switch ((MinemenDashModule.Mode)this.ref.getEnum()) {
            case REF:
               if (GuiComponent15.matches(player2)) {
                  dVal = GuiComponent15.computeFloat(player2);
               }
            case REFAlt:
            default:
               break;
            case REFNext:
               LivingEntity living = KillAuraModule.livingEntity;
               if (living != null && living.isAlive()) {
                  double dVal2 = living.getX() - player2.getX();
                  double dVal3 = living.getZ() - player2.getZ();
                  if (dVal2 * dVal2 + dVal3 * dVal3 > 1.0E-6) {
                     dVal = Math.toDegrees(Math.atan2(dVal3, dVal2)) - 90.0;
                  }
               }
         }

         double dVal4 = Math.toRadians(dVal);
         this.value = -Math.sin(dVal4);
         this.valueAlt = Math.cos(dVal4);
         this.count = this.refNext.getInt();
      }
   }

   @KuroEvent6
   public void apply(CfgComponent8 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 == null || this.mc.world == null || player2.hasVehicle() || player2.isSpectator()) {
         this.applyExt(false);
      } else if (this.count <= 0) {
         this.applyExt(false);
      } else {
         this.count--;
         Vec3d vec = player2.getVelocity();
         player2.setVelocity(this.value * this.refAlt.getDoubleMain(), vec.y, this.valueAlt * this.refAlt.getDoubleMain());
         if (this.count == 0) {
            this.applyExt(false);
         }
      }
   }

   public enum Mode {
      REF,
      REFAlt,
      REFNext;
   }
}
