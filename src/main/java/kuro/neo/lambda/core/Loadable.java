package kuro.neo.lambda.core;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Loadable {
   @Nullable
   default String getTextAlt() {
      return null;
   }

   default void updateAlt() {
   }

   final class Part {
      @Deprecated
      @Nullable
      public static String formatText(@NotNull Loadable arg) {
         return arg.getTextAlt();
      }

      @Deprecated
      public static void apply(@NotNull Loadable arg) {
         arg.updateAlt();
      }
   }
}
