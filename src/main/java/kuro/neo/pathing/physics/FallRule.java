package kuro.neo.pathing.physics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FallRule {
   @NotNull
   public static final FallRule.Companion REF = new FallRule.Companion();
   public final double value;
   public final double valueAlt;
   public final boolean flag;
   public final double valueNext;
   @NotNull
   public static final FallRule REFAlt = new FallRule(1.0, 1.0, false, 0.0, 12, null);
   @NotNull
   public static final FallRule REFNext = new FallRule(1.0, 0.2F, false, 0.0, 12, null);
   @NotNull
   public static final FallRule REFMain = new FallRule(0.5, 1.0, false, 0.0, 12, null);
   @NotNull
   public static final FallRule REFSub = new FallRule(1.0, 0.0, false, 0.0, 12, null);
   @NotNull
   public static final FallRule REFExtra = new FallRule(1.0, 1.0, true, 0.0, 8, null);
   @NotNull
   public static final FallRule REFCore = new FallRule(1.0, 2.0, false, 2.5, 4, null);
   public static final double VALUE = 0.5;

   public FallRule(double d, double e, boolean bl, double f) {
      this.value = d;
      this.valueAlt = e;
      this.flag = bl;
      this.valueNext = f;
   }

   public FallRule(double d, double e, boolean bl, double f, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(d, e, ((i & 4) != 0 ? false : bl), ((i & 8) != 0 ? 0.0 : f));
   }

   public final double getDoubleSub() {
      return this.value;
   }

   public final double getDoubleExtra() {
      return this.valueAlt;
   }

   public final boolean check() {
      return this.flag;
   }

   public final double getDoubleAlt() {
      return this.valueNext;
   }

   public final boolean checkAlt() {
      return this.valueNext <= 0.0 && (this.value < REFAlt.value || this.valueAlt < REFAlt.valueAlt);
   }

   public final double getDoubleNext() {
      return this.value;
   }

   public final double getDoubleMain() {
      return this.valueAlt;
   }

   public final boolean checkNext() {
      return this.flag;
   }

   public final double getDouble() {
      return this.valueNext;
   }

   @NotNull
   public final FallRule compute(double d, double e, boolean bl, double f) {
      return new FallRule(d, e, bl, f);
   }

   public static FallRule compute(FallRule arg, double d, double e, boolean bl, double f, int i, Object object) {
      if ((i & 1) != 0) {
         d = arg.value;
      }

      if ((i & 2) != 0) {
         e = arg.valueAlt;
      }

      if ((i & 4) != 0) {
         bl = arg.flag;
      }

      if ((i & 8) != 0) {
         f = arg.valueNext;
      }

      return arg.compute(d, e, bl, f);
   }

   @NotNull
   @Override
   public String toString() {
      return "FallRule(distanceScale="
         + this.value
         + ", damagePerDistance="
         + this.valueAlt
         + ", tramples="
         + this.flag
         + ", addedDistance="
         + this.valueNext
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Double.hashCode(this.value);
      num = num * 31 + Double.hashCode(this.valueAlt);
      num = num * 31 + Boolean.hashCode(this.flag);
      return num * 31 + Double.hashCode(this.valueNext);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof FallRule fallRule)) {
         return false;
      } else if (Double.compare(this.value, fallRule.value) != 0) {
         return false;
      } else if (Double.compare(this.valueAlt, fallRule.valueAlt) != 0) {
         return false;
      } else {
         return this.flag != fallRule.flag ? false : Double.compare(this.valueNext, fallRule.valueNext) == 0;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final FallRule getExtra() {
         return FallRule.REFAlt;
      }

      @NotNull
      public final FallRule getNext() {
         return FallRule.REFNext;
      }

      @NotNull
      public final FallRule get() {
         return FallRule.REFMain;
      }

      @NotNull
      public final FallRule getSub() {
         return FallRule.REFSub;
      }

      @NotNull
      public final FallRule getMain() {
         return FallRule.REFExtra;
      }

      @NotNull
      public final FallRule getAlt() {
         return FallRule.REFCore;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
