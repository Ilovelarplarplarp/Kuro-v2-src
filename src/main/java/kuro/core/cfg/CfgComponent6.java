package kuro.core.cfg;

import kuro.event.Event;
import net.minecraft.util.PlayerInput;

public class CfgComponent6 extends Event {
   public PlayerInput playerInput;

   public CfgComponent6(PlayerInput playerInput) {
      this.playerInput = playerInput;
   }

   public PlayerInput getPlayerInput() {
      return this.playerInput;
   }

   public void apply(PlayerInput playerInput) {
      this.playerInput = playerInput;
   }
}
