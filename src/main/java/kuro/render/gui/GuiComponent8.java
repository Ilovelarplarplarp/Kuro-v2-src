package kuro.render.gui;

import net.minecraft.util.Formatting;

public final class GuiComponent8 {
   public static String formatText(String string) {
      if (string != null && !string.isEmpty()) {
         String str = Formatting.strip(string);
         StringBuilder sb = new StringBuilder(str.length());

         for (int num = 0; num < str.length(); num++) {
            char ch = str.charAt(num);
            if (ch >= ' ' && ch != 127) {
               sb.append(ch);
            }
         }

         return sb.toString().trim();
      } else {
         return "";
      }
   }
}
