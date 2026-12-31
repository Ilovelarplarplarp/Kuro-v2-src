package kuro.module.registry;

import dev.kuroplus.api.GameplayService;
import dev.kuroplus.api.LicenseGate;

public final class RegistryComponent2 {
   public static GameplayService gameplayService;
   public static LicenseGate licenseGate;

   public static void apply(GameplayService gameplayService, LicenseGate licenseGate) {
      RegistryComponent2.gameplayService = gameplayService;
      RegistryComponent2.licenseGate = licenseGate;
   }

   public static GameplayService getGameplayService() {
      return licenseGate != null && licenseGate.permitted() ? gameplayService : null;
   }
}
