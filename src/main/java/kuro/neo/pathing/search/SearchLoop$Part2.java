package kuro.neo.pathing.search;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class SearchLoop$Part2<T> implements Comparator<T> {
   public kuro.neo.pathing.search.SearchLoop hw;

   public SearchLoop$Part2(SearchLoop arg) {
      this.hw = arg;
   }

   @Override
   public final int compare(T object, T object2) {
      ValueAnchor3 valueAnchor3 = (ValueAnchor3)object;
      boolean flag = false;
      Comparable comparable = valueAnchor3.getInt() + this.hw.gd.computeDouble(valueAnchor3.getMain());
      valueAnchor3 = (ValueAnchor3)object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, valueAnchor3.getInt() + this.hw.gd.computeDouble(valueAnchor3.getMain()));
   }
}
