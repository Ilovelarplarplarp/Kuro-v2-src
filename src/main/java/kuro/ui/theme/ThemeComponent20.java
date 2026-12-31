package kuro.ui.theme;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import kuro.hud.widget.WidgetComponent3;
import kuro.hud.widget.WidgetComponent4;

public final class ThemeComponent20 {
   public static WidgetComponent4 get() {
      return WidgetComponent4.get();
   }

   public static String getText() {
      return get().getTextMain();
   }

   public static List<String> getList() {
      ArrayList list = new ArrayList<>(get().getList());
      if (!list.contains(getText())) {
         list.add(0, getText());
      }

      return list;
   }

   public static void apply(String string) {
      if (!string.equals(getText())) {
         get().matches(getText());
         if (!get().matchesSub(string)) {
            get().matchesExtra(string);
         }

         get().updateEx();
      }
   }

   public static String formatText(String string) {
      String str = WidgetComponent3.formatText(string.trim().isEmpty() ? "config" : string.trim());
      String str2 = str;
      List list = getList();

      for (int num = 2; list.contains(str2); num++) {
         str2 = str + "-" + num;
      }

      get().matches(getText());
      get().matches(str2);
      get().updateEx();
      return str2;
   }

   public static String formatText(String string, String string2) {
      get().matches(getText());
      String str = get().formatText(string, string2);
      if (str == null) {
         return null;
      }

      int num = -2080864481 ^ -602268559;

      label19:
      while (true) {
         switch (num) {
            case -1108526143:
            default:
               break label19;
            case 1608686446:
               if (!get().matchesSub(str)) {
                  get().matchesExtra(str);
                  break label19;
               }

               num = 1655317399 - -1531123754;
         }
      }

      get().updateEx();
      return str;
   }

   public static void applyAlt(String string) {
      boolean flag = string.equals(getText());
      get().matchesMain(string);
      if (flag) {
         ArrayList list = new ArrayList<>(get().getList());
         if (list.isEmpty()) {
            get().matches("default");
         } else {
            get().matchesSub((String)list.get(0));
         }
      }

      get().updateEx();
   }

   public static JsonObject getJsonObject() {
      JsonObject jsonObject;
      label19: {
         jsonObject = get().getJsonObjectAlt();
         int num;
         if (jsonObject.has("clickgui")) {
            if (!jsonObject.get("clickgui").isJsonObject()) {
               break label19;
            }

            num = 360134025 + 1691083294;
         } else {
            num = -571968202 ^ -628585863;
         }

         switch (num) {
            case 123797327:
            default:
               break;
            case 2051217319:
               return jsonObject.getAsJsonObject("clickgui");
         }
      }

      jsonObject.add("clickgui", new JsonObject());
      return jsonObject.getAsJsonObject("clickgui");
   }

   public static double computeDouble(String string, double d) {
      JsonObject jsonObject = getJsonObject();
      return jsonObject.has(string) ? jsonObject.get(string).getAsDouble() : d;
   }

   public static void apply(String string, Number number) {
      getJsonObject().addProperty(string, number);
      ThemeComponent6.update();
   }

   public static void apply(String string, boolean bl) {
      getJsonObject().addProperty(string, bl);
      ThemeComponent6.update();
   }

   public static boolean matches(String string, boolean bl) {
      JsonObject jsonObject = getJsonObject();
      return jsonObject.has(string) ? jsonObject.get(string).getAsBoolean() : bl;
   }
}
