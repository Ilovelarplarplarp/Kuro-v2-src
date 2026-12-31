package kuro.neo.pathing.find;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class CachedBlocks$Part2<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      CachedBlocks.Area area = (CachedBlocks.Area)object;
      boolean flag = false;
      Comparable comparable = area.getDouble();
      area = (CachedBlocks.Area)object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, area.getDouble());
   }
}
