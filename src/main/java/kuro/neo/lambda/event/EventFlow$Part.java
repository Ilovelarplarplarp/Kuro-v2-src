package kuro.neo.lambda.event;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class EventFlow$Part<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      EventFlow.Registration registration = (EventFlow.Registration)object2;
      boolean flag = false;
      Comparable comparable = registration.getIntAlt();
      registration = (EventFlow.Registration)object;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, registration.getIntAlt());
   }
}
