package kuro.hud;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kuro.hud.widget.WidgetComponent4;

public final class HudComponent {
   public static final String ajz = "arraylist";
   public static final String ajA = "hud.watermark";
   public static final String ajB = "hud.coordinates";
   public static final String ajC = "hud.fps";
   public static final String ajD = "hud.ping";
   public static final String ajE = "hud.time";
   public static final String ajF = "hud.bps";
   public static final String ajG = "hud.targethud";
   public static final String ajH = "notifications";
   public static final String[] ajI = new String[]{
      "arraylist", "hud.watermark", "hud.coordinates", "hud.fps", "hud.ping", "hud.time", "hud.bps", "hud.targethud", "notifications"
   };
   public static final String[] ajJ = new String[]{"Arraylist", "Watermark", "Coordinates", "FPS", "Ping", "Time", "BPS", "TargetHUD", "Notifications"};
   public static final float ajK = 0.5F;
   public static final float ajL = 2.5F;
   public static final HudComponent ajM = new HudComponent();
   public static final Gson ajN = new GsonBuilder().setPrettyPrinting().create();
   public final Map<String, HudComponent.Part> ajO = new ConcurrentHashMap<>();
   public final Map<String, float[]> ajP = new ConcurrentHashMap<>();

   public HudComponent() {
      for (String str : ajI) {
         this.ajO.put(str, new HudComponent.Part());
      }
   }

   public static HudComponent get() {
      return ajM;
   }

   public static HudComponent.Part computeAlt(String string) {
      return ajM.ajO.computeIfAbsent(string, stringx -> new HudComponent.Part());
   }

   public static String formatTextAlt(String string) {
      for (int num = 0; num < ajI.length; num++) {
         if (ajI[num].equals(string)) {
            return ajJ[num];
         }
      }

      return string;
   }

   public static String formatText(String string) {
      if (string == null) {
         return null;
      }

      return switch (string) {
         case "arraylist" -> "ArrayLists";
         case "hud.watermark" -> "Watermark";
         case "hud.coordinates" -> "Coordinates";
         case "hud.fps" -> "FPS";
         case "hud.ping" -> "Ping";
         case "hud.time" -> "Time";
         case "hud.bps" -> "BPS";
         case "hud.targethud" -> "TargetHUD";
         case "notifications" -> "Notifications";
         default -> null;
      };
   }

   public static float[] computeNext(String string) {
      return ajM.ajP.get(string);
   }

   public static void apply(String string, float f, float g, float h, float i) {
      ajM.ajP.put(string, new float[]{f, g, h, i});
   }

   public static void applyAlt(String string) {
      ajM.ajP.remove(string);
   }

   public static float computeFloat(float f) {
      return Math.max(0.5F, Math.min(2.5F, f));
   }

   public static boolean matches(String string) {
      return string != null && !"notifications".equals(string) && !"arraylist".equals(string);
   }

   public void apply(String string) {
      HudComponent.Part part = computeAlt(string);
      part.ajQ = 0.0F;
      part.ajR = 0.0F;
      part.amount = 1.0F;
      part.flag = true;
      this.update();
   }

   public void updateMain() {
      for (String str : ajI) {
         this.apply(str);
      }

      this.update();
   }

   public Path getPath() {
      try {
         return WidgetComponent4.get().getAlt().getPathSub();
      } catch (Throwable err) {
         return WidgetComponent4.get().getPathMain().resolve("hud.json");
      }
   }

   public void update() {
      try {
         WidgetComponent4.get().updateExtra();
      } catch (Throwable err) {
      }
   }

   public synchronized void updateNext() {
      this.update();

      try {
         WidgetComponent4.get().updateExtra();
      } catch (Throwable err) {
      }
   }

   public synchronized void updateAlt() {
      try {
         Path filePath = this.getPath();
         if (!Files.exists(filePath)) {
            return;
         }

         JsonObject jsonObject = WidgetComponent4.get().computeJsonObject(filePath);
         if (jsonObject == null) {
            return;
         }

         JsonObject jsonObject2 = jsonObject.has("elements") && jsonObject.get("elements").isJsonObject() ? jsonObject.getAsJsonObject("elements") : jsonObject;

         for (String str : ajI) {
            if (jsonObject2.has(str) && jsonObject2.get(str).isJsonObject()) {
               JsonObject jsonObject3 = jsonObject2.getAsJsonObject(str);
               HudComponent.Part part = computeAlt(str);
               if (jsonObject3.has("x")) {
                  part.ajQ = jsonObject3.get("x").getAsFloat();
               }

               if (jsonObject3.has("y")) {
                  part.ajR = jsonObject3.get("y").getAsFloat();
               }

               if (jsonObject3.has("scale")) {
                  part.amount = computeFloat(jsonObject3.get("scale").getAsFloat());
               }

               if (jsonObject3.has("enabled")) {
                  part.flag = jsonObject3.get("enabled").getAsBoolean();
               }
            }
         }
      } catch (Throwable err) {
      }
   }

   public static final class Part {
      public float ajQ;
      public float ajR;
      public float amount = 1.0F;
      public boolean flag = true;
   }
}
