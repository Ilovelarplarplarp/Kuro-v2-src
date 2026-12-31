package kuro.neo.pathing.coarse;

import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;

public interface FallVisitor {
   void visit(@NotNull Stance arg, @NotNull FallEdge arg2);
}
