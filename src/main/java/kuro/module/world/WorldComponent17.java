package kuro.module.world;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kuro.core.cfg.CfgComponent21;
import kuro.core.cfg.CfgComponent9;
import kuro.event.KuroEvent6;
import kuro.hud.widget.WidgetComponent3;
import kuro.hud.widget.WidgetComponent4;
import kuro.module.registry.RegistryApi;
import kuro.module.registry.RegistryComponent4;
import kuro.module.registry.RegistryMode;
import kuro.ui.notify.NotifyComponent;
import kuro.ui.widget.WidgetComponent5;
import net.minecraft.client.world.ClientWorld;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

public class WorldComponent17 extends RegistryComponent4 implements RegistryApi {
   public static final int COUNT = 5000;
   public static final double VALUE = 3.0E7;
   public static final String TEXT = "[+-]?(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?";
   public static final String TEXTAlt = "[\\s,;]+";
   public static final Pattern PATTERN = Pattern.compile(
      "([+-]?(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?)[\\s,;]+([+-]?(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?)(?:[\\s,;]+([+-]?(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?))?"
   );
   public static final Pattern PATTERNAlt = Pattern.compile("(?<![\\p{Alnum}_.+-])" + PATTERN + "(?![\\p{Alnum}_.])");
   public final kuro.core.world.WorldComponent8 ref = new kuro.core.world.WorldComponent8("Beam", "Vertical beacon line in world", true);
   public final kuro.core.world.WorldComponent8 refAlt = new kuro.core.world.WorldComponent8("Tracers", "Line to the nearest waypoint", true);
   public final kuro.core.world.WorldComponent8 refNext = new kuro.core.world.WorldComponent8("Distance", "Show distance on waypoint tags", true);
   public final kuro.core.world.WorldComponent8 refMain = new kuro.core.world.WorldComponent8("Death Point", "Mark where you died", true);
   public final kuro.core.world.WorldComponent10 refSub = new kuro.core.world.WorldComponent10("Range", "Max render distance", 10000.0, 100.0, 3.0E7, 100.0);
   public final kuro.core.world.WorldComponent5 refExtra = new kuro.core.world.WorldComponent5("File 1", "Imported list for layer 1", "");
   public final kuro.core.world.WorldComponent5 refCore = new kuro.core.world.WorldComponent5("File 2", "Imported list for layer 2", "");
   public final kuro.core.world.WorldComponent6 refAux = new kuro.core.world.WorldComponent6("Layer 1 Color", "Colour for layer 1", -11563777);
   public final kuro.core.world.WorldComponent6 ref_8 = new kuro.core.world.WorldComponent6("Layer 2 Color", "Colour for layer 2", -1);
   public List<WorldComponent17.Entry> list = List.of();
   public List<WorldComponent17.Entry> listAlt = List.of();
   public final List<WorldComponent17.Entry> listNext = new ArrayList<>();
   public WorldComponent17.Entry ref_9;
   public ClientWorld clientWorld;
   public String text = "";
   public boolean flag;
   public int count;
   public boolean flagAlt;

   public WorldComponent17() {
      super("Waypoints", "World markers and coordinate list overlays", RegistryMode.REFMain);
      this.apply(this.ref, this.refAlt, this.refNext, this.refMain, this.refSub, this.refExtra, this.refCore, this.refAux, this.ref_8);
      this.refExtra.compute(() -> false);
      this.refCore.compute(() -> false);
      this.refExtra.compute(string -> this.applyAlt(0));
      this.refCore.compute(string -> this.applyAlt(1));
   }

   public void apply(String string) {
      this.listNext.removeIf(arg -> arg.text != null && arg.text.startsWith(string));
   }

   public List<WorldComponent17.Entry> getList() {
      ArrayList list2 = new ArrayList(this.list.size() + this.listAlt.size() + this.listNext.size() + 1);
      int num = this.refAux.getInteger() | 0xFF000000;
      int num2 = this.ref_8.getInteger() | 0xFF000000;

      for (WorldComponent17.Entry mapEntry : this.list) {
         list2.add(new WorldComponent17.Entry(mapEntry.text, mapEntry.value, mapEntry.valueAlt, mapEntry.valueNext, num));
      }

      for (WorldComponent17.Entry mapEntry2 : this.listAlt) {
         list2.add(new WorldComponent17.Entry(mapEntry2.text, mapEntry2.value, mapEntry2.valueAlt, mapEntry2.valueNext, num2));
      }

      list2.addAll(this.listNext);
      if (this.refMain.getBoolean() && this.ref_9 != null && this.mc.world == this.clientWorld) {
         list2.add(this.ref_9);
      }

      return list2;
   }

   public void apply(String string, int i, int j, int k) {
      this.listNext.removeIf(arg -> arg.textAlt().equalsIgnoreCase(string));
      this.listNext.add(new WorldComponent17.Entry(string, i + 0.5, j, k + 0.5, -43606));
   }

   @Override
   public void update() {
      this.applyAlt(0);
      this.applyAlt(1);
   }

   @KuroEvent6
   public void apply(CfgComponent9 arg) {
      if (!arg.checkNext()) {
         if (this.mc.player != null && this.mc.world != null) {
            boolean flag2 = this.mc.player.isDead();
            if (flag2 && !this.flagAlt && this.refMain.getBoolean()) {
               this.ref_9 = new WorldComponent17.Entry("Death", this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ(), -1);
               this.clientWorld = this.mc.world;
            }

            this.flagAlt = flag2;
         } else {
            this.flagAlt = false;
         }
      }
   }

   @KuroEvent6
   public void apply(CfgComponent21 arg) {
      this.ref_9 = null;
      this.clientWorld = null;
      this.flagAlt = false;
   }

   @Override
   public void updateAlt() {
      this.ref_9 = null;
      this.clientWorld = null;
      this.flagAlt = false;
   }

   @Override
   public int getIntAlt() {
      return 2;
   }

   @Override
   public String formatText(int i) {
      return matchesAlt(i) ? "File " + (i + 1) : "";
   }

   @Override
   public String formatTextAlt(int i) {
      if (!matchesAlt(i)) {
         return "";
      }

      List list2 = i == 0 ? this.list : this.listAlt;
      return list2.isEmpty() ? "" : list2.size() + " pts";
   }

   @Override
   public void updateMain() {
      this.apply(0);
   }

   @Override
   public void apply(int i) {
      if (matchesAlt(i) && !this.flag) {
         if (!this.matches(i)) {
            this.flag = true;
            int num = this.count;
            String str = WidgetComponent4.get().getTextMain();
            this.text = "Choose a .txt for file " + (i + 1);
            Path filePath = getPath();
            Thread thread = new Thread(() -> {
               String elem = null;
               Throwable err = null;

               try {
                  Files.createDirectories(filePath);
                  elem = formatText(i, filePath);
               } catch (Throwable err2) {
                  err = err2;
               }

               String str2 = elem;
               Throwable err3 = err;
               this.mc.execute(() -> {
                  this.flag = false;
                  if (num == this.count && str.equals(WidgetComponent4.get().getTextMain())) {
                     if (str2 != null) {
                        this.apply(i, computePath(str2, i));
                     } else if (err3 != null) {
                        this.apply("Couldn't open a file picker. Copy a waypoint list or file path and press Import.", NotifyComponent.Mode.BV);
                     } else {
                        this.text = "Import cancelled";
                     }
                  }
               });
            }, "kuro-waypoint-picker");
            thread.setDaemon(true);
            thread.start();
         }
      }
   }

   public static String formatText(int i, Path path) {
      MemoryStack memoryStack = MemoryStack.stackPush();

      String str;
      try {
         PointerBuffer pointerBuffer = memoryStack.mallocPointer(1);
         pointerBuffer.put(memoryStack.UTF8("*.txt"));
         pointerBuffer.flip();
         str = TinyFileDialogs.tinyfd_openFileDialog(
            "Import waypoints - file " + (i + 1), path.toAbsolutePath() + File.separator, pointerBuffer, "Waypoint lists (*.txt)", false
         );
      } catch (Throwable err) {
         if (memoryStack != null) {
            try {
               memoryStack.close();
            } catch (Throwable err2) {
               err.addSuppressed(err2);
            }
         }

         throw err;
      }

      if (memoryStack != null) {
         memoryStack.close();
      }

      return str;
   }

   public void apply(int i, Path path) {
      if (path != null && Files.isRegularFile(path)) {
         this.apply(i, path, null);
      } else {
         this.apply("That file can't be read", NotifyComponent.Mode.BW);
      }
   }

   public boolean matches(int i) {
      String str;
      try {
         str = WidgetComponent5.getText();
      } catch (RuntimeException err) {
         return false;
      }

      if (str.isBlank()) {
         return false;
      }

      String str2 = formatText(str);
      if (str2.indexOf(10) < 0 && str2.indexOf(13) < 0 && str2.toLowerCase(Locale.ROOT).endsWith(".txt")) {
         Path filePath = computePath(str2, i);
         if (filePath != null && Files.isRegularFile(filePath)) {
            this.apply(i, filePath);
            return true;
         }
      }

      if (!(i == 0 ? this.list : this.listAlt).isEmpty()) {
         return false;
      }

      if (str.lines().noneMatch(string -> compute(string, 1) != null)) {
         return false;
      }

      this.apply(i, null, str);
      return true;
   }

   public void apply(int i, Path path, String string) {
      Path filePath = computePath(i);
      Path filePath2 = null;

      try {
         Files.createDirectories(filePath.getParent());
         filePath2 = Files.createTempFile(filePath.getParent(), "waypoints-", ".tmp");
         if (path != null) {
            Files.copy(path, filePath2, StandardCopyOption.REPLACE_EXISTING);
         } else {
            Files.writeString(filePath2, string, StandardCharsets.UTF_8);
         }

         List list2 = computeList(filePath2);
         if (!list2.isEmpty()) {
            try {
               Files.move(filePath2, filePath, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
               Files.move(filePath2, filePath, StandardCopyOption.REPLACE_EXISTING);
            }

            this.compute(i).apply(WidgetComponent3.getPath_11().toAbsolutePath().normalize().relativize(filePath.toAbsolutePath().normalize()).toString());
            if (!this.check_36()) {
               this.applyExt(true);
            }

            this.apply(i, list2);
            WidgetComponent4.get().updateExtra();
            this.apply(list2.size() + " points in file " + (i + 1), NotifyComponent.Mode.BU);
            return;
         }

         this.apply("No valid waypoints found", NotifyComponent.Mode.BV);
      } catch (IOException | RuntimeException err) {
         this.apply("Couldn't import file " + (i + 1), NotifyComponent.Mode.BW);
         return;
      } finally {
         if (filePath2 != null) {
            try {
               Files.deleteIfExists(filePath2);
            } catch (IOException ioErr) {
            }
         }
      }
   }

   @Override
   public void updateNext() {
      this.applyNext(0);
      this.applyNext(1);
      this.ref_9 = null;
      this.clientWorld = null;
   }

   @Override
   public void applyNext(int i) {
      if (matchesAlt(i)) {
         this.count++;

         try {
            Files.deleteIfExists(computePath(i));
         } catch (IOException ioErr) {
            this.apply("Couldn't clear file " + (i + 1), NotifyComponent.Mode.BW);
            return;
         }

         this.compute(i).apply("");
         this.apply(i, List.of());
         WidgetComponent4.get().updateExtra();
         this.text = "Cleared file " + (i + 1);
      }
   }

   @Override
   public String getTextAlt() {
      return this.text;
   }

   public void applyAlt(int i) {
      Path filePath = computePath(this.compute(i).getText(), i);
      this.apply(i, List.of());
      if (filePath != null && Files.isRegularFile(filePath)) {
         try {
            List list2 = computeList(filePath);
            this.apply(i, list2);
            this.text = "File " + (i + 1) + ": " + list2.size() + " points";
         } catch (IOException ioErr) {
            this.text = "Couldn't read file " + (i + 1);
         }
      }
   }

   public static List<WorldComponent17.Entry> computeList(Path path) throws IOException {
      LinkedHashSet set = new LinkedHashSet();

      try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
         int num = 0;

         String str;
         while (set.size() < 5000 && (str = reader.readLine()) != null) {
            WorldComponent17.Entry mapEntry = compute(str, ++num);
            if (mapEntry != null) {
               set.add(mapEntry);
            }
         }
      }

      return List.copyOf(set);
   }

   public static WorldComponent17.Entry compute(String string, int i) {
      String str = (string.startsWith("\ufeff") ? string.substring(1) : string).strip();
      if (!str.isEmpty() && !str.startsWith("#") && !str.startsWith("//")) {
         String str2 = "WP " + i;
         String[] strArr = str.split("\\|", -1);
         if (strArr.length > 1) {
            String str3 = strArr[0].strip();

            for (int num = 1; num < strArr.length; num++) {
               Matcher matcher2 = PATTERN.matcher(strArr[num].strip());
               if (matcher2.matches()) {
                  WorldComponent17.Entry mapEntry = compute(str3.isEmpty() ? str2 : str3, matcher2);
                  if (mapEntry != null) {
                     return mapEntry;
                  }
               }
            }

            return null;
         } else {
            Matcher matcher3 = PATTERNAlt.matcher(str);
            if (!matcher3.find()) {
               return null;
            }

            String str4 = str.substring(0, matcher3.start()).replaceFirst("[:\\-\\s]+$", "").strip();
            return compute(str4.isEmpty() ? str2 : str4, matcher3);
         }
      } else {
         return null;
      }
   }

   public static WorldComponent17.Entry compute(String string, Matcher matcher) {
      double dVal = Double.parseDouble(matcher.group(1));
      double dVal2 = Double.parseDouble(matcher.group(2));
      String str = matcher.group(3);
      double dVal3 = str == null ? 64.0 : dVal2;
      double dVal4 = str == null ? dVal2 : Double.parseDouble(str);
      return Math.abs(dVal) <= 3.0E7 && Math.abs(dVal3) <= 3.0E7 && Math.abs(dVal4) <= 3.0E7 ? new WorldComponent17.Entry(string, dVal, dVal3, dVal4, 0) : null;
   }

   public static String formatText(String string) {
      String str = string == null ? "" : string.strip();
      return str.length() >= 2 && str.startsWith("\"") && str.endsWith("\"") ? str.substring(1, str.length() - 1).strip() : str;
   }

   public static Path computePath(String string, int i) {
      String str = formatText(string);
      if (str.isEmpty()) {
         return computePath(i);
      }

      try {
         return WidgetComponent3.getPath_11().resolve(Path.of(str)).normalize();
      } catch (InvalidPathException invalidPathException) {
         return null;
      }
   }

   public static boolean matchesAlt(int i) {
      return i == 0 || i == 1;
   }

   public kuro.core.world.WorldComponent5 compute(int i) {
      return i == 0 ? this.refExtra : this.refCore;
   }

   public void apply(int i, List<WorldComponent17.Entry> list) {
      if (i == 0) {
         this.list = list;
      } else {
         this.listAlt = list;
      }
   }

   public void apply(String string, NotifyComponent.Mode arg) {
      this.text = string;
      NotifyComponent.apply("Waypoints", string, arg);
   }

   public static Path computePath(int i) {
      return getPath().resolve(i == 0 ? "imported.txt" : "imported-2.txt");
   }

   public static Path getPath() {
      return WidgetComponent3.getPath_11().resolve("kuroplus").resolve("waypoints");
   }

   public record Entry(String text, double value, double valueAlt, double valueNext, int count) {

      public String textAlt() {
         return this.text;
      }

      public double valueNextAlt() {
         return this.value;
      }

      public double getDouble() {
         return this.valueAlt;
      }

      public double getDoubleAlt() {
         return this.valueNext;
      }

      public int countAlt() {
         return this.count;
      }
   }
}
