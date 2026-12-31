package kuro.neo.pathing.physics;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public final class UnsupportedBlockPhysicsException extends SimulationEnvironmentException {
   @NotNull
   public final BlockPos blockPos;
   @NotNull
   public final UnsupportedPhysics ref;

   public UnsupportedBlockPhysicsException(@NotNull BlockPos blockPos, @NotNull UnsupportedPhysics arg) {
      super("Unsupported movement physics at " + blockPos + ": " + arg, null);
      Intrinsics.checkNotNullParameter(blockPos, "");
      Intrinsics.checkNotNullParameter(arg, "");
      this.blockPos = blockPos;
      this.ref = arg;
   }

   @NotNull
   public final BlockPos getBlockPos() {
      return this.blockPos;
   }

   @NotNull
   public final UnsupportedPhysics get() {
      return this.ref;
   }
}
