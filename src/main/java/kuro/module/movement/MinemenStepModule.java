package kuro.module.movement;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.attribute.EntityAttributes;

public final class MinemenStepModule extends MovementComponent {
   public final WorldComponent10 ref = new WorldComponent10(
      "Height", "Blocks you climb instantly when you walk into a ledge (vanilla is 0.6)", 1.5, 0.6, 10.0, 0.1
   );
   public final MovementComponent2 refAlt = new MovementComponent2(EntityAttributes.STEP_HEIGHT);

   public MinemenStepModule() {
      super("Minemen Step", "Walk straight up ledges, works with Minemen Disabler");
      this.apply(this.ref);
   }

   public void updateNext() {
      this.refAlt.update();
   }

   @KuroEvent6
   public void applyAlt(CfgComponent9 arg) {
      ClientPlayerEntity player2 = this.mc.player;
      if (arg.checkNext() && player2 != null) {
         this.refAlt.apply(player2, this.ref.getDoubleMain());
      }
   }
}
