package kuro.neo.pathing.search;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AttemptAccumulator {
   @NotNull
   public final SearchProbe ref;
   public int count;
   @Nullable
   public PlanAttempt refAlt;
   public double value;

   public AttemptAccumulator(@NotNull SearchProbe arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.ref = arg;
      this.value = Double.POSITIVE_INFINITY;
   }

   public final int getInt() {
      return this.count;
   }

   @Nullable
   public final PlanAttempt get() {
      return this.refAlt;
   }

   public final void apply(@NotNull TrajectoryRollout arg, boolean bl, @NotNull HorizontalPoint2 arg2, @Nullable TrajectoryDiagnostic arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref.apply(arg, bl, arg3);
      int num = this.count++;
      Vec3d vec = arg.getSub().getVec3d();
      double dVal = vec.x - arg2.getDoubleExtra();
      double dVal2 = vec.z - arg2.getDouble();
      double dVal3 = dVal * dVal + dVal2 * dVal2;
      if (this.refAlt == null || !(dVal3 >= this.value)) {
         this.value = dVal3;
         this.refAlt = new PlanAttempt(arg.getListNext().size(), Math.hypot(dVal, dVal2), arg3);
      }
   }
}
