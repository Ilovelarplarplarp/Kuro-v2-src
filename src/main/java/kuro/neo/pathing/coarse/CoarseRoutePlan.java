package kuro.neo.pathing.coarse;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarseRoutePlan {
   public final long longVal;
   @NotNull
   public final List<Stance> list;
   @NotNull
   public final List<CoarseEdge> listAlt;
   public final double value;
   @NotNull
   public final Set<VoxelPos> set;

   public CoarseRoutePlan(long l, @NotNull List<Stance> list, @NotNull List<CoarseEdge> list2, double d, @NotNull Set<VoxelPos> set) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      Intrinsics.checkNotNullParameter(set, "");
      this.longVal = l;
      this.list = list;
      this.listAlt = list2;
      this.value = d;
      this.set = set;
      if (this.list.isEmpty()) {
         boolean flag = false;
         String str = "A coarse route must contain its start";
         throw new IllegalArgumentException(str.toString());
      }

      if (this.listAlt.size() != this.list.size() - 1) {
         boolean flag2 = false;
         String str2 = "Every consecutive node pair must have one edge";
         throw new IllegalArgumentException(str2.toString());
      }

      List list3 = CollectionsKt.zip(this.listAlt, CollectionsKt.zipWithNext(this.list));
      boolean flag3 = false;
      boolean flag4;
      if (list3 instanceof Collection && ((Collection)list3).isEmpty()) {
         flag4 = true;
      } else {
         Iterator iter = list3.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag4 = true;
               break;
            }

            Object obj = iter.next();
            Pair pair = (Pair)obj;
            boolean flag5 = false;
            CoarseEdge coarseEdge = (CoarseEdge)pair.component1();
            Pair pair2 = (Pair)pair.component2();
            if (!Intrinsics.areEqual(coarseEdge.getSub(), pair2.getFirst()) || !Intrinsics.areEqual(coarseEdge.getCore(), pair2.getSecond())) {
               flag4 = false;
               break;
            }
         }
      }

      if (!flag4) {
         flag3 = false;
         String str3 = "Coarse route edges must connect consecutive nodes";
         throw new IllegalArgumentException(str3.toString());
      }
   }

   public final long getLongAlt() {
      return this.longVal;
   }

   @NotNull
   public final List<Stance> getListAlt() {
      return this.list;
   }

   @NotNull
   public final List<CoarseEdge> getList() {
      return this.listAlt;
   }

   public final double getDouble() {
      return this.value;
   }

   @NotNull
   public final Set<VoxelPos> getSet() {
      return this.set;
   }

   @NotNull
   public final Stance get() {
      return (Stance)CollectionsKt.last(this.list);
   }

   public final long getLong() {
      return this.longVal;
   }

   @NotNull
   public final List<Stance> getListNext() {
      return this.list;
   }

   @NotNull
   public final List<CoarseEdge> getListMain() {
      return this.listAlt;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   @NotNull
   public final Set<VoxelPos> getSetAlt() {
      return this.set;
   }

   @NotNull
   public final CoarseRoutePlan compute(long l, @NotNull List<Stance> list, @NotNull List<CoarseEdge> list2, double d, @NotNull Set<VoxelPos> set) {
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      Intrinsics.checkNotNullParameter(set, "");
      return new CoarseRoutePlan(l, list, list2, d, set);
   }

   public static CoarseRoutePlan compute(CoarseRoutePlan arg, long l, List list, List list2, double d, Set set, int i, Object object) {
      if ((i & 1) != 0) {
         l = arg.longVal;
      }

      if ((i & 2) != 0) {
         list = arg.list;
      }

      if ((i & 4) != 0) {
         list2 = arg.listAlt;
      }

      if ((i & 8) != 0) {
         d = arg.value;
      }

      if ((i & 16) != 0) {
         set = arg.set;
      }

      return arg.compute(l, list, list2, d, set);
   }

   @NotNull
   @Override
   public String toString() {
      return "CoarseRoutePlan(snapshotRevision="
         + this.longVal
         + ", nodes="
         + this.list
         + ", edges="
         + this.listAlt
         + ", lowerBoundTicks="
         + this.value
         + ", dependencies="
         + this.set
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Long.hashCode(this.longVal);
      num = num * 31 + this.list.hashCode();
      num = num * 31 + this.listAlt.hashCode();
      num = num * 31 + Double.hashCode(this.value);
      return num * 31 + this.set.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof CoarseRoutePlan coarseRoutePlan)) {
         return false;
      } else if (this.longVal != coarseRoutePlan.longVal) {
         return false;
      } else if (!Intrinsics.areEqual(this.list, coarseRoutePlan.list)) {
         return false;
      } else if (!Intrinsics.areEqual(this.listAlt, coarseRoutePlan.listAlt)) {
         return false;
      } else {
         return Double.compare(this.value, coarseRoutePlan.value) != 0 ? false : Intrinsics.areEqual(this.set, coarseRoutePlan.set);
      }
   }
}
