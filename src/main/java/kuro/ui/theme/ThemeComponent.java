package kuro.ui.theme;

import kuro.render.draw.DrawComponent9;

public final class ThemeComponent {
   public static void apply(ThemeComponent12 arg, double d) {
      if (ThemeComponent15.aki.getSub() == arg) {
         DrawComponent9.apply(arg.value - 3.0, arg.valueAlt - 3.0, arg.RG + 6.0, arg.valueNext + 6.0, d > 0.0 ? d + 3.0 : 0.0, 1.0, ThemeComponent23.getNext());
      }
   }
}
