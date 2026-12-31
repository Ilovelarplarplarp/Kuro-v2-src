package kuro.module.movement;

import kuro.core.cfg.CfgComponent2;
import kuro.core.world.WorldComponent10;
import kuro.event.KuroEvent6;
import kuro.render.gui.GuiComponent12;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

public final class MinemenNoFallModule extends MovementComponent {
   public final WorldComponent10 ref = new WorldComponent10("Min Fall", "Blocks you must have fallen before the ground flag is faked", 2.0, 0.5, 10.0, 0.5);

   public MinemenNoFallModule() {
      super("Minemen NoFall", "Cancel fall damage, works with Minemen Disabler");
      this.apply(this.ref);
   }

   @KuroEvent6
   public void apply(CfgComponent2 arg) {
      if (arg.checkNext() && !arg.checkSub()) {
         if (arg.getPacket() instanceof PlayerMoveC2SPacket playerMoveC2SPacket && !playerMoveC2SPacket.isOnGround()) {
            ClientPlayerEntity player2 = this.mc.player;
            if (player2 != null && !player2.hasVehicle() && !player2.isGliding()) {
               if (!(player2.getVelocity().y >= 0.0) && !(player2.fallDistance < this.ref.getDoubleMain())) {
                  arg.check();
                  double dVal = playerMoveC2SPacket.getX(player2.getX());
                  double dVal2 = playerMoveC2SPacket.getY(player2.getY());
                  double dVal3 = playerMoveC2SPacket.getZ(player2.getZ());
                  float fVal = playerMoveC2SPacket.getYaw(player2.getYaw());
                  float fVal2 = playerMoveC2SPacket.getPitch(player2.getPitch());
                  if (playerMoveC2SPacket.changesPosition() && playerMoveC2SPacket.changesLook()) {
                     GuiComponent12.apply(dVal, dVal2, dVal3, fVal, fVal2, true);
                  } else if (playerMoveC2SPacket.changesPosition()) {
                     GuiComponent12.applyMain(dVal, dVal2, dVal3, true);
                  } else if (playerMoveC2SPacket.changesLook()) {
                     GuiComponent12.apply(fVal, fVal2, true);
                  } else {
                     GuiComponent12.applyNext(true);
                  }
               }
            }
         }
      }
   }
}
