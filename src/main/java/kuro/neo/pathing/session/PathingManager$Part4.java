package kuro.neo.pathing.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.WorldEvent;
import kuro.neo.pathing.world.streaming.PathingWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkSection;

public final class PathingManager$Part4 implements Function1<WorldEvent.ChunkEvent.Unload, Unit> {
   @Override
   public Unit invoke(WorldEvent.ChunkEvent.Unload ev) {
      this.apply(ev);
      return Unit.INSTANCE;
   }
   public final void apply(Event arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      WorldEvent.ChunkEvent.Unload unload = (WorldEvent.ChunkEvent.Unload)arg;
      boolean flag = false;
      ChunkPos chunkPos = unload.getWorldChunkAlt().getPos();
      Intrinsics.checkNotNullExpressionValue(chunkPos, "");
      ChunkPos chunkPos2 = chunkPos;
      ChunkSection[] chunkSectionArr = unload.getWorldChunkAlt().getSectionArray();
      Intrinsics.checkNotNullExpressionValue(chunkSectionArr, "");
      ChunkSection[] chunkSectionArr2 = chunkSectionArr;
      PathingSession pathingSession = PathingManager.getNext();
      if (pathingSession != null) {
         pathingSession.apply(chunkPos2.x, chunkPos2.z, chunkSectionArr2);
      }

      PlanningJourney planningJourney = PathingManager.getExtra();
      if (planningJourney != null) {
         PathingWorld pathingWorld = planningJourney.getSub();
         if (pathingWorld != null) {
            pathingWorld.apply(chunkPos2.x, chunkPos2.z, chunkSectionArr2);
         }
      }

      PathingManager.mV.apply(chunkPos2.x, chunkPos2.z, chunkSectionArr2);
   }
}
