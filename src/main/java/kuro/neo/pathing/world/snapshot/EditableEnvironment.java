package kuro.neo.pathing.world.snapshot;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.SimulationEnvironment;
import kuro.neo.pathing.physics.WaterPhysics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface EditableEnvironment extends SimulationEnvironment {
   @Nullable
   SnapshotBlockPhysics computeAlt(int i, int j, int k);

   @NotNull
   EditableEnvironment compute(@NotNull Collection<CellEdit> collection);

   final class Part {
      @Deprecated
      public static boolean matches(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.matchesSub(blockPos);
      }

      @Deprecated
      public static double computeDouble(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.computeDouble(blockPos);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.matchesEx(blockPos);
      }

      @Deprecated
      public static boolean matchesNext(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.matchesCore(blockPos);
      }

      @Deprecated
      public static boolean matchesNext(@NotNull EditableEnvironment arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesMain(i, j, k, l, m, n);
      }

      @Deprecated
      public static boolean matchesMain(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.matchesExt(blockPos);
      }

      @Deprecated
      @NotNull
      public static FallRule compute(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.computeMain(blockPos);
      }

      @Deprecated
      public static boolean matchesMain(@NotNull EditableEnvironment arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesCore(i, j, k, l, m, n);
      }

      @Deprecated
      @Nullable
      public static WaterPhysics computeAlt(@NotNull EditableEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.compute(blockPos);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull EditableEnvironment arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesNext(i, j, k, l, m, n);
      }

      @Deprecated
      public static boolean matches(@NotNull EditableEnvironment arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesExtra(i, j, k, l, m, n);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull EditableEnvironment arg, @NotNull Box box) {
         Intrinsics.checkNotNullParameter(box, "");
         return arg.matches(box);
      }

      @Deprecated
      public static boolean matches(@NotNull EditableEnvironment arg, @NotNull Box box) {
         Intrinsics.checkNotNullParameter(box, "");
         return arg.matchesNext(box);
      }
   }
}
