package kuro.neo.pathing.physics;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class RefusedUseException extends SimulationEnvironmentException {
   @NotNull
   public final BlockUse ref;

   public RefusedUseException(@NotNull BlockUse arg) {
      super("The planned use of " + arg.getBlockPos() + " at " + arg.getVec3d() + " is not possible", null);
      Intrinsics.checkNotNullParameter(arg, "");
      this.ref = arg;
   }

   @NotNull
   public final BlockUse get() {
      return this.ref;
   }
}
