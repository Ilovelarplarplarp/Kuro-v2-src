package kuro.neo.pathing.physics;

import kotlin.jvm.internal.DefaultConstructorMarker;

public abstract sealed class SimulationEnvironmentException
   extends IllegalStateException
   permits RefusedUseException,
   SimulationSnapshotOutOfBoundsException,
   SnapshotSectionUnavailableException,
   UnsupportedBlockPhysicsException {
   public SimulationEnvironmentException(String string) {
      super(string);
   }

   public SimulationEnvironmentException(String string, DefaultConstructorMarker defaultConstructorMarker) {
      this(string);
   }
}
