package kuro.neo.pathing.coarse;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;

public final class ChainArrival {
   @NotNull
   public final Stance ref;
   @NotNull
   public final ChainEdge refAlt;

   public ChainArrival(@NotNull Stance arg, @NotNull ChainEdge arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
   }

   @NotNull
   public final Stance getAlt() {
      return this.ref;
   }

   @NotNull
   public final ChainEdge get() {
      return this.refAlt;
   }
}
