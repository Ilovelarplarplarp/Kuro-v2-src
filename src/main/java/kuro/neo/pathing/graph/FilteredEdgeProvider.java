package kuro.neo.pathing.graph;

import java.util.function.LongPredicate;
import org.jetbrains.annotations.NotNull;

public interface FilteredEdgeProvider {
   void edges(long l, @NotNull EdgeList arg, @NotNull LongPredicate longPredicate);
}
