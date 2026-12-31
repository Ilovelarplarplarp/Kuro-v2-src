package kuro.ui.menu;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ProcessBuilder.Redirect;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import org.lwjgl.opengl.GL;

public final class MenuComponent6 {
   public static final String UZ = "kuroplus-menu.properties";
   public static final String Va = "classicMenu";
   public static final String Vb = "background";
   public static final String Vc = "default";
   public static final String Vd = "christmas";
   public static final String Ve = "custom";
   public static final String Vf = "video";
   public static final long Vg = 26214400L;
   public static Properties Vh;
   public static Boolean Vi;
   public static String Vj;
   public static final String Vk = "favouriteWorlds";
   public static final String Vl = "favouriteServers";

   public static boolean check() {
      if (!checkNext()) {
         return true;
      }

      if (Vi == null) {
         Vi = Boolean.parseBoolean(getProperties().getProperty("classicMenu", "false"));
      }

      return Vi;
   }

   public static boolean checkAlt() {
      return !check();
   }

   public static void apply(boolean bl) {
      Vi = bl;
      getProperties().setProperty("classicMenu", Boolean.toString(bl));
      update();
   }

   public static String getText() {
      if (Vj == null) {
         String str = getProperties().getProperty("background", "christmas");
         Vj = !str.equals("default") && !str.equals("custom") && !str.equals("video") ? "christmas" : str;
      }

      return Vj;
   }

   public static void apply(String string) {
      Vj = string;
      getProperties().setProperty("background", string);
      update();
   }

   public static boolean matches(String string, String string2) {
      return computeSet(string).contains(string2);
   }

   public static Set<String> computeSet(String string) {
      String str = getProperties().getProperty(string, "");
      return str.isEmpty() ? Set.of() : new LinkedHashSet<>(List.of(str.split("\n")));
   }

   public static void apply(String string, String string2) {
      LinkedHashSet set = new LinkedHashSet<>(computeSet(string));
      if (!set.remove(string2)) {
         set.add(string2);
      }

      getProperties().setProperty(string, String.join("\n", set));
      update();
   }

   public static Path getPath() {
      return FabricLoader.getInstance().getConfigDir().resolve("kuroplus-menu-background.img");
   }

   public static Path getPathNext() {
      return FabricLoader.getInstance().getConfigDir().resolve("kuroplus-menu-video");
   }

   public static String formatText(Path path) {
      try {
         if (path != null && Files.isRegularFile(path)) {
            if (Files.size(path) > 26214400L) {
               return "That picture is over 25 MB";
            }

            byte[] byteValArr = new byte[8];

            try (InputStream inStream = Files.newInputStream(path)) {
               if (!matches(byteValArr, inStream.readNBytes(byteValArr, 0, byteValArr.length))) {
                  return "Use a PNG or JPG picture";
               }
            }

            Files.createDirectories(getPath().getParent());
            Files.copy(path, getPath(), StandardCopyOption.REPLACE_EXISTING);
            return null;
         } else {
            return "That file can't be read";
         }
      } catch (IOException | RuntimeException err) {
         return "That file can't be read";
      }
   }

   public static String formatTextAlt(Path path) {
      Path filePath = getPathNext().resolveSibling("kuroplus-menu-video.new");

      try {
         if (path != null && Files.isRegularFile(path)) {
            apply(filePath);
            Files.createDirectories(filePath);

            Process process;
            try {
               process = new ProcessBuilder(
                     "ffmpeg",
                     "-y",
                     "-v",
                     "error",
                     "-i",
                     path.toAbsolutePath().toString(),
                     "-t",
                     "30",
                     "-vf",
                     "fps=15,scale='min(1920,iw)':-2",
                     "-q:v",
                     "6",
                     "f%05d.jpg"
                  )
                  .directory(filePath.toFile())
                  .redirectErrorStream(true)
                  .redirectOutput(Redirect.DISCARD)
                  .start();
            } catch (IOException ioErr) {
               return "Video upload needs ffmpeg installed (ffmpeg.org)";
            }

            if (!process.waitFor(180L, TimeUnit.SECONDS)) {
               process.destroyForcibly();
               return "Converting that video took too long";
            }

            boolean flag;
            try (Stream<Path> stream2 = Files.list(filePath)) {
               flag = stream2.findAny().isPresent();
            }

            if (process.exitValue() == 0 && flag) {
               apply(getPathNext());
               Files.move(filePath, getPathNext());
               return null;
            } else {
               return "That video can't be read";
            }
         } else {
            return "That file can't be read";
         }
      } catch (InterruptedException interruptedException) {
         Thread.currentThread().interrupt();
         return "Converting was interrupted";
      } catch (IOException | RuntimeException err) {
         return "That video can't be saved";
      }
   }

   public static void apply(Path path) throws IOException {
      if (Files.isDirectory(path)) {
         try (Stream<Path> stream2 = Files.list(path)) {
            for (Path filePath : (Iterable<Path>)() -> stream2.iterator()) {
               Files.delete(filePath);
            }
         }

         Files.delete(path);
      }
   }

   public static boolean matches(byte[] bs, int i) {
      return i >= 8 && (bs[0] & 255) == 137 && bs[1] == 80 && bs[2] == 78 && bs[3] == 71
         ? true
         : i >= 3 && (bs[0] & 255) == 255 && (bs[1] & 255) == 216 && (bs[2] & 255) == 255;
   }

   public static Properties getProperties() {
      if (Vh == null) {
         Vh = new Properties();

         try {
            if (Files.exists(getPathAlt())) {
               try (InputStream inStream = Files.newInputStream(getPathAlt())) {
                  Vh.load(inStream);
               }
            }
         } catch (IOException | RuntimeException err) {
         }
      }

      return Vh;
   }

   public static void update() {
      try {
         Files.createDirectories(getPathAlt().getParent());

         try (OutputStream outStream = Files.newOutputStream(getPathAlt())) {
            Vh.store(outStream, "Kuro+ menu: classicMenu=true uses Minecraft's default menus; background=default|christmas|custom|video");
         }
      } catch (IOException | RuntimeException err) {
      }
   }

   public static boolean checkNext() {
      try {
         GL.getCapabilities();
         return true;
      } catch (IllegalStateException illegalStateException) {
         return false;
      }
   }

   public static Path getPathAlt() {
      return FabricLoader.getInstance().getConfigDir().resolve("kuroplus-menu.properties");
   }
}
