package kuro.hud.widget;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.kuroplus.api.ProfileSetup.Rule;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import kuro.core.world.WorldComponent;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent11;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent3;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent6;
import kuro.core.world.WorldComponent7;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;

public final class WidgetComponent {
   public static boolean flag;
   public static final Map<String, JsonObject> MAP = new ConcurrentHashMap<>();
   public static volatile Map<String, List<Rule>> map = Map.of();

   public static String formatText(RegistryComponent4 arg) {
      if (arg == null) {
         return "";
      }

      try {
         Method method = arg.getClass().getMethod("getId");
         if (method.invoke(arg) instanceof String str && !str.isBlank()) {
            return str;
         }
      } catch (Throwable err2) {
      }

      return arg.getTextNext();
   }

   public static RegistryComponent4 compute(String string) {
      if (string != null && !string.isBlank() && RegistryComponent.REF != null) {
         for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
            if (formatText(registryComponent4).equalsIgnoreCase(string) || registryComponent4.getTextNext().equalsIgnoreCase(string)) {
               return registryComponent4;
            }
         }

         for (RegistryComponent4 registryComponent42 : RegistryComponent.REF.getList()) {
            String str = formatText(registryComponent42).replaceAll("[^a-zA-Z0-9]", "");
            String str2 = registryComponent42.getTextNext().replaceAll("[^a-zA-Z0-9]", "");
            String str3 = string.replaceAll("[^a-zA-Z0-9]", "");
            if (str.equalsIgnoreCase(str3) || str2.equalsIgnoreCase(str3)) {
               return registryComponent42;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static boolean matchesAlt(RegistryComponent4 arg) {
      if (arg == null) {
         return false;
      }

      JsonObject jsonObject2 = MAP.get(formatText(arg));
      return jsonObject2 != null && !jsonObject2.isEmpty();
   }

   public static JsonObject computeJsonObject(RegistryComponent4 arg) {
      return computeJsonObject(arg, false);
   }

   public static JsonObject computeJsonObject(RegistryComponent4 arg, boolean bl) {
      if (arg == null) {
         return new JsonObject();
      }

      JsonObject jsonObject2 = new JsonObject();
      jsonObject2.addProperty("enabled", arg.check_36());
      jsonObject2.addProperty("key", arg.getInt());
      if (arg.checkCore()) {
         jsonObject2.addProperty("hold", true);
      }

      JsonObject jsonObject3 = new JsonObject();

      for (WorldComponent9 worldComponent9 : arg.getListNext()) {
         if (!bl || worldComponent9.checkAlt()) {
            jsonObject3.add(worldComponent9.getTextAlt(), computeJsonObject(worldComponent9));
         }
      }

      for (Rule rule : computeList(arg)) {
         if ("presence".equals(rule.kind()) && formatText(jsonObject3, rule.source()) != null) {
            WorldComponent9 worldComponent92 = compute(arg, rule.target());
            if (worldComponent92 != null) {
               jsonObject3.add(worldComponent92.getTextAlt(), computeJsonObject(worldComponent92));
            }
         }
      }

      jsonObject2.add("settings", jsonObject3);
      String str = formatText(arg);
      JsonObject jsonObject4 = MAP.get(str);
      if (jsonObject4 != null && !jsonObject4.isEmpty()) {
         jsonObject2.add("_unknown", jsonObject4.deepCopy());
      }

      return jsonObject2;
   }

   public static void apply(RegistryComponent4 arg, JsonObject jsonObject) {
      if (arg != null && jsonObject != null) {
         String str = formatText(arg);
         JsonElement jsonElement2 = jsonObject.has("key") ? jsonObject.get("key") : jsonObject.get("k");
         if (jsonElement2 != null && jsonElement2.isJsonPrimitive()) {
            try {
               int num = jsonElement2.getAsInt();
               if (matches(num)) {
                  arg.applyMain(num);
               } else {
                  arg.applyMain(-1);
               }
            } catch (Throwable err2) {
               arg.applyMain(-1);
            }
         }

         JsonObject jsonObject2 = computeJsonObject(
            arg, (jsonObject.has("settings") ? jsonObject.get("settings") : jsonObject.get("s")) instanceof JsonObject jsonObject3 ? jsonObject3 : new JsonObject()
         );
         if (jsonObject.get("_unknown") instanceof JsonObject jsonObject4) {
            JsonObject jsonObject5 = MAP.computeIfAbsent(str, string -> new JsonObject());

            for (Entry mapEntry : jsonObject4.entrySet()) {
               if (!matches(arg, jsonObject2, mapEntry)) {
                  jsonObject5.add((String)mapEntry.getKey(), ((JsonElement)mapEntry.getValue()).deepCopy());
               }
            }
         }

         for (Entry mapEntry2 : jsonObject2.entrySet()) {
            String str2 = (String)mapEntry2.getKey();
            WorldComponent9 worldComponent9 = compute(arg, str2);
            if (worldComponent9 != null) {
               apply(worldComponent9, (JsonElement)mapEntry2.getValue());
            } else if (!"_unknown".equals(str2)) {
               apply(str, str2, (JsonElement)mapEntry2.getValue());
            }
         }

         JsonElement jsonElement3 = jsonObject.get("hold");
         if (jsonElement3 != null && jsonElement3.isJsonPrimitive() && jsonElement3.getAsJsonPrimitive().isBoolean()) {
            arg.applyMain(jsonElement3.getAsBoolean());
         }

         JsonElement jsonElement4 = jsonObject.has("enabled") ? jsonObject.get("enabled") : jsonObject.get("e");
         if (jsonElement4 != null && jsonElement4.isJsonPrimitive()) {
            flag = true;

            try {
               arg.applyExt(jsonElement4.getAsBoolean());
            } catch (Throwable err3) {
               arg.applyExt(false);
            } finally {
               flag = false;
            }
         }
      }
   }

   public static WorldComponent9<?> compute(RegistryComponent4 arg, String string) {
      for (WorldComponent9 worldComponent9 : arg.getListNext()) {
         if (worldComponent9.getTextAlt().equalsIgnoreCase(string)) {
            return worldComponent9;
         }
      }

      return null;
   }

   public static boolean matches(RegistryComponent4 arg, JsonObject jsonObject, Entry<String, JsonElement> entry) {
      if (!matches(arg)) {
         return false;
      }

      JsonObject jsonObject2 = new JsonObject();
      jsonObject2.add((String)entry.getKey(), (JsonElement)entry.getValue());
      JsonObject jsonObject3 = computeJsonObject(arg, jsonObject2);
      boolean flag2 = false;

      for (Entry mapEntry : jsonObject3.entrySet()) {
         if (compute(arg, (String)mapEntry.getKey()) != null) {
            apply(jsonObject, (String)mapEntry.getKey(), (JsonElement)mapEntry.getValue());
            flag2 = true;
         }
      }

      return flag2;
   }

   public static void apply(Map<String, List<Rule>> map) {
      WidgetComponent.map = Map.copyOf(map);
   }

   public static boolean matches(RegistryComponent4 arg) {
      return !computeList(arg).isEmpty();
   }

   public static List<Rule> computeList(RegistryComponent4 arg) {
      return map.getOrDefault(arg.getTextNext().toLowerCase(Locale.ROOT), List.of());
   }

   public static JsonObject computeJsonObject(RegistryComponent4 arg, JsonObject jsonObject) {
      List list = computeList(arg);
      if (list.isEmpty()) {
         return jsonObject;
      }

      JsonObject jsonObject2 = jsonObject.deepCopy();

      for (Rule rule : (Iterable<Rule>)list) {
         String str = formatText(jsonObject2, rule.source());
         if (str != null) {
            switch (rule.kind()) {
               case "rename":
                  apply(jsonObject2, rule.target(), jsonObject2.remove(str));
                  break;
               case "presence":
                  apply(jsonObject2, rule.target(), new JsonPrimitive(true));
                  break;
               case "scale":
                  if (computeJsonElement(jsonObject2.remove(str)) instanceof JsonPrimitive jsonPrimitive && jsonPrimitive.isNumber()) {
                     apply(jsonObject2, rule.target(), new JsonPrimitive(jsonPrimitive.getAsDouble() * rule.factor()));
                  }
                  break;
               case "boolean":
                  if (computeJsonElement(jsonObject2.remove(str)) instanceof JsonPrimitive jsonPrimitive2 && jsonPrimitive2.isBoolean()) {
                     apply(jsonObject2, rule.target(), new JsonPrimitive(jsonPrimitive2.getAsBoolean() ? rule.whenTrue() : rule.whenFalse()));
                  }
                  break;
               case "bounded-scale":
                  if (computeJsonElement(jsonObject2.get(str)) instanceof JsonPrimitive jsonPrimitive3 && jsonPrimitive3.isNumber()) {
                     double dVal = jsonPrimitive3.getAsDouble();
                     if (dVal > 0.0 && dVal <= rule.maximum()) {
                        jsonObject2.addProperty(str, dVal * rule.factor());
                     }
                  }
                  break;
               default:
                  throw new IllegalArgumentException("Unsupported settings migration rule");
            }
         }
      }

      return jsonObject2;
   }

   public static String formatText(JsonObject jsonObject, String string) {
      for (String str : jsonObject.keySet()) {
         if (str.equalsIgnoreCase(string)) {
            return str;
         }
      }

      return null;
   }

   public static void apply(JsonObject jsonObject, String string, JsonElement jsonElement) {
      if (formatText(jsonObject, string) == null) {
         jsonObject.add(string, jsonElement);
      }
   }

   public static JsonElement computeJsonElement(JsonElement jsonElement) {
      return jsonElement instanceof JsonObject jsonObject2 ? jsonObject2.get("value") : jsonElement;
   }

   public static JsonObject computeJsonObject(WorldComponent9<?> arg) {
      JsonObject jsonObject2 = new JsonObject();
      if (arg instanceof WorldComponent8 worldComponent8) {
         jsonObject2.addProperty("type", "boolean");
         jsonObject2.addProperty("value", worldComponent8.getBoolean());
      } else if (arg instanceof WorldComponent10 worldComponent10) {
         jsonObject2.addProperty("type", "number");
         jsonObject2.addProperty("value", worldComponent10.getDoubleMain());
      } else if (arg instanceof WorldComponent7 worldComponent7) {
         jsonObject2.addProperty("type", "range");
         JsonObject jsonObject3 = new JsonObject();
         jsonObject3.addProperty("min", worldComponent7.getDouble());
         jsonObject3.addProperty("max", worldComponent7.getDoubleMain());
         jsonObject2.add("value", jsonObject3);
      } else if (arg instanceof WorldComponent12 worldComponent12) {
         jsonObject2.addProperty("type", "mode");
         jsonObject2.addProperty("value", worldComponent12.getTextMain());
      } else if (arg instanceof WorldComponent3 worldComponent3) {
         jsonObject2.addProperty("type", "enum");
         jsonObject2.addProperty("value", worldComponent3.getEnum().name());
      } else if (arg instanceof WorldComponent worldComponent) {
         jsonObject2.addProperty("type", "key");
         jsonObject2.addProperty("value", worldComponent.getInteger());
      } else if (arg instanceof WorldComponent6 worldComponent6) {
         jsonObject2.addProperty("type", "color");
         jsonObject2.addProperty("value", worldComponent6.getInteger());
      } else if (arg instanceof WorldComponent5 worldComponent5) {
         jsonObject2.addProperty("type", "string");
         jsonObject2.addProperty("value", worldComponent5.getText());
      } else if (arg instanceof WorldComponent11 worldComponent11) {
         jsonObject2.addProperty("type", "curve");
         JsonObject jsonObject4 = new JsonObject();
         jsonObject4.addProperty("x1", worldComponent11.getDoubleAlt());
         jsonObject4.addProperty("y1", worldComponent11.getDouble());
         jsonObject4.addProperty("x2", worldComponent11.getDoubleNext());
         jsonObject4.addProperty("y2", worldComponent11.getDoubleMain());
         jsonObject2.add("value", jsonObject4);
      } else {
         jsonObject2.addProperty("type", "unknown");
         jsonObject2.addProperty("value", String.valueOf(arg.getObject()));
      }

      return jsonObject2;
   }

   public static void apply(WorldComponent9<?> arg, JsonElement jsonElement) {
      if (arg != null && jsonElement != null) {
         try {
            JsonElement jsonElement2 = jsonElement;
            if (jsonElement.isJsonObject() && jsonElement.getAsJsonObject().has("value")) {
               jsonElement2 = jsonElement.getAsJsonObject().get("value");
            }

            if (arg instanceof WorldComponent8 worldComponent8) {
               if (jsonElement2.isJsonPrimitive()) {
                  worldComponent8.apply(jsonElement2.getAsBoolean());
               }
            } else if (arg instanceof WorldComponent10 worldComponent10) {
               if (jsonElement2.isJsonPrimitive()) {
                  double dVal = jsonElement2.getAsDouble();
                  if (!Double.isFinite(dVal)) {
                     return;
                  }

                  double dVal2 = Math.max(worldComponent10.getDoubleNext(), Math.min(worldComponent10.getDoubleAlt(), dVal));
                  worldComponent10.apply(dVal2);
               }
            } else if (arg instanceof WorldComponent7 worldComponent7) {
               if (jsonElement2.isJsonObject()) {
                  JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
                  if (jsonObject2.has("min") && jsonObject2.has("max")) {
                     double dVal3 = jsonObject2.get("min").getAsDouble();
                     double dVal4 = jsonObject2.get("max").getAsDouble();
                     if (!Double.isFinite(dVal3) || !Double.isFinite(dVal4)) {
                        return;
                     }

                     dVal3 = Math.max(worldComponent7.getDoubleNext(), Math.min(worldComponent7.getDoubleAlt(), dVal3));
                     dVal4 = Math.max(worldComponent7.getDoubleNext(), Math.min(worldComponent7.getDoubleAlt(), dVal4));
                     if (dVal3 > dVal4) {
                        dVal4 = dVal3;
                     }

                     worldComponent7.apply(dVal3);
                     worldComponent7.applyAlt(dVal4);
                  }
               }
            } else if (arg instanceof WorldComponent12 worldComponent12) {
               if (jsonElement2.isJsonPrimitive()) {
                  String str = jsonElement2.getAsString();
                  if (worldComponent12.getList().contains(str)) {
                     worldComponent12.apply(str);
                  } else {
                     System.err
                        .println(
                           "[Kuro+] Warning: Invalid mode '"
                              + str
                              + "' for setting '"
                              + worldComponent12.getTextAlt()
                              + "', keeping default '"
                              + worldComponent12.getTextMain()
                              + "'"
                        );
                  }
               }
            } else if (arg instanceof WorldComponent3 worldComponent3) {
               if (jsonElement2.isJsonPrimitive()) {
                  String str2 = jsonElement2.getAsString();
                  boolean flag2 = false;

                  for (Enum localVal : (Iterable<Enum>)worldComponent3.getList()) {
                     if (localVal.name().equalsIgnoreCase(str2)) {
                        worldComponent3.apply(localVal.name());
                        flag2 = true;
                        break;
                     }
                  }

                  if (!flag2) {
                     System.err
                        .println(
                           "[Kuro+] Warning: Invalid enum value '"
                              + str2
                              + "' for setting '"
                              + worldComponent3.getTextAlt()
                              + "', keeping default '"
                              + worldComponent3.getEnum().name()
                              + "'"
                        );
                  }
               }
            } else if (arg instanceof WorldComponent worldComponent) {
               if (jsonElement2.isJsonPrimitive()) {
                  int num = jsonElement2.getAsInt();
                  if (matches(num)) {
                     worldComponent.apply(num);
                  } else {
                     System.err.println("[Kuro+] Warning: Invalid key code " + num + " for setting '" + worldComponent.getTextAlt() + "', setting to GLFW_KEY_UNKNOWN");
                     worldComponent.apply(-1);
                  }
               }
            } else if (arg instanceof WorldComponent6 worldComponent6) {
               if (jsonElement2.isJsonPrimitive()) {
                  worldComponent6.apply(jsonElement2.getAsInt());
               }
            } else if (arg instanceof WorldComponent5 worldComponent5) {
               if (jsonElement2.isJsonPrimitive()) {
                  worldComponent5.apply(jsonElement2.getAsString());
               }
            } else if (arg instanceof WorldComponent11 worldComponent11 && jsonElement2.isJsonObject()) {
               JsonObject jsonObject3 = jsonElement2.getAsJsonObject();
               if (jsonObject3.has("x1") && jsonObject3.has("y1") && jsonObject3.has("x2") && jsonObject3.has("y2")) {
                  double dVal5 = Math.max(0.0, Math.min(1.0, jsonObject3.get("x1").getAsDouble()));
                  double dVal6 = jsonObject3.get("y1").getAsDouble();
                  double dVal7 = Math.max(0.0, Math.min(1.0, jsonObject3.get("x2").getAsDouble()));
                  double dVal8 = jsonObject3.get("y2").getAsDouble();
                  if (!Double.isFinite(dVal5) || !Double.isFinite(dVal6) || !Double.isFinite(dVal7) || !Double.isFinite(dVal8)) {
                     return;
                  }

                  worldComponent11.apply(dVal5, dVal6, dVal7, dVal8);
               }
            }
         } catch (Throwable err2) {
            System.err.println("[Kuro+] Warning: Failed to deserialize setting '" + arg.getTextAlt() + "': " + err2);
         }
      }
   }

   public static boolean matches(int i) {
      return i >= -1 && i <= 348 || i >= 1000 && i <= 1007;
   }

   public static void apply(String string, String string2, JsonElement jsonElement) {
      if (string != null && string2 != null && jsonElement != null) {
         JsonObject jsonObject2 = MAP.computeIfAbsent(string, stringx -> new JsonObject());
         jsonObject2.add(string2, jsonElement.deepCopy());
      }
   }

   public static JsonObject computeJsonObjectNext(String string) {
      return string == null ? null : MAP.get(string);
   }

   public static void apply(String string) {
      if (string != null) {
         MAP.remove(string);
      }
   }

   public static void update() {
      MAP.clear();
   }
}
