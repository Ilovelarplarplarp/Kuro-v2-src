package kuro.command;

import java.nio.file.Files;
import java.nio.file.Path;
import kuro.render.gl.GlComponent4;
import kuro.ui.notify.NotifyComponent;
import kuro.util.text.TextComponent2;
import net.minecraft.client.MinecraftClient;

public final class CommandComponent8 extends TextComponent2 {
   public CommandComponent8() {
      super("swordbot", "Open the folder with the sword bot's fight logs", ".swordbot logs");
   }

   @Override
   public void apply(String[] strings) {
      Path filePath = MinecraftClient.getInstance().runDirectory.toPath().resolve("kuroplus");
      if (!Files.isDirectory(filePath)) {
         NotifyComponent.apply("Sword Bot", "No fight logs yet: turn on Fight Recorder and play a fight", NotifyComponent.Mode.BV);
      } else {
         GlComponent4.apply(filePath);
      }
   }
}
