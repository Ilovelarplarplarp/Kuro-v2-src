package kuro.render.gui;

import kuro.mixin.HandledScreenAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;

public final class GuiComponent18 {
   public static Screen getScreen() {
      return computeScreen(MinecraftClient.getInstance());
   }

   public static Screen computeScreen(MinecraftClient minecraftClient) {
      return minecraftClient == null ? null : minecraftClient.currentScreen;
   }

   public static boolean check() {
      return getScreen() != null;
   }

   public static boolean matches(MinecraftClient minecraftClient) {
      return computeScreen(minecraftClient) != null;
   }

   public static void apply(Screen screen) {
      apply(MinecraftClient.getInstance(), screen);
   }

   public static void apply(MinecraftClient minecraftClient, Screen screen) {
      if (minecraftClient != null) {
         minecraftClient.setScreen(screen);
      }
   }

   public static Slot computeSlot(HandledScreen<?> handledScreen) {
      return ((HandledScreenAccessor)handledScreen).getHoveredSlot();
   }
}
