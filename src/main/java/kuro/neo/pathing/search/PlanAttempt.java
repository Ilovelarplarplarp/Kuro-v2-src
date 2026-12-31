package kuro.neo.pathing.search;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlanAttempt {
   public final int bW;
   public final double bX;
   @Nullable
   public final TrajectoryDiagnostic bY;

   public PlanAttempt(int i, double d, @Nullable TrajectoryDiagnostic arg) {
      this.bW = i;
      this.bX = d;
      this.bY = arg;
   }

   public final int getInt() {
      return this.bW;
   }

   public final double getDoubleAlt() {
      return this.bX;
   }

   @Nullable
   public final TrajectoryDiagnostic get() {
      return this.bY;
   }

   public final int getIntAlt() {
      return this.bW;
   }

   public final double getDouble() {
      return this.bX;
   }

   @Nullable
   public final TrajectoryDiagnostic getAlt() {
      return this.bY;
   }

   @NotNull
   public final PlanAttempt compute(int i, double d, @Nullable TrajectoryDiagnostic arg) {
      return new PlanAttempt(i, d, arg);
   }

   public static PlanAttempt compute(PlanAttempt arg, int i, double d, TrajectoryDiagnostic arg2, int j, Object object) {
      if ((j & 1) != 0) {
         i = arg.bW;
      }

      if ((j & 2) != 0) {
         d = arg.bX;
      }

      if ((j & 4) != 0) {
         arg2 = arg.bY;
      }

      return arg.compute(i, d, arg2);
   }

   @NotNull
   @Override
   public String toString() {
      return "PlanAttempt(simulatedFrames=" + this.bW + ", finalGoalError=" + this.bX + ", diagnostic=" + this.bY + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.bW);
      num = num * 31 + Double.hashCode(this.bX);
      return num * 31 + (this.bY == null ? 0 : this.bY.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof PlanAttempt planAttempt)) {
         return false;
      } else if (this.bW != planAttempt.bW) {
         return false;
      } else {
         return Double.compare(this.bX, planAttempt.bX) != 0 ? false : Intrinsics.areEqual(this.bY, planAttempt.bY);
      }
   }
}
