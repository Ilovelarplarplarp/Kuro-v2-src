package kuro.neo.pathing.launch;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class LaunchSolution$Part2<T> implements Comparator<T> {
   public java.util.Comparator comparator;

   public LaunchSolution$Part2(Comparator comparator) {
      this.comparator = comparator;
   }

   @Override
   public final int compare(T object, T object2) {
      int num = this.comparator.compare(object, object2);
      int num2;
      if (num != 0) {
         num2 = num;
      } else {
         LaunchSolution launchSolution = (LaunchSolution)object;
         boolean flag = false;
         Comparable comparable = launchSolution.checkAlt();
         launchSolution = (LaunchSolution)object2;
         Comparable comparable2 = comparable;
         flag = false;
         num2 = ComparisonsKt.compareValues(comparable2, launchSolution.checkAlt());
      }

      return num2;
   }
}
