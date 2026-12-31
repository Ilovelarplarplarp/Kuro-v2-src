package kuro.neo.pathing.find;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class NearestBlocks$Part<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      FoundBlock foundBlock = (FoundBlock)object;
      boolean flag = false;
      Comparable comparable = foundBlock.getDouble();
      foundBlock = (FoundBlock)object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, foundBlock.getDouble());
   }
}
