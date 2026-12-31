package kuro.neo.pathing.physics;

public final class MovementSimulationState3 {
   public static final boolean matches(MovementSimulationState arg) {
      return arg.checkNext() && arg.getIntAlt() == 0 && arg.getVec3dNext().x == 0.0 && arg.getVec3dNext().z == 0.0;
   }

   public static final boolean matchesAlt(MovementSimulationState arg) {
      return matches(arg);
   }
}
