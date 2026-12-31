package kuro.ui.screen;

import java.util.Locale;
import kuro.core.world.WorldComponent;

public final class ScreenComponent22 {
   public static final int adj = -1;

   public static String formatText(int i) {
      return WorldComponent.formatText(i).toUpperCase(Locale.ROOT);
   }

   public static boolean matches(int i) {
      return i > 1;
   }

   public static int computeInt(int i) {
      return 1000 + i;
   }
}
