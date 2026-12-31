package kuro.neo.pathing.actions;

import org.jetbrains.annotations.NotNull;

public final class CoarseMoveCosts2 {
   @NotNull
   public static final CoarseMoveCosts REF = CoarseMoveCosts.REF.get();

   public static final CoarseMoveCosts get() { return REF; }
}
