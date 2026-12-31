package kuro.neo.pathing.search;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SearchProbe {
   @NotNull
   SearchProbe.Companion hG = SearchProbe.Companion.hH;

   default boolean checkExtra() {
      return false;
   }

   default boolean checkSub() {
      return false;
   }

   default void apply(@NotNull SearchTreeView arg) {
      Intrinsics.checkNotNullParameter(arg, "");
   }

   default void apply(@NotNull SearchStats arg) {
      Intrinsics.checkNotNullParameter(arg, "");
   }

   default void apply(@NotNull Stance arg, @NotNull TrajectoryDecision arg2, @Nullable TrajectoryDiagnostic arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
   }

   default void apply(@NotNull TrajectoryRollout arg, boolean bl, @Nullable TrajectoryDiagnostic arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
   }

   default void apply(int i, @NotNull PathingSection arg, boolean bl, @NotNull Stance arg2, @NotNull String string) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(string, "");
   }

   default void apply(@NotNull List<CandidatePath> list) {
      Intrinsics.checkNotNullParameter(list, "");
   }

   final class Companion {
      public static kuro.neo.pathing.search.SearchProbe.Companion hH;

      @NotNull
      public static final SearchProbe hI = new SearchProbe.Companion.Part();

      @NotNull
      public final SearchProbe get() {
         return hI;
      }

      public static final class Part implements SearchProbe {
      }
   }

   final class Part {
      @Deprecated
      public static boolean matchesAlt(@NotNull SearchProbe arg) {
         return arg.checkExtra();
      }

      @Deprecated
      public static boolean matches(@NotNull SearchProbe arg) {
         return arg.checkSub();
      }

      @Deprecated
      public static void apply(@NotNull SearchProbe arg, @NotNull SearchTreeView arg2) {
         Intrinsics.checkNotNullParameter(arg2, "");
         arg.apply(arg2);
      }

      @Deprecated
      public static void apply(@NotNull SearchProbe arg, @NotNull SearchStats arg2) {
         Intrinsics.checkNotNullParameter(arg2, "");
         arg.apply(arg2);
      }

      @Deprecated
      public static void apply(@NotNull SearchProbe arg, @NotNull Stance arg2, @NotNull TrajectoryDecision arg3, @Nullable TrajectoryDiagnostic arg4) {
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         arg.apply(arg2, arg3, arg4);
      }

      @Deprecated
      public static void apply(@NotNull SearchProbe arg, @NotNull TrajectoryRollout arg2, boolean bl, @Nullable TrajectoryDiagnostic arg3) {
         Intrinsics.checkNotNullParameter(arg2, "");
         arg.apply(arg2, bl, arg3);
      }

      @Deprecated
      public static void apply(@NotNull SearchProbe arg, int i, @NotNull PathingSection arg2, boolean bl, @NotNull Stance arg3, @NotNull String string) {
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(string, "");
         arg.apply(i, arg2, bl, arg3, string);
      }

      @Deprecated
      public static void apply(@NotNull SearchProbe arg, @NotNull List<CandidatePath> list) {
         Intrinsics.checkNotNullParameter(list, "");
         arg.apply(list);
      }
   }
}
