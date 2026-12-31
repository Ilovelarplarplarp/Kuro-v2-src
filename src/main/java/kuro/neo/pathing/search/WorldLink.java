package kuro.neo.pathing.search;

import kuro.neo.pathing.actions.BodyState;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface WorldLink {
   @Nullable
   default Long getLong() {
      return null;
   }

   boolean matches(long l);

   @NotNull
   WorldSyncResult compute(@NotNull CoarseRoutePlan arg, @NotNull BodyState arg2);

   boolean matches(int i, int j);

   @Nullable
   default long[] get() {
      return null;
   }

   final class Part {
      @Deprecated
      @Nullable
      public static Long computeLong(@NotNull WorldLink arg) {
         return arg.getLong();
      }

      @Deprecated
      @Nullable
      public static long[] compute(@NotNull WorldLink arg) {
         return arg.get();
      }
   }
}
