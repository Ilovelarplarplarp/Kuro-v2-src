package kuro.core.data;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;

public final class DataComponent10 {
   public static boolean matches(ClientPlayerEntity clientPlayerEntity, PlayerInput playerInput, boolean bl) {
      if (clientPlayerEntity == null || playerInput == null || clientPlayerEntity.isSprinting()) {
         return false;
      }

      if (!matches(playerInput)) {
         return false;
      }

      if (!clientPlayerEntity.canSprintAsVehicle()) {
         return false;
      }

      if (clientPlayerEntity.isGliding() && !clientPlayerEntity.isSubmergedInWater()) {
         return false;
      }

      clientPlayerEntity.setSprinting(true);
      return true;
   }

   public static boolean matches(PlayerInput playerInput) {
      return playerInput.forward() != playerInput.backward() || playerInput.left() != playerInput.right();
   }
}
