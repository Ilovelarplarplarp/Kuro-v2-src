package kuro.command;

import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent27;
import kuro.util.text.TextComponent2;

public final class CommandComponent6 extends TextComponent2 {
   public CommandComponent6() {
      super("toggle", "Toggle a module on or off", ".toggle <module>", "t");
   }

   @Override
   public void apply(String[] strings) {
      if (strings.length < 2) {
         GuiComponent27.apply("Usage: " + this.getTextNext());
      } else {
         String str = formatText(strings, 1, strings.length);
         RegistryComponent4 registryComponent4 = RegistryComponent.REF.compute(str);
         if (registryComponent4 == null) {
            GuiComponent27.applyAlt("Module not found: " + str);
         } else {
            registryComponent4.updateAux();
         }
      }
   }
}
