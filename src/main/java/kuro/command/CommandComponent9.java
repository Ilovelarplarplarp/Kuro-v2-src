package kuro.command;

import kuro.render.gui.GuiComponent27;
import kuro.util.text.TextComponent;
import kuro.util.text.TextComponent2;

public final class CommandComponent9 extends TextComponent2 {
   public CommandComponent9() {
      super("help", "Displays available client commands", ".help", "?");
   }

   @Override
   public void apply(String[] strings) {
      GuiComponent27.applyNext("Commands:");

      for (TextComponent2 textComponent2 : TextComponent.REF.getList()) {
         GuiComponent27.applyNext(" " + textComponent2.getTextNext() + " - " + textComponent2.getText());
      }
   }
}
