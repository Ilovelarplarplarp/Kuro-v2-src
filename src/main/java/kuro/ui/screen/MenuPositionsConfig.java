package kuro.ui.screen;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import kuro.hud.widget.WidgetComponent4;
import kuro.render.gui.DebugModule;

public final class MenuPositionsConfig {
   public static Path getPath() {
      return WidgetComponent4.get().getAlt().getPathAux().resolve("menu_positions.json");
   }

   public static boolean matches(List<ScreenComponent21> list, int i, int j) {
      if (!Files.exists(getPath())) {
         return false;
      }

      boolean flag = false;

      try {
         JsonObject jsonObject = JsonParser.parseString(Files.readString(getPath())).getAsJsonObject();

         for (ScreenComponent21 screenComponent21 : list) {
            if (jsonObject.has(screenComponent21.afY)) {
               try {
                  JsonObject jsonObject2 = jsonObject.getAsJsonObject(screenComponent21.afY);
                  float fVal = jsonObject2.get("x").getAsFloat();
                  float fVal2 = jsonObject2.get("y").getAsFloat();
                  if (Float.isFinite(fVal) && Float.isFinite(fVal2)) {
                     screenComponent21.count = Math.clamp(Math.round(fVal * i), 0, Math.max(0, i - 150));
                     screenComponent21.countAlt = Math.clamp(Math.round(fVal2 * j), 0, Math.max(0, j - 42));
                     flag = true;
                  }
               } catch (RuntimeException err) {
               }
            }
         }
      } catch (Exception err2) {
         DebugModule.apply("Could not restore menu positions", err2);
      }

      return flag;
   }

   public static void apply(List<ScreenComponent21> list, int i, int j) {
      if (i > 0 && j > 0) {
         JsonObject jsonObject = new JsonObject();

         for (ScreenComponent21 screenComponent21 : list) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("x", (float)screenComponent21.count / i);
            jsonObject2.addProperty("y", (float)screenComponent21.countAlt / j);
            jsonObject.add(screenComponent21.afY, jsonObject2);
         }

         try {
            WidgetComponent4.get().apply(getPath(), jsonObject.toString(), System.currentTimeMillis());
         } catch (Exception err) {
            DebugModule.apply("Could not save menu positions", err);
         }
      }
   }
}
