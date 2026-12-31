package kuro.neo.pathing.coarse;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class BreathingStops$Part<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      BreathingStops.Label label = (BreathingStops.Label)object;
      boolean flag = false;
      Comparable comparable = label.getDouble();
      label = (BreathingStops.Label)object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, label.getDouble());
   }
}
