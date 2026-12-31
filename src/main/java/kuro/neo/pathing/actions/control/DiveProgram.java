package kuro.neo.pathing.actions.control;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.SimulationEnvironment;
import kuro.neo.pathing.physics.Turning;
import net.minecraft.util.math.Box;
import org.jetbrains.annotations.NotNull;

public final class DiveProgram implements ControlProgram {
   @NotNull
   public static final DiveProgram.Companion REF = new DiveProgram.Companion();
   public final boolean flag;
   public final boolean flagAlt;
   public boolean flagNext;
   @NotNull
   public final Turning ref;
   public final boolean flagMain;
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final double valueSub;
   public final double valueExtra;
   @NotNull
   public final List<HorizontalPoint2> list;
   @NotNull
   public final SimulationEnvironment refAlt;
   @Deprecated
   public static final double VALUE = 0.3;
   @Deprecated
   public static final double VALUEAlt = 0.15;
   @Deprecated
   public static final double VALUENext = 0.6;
   @Deprecated
   public static final double VALUEMain = 0.3;
   @Deprecated
   public static final double VALUESub = 75.0;
   @Deprecated
   public static final double VALUEExtra = 0.35;
   @Deprecated
   public static final double VALUECore = 0.4;
   @Deprecated
   public static final double VALUEAux = 0.4;
   @Deprecated
   public static final double VALUE_8 = 0.3;
   @Deprecated
   public static final double VALUE_9 = 0.75;
   @Deprecated
   public static final double VALUE_10 = 4.0;
   @Deprecated
   public static final double VALUE_11 = 1.5;
   @Deprecated
   public static final double VALUE_12 = 0.05;

   public DiveProgram(@NotNull TrajectoryDecision.Dive arg, @NotNull ProgramContext arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.flag = arg.checkCore();
      this.flagAlt = arg.checkSub();
      this.flagNext = arg.check() && !arg.checkCore();
      this.ref = arg2.getAlt().get();
      this.flagMain = (Boolean)CollectionsKt.first(arg2.getAlt().getList());
      this.value = arg.getNext().getIntExtra() + 0.5;
      this.valueAlt = arg.getNext().getIntSub() + 0.3;
      this.valueNext = arg.getNext().getInt() + 0.5;
      this.valueMain = (this.flag ? arg.getAlt().getIntExtra() : arg2.getNext().getMain().getIntExtra()) + 0.5;
      this.valueSub = arg.getAlt().getIntSub();
      this.valueExtra = (this.flag ? arg.getAlt().getInt() : arg2.getNext().getMain().getInt()) + 0.5;
      this.list = arg2.getList();
      this.refAlt = arg2.get();
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.flag) {
         if (arg.getIntNext() >= 300 || this.matches(arg)) {
            return this.compute(arg);
         }
      } else if (this.flagNext && arg.getIntNext() < 300) {
         return this.compute(arg);
      }

      this.flagNext = false;
      double dVal = this.value - arg.getVec3d().x;
      double dVal2 = this.valueNext - arg.getVec3d().z;
      double dVal3 = this.valueAlt - (arg.getVec3d().y + 0.3);
      boolean flag2 = Math.abs(dVal3) > 1.5;
      double dVal4 = !(Math.hypot(dVal, dVal2) > 0.3) && (!flag2 || !(Math.hypot(dVal, dVal2) > 0.05))
         ? (flag2 ? arg.getNext().getDoubleNext() : this.computeDouble(arg))
         : Math.toDegrees(Math.atan2(dVal2, dVal)) - 90.0;
      double dVal5 = RangesKt.coerceIn(-Math.toDegrees(Math.atan2(dVal3, Math.max(Math.hypot(dVal, dVal2), 0.35))), -75.0, 75.0);
      double dVal6 = 4.0 * arg.getVec3dNext().y;
      boolean flag3 = this.flagMain;
      boolean flag4 = arg.check_12() ? (!this.flagAlt || flag2) && dVal3 > Math.max(0.4, dVal6) : dVal3 > 0.4;
      boolean flag5 = (arg.check_12() ? dVal3 < Math.min(-0.4, dVal6) : this.flagMain && dVal3 <= 0.0 && !arg.checkNext()) && !this.matchesAlt(arg);
      Rotation rot = Turning.compute(this.ref, arg, new Rotation(dVal4, dVal5), 0.0, 4, null);
      return new MovementSimulationInput(1.0, 0.0, flag4, flag5, flag3, false, rot, null, null, 418, null);
   }

   public final boolean matchesAlt(MovementSimulationState arg) {
      Box box2 = arg.getBox();
      if (!this.refAlt.matchesExtra(this.computeBox(box2))) {
         SimulationEnvironment simulationEnvironment = this.refAlt;
         Box box3 = box2.offset(this.value - arg.getVec3d().x, 0.0, this.valueNext - arg.getVec3d().z);
         Intrinsics.checkNotNullExpressionValue(box3, "");
         if (simulationEnvironment.matchesExtra(this.computeBox(box3))) {
            return true;
         }
      }

      return false;
   }

   public final Box computeBox(Box box) {
      return new Box(box.minX + 1.0E-7, box.minY - 0.6F - 1.0E-7, box.minZ + 1.0E-7, box.maxX - 1.0E-7, box.minY, box.maxZ - 1.0E-7);
   }

   public final double computeDouble(MovementSimulationState arg) {
      Iterable items = this.list;
      boolean flag2 = false;
      Iterator iter = items.iterator();

      Object obj;
      while (true) {
         if (iter.hasNext()) {
            Object obj2 = iter.next();
            HorizontalPoint2 horizontalPoint2 = (HorizontalPoint2)obj2;
            boolean flag3 = false;
            if (!(Math.hypot(horizontalPoint2.getDoubleExtra() - arg.getVec3d().x, horizontalPoint2.getDouble() - arg.getVec3d().z) > 0.75)) {
               continue;
            }

            obj = (HorizontalPoint2)obj2;
            break;
         }

         obj = null;
         break;
      }

      obj = obj;
      if (obj == null) {
         return arg.getNext().getDoubleNext();
      }

      HorizontalPoint2 horizontalPoint22 = (HorizontalPoint2)obj;
      return HorizontalPoint.computeDouble(horizontalPoint22, arg);
   }

   public final boolean matches(MovementSimulationState arg) {
      return Math.hypot(this.valueMain - arg.getVec3d().x, this.valueExtra - arg.getVec3d().z) <= 0.6 && arg.getVec3d().y >= this.valueSub - 0.6;
   }

   public final MovementSimulationInput compute(MovementSimulationState arg) {
      double dVal = this.valueMain - arg.getVec3d().x;
      double dVal2 = this.valueExtra - arg.getVec3d().z;
      if (Math.hypot(dVal, dVal2) <= 0.15) {
         return new MovementSimulationInput(
            0.0, 0.0, true, false, false, false, Turning.compute(this.ref, arg, arg.getNext(), 0.0, 4, null), null, null, 443, null
         );
      }

      double dVal3 = Math.toDegrees(Math.atan2(dVal2, dVal)) - 90.0;
      return new MovementSimulationInput(0.3, 0.0, true, false, false, false, Turning.compute(this.ref, arg, dVal3, 0.0, 4, null), null, null, 442, null);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
