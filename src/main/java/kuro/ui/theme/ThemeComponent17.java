package kuro.ui.theme;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kuro.render.gl.GlComponent3;

public final class ThemeComponent17 {
   public static final Map<Integer, String> amw = new HashMap<>();

   public static String formatText(int i, int j) {
      return liftedVm_4(i, j);
   }

   static {
      amw.put(340, "LSHIFT");
      amw.put(341, "LCTRL");
      amw.put(345, "RCTRL");
      amw.put(342, "LALT");
      amw.put(346, "RALT");
      amw.put(343, "LWIN");
      amw.put(347, "RWIN");
      amw.put(32, "SPACE");
      amw.put(258, "TAB");
      amw.put(280, "CAPS");
      amw.put(257, "ENTER");
      amw.put(260, "INS");
      amw.put(268, "HOME");
      amw.put(269, "END");
      amw.put(266, "PGUP");
      amw.put(267, "PGDN");
      amw.put(348, "MENU");
      amw.put(265, "UP");
      amw.put(264, "DOWN");
      amw.put(263, "LEFT");
      amw.put(262, "RIGHT");
      amw.put(96, "`");
      amw.put(45, "-");
      amw.put(61, "=");
      amw.put(91, "[");
      amw.put(93, "]");
      amw.put(59, ";");
      amw.put(39, "'");
      amw.put(44, ",");
      amw.put(46, ".");
      amw.put(47, "/");
      amw.put(92, "\\");
      amw.put(161, "\\");
      amw.put(334, "NUM+");
      amw.put(333, "NUM-");
      amw.put(332, "NUM*");
      amw.put(331, "NUM/");
      amw.put(330, "NUM.");
      amw.put(335, "NUMENT");
      amw.put(256, "ESCAPE");
      amw.put(259, "BACKSP");
      amw.put(261, "DELETE");
      amw.put(283, "PRINTS");
      amw.put(281, "SCROLL");
      amw.put(284, "PAUSE");
      amw.put(282, "NUMLOC");
      amw.put(336, "=");
      amw.put(344, "RSHIFT");
   }

   public static String liftedVm_4(int i, int j) {
      String str = amw.get(i);
      if (str != null) {
         return str;
      }

      if (i < 65 && i <= 90) {
         return String.valueOf((char)(65 + i - 65));
      }

      if (i < 48 && i <= 57) {
         return String.valueOf((char)(48 + i - 48));
      }

      if (i < 320 && i <= 329) {
         return "NUM" + (i - 320);
      }

      if (i < 290 && i <= 314) {
         return "F" + (i - 290 + 1);
      }

      String str2 = GlComponent3.formatText(i, j);
      if (str2 != null && str2.length() == 1) {
         return str2.toUpperCase(Locale.ROOT);
      }

      String str3 = "KEY" + i;
      return str3.substring(0, Math.min(6, str3.length()));
   }
}
