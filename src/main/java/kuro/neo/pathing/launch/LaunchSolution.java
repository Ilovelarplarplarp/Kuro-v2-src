package kuro.neo.pathing.launch;

import java.util.Comparator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.Via;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LaunchSolution {
   @NotNull
   public static final LaunchSolution.Companion REF = new LaunchSolution.Companion();
   @NotNull
   public final LaunchMode ref;
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final double valueSub;
   public final double valueExtra;
   public final boolean flag;
   @NotNull
   public final ArcSample refAlt;
   public final double valueCore;
   public final int count;
   @Nullable
   public final Via refNext;
   public final double valueAux;
   @NotNull
   public static final Comparator<LaunchSolution> COMPARATOR;
   public static final double VALUE = 0.25;
   public static final double VALUEAlt = 0.1;

   public LaunchSolution(
      @NotNull LaunchMode arg,
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      boolean bl,
      @NotNull ArcSample arg2,
      double j,
      int k,
      @Nullable Via arg3,
      double l
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.valueMain = g;
      this.valueSub = h;
      this.valueExtra = i;
      this.flag = bl;
      this.refAlt = arg2;
      this.valueCore = j;
      this.count = k;
      this.refNext = arg3;
      this.valueAux = l;
   }

   public LaunchSolution(
      LaunchMode arg,
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      boolean bl,
      ArcSample arg2,
      double j,
      int k,
      Via arg3,
      double l,
      int m,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, d, e, f, g, h, i, bl, arg2, ((m & 512) != 0 ? 0.0 : j), ((m & 1024) != 0 ? Integer.MAX_VALUE : k), ((m & 2048) != 0 ? null : arg3), ((m & 4096) != 0 ? Double.POSITIVE_INFINITY : l));
   }

   @NotNull
   public final LaunchMode getMain() {
      return this.ref;
   }

   public final double getDoubleEx() {
      return this.value;
   }

   public final double getDouble_10() {
      return this.valueAlt;
   }

   public final double getDoubleCore() {
      return this.valueNext;
   }

   public final double getDoubleAux() {
      return this.valueMain;
   }

   public final double getDoubleMain() {
      return this.valueSub;
   }

   public final double getDoubleExtra() {
      return this.valueExtra;
   }

   public final boolean checkNext() {
      return this.flag;
   }

   @NotNull
   public final ArcSample get() {
      return this.refAlt;
   }

   public final double getDoubleSub() {
      return this.valueCore;
   }

   public final int getIntMain() {
      return this.count;
   }

   @Nullable
   public final Via getExtra() {
      return this.refNext;
   }

   public final double getDouble_12() {
      return this.valueAux;
   }

   public final boolean checkAlt() {
      return this.ref.checkAlt();
   }

   public final boolean checkMain() {
      return this.ref.checkNext();
   }

   public final int getIntNext() {
      return this.refAlt.getInt();
   }

   public final int getInt() {
      return this.flag ? this.count : 0;
   }

   public final double getDouble_17() {
      return this.value + this.refAlt.getDoubleAlt();
   }

   public final double computeDouble(double d) {
      return RangesKt.coerceAtLeast(this.refAlt.getDouble() - d, 0.0);
   }

   public final double getDoubleNext() {
      return this.valueMain + 0.25 * this.valueExtra + 0.1 * (this.checkMain() ? this.valueSub : -this.valueSub);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      return this == object
         || object instanceof LaunchSolution
            && this.ref == ((LaunchSolution)object).ref
            && this.value == ((LaunchSolution)object).value
            && this.valueAlt == ((LaunchSolution)object).valueAlt
            && this.getDouble_17() == ((LaunchSolution)object).getDouble_17()
            && this.getIntNext() == ((LaunchSolution)object).getIntNext()
            && this.count == ((LaunchSolution)object).count
            && this.valueCore == ((LaunchSolution)object).valueCore
            && Intrinsics.areEqual(this.refNext, ((LaunchSolution)object).refNext);
   }

   @Override
   public int hashCode() {
      int num = this.ref.hashCode();
      num = 31 * num + Double.hashCode(this.value);
      num = 31 * num + Double.hashCode(this.valueAlt);
      num = 31 * num + Double.hashCode(this.getDouble_17());
      num = 31 * num + this.getIntNext();
      num = 31 * num + this.count;
      num = 31 * num + Double.hashCode(this.valueCore);
      if (this.refNext != null) {
         num = 31 * num + this.refNext.hashCode();
      }

      return num;
   }

   public final boolean matches(@NotNull LaunchSolution arg, @Nullable ClosedFloatingPointRange<Double> closedFloatingPointRange) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (closedFloatingPointRange != null) {
         boolean flag2 = closedFloatingPointRange.contains(this.refAlt.getDoubleNext());
         boolean flag3 = closedFloatingPointRange.contains(arg.refAlt.getDoubleNext());
         if (flag2 != flag3) {
            return flag2;
         }
      }

      return this.getDoubleNext() > arg.getDoubleNext();
   }

   @NotNull
   public final LaunchMode getAlt() {
      return this.ref;
   }

   public final double getDouble_15() {
      return this.value;
   }

   public final double getDoubleAlt() {
      return this.valueAlt;
   }

   public final double getDoubleExt() {
      return this.valueNext;
   }

   public final double getDouble_14() {
      return this.valueMain;
   }

   public final double getDouble_13() {
      return this.valueSub;
   }

   public final double getDouble() {
      return this.valueExtra;
   }

   public final boolean check() {
      return this.flag;
   }

   @NotNull
   public final ArcSample getSub() {
      return this.refAlt;
   }

   public final double getDouble_16() {
      return this.valueCore;
   }

   public final int getIntAlt() {
      return this.count;
   }

   @Nullable
   public final Via getNext() {
      return this.refNext;
   }

   public final double getDouble_11() {
      return this.valueAux;
   }

   @NotNull
   public final LaunchSolution compute(
      @NotNull LaunchMode arg,
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      boolean bl,
      @NotNull ArcSample arg2,
      double j,
      int k,
      @Nullable Via arg3,
      double l
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return new LaunchSolution(arg, d, e, f, g, h, i, bl, arg2, j, k, arg3, l);
   }

   public static LaunchSolution compute(
      LaunchSolution arg,
      LaunchMode arg2,
      double d,
      double e,
      double f,
      double g,
      double h,
      double i,
      boolean bl,
      ArcSample arg3,
      double j,
      int k,
      Via arg4,
      double l,
      int m,
      Object object
   ) {
      if ((m & 1) != 0) {
         arg2 = arg.ref;
      }

      if ((m & 2) != 0) {
         d = arg.value;
      }

      if ((m & 4) != 0) {
         e = arg.valueAlt;
      }

      if ((m & 8) != 0) {
         f = arg.valueNext;
      }

      if ((m & 16) != 0) {
         g = arg.valueMain;
      }

      if ((m & 32) != 0) {
         h = arg.valueSub;
      }

      if ((m & 64) != 0) {
         i = arg.valueExtra;
      }

      if ((m & 128) != 0) {
         bl = arg.flag;
      }

      if ((m & 256) != 0) {
         arg3 = arg.refAlt;
      }

      if ((m & 512) != 0) {
         j = arg.valueCore;
      }

      if ((m & 1024) != 0) {
         k = arg.count;
      }

      if ((m & 2048) != 0) {
         arg4 = arg.refNext;
      }

      if ((m & 4096) != 0) {
         l = arg.valueAux;
      }

      return arg.compute(arg2, d, e, f, g, h, i, bl, arg3, j, k, arg4, l);
   }

   @NotNull
   @Override
   public String toString() {
      return "LaunchSolution(mode="
         + this.ref
         + ", launchOffset="
         + this.value
         + ", speed="
         + this.valueAlt
         + ", speedSlack="
         + this.valueNext
         + ", landingSlack="
         + this.valueMain
         + ", speedReserve="
         + this.valueSub
         + ", lateralSlack="
         + this.valueExtra
         + ", holdForward="
         + this.flag
         + ", arc="
         + this.refAlt
         + ", lateralOffset="
         + this.valueCore
         + ", holdTicks="
         + this.count
         + ", via="
         + this.refNext
         + ", headroom="
         + this.valueAux
         + ")";
   }

   static {
      Comparator cmp = new LaunchSolution$Part();
      COMPARATOR = new LaunchSolution$Part2<>(cmp);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final Comparator<LaunchSolution> getComparator() {
         return LaunchSolution.COMPARATOR;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
