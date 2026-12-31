package kuro.neo.pathing.find;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;

public final class LoadedBlocks$Part<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      Pair pair = (Pair)object;
      boolean flag = false;
      Double dObj = (Double)pair.getSecond();
      pair = (Pair)object2;
      Double dObj2 = dObj;
      flag = false;
      return ComparisonsKt.compareValues(dObj2, (Double)pair.getSecond());
   }
}
