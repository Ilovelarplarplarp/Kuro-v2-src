package kuro.hud.widget;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuroplus.api.LegacyProfileFields;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.Map.Entry;
import kuro.core.world.WorldComponent9;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;

public final class WidgetComponent6 {
   public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   public final WidgetComponent3 ref;

   public WidgetComponent6(WidgetComponent3 arg) {
      this.ref = arg;
   }

   public void apply(Map<Integer, Integer> map) {
      this.apply(map, new JsonObject());
   }

   public void apply(Map<Integer, Integer> map, JsonObject jsonObject) {
      if (this.ref != null) {
         Path filePath = this.ref.getPathExtra();
         if (!Files.exists(filePath)) {
            Path filePath2 = this.ref.getPathNext();
            if (!Files.isDirectory(filePath2)) {
               this.apply(0, 0, "No legacy directory found");
            } else if (map != null) {
               try {
                  if (!LegacyProfileFields.covers(LegacyProfileFields.scan(this.ref.getPathEx()), map)) {
                     return;
                  }
               } catch (IOException ioErr) {
                  System.err.println("[Kuro+] Legacy profile migration deferred: " + ioErr.getMessage());
                  return;
               }

               int num = 0;
               int num2 = 0;
               int num3 = 0;

               try {
                  String str = DateTimeFormatter.ISO_INSTANT.format(Instant.now()).replaceAll("[:.]", "-");
                  Path filePath3 = this.ref.getPathMain().resolve(str);
                  apply(filePath2, filePath3);
                  Path filePath4 = filePath2.resolve("configs");
                  JsonObject jsonObject3 = new JsonObject();
                  if (Files.isDirectory(filePath4)) {
                     try (DirectoryStream directoryStream = Files.newDirectoryStream(filePath4, "*.json")) {
                        for (Path filePath5 : (Iterable<Path>)directoryStream) {
                           String str2 = filePath5.getFileName().toString();
                           if (!"hud.json".equalsIgnoreCase(str2)) {
                              try {
                                 String str3 = Files.readString(filePath5, StandardCharsets.UTF_8);
                                 JsonElement jsonElement = JsonParser.parseString(str3);
                                 if (jsonElement.isJsonObject()) {
                                    JsonObject jsonObject4 = jsonElement.getAsJsonObject();
                                    String str4 = str2.replace(".json", "");
                                    String str5 = str4;

                                    for (int num4 = 1; Files.exists(this.ref.computePath(str5)); num4++) {
                                       str5 = str4 + "-legacy" + (num4 == 1 ? "" : "-" + num4);
                                    }

                                    JsonObject jsonObject5 = this.computeJsonObject(jsonObject4, str5, jsonObject3, map);
                                    if (matches(this.ref.computePath(str5), GSON.toJson(jsonObject5))) {
                                       num++;
                                    }
                                 }
                              } catch (Throwable err2) {
                                 num3++;
                                 System.err.println("[Kuro+] Failed to migrate profile " + str2 + ": " + err2);
                              }
                           }
                        }
                     }
                  }

                  Path filePath6 = filePath2.resolve("gui.json");
                  JsonObject jsonObject6 = new JsonObject();
                  JsonObject jsonObject7 = new JsonObject();
                  if (Files.exists(filePath6)) {
                     try {
                        String str6 = Files.readString(filePath6, StandardCharsets.UTF_8);
                        JsonElement jsonElement2 = JsonParser.parseString(str6);
                        if (jsonElement2.isJsonObject()) {
                           JsonObject jsonObject8 = jsonElement2.getAsJsonObject();
                           if (jsonObject8.has("panels")) {
                              jsonObject6.add("panels", jsonObject8.get("panels"));
                           }

                           if (jsonObject8.has("configPanel")) {
                              jsonObject6.add("config_panel", jsonObject8.get("configPanel"));
                           }

                           if (jsonObject8.has("panelMode")) {
                              jsonObject6.add("panel_mode", jsonObject8.get("panelMode"));
                           }

                           if (jsonObject8.has("friends") && jsonObject8.get("friends").isJsonArray()) {
                              JsonArray jsonArray = jsonObject8.getAsJsonArray("friends");
                              JsonObject jsonObject9 = new JsonObject();
                              jsonObject9.addProperty("format_version", 4);
                              jsonObject9.addProperty("updated_at", Instant.now().toString());
                              jsonObject9.add("friends", jsonArray);
                              if (matches(this.ref.getPathExt(), GSON.toJson(jsonObject9))) {
                                 num2 = jsonArray.size();
                              }
                           }

                           for (Entry mapEntry : jsonObject8.entrySet()) {
                              String str7 = (String)mapEntry.getKey();
                              if (!"panels".equals(str7)
                                 && !"configPanel".equals(str7)
                                 && !"panelMode".equals(str7)
                                 && !"friends".equals(str7)
                                 && ((JsonElement)mapEntry.getValue()).isJsonObject()) {
                                 RegistryComponent4 registryComponent4 = WidgetComponent.compute(str7);
                                 String str8 = registryComponent4 != null ? WidgetComponent.formatText(registryComponent4) : str7;
                                 jsonObject7.add(str8, this.computeJsonObject(registryComponent4, ((JsonElement)mapEntry.getValue()).getAsJsonObject(), map));
                              }
                           }
                        }
                     } catch (Throwable err3) {
                        num3++;
                        System.err.println("[Kuro+] Failed to migrate gui.json: " + err3);
                     }
                  }

                  for (Entry mapEntry2 : jsonObject3.entrySet()) {
                     if (!jsonObject7.has((String)mapEntry2.getKey())) {
                        jsonObject7.add((String)mapEntry2.getKey(), (JsonElement)mapEntry2.getValue());
                     }
                  }

                  JsonObject jsonObject10 = new JsonObject();
                  jsonObject10.addProperty("format_version", 4);
                  jsonObject10.addProperty("client", "Kuro+");
                  jsonObject10.addProperty("client_version", "1.0.0");
                  jsonObject10.addProperty("active_profile", "default");

                  for (Entry mapEntry3 : jsonObject.entrySet()) {
                     if (!jsonObject6.has((String)mapEntry3.getKey())) {
                        jsonObject6.add((String)mapEntry3.getKey(), (JsonElement)mapEntry3.getValue());
                     }
                  }

                  jsonObject10.add("ui", jsonObject6);
                  jsonObject10.add("gui_modules", jsonObject7);
                  matches(this.ref.getPathAlt(), GSON.toJson(jsonObject10));
                  Path filePath7 = filePath2.resolve("configs").resolve("hud.json");
                  if (Files.exists(filePath7)) {
                     try {
                        String str9 = Files.readString(filePath7, StandardCharsets.UTF_8);
                        JsonElement jsonElement3 = JsonParser.parseString(str9);
                        if (jsonElement3.isJsonObject()) {
                           JsonObject jsonObject11 = new JsonObject();
                           jsonObject11.addProperty("format_version", 4);
                           jsonObject11.addProperty("updated_at", Instant.now().toString());
                           jsonObject11.add("elements", jsonElement3.getAsJsonObject());
                           matches(this.ref.getPathSub(), GSON.toJson(jsonObject11));
                        }
                     } catch (Throwable err4) {
                        num3++;
                        System.err.println("[Kuro+] Failed to migrate hud.json: " + err4);
                     }
                  }

                  this.apply(num, num2, num3 == 0 ? "SUCCESS" : "PARTIAL_FAILURES: " + num3);
                  System.out.println("[Kuro+] Legacy migration complete: " + num + " profiles, " + num2 + " friends migrated.");
               } catch (Throwable err5) {
                  System.err.println("[Kuro+] Migration failed: " + err5);
                  this.apply(num, num2, "FAILED: " + err5.getMessage());
               }
            }
         }
      }
   }

   public JsonObject computeJsonObject(JsonObject jsonObject, String string, JsonObject jsonObject2, Map<Integer, Integer> map) {
      JsonObject jsonObject3 = new JsonObject();
      jsonObject3.addProperty("format_version", 4);
      jsonObject3.addProperty("client", "Kuro+");
      jsonObject3.addProperty("client_version", "1.0.0");
      jsonObject3.addProperty("minecraft_version", "26.1.2");
      jsonObject3.addProperty("profile", string);
      jsonObject3.addProperty("updated_at", Instant.now().toString());
      JsonObject jsonObject4 = new JsonObject();
      JsonObject jsonObject5 = new JsonObject();
      com.google.gson.JsonElement jsonElement = jsonObject.has("modules") ? jsonObject.get("modules") : jsonObject;
      if (jsonElement.isJsonObject()) {
         JsonObject jsonObject6 = jsonElement.getAsJsonObject();

         for (Entry mapEntry : jsonObject6.entrySet()) {
            String str = (String)mapEntry.getKey();
            if (!"format_version".equals(str)
               && !"profile".equals(str)
               && !"client".equals(str)
               && !"client_version".equals(str)
               && !"minecraft_version".equals(str)
               && !"updated_at".equals(str)
               && ((JsonElement)mapEntry.getValue()).isJsonObject()) {
               JsonObject jsonObject7 = ((JsonElement)mapEntry.getValue()).getAsJsonObject();
               RegistryComponent4 registryComponent4 = WidgetComponent.compute(str);
               if (registryComponent4 != null && matches(registryComponent4)) {
                  String str2 = WidgetComponent.formatText(registryComponent4);
                  jsonObject2.add(str2, this.computeJsonObject(registryComponent4, jsonObject7, map));
               } else if (registryComponent4 != null) {
                  String str3 = WidgetComponent.formatText(registryComponent4);
                  jsonObject4.add(str3, this.computeJsonObject(registryComponent4, jsonObject7, map));
               } else {
                  jsonObject5.add(str, jsonObject7.deepCopy());
               }
            }
         }
      }

      jsonObject3.add("modules", jsonObject4);
      if (!jsonObject5.isEmpty()) {
         jsonObject3.add("_unknown_modules", jsonObject5);
      }

      return jsonObject3;
   }

   public JsonObject computeJsonObject(RegistryComponent4 arg, JsonObject jsonObject, Map<Integer, Integer> map) {
      JsonObject jsonObject3 = new JsonObject();
      int num = LegacyProfileFields.shape(jsonObject);
      Integer numObj = num == 0 ? 0 : (Integer)map.get(num);
      if (numObj == null) {
         throw new IllegalArgumentException("Legacy profile layout changed after authorization");
      }

      JsonElement jsonElement = LegacyProfileFields.field(jsonObject, numObj, 0);
      JsonElement jsonElement2 = LegacyProfileFields.field(jsonObject, numObj, 1);
      boolean flag = jsonElement == null ? arg != null && arg.check_36() : jsonElement.getAsBoolean();
      int num2 = jsonElement2 == null ? (arg == null ? -1 : arg.getInt()) : jsonElement2.getAsInt();
      jsonObject3.addProperty("enabled", flag);
      jsonObject3.addProperty("key", num2);
      JsonObject jsonObject4 = new JsonObject();
      JsonObject jsonObject5 = new JsonObject();
      JsonElement jsonElement3 = LegacyProfileFields.field(jsonObject, numObj, 2);
      if (jsonElement3 != null && jsonElement3.isJsonObject()) {
         JsonObject jsonObject6 = arg == null ? jsonElement3.getAsJsonObject() : WidgetComponent.computeJsonObject(arg, jsonElement3.getAsJsonObject());

         for (Entry mapEntry : jsonObject6.entrySet()) {
            String str = (String)mapEntry.getKey();
            JsonElement jsonElement4 = (JsonElement)mapEntry.getValue();
            WorldComponent9 worldComponent9 = null;
            if (arg != null) {
               for (WorldComponent9 worldComponent92 : arg.getListNext()) {
                  if (worldComponent92.getTextAlt().equalsIgnoreCase(str)) {
                     worldComponent9 = worldComponent92;
                     break;
                  }
               }
            }

            if (worldComponent9 != null) {
               WidgetComponent.apply(worldComponent9, jsonElement4);
               jsonObject4.add(worldComponent9.getTextAlt(), WidgetComponent.computeJsonObject(worldComponent9));
            } else {
               jsonObject5.add(str, jsonElement4.deepCopy());
            }
         }
      }

      jsonObject3.add("settings", jsonObject4);
      if (!jsonObject5.isEmpty()) {
         jsonObject3.add("_unknown", jsonObject5);
      }

      return jsonObject3;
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

   public void apply(int i, int j, String string) {
      try {
         JsonObject jsonObject3 = new JsonObject();
         jsonObject3.addProperty("format_version", 4);
         jsonObject3.addProperty("migrated_at", Instant.now().toString());
         jsonObject3.addProperty("source", this.ref.getPathNext().toAbsolutePath().toString());
         jsonObject3.addProperty("profiles_migrated", i);
         jsonObject3.addProperty("friends_migrated", j);
         jsonObject3.addProperty("status", string);
         Path filePath = this.ref.getPathExtra();
         Files.createDirectories(filePath.getParent());
         Files.writeString(
            filePath, GSON.toJson(jsonObject3), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE
         );
      } catch (Throwable err2) {
         System.err.println("[Kuro+] Failed to write migration marker: " + err2);
      }
   }

   public static void apply(Path path, Path path2) throws IOException {
      Files.createDirectories(path2);
      Files.walkFileTree(path, new Part(path, path2));
   }

   public static boolean matches(Path path, String string) throws IOException {
      Path filePath = path.getParent();
      Files.createDirectories(filePath);
      Path filePath2 = Files.createTempFile(filePath, "legacy-", ".tmp");

      try {
         Files.writeString(filePath2, string, StandardCharsets.UTF_8);
         Files.move(filePath2, path);
         return true;
      } catch (FileAlreadyExistsException fileAlreadyExistsException) {
         return false;
      } finally {
         Files.deleteIfExists(filePath2);
      }
   }

   public static class Part extends SimpleFileVisitor<Path> {
      public final Path source;
      public final Path target;

      public Part(Path source, Path target) {
         this.source = source;
         this.target = target;
      }

      public java.nio.file.FileVisitResult preVisitDirectory(Path path, java.nio.file.attribute.BasicFileAttributes attrs) throws IOException {
         Path filePath = this.source.relativize(path);
         Files.createDirectories(this.target.resolve(filePath));
         return java.nio.file.FileVisitResult.CONTINUE;
      }

      public java.nio.file.FileVisitResult visitFile(Path path, java.nio.file.attribute.BasicFileAttributes attrs) throws IOException {
         Path filePath = this.source.relativize(path);
         Files.copy(path, this.target.resolve(filePath), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
         return java.nio.file.FileVisitResult.CONTINUE;
      }
   }
}
