package kuro.ui.widget;

import net.minecraft.client.MinecraftClient;

public final class WidgetComponent5 {
   public static String getText() {
      String str = MinecraftClient.getInstance().keyboard.getClipboard();
      return str != null ? str : "";
   }

   public static String formatText(int i) {
      String str = getText();
      StringBuilder sb = new StringBuilder(str.length());

      for (int num = 0; num < str.length(); num++) {
         char ch = str.charAt(num);
         if (ch == '\r' || ch == '\n' || ch == '\t') {
            sb.append(' ');
         } else if (ch >= ' ' && ch != 127) {
            sb.append(ch);
         }
      }

      return i > 0 && sb.length() > i ? sb.substring(0, i) : sb.toString();
   }

   public static void apply(String string) {
      MinecraftClient.getInstance().keyboard.setClipboard(string != null ? string : "");
   }
}
