package kuro.neo.pathing.actions;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DecisionPrice {
   @NotNull
   public static final DecisionPrice.Companion REF = new DecisionPrice.Companion();
   public final double value;
   public final double valueAlt;
   @NotNull
   public static final DecisionPrice REFAlt = new DecisionPrice(0.0, 0.0, 3, null);

   public DecisionPrice(double d, double e) {
      this.value = d;
      this.valueAlt = e;
      if (!(this.value >= 0.0) || !(Math.abs(this.value) <= Double.MAX_VALUE)) {
         boolean flag = false;
         String str = "decision ticks must be finite and non-negative: " + this.value;
         throw new IllegalArgumentException(str.toString());
      }

      double dVal = this.valueAlt;
      if (0.0 <= dVal ? !(dVal <= 1.0) : true) {
         boolean flag2 = false;
         String str2 = "difficulty is a 0..1 fraction: " + this.valueAlt;
         throw new IllegalArgumentException(str2.toString());
      }
   }

   public DecisionPrice(double d, double e, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(((i & 1) != 0 ? 0.0 : d), ((i & 2) != 0 ? 0.0 : e));
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final double getDoubleMain() {
      return this.valueAlt;
   }

   @NotNull
   public final DecisionPrice compute(@NotNull DecisionPrice arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new DecisionPrice(this.value + arg.value, Math.max(this.valueAlt, arg.valueAlt));
   }

   public final double getDoubleNext() {
      return this.value;
   }

   public final double getDouble() {
      return this.valueAlt;
   }

   @NotNull
   public final DecisionPrice compute(double d, double e) {
      return new DecisionPrice(d, e);
   }

   public static DecisionPrice compute(DecisionPrice arg, double d, double e, int i, Object object) {
      if ((i & 1) != 0) {
         d = arg.value;
      }

      if ((i & 2) != 0) {
         e = arg.valueAlt;
      }

      return arg.compute(d, e);
   }

   @NotNull
   @Override
   public String toString() {
      return "DecisionPrice(ticks=" + this.value + ", difficulty=" + this.valueAlt + ")";
   }

   @Override
   public int hashCode() {
      int num = Double.hashCode(this.value);
      return num * 31 + Double.hashCode(this.valueAlt);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof DecisionPrice decisionPrice)) {
         return false;
      } else {
         return Double.compare(this.value, decisionPrice.value) != 0 ? false : Double.compare(this.valueAlt, decisionPrice.valueAlt) == 0;
      }
   }

   public DecisionPrice() {
      this(0.0, 0.0, 3, null);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final DecisionPrice get() {
         return DecisionPrice.REFAlt;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
