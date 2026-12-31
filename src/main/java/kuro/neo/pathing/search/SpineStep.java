package kuro.neo.pathing.search;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationInput;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface SpineStep permits SpineStep.Decide, SpineStep.Replay {
   int getInt();

   final class Decide implements SpineStep {
      @NotNull
      public final TrajectoryDecision je;
      public final int jf;
      @Nullable
      public final PlantMemo jg;
      @Nullable
      public final List<Stance> jh;

      public Decide(@NotNull TrajectoryDecision arg, int i, @Nullable PlantMemo arg2, @Nullable List<Stance> list) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.je = arg;
         this.jf = i;
         this.jg = arg2;
         this.jh = list;
      }

      public Decide(TrajectoryDecision arg, int i, PlantMemo arg2, List list, int j, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, i, ((j & 4) != 0 ? null : arg2), ((j & 8) != 0 ? null : list));
      }

      @NotNull
      public final TrajectoryDecision getAlt() {
         return this.je;
      }

      @Override
      public int getInt() {
         return this.jf;
      }

      @Nullable
      public final PlantMemo get() {
         return this.jg;
      }

      @Nullable
      public final List<Stance> getList() {
         return this.jh;
      }
   }

   final class Replay implements SpineStep {
      @NotNull
      public final List<MovementSimulationInput> ji;
      public final int jj;

      public Replay(@NotNull List<MovementSimulationInput> list, int i) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         this.ji = list;
         this.jj = i;
      }

      @NotNull
      public final List<MovementSimulationInput> getList() {
         return this.ji;
      }

      @Override
      public int getInt() {
         return this.jj;
      }
   }
}
