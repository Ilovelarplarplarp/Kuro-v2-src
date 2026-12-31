package kuro.command;

import java.util.Arrays;
import kuro.render.gui.GuiComponent27;
import kuro.util.text.TextComponent;
import kuro.util.text.TextComponent2;
import net.minecraft.client.MinecraftClient;

public final class CommandComponent4 extends TextComponent2 {
   public static final MinecraftClient MC = MinecraftClient.getInstance();

   public CommandComponent4() {
      super("say", "Send a chat message or server command bypassing client prefix", ".say <message>");
   }

   @Override
   public void apply(String[] strings) {
      if (strings.length < 2) {
         GuiComponent27.apply("Usage: " + this.getTextNext());
      } else if (MC.player != null && MC.player.networkHandler != null) {
         String str = String.join(" ", Arrays.copyOfRange(strings, 1, strings.length));
         TextComponent.REF.apply(true);

         try {
            if (str.startsWith("/")) {
               MC.player.networkHandler.sendChatCommand(str.substring(1));
            } else {
               MC.player.networkHandler.sendChatMessage(str);
            }
         } finally {
            TextComponent.REF.apply(false);
         }
      }
   }
}
