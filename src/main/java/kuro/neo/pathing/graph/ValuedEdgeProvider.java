package kuro.neo.pathing.graph;

import java.util.function.LongToDoubleFunction;
import org.jetbrains.annotations.NotNull;

public interface ValuedEdgeProvider {
   void edges(long l, @NotNull EdgeList arg, @NotNull LongToDoubleFunction longToDoubleFunction);
}
