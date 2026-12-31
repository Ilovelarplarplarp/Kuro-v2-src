package kuro.core.tween;

import java.util.logging.Level;
import java.util.logging.Logger;

public final class TweenComponent3 {
   public static final Logger LOGGER = Logger.getLogger("kuroplus");

   public static void apply(String string) {
      LOGGER.info(string);
   }

   public static void apply(String string, Throwable throwable) {
      LOGGER.log(Level.SEVERE, string, throwable);
   }
}
