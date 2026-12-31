package kuro.neo.pathing.actions.control;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TerminalApproach {
   public final boolean flag;
   public final double value;
   @Nullable
   public final Double doubleVal;

   public TerminalApproach(boolean bl, double d, @Nullable Double double_) {
      this.flag = bl;
      this.value = d;
      this.doubleVal = double_;
   }

   public final boolean checkAlt() {
      return this.flag;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   @Nullable
   public final Double getDouble() {
      return this.doubleVal;
   }

   public final boolean check() {
      return this.flag;
   }

   public final double getDoubleMain() {
      return this.value;
   }

   @Nullable
   public final Double getDoubleNext() {
      return this.doubleVal;
   }

   @NotNull
   public final TerminalApproach compute(boolean bl, double d, @Nullable Double double_) {
      return new TerminalApproach(bl, d, double_);
   }

   public static TerminalApproach compute(TerminalApproach arg, boolean bl, double d, Double double_, int i, Object object) {
      if ((i & 1) != 0) {
         bl = arg.flag;
      }

      if ((i & 2) != 0) {
         d = arg.value;
      }

      if ((i & 4) != 0) {
         double_ = arg.doubleVal;
      }

      return arg.compute(bl, d, double_);
   }

   @NotNull
   @Override
   public String toString() {
      return "TerminalApproach(sprint=" + this.flag + ", brakeDistance=" + this.value + ", stepUpJumpLeadDistance=" + this.doubleVal + ")";
   }

   @Override
   public int hashCode() {
      int num = Boolean.hashCode(this.flag);
      num = num * 31 + Double.hashCode(this.value);
      return num * 31 + (this.doubleVal == null ? 0 : this.doubleVal.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof TerminalApproach terminalApproach)) {
         return false;
      } else if (this.flag != terminalApproach.flag) {
         return false;
      } else {
         return Double.compare(this.value, terminalApproach.value) != 0 ? false : Intrinsics.areEqual(this.doubleVal, terminalApproach.doubleVal);
      }
   }
}
