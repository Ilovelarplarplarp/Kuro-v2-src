package kuro.neo.pathing.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.WorldEvent;
import kuro.neo.lambda.util.world.ChunkPacketLoadContext;
import kuro.neo.pathing.world.streaming.PathingWorld;

public final class PathingManager$Part3 implements Function1<WorldEvent.BlockUpdate.Client, Unit> {
   @Override
   public Unit invoke(WorldEvent.BlockUpdate.Client ev) {
      this.apply(ev);
      return Unit.INSTANCE;
   }
   public final void apply(Event arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      WorldEvent.BlockUpdate.Client client = (WorldEvent.BlockUpdate.Client)arg;
      boolean flag = false;
      if (client.getWorld().isClient() && !Intrinsics.areEqual(client.getBlockState(), client.getBlockStateAlt()) && !ChunkPacketLoadContext.check()) {
         PathingSession pathingSession = PathingManager.getNext();
         if (pathingSession != null) {
            pathingSession.apply(client.getBlockPos());
         }

         PlanningJourney planningJourney = PathingManager.getExtra();
         if (planningJourney != null) {
            PathingWorld pathingWorld = planningJourney.getSub();
            if (pathingWorld != null) {
               pathingWorld.apply(client.getBlockPos());
            }
         }

         PathingManager.mV.apply(client.getBlockPos());
      }
   }
}
