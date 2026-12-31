package kuro.neo.pathing.launch;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class JumpArcProbe$SweepPlan$Part<T> implements Comparator<T> {
   public kuro.neo.pathing.launch.JumpArcProbe.SweepPlan ref;
   public double value;
   public double valueAlt;

   public JumpArcProbe$SweepPlan$Part(JumpArcProbe.SweepPlan arg, double d, double e) {
      this.ref = arg;
      this.value = d;
      this.valueAlt = e;
   }

   @Override
   public final int compare(T object, T object2) {
      int num = ((Number)object).intValue();
      boolean flag = false;
      Comparable comparable = JumpArcProbe.SweepPlan.computeDoubleAlt(this.ref, this.value, this.valueAlt, num);
      num = ((Number)object2).intValue();
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, JumpArcProbe.SweepPlan.computeDoubleAlt(this.ref, this.value, this.valueAlt, num));
   }
}
