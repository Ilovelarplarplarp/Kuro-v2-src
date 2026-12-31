package kuro.neo.pathing.actions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class PricedDecision {
   @NotNull
   public final TrajectoryDecision ref;
   @NotNull
   public final DecisionPrice refAlt;

   public PricedDecision(@NotNull TrajectoryDecision arg, @NotNull DecisionPrice arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
   }

   @NotNull
   public final TrajectoryDecision get() {
      return this.ref;
   }

   @NotNull
   public final DecisionPrice getAlt() {
      return this.refAlt;
   }
}
