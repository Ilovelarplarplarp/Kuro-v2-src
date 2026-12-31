package kuro.neo.pathing.actions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class MovementContext {
   @NotNull
   public final SimpleMoveOptions ref;
   @NotNull
   public final CoarseMoveCosts refAlt;

   public MovementContext(@NotNull SimpleMoveOptions arg, @NotNull CoarseMoveCosts arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
   }

   @NotNull
   public final SimpleMoveOptions getAlt() {
      return this.ref;
   }

   @NotNull
   public final CoarseMoveCosts get() {
      return this.refAlt;
   }
}
