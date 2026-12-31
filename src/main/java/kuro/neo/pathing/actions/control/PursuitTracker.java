package kuro.neo.pathing.actions.control;

import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;

public final class PursuitTracker {
   @NotNull
   public static final PursuitTracker.Companion REF = new PursuitTracker.Companion();
   @NotNull
   public final List<HorizontalPoint2> list;
   public int count;
   public static final int COUNT = 1;

   public PursuitTracker(@NotNull List<HorizontalPoint2> list) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      this.list = list;
   }

   @NotNull
   public final List<HorizontalPoint2> getList() {
      return this.list;
   }

   public final int getInt() {
      return this.count;
   }

   public final void apply(@NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      int num = Math.min(CollectionsKt.getLastIndex(this.list), this.count + 2);
      if (num > this.count) {
         Pair pair = this.computePair(arg);
         double dVal = ((Number)pair.component1()).doubleValue();
         double dVal2 = ((Number)pair.component2()).doubleValue();
         int num2 = this.count;
         double dVal3 = this.computeDouble(this.list.get(this.count), arg);
         int num3 = this.count + 1;
         if (num3 <= num) {
            while (true) {
               if (this.matches(num3, arg, dVal, dVal2)) {
                  double dVal4 = this.computeDouble(this.list.get(num3), arg);
                  if (dVal4 < dVal3 - 0.0625) {
                     dVal3 = dVal4;
                     num2 = num3;
                  }
               }

               if (num3 == num) {
                  break;
               }

               num3++;
            }
         }

         this.count = num2;
      }
   }

   @NotNull
   public final HorizontalPoint2 computeAlt(int i) {
      return this.compute(this.count + i);
   }

   @NotNull
   public final HorizontalPoint2 compute(int i) {
      return this.list.get(RangesKt.coerceIn(i, 0, CollectionsKt.getLastIndex(this.list)));
   }

   public final boolean matches(int i, MovementSimulationState arg, double d, double e) {
      HorizontalPoint2 horizontalPoint2 = this.list.get(i);
      double dVal = horizontalPoint2.getDoubleExtra() - arg.getVec3d().x;
      double dVal2 = horizontalPoint2.getDouble() - arg.getVec3d().z;
      double dVal3 = dVal * dVal + dVal2 * dVal2;
      if (dVal3 <= 0.12249999999999998) {
         return true;
      }

      boolean flag = dVal * d + dVal2 * e < 0.0;
      return flag && dVal3 <= 1.0;
   }

   public final Pair<Double, Double> computePair(MovementSimulationState arg) {
      double dVal = arg.getVec3dNext().horizontalLength();
      if (dVal > 0.012) {
         return TuplesKt.to(arg.getVec3dNext().x / dVal, arg.getVec3dNext().z / dVal);
      }

      double dVal2 = Math.toRadians(arg.getNext().getDoubleNext());
      return TuplesKt.to(-Math.sin(dVal2), Math.cos(dVal2));
   }

   public final double computeDouble(HorizontalPoint2 arg, MovementSimulationState arg2) {
      double dVal = arg.getDoubleExtra() - arg2.getVec3d().x;
      double dVal2 = arg.getDouble() - arg2.getVec3d().z;
      return dVal * dVal + dVal2 * dVal2;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
