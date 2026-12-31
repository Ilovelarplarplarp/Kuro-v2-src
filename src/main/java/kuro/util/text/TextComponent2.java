package kuro.util.text;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public abstract class TextComponent2 {
   public final String text;
   public final String textAlt;
   public final String textNext;
   public final List<String> list;

   public TextComponent2(String string, String string2, String string3, String... strings) {
      this.text = string;
      this.textAlt = string2;
      this.textNext = string3;
      this.list = strings.length == 0 ? Collections.emptyList() : Arrays.asList(strings);
   }

   public static String formatText(String[] strings, int i, int j) {
      String str = String.join(" ", Arrays.copyOfRange(strings, i, j)).trim();
      if (str.length() > 1 && (str.startsWith("\"") && str.endsWith("\"") || str.startsWith("'") && str.endsWith("'"))) {
         str = str.substring(1, str.length() - 1);
      }

      return str;
   }

   public abstract void apply(String[] strings);

   public List<String> computeList(String[] strings) {
      return Collections.emptyList();
   }

   public String getTextAlt() {
      return this.text;
   }

   public String getText() {
      return this.textAlt;
   }

   public String getTextNext() {
      return this.textNext;
   }

   public List<String> getList() {
      return this.list;
   }

   public boolean matches(String string) {
      if (this.text.equalsIgnoreCase(string)) {
         return true;
      }

      for (String str : this.list) {
         if (str.equalsIgnoreCase(string)) {
            return true;
         }
      }

      return false;
   }
}
