package kuro.neo.pathing.world;

import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public enum CellClass {
   rv(-1),
   rw(0),
   rx(1),
   ry(2),
   rz(3),
   rA(4);
      public static final kotlin.enums.EnumEntries<CellClass> rC = kotlin.enums.EnumEntriesKt.enumEntries(values());


   @NotNull
   public static final CellClass.Companion rs = new CellClass.Companion();
   public final int rt;
   public static final int ru = 5;

   CellClass(int j) {
      this.rt = j;
   }

   public final int getInt() {
      return this.rt;
   }

   public final void apply(@NotNull long[][] ls, int i) {
      Intrinsics.checkNotNullParameter(ls, "");
      if (this.rt >= 0) {
         ls[this.rt][i >>> 6] = ls[this.rt][i >>> 6] | 1L << i;
      }
   }

   public final void apply(@NotNull long[][] ls) {
      Intrinsics.checkNotNullParameter(ls, "");
      if (this.rt >= 0) {
         java.util.Arrays.fill(ls[this.rt], -1L);
      }
   }

   @NotNull
   public static EnumEntries<CellClass> getEnumEntries() {
      return rC;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final CellClass compute(@NotNull CoarseVoxel arg, @NotNull CollisionClass arg2) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         return (Intrinsics.areEqual(arg, CoarseVoxel.rD.get()) || Intrinsics.areEqual(arg, CoarseVoxel.rD.getSub())) && arg2 == CollisionClass.sd
            ? CellClass.rw
            : (
               Intrinsics.areEqual(arg, CoarseVoxel.rD.getCore()) && arg2 == CollisionClass.sc
                  ? CellClass.rv
                  : (
                     Intrinsics.areEqual(arg, CoarseVoxel.rD.getNext()) && arg2 == CollisionClass.sd
                        ? CellClass.rx
                        : (
                           Intrinsics.areEqual(arg, CoarseVoxel.rD.getAlt()) && arg2 == CollisionClass.sc
                              ? CellClass.ry
                              : (Intrinsics.areEqual(arg, CoarseVoxel.rD.getExtra()) && arg2 == CollisionClass.sd ? CellClass.rA : CellClass.rz)
                        )
                  )
            );
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
