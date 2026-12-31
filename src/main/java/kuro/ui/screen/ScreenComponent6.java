package kuro.ui.screen;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kuro.render.gui.DebugModule;

public final class ScreenComponent6 {
   public static final long ade = 10000L;
   public static final Map<String, Long> adf = new ConcurrentHashMap<>();

   public static void apply(String string, Runnable runnable) {
      try {
         runnable.run();
      } catch (Throwable err) {
         long longVal = System.currentTimeMillis();
         Long longObj = adf.get(string);
         if (longObj == null || longVal - longObj >= 10000L) {
            adf.put(string, longVal);
            DebugModule.apply("Kuro+ " + string + " render failed", err);
         }
      }
   }
}
