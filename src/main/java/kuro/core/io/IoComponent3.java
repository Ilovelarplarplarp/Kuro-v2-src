package kuro.core.io;

import java.util.List;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.module.registry.RegistryComponent4;
import kuro.render.gui.GuiComponent18;
import kuro.ui.screen.ScreenScreen2;

public final class IoComponent3 {
   public static final WorldComponent12 REF = new WorldComponent12(
      "Theme",
      "GUI color theme",
      "Larp",
      List.of("Larp", "Purple", "Classic", "Midnight", "Emerald", "Crimson", "Cyan", "Sakura", "Cyberpunk", "Rainbow", "Custom")
   );
   public static final WorldComponent12 REFAlt = new WorldComponent12(
      "Background", "Background effect behind ClickGUI", "Dim", List.of("Dim", "Blur", "Liquid Glass", "None")
   );
   public static final WorldComponent12 REFNext = new WorldComponent12(
      "Config Screen", "Side keeps the quick panel beside modules; Dock uses only the large config screen", "Side", List.of("Side", "Dock")
   );
   public static final WorldComponent12 REFMain = new WorldComponent12("Corners", "Panel corner rounding", "Rounded", List.of("Rounded", "Sharp"));
   public static final WorldComponent10 REFSub = new WorldComponent10("Transparency", "How see-through the panels are", 0.1, 1.0, 0.85, 0.05);
   public static final WorldComponent12 REFExtra = new WorldComponent12("Header Height", "Slim (15px)", "Slim (15px)", "Standard (18px)", "Tall (22px)");
   public static final WorldComponent12 REFCore = new WorldComponent12("Module Height", "Slim (14px)", "Slim (14px)", "Standard (16px)", "Tall (18px)");
   public static final WorldComponent8 REFAux = new WorldComponent8("Show Counters", true);
   public static final WorldComponent6 REF_8 = new WorldComponent6("Header Colour", -15461346);
   public static final WorldComponent6 REF_9 = new WorldComponent6("Font Colour", -1);
   public static final WorldComponent6 REF_10 = new WorldComponent6("Accent Colour", -50373);
   public static final WorldComponent10 REF_11 = new WorldComponent10("Scale", "GUI scale multiplier", 0.7, 1.3, 1.0, 0.05);
   public static final WorldComponent8 REF_12 = new WorldComponent8("Reset Positions", "Puts all panels back to their default spots (auto-disables)", false);
   public static final WorldComponent8 REF_13 = new WorldComponent8("HUD Editor", "Opens the drag and drop HUD editor (auto-disables)", false);

   public static List<WorldComponent9<?>> getList() {
      return List.of(REF, REFAlt, REFNext, REFMain, REFSub, REFExtra, REFCore, REFAux, REF_8, REF_9, REF_10, REF_11, REF_12, REF_13);
   }

   public static void apply(RegistryComponent4 arg) {
      arg.applyAlt(REF, REFAlt, REFNext, REFMain, REFSub, REFExtra, REFCore, REFAux, REF_8, REF_9, REF_10, REF_11, REF_12, REF_13);
   }

   static {
      REF_8.compute(() -> REF.matches("Custom"));
      REF_9.compute(() -> REF.matches("Custom"));
      REF_10.compute(() -> REF.matches("Custom"));
      REF_12.computeAlt(boolean_ -> {
         if (Boolean.TRUE.equals(boolean_)) {
            REF_12.apply(false);
         }
      });
      REF_13.computeAlt(boolean_ -> {
         if (Boolean.TRUE.equals(boolean_)) {
            GuiComponent18.apply(new ScreenScreen2());
            REF_13.apply(false);
         }
      });
   }
}
