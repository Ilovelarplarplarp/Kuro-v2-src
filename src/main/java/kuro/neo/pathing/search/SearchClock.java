package kuro.neo.pathing.search;

import org.jetbrains.annotations.NotNull;

public interface SearchClock {
   long getLongAlt();

   default void update() {
   }

   default void apply(long l) {
   }

   default boolean check() {
      return false;
   }

   final class Part {
      @Deprecated
      public static void apply(@NotNull SearchClock arg) {
         arg.update();
      }

      @Deprecated
      public static void apply(@NotNull SearchClock arg, long l) {
         arg.apply(l);
      }

      @Deprecated
      public static boolean matches(@NotNull SearchClock arg) {
         return arg.check();
      }
   }
}
