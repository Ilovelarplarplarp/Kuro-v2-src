package kuro.neo.pathing.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PathingChunk {
   @NotNull
   public static final PathingChunk.Companion REF = new PathingChunk.Companion();
   public final int count;
   public final int countAlt;

   public PathingChunk(int i, int j) {
      this.count = i;
      this.countAlt = j;
   }

   public final int getIntNext() {
      return this.count;
   }

   public final int getInt() {
      return this.countAlt;
   }

   public final int getIntMain() {
      return this.count;
   }

   public final int getIntAlt() {
      return this.countAlt;
   }

   @NotNull
   public final PathingChunk compute(int i, int j) {
      return new PathingChunk(i, j);
   }

   public static PathingChunk compute(PathingChunk arg, int i, int j, int k, Object object) {
      if ((k & 1) != 0) {
         i = arg.count;
      }

      if ((k & 2) != 0) {
         j = arg.countAlt;
      }

      return arg.compute(i, j);
   }

   @NotNull
   @Override
   public String toString() {
      return "PathingChunk(x=" + this.count + ", z=" + this.countAlt + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.count);
      return num * 31 + Integer.hashCode(this.countAlt);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof PathingChunk pathingChunk)) {
         return false;
      } else {
         return this.count != pathingChunk.count ? false : this.countAlt == pathingChunk.countAlt;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final PathingChunk compute(@NotNull VoxelPos arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new PathingChunk(arg.getIntExtra() >> 4, arg.getInt() >> 4);
      }

      public final long computeLong(int i, int j) {
         return i & 4294967295L | (j & 4294967295L) << 32;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
