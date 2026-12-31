package kuro.command;

import java.util.Locale;
import kuro.core.id.IdComponent3;
import kuro.hud.widget.WidgetComponent4;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent27;
import kuro.render.gui.GuiComponent3;
import kuro.ui.notify.NotifyComponent;
import kuro.util.text.TextComponent2;

public final class CommandComponent7 extends TextComponent2 {
   public CommandComponent7() {
      super("bind", "Bind a module to a key", ".bind <module> <key|none>", "b");
   }

   @Override
   public void apply(String[] strings) {
      if (strings.length < 3) {
         GuiComponent27.apply("Usage: " + this.getTextNext());
      } else {
         String str = formatText(strings, 1, strings.length - 1);
         RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(str);
         if (registryComponent4 == null) {
            GuiComponent27.applyAlt("Module not found: " + str);
         } else {
            String str2 = strings[strings.length - 1].toUpperCase(Locale.ROOT);
            if (!str2.equals("NONE") && !str2.equals("0") && !str2.equals("-1")) {
               int num = GuiComponent3.computeInt(str2);
               if (num == -1) {
                  GuiComponent27.applyAlt("Unknown key: " + strings[strings.length - 1]);
               } else {
                  registryComponent4.applyMain(num);
                  if ("ClickGUI".equalsIgnoreCase(registryComponent4.getTextNext())) {
                     IdComponent3.updateAlt();
                  }

                  WidgetComponent4.get().update_10();
                  NotifyComponent.apply("Keybind", "Bound " + registryComponent4.getTextNext() + " to " + GuiComponent3.formatText(num), NotifyComponent.Mode.BU);
               }
            } else {
               registryComponent4.applyMain(-1);
               if ("ClickGUI".equalsIgnoreCase(registryComponent4.getTextNext())) {
                  IdComponent3.updateAlt();
               }

               WidgetComponent4.get().update_10();
               NotifyComponent.apply("Keybind", "Unbound " + registryComponent4.getTextNext(), NotifyComponent.Mode.BT);
            }
         }
      }
   }
}
