package kuro.neo.pathing.actions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.physics.SimulationEnvironment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ProgramContext {
   @NotNull
   public final TrajectoryDecision ref;
   @NotNull
   public final BodyState refAlt;
   @NotNull
   public final List<HorizontalPoint2> list;
   @NotNull
   public final MotionConstraints refNext;
   @Nullable
   public final LaunchTrigger refMain;
   public final boolean flag;
   @NotNull
   public final SimulationEnvironment refSub;

   public ProgramContext(
      @NotNull TrajectoryDecision arg,
      @NotNull BodyState arg2,
      @NotNull List<HorizontalPoint2> list,
      @NotNull MotionConstraints arg3,
      @Nullable LaunchTrigger arg4,
      boolean bl,
      @NotNull SimulationEnvironment arg5
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.list = list;
      this.refNext = arg3;
      this.refMain = arg4;
      this.flag = bl;
      this.refSub = arg5;
   }

   @NotNull
   public final TrajectoryDecision getSub() {
      return this.ref;
   }

   @NotNull
   public final BodyState getNext() {
      return this.refAlt;
   }

   @NotNull
   public final List<HorizontalPoint2> getList() {
      return this.list;
   }

   @NotNull
   public final MotionConstraints getAlt() {
      return this.refNext;
   }

   @Nullable
   public final LaunchTrigger getMain() {
      return this.refMain;
   }

   public final boolean check() {
      return this.flag;
   }

   @NotNull
   public final SimulationEnvironment get() {
      return this.refSub;
   }
}
