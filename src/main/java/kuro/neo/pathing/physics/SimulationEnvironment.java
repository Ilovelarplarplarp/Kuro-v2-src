package kuro.neo.pathing.physics;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SimulationEnvironment {
   double computeDoubleCore(@NotNull BlockPos blockPos);

   double computeDoubleExtra(@NotNull BlockPos blockPos);

   double computeDoubleNext(@NotNull BlockPos blockPos);

   @NotNull
   Vec3d computeVec3d(@NotNull Vec3d vec3d, @NotNull Box box, boolean bl, double d);

   @Nullable
   BlockPos computeBlockPos(@NotNull Box box, @NotNull Vec3d vec3d);

   boolean matchesAlt(@NotNull BlockPos blockPos);

   default boolean matchesSub(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return false;
   }

   boolean matchesExtra(@NotNull Box box);

   default double computeDouble(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return 0.0;
   }

   default boolean matchesEx(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return false;
   }

   default boolean matchesCore(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return false;
   }

   default boolean matchesMain(int i, int j, int k, int l, int m, int n) {
      return true;
   }

   default boolean matchesExt(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return false;
   }

   @NotNull
   default FallRule computeMain(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return FallRule.REF.getExtra();
   }

   default boolean matchesCore(int i, int j, int k, int l, int m, int n) {
      return true;
   }

   @Nullable
   default WaterPhysics compute(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return null;
   }

   default boolean matchesNext(int i, int j, int k, int l, int m, int n) {
      return true;
   }

   default boolean matchesExtra(int i, int j, int k, int l, int m, int n) {
      return true;
   }

   default boolean matches(@NotNull Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      return false;
   }

   default boolean matchesNext(@NotNull Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      return false;
   }

   final class Part {
      @Deprecated
      public static boolean matchesNext(@NotNull SimulationEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.matchesSub(blockPos);
      }

      @Deprecated
      public static double computeDouble(@NotNull SimulationEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.computeDouble(blockPos);
      }

      @Deprecated
      public static boolean matches(@NotNull SimulationEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.matchesEx(blockPos);
      }

      @Deprecated
      public static boolean matchesMain(@NotNull SimulationEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.matchesCore(blockPos);
      }

      @Deprecated
      public static boolean matches(@NotNull SimulationEnvironment arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesMain(i, j, k, l, m, n);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull SimulationEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.matchesExt(blockPos);
      }

      @Deprecated
      @NotNull
      public static FallRule compute(@NotNull SimulationEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.computeMain(blockPos);
      }

      @Deprecated
      public static boolean matchesNext(@NotNull SimulationEnvironment arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesCore(i, j, k, l, m, n);
      }

      @Deprecated
      @Nullable
      public static WaterPhysics computeAlt(@NotNull SimulationEnvironment arg, @NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return arg.compute(blockPos);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull SimulationEnvironment arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesNext(i, j, k, l, m, n);
      }

      @Deprecated
      public static boolean matchesMain(@NotNull SimulationEnvironment arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesExtra(i, j, k, l, m, n);
      }

      @Deprecated
      public static boolean matches(@NotNull SimulationEnvironment arg, @NotNull Box box) {
         Intrinsics.checkNotNullParameter(box, "");
         return arg.matches(box);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull SimulationEnvironment arg, @NotNull Box box) {
         Intrinsics.checkNotNullParameter(box, "");
         return arg.matchesNext(box);
      }
   }
}
