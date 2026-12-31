package kuro.neo.pathing.actions.families.jump;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kuro.neo.pathing.launch.LaunchSolution;

public final class JumpMovement$Part<T> implements Comparator<T> {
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
