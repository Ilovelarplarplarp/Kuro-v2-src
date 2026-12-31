package kuro.neo.pathing.world.snapshot;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CellEdit {
   public final int uY;
   public final int uZ;
   public final int va;
   @NotNull
   public final SnapshotBlockPhysics vb;

   public CellEdit(int i, int j, int k, @NotNull SnapshotBlockPhysics arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.uY = i;
      this.uZ = j;
      this.va = k;
      this.vb = arg;
   }

   public final int getIntNext() {
      return this.uY;
   }

   public final int getInt() {
      return this.uZ;
   }

   public final int getIntAlt() {
      return this.va;
   }

   @NotNull
   public final SnapshotBlockPhysics get() {
      return this.vb;
   }

   public final int getIntExtra() {
      return this.uY;
   }

   public final int getIntMain() {
      return this.uZ;
   }

   public final int getIntSub() {
      return this.va;
   }

   @NotNull
   public final SnapshotBlockPhysics getAlt() {
      return this.vb;
   }

   @NotNull
   public final CellEdit compute(int i, int j, int k, @NotNull SnapshotBlockPhysics arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new CellEdit(i, j, k, arg);
   }

   public static CellEdit compute(CellEdit arg, int i, int j, int k, SnapshotBlockPhysics arg2, int l, Object object) {
      if ((l & 1) != 0) {
         i = arg.uY;
      }

      if ((l & 2) != 0) {
         j = arg.uZ;
      }

      if ((l & 4) != 0) {
         k = arg.va;
      }

      if ((l & 8) != 0) {
         arg2 = arg.vb;
      }

      return arg.compute(i, j, k, arg2);
   }

   @NotNull
   @Override
   public String toString() {
      return "CellEdit(x=" + this.uY + ", y=" + this.uZ + ", z=" + this.va + ", physics=" + this.vb + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.uY);
      num = num * 31 + Integer.hashCode(this.uZ);
      num = num * 31 + Integer.hashCode(this.va);
      return num * 31 + this.vb.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof CellEdit cellEdit)) {
         return false;
      } else if (this.uY != cellEdit.uY) {
         return false;
      } else if (this.uZ != cellEdit.uZ) {
         return false;
      } else {
         return this.va != cellEdit.va ? false : Intrinsics.areEqual(this.vb, cellEdit.vb);
      }
   }
}
