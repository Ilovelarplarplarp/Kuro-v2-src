package kuro.neo.pathing.world.streaming;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.VoxelPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface WorldMutation permits WorldMutation.Cell, WorldMutation.Chunk {
   long getLongAlt();

   final class Cell implements WorldMutation {
      @NotNull
      public final VoxelPos Az;
      public final long AA;

      public Cell(@NotNull VoxelPos arg, long l) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.Az = arg;
         this.AA = l;
      }

      @NotNull
      public final VoxelPos get() {
         return this.Az;
      }

      @Override
      public long getLongAlt() {
         return this.AA;
      }

      @NotNull
      public final VoxelPos getAlt() {
         return this.Az;
      }

      public final long getLong() {
         return this.AA;
      }

      @NotNull
      public final WorldMutation.Cell compute(@NotNull VoxelPos arg, long l) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new WorldMutation.Cell(arg, l);
      }

      public static WorldMutation.Cell compute(WorldMutation.Cell arg, VoxelPos arg2, long l, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.Az;
         }

         if ((i & 2) != 0) {
            l = arg.AA;
         }

         return arg.compute(arg2, l);
      }

      @NotNull
      @Override
      public String toString() {
         return "Cell(cell=" + this.Az + ", revision=" + this.AA + ")";
      }

      @Override
      public int hashCode() {
         int num = this.Az.hashCode();
         return num * 31 + Long.hashCode(this.AA);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof WorldMutation.Cell cell)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.Az, cell.Az) ? false : this.AA == cell.AA;
         }
      }
   }

   final class Chunk implements WorldMutation {
      @NotNull
      public final PathingChunk AB;
      public final long AC;

      public Chunk(@NotNull PathingChunk arg, long l) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.AB = arg;
         this.AC = l;
      }

      @NotNull
      public final PathingChunk get() {
         return this.AB;
      }

      @Override
      public long getLongAlt() {
         return this.AC;
      }

      @NotNull
      public final PathingChunk getAlt() {
         return this.AB;
      }

      public final long getLong() {
         return this.AC;
      }

      @NotNull
      public final WorldMutation.Chunk compute(@NotNull PathingChunk arg, long l) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new WorldMutation.Chunk(arg, l);
      }

      public static WorldMutation.Chunk compute(WorldMutation.Chunk arg, PathingChunk arg2, long l, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.AB;
         }

         if ((i & 2) != 0) {
            l = arg.AC;
         }

         return arg.compute(arg2, l);
      }

      @NotNull
      @Override
      public String toString() {
         return "Chunk(chunk=" + this.AB + ", revision=" + this.AC + ")";
      }

      @Override
      public int hashCode() {
         int num = this.AB.hashCode();
         return num * 31 + Long.hashCode(this.AC);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof WorldMutation.Chunk chunk)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.AB, chunk.AB) ? false : this.AC == chunk.AC;
         }
      }
   }
}
