package kuro.hud.widget;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map.Entry;
import kuro.core.world.WorldComponent9;
import kuro.hud.HudComponent;
import kuro.ui.model.TargetModule;

public final class WatermarkHud {
   public static boolean matches(TargetModule arg, JsonObject jsonObject, boolean bl) {
      JsonObject jsonObject2 = computeJsonObject(jsonObject, "hud.watermark", "Watermark");
      JsonObject jsonObject3 = computeJsonObject(jsonObject, "hud.fps", "FPS");
      JsonObject jsonObject4 = computeJsonObject(jsonObject, "hud.ping", "Ping");
      JsonObject jsonObject5 = computeJsonObject(jsonObject, "hud.coordinates", "Coordinates");
      JsonObject jsonObject6 = computeJsonObject(jsonObject, "hud.bps", "BPS");
      JsonObject jsonObject7 = computeJsonObject(jsonObject, "hud.time", "Time");
      boolean flag = jsonObject3 != null
         || jsonObject4 != null
         || jsonObject5 != null
         || jsonObject6 != null
         || jsonObject7 != null
         || computeJsonElement(jsonObject2, "Show FPS") != null
         || computeJsonElement(jsonObject2, "Show Time") != null
         || computeJsonElement(jsonObject2, "Position") != null;
      if (flag && !bl) {
         for (WorldComponent9 worldComponent9 : arg.getListNext()) {
            if (computeJsonElement(jsonObject2, worldComponent9.getTextAlt()) != null) {
               return false;
            }
         }

         JsonObject jsonObject8 = computeJsonObject(jsonObject, "client.arraylists", "ArrayLists");
         boolean flag2 = jsonObject2 == null ? matches(computeJsonElement(jsonObject8, "Watermark"), arg.ref_9.getBoolean()) : matches(jsonObject2);
         arg.ref_9.apply(flag2);
         arg.ref_10.apply(matches(jsonObject3) || flag2 && matches(computeJsonElement(jsonObject2, "Show FPS"), true));
         arg.ref_12.apply(matches(jsonObject4));
         arg.ref_13.apply(matches(jsonObject5));
         arg.ref_14.apply(matches(computeJsonElement(jsonObject5, "Dimension"), false));
         arg.ref_16.apply(matches(jsonObject6));
         arg.ref_17.apply(matches(jsonObject7) || flag2 && matches(computeJsonElement(jsonObject2, "Show Time"), true));
         JsonElement jsonElement2 = computeJsonElement(jsonObject7, "Format");
         arg.ref_53.apply(jsonElement2 != null && jsonElement2.isJsonPrimitive() && "12 Hour".equalsIgnoreCase(jsonElement2.getAsString()));
         boolean flag3 = matches(jsonObject3) || matches(jsonObject4) || matches(jsonObject5) || matches(jsonObject6) || matches(jsonObject7);
         arg.ref.apply(flag3 ? "Separate" : "Bar");
         if (jsonObject2 != null) {
            WidgetComponent.apply(arg, computeJsonObject(jsonObject2));
         }

         arg.applyExt(flag2 || flag3);
         return true;
      } else {
         return false;
      }
   }

   public static WidgetComponent4.Entry compute(String string, JsonObject jsonObject) {
      String str = HudComponent.formatText(string);
      if (str == null) {
         return null;
      }

      String str2 = switch (string) {
         case "arraylist" -> "client.arraylists";
         case "notifications" -> "misc.notifications";
         default -> string;
      };
      JsonObject jsonObject2 = computeJsonObject(jsonObject, str2, str);
      JsonElement jsonElement2 = computeJsonElement(jsonObject2, "Position");
      JsonElement jsonElement3 = computeJsonElement(jsonObject2, "Margin X");
      JsonElement jsonElement4 = computeJsonElement(jsonObject2, "Margin Y");
      HudComponent.Part part = HudComponent.computeAlt(string);
      float fVal = Float.isFinite(part.ajQ) ? part.ajQ : 0.0F;
      float fVal2 = Float.isFinite(part.ajR) ? part.ajR : 0.0F;
      if (jsonElement2 == null && jsonElement3 == null && jsonElement4 == null && fVal == 0.0F && fVal2 == 0.0F) {
         return null;
      }

      String str3;
      if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
         str3 = jsonElement2.getAsString();
      } else {
         switch (string) {
            case "arraylist":
               str3 = "Top Right";
               break;
            case "notifications":
            case "hud.bps":
               str3 = "Bottom Right";
               break;
            case "hud.time":
               str3 = "Bottom Left";
               break;
            default:
               str3 = "Top Left";
         }
      }

      String str4 = str3;
      float fVal3 = !string.equals("arraylist") && !string.equals("notifications") ? 2.0F : 14.0F;

      float fVal4 = switch (string) {
         case "arraylist", "notifications" -> 14.0F;
         case "hud.watermark" -> 10.0F;
         case "hud.coordinates" -> 56.0F;
         case "hud.fps" -> 76.0F;
         case "hud.ping" -> 96.0F;
         case "hud.targethud" -> 120.0F;
         default -> 2.0F;
      };
      boolean flag = str4.endsWith("Right");
      boolean flag2 = str4.startsWith("Bottom");
      boolean flag3 = str4.endsWith("Center");
      float fVal5 = (flag3 ? 0.0F : computeFloat(jsonElement3, fVal3)) + (flag ? -fVal : fVal);
      float fVal6 = computeFloat(jsonElement4, fVal4) + (flag2 ? -fVal2 : fVal2);
      return new WidgetComponent4.Entry(fVal5, fVal6, flag, flag2, flag3);
   }

   public static float computeFloat(JsonElement jsonElement, float f) {
      try {
         float fVal = jsonElement == null ? f : jsonElement.getAsFloat();
         return Float.isFinite(fVal) ? fVal : f;
      } catch (RuntimeException err) {
         return f;
      }
   }

   public static JsonObject computeJsonObject(JsonObject jsonObject) {
      JsonObject jsonObject2 = new JsonObject();
      JsonElement jsonElement2 = jsonObject.has("key") ? jsonObject.get("key") : jsonObject.get("k");
      if (jsonElement2 != null) {
         jsonObject2.add("key", jsonElement2);
      }

      return jsonObject2;
   }

   public static JsonObject computeJsonObject(JsonObject jsonObject, String string, String string2) {
      for (Entry mapEntry : jsonObject.entrySet()) {
         if ((((String)mapEntry.getKey()).equalsIgnoreCase(string) || ((String)mapEntry.getKey()).equalsIgnoreCase(string2))
            && ((JsonElement)mapEntry.getValue()).isJsonObject()) {
            return ((JsonElement)mapEntry.getValue()).getAsJsonObject();
         }
      }

      return null;
   }

   public static boolean matches(JsonObject jsonObject) {
      return jsonObject != null && matches(jsonObject.has("enabled") ? jsonObject.get("enabled") : jsonObject.get("e"), false);
   }

   public static JsonElement computeJsonElement(JsonObject jsonObject, String string) {
      if (jsonObject == null) {
         return null;
      }

      for (String str : new String[]{"settings", "s", "_unknown"}) {
         JsonElement jsonElement2 = jsonObject.get(str);
         if (jsonElement2 != null && jsonElement2.isJsonObject()) {
            for (Entry mapEntry : jsonElement2.getAsJsonObject().entrySet()) {
               if (((String)mapEntry.getKey()).equalsIgnoreCase(string)) {
                  JsonElement jsonElement3 = (JsonElement)mapEntry.getValue();
                  return jsonElement3.isJsonObject() ? jsonElement3.getAsJsonObject().get("value") : jsonElement3;
               }
            }
         }
      }

      return null;
   }

   public static boolean matches(JsonElement jsonElement, boolean bl) {
      return jsonElement != null && jsonElement.isJsonPrimitive() ? jsonElement.getAsBoolean() : bl;
   }
}
