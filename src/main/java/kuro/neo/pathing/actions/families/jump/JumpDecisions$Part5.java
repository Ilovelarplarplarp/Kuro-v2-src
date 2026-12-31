package kuro.neo.pathing.actions.families.jump;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class JumpDecisions$Part5<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      JumpDecisions$Part6 part6 = (JumpDecisions$Part6)object;
      boolean flag = false;
      Comparable comparable = part6.getDoubleAlt();
      part6 = (JumpDecisions$Part6)object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, part6.getDoubleAlt());
   }
}
