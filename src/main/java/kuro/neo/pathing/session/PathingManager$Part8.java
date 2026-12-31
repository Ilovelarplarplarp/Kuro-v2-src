package kuro.neo.pathing.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.WorldEvent;
import kuro.neo.pathing.world.streaming.PathingWorld;
import net.minecraft.util.math.ChunkPos;

public final class PathingManager$Part8 implements Function1<WorldEvent.ChunkEvent.Load, Unit> {
   @Override
   public Unit invoke(WorldEvent.ChunkEvent.Load ev) {
      this.apply(ev);
      return Unit.INSTANCE;
   }
   public final void apply(Event arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      WorldEvent.ChunkEvent.Load load = (WorldEvent.ChunkEvent.Load)arg;
      boolean flag = false;
      ChunkPos chunkPos = load.getWorldChunkAlt().getPos();
      Intrinsics.checkNotNullExpressionValue(chunkPos, "");
      ChunkPos chunkPos2 = chunkPos;
      PathingSession pathingSession = PathingManager.getNext();
      if (pathingSession != null) {
         pathingSession.apply(chunkPos2.x, chunkPos2.z);
      }

      PlanningJourney planningJourney = PathingManager.getExtra();
      if (planningJourney != null) {
         PathingWorld pathingWorld = planningJourney.getSub();
         if (pathingWorld != null) {
            pathingWorld.apply(chunkPos2.x, chunkPos2.z);
         }
      }

      PathingManager.mV.apply(chunkPos2.x, chunkPos2.z);
   }
}
