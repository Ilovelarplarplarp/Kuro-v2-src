package kuro.neo.pathing.physics;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public final class SimulationSnapshotOutOfBoundsException extends SimulationEnvironmentException {
   @NotNull
   public final BlockPos blockPos;

   public SimulationSnapshotOutOfBoundsException(@NotNull BlockPos blockPos) {
      super("Movement simulation read outside its snapshot at " + blockPos, null);
      Intrinsics.checkNotNullParameter(blockPos, "");
      this.blockPos = blockPos;
   }

   @NotNull
   public final BlockPos getBlockPos() {
      return this.blockPos;
   }
}
