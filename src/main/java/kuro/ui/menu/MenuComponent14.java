package kuro.ui.menu;

import java.util.Locale;

public final class MenuComponent14 {
   public static final String UH = "kuroplus.license.expires";

   public static String getText() {
      String str = System.getProperty("kuroplus.license.expires");
      if (str != null && !str.isBlank()) {
         long longVal;
         try {
            longVal = Long.parseLong(str.trim());
         } catch (NumberFormatException numberFormatException) {
            return "--:--:--";
         }

         return longVal <= 0L ? "Lifetime" : formatText(longVal - System.currentTimeMillis() / 1000L);
      } else {
         return "--:--:--";
      }
   }

   public static String formatText(long l) {
      if (l <= 0L) {
         return "Expired";
      }

      long longVal = l / 86400L;
      long longVal2 = l % 86400L / 3600L;
      long longVal3 = l % 3600L / 60L;
      long longVal4 = l % 60L;
      String str = String.format(Locale.ROOT, "%02d:%02d:%02d", longVal2, longVal3, longVal4);
      return longVal > 0L ? longVal + "d " + str : str;
   }
}
