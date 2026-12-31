package kuro.neo.pathing.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.TickEvent;

public final class PathingManager$Part5 implements Function2<SafeContext, TickEvent.Input.Post, Unit> {
   @Override
   public Unit invoke(SafeContext ctx, TickEvent.Input.Post ev) {
      this.apply(ctx, ev);
      return Unit.INSTANCE;
   }
   public final void apply(SafeContext arg, Event arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      TickEvent.Input.Post post = (TickEvent.Input.Post)arg2;
      SafeContext safeContext = arg;
      boolean flag = false;
      PathingSession pathingSession = PathingManager.getNext();
      if (pathingSession != null) {
         PathingSession pathingSession2 = pathingSession;
         PathingSession pathingSession3 = pathingSession2;
         boolean flag2 = false;
         pathingSession3.applyCore(safeContext);
      }
   }
}
