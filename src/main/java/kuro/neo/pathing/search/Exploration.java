package kuro.neo.pathing.search;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.TrajectoryDecision;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Exploration {
   public final long v;
   public final int w;
   public final double x;
   public final int y;
   public final double z;
   @Nullable
   public final TrajectoryDecision A;
   @NotNull
   public final List<TrajectoryDecision> B;
   public final int C;

   public Exploration(long l, int i, double d, int j, double e, @Nullable TrajectoryDecision arg, @NotNull List<? extends TrajectoryDecision> list, int k) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      this.v = l;
      this.w = i;
      this.x = d;
      this.y = j;
      this.z = e;
      this.A = arg;
      this.B = (List<TrajectoryDecision>)list;
      this.C = k;
   }

   public Exploration(
      long l, int i, double d, int j, double e, TrajectoryDecision arg, List list, int k, int m, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(l, i, d, j, e, ((m & 32) != 0 ? null : arg), ((m & 64) != 0 ? CollectionsKt.emptyList() : list), ((m & 128) != 0 ? 0 : k));
   }

   public final long getLongAlt() {
      return this.v;
   }

   public final int getIntMain() {
      return this.w;
   }

   public final double getDouble() {
      return this.x;
   }

   public final int getIntSub() {
      return this.y;
   }

   public final double getDoubleMain() {
      return this.z;
   }

   @Nullable
   public final TrajectoryDecision getAlt() {
      return this.A;
   }

   @NotNull
   public final List<TrajectoryDecision> getListAlt() {
      return this.B;
   }

   public final int getInt() {
      return this.C;
   }

   public final double computeDouble(@NotNull Object object, int i, @NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(object, "");
      Intrinsics.checkNotNullParameter(arg, "");
      long longVal = this.v ^ object.hashCode() * -7046029254386353131L ^ (long)i << 32 ^ arg.hashCode();
      longVal = (longVal ^ longVal >>> 33) * -49064778989728563L;
      longVal = (longVal ^ longVal >>> 33) * -4265267296055464877L;
      longVal ^= longVal >>> 33;
      return this.z * (longVal >>> 11) / 9.007199E15F;
   }

   public final long getLong() {
      return this.v;
   }

   public final int getIntNext() {
      return this.w;
   }

   public final double getDoubleNext() {
      return this.x;
   }

   public final int getIntExtra() {
      return this.y;
   }

   public final double getDoubleAlt() {
      return this.z;
   }

   @Nullable
   public final TrajectoryDecision get() {
      return this.A;
   }

   @NotNull
   public final List<TrajectoryDecision> getList() {
      return this.B;
   }

   public final int getIntAlt() {
      return this.C;
   }

   @NotNull
   public final Exploration compute(
      long l, int i, double d, int j, double e, @Nullable TrajectoryDecision arg, @NotNull List<? extends TrajectoryDecision> list, int k
   ) {
      Intrinsics.checkNotNullParameter(list, "");
      return new Exploration(l, i, d, j, e, arg, list, k);
   }

   public static Exploration compute(Exploration arg, long l, int i, double d, int j, double e, TrajectoryDecision arg2, List list, int k, int m, Object object) {
      if ((m & 1) != 0) {
         l = arg.v;
      }

      if ((m & 2) != 0) {
         i = arg.w;
      }

      if ((m & 4) != 0) {
         d = arg.x;
      }

      if ((m & 8) != 0) {
         j = arg.y;
      }

      if ((m & 16) != 0) {
         e = arg.z;
      }

      if ((m & 32) != 0) {
         arg2 = arg.A;
      }

      if ((m & 64) != 0) {
         list = arg.B;
      }

      if ((m & 128) != 0) {
         k = arg.C;
      }

      return arg.compute(l, i, d, j, e, arg2, list, k);
   }

   @NotNull
   @Override
   public String toString() {
      return "Exploration(seed="
         + this.v
         + ", corridorSteps="
         + this.w
         + ", corridorMarginTicks="
         + this.x
         + ", launchSteps="
         + this.y
         + ", jitterTicks="
         + this.z
         + ", taboo="
         + this.A
         + ", seeds="
         + this.B
         + ", followDepth="
         + this.C
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Long.hashCode(this.v);
      num = num * 31 + Integer.hashCode(this.w);
      num = num * 31 + Double.hashCode(this.x);
      num = num * 31 + Integer.hashCode(this.y);
      num = num * 31 + Double.hashCode(this.z);
      num = num * 31 + (this.A == null ? 0 : this.A.hashCode());
      num = num * 31 + this.B.hashCode();
      return num * 31 + Integer.hashCode(this.C);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof Exploration exploration)) {
         return false;
      } else if (this.v != exploration.v) {
         return false;
      } else if (this.w != exploration.w) {
         return false;
      } else if (Double.compare(this.x, exploration.x) != 0) {
         return false;
      } else if (this.y != exploration.y) {
         return false;
      } else if (Double.compare(this.z, exploration.z) != 0) {
         return false;
      } else if (!Intrinsics.areEqual(this.A, exploration.A)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.B, exploration.B) ? false : this.C == exploration.C;
      }
   }
}
