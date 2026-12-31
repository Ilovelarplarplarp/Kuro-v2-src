package kuro.neo.pathing.search;

import java.util.Comparator;
import java.util.Map.Entry;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;

public final class PublishedPath2$Part<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      Entry mapEntry = (Entry)object2;
      boolean flag = false;
      Integer numObj = (Integer)((Pair)mapEntry.getValue()).getFirst();
      mapEntry = (Entry)object;
      Integer numObj2 = numObj;
      flag = false;
      return ComparisonsKt.compareValues(numObj2, (Integer)((Pair)mapEntry.getValue()).getFirst());
   }
}
