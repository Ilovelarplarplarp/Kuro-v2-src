package kuro.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import kuro.core.cfg.CfgComponent5;
import kuro.core.cfg.CfgComponent7;
import kuro.core.id.IdComponent4;
import kuro.core.util.UtilComponent7;
import kuro.event.KuroEvent2;
import kuro.event.KuroEvent6;
import kuro.hud.widget.WidgetComponent3;
import kuro.hud.widget.WidgetComponent4;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.render.gui.DebugModule;
import kuro.render.gui.GuiComponent18;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.screen.RegionmapModule;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public final class QolConfig {
   public static final Gson BY = new GsonBuilder().setPrettyPrinting().create();
   public static final QolConfig BZ = new QolConfig();
   public final Set<String> Ca = new LinkedHashSet<>();
   public final Map<String, String> Cb = new HashMap<>();
   public final Map<String, Set<String>> Cc = new HashMap<>();
   public final List<String> Cd = new ArrayList<>();
   public boolean flag;
   public boolean flagAlt;
   public boolean Ce;
   public String Cf;
   public String Cg;
   public boolean Ch;
   public boolean Ci;
   public final List<RegistryComponent4> Cj = new ArrayList<>();
   public long Ck;
   public long Cl;
   public Runnable Cm;
   public int Cn;
   public int Co;

   public static QolConfig get() {
      BZ.updateExtra();
      return BZ;
   }

   public static synchronized void updateCore() {
      if (!BZ.flagAlt) {
         BZ.flagAlt = true;
         KuroEvent2.REF.applyAlt(BZ);
         ClientTickEvents.END_CLIENT_TICK.register(BZ::apply);
      }
   }

   public Path getPath() {
      return WidgetComponent4.get().getAlt().getPathAux().resolve("qol.json");
   }

   public Path computePath(String string) {
      return WidgetComponent4.get().getAlt().getPathAux().resolve("hud-presets").resolve(WidgetComponent3.formatText(string) + ".json");
   }

   public synchronized void updateExtra() {
      if (!this.flag) {
         this.flag = true;

         try {
            Path filePath = this.getPath();
            if (!Files.exists(filePath)) {
               return;
            }

            JsonObject jsonObject = JsonParser.parseString(Files.readString(filePath)).getAsJsonObject();
            this.Ce = jsonObject.has("migratedOverviewKeyCtrl") && jsonObject.get("migratedOverviewKeyCtrl").getAsBoolean();
            if (jsonObject.has("favourites")) {
               for (JsonElement jsonElement : jsonObject.getAsJsonArray("favourites")) {
                  this.Ca.add(jsonElement.getAsString());
               }
            }

            if (jsonObject.has("serverProfiles")) {
               for (Entry mapEntry : jsonObject.getAsJsonObject("serverProfiles").entrySet()) {
                  this.Cb.put((String)mapEntry.getKey(), ((JsonElement)mapEntry.getValue()).getAsString());
               }
            }

            if (jsonObject.has("serverBlocks")) {
               for (Entry mapEntry2 : jsonObject.getAsJsonObject("serverBlocks").entrySet()) {
                  LinkedHashSet set2 = new LinkedHashSet();

                  for (JsonElement jsonElement2 : ((JsonElement)mapEntry2.getValue()).getAsJsonArray()) {
                     set2.add(jsonElement2.getAsString());
                  }

                  this.Cc.put((String)mapEntry2.getKey(), set2);
               }
            }

            if (jsonObject.has("hudPresets")) {
               for (JsonElement jsonElement3 : jsonObject.getAsJsonArray("hudPresets")) {
                  this.Cd.add(jsonElement3.getAsString());
               }
            }
         } catch (Exception err) {
            DebugModule.apply("Could not read qol.json", err);
         }
      }
   }

   public synchronized void updateNext() {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("migratedOverviewKeyCtrl", this.Ce);
      JsonArray jsonArray = new JsonArray();
      this.Ca.forEach(jsonArray::add);
      jsonObject.add("favourites", jsonArray);
      JsonObject jsonObject2 = new JsonObject();
      this.Cb.forEach(jsonObject2::addProperty);
      jsonObject.add("serverProfiles", jsonObject2);
      JsonObject jsonObject3 = new JsonObject();
      this.Cc.forEach((string, set) -> {
         JsonArray elem = new JsonArray();
         set.forEach(elem::add);
         jsonObject3.add(string, elem);
      });
      jsonObject.add("serverBlocks", jsonObject3);
      JsonArray jsonArray2 = new JsonArray();
      this.Cd.forEach(jsonArray2::add);
      jsonObject.add("hudPresets", jsonArray2);

      try {
         WidgetComponent4.get().apply(this.getPath(), BY.toJson(jsonObject), System.currentTimeMillis());
      } catch (Exception err) {
         DebugModule.apply("Could not save qol.json", err);
      }
   }

   public boolean checkExtra() {
      return this.Ce;
   }

   public void updateSub() {
      this.Ce = true;
      this.updateNext();
   }

   public boolean matches(RegistryComponent4 arg) {
      return this.Ca.contains(arg.getId());
   }

   public void apply(RegistryComponent4 arg) {
      if (!this.Ca.remove(arg.getId())) {
         this.Ca.add(arg.getId());
      }

      this.updateNext();
   }

   public List<RegistryComponent4> getListAlt() {
      ArrayList list = new ArrayList();

      for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
         if (this.Ca.contains(registryComponent4.getId())) {
            list.add(registryComponent4);
         }
      }

      return list;
   }

   public static String getText() {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      if (minecraftClient2.world != null && minecraftClient2.getCurrentServerEntry() != null && minecraftClient2.getCurrentServerEntry().address != null) {
         String str = minecraftClient2.getCurrentServerEntry().address.trim().toLowerCase(Locale.ROOT);
         int num = str.lastIndexOf(58);
         if (num > 0 && str.indexOf(58) == num) {
            str = str.substring(0, num);
         }

         return str.isEmpty() ? null : str;
      } else {
         return null;
      }
   }

   public String formatText(String string) {
      return string == null ? null : this.Cb.get(string);
   }

   public void apply(String string, String string2) {
      if (string != null) {
         if (string2.equals(this.Cb.get(string))) {
            this.Cb.remove(string);
         } else {
            this.Cb.put(string, string2);
         }

         this.updateNext();
      }
   }

   public static boolean matches(Predicate<ClickGUIModule> predicate) {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      return clickGUIModule != null && predicate.test(clickGUIModule);
   }

   public boolean checkMain() {
      return matches(arg -> arg.ref_10.getBoolean());
   }

   public boolean checkNext() {
      return matches(arg -> arg.ref_9.getBoolean());
   }

   public boolean matches(RegistryComponent4 arg, String string) {
      if (!this.checkMain()) {
         return false;
      }

      Set set2 = string == null ? null : this.Cc.get(string);
      return set2 != null && set2.contains(arg.getId());
   }

   public void apply(RegistryComponent4 arg, String string) {
      if (string != null) {
         Set set2 = this.Cc.computeIfAbsent(string, stringx -> new LinkedHashSet<>());
         if (!set2.remove(arg.getId())) {
            set2.add(arg.getId());
            if (arg.check_36()) {
               arg.applyExt(false);
            }
         }

         if (set2.isEmpty()) {
            this.Cc.remove(string);
         }

         this.updateNext();
      }
   }

   public void applyMain(String string) {
      this.Ck = System.currentTimeMillis();
      if (this.checkNext()) {
         WidgetComponent4 widgetComponent4 = WidgetComponent4.get();
         String str = this.formatText(string);
         if (str != null && widgetComponent4.getList().contains(str)) {
            if (!str.equals(widgetComponent4.getTextMain())) {
               if (this.Cg == null) {
                  this.Cg = widgetComponent4.getTextMain();
               }

               widgetComponent4.matchesSub(str);
               NotifyComponent.applyExtra("Config", "Loaded " + str + " for " + string);
            }
         } else if (string != null && this.Cg != null) {
            String str2 = this.Cg;
            this.Cg = null;
            if (widgetComponent4.getList().contains(str2) && !str2.equals(widgetComponent4.getTextMain())) {
               widgetComponent4.matchesSub(str2);
               NotifyComponent.applyExtra("Config", "Loaded " + str2);
            }
         }
      }
   }

   public boolean check() {
      return this.Ch || this.Ci || this.Cm != null;
   }

   public boolean checkAlt() {
      return this.Ch;
   }

   public void update() {
      RegistryComponent registryComponent = RegistryComponent.REF;
      if (!this.Ch) {
         this.Cj.clear();

         for (RegistryComponent4 registryComponent4 : registryComponent.getList()) {
            if (registryComponent4.check_36() && !WidgetComponent4.matches(registryComponent4)) {
               this.Cj.add(registryComponent4);
            }
         }

         registryComponent.apply(true);

         try {
            for (RegistryComponent4 registryComponent42 : this.Cj) {
               registryComponent42.applyExt(false);
            }
         } finally {
            registryComponent.apply(false);
         }

         this.Ch = true;
      } else {
         this.Ch = false;
         registryComponent.apply(true);

         try {
            String str = getText();

            for (RegistryComponent4 registryComponent43 : this.Cj) {
               if (!this.matches(registryComponent43, str)) {
                  registryComponent43.applyExt(true);
               }
            }
         } finally {
            registryComponent.apply(false);
         }

         this.Cj.clear();
         NotifyComponent.applyExtra("Panic", "Modules restored");
      }
   }

   public void updateMain() {
      this.Ci = !this.Ci;
   }

   public boolean matches(Runnable runnable) {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      if (clickGUIModule != null && clickGUIModule.refAux.getBoolean() && this.Cm == null) {
         this.Cm = runnable;
         this.Cn = 0;
         this.Co = 0;
         return true;
      } else {
         return false;
      }
   }

   public boolean checkSub() {
      if (this.Cm == null) {
         return false;
      }

      this.Cn++;
      return true;
   }

   public void apply(double d) {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      if (clickGUIModule != null && clickGUIModule.ref_8.getBoolean()) {
         long longVal = System.currentTimeMillis();
         if (longVal - this.Ck >= 3000L && !(d > 12.0) && !(d < 0.05)) {
            if (longVal - this.Cl >= 500L) {
               this.Cl = longVal;
               ArrayList list = new ArrayList();

               for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
                  if (registryComponent4.check_36() && registryComponent4.getMain() == RegistryMode.REFNext && !(registryComponent4 instanceof UtilComponent7)) {
                     registryComponent4.applyExt(false);
                     list.add(registryComponent4.getTextNext());
                  }
               }

               if (!list.isEmpty()) {
                  NotifyComponent.applyAlt("Setback", "Turned off " + String.join(", ", list));
               }
            }
         }
      }
   }

   public void updateAlt() {
      this.Ck = System.currentTimeMillis();
   }

   public List<String> getList() {
      return this.Cd;
   }

   public void applyNext(String string) {
      if (string != null && !string.isBlank()) {
         string = WidgetComponent3.formatText(string);

         try {
            Path filePath = this.computePath(string);
            Files.createDirectories(filePath.getParent());
            Files.writeString(filePath, RegionmapModule.getText());
            if (!this.Cd.contains(string)) {
               this.Cd.add(string);
            }

            this.updateNext();
            NotifyComponent.applySub("HUD", "Saved layout " + string);
         } catch (Exception err) {
            NotifyComponent.apply("HUD", "Could not save layout");
         }
      }
   }

   public void apply(String string) {
      try {
         RegionmapModule.apply(Files.readString(this.computePath(string)));
         NotifyComponent.applySub("HUD", "Loaded layout " + string);
      } catch (Exception err) {
         NotifyComponent.apply("HUD", "Could not load layout " + string);
      }
   }

   public void applyAlt(String string) {
      this.Cd.remove(string);

      try {
         Files.deleteIfExists(this.computePath(string));
      } catch (Exception err) {
      }

      this.updateNext();
   }

   @KuroEvent6
   public void apply(CfgComponent5 arg) {
      if (arg.checkAlt()) {
         this.apply(arg.getInt());
      }
   }

   @KuroEvent6
   public void apply(CfgComponent7 arg) {
      if (arg.checkNext() && arg.getIntAlt() != 0) {
         this.apply(1000 + arg.getIntAlt());
      }
   }

   public void apply(int i) {
      MinecraftClient minecraftClient2 = MinecraftClient.getInstance();
      if (i >= 0 && !GuiComponent18.matches(minecraftClient2) && !IdComponent4.REF.check()) {
         ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
         if (clickGUIModule != null) {
            if (i == clickGUIModule.refExtra.getInteger()) {
               this.update();
            } else if (i == clickGUIModule.refCore.getInteger()) {
               this.updateMain();
            }
         }
      }
   }

   public void apply(MinecraftClient minecraftClient) {
      this.updateExtra();
      if (this.Cm != null && (this.Cn > 0 || ++this.Co > 3)) {
         Runnable task = this.Cm;
         this.Cm = null;
         task.run();
      }

      String str = getText();
      if (!Objects.equals(str, this.Cf)) {
         this.Cf = str;
         if (minecraftClient.world != null) {
            this.applyMain(str);
         }
      }

      if (str != null && this.Cc.containsKey(str) && this.checkMain()) {
         for (RegistryComponent4 registryComponent4 : RegistryComponent.REF.getList()) {
            if (registryComponent4.check_36() && this.matches(registryComponent4, str)) {
               registryComponent4.applyExt(false);
               NotifyComponent.applyAlt(registryComponent4.getTextNext(), "Blocked on " + str);
            }
         }
      }
   }
}
