package kuro.hud.widget;

import java.io.File;
import java.nio.file.Path;
import net.minecraft.client.MinecraftClient;

public final class WidgetComponent3 {
   public final Path path;

   public WidgetComponent3(Path path) {
      this.path = path != null ? path : Path.of(".");
   }

   public static WidgetComponent3 get() {
      return new WidgetComponent3(getPath_11());
   }

   public static Path getPath_11() {
      try {
         MinecraftClient minecraftClient = MinecraftClient.getInstance();
         if (minecraftClient != null) {
            File file2 = minecraftClient.runDirectory;
            if (file2 != null) {
               return file2.toPath();
            }
         }
      } catch (Throwable err) {
      }

      return Path.of(".");
   }

   public Path getPathEx() {
      return this.path;
   }

   public Path getPathAux() {
      return this.path.resolve("kuroplus");
   }

   public Path getPathAlt() {
      return this.getPathAux().resolve("client.json");
   }

   public Path getPath() {
      return this.getPathAux().resolve("profiles");
   }

   public Path computePath(String string) {
      return this.getPath().resolve(formatText(string) + ".json");
   }

   public Path getPathExt() {
      return this.getPathAux().resolve("friends.json");
   }

   public Path getPathSub() {
      return this.getPathAux().resolve("hud.json");
   }

   public Path getPathCore() {
      return this.getPathAux().resolve("kuro_hud.json");
   }

   public Path getPath_10() {
      return this.getPathAux().resolve("backups");
   }

   public Path getPathMain() {
      return this.getPathAux().resolve("migration-backup");
   }

   public Path getPathExtra() {
      return this.getPathAux().resolve(".migrated-v2-v3");
   }

   public Path getPathNext() {
      return this.path.resolve("respect");
   }

   public static String formatText(String string) {
      return string != null && !string.isBlank() ? string.replaceAll("[^a-zA-Z0-9._-]", "_") : "default";
   }
}
