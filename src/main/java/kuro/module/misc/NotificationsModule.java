package kuro.module.misc;

import kuro.core.io.Duration;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.ui.notify.NotifyComponent;

public final class NotificationsModule extends RegistryComponent4 {
   public NotificationsModule() {
      super("Notifications", "Shows on-screen notification popups for module toggles and client alerts", RegistryMode.REFExtra);
      Duration.apply(this);
      this.applyExt(true);
   }

   @Override
   public void updateAlt() {
      NotifyComponent.updateNext();
   }
}
