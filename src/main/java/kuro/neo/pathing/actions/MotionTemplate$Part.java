package kuro.neo.pathing.actions;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class MotionTemplate$Part<T> implements Comparator<T> {
   @Override
   public final int compare(T object, T object2) {
      double[] dValArr = (double[])object;
      boolean flag = false;
      Comparable comparable = dValArr[0];
      dValArr = (double[])object2;
      Comparable comparable2 = comparable;
      flag = false;
      return ComparisonsKt.compareValues(comparable2, dValArr[0]);
   }
}
