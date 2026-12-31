package kuro.render.gl;

import java.nio.file.Path;
import net.minecraft.util.Util;

public final class GlComponent4 {
   public static void apply(String string) {
      Util.getOperatingSystem().open(string);
   }

   public static void apply(Path path) {
      Util.getOperatingSystem().open(path);
   }
}
