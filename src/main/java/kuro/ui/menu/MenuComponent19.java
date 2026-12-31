package kuro.ui.menu;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class MenuComponent19 {
   public static final int Us = 11;

   public static void apply(DrawContext drawContext, int i, int j, boolean bl, boolean bl2) {
      if (bl || bl2) {
         drawContext.fill(i, j, i + 11, j + 11, -1610612736);
         drawContext.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, "★", i + 2, j + 2, bl ? -14275 : -1711276033);
      }
   }

   public static boolean matches(double d, double e, int i, int j) {
      return d >= i && d < i + 11 && e >= j && e < j + 11;
   }
}
