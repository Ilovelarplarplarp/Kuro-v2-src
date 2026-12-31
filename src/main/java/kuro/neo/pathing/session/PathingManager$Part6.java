package kuro.neo.pathing.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.context.SafeContext;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.MovementEvent;
import kuro.neo.lambda.util.player.MovementUtils;
import kuro.neo.pathing.physics.MovementSimulationInput;

public final class PathingManager$Part6 implements Function2<SafeContext, MovementEvent.InputUpdate, Unit> {
   @Override
   public Unit invoke(SafeContext ctx, MovementEvent.InputUpdate ev) {
      this.apply(ctx, ev);
      return Unit.INSTANCE;
   }
   public final void apply(SafeContext arg, Event arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      MovementEvent.InputUpdate inputUpdate = (MovementEvent.InputUpdate)arg2;
      SafeContext safeContext = arg;
      boolean flag = false;
      PathingSession pathingSession = PathingManager.getNext();
      if (pathingSession != null) {
         PathingSession pathingSession2 = pathingSession;
         PathingSession pathingSession3 = pathingSession2;
         boolean flag2 = false;
         MovementSimulationInput movementSimulationInput = pathingSession3.computeAlt(safeContext);
         if (movementSimulationInput != null) {
            MovementSimulationInput movementSimulationInput2 = movementSimulationInput;
            MovementUtils.REF.apply(inputUpdate.getInput(), movementSimulationInput2.getDoubleAlt(), movementSimulationInput2.getDoubleNext(), movementSimulationInput2.checkCore(), movementSimulationInput2.checkMain(), movementSimulationInput2.checkSub());
         }
      }
   }
}
