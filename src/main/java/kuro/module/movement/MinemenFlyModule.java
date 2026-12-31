package kuro.module.movement;

import kuro.core.cfg.CfgComponent8;
import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.GuiComponent15;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;

public final class MinemenFlyModule extends RegistryComponent4 {
   public static final double VALUE = 0.35;
   public static final double VALUEAlt = 0.5;
   public final WorldComponent10 ref = new WorldComponent10("Speed", "Horizontal blocks per tick (0.85 is about 17 blocks/s)", 0.85, 0.1, 3.0, 0.05);
   public final WorldComponent10 refAlt = new WorldComponent10("Vertical Speed", "Up (space) and down (shift) blocks per tick", 0.6, 0.1, 2.0, 0.05);
   public double value;
   public double valueAlt;
   public float amount;

   public MinemenFlyModule() {
      super("Minemen Fly", "Smooth flight that works with Minemen Disabler", RegistryMode.REF_11);
      this.apply(this.ref, this.refAlt);
   }

   @Override
   public void update() {
      this.value = 0.0;
      this.valueAlt = 0.0;
      this.amount = this.mc.player != null ? this.mc.player.getYaw() : 0.0F;
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      MovementComponent3.apply(this);
   }

   @KuroEvent6
   public void apply(CfgComponent8 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (player2 != null && this.mc.world != null && !player2.hasVehicle() && !player2.isSpectator()) {
         PlayerInput playerInput2 = player2.input.playerInput;
         if (GuiComponent15.matches(player2)) {
            this.amount = GuiComponent15.computeFloat(player2);
            this.value = this.value + (this.ref.getDoubleMain() - this.value) * 0.35;
         } else {
            this.value *= 0.65;
            if (this.value < 0.005) {
               this.value = 0.0;
            }
         }

         double dVal = Math.toRadians(this.amount);
         double dVal2 = 0.0;
         if (playerInput2.jump()) {
            dVal2 = this.refAlt.getDoubleMain();
         } else if (playerInput2.sneak()) {
            dVal2 = -this.refAlt.getDoubleMain();
         }

         this.valueAlt = this.valueAlt + (dVal2 - this.valueAlt) * 0.5;
         if (dVal2 == 0.0 && Math.abs(this.valueAlt) < 0.01) {
            this.valueAlt = 0.0;
         }

         player2.setVelocity(-Math.sin(dVal) * this.value, this.valueAlt, Math.cos(dVal) * this.value);
      }
   }
}
