package kuro.neo.pathing.graph;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarseRouteCandidate<N> {
   @NotNull
   public final List<N> list;
   public final double value;
   public final boolean flag;

   public CoarseRouteCandidate(@NotNull List<? extends N> list, double d, boolean bl) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      this.list = (List<N>)list;
      this.value = d;
      this.flag = bl;
   }

   @NotNull
   public final List<N> getList() {
      return this.list;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final boolean checkAlt() {
      return this.flag;
   }

   @NotNull
   public final List<N> getListAlt() {
      return this.list;
   }

   public final double getDouble() {
      return this.value;
   }

   public final boolean check() {
      return this.flag;
   }

   @NotNull
   public final CoarseRouteCandidate<N> compute(@NotNull List<? extends N> list, double d, boolean bl) {
      Intrinsics.checkNotNullParameter(list, "");
      return new CoarseRouteCandidate<>(list, d, bl);
   }

   public static CoarseRouteCandidate compute(CoarseRouteCandidate arg, List list, double d, boolean bl, int i, Object object) {
      if ((i & 1) != 0) {
         list = arg.list;
      }

      if ((i & 2) != 0) {
         d = arg.value;
      }

      if ((i & 4) != 0) {
         bl = arg.flag;
      }

      return arg.compute(list, d, bl);
   }

   @NotNull
   @Override
   public String toString() {
      return "CoarseRouteCandidate(nodes=" + this.list + ", ticks=" + this.value + ", exactFromStart=" + this.flag + ")";
   }

   @Override
   public int hashCode() {
      int num = this.list.hashCode();
      num = num * 31 + Double.hashCode(this.value);
      return num * 31 + Boolean.hashCode(this.flag);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof CoarseRouteCandidate coarseRouteCandidate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.list, coarseRouteCandidate.list)) {
         return false;
      } else {
         return Double.compare(this.value, coarseRouteCandidate.value) != 0 ? false : this.flag == coarseRouteCandidate.flag;
      }
   }
}
