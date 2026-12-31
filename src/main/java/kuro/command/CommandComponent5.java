package kuro.command;

import java.util.ArrayList;
import kuro.core.ref.RefComponent;
import kuro.hud.widget.WidgetComponent4;
import kuro.render.gui.GuiComponent27;
import kuro.ui.notify.NotifyComponent;
import kuro.util.text.TextComponent2;

public final class CommandComponent5 extends TextComponent2 {
   public CommandComponent5() {
      super("friend", "Manage the friend list", ".friend <add|remove|list|clear> [name]", "friends");
   }

   @Override
   public void apply(String[] strings) {
      if (strings.length < 2) {
         GuiComponent27.apply("Usage: " + this.getTextNext());
      } else {
         String str = strings[1].toLowerCase();
         switch (str) {
            case "add":
               if (strings.length < 3) {
                  GuiComponent27.apply("Usage: .friend add <name>");
                  return;
               }

               String str2 = strings[2];
               RefComponent.REF.applyAlt(str2);
               WidgetComponent4.get().updateMain();
               NotifyComponent.apply("Friends", "Added " + str2, NotifyComponent.Mode.BU);
               break;
            case "remove":
            case "del":
            case "delete":
               if (strings.length < 3) {
                  GuiComponent27.apply("Usage: .friend remove <name>");
                  return;
               }

               String str3 = strings[2];
               RefComponent.REF.apply(str3);
               WidgetComponent4.get().updateMain();
               NotifyComponent.apply("Friends", "Removed " + str3, NotifyComponent.Mode.BT);
               break;
            case "list":
               ArrayList list = new ArrayList<>(RefComponent.REF.getSet());
               if (list.isEmpty()) {
                  GuiComponent27.applyNext("Friend list is empty.");
               } else {
                  list.sort(String.CASE_INSENSITIVE_ORDER);
                  GuiComponent27.applyNext("Friends (" + list.size() + "): " + String.join(", ", list));
               }
               break;
            case "clear":
               RefComponent.REF.updateAlt();
               WidgetComponent4.get().updateMain();
               NotifyComponent.apply("Friends", "Friend list cleared", NotifyComponent.Mode.BV);
               break;
            default:
               GuiComponent27.apply("Usage: " + this.getTextNext());
         }
      }
   }
}
