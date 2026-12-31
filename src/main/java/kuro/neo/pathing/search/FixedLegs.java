package kuro.neo.pathing.search;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.coarse.SwitchableValueField;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FixedLegs implements LegSource {
   @NotNull
   public final List<PlanLeg> ar;
   public int as;
   @NotNull
   public final SwitchableValueField at;

   public FixedLegs(@NotNull List<PlanLeg> list, int i, @NotNull SwitchableValueField arg) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg, "");
      this.ar = list;
      this.as = i;
      this.at = arg;
   }

   @Override
   public boolean check() {
      return this.as + 1 < this.ar.size();
   }

   @Nullable
   @Override
   public CoarseRoutePlan compute(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!this.check()) {
         return null;
      }

      int num = this.as++;
      this.at.apply(this.ar.get(this.as).getAlt());
      return this.ar.get(this.as).get();
   }

   @NotNull
   @Override
   public CoarseRoutePlan getNext() {
      int num = this.as;
      this.as = num + -1;
      this.at.apply(this.ar.get(this.as).getAlt());
      return this.ar.get(this.as).get();
   }
}
