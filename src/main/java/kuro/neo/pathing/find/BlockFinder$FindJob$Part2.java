package kuro.neo.pathing.find;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class BlockFinder$FindJob$Part2<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      BlockFinder.Choice choice = (BlockFinder.Choice)object;
      boolean flag = false;
      Comparable comparable = choice.get().getDouble();
      choice = (BlockFinder.Choice)object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, choice.get().getDouble());
   }
}
