package kuro.module.movement;

import kuro.core.cfg.CfgComponent9;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.attribute.EntityAttributes;

public final class MinemenHighJumpModule extends MovementComponent {
   public final WorldComponent10 ref = new WorldComponent10(
      "Jump Strength", "Upward motion of a jump (vanilla is 0.42, about 1.25 blocks)", 0.8, 0.42, 2.0, 0.02
   );
   public final MovementComponent2 refAlt = new MovementComponent2(EntityAttributes.JUMP_STRENGTH);

   public MinemenHighJumpModule() {
      super("Minemen High Jump", "Jump much higher, works with Minemen Disabler");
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
