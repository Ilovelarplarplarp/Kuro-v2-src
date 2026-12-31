package kuro.neo.pathing.actions.families.jump;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;

public final class JumpDecisions$Part4<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      Pair pair = (Pair)object;
      Double first = (Double)pair.getSecond();
      pair = (Pair)object2;
      Double second = (Double)pair.getSecond();
      return ComparisonsKt.compareValues(first, second);
   }
}
