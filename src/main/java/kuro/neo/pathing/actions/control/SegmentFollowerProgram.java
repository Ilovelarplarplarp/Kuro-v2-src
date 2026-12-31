package kuro.neo.pathing.actions.control;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.Lambda;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.LaunchTrigger;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.MovementKeys;
import kuro.neo.pathing.launch.AirPlan;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class SegmentFollowerProgram implements ControlProgram {
   public final boolean flag;
   public final int count;
   @Nullable
   public final LaunchTrigger ref;
   @NotNull
   public final Turning refAlt;
   public final boolean flagAlt;
   public final int countAlt;
   @Nullable
   public final AirPlan refNext;
   public final boolean flagNext;
   @Nullable
   public HorizontalPoint2 refMain;
   public int countNext;
   public boolean flagMain;
   @NotNull
   public final PursuitTracker refSub;
   @NotNull
   public final HorizontalPoint2 refExtra;

   public SegmentFollowerProgram(
      @NotNull List<HorizontalPoint2> list,
      boolean bl,
      int i,
      @Nullable LaunchTrigger arg,
      @NotNull Turning arg2,
      boolean bl2,
      int j,
      @Nullable AirPlan arg3,
      boolean bl3,
      @Nullable HorizontalPoint2 arg4
   ) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.flag = bl;
      this.count = i;
      this.ref = arg;
      this.refAlt = arg2;
      this.flagAlt = bl2;
      this.countAlt = j;
      this.refNext = arg3;
      this.flagNext = bl3;
      this.refMain = arg4;
      this.refSub = new PursuitTracker(list);
      this.refExtra = (HorizontalPoint2)CollectionsKt.first(list);
   }

   public SegmentFollowerProgram(
      List list,
      boolean bl,
      int i,
      LaunchTrigger arg,
      Turning arg2,
      boolean bl2,
      int j,
      AirPlan arg3,
      boolean bl3,
      HorizontalPoint2 arg4,
      int k,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(list, bl, i, arg, arg2, ((k & 32) != 0 ? false : bl2), ((k & 64) != 0 ? Integer.MAX_VALUE : j), ((k & 128) != 0 ? null : arg3), ((k & 256) != 0 ? false : bl3), ((k & 512) != 0 ? null : arg4));
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.refSub.apply(arg);
      boolean flag2 = this.ref != null ? this.ref.matches(arg) : false;
      SegmentFollowerProgram segmentFollowerProgram = this;
      HorizontalPoint2 horizontalPoint2;
      if (this.refMain != null) {
         HorizontalPoint2 horizontalPoint22 = this.refMain;
         HorizontalPoint2 horizontalPoint23 = horizontalPoint22;
         SegmentFollowerProgram segmentFollowerProgram2 = this;
         boolean flag3 = false;
         boolean flag4 = HorizontalPoint3.computeDouble(this.refExtra, horizontalPoint23, arg.getVec3d().x, arg.getVec3d().z)
            < HorizontalPoint3.computeDouble(this.refExtra, horizontalPoint23) - 0.45;
         segmentFollowerProgram = segmentFollowerProgram2;
         horizontalPoint2 = flag4 ? horizontalPoint22 : null;
      } else {
         horizontalPoint2 = null;
      }

      segmentFollowerProgram.refMain = horizontalPoint2;
      int num = Math.min(CollectionsKt.getLastIndex(this.refSub.getList()), this.refSub.getInt() + this.count);
      double dVal = this.computeDouble(num);
      double dVal2 = this.computeDouble(num + 1);
      double dVal3 = Math.max(dVal, dVal2);
      int num2 = dVal2 > dVal ? num + 1 : num;
      HorizontalPoint2 horizontalPoint24 = this.refSub.compute(num2);
      double dVal4 = Math.hypot(horizontalPoint24.getDoubleExtra() - arg.getVec3d().x, horizontalPoint24.getDouble() - arg.getVec3d().z);
      double dVal5 = Math.hypot(arg.getVec3dNext().x, arg.getVec3dNext().z);
      double dVal6 = this.computeDouble(dVal4, dVal3, dVal5);
      boolean flag5 = dVal3 > 25.0 && dVal4 <= 1.2;
      HorizontalPoint2 horizontalPoint25;
      if (flag5) {
         horizontalPoint25 = horizontalPoint24;
      } else {
         horizontalPoint25 = this.refMain;
         if (this.refMain == null) {
            horizontalPoint25 = this.refSub.compute(num);
         }
      }

      HorizontalPoint2 horizontalPoint26 = horizontalPoint25;
      double dVal7 = this.computeDouble(horizontalPoint26, arg);
      double dVal8 = Rotation.REF.computeDouble(dVal7 - arg.getNext().getDoubleNext());
      if (!flag5 && this.refMain == null && dVal3 <= 25.0) {
         double dVal9 = Math.abs(dVal8);
         if (15.0 <= dVal9 ? dVal9 <= 45.0 : false) {
            dVal7 = this.computeDouble(this.refSub.compute(num + 1), arg);
            dVal8 = Rotation.REF.computeDouble(dVal7 - arg.getNext().getDoubleNext());
         }
      }

      this.apply(num, arg);
      Rotation rot = Math.abs(dVal8) < 1.0 ? arg.getNext() : Turning.compute(this.refAlt, arg, dVal7, 0.0, 4, null);
      boolean flag6 = flag2 || (this.ref != null ? this.ref.check() : false) && !arg.checkNext();
      boolean flag7 = flag2 || this.flagNext && flag6;
      if (flag6) {
         int num3 = this.countNext++;
      } else {
         this.countNext = 0;
      }

      boolean flag8 = flag6 && this.countNext > this.countAlt;
      MovementKeys movementKeys = this.refMain == null && flag6 && !arg.checkNext()
         ? (this.refNext != null ? this.refNext.compute(arg, rot.getDoubleNext(), this.countNext) : null)
         : null;
      double dVal10 = this.flagAlt ? this.computeDouble(dVal8) : 1.0;
      double dVal11 = Math.min(dVal10, dVal6);
      boolean flag9 = this.flag && dVal11 > 0.99;
      double dVal12 = movementKeys != null ? movementKeys.getDoubleMain() : (flag8 ? 0.0 : dVal11);
      double dVal13 = movementKeys != null ? movementKeys.getDouble() : 0.0;
      return new MovementSimulationInput(dVal12, dVal13, flag7, false, flag9, false, rot, null, null, 424, null);
   }

   public final double computeDouble(double d) {
      double dVal = Math.abs(d);
      if (dVal > 90.0) {
         return 0.0;
      } else {
         return dVal <= 15.0 ? 1.0 : RangesKt.coerceIn(Math.cos(Math.toRadians(Math.min(dVal, 90.0))), 0.35, 1.0);
      }
   }

   public final double computeDouble(int i) {
      List list2 = this.refSub.getList();
      if (i > 0 && i < CollectionsKt.getLastIndex(list2)) {
         double dVal = ((HorizontalPoint2)list2.get(i)).getDoubleExtra() - ((HorizontalPoint2)list2.get(i - 1)).getDoubleExtra();
         double dVal2 = ((HorizontalPoint2)list2.get(i)).getDouble() - ((HorizontalPoint2)list2.get(i - 1)).getDouble();
         double dVal3 = ((HorizontalPoint2)list2.get(i + 1)).getDoubleExtra() - ((HorizontalPoint2)list2.get(i)).getDoubleExtra();
         double dVal4 = ((HorizontalPoint2)list2.get(i + 1)).getDouble() - ((HorizontalPoint2)list2.get(i)).getDouble();
         if ((dVal != 0.0 || dVal2 != 0.0) && (dVal3 != 0.0 || dVal4 != 0.0)) {
            double dVal5 = Math.toDegrees(Math.atan2(dVal, dVal2));
            double dVal6 = Math.toDegrees(Math.atan2(dVal3, dVal4));
            return Math.abs(Rotation.REF.computeDouble(dVal6 - dVal5));
         } else {
            return 0.0;
         }
      } else {
         return 0.0;
      }
   }

   public final double computeDouble(double d, double e, double f) {
      if (e <= 8.0) {
         return 1.0;
      } else if (d <= 0.15) {
         return 0.0;
      } else {
         double dVal = Math.toRadians(this.refAlt.getDouble());
         if (Math.abs(dVal) <= Double.MAX_VALUE && !(dVal <= 0.0)) {
            double dVal2 = dVal * d / Math.toRadians(Math.min(e, 90.0)) * 0.8;
            return f <= dVal2 ? 1.0 : RangesKt.coerceIn(dVal2 / f, 0.15, 1.0);
         } else {
            return 1.0;
         }
      }
   }

   public final void apply(int i, MovementSimulationState arg) {
      if (!this.flagMain) {
         double dVal = this.computeDouble(i);
         if (!(dVal < 8.0)) {
            HorizontalPoint2 horizontalPoint2 = this.refSub.compute(i);
            HorizontalPoint2 horizontalPoint22 = this.refSub.compute(i - 1);
            double dVal2 = Math.hypot(horizontalPoint2.getDoubleExtra() - horizontalPoint22.getDoubleExtra(), horizontalPoint2.getDouble() - horizontalPoint22.getDouble());
            if (!(dVal2 <= 1.0E-6)) {
               if (!(Math.hypot(horizontalPoint2.getDoubleExtra() - arg.getVec3d().x, horizontalPoint2.getDouble() - arg.getVec3d().z) > 1.5)) {
                  if (!(arg.getVec3dNext().horizontalLength() <= 0.012)) {
                     double dVal3 = Math.abs(
                           (horizontalPoint2.getDoubleExtra() - horizontalPoint22.getDoubleExtra()) * (horizontalPoint22.getDouble() - arg.getVec3d().z)
                              - (horizontalPoint2.getDouble() - horizontalPoint22.getDouble()) * (horizontalPoint22.getDoubleExtra() - arg.getVec3d().x)
                        )
                        / dVal2;
                     if (!(dVal3 <= 0.35)) {
                        this.flagMain = true;
                        Logger logger = Lambda.REF.getLogger();
                        String str = "%.2f block wide at node %d (bend %.0f°)";
                        Object[] objArr = new Object[]{dVal3, i, dVal};
                        objArr = objArr;
                        String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
                        Intrinsics.checkNotNullExpressionValue(str2, "");
                        logger.warn("Pathing corner drift {}", str2);
                     }
                  }
               }
            }
         }
      }
   }

   public final double computeDouble(HorizontalPoint2 arg, MovementSimulationState arg2) {
      double dVal = arg2.checkNext() ? 0.546 : 0.91;
      double dVal2 = arg2.getVec3dNext().x;
      double dVal3 = arg2.getVec3dNext().z;
      double dVal4 = RangesKt.coerceAtLeast(Math.hypot(dVal2, dVal3), 0.05);
      double dVal5 = arg.getDoubleExtra() - arg2.getVec3d().x;
      double dVal6 = arg.getDouble() - arg2.getVec3d().z;
      double dVal7 = Math.hypot(dVal5, dVal6);
      if (dVal7 <= 1.0E-6) {
         return arg2.getNext().getDoubleNext();
      }

      double dVal8 = dVal5 / dVal7 * dVal4 - dVal * dVal2;
      double dVal9 = dVal6 / dVal7 * dVal4 - dVal * dVal3;
      if (Math.hypot(dVal8, dVal9) <= 1.0E-6) {
         return arg2.getNext().getDoubleNext();
      }

      HorizontalPoint2 horizontalPoint2 = new HorizontalPoint2(arg2.getVec3d().x + dVal8, arg2.getVec3d().y, arg2.getVec3d().z + dVal9);
      return HorizontalPoint.computeDouble(horizontalPoint2, arg2);
   }
}
