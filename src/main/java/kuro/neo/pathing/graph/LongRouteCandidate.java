package kuro.neo.pathing.graph;

import it.unimi.dsi.fastutil.longs.LongArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LongRouteCandidate {
   @NotNull
   public final LongArrayList longArrayList;
   public final double value;
   public final boolean flag;

   public LongRouteCandidate(@NotNull LongArrayList longArrayList, double d, boolean bl) {
      super();
      Intrinsics.checkNotNullParameter(longArrayList, "");
      this.longArrayList = longArrayList;
      this.value = d;
      this.flag = bl;
   }

   @NotNull
   public final LongArrayList getLongArrayListAlt() {
      return this.longArrayList;
   }

   public final double getDouble() {
      return this.value;
   }

   public final boolean check() {
      return this.flag;
   }

   @NotNull
   public final LongArrayList getLongArrayList() {
      return this.longArrayList;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final boolean checkAlt() {
      return this.flag;
   }

   @NotNull
   public final LongRouteCandidate compute(@NotNull LongArrayList longArrayList, double d, boolean bl) {
      Intrinsics.checkNotNullParameter(longArrayList, "");
      return new LongRouteCandidate(longArrayList, d, bl);
   }

   public static LongRouteCandidate compute(LongRouteCandidate arg, LongArrayList longArrayList, double d, boolean bl, int i, Object object) {
      if ((i & 1) != 0) {
         longArrayList = arg.longArrayList;
      }

      if ((i & 2) != 0) {
         d = arg.value;
      }

      if ((i & 4) != 0) {
         bl = arg.flag;
      }

      return arg.compute(longArrayList, d, bl);
   }

   @NotNull
   @Override
   public String toString() {
      return "LongRouteCandidate(nodes=" + this.longArrayList + ", ticks=" + this.value + ", exactFromStart=" + this.flag + ")";
   }

   @Override
   public int hashCode() {
      int num = this.longArrayList.hashCode();
      num = num * 31 + Double.hashCode(this.value);
      return num * 31 + Boolean.hashCode(this.flag);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof LongRouteCandidate longRouteCandidate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.longArrayList, longRouteCandidate.longArrayList)) {
         return false;
      } else {
         return Double.compare(this.value, longRouteCandidate.value) != 0 ? false : this.flag == longRouteCandidate.flag;
      }
   }
}
