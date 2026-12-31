package kuro.neo.pathing.coarse;

import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;

public interface ChainVisitor {
   void visit(@NotNull Stance arg, @NotNull ChainEdge arg2);
}
