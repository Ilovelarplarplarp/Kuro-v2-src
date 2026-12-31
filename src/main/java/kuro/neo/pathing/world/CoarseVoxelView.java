package kuro.neo.pathing.world;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface CoarseVoxelView {
   @NotNull
   CoarseVoxel computeNext(int i, int j, int k);

   default boolean matchesSub(int i, int j, int k) {
      return false;
   }

   @Nullable
   default VoxelShape computeVoxelShape(int i, int j, int k) {
      return null;
   }

   @Nullable
   default double[] computeAux(int i, int j, int k) {
      VoxelShape voxelShape = this.computeVoxelShape(i, j, k);
      return voxelShape != null ? CoarseVoxelView2.compute(voxelShape) : null;
   }

   @NotNull
   default CollisionClass computeMain(int i, int j, int k) {
      VoxelShape voxelShape = this.computeVoxelShape(i, j, k);
      if (voxelShape == null) {
         return CollisionClass.sf;
      }

      VoxelShape voxelShape2 = voxelShape;
      return CollisionClass.sb.compute(voxelShape2);
   }

   @NotNull
   default Medium compute(int i, int j, int k) {
      return this.computeNext(i, j, k).get();
   }

   default boolean matchesMain(int i, int j, int k) {
      return false;
   }

   default boolean matches(int i, int j, int k) {
      return false;
   }

   default boolean matches(int i, int j, int k, int l, int m, int n) {
      return true;
   }

   @Nullable
   default DoorToggle computeExtra(int i, int j, int k) {
      return null;
   }

   default boolean matchesAux(int i, int j, int k, int l, int m, int n) {
      return false;
   }

   default boolean matchesAlt(int i, int j, int k) {
      return true;
   }

   default boolean matchesNext(int i, int j, int k) {
      return !this.matchesAlt(i, j, k);
   }

   default void apply(@NotNull Function1<? super Long, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
   }

   @NotNull
   default IntRange getIntRange() {
      return new IntRange(Integer.MIN_VALUE, Integer.MAX_VALUE);
   }

   @Nullable
   default Double computeDoubleAlt(int i, int j, int k) {
      Double dObj = this.computeNext(i, j, k).getDoubleCore();
      if (dObj != null) {
         double dVal = dObj.doubleValue();
         boolean flag = false;
         return dVal;
      } else {
         dObj = this.computeNext(i, j - 1, k).getDoubleMain();
         double dVal2 = dObj.doubleValue();
         boolean flag2 = false;
         return dVal2 > 0.0 && dVal2 < 1.0 ? dObj : null;
      }
   }

   default double computeDouble(int i, int j, int k) {
      Double dObj = this.computeDoubleAlt(i, j, k);
      return (dObj != null ? dObj : 1.0) - 1.0;
   }

   @NotNull
   default FallRule computeCore(int i, int j, int k) {
      return FallRule.REF.getExtra();
   }

   @NotNull
   default CoarseVoxelView getAlt() {
      return this;
   }

   @NotNull
   default Object getObjectAlt() {
      return this;
   }

   @Nullable
   default Object getObject() {
      return null;
   }

   @Nullable
   default TerrainJournal get() {
      return null;
   }

   default boolean matchesAlt(int i, int j, int k, int l, int m, int n) {
      return true;
   }

   default boolean check() {
      return true;
   }

   default boolean matchesSub(int i, int j, int k, int l, int m, int n) {
      return true;
   }

   default boolean checkAlt() {
      return true;
   }

   @NotNull
   default CellClass computeSub(int i, int j, int k) {
      return !this.matchesAlt(i, j, k) ? CellClass.rz : CellClass.rs.compute(this.computeNext(i, j, k), this.computeMain(i, j, k));
   }

   default void apply(int i, int j, int k, @NotNull long[][] ls) {
      Intrinsics.checkNotNullParameter(ls, "");
      int num = i << 4;
      int num2 = j << 4;
      int num3 = k << 4;

      for (int num4 = 0; num4 < 4096; num4++) {
         this.computeSub(num + (num4 & 15), num2 + (num4 >>> 8), num3 + (num4 >>> 4 & 15)).apply(ls, num4);
      }
   }

   final class Part {
      @Deprecated
      public static boolean matchesNext(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.matchesSub(i, j, k);
      }

      @Deprecated
      @Nullable
      public static VoxelShape computeVoxelShape(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.computeVoxelShape(i, j, k);
      }

      @Deprecated
      @Nullable
      public static double[] computeExtra(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.computeAux(i, j, k);
      }

      @Deprecated
      @NotNull
      public static CollisionClass computeMain(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.computeMain(i, j, k);
      }

      @Deprecated
      @NotNull
      public static Medium computeAlt(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.compute(i, j, k);
      }

      @Deprecated
      public static boolean matchesSub(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.matchesMain(i, j, k);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.matches(i, j, k);
      }

      @Deprecated
      public static boolean matchesMain(@NotNull CoarseVoxelView arg, int i, int j, int k, int l, int m, int n) {
         return arg.matches(i, j, k, l, m, n);
      }

      @Deprecated
      @Nullable
      public static DoorToggle computeSub(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.computeExtra(i, j, k);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull CoarseVoxelView arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesAux(i, j, k, l, m, n);
      }

      @Deprecated
      public static boolean matchesMain(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.matchesAlt(i, j, k);
      }

      @Deprecated
      public static boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.matchesNext(i, j, k);
      }

      @Deprecated
      public static void apply(@NotNull CoarseVoxelView arg, @NotNull Function1<? super Long, Unit> function1) {
         Intrinsics.checkNotNullParameter(function1, "");
         arg.apply(function1);
      }

      @Deprecated
      @NotNull
      public static IntRange computeIntRange(@NotNull CoarseVoxelView arg) {
         return arg.getIntRange();
      }

      @Deprecated
      @Nullable
      public static Double computeDouble(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.computeDoubleAlt(i, j, k);
      }

      @Deprecated
      public static double computeDoubleAlt(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.computeDouble(i, j, k);
      }

      @Deprecated
      @NotNull
      public static FallRule computeNext(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.computeCore(i, j, k);
      }

      @Deprecated
      @NotNull
      public static CoarseVoxelView compute(@NotNull CoarseVoxelView arg) {
         return arg.getAlt();
      }

      @Deprecated
      @NotNull
      public static Object computeObject(@NotNull CoarseVoxelView arg) {
         return arg.getObjectAlt();
      }

      @Deprecated
      @Nullable
      public static Object computeObjectAlt(@NotNull CoarseVoxelView arg) {
         return arg.getObject();
      }

      @Deprecated
      @Nullable
      public static TerrainJournal computeAlt(@NotNull CoarseVoxelView arg) {
         return arg.get();
      }

      @Deprecated
      public static boolean matchesNext(@NotNull CoarseVoxelView arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesAlt(i, j, k, l, m, n);
      }

      @Deprecated
      public static boolean matches(@NotNull CoarseVoxelView arg) {
         return arg.check();
      }

      @Deprecated
      public static boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k, int l, int m, int n) {
         return arg.matchesSub(i, j, k, l, m, n);
      }

      @Deprecated
      public static boolean matchesAlt(@NotNull CoarseVoxelView arg) {
         return arg.checkAlt();
      }

      @Deprecated
      @NotNull
      public static CellClass compute(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         return arg.computeSub(i, j, k);
      }

      @Deprecated
      public static void apply(@NotNull CoarseVoxelView arg, int i, int j, int k, @NotNull long[][] ls) {
         Intrinsics.checkNotNullParameter(ls, "");
         arg.apply(i, j, k, ls);
      }
   }
}
