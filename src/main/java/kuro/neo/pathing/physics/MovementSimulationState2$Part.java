package kuro.neo.pathing.physics;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kuro.neo.pathing.core.Stance;

public final class MovementSimulationState2$Part<T> implements Comparator<T> {
   public double fk;
   public double fl;

   public MovementSimulationState2$Part(double d, double e) {
      this.fk = d;
      this.fl = e;
   }

   @Override
   public final int compare(T object, T object2) {
      Stance stance = (Stance)object;
      boolean flag = false;
      Comparable comparable = Math.hypot(stance.getIntExtra() + 0.5 - this.fk, stance.getInt() + 0.5 - this.fl);
      stance = (Stance)object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, Math.hypot(stance.getIntExtra() + 0.5 - this.fk, stance.getInt() + 0.5 - this.fl));
   }
}
