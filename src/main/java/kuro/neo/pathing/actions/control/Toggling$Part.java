package kuro.neo.pathing.actions.control;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kuro.neo.pathing.world.edit.ToggleTarget;

public final class Toggling$Part<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      ToggleTarget toggleTarget = (ToggleTarget)object;
      boolean flag = false;
      Comparable comparable = toggleTarget.getIntNext();
      toggleTarget = (ToggleTarget)object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, toggleTarget.getIntNext());
   }
}
