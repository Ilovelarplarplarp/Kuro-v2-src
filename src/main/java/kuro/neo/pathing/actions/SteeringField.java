package kuro.neo.pathing.actions;

import java.util.List;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SteeringField {
   @NotNull
   SteeringField.Companion REF = SteeringField.Companion.REF;
   int COUNT = 6;

   @NotNull
   List<Stance> computeList(@NotNull Stance arg, @Nullable Stance arg2, int i);

   double computeDouble(@NotNull Stance arg);

   boolean matches(@NotNull Stance arg);

   final class Companion {
      public static final kuro.neo.pathing.actions.SteeringField.Companion REF = new kuro.neo.pathing.actions.SteeringField.Companion();

      public static final int COUNT = 6;
   }
}
