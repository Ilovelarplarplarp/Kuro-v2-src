package kuro.neo.pathing.actions;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;

public interface Movement {
   @NotNull
   String getText();

   @NotNull
   List<TemplateSpec> computeList(@NotNull MovementContext arg);

   default boolean matches(@NotNull SimpleMoveOptions arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return false;
   }

   @NotNull
   default List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return CollectionsKt.emptyList();
   }

   @NotNull
   default DecisionPrice compute(@NotNull TrajectoryDecision arg, @NotNull DecisionContext2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return DecisionPrice.REF.get();
   }

   @NotNull
   default List<TrajectoryDecision> computeList(@NotNull ProposalContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return CollectionsKt.emptyList();
   }

   default boolean matches(@NotNull CoarseEdge arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return false;
   }

   default boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return false;
   }

   default boolean check() {
      return false;
   }

   default boolean checkAlt() {
      return false;
   }

   default double computeDouble(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return 0.0;
   }

   default int computeInt(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return 0;
   }

   @NotNull
   ControlProgram compute(@NotNull ProgramContext arg);

   boolean matches(@NotNull CompletionContext arg);

   final class Part {
      @Deprecated
      public static boolean matches(@NotNull Movement arg, @NotNull SimpleMoveOptions arg2) {
         Intrinsics.checkNotNullParameter(arg2, "");
         return arg.matches(arg2);
      }

      @Deprecated
      @NotNull
      public static List<TrajectoryDecision> computeList(@NotNull Movement arg, @NotNull DecisionContext2 arg2) {
         Intrinsics.checkNotNullParameter(arg2, "");
         return arg.computeList(arg2);
      }

      @Deprecated
      @NotNull
      public static DecisionPrice compute(@NotNull Movement arg, @NotNull TrajectoryDecision arg2, @NotNull DecisionContext2 arg3) {
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         return arg.compute(arg2, arg3);
      }

      @Deprecated
      @NotNull
      public static List<TrajectoryDecision> computeList(@NotNull Movement arg, @NotNull ProposalContext arg2) {
         Intrinsics.checkNotNullParameter(arg2, "");
         return arg.computeList(arg2);
      }

      @Deprecated
      public static boolean matches(@NotNull Movement arg, @NotNull CoarseEdge arg2) {
         Intrinsics.checkNotNullParameter(arg2, "");
         return arg.matches(arg2);
      }

      @Deprecated
      public static boolean matches(@NotNull Movement arg, @NotNull CoarseVoxelView arg2, @NotNull Stance arg3) {
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         return arg.matches(arg2, arg3);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull Movement arg) {
         return arg.check();
      }

      @Deprecated
      public static boolean matches(@NotNull Movement arg) {
         return arg.checkAlt();
      }

      @Deprecated
      public static double computeDouble(@NotNull Movement arg, @NotNull TrajectoryDecision arg2) {
         Intrinsics.checkNotNullParameter(arg2, "");
         return arg.computeDouble(arg2);
      }

      @Deprecated
      public static int computeInt(@NotNull Movement arg, @NotNull TrajectoryDecision arg2) {
         Intrinsics.checkNotNullParameter(arg2, "");
         return arg.computeInt(arg2);
      }
   }
}
