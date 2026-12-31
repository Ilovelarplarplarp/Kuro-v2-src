package kuro.module.misc;

import kuro.core.world.WorldComponent5;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.MinecraftClient;

public final class AutoTextModule extends RegistryComponent4 {
   public final WorldComponent5 ref = new WorldComponent5("Text", "hehe");

   public AutoTextModule() {
      super("Auto Text", "Sends a message when toggled on", RegistryMode.REFExtra);
      this.apply(this.ref);
   }

   @Override
   public void update() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.getNetworkHandler() == null) {
         this.applyExt(false);
      } else {
         String str = this.ref.getText();
         if (str == null) {
            str = "";
         }

         str = str.strip();
         if (str.length() > 256) {
            str = str.substring(0, 256);
         }

         if (str.isEmpty()) {
            this.applyExt(false);
         } else {
            if (str.startsWith("/")) {
               minecraftClient.getNetworkHandler().sendChatCommand(str.substring(1));
            } else {
               minecraftClient.getNetworkHandler().sendChatMessage(str);
            }

            this.applyExt(false);
         }
      }
   }
}
