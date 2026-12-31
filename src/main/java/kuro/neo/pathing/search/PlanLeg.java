package kuro.neo.pathing.search;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.coarse.CoarseValueField;
import org.jetbrains.annotations.NotNull;

public final class PlanLeg {
   @NotNull
   public final CoarseRoutePlan cI;
   @NotNull
   public final CoarseValueField cJ;

   public PlanLeg(@NotNull CoarseRoutePlan arg, @NotNull CoarseValueField arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.cI = arg;
      this.cJ = arg2;
   }

   @NotNull
   public final CoarseRoutePlan get() {
      return this.cI;
   }

   @NotNull
   public final CoarseValueField getAlt() {
      return this.cJ;
   }
}
