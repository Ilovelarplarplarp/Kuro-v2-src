package kuro.neo.pathing.coarse;

import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.SteeringField;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ValueField extends SteeringField {
   @NotNull
   CoarseVoxelView get();

   void update();

   double computeDoubleAlt(@NotNull Stance arg);

   @Override
   double computeDouble(@NotNull Stance arg);

   double computeDouble(@NotNull Stance arg, @NotNull SpeedClass arg2);

   @Override
   boolean matches(@NotNull Stance arg);

   boolean matchesAlt(@NotNull Stance arg);

   @NotNull
   List<CoarseEdge> computeList(@NotNull Stance arg, int i, double d);

   static List computeList(ValueField arg, Stance arg2, int i, double d, int j, Object object) {
      if (object != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: steps");
      }

      if ((j & 4) != 0) {
         d = Double.MAX_VALUE;
      }

      return arg.computeList(arg2, i, d);
   }

   boolean matches(@NotNull List<Stance> list);

   @Nullable
   default CoarseEdge compute(@NotNull Stance arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return null;
   }

   @Nullable
   default CoarseEdge compute(@NotNull CoarseEdge arg, @NotNull CoarseVoxelView arg2, @NotNull Set<VoxelPos> set) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(set, "");
      return arg;
   }

   @NotNull
   default List<VoxelPos> computeList(@NotNull CoarseEdge arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return CollectionsKt.emptyList();
   }

   default void apply(@NotNull long[] ls) {
      Intrinsics.checkNotNullParameter(ls, "");
   }

   final class Part {
      public static List computeList(ValueField arg, Stance arg2, int i, double d, int j, Object object) {
         return ValueField.computeList(arg, arg2, i, d, j, object);
      }

      @Deprecated
      @Nullable
      public static CoarseEdge compute(@NotNull ValueField arg, @NotNull Stance arg2, @NotNull Stance arg3) {
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         return arg.compute(arg2, arg3);
      }

      @Deprecated
      @Nullable
      public static CoarseEdge compute(@NotNull ValueField arg, @NotNull CoarseEdge arg2, @NotNull CoarseVoxelView arg3, @NotNull Set<VoxelPos> set) {
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(set, "");
         return arg.compute(arg2, arg3, set);
      }

      @Deprecated
      @NotNull
      public static List<VoxelPos> computeList(@NotNull ValueField arg, @NotNull CoarseEdge arg2) {
         Intrinsics.checkNotNullParameter(arg2, "");
         return arg.computeList(arg2);
      }

      @Deprecated
      public static void apply(@NotNull ValueField arg, @NotNull long[] ls) {
         Intrinsics.checkNotNullParameter(ls, "");
         arg.apply(ls);
      }
   }
}
