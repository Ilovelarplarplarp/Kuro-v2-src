package kuro.neo.pathing.session;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.event.Event;
import kuro.neo.lambda.event.events.ConnectionEvent;
import kuro.neo.pathing.world.store.TerrainStores;

public final class PathingManager$Part7 implements Function1<ConnectionEvent.Disconnect, Unit> {
   @Override
   public Unit invoke(ConnectionEvent.Disconnect ev) {
      this.apply(ev);
      return Unit.INSTANCE;
   }
   public final void apply(Event arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ConnectionEvent.Disconnect disconnect = (ConnectionEvent.Disconnect)arg;
      boolean flag = false;
      PathingManager.mU.update();
      TerrainStores.yJ.update();
   }
}
