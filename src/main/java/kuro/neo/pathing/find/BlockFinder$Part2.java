package kuro.neo.pathing.find;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.TickEvent;

public final class BlockFinder$Part2 implements Function2<SafeContext, TickEvent.Pre, Unit> {
   @Override
   public Unit invoke(SafeContext ctx, TickEvent.Pre ev) {
      this.apply(ctx, ev);
      return Unit.INSTANCE;
   }
   public final void apply(SafeContext arg, Event arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      TickEvent.Pre pre = (TickEvent.Pre)arg2;
      SafeContext safeContext = arg;
      boolean flag = false;
      BlockFinder.FindJob findJob = BlockFinder.get();
      if (findJob != null) {
         BlockFinder.FindJob findJob2 = findJob;
         BlockFinder.FindJob findJob3 = findJob2;
         boolean flag2 = false;
         if (!findJob3.matches(safeContext) && BlockFinder.get() == findJob2) {
            BlockFinder.apply(null);
         }
      }
   }
}
