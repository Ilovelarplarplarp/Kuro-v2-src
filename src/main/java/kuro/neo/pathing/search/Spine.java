package kuro.neo.pathing.search;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class Spine {
   @NotNull
   public final List<SpineStep> iJ;
   @NotNull
   public final List<PlanLeg> iK;

   public Spine(@NotNull List<? extends SpineStep> list, @NotNull List<PlanLeg> list2) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      this.iJ = (List<SpineStep>)list;
      this.iK = list2;
   }

   @NotNull
   public final List<SpineStep> getListAlt() {
      return this.iJ;
   }

   @NotNull
   public final List<PlanLeg> getList() {
      return this.iK;
   }
}
