package kuro.neo.pathing.actions;

import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface BodyState {
   @NotNull
   MovementSimulationState getAlt();

   @NotNull
   Stance getMain();

   @Nullable
   Integer getInteger();

   double getDouble();
}
