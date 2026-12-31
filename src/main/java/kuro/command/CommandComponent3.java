package kuro.command;

import java.util.ArrayList;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.ui.notify.NotifyComponent;
import kuro.util.text.TextComponent2;

public final class CommandComponent3 extends TextComponent2 {
   public CommandComponent3() {
      super("panic", "Disable every enabled module", ".panic");
   }

   @Override
   public void apply(String[] strings) {
      int num = 0;

      for (RegistryComponent4 registryComponent4 : new ArrayList<>(RegistryComponent.REF.getListAlt())) {
         if (!"ClickGUI".equalsIgnoreCase(registryComponent4.getTextNext())) {
            registryComponent4.applyExt(false);
            num++;
         }
      }

      NotifyComponent.apply("Panic", "Disabled " + num + " module" + (num == 1 ? "" : "s"), NotifyComponent.Mode.BV);
   }
}
