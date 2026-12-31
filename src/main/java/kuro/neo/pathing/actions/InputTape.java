package kuro.neo.pathing.actions;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;

public final class InputTape implements ControlProgram {
   @NotNull
   public final List<MovementSimulationInput> list;

   public InputTape(@NotNull Iterable<MovementSimulationInput> iterable) {
      super();
      Intrinsics.checkNotNullParameter(iterable, "");
      this.list = CollectionsKt.toList(iterable);
   }

   public final int getInt() {
      return this.list.size();
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.list.get(i);
   }

   @NotNull
   public final MovementSimulationInput compute(int i) {
      return this.list.get(i);
   }

   @NotNull
   public final List<MovementSimulationInput> getList() {
      return this.list;
   }
}
