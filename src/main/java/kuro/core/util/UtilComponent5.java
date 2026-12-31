package kuro.core.util;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent8;
import kuro.event.KuroEvent6;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Box;

public final class UtilComponent5 extends RegistryComponent4 {
   public final WorldComponent10 ref = new WorldComponent10("Margin", "How far inside the edge to jump, in hundredths of a block", 12.0, 0.0, 40.0, 1.0);
   public final WorldComponent8 refAlt = new WorldComponent8("Require Sprint", "Only jump while sprinting", true);

   public UtilComponent5() {
      super("Parkour", "Jumps at block edges so you keep your sprint", RegistryMode.REFNext);
      this.apply(this.ref, this.refAlt);
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (arg.checkNext() && this.check_36()) {
         ClientPlayerEntity player2 = this.mc.player;
         if (player2 != null && this.mc.world != null) {
            if (player2.isOnGround() && !player2.isInSneakingPose() && !player2.isUsingItem()) {
               if (!this.refAlt.getBoolean() || player2.isSprinting()) {
                  if (!this.mc.options.jumpKey.isPressed()) {
                     double dVal = this.ref.getDoubleMain() / 100.0;
                     Box box = player2.getBoundingBox().offset(0.0, -0.5, 0.0).expand(-dVal, 0.0, -dVal);
                     if (!this.mc.world.getBlockCollisions(player2, box).iterator().hasNext()) {
                        this.mc.options.jumpKey.setPressed(true);
                     }
                  }
               }
            }
         }
      }
   }
}
