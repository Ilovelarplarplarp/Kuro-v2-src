package kuro.neo.pathing.world;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class Footing$Patch$Part<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      int num = ((Number)object).intValue();
      boolean flag = false;
      int num2 = num % 27 - 13;
      int num3 = num / 27 - 13;
      Comparable comparable = num2 * num2 + num3 * num3;
      num = ((Number)object2).intValue();
      Comparable comparable2 = comparable;
      flag = false;
      num2 = num % 27 - 13;
      num3 = num / 27 - 13;
      return ComparisonsKt.compareValues(comparable2, num2 * num2 + num3 * num3);
   }
}
