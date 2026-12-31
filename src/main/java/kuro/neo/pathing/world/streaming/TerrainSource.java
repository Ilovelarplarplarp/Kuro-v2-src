package kuro.neo.pathing.world.streaming;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.snapshot.BlockPhysicsTable;
import kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import net.minecraft.world.chunk.ChunkSection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TerrainSource {
   @NotNull
   TerrainSource.Companion Aq = TerrainSource.Companion.Ar;

   boolean matchesMain(int i, int j);

   boolean matches(int i, int j);

   @Nullable
   ImmutableSnapshotSection compute(long l, @NotNull BlockPhysicsTable arg);

   @Nullable
   SnapshotBlockPhysics compute(int i, int j, int k, @NotNull BlockPhysicsTable arg);

   int computeInt(int i, int j, @NotNull BlockPhysicsTable arg);

   void applyNext(@NotNull Function2<? super Integer, ? super Integer, Unit> function2);

   boolean matchesAlt(int i, int j);

   @NotNull
   long[] compute(int i, int j, @Nullable ChunkSection[] chunkSections);

   int getIntNext();

   int getIntAlt();

   int getInt();

   boolean check();

   @NotNull
   default long[] get() {
      return Aq.get();
   }

   default boolean matchesNext(int i, int j) {
      return true;
   }

   default void applyAlt(@NotNull Function2<? super Integer, ? super Integer, Unit> function2) {
      Intrinsics.checkNotNullParameter(function2, "");
   }

   final class Companion {
      public static kuro.neo.pathing.world.streaming.TerrainSource.Companion Ar;

      @NotNull
      public static final long[] As = new long[0];

      @NotNull
      public final long[] get() {
         return As;
      }
   }

   final class Part {
      @Deprecated
      @NotNull
      public static long[] compute(@NotNull TerrainSource arg) {
         return arg.get();
      }

      @Deprecated
      public static boolean matches(@NotNull TerrainSource arg, int i, int j) {
         return arg.matchesNext(i, j);
      }

      @Deprecated
      public static void apply(@NotNull TerrainSource arg, @NotNull Function2<? super Integer, ? super Integer, Unit> function2) {
         Intrinsics.checkNotNullParameter(function2, "");
         arg.applyAlt(function2);
      }
   }
}
