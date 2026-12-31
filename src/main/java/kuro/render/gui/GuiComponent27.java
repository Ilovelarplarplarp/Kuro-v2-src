package kuro.render.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public final class GuiComponent27 {
   public static final String axL = "§f";

   public static void applyNext(String string) {
      applyMain("§f" + string);
   }

   public static void applyAlt(Text text) {
      apply(Text.literal("§f").append(text));
   }

   public static void apply(String string) {
      applyMain("§f§e" + string);
   }

   public static void applyAlt(String string) {
      applyMain("§f§c" + string);
   }

   public static void applyMain(String string) {
      apply(Text.literal(string));
   }

   public static void apply(Text text) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      if (minecraftClient.player != null) {
         minecraftClient.player.sendMessage(text, false);
      }
   }
}
