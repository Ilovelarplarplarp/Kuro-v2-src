package kuro.neo.pathing.actions.families.jump;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class JumpDecisions$Part3<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      JumpDecisions$Part6 part6 = (JumpDecisions$Part6)object;
      boolean flag = false;
      Comparable comparable = part6.getDoubleNext();
      part6 = (JumpDecisions$Part6)object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, part6.getDoubleNext());
   }
}
