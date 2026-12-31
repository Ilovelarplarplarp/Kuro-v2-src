package kuro.neo.pathing.actions;

import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;

public interface ControlProgram {
   @NotNull
   MovementSimulationInput input(int i, @NotNull MovementSimulationState arg);
}
