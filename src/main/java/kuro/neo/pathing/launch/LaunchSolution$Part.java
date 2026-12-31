package kuro.neo.pathing.launch;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class LaunchSolution$Part<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      LaunchSolution launchSolution = (LaunchSolution)object2;
      boolean flag = false;
      Comparable comparable = launchSolution.getDoubleNext();
      launchSolution = (LaunchSolution)object;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, launchSolution.getDoubleNext());
   }
}
