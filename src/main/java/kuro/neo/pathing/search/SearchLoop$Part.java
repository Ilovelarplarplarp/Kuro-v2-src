package kuro.neo.pathing.search;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class SearchLoop$Part<T> implements Comparator<T> {
   public kuro.neo.pathing.search.SpineGraft hx;

   public SearchLoop$Part(SpineGraft arg) {
      this.hx = arg;
   }

   @Override
   public final int compare(T object, T object2) {
      ValueAnchor3 valueAnchor3 = (ValueAnchor3)object2;
      boolean flag = false;
      Comparable comparable = this.hx.computeInteger(valueAnchor3);
      valueAnchor3 = (ValueAnchor3)object;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, this.hx.computeInteger(valueAnchor3));
   }
}
