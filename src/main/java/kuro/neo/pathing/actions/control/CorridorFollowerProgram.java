package kuro.neo.pathing.actions.control;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;

public final class CorridorFollowerProgram implements ControlProgram {
   @NotNull
   public static final CorridorFollowerProgram.Companion REF = new CorridorFollowerProgram.Companion();
   @NotNull
   public final TerminalApproach ref;
   @NotNull
   public final MotionConstraints refAlt;
   @NotNull
   public final Turning refNext;
   @NotNull
   public PursuitTracker refMain;
   @NotNull
   public final List<HorizontalPoint2> list;
   @NotNull
   public List<Integer> listAlt;
   @NotNull
   public double[] valueArray;
   public boolean flag;
   public boolean flagAlt;
   public boolean flagNext;
   public int count;
   public boolean flagMain;
   @Deprecated
   public static final double VALUE = 45.0;
   @Deprecated
   public static final double VALUEAlt = 0.08;

   public CorridorFollowerProgram(@NotNull List<Stance> list, @NotNull TerminalApproach arg, @NotNull MotionConstraints arg2) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = this.refAlt.get();
      Iterable items = list;
      CorridorFollowerProgram corridorFollowerProgram = this;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         Stance stance = (Stance)obj;
         ArrayList list3 = list2;
         boolean flag4 = false;
         list3.add(HorizontalPoint3.compute(stance));
      }

      List list4 = list2;
      corridorFollowerProgram.refMain = new PursuitTracker(list4);
      this.list = this.refMain.getList();
      CorridorFollowerProgram corridorFollowerProgram2 = this;
      List list5;
      if (this.ref.getDouble() == null) {
         list5 = CollectionsKt.emptyList();
      } else {
         items = CollectionsKt.zipWithNext(list);
         corridorFollowerProgram = this;
         flag2 = false;
         items2 = items;
         list2 = new ArrayList();
         flag3 = false;
         Iterable items3 = items2;
         boolean flag5 = false;
         int num = 0;

         for (Object obj2 : items3) {
            int num2 = num++;
            if (num2 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            Object obj3 = obj2;
            int num3 = num2;
            boolean flag6 = false;
            Pair pair = (Pair)obj3;
            int num4 = num3;
            boolean flag7 = false;
            Stance stance2 = (Stance)pair.component1();
            Stance stance3 = (Stance)pair.component2();
            Integer numObj = num4;
            int num5 = numObj.intValue();
            boolean flag8 = false;
            Integer numObj2 = stance3.getIntSub() > stance2.getIntSub() ? numObj : null;
            if (numObj2 != null) {
               Integer numObj3 = numObj2;
               boolean flag9 = false;
               list2.add(numObj3);
            }
         }

         list5 = list2;
         corridorFollowerProgram2 = corridorFollowerProgram;
      }

      corridorFollowerProgram2.listAlt = list5;
      double[] dValArr = new double[this.list.size()];
      double[] dValArr2 = dValArr;
      corridorFollowerProgram = this;
      boolean flag10 = false;

      for (int num6 = CollectionsKt.getLastIndex(this.list) - 1; -1 < num6; num6--) {
         dValArr2[num6] = dValArr2[num6 + 1] + HorizontalPoint3.computeDouble(this.list.get(num6), this.list.get(num6 + 1));
      }

      corridorFollowerProgram.valueArray = dValArr;
   }

   @NotNull
   @Override
   public MovementSimulationInput input(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.refMain.apply(arg);
      boolean flag2 = this.matches(arg);
      boolean flag3 = this.count < this.listAlt.size();
      if (this.flagAlt) {
         return this.compute(arg, flag2);
      }

      if (!this.flag) {
         double dVal = arg.getVec3dNext().horizontalLength() * HorizontalPoint.getDouble() + 0.08;
         if (!flag3 && this.computeDouble(arg) <= Math.max(this.ref.getDoubleAlt(), dVal)) {
            this.flag = true;
            return this.computeAlt(arg, flag2);
         } else {
            boolean flag4 = this.ref.checkAlt();
            Rotation rot = HorizontalPoint.compute(this.refMain.computeAlt(1), arg, this.refNext);
            return new MovementSimulationInput(1.0, 0.0, flag2, false, flag4, false, rot, null, null, 426, null);
         }
      } else {
         boolean flag5 = arg.checkNext()
            && arg.getVec3dNext().horizontalLength() <= 0.012
            && Math.hypot(
                  ((HorizontalPoint2)CollectionsKt.last(this.list)).getDoubleExtra() - arg.getVec3d().x,
                  ((HorizontalPoint2)CollectionsKt.last(this.list)).getDouble() - arg.getVec3d().z
               )
               > this.refAlt.getDoubleCore();
         if (flag5) {
            this.flag = false;
            this.flagAlt = true;
            return this.compute(arg, flag2);
         } else {
            return this.computeAlt(arg, flag2);
         }
      }
   }

   public final MovementSimulationInput computeAlt(MovementSimulationState arg, boolean bl) {
      Rotation rot = Turning.compute(this.refNext, arg, arg.getNext(), 0.0, 4, null);
      return new MovementSimulationInput(0.0, 0.0, bl, false, false, false, rot, null, null, 443, null);
   }

   public final MovementSimulationInput compute(MovementSimulationState arg, boolean bl) {
      HorizontalPoint2 horizontalPoint2 = (HorizontalPoint2)CollectionsKt.last(this.list);
      double dVal = horizontalPoint2.getDoubleExtra() - arg.getVec3d().x;
      double dVal2 = horizontalPoint2.getDouble() - arg.getVec3d().z;
      double dVal3 = Math.hypot(dVal, dVal2);
      double dVal4 = dVal3 <= 1.0E-9 ? 0.0 : (arg.getVec3dNext().x * dVal + arg.getVec3dNext().z * dVal2) / dVal3;
      double dVal5 = dVal4 * HorizontalPoint.getDouble();
      if (!this.flagNext && !(dVal3 <= this.refAlt.getDoubleCore()) && !(dVal5 >= dVal3)) {
         double dVal6 = HorizontalPoint.computeDouble(horizontalPoint2, arg);
         double dVal7 = Rotation.REF.computeDouble(dVal6 - arg.getNext().getDoubleNext());
         double dVal8 = Math.abs(dVal7) > 45.0 ? 0.0 : 1.0;
         Rotation rot = Turning.compute(this.refNext, arg, dVal6, 0.0, 4, null);
         return new MovementSimulationInput(dVal8, 0.0, bl, false, false, false, rot, null, null, 426, null);
      } else {
         this.flagNext = true;
         return this.computeAlt(arg, bl);
      }
   }

   public final double computeDouble(MovementSimulationState arg) {
      int num = Math.min(CollectionsKt.getLastIndex(this.list), this.refMain.getInt() + 1);
      double dVal = Math.hypot(this.list.get(num).getDoubleExtra() - arg.getVec3d().x, this.list.get(num).getDouble() - arg.getVec3d().z);
      return dVal + this.valueArray[num];
   }

   public final boolean matches(MovementSimulationState arg) {
      Double dObj = this.ref.getDouble();
      if (dObj != null) {
         double dVal = dObj;
         if (this.count >= this.listAlt.size()) {
            return false;
         }

         if (!arg.checkNext()) {
            this.flagMain = true;
            return false;
         }

         if (this.flagMain) {
            int num = this.count++;
            this.flagMain = false;
            if (this.count >= this.listAlt.size()) {
               return false;
            }
         }

         HorizontalPoint2 horizontalPoint2 = this.list.get(this.listAlt.get(this.count).intValue());
         return Math.hypot(horizontalPoint2.getDoubleExtra() - arg.getVec3d().x, horizontalPoint2.getDouble() - arg.getVec3d().z) <= dVal;
      } else {
         return false;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
