package kuro.neo.pathing.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.TickEvent;
import kuro.neo.pathing.debug.PlanningDebugChannel;
import kuro.util.rotation.RotationComponent;

public final class PathingManager$Part2 implements Function2<SafeContext, TickEvent.Pre, Unit> {
   @Override
   public final Unit invoke(SafeContext arg, TickEvent.Pre arg2) {
      this.apply(arg, arg2);
      return Unit.INSTANCE;
   }

   public final void apply(SafeContext arg, Event arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      TickEvent.Pre pre = (TickEvent.Pre)arg2;
      SafeContext safeContext = arg;
      boolean flag2 = false;
      if (PathingManager.getNext() == null && PathingManager.getExtra() == null && PlanningDebugChannel.REF.checkNext()) {
         PlanningDebugChannel.REF.update();
      }

      boolean flag3 = PathingManager.getNext() != null || PathingManager.getExtra() != null;
      RotationComponent.flag = flag3;
      RotationComponent.AS = flag3;
      long longVal = System.nanoTime();
      if (PathingManager.getLong() != 0L && longVal - PathingManager.getLong() > 100000000L) {
         Lambda.REF.getLogger().warn("client tick gap {} ms before pathing tick", (longVal - PathingManager.getLong()) / 1000000L);
      }

      PathingManager.apply(longVal);
      PathingSession pathingSession = PathingManager.getNext();
      PathingManager.apply(PathingManager.mU, pathingSession);
      if (pathingSession != null) {
         PathingSession pathingSession2 = pathingSession;
         boolean flag4 = false;
         pathingSession2.applyExtra(safeContext);
      }
   }
}
