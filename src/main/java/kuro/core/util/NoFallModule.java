package kuro.core.util;

import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerAbilities;

public final class NoFallModule extends RegistryComponent4 {
   public NoFallModule() {
      super("NoFall", "Prevents fall damage", RegistryMode.REFNext);
   }

   public boolean matches(ClientPlayerEntity clientPlayerEntity) {
      if (this.check_36() && !(clientPlayerEntity.getVelocity().y >= 0.0) && !clientPlayerEntity.isGliding() && !clientPlayerEntity.hasVehicle()) {
         PlayerAbilities playerAbilities = clientPlayerEntity.getAbilities();
         if (playerAbilities.flying && playerAbilities.allowFlying) {
            return false;
         }

         UtilComponent utilComponent = RegistryComponent.REF.compute(UtilComponent.class);
         return utilComponent != null && utilComponent.matches(clientPlayerEntity) ? true : !playerAbilities.flying && clientPlayerEntity.fallDistance >= 2.5;
      } else {
         return false;
      }
   }
}
