package kuro.neo.pathing.core;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VoxelPos {
   public final int count;
   public final int countAlt;
   public final int countNext;

   public VoxelPos(int i, int j, int k) {
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
   }

   public final int getIntExtra() {
      return this.count;
   }

   public final int getIntAlt() {
      return this.countAlt;
   }

   public final int getInt() {
      return this.countNext;
   }

   public final int getIntSub() {
      return this.count;
   }

   public final int getIntNext() {
      return this.countAlt;
   }

   public final int getIntMain() {
      return this.countNext;
   }

   @NotNull
   public final VoxelPos compute(int i, int j, int k) {
      return new VoxelPos(i, j, k);
   }

   public static VoxelPos compute(VoxelPos arg, int i, int j, int k, int l, Object object) {
      if ((l & 1) != 0) {
         i = arg.count;
      }

      if ((l & 2) != 0) {
         j = arg.countAlt;
      }

      if ((l & 4) != 0) {
         k = arg.countNext;
      }

      return arg.compute(i, j, k);
   }

   @NotNull
   @Override
   public String toString() {
      return "VoxelPos(x=" + this.count + ", y=" + this.countAlt + ", z=" + this.countNext + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.count);
      num = num * 31 + Integer.hashCode(this.countAlt);
      return num * 31 + Integer.hashCode(this.countNext);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof VoxelPos voxelPos)) {
         return false;
      } else if (this.count != voxelPos.count) {
         return false;
      } else {
         return this.countAlt != voxelPos.countAlt ? false : this.countNext == voxelPos.countNext;
      }
   }
}
