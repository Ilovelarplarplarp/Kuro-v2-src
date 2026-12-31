package kuro.neo.pathing.physics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FallLimits {
   @NotNull
   public static final FallLimits.Companion REF = new FallLimits.Companion();
   public final int count;
   public final double value;
   public final double valueAlt;
   public static final double VALUE = 3.0;
   @NotNull
   public static final FallLimits REFAlt = new FallLimits(0, 0.0, 0.0, 3, null);

   public FallLimits(int i, double d, double e) {
      this.count = i;
      this.value = d;
      this.valueAlt = e;
      if (this.count < 0 || !(this.value >= 0.0) || !(this.valueAlt >= 0.0)) {
         String str = "Failed requirement.";
         throw new IllegalArgumentException(str.toString());
      }
   }

   public FallLimits(int i, double d, double e, int j, DefaultConstructorMarker defaultConstructorMarker) {
      this(((j & 1) != 0 ? 0 : i), ((j & 2) != 0 ? 3.0 : d), ((j & 4) != 0 ? 1.0 : e));
   }

   public final int getIntAlt() {
      return this.count;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final double getDouble() {
      return this.valueAlt;
   }

   public final double computeDouble(@NotNull FallRule arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      double dVal = arg.getDoubleExtra() * this.valueAlt;
      return dVal <= 0.0 ? Double.POSITIVE_INFINITY : (this.value + (this.count + 1) / dVal - 1.0E-6 - arg.getDoubleAlt()) / arg.getDoubleSub() - 0.001;
   }

   public final double getDoubleMain() {
      return this.computeDouble(FallRule.REF.getExtra());
   }

   public final int getInt() {
      return this.count;
   }

   public final double getDoubleNext() {
      return this.value;
   }

   public final double getDoubleSub() {
      return this.valueAlt;
   }

   @NotNull
   public final FallLimits compute(int i, double d, double e) {
      return new FallLimits(i, d, e);
   }

   public static FallLimits compute(FallLimits arg, int i, double d, double e, int j, Object object) {
      if ((j & 1) != 0) {
         i = arg.count;
      }

      if ((j & 2) != 0) {
         d = arg.value;
      }

      if ((j & 4) != 0) {
         e = arg.valueAlt;
      }

      return arg.compute(i, d, e);
   }

   @NotNull
   @Override
   public String toString() {
      return "FallLimits(acceptedDamage=" + this.count + ", safeFallDistance=" + this.value + ", fallDamageMultiplier=" + this.valueAlt + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.count);
      num = num * 31 + Double.hashCode(this.value);
      return num * 31 + Double.hashCode(this.valueAlt);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof FallLimits fallLimits)) {
         return false;
      } else if (this.count != fallLimits.count) {
         return false;
      } else {
         return Double.compare(this.value, fallLimits.value) != 0 ? false : Double.compare(this.valueAlt, fallLimits.valueAlt) == 0;
      }
   }

   public FallLimits() {
      this(0, 0.0, 0.0, 7, null);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final FallLimits get() {
         return FallLimits.REFAlt;
      }

      @NotNull
      public final FallLimits compute(double d) {
         return Double.isInfinite(d) ? this.get() : new FallLimits(RangesKt.coerceAtLeast((int)Math.floor(d + 1.0E-6 - 3.0), 0), 0.0, 0.0, 6, null);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
