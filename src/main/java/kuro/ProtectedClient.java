package kuro;

import dev.kuroplus.api.ClientCore;
import dev.kuroplus.api.GameplayService;
import dev.kuroplus.api.LicenseGate;
import dev.kuroplus.api.ProfileSetup;
import dev.kuroplus.api.ThemeCatalog;
import java.util.Map;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent5;
import kuro.hud.HudComponent2;
import kuro.module.registry.RegistryComponent;
import kuro.ui.screen.RegionmapModule;
import kuro.ui.theme.ThemeComponent23;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import org.slf4j.LoggerFactory;

public final class ProtectedClient implements ClientCore {
   public void initialize(String string, String string2) {
      throw new IllegalStateException("Protected core requires bootstrap authorization");
   }

   public void initialize(String string, String string2, Map<Integer, Integer> map) {
      throw new IllegalStateException("Protected core requires bootstrap authorization");
   }

   public void initialize(String string, String string2, LicenseGate licenseGate, Map<Integer, Integer> map) {
      liftedVm_5(this, string, string2, licenseGate, map);
   }

   public void initialize(String string, String string2, LicenseGate licenseGate, Map<Integer, Integer> map, ThemeCatalog themeCatalog) {
      liftedVm_6(this, string, string2, licenseGate, map, themeCatalog);
   }

   public void initialize(
      String string, String string2, LicenseGate licenseGate, Map<Integer, Integer> map, ThemeCatalog themeCatalog, ProfileSetup profileSetup
   ) {
      liftedVm_7(this, string, string2, licenseGate, map, themeCatalog, profileSetup);
   }

   public void initialize(
      String string,
      String string2,
      LicenseGate licenseGate,
      Map<Integer, Integer> map,
      ThemeCatalog themeCatalog,
      ProfileSetup profileSetup,
      GameplayService gameplayService
   ) {
      if (licenseGate != null && licenseGate.permitted()) {
         KuroEvent2.REF.apply(licenseGate);
         ThemeComponent23.apply(themeCatalog);
         HudComponent2.aiz.apply(string2 + " · " + string);
         RegionmapModule.applyAlt(string2 + " · " + string);
         KuroBootstrap2.getMain().apply(licenseGate, map, profileSetup, gameplayService);
         LoggerFactory.getLogger("KuroPlus").info("Initialized protected client with {} modules", RegistryComponent.REF.getList().size());
         ClientTickEvents.START_CLIENT_TICK.register((StartTick)minecraftClient -> KuroEvent5.updateSub());
         ClientTickEvents.END_CLIENT_TICK.register((EndTick)minecraftClient -> {
            KuroEvent5.updateAlt();
            KuroBootstrap2.getMain().update();
         });
      } else {
         throw new IllegalStateException("Protected core authorization is unavailable");
      }
   }

   public void shutdown() {
      KuroBootstrap2.getMain().shutdown();
   }

   public static void liftedVm_5(ProtectedClient protectedClient, String string, String string2, LicenseGate licenseGate, Map map) {
      protectedClient.initialize(string, string2, licenseGate, map, null);
   }

   public static void liftedVm_6(ProtectedClient protectedClient, String string, String string2, LicenseGate licenseGate, Map map, ThemeCatalog themeCatalog) {
      protectedClient.initialize(string, string2, licenseGate, map, themeCatalog, null);
   }

   public static void liftedVm_7(
      ProtectedClient protectedClient, String string, String string2, LicenseGate licenseGate, Map map, ThemeCatalog themeCatalog, ProfileSetup profileSetup
   ) {
      protectedClient.initialize(string, string2, licenseGate, map, themeCatalog, profileSetup, null);
   }
}
