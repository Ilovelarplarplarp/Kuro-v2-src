package kuro.neo.pathing.search;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GatedRollout {
   @NotNull
   public final TrajectoryRollout bc;
   @Nullable
   public final Integer bd;
   public final boolean be;
   @Nullable
   public final TrajectoryDiagnostic bf;

   public GatedRollout(@NotNull TrajectoryRollout arg, @Nullable Integer integer, boolean bl, @Nullable TrajectoryDiagnostic arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.bc = arg;
      this.bd = integer;
      this.be = bl;
      this.bf = arg2;
   }

   @NotNull
   public final TrajectoryRollout get() {
      return this.bc;
   }

   @Nullable
   public final Integer getInteger() {
      return this.bd;
   }

   public final boolean check() {
      return this.be;
   }

   @Nullable
   public final TrajectoryDiagnostic getAlt() {
      return this.bf;
   }
}
