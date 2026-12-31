package kuro.neo.pathing.graph;

import org.jetbrains.annotations.NotNull;

public interface RelevantEdgeProvider {
   void edges(long l, @NotNull EdgeList arg, @NotNull EdgeRelevance arg2);
}
