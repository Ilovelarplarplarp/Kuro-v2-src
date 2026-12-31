package kuro.hud.widget;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuroplus.api.ProfileSetup;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kuro.core.io.IoComponent3;
import kuro.core.ref.RefComponent;
import kuro.hud.HudComponent;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.DebugModule;
import kuro.ui.model.TargetModule;
import kuro.ui.notify.NotifyComponent;
import net.minecraft.SharedConstants;
import org.slf4j.LoggerFactory;

public final class WidgetComponent4 {
   public static WidgetComponent4 ref;
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   public static final Gson GSONAlt = new Gson();
   public final WidgetComponent3 refAlt;
   public final WidgetComponent6 refNext;
   public final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
   public static final long LONGVAL = 600000L;
   public final Map<String, Long> map = new ConcurrentHashMap<>();
   public final ExecutorService executorService = Executors.newSingleThreadExecutor(runnable -> {
      Thread thread = new Thread(runnable, "kuroplus-config-io");
      thread.setDaemon(true);
      return thread;
   });
   public CompletableFuture<Void> completableFuture = CompletableFuture.completedFuture(null);
   public volatile long longVal = System.nanoTime();
   public volatile long longValAlt = 0L;
   public String text = "default";
   public final Map<String, JsonObject> mapAlt = new ConcurrentHashMap<>();
   public JsonObject jsonObject = new JsonObject();
   public JsonObject jsonObjectAlt = new JsonObject();

   public WidgetComponent4() {
      this(WidgetComponent3.get());
   }

   public WidgetComponent4(WidgetComponent3 arg) {
      this.refAlt = arg != null ? arg : WidgetComponent3.get();
      this.refNext = new WidgetComponent6(this.refAlt);
      this.updateExt();
   }

   public static synchronized WidgetComponent4 get() {
      if (ref == null) {
         ref = new WidgetComponent4();
      }

      return ref;
   }

   public static WidgetComponent4 compute(Path path) {
      return new WidgetComponent4(new WidgetComponent3(path));
   }

   public void updateExt() {
      try {
         Files.createDirectories(this.refAlt.getPathAux());
         Files.createDirectories(this.refAlt.getPath());
         Files.createDirectories(this.refAlt.getPath_10());
      } catch (Exception err2) {
         DebugModule.apply("Configuration operation failed", err2);
      }
   }

   public Path getPath() {
      return this.refAlt.getPathAux();
   }

   public Path getPathNext() {
      return this.refAlt.getPath();
   }

   public WidgetComponent3 getAlt() {
      return this.refAlt;
   }

   public String getTextMain() {
      return this.text;
   }

   public boolean matchesExtra(String string) {
      if (string != null && !string.isBlank()) {
         this.text = WidgetComponent3.formatText(string);
         this.updateExtra();
         return true;
      } else {
         return false;
      }
   }

   public List<String> getList() {
      ArrayList list = new ArrayList();
      Path filePath = this.refAlt.getPath();
      if (Files.isDirectory(filePath)) {
         try (DirectoryStream directoryStream = Files.newDirectoryStream(filePath, "*.json")) {
            for (Path filePath2 : (Iterable<Path>)directoryStream) {
               String str = filePath2.getFileName().toString();
               list.add(str.substring(0, str.length() - 5));
            }
         } catch (Exception err2) {
            DebugModule.apply("Configuration operation failed", err2);
         }
      }

      Collections.sort(list);
      return list;
   }

   public synchronized boolean matchesSub(String string) {
      if (string == null || string.isBlank()) {
         string = "default";
      }

      string = WidgetComponent3.formatText(string);
      Path filePath = this.refAlt.computePath(string);
      if (!Files.exists(filePath)) {
         return false;
      }

      JsonObject jsonObject2 = this.computeJsonObject(filePath);
      if (jsonObject2 == null) {
         return false;
      }

      RegistryComponent registryComponent = RegistryComponent.REF;
      if (registryComponent != null) {
         registryComponent.apply(true);

         try {
            this.mapAlt.clear();
            WidgetComponent.update();

            for (RegistryComponent4 registryComponent4 : registryComponent.getList()) {
               if (!matches(registryComponent4)) {
                  registryComponent4.update_21();
               }
            }

            if (jsonObject2.has("modules") && jsonObject2.get("modules").isJsonObject()) {
               JsonObject jsonObject3 = jsonObject2.getAsJsonObject("modules");

               for (Map.Entry mapEntry : jsonObject3.entrySet()) {
                  String str = (String)mapEntry.getKey();
                  if (((JsonElement)mapEntry.getValue()).isJsonObject()) {
                     JsonObject jsonObject4 = ((JsonElement)mapEntry.getValue()).getAsJsonObject();
                     RegistryComponent4 registryComponent42 = WidgetComponent.compute(str);
                     if (registryComponent42 != null && !matches(registryComponent42)) {
                        WidgetComponent.apply(registryComponent42, jsonObject4);
                     } else {
                        this.mapAlt.put(str, jsonObject4.deepCopy());
                     }
                  }
               }
            }

            if (jsonObject2.has("_unknown_modules") && jsonObject2.get("_unknown_modules").isJsonObject()) {
               JsonObject jsonObject5 = jsonObject2.getAsJsonObject("_unknown_modules");

               for (Map.Entry mapEntry2 : jsonObject5.entrySet()) {
                  if (((JsonElement)mapEntry2.getValue()).isJsonObject()) {
                     this.mapAlt.put((String)mapEntry2.getKey(), ((JsonElement)mapEntry2.getValue()).getAsJsonObject().deepCopy());
                  }
               }
            }
         } finally {
            registryComponent.apply(false);
         }
      }

      this.text = string;
      return true;
   }

   public synchronized boolean matches(String string) {
      if (string == null || string.isBlank()) {
         string = "default";
      }

      string = WidgetComponent3.formatText(string);
      String str = this.formatTextMain(string);

      try {
         this.apply(this.refAlt.computePath(string), str, System.currentTimeMillis());
         this.text = string;
         return true;
      } catch (Throwable err2) {
         System.err.println("[Kuro+] Failed to save profile '" + string + "': " + err2);
         return false;
      }
   }

   public synchronized boolean matchesMain(String string) {
      if (string != null && !string.isBlank()) {
         string = WidgetComponent3.formatText(string);
         Path filePath = this.refAlt.computePath(string);

         try {
            boolean flag2 = this.computeObject(() -> Files.deleteIfExists(filePath));
            if (flag2) {
               if (string.equals(this.text) && ("default".equals(string) || !this.matchesSub("default"))) {
                  this.text = "default";
               }

               this.updateExtra();
               return true;
            }
         } catch (Throwable err2) {
            System.err.println("[Kuro+] Failed to delete profile '" + string + "': " + err2);
         }

         return false;
      } else {
         return false;
      }
   }

   public synchronized boolean matches(String string, String string2) {
      if (string != null && !string.isBlank() && string2 != null && !string2.isBlank()) {
         string = WidgetComponent3.formatText(string);
         string2 = WidgetComponent3.formatText(string2);
         Path filePath = this.refAlt.computePath(string);
         Path filePath2 = this.refAlt.computePath(string2);
         if (!Files.exists(filePath)) {
            return false;
         }

         if (!string.equals(string2) && Files.exists(filePath2)) {
            return false;
         }

         try {
            this.computeObject(() -> Files.move(filePath, filePath2));
            if (string.equals(this.text)) {
               this.text = string2;
            }

            this.updateExtra();
            return true;
         } catch (Throwable err2) {
            System.err.println("[Kuro+] Failed to rename profile: " + err2);
            return false;
         }
      } else {
         return false;
      }
   }

   public synchronized boolean check() {
      Path filePath = this.refAlt.getPathAlt();
      if (!Files.exists(filePath)) {
         return false;
      }

      JsonObject jsonObject2 = this.computeJsonObject(filePath);
      if (jsonObject2 == null) {
         return false;
      }

      if (jsonObject2.has("active_profile") && jsonObject2.get("active_profile").isJsonPrimitive()) {
         this.text = WidgetComponent3.formatText(jsonObject2.get("active_profile").getAsString());
      }

      if (jsonObject2.has("ui") && jsonObject2.get("ui").isJsonObject()) {
         this.jsonObject = jsonObject2.getAsJsonObject("ui");
         this.applyAlt(this.jsonObject);
      }

      if (jsonObject2.has("gui_modules") && jsonObject2.get("gui_modules").isJsonObject()) {
         this.jsonObjectAlt = jsonObject2.getAsJsonObject("gui_modules");
         this.apply(this.jsonObjectAlt);
         if (!jsonObject2.has("combined_hud")) {
            TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
            if (targetModule != null && WatermarkHud.matches(targetModule, this.jsonObjectAlt, Files.exists(this.refAlt.getPathCore()))) {
               this.updateExtra();
            }
         }
      }

      return true;
   }

   public synchronized void updateEx() {
      String str = this.getTextSub();

      try {
         this.apply(this.refAlt.getPathAlt(), str, System.currentTimeMillis());
      } catch (Throwable err2) {
         System.err.println("[Kuro+] Failed to save client state: " + err2);
      }
   }

   public synchronized void updateCore() {
      Path filePath = this.refAlt.getPathExt();
      if (Files.exists(filePath)) {
         JsonObject jsonObject2 = this.computeJsonObject(filePath);
         if (jsonObject2 != null) {
            JsonArray jsonArray = null;
            if (jsonObject2.has("friends") && jsonObject2.get("friends").isJsonArray()) {
               jsonArray = jsonObject2.getAsJsonArray("friends");
            }

            if (jsonArray != null) {
               RefComponent.REF.updateAlt();

               for (JsonElement jsonElement : jsonArray) {
                  if (jsonElement.isJsonPrimitive()) {
                     RefComponent.REF.applyAlt(jsonElement.getAsString());
                  }
               }
            }
         }
      }
   }

   public synchronized void updateNext() {
      String str = this.getTextAlt();

      try {
         this.apply(this.refAlt.getPathExt(), str, System.currentTimeMillis());
      } catch (Throwable err2) {
         System.err.println("[Kuro+] Failed to save friends: " + err2);
      }
   }

   public synchronized void updateAlt() {
      Path filePath = this.refAlt.getPathSub();
      if (Files.exists(filePath)) {
         JsonObject jsonObject2 = this.computeJsonObject(filePath);
         if (jsonObject2 != null) {
            JsonObject jsonObject3 = jsonObject2.has("elements") && jsonObject2.get("elements").isJsonObject() ? jsonObject2.getAsJsonObject("elements") : jsonObject2;

            for (String str : HudComponent.ajI) {
               if (jsonObject3.has(str) && jsonObject3.get(str).isJsonObject()) {
                  JsonObject jsonObject4 = jsonObject3.getAsJsonObject(str);
                  HudComponent.Part part = HudComponent.computeAlt(str);

                  try {
                     if (jsonObject4.has("x")) {
                        part.ajQ = jsonObject4.get("x").getAsFloat();
                     }

                     if (jsonObject4.has("y")) {
                        part.ajR = jsonObject4.get("y").getAsFloat();
                     }

                     if (jsonObject4.has("scale")) {
                        part.amount = HudComponent.computeFloat(jsonObject4.get("scale").getAsFloat());
                     }

                     if (jsonObject4.has("enabled")) {
                        part.flag = jsonObject4.get("enabled").getAsBoolean();
                     }
                  } catch (RuntimeException err2) {
                     System.err.println("[Kuro+] Ignoring invalid hud.json entry '" + str + "': " + err2);
                  }
               }
            }
         }
      }
   }

   public synchronized void updateSub() {
      String str = this.getTextNext();

      try {
         this.apply(this.refAlt.getPathSub(), str, System.currentTimeMillis());
      } catch (Throwable err2) {
         System.err.println("[Kuro+] Failed to save hud: " + err2);
      }
   }

   public synchronized WidgetComponent4.Entry compute(String string) {
      return WatermarkHud.compute(string, this.jsonObjectAlt);
   }

   public void updateExtra() {
      if (this.atomicBoolean.compareAndSet(false, true)) {
         this.longValAlt = System.nanoTime();
      }
   }

   public boolean checkAlt() {
      return this.atomicBoolean.get();
   }

   public void update_12() {
      if (this.atomicBoolean.get()) {
         long longVal2 = System.nanoTime();
         long longVal3 = longVal2 - this.longVal;
         long longVal4 = longVal2 - this.longValAlt;
         if (longVal3 >= TimeUnit.SECONDS.toNanos(5L) || longVal4 >= TimeUnit.SECONDS.toNanos(60L)) {
            this.getCompletableFuture();
         }
      }
   }

   public synchronized CompletableFuture<Void> getCompletableFuture() {
      if (!this.atomicBoolean.getAndSet(false)) {
         return this.completableFuture;
      }

      try {
         String str = this.text;
         String str2 = this.getTextSub();
         String str3 = this.formatTextMain(str);
         String str4 = this.getTextAlt();
         String str5 = this.getTextNext();
         long longVal2 = System.currentTimeMillis();
         this.completableFuture = CompletableFuture.runAsync(() -> {
            try {
               this.applyAlt(this.refAlt.getPathAlt(), str2, longVal2);
               this.applyAlt(this.refAlt.computePath(str), str3, longVal2);
               this.applyAlt(this.refAlt.getPathExt(), str4, longVal2);
               this.applyAlt(this.refAlt.getPathSub(), str5, longVal2);
               this.longVal = System.nanoTime();
            } catch (Throwable err2) {
               this.longVal = System.nanoTime();
               this.longValAlt = this.longVal;
               this.atomicBoolean.set(true);
               System.err.println("[Kuro+] Config flush failed: " + err2);
               throw new CompletionException(err2);
            }
         }, this.executorService);
         return this.completableFuture;
      } catch (RuntimeException err3) {
         this.updateExtra();
         return CompletableFuture.failedFuture(err3);
      }
   }

   public boolean matches(Duration duration) {
      try {
         this.getCompletableFuture().get(duration.toMillis(), TimeUnit.MILLISECONDS);
         return true;
      } catch (Throwable err2) {
         System.err.println("[Kuro+] Config shutdown flush failed/timed out: " + err2);
         return false;
      }
   }

   public String formatText(String string) {
      if (string == null || string.isBlank()) {
         string = this.text;
      }

      string = WidgetComponent3.formatText(string);
      Path filePath = this.refAlt.computePath(string);
      if (Files.exists(filePath)) {
         try {
            return Files.readString(filePath, StandardCharsets.UTF_8);
         } catch (Exception err2) {
            DebugModule.apply("Configuration operation failed", err2);
         }
      }

      return this.formatTextMain(string);
   }

   public boolean matchesNext(String string, String string2) {
      if (string2 != null && !string2.isBlank()) {
         if (string == null || string.isBlank()) {
            string = "imported_" + System.currentTimeMillis();
         }

         string = WidgetComponent3.formatText(string);
         JsonObject jsonObject2 = this.computeJsonObjectNext(string2);
         if (jsonObject2 == null) {
            return false;
         }

         jsonObject2.addProperty("format_version", 4);
         jsonObject2.addProperty("profile", string);
         jsonObject2.addProperty("updated_at", Instant.now().toString());

         try {
            this.apply(this.refAlt.computePath(string), GSON.toJson(jsonObject2), System.currentTimeMillis());
            return true;
         } catch (Throwable err2) {
            return false;
         }
      } else {
         return false;
      }
   }

   public JsonObject computeJsonObjectNext(String string) {
      if (string != null && !string.isBlank()) {
         String str = string.trim();
         if (!str.startsWith("r1:") && str.startsWith("{")) {
            try {
               JsonElement jsonElement = JsonParser.parseString(str);
               return jsonElement.isJsonObject() ? jsonElement.getAsJsonObject() : null;
            } catch (Throwable err2) {
               return null;
            }
         } else {
            return WidgetComponent5.computeJsonObject(str);
         }
      } else {
         return null;
      }
   }

   public Path getPathMain() {
      return this.refAlt.getPath();
   }

   public Path getPathAlt() {
      return this.refAlt.getPathAlt();
   }

   public String getText() {
      return this.getTextMain();
   }

   public void applyAlt(String string) {
      this.matchesExtra(string);
   }

   public void apply(String string) {
      this.matches(string);
   }

   public boolean matchesAlt(String string) {
      return this.matchesSub(string);
   }

   public void updateMain() {
      this.updateEx();
      this.updateNext();
   }

   public void update_11() {
      this.check();
      this.updateCore();
   }

   public void updateAux() {
      this.matches("default");
      this.updateEx();
      this.updateNext();
      this.updateSub();
   }

   public void update_10() {
      this.matches(this.text);
      this.updateEx();
      this.updateNext();
      this.updateSub();
   }

   public void apply(Map<Integer, Integer> map, ProfileSetup profileSetup) {
      WidgetComponent.apply(profileSetup == null ? Map.of() : profileSetup.settings());
      this.refNext.apply(map, profileSetup == null ? new JsonObject() : profileSetup.legacyUi());
      if (profileSetup != null) {
         this.apply(this.refAlt.getPathAlt(), profileSetup.client());
         this.apply(this.refAlt.computePath("default"), profileSetup.profile());
      }

      this.check();
      this.updateCore();
      this.updateAlt();
      if (!this.matchesSub(this.text)) {
         if (!"default".equals(this.text)) {
            if (!this.matchesSub("default")) {
               this.updateAux();
            }
         } else {
            this.updateAux();
         }
      }
   }

   public void apply(Path path, JsonObject jsonObject) {
      if (!Files.exists(path)) {
         try {
            WidgetComponent6.matches(path, GSON.toJson(jsonObject));
         } catch (IOException ioErr) {
            LoggerFactory.getLogger("KuroPlus").warn("Could not install initial profile file {}", path.getFileName(), ioErr);
         }
      }
   }

   public List<String> getListAlt() {
      return this.getList();
   }

   public boolean matchesNext(String string) {
      return this.matchesMain(string);
   }

   public String getTextExtra() {
      JsonObject jsonObject2 = this.computeJsonObject(this.text);
      return WidgetComponent5.formatText(jsonObject2);
   }

   public String formatTextAlt(String string) {
      JsonObject jsonObject2 = this.computeJsonObjectAlt(string);
      return jsonObject2 == null ? null : WidgetComponent5.formatText(jsonObject2);
   }

   public String formatText(String string, String string2) {
      JsonObject jsonObject2 = this.computeJsonObjectNext(string);
      if (jsonObject2 == null) {
         return null;
      }

      if ((string2 == null || string2.isBlank()) && jsonObject2.has("profile") && jsonObject2.get("profile").isJsonPrimitive()) {
         string2 = jsonObject2.get("profile").getAsString();
      }

      if (string2 == null || string2.isBlank()) {
         string2 = "shared_" + new SimpleDateFormat("MMdd_HHmm").format(new Date());
      }

      string2 = this.formatTextNext(WidgetComponent3.formatText(string2));
      jsonObject2.addProperty("format_version", 4);
      jsonObject2.addProperty("profile", string2);
      jsonObject2.addProperty("updated_at", Instant.now().toString());
      return this.matchesAlt(string2, GSON.toJson(jsonObject2)) ? string2 : null;
   }

   public void update() {
      RegistryComponent registryComponent = RegistryComponent.REF;
      if (registryComponent != null) {
         registryComponent.apply(true);

         try {
            this.mapAlt.clear();
            WidgetComponent.update();

            for (RegistryComponent4 registryComponent4 : registryComponent.getList()) {
               registryComponent4.update_21();
            }
         } finally {
            registryComponent.apply(false);
         }

         this.updateExtra();
      }
   }

   public boolean matchesAlt(String string, String string2) {
      if (string != null && !string.isBlank() && string2 != null) {
         string = WidgetComponent3.formatText(string);

         try {
            this.apply(this.refAlt.computePath(string), string2, System.currentTimeMillis());
            return true;
         } catch (Throwable err2) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean matches(RegistryComponent4 arg) {
      if (arg == null) {
         return false;
      }

      String str = arg.getTextNext();
      return "ClickGUI".equalsIgnoreCase(str)
         || "Click GUI".equalsIgnoreCase(str)
         || "ArrayLists".equalsIgnoreCase(str)
         || "ArrayList".equalsIgnoreCase(str)
         || arg.getMain() == RegistryMode.REFCore;
   }

   public String formatTextMain(String string) {
      JsonObject jsonObject2 = this.computeJsonObject(string);
      return GSON.toJson(jsonObject2);
   }

   public JsonObject computeJsonObject(String string) {
      JsonObject jsonObject2 = new JsonObject();
      jsonObject2.addProperty("format_version", 4);
      jsonObject2.addProperty("client", "Kuro+");
      jsonObject2.addProperty("client_version", "1.0.0");
      SharedConstants.createGameVersion();
      jsonObject2.addProperty("minecraft_version", SharedConstants.getGameVersion().name());
      jsonObject2.addProperty("profile", string != null ? string : "default");
      jsonObject2.addProperty("updated_at", Instant.now().toString());
      JsonObject jsonObject3 = new JsonObject();
      RegistryComponent registryComponent = RegistryComponent.REF;
      if (registryComponent != null) {
         for (RegistryComponent4 registryComponent4 : registryComponent.getList()) {
            if (!matches(registryComponent4) && registryComponent4.check_28()) {
               String str = WidgetComponent.formatText(registryComponent4);
               jsonObject3.add(str, WidgetComponent.computeJsonObject(registryComponent4, true));
            }
         }
      }

      for (Map.Entry mapEntry : this.mapAlt.entrySet()) {
         if (!jsonObject3.has((String)mapEntry.getKey())) {
            jsonObject3.add((String)mapEntry.getKey(), (JsonElement)mapEntry.getValue());
         }
      }

      jsonObject2.add("modules", jsonObject3);
      return jsonObject2;
   }

   public String getTextSub() {
      JsonObject jsonObject2 = new JsonObject();
      jsonObject2.addProperty("format_version", 4);
      jsonObject2.addProperty("client", "Kuro+");
      jsonObject2.addProperty("client_version", "1.0.0");
      jsonObject2.addProperty("active_profile", this.text);
      jsonObject2.addProperty("combined_hud", true);
      JsonObject jsonObject3 = this.getJsonObject();
      jsonObject2.add("ui", jsonObject3);
      JsonObject jsonObject4 = new JsonObject();
      RegistryComponent registryComponent = RegistryComponent.REF;
      if (registryComponent != null) {
         for (RegistryComponent4 registryComponent4 : registryComponent.getList()) {
            if (matches(registryComponent4) && registryComponent4.check_28()) {
               String str = WidgetComponent.formatText(registryComponent4);
               jsonObject4.add(str, WidgetComponent.computeJsonObject(registryComponent4, true));
            }
         }
      }

      for (Map.Entry mapEntry : this.jsonObjectAlt.entrySet()) {
         RegistryComponent4 registryComponent42 = WidgetComponent.compute((String)mapEntry.getKey());
         if (registryComponent42 == null && !jsonObject4.has((String)mapEntry.getKey()) && ((JsonElement)mapEntry.getValue()).isJsonObject()) {
            jsonObject4.add((String)mapEntry.getKey(), ((JsonElement)mapEntry.getValue()).getAsJsonObject());
         }
      }

      jsonObject2.add("gui_modules", jsonObject4);
      return GSON.toJson(jsonObject2);
   }

   public String getTextAlt() {
      JsonObject jsonObject2 = new JsonObject();
      jsonObject2.addProperty("format_version", 4);
      jsonObject2.addProperty("updated_at", Instant.now().toString());
      JsonArray jsonArray = new JsonArray();

      for (String str : RefComponent.REF.getSet()) {
         jsonArray.add(str);
      }

      jsonObject2.add("friends", jsonArray);
      return GSON.toJson(jsonObject2);
   }

   public String getTextNext() {
      JsonObject jsonObject2 = new JsonObject();
      jsonObject2.addProperty("format_version", 4);
      jsonObject2.addProperty("updated_at", Instant.now().toString());
      JsonObject jsonObject3 = new JsonObject();

      for (String str : HudComponent.ajI) {
         HudComponent.Part part = HudComponent.computeAlt(str);
         JsonObject jsonObject4 = new JsonObject();
         jsonObject4.addProperty("x", part.ajQ);
         jsonObject4.addProperty("y", part.ajR);
         jsonObject4.addProperty("scale", part.amount);
         jsonObject4.addProperty("enabled", part.flag);
         jsonObject3.add(str, jsonObject4);
      }

      jsonObject2.add("elements", jsonObject3);
      return GSON.toJson(jsonObject2);
   }

   public synchronized JsonObject getJsonObjectAlt() {
      if (this.jsonObject == null) {
         this.jsonObject = new JsonObject();
      }

      return this.jsonObject;
   }

   public JsonObject getJsonObject() {
      JsonObject jsonObject2 = this.jsonObject != null ? this.jsonObject.deepCopy() : new JsonObject();

      try {
         jsonObject2.addProperty("theme", IoComponent3.REF.getTextMain());
         jsonObject2.addProperty("background", IoComponent3.REFAlt.getTextMain());
         jsonObject2.addProperty("scale", IoComponent3.REF_11.getDoubleMain());
      } catch (Exception err2) {
         DebugModule.apply("Configuration operation failed", err2);
      }

      jsonObject2.remove("panels");
      jsonObject2.remove("config_panel");
      jsonObject2.remove("configPanel");
      return jsonObject2;
   }

   public void applyAlt(JsonObject jsonObject) {
      if (jsonObject != null) {
         try {
            if (jsonObject.has("theme")) {
               IoComponent3.REF.apply(jsonObject.get("theme").getAsString());
            }

            if (jsonObject.has("background")) {
               IoComponent3.REFAlt.apply(jsonObject.get("background").getAsString());
            }

            if (jsonObject.has("scale")) {
               IoComponent3.REF_11.apply(jsonObject.get("scale").getAsDouble());
            }
         } catch (Exception err2) {
            DebugModule.apply("Configuration operation failed", err2);
         }
      }
   }

   public void apply(JsonObject jsonObject) {
      if (jsonObject != null) {
         RegistryComponent registryComponent = RegistryComponent.REF;
         if (registryComponent != null) {
            for (Map.Entry mapEntry : jsonObject.entrySet()) {
               if (((JsonElement)mapEntry.getValue()).isJsonObject()) {
                  RegistryComponent4 registryComponent4 = WidgetComponent.compute((String)mapEntry.getKey());
                  if (registryComponent4 != null && matches(registryComponent4)) {
                     WidgetComponent.apply(registryComponent4, ((JsonElement)mapEntry.getValue()).getAsJsonObject());
                  }
               }
            }
         }
      }
   }

   public void apply(Path path, String string, long l) throws IOException {
      this.computeObject(() -> {
         this.applyAlt(path, string, l);
         return null;
      });
   }

   public <T> T computeObject(Callable<T> callable) throws IOException {
      Future future = this.executorService.submit(callable);

      try {
         return (T)future.get();
      } catch (InterruptedException interruptedException) {
         Thread.currentThread().interrupt();
         throw new IOException("Interrupted during configuration IO", interruptedException);
      } catch (ExecutionException executionException) {
         throw new IOException("Configuration IO failed", executionException.getCause());
      }
   }

   public void applyAlt(Path path, String string, long l) throws IOException {
      Path filePath = path.getParent();
      if (filePath != null) {
         Files.createDirectories(filePath);
      }

      String str = path.getFileName().toString();
      String str2 = str.endsWith(".json") ? str.substring(0, str.length() - 5) : str;
      String str3 = path.toAbsolutePath().normalize().toString();
      Path filePath2 = this.refAlt.getPathAux().toAbsolutePath().normalize().relativize(path.toAbsolutePath().normalize()).getParent();
      Path filePath3 = filePath2 == null ? this.refAlt.getPath_10() : this.refAlt.getPath_10().resolve(filePath2);
      Long longObj = this.map.get(str3);
      if (Files.exists(path) && (longObj == null || l - longObj >= 600000L)) {
         try {
            Path filePath4 = filePath3.resolve(str2 + "." + l + ".json");
            Files.createDirectories(filePath3);
            Files.copy(path, filePath4, StandardCopyOption.REPLACE_EXISTING);
            this.map.put(str3, l);
         } catch (Throwable err2) {
            System.err.println("[Kuro+] Warning: Failed to create backup for " + str + ": " + err2);
         }
      }

      Path filePath5 = Files.createTempFile(filePath != null ? filePath : Path.of("."), str + ".", ".tmp");

      try {
         Files.writeString(filePath5, string, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);

         try {
            Files.move(filePath5, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
            Files.move(filePath5, path, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(filePath5);
      }

      this.apply(filePath3, str2);
   }

   public void apply(Path path, String string) {
      try {
         if (!Files.isDirectory(path)) {
            return;
         }

         ArrayList list = new ArrayList();

         try (DirectoryStream directoryStream = Files.newDirectoryStream(path, string + ".*.json")) {
            for (Path filePath : (Iterable<Path>)directoryStream) {
               String str = filePath.getFileName().toString().substring(string.length() + 1);
               if (str.matches("[0-9]+\\.json")) {
                  list.add(filePath);
               }
            }
         }

         if (list.size() > 5) {
            list.sort((routeVal, path2) -> {
               try {
                  return Files.getLastModifiedTime((Path)routeVal).compareTo(Files.getLastModifiedTime((Path)path2));
               } catch (IOException elem) {
                  return ((Path)routeVal).getFileName().toString().compareTo(((Path)path2).getFileName().toString());
               }
            });
            int num = list.size() - 5;

            for (int num2 = 0; num2 < num; num2++) {
               Files.deleteIfExists((Path)list.get(num2));
            }
         }
      } catch (Throwable err2) {
         System.err.println("[Kuro+] Warning: Failed to prune backups for " + string + ": " + err2);
      }
   }

   public JsonObject computeJsonObject(Path path) {
      if (!Files.exists(path)) {
         return null;
      }

      String str;
      try {
         str = Files.readString(path, StandardCharsets.UTF_8);
      } catch (Throwable err2) {
         this.applyAlt(path, "Cannot read file: " + err2.getMessage());
         return null;
      }

      try {
         JsonElement jsonElement = JsonParser.parseString(str);
         if (jsonElement != null && jsonElement.isJsonObject()) {
            return jsonElement.getAsJsonObject();
         }

         this.applyAlt(path, "Root element is not a JSON object");
         return null;
      } catch (Throwable err3) {
         this.applyAlt(path, err3.getMessage());
         return null;
      }
   }

   public void applyAlt(Path path, String string) {
      long longVal2 = System.currentTimeMillis();
      Path filePath = path.resolveSibling(path.getFileName().toString() + ".corrupt-" + longVal2);

      try {
         Files.move(path, filePath, StandardCopyOption.REPLACE_EXISTING);
         System.err.println("[Kuro+] Corrupt config file found: " + path.getFileName() + " (" + string + "), renamed to " + filePath.getFileName());
         NotifyComponent.apply("Config", "Corrupt config: " + path.getFileName() + ", restored defaults", NotifyComponent.Mode.BW);
      } catch (Throwable err2) {
         System.err.println("[Kuro+] Failed to rename corrupt config file: " + path + ": " + err2);
      }
   }

   public JsonObject computeJsonObjectAlt(String string) {
      if (string != null && !string.isBlank()) {
         string = WidgetComponent3.formatText(string);
         Path filePath = this.refAlt.computePath(string);
         return this.computeJsonObject(filePath);
      } else {
         return null;
      }
   }

   public String formatTextNext(String string) {
      if (!Files.exists(this.refAlt.computePath(string))) {
         return string;
      }

      for (int num = 2; num < 1000; num++) {
         String str = string + "_" + num;
         if (!Files.exists(this.refAlt.computePath(str))) {
            return str;
         }
      }

      return string;
   }

   public record Entry(float amount, float amountAlt, boolean flag, boolean flagAlt, boolean flagNext) {

      public float amountAltAlt() {
         return this.amount;
      }

      public float getFloat() {
         return this.amountAlt;
      }

      public boolean flagNextAlt() {
         return this.flag;
      }

      public boolean check() {
         return this.flagAlt;
      }

      public boolean checkAlt() {
         return this.flagNext;
      }
   }
}
