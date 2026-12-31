package kuro.neo.pathing.coarse;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;

public final class FallArrival {
   @NotNull
   public final Stance ref;
   @NotNull
   public final FallEdge refAlt;

   public FallArrival(@NotNull Stance arg, @NotNull FallEdge arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
   }

   @NotNull
   public final Stance get() {
      return this.ref;
   }

   @NotNull
   public final FallEdge getAlt() {
      return this.refAlt;
   }
}
