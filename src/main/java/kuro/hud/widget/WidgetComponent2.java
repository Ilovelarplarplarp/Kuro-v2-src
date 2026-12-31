package kuro.hud.widget;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import kuro.core.world.WorldComponent;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;

public final class WidgetComponent2 {
   public static List<WidgetComponent2.Entry> computeList(String string, String string2) {
      JsonObject jsonObject2 = computeJsonObject(computePath(string));
      JsonObject jsonObject3 = computeJsonObject(computePath(string2));
      ArrayList list2 = new ArrayList();
      TreeSet treeSet = new TreeSet(jsonObject2.keySet());
      treeSet.addAll(jsonObject3.keySet());

      for (String str : (Iterable<String>)treeSet) {
         JsonObject jsonObject4 = computeJsonObject(jsonObject2, str);
         JsonObject jsonObject5 = computeJsonObject(jsonObject3, str);
         String str2 = formatText(str);
         apply(list2, str2, "On", formatTextAlt(jsonObject4, "enabled"), formatTextAlt(jsonObject5, "enabled"));
         apply(list2, str2, "Keybind", formatText(jsonObject4), formatText(jsonObject5));
         apply(list2, str2, "Hold", formatTextAlt(jsonObject4, "hold"), formatTextAlt(jsonObject5, "hold"));
         JsonObject jsonObject6 = computeJsonObject(jsonObject4, "settings");
         JsonObject jsonObject7 = computeJsonObject(jsonObject5, "settings");
         TreeSet treeSet2 = new TreeSet(jsonObject6.keySet());
         treeSet2.addAll(jsonObject7.keySet());

         for (String str3 : (Iterable<String>)treeSet2) {
            apply(list2, str2, str3, formatText(jsonObject6, str3), formatText(jsonObject7, str3));
         }
      }

      return list2;
   }

   public static void apply(List<WidgetComponent2.Entry> list, String string, String string2, String string3, String string4) {
      if (!string3.equals(string4)) {
         list.add(new WidgetComponent2.Entry(string, string2, string3, string4));
      }
   }

   public static Path computePath(String string) {
      return WidgetComponent4.get().getPathNext().resolve(WidgetComponent3.formatText(string) + ".json");
   }

   public static JsonObject computeJsonObject(Path path) {
      try {
         JsonObject jsonObject2 = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
         return computeJsonObject(jsonObject2, "modules");
      } catch (Exception err) {
         return new JsonObject();
      }
   }

   public static JsonObject computeJsonObject(JsonObject jsonObject, String string) {
      JsonElement jsonElement = jsonObject == null ? null : jsonObject.get(string);
      return jsonElement != null && jsonElement.isJsonObject() ? jsonElement.getAsJsonObject() : new JsonObject();
   }

   public static String formatTextAlt(JsonObject jsonObject, String string) {
      JsonElement jsonElement = jsonObject.get(string);
      return jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsBoolean() ? "yes" : "no";
   }

   public static String formatText(JsonObject jsonObject) {
      JsonElement jsonElement = jsonObject.get("key");
      int num = jsonElement != null && jsonElement.isJsonPrimitive() ? jsonElement.getAsInt() : -1;
      return WorldComponent.formatText(num);
   }

   public static String formatText(JsonObject jsonObject, String string) {
      JsonElement jsonElement = jsonObject.get(string);
      if (jsonElement != null && jsonElement.isJsonObject()) {
         JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("value");
         if (jsonElement2 == null) {
            return "default";
         } else if (jsonElement2.isJsonObject()) {
            JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
            return jsonObject2.has("min") && jsonObject2.has("max")
               ? formatText(jsonObject2.get("min").getAsDouble()) + " - " + formatText(jsonObject2.get("max").getAsDouble())
               : jsonElement2.toString();
         } else if (jsonElement2.isJsonPrimitive() && jsonElement2.getAsJsonPrimitive().isNumber()) {
            String str = jsonElement.getAsJsonObject().has("type") ? jsonElement.getAsJsonObject().get("type").getAsString() : "";
            return "key".equals(str) ? WorldComponent.formatText(jsonElement2.getAsInt()) : formatText(jsonElement2.getAsDouble());
         } else {
            return jsonElement2.isJsonPrimitive() ? jsonElement2.getAsString() : jsonElement2.toString();
         }
      } else {
         return "default";
      }
   }

   public static String formatText(double d) {
      return d == Math.rint(d) ? String.valueOf((long)d) : String.valueOf(Math.round(d * 1000.0) / 1000.0);
   }

   public static String formatText(String string) {
      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
         if (registryComponent4.getId().equals(string)) {
            return registryComponent4.getTextNext();
         }
      }

      return string;
   }

   public record Entry(String text, String textAlt, String textNext, String textMain) {

      public String textMainAlt() {
         return this.text;
      }

      public String getText() {
         return this.textAlt;
      }

      public String getTextAlt() {
         return this.textNext;
      }

      public String getTextNext() {
         return this.textMain;
      }
   }
}
