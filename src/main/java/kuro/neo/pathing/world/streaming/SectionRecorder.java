package kuro.neo.pathing.world.streaming;

import org.jetbrains.annotations.NotNull;

public interface SectionRecorder {
   void apply(long l);

   default void flush() {
   }

   final class Part {
      @Deprecated
      public static void apply(@NotNull SectionRecorder arg) {
         arg.flush();
      }
   }
}
