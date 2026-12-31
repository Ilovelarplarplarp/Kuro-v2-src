package kuro.neo.pathing.search;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationInput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GraftContext {
   @NotNull
   public final Function3<ValueAnchor3, TrajectoryDecision, List<Stance>, Outcome> bg;
   @NotNull
   public final Function2<ValueAnchor3, List<MovementSimulationInput>, ValueAnchor3> bh;
   @NotNull
   public final Function1<ValueAnchor3, TrajectoryDecision> bi;
   @Nullable
   public final Function1<ValueAnchor3, Solution> bj;

   public GraftContext(
      @NotNull Function3<? super ValueAnchor3, ? super TrajectoryDecision, ? super List<Stance>, ? extends Outcome> function3,
      @NotNull Function2<? super ValueAnchor3, ? super List<MovementSimulationInput>, ValueAnchor3> function2,
      @NotNull Function1<? super ValueAnchor3, ? extends TrajectoryDecision> function1,
      @Nullable Function1<? super ValueAnchor3, Solution> function12
   ) {
      super();
      Intrinsics.checkNotNullParameter(function3, "");
      Intrinsics.checkNotNullParameter(function2, "");
      Intrinsics.checkNotNullParameter(function1, "");
      this.bg = (Function3)function3;
      this.bh = (Function2)function2;
      this.bi = (Function1<ValueAnchor3,TrajectoryDecision>)function1;
      this.bj = (Function1<ValueAnchor3,Solution>)function12;
   }

   @NotNull
   public final Function3<ValueAnchor3, TrajectoryDecision, List<Stance>, Outcome> getFunction3() {
      return this.bg;
   }

   @NotNull
   public final Function2<ValueAnchor3, List<MovementSimulationInput>, ValueAnchor3> getFunction2() {
      return this.bh;
   }

   @NotNull
   public final Function1<ValueAnchor3, TrajectoryDecision> getFunction1Alt() {
      return this.bi;
   }

   @Nullable
   public final Function1<ValueAnchor3, Solution> getFunction1() {
      return this.bj;
   }
}
