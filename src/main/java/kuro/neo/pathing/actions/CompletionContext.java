package kuro.neo.pathing.actions;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CompletionContext {
   @NotNull
   public final TrajectoryDecision ref;
   @NotNull
   public final BodyState refAlt;
   public final int count;
   @NotNull
   public final MovementSimulationState refNext;
   @NotNull
   public final Stance refMain;
   public final boolean flag;
   @Nullable
   public final LaunchTrigger refSub;

   public CompletionContext(
      @NotNull TrajectoryDecision arg,
      @NotNull BodyState arg2,
      int i,
      @NotNull MovementSimulationState arg3,
      @NotNull Stance arg4,
      boolean bl,
      @Nullable LaunchTrigger arg5
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.count = i;
      this.refNext = arg3;
      this.refMain = arg4;
      this.flag = bl;
      this.refSub = arg5;
   }

   @NotNull
   public final TrajectoryDecision getNext() {
      return this.ref;
   }

   @NotNull
   public final BodyState getSub() {
      return this.refAlt;
   }

   public final int getInt() {
      return this.count;
   }

   @NotNull
   public final MovementSimulationState getAlt() {
      return this.refNext;
   }

   @NotNull
   public final Stance get() {
      return this.refMain;
   }

   public final boolean check() {
      return this.flag;
   }

   @Nullable
   public final LaunchTrigger getMain() {
      return this.refSub;
   }
}
