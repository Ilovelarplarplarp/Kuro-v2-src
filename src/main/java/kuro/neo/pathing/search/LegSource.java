package kuro.neo.pathing.search;

import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface LegSource {
   boolean check();

   @Nullable
   CoarseRoutePlan compute(@NotNull Stance arg);

   @NotNull
   CoarseRoutePlan getNext();

   @Nullable
   default Stance getAlt() {
      return null;
   }

   final class Part {
      @Deprecated
      @Nullable
      public static Stance compute(@NotNull LegSource arg) {
         return arg.getAlt();
      }
   }
}
