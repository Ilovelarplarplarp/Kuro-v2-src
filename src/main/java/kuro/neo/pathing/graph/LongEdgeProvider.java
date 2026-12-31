package kuro.neo.pathing.graph;

import org.jetbrains.annotations.NotNull;

public interface LongEdgeProvider {
   void edges(long l, @NotNull EdgeList arg);
}
