package kuro.module.misc;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kuro.core.world.WorldComponent10;
import kuro.core.world.WorldComponent12;
import kuro.core.world.WorldComponent5;
import kuro.core.world.WorldComponent8;
import kuro.core.world.WorldComponent9;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.script.ScriptComponent2;

public class ScriptSettingsModule extends RegistryComponent4 {
   public final Map<String, WorldComponent9<?>> map = new ConcurrentHashMap<>();
   public JsonObject jsonObject;

   public ScriptSettingsModule() {
      super("Script Settings", "Settings your scripts declare with Kuro.setting(...), one heading per script", RegistryMode.REFExtra);
   }

   public static ScriptSettingsModule get() {
      return RegistryComponent.REF.compute(ScriptSettingsModule.class);
   }

   public WorldComponent9<?> compute(String string, String string2, Object object, double d, double e, String[] strings) {
      String str = string + "\u0000" + string2;
      WorldComponent9 worldComponent9 = this.map.get(str);
      if (worldComponent9 != null) {
         return worldComponent9;
      }

      JsonElement jsonElement = this.computeJsonElement(string, string2);
      if (strings != null && strings.length > 0) {
         WorldComponent12 worldComponent12 = new WorldComponent12(string2, String.valueOf(object), strings);
         if (jsonElement != null) {
            worldComponent12.apply(jsonElement.getAsString());
         }

         worldComponent9 = worldComponent12;
      } else if (object instanceof Boolean flagObj) {
         WorldComponent8 worldComponent8 = new WorldComponent8(string2, "", flagObj);
         if (jsonElement != null) {
            worldComponent8.apply(jsonElement.getAsBoolean());
         }

         worldComponent9 = worldComponent8;
      } else if (object instanceof Number number) {
         double dVal = e - d <= 10.0 ? 0.1 : 1.0;
         WorldComponent10 worldComponent10 = new WorldComponent10(
            string2, "", number.doubleValue(), Math.min(d, number.doubleValue()), Math.max(e, number.doubleValue()), dVal
         );
         if (jsonElement != null) {
            worldComponent10.apply(jsonElement.getAsDouble());
         }

         worldComponent9 = worldComponent10;
      } else {
         WorldComponent5 worldComponent5 = new WorldComponent5(string2, "", String.valueOf(object));
         if (jsonElement != null) {
            worldComponent5.apply(jsonElement.getAsString());
         }

         worldComponent9 = worldComponent5;
      }

      worldComponent9.compute(string);
      WorldComponent9 worldComponent92 = worldComponent9;
      worldComponent92.computeAlt(objectx -> this.apply(string, string2, objectx));
      if (worldComponent92 instanceof WorldComponent5 worldComponent52) {
         worldComponent52.compute(string3 -> this.apply(string, string2, (Object)string3));
      }

      this.map.put(str, worldComponent92);
      this.apply(worldComponent92);
      return worldComponent92;
   }

   public JsonElement computeJsonElement(String string, String string2) {
      if (this.jsonObject == null) {
         try {
            this.jsonObject = JsonParser.parseString(Files.readString(getPath())).getAsJsonObject();
         } catch (Exception err) {
            this.jsonObject = new JsonObject();
         }
      }

      JsonElement jsonElement = this.jsonObject.get(string);
      return jsonElement != null && jsonElement.isJsonObject() ? jsonElement.getAsJsonObject().get(string2) : null;
   }

   public synchronized void apply(String string, String string2, Object object) {
      this.computeJsonElement(string, string2);
      JsonObject jsonObject2 = this.jsonObject.has(string) && this.jsonObject.get(string).isJsonObject() ? this.jsonObject.getAsJsonObject(string) : new JsonObject();
      jsonObject2.add(string2, new Gson().toJsonTree(object));
      this.jsonObject.add(string, jsonObject2);

      try {
         Files.writeString(getPath(), new Gson().toJson(this.jsonObject));
      } catch (Exception err) {
      }
   }

   public static Path getPath() {
      return ScriptComponent2.get().getPath().resolve("settings.json");
   }
}
