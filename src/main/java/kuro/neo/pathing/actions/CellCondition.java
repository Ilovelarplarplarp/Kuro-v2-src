package kuro.neo.pathing.actions;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CellCondition {
   public final int count;
   public final int countAlt;
   public final int countNext;
   @NotNull
   public final CellPredicate ref;

   public CellCondition(int i, int j, int k, @NotNull CellPredicate arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
      this.ref = arg;
   }

   public final int getInt() {
      return this.count;
   }

   public final int getIntExtra() {
      return this.countAlt;
   }

   public final int getIntMain() {
      return this.countNext;
   }

   @NotNull
   public final CellPredicate get() {
      return this.ref;
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref.matches(arg, i + this.count, j + this.countAlt, k + this.countNext);
   }

   @NotNull
   public final List<VoxelPos> getListAlt() {
      List list = CollectionsKt.createListBuilder();
      List list2 = list;
      boolean flag = false;
      list2.add(new VoxelPos(this.count, this.countAlt, this.countNext));
      Iterable items = this.ref.getList();
      boolean flag2 = false;

      for (Object obj : items) {
         VoxelPos voxelPos = (VoxelPos)obj;
         boolean flag3 = false;
         list2.add(new VoxelPos(this.count + voxelPos.getIntExtra(), this.countAlt + voxelPos.getIntAlt(), this.countNext + voxelPos.getInt()));
      }

      return CollectionsKt.build(list);
   }

   @NotNull
   public final List<VoxelPos> getList() {
      Iterable items = this.ref.getListAlt();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         VoxelPos voxelPos = (VoxelPos)obj;
         ArrayList list2 = list;
         boolean flag3 = false;
         list2.add(new VoxelPos(this.count + voxelPos.getIntExtra(), this.countAlt + voxelPos.getIntAlt(), this.countNext + voxelPos.getInt()));
      }

      return list;
   }

   public final int getIntSub() {
      return this.count;
   }

   public final int getIntAlt() {
      return this.countAlt;
   }

   public final int getIntNext() {
      return this.countNext;
   }

   @NotNull
   public final CellPredicate getAlt() {
      return this.ref;
   }

   @NotNull
   public final CellCondition compute(int i, int j, int k, @NotNull CellPredicate arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new CellCondition(i, j, k, arg);
   }

   public static CellCondition compute(CellCondition arg, int i, int j, int k, CellPredicate arg2, int l, Object object) {
      if ((l & 1) != 0) {
         i = arg.count;
      }

      if ((l & 2) != 0) {
         j = arg.countAlt;
      }

      if ((l & 4) != 0) {
         k = arg.countNext;
      }

      if ((l & 8) != 0) {
         arg2 = arg.ref;
      }

      return arg.compute(i, j, k, arg2);
   }

   @NotNull
   @Override
   public String toString() {
      return "CellCondition(dx=" + this.count + ", dy=" + this.countAlt + ", dz=" + this.countNext + ", predicate=" + this.ref + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.count);
      num = num * 31 + Integer.hashCode(this.countAlt);
      num = num * 31 + Integer.hashCode(this.countNext);
      return num * 31 + this.ref.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof CellCondition cellCondition)) {
         return false;
      } else if (this.count != cellCondition.count) {
         return false;
      } else if (this.countAlt != cellCondition.countAlt) {
         return false;
      } else {
         return this.countNext != cellCondition.countNext ? false : Intrinsics.areEqual(this.ref, cellCondition.ref);
      }
   }
}
