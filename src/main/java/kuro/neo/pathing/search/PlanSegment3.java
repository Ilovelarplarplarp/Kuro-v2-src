package kuro.neo.pathing.search;

import kotlin.NoWhenBranchMatchedException;

public final class PlanSegment3 {
   public static final PlanSegment computeAlt(PlanSegment arg, int i) {
      PlanSegment planSegment = arg;
      PlanSegment planSegment2;
      if (planSegment instanceof PlanSegment.Move) {
         planSegment2 = new PlanSegment.Move(
            ((PlanSegment.Move)arg).getNext(),
            ((PlanSegment.Move)arg).get(),
            ((PlanSegment.Move)arg).getAlt(),
            ((PlanSegment.Move)arg).getList(),
            ((PlanSegment.Move)arg).getIntAlt() + i,
            ((PlanSegment.Move)arg).getListAlt()
         );
      } else {
         if (!(planSegment instanceof PlanSegment.Terminal)) {
            throw new NoWhenBranchMatchedException();
         }

         planSegment2 = new PlanSegment.Terminal(
            ((PlanSegment.Terminal)arg).get(),
            ((PlanSegment.Terminal)arg).getAlt(),
            ((PlanSegment.Terminal)arg).getList(),
            ((PlanSegment.Terminal)arg).getIntAlt() + i
         );
      }

      return planSegment2;
   }

   public static final PlanSegment compute(PlanSegment arg, int i) {
      return computeAlt(arg, i);
   }
}
