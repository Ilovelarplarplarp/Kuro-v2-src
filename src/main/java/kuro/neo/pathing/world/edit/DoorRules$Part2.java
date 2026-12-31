package kuro.neo.pathing.world.edit;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;

public final class DoorRules$Part2<T> implements Comparator<T> {
   public kuro.neo.lambda.interaction.managers.rotating.Rotation ui;

   public DoorRules$Part2(Rotation arg) {
      this.ui = arg;
   }

   @Override
   public final int compare(T object, T object2) {
      Pair pair = (Pair)object;
      boolean flag = false;
      Rotation rot = (Rotation)pair.component2();
      double dVal = Rotation.REF.computeDouble(rot.getDoubleNext() - this.ui.getDoubleNext());
      boolean flag2 = false;
      double dVal2 = dVal * dVal;
      dVal = rot.getDouble() - this.ui.getDouble();
      double dVal3 = dVal2;
      flag2 = false;
      double dVal4 = dVal * dVal;
      Comparable comparable = dVal3 + dVal4;
      pair = (Pair)object2;
      Comparable comparable2 = comparable;
      flag = false;
      rot = (Rotation)pair.component2();
      dVal = Rotation.REF.computeDouble(rot.getDoubleNext() - this.ui.getDoubleNext());
      flag2 = false;
      dVal2 = dVal * dVal;
      dVal = rot.getDouble() - this.ui.getDouble();
      dVal3 = dVal2;
      flag2 = false;
      dVal4 = dVal * dVal;
      return ComparisonsKt.compareValues(comparable2, dVal3 + dVal4);
   }
}
