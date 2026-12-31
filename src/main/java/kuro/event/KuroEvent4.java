package kuro.event;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kuro.render.gui.DebugModule;

public final class KuroEvent4 {
   public static final Set<Class<?>> SET = ConcurrentHashMap.newKeySet();

   public static boolean check() {
      return Boolean.getBoolean("kuroplus.debug.events") || Boolean.getBoolean("kuroplus.debug");
   }

   public static void apply(Event event) {
      if (event != null) {
         if (SET.add(event.getClass())) {
            DebugModule.applyAlt("events", "Attempted to cancel non-cancellable event: " + event.getClass().getName());
         }
      }
   }

   public static void apply(Object object, Class<?> class_, KuroEvent3 arg) {
      if (check()) {
         DebugModule.applyNext(
            "events", "Registered listener: " + object.getClass().getSimpleName() + " for " + class_.getSimpleName() + " (priority=" + arg + ")"
         );
      }
   }

   public static void apply(Event event, int i) {
      if (check()) {
         DebugModule.applyNext("events", "Posted " + event.getClass().getSimpleName() + " to " + i + " listeners");
      }
   }

   public static void apply(String string, Throwable throwable) {
      DebugModule.apply("events", string, throwable);
   }
}
