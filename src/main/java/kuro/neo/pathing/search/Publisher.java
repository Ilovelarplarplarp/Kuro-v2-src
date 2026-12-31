package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.ranges.RangesKt;
import kuro.core.CoreComponent9;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.coarse.SpeedClass;
import kuro.neo.pathing.coarse.ValueField;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulationState2;
import kuro.neo.pathing.rollout.FrameEdit;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Publisher {
   @NotNull
   public static final Publisher.Companion dX = new Publisher.Companion();
   @NotNull
   public final SearchConfig dY;
   @NotNull
   public final ValueField dZ;
   @NotNull
   public final Frontier ea;
   @NotNull
   public final SearchClock eb;
   @NotNull
   public final Publications ec;
   @Nullable
   public final Function2<MotionPlanResult.Success, Boolean, Unit> ed;
   @NotNull
   public final ExpansionBudget ee;
   @NotNull
   public final Incumbent ef;
   @NotNull
   public final Finisher eg;
   @NotNull
   public final Certifier eh;
   @NotNull
   public final SearchProbe ei;
   public final boolean ej;
   public int ek;
   public int el;
   @NotNull
   public final int[] em;
   public int en;
   public int eo;
   public boolean ep;
   @Nullable
   public Publisher.CommitInputs eq;
   @Nullable
   public ValueAnchor3 er;
   @Nullable
   public Solution es;
   @Deprecated
   public static final double et = 1.0;
   @Deprecated
   public static final int eu = 2000;
   @Deprecated
   public static final int ev = 4000;
   @Deprecated
   public static final double ew = 30.0;
   @Deprecated
   public static final double ex = 30.0;
   @Deprecated
   public static final int ey = 3;
   @Deprecated
   public static final int ez = 10;

   public Publisher(
      @NotNull SearchConfig arg,
      @NotNull ValueField arg2,
      @NotNull Frontier arg3,
      @NotNull SearchClock arg4,
      @NotNull Publications arg5,
      @Nullable Function2<? super MotionPlanResult.Success, ? super Boolean, Unit> function2,
      @NotNull ExpansionBudget arg6,
      @NotNull Incumbent arg7,
      @NotNull Finisher arg8,
      @NotNull Certifier arg9,
      @NotNull SearchProbe arg10,
      boolean bl
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      Intrinsics.checkNotNullParameter(arg6, "");
      Intrinsics.checkNotNullParameter(arg7, "");
      Intrinsics.checkNotNullParameter(arg8, "");
      Intrinsics.checkNotNullParameter(arg9, "");
      Intrinsics.checkNotNullParameter(arg10, "");
      this.dY = arg;
      this.dZ = arg2;
      this.ea = arg3;
      this.eb = arg4;
      this.ec = arg5;
      this.ed = (Function2)function2;
      this.ee = arg6;
      this.ef = arg7;
      this.eg = arg8;
      this.eh = arg9;
      this.ei = arg10;
      this.ej = bl;
      this.em = new int[Publisher.Refusal.getEnumEntries().size()];
      this.eo = Integer.MAX_VALUE;
   }

   public final boolean check() {
      return this.ed != null;
   }

   public final int getInt() {
      return this.ek;
   }

   public final int getIntAlt() {
      return this.el;
   }

   @NotNull
   public final Map<String, Integer> getMap() {
      Iterable items = (Iterable)Publisher.Refusal.getEnumEntries();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         Publisher.Refusal refusal = (Publisher.Refusal)obj;
         boolean flag3 = false;
         if (this.em[refusal.ordinal()] > 0) {
            list2.add(obj);
         }
      }

      items = list2;
      flag = false;
      int num = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(items, 10)), 16);
      Iterable items3 = items;
      Map map = new LinkedHashMap(num);
      boolean flag4 = false;

      for (Object obj2 : items3) {
         Map map2 = map;
         Publisher.Refusal refusal2 = (Publisher.Refusal)obj2;
         boolean flag5 = false;
         Pair pair = TuplesKt.to(refusal2.getText(), this.em[refusal2.ordinal()]);
         map2.put(pair.getFirst(), pair.getSecond());
      }

      return map;
   }

   public final void update() {
      this.eq = null;
   }

   public final void updateAlt() {
      this.ep = true;
      this.eq = null;
   }

   public final void applyAlt(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.ed != null) {
         double dVal = this.dZ.computeDouble(arg.getMain());
         if (Math.abs(dVal) <= Double.MAX_VALUE && !(dVal <= CoreComponent9.getDouble())) {
            Integer numObj = this.ec.getInteger();
            ValueAnchor3 valueAnchor3 = this.ec.getAlt();
            if (arg.getInt() > this.computeInt(numObj != null ? numObj : -1) && !this.matches(arg, numObj != null ? numObj : -1)) {
               this.apply(Publisher.Refusal.eG);
            } else if (!(Math.abs(this.dZ.computeDouble(arg.getMain(), SpeedClass.REFAlt)) <= Double.MAX_VALUE)) {
               this.apply(Publisher.Refusal.eH);
            } else {
               boolean flag;
               label113: {
                  Solution solution = this.ef.getAlt();
                  if (solution != null) {
                     ValueAnchor3 valueAnchor32 = solution.getAlt();
                     if (valueAnchor32 != null) {
                        flag = !valueAnchor32.matches(arg);
                        break label113;
                     }
                  }

                  flag = false;
               }

               if (flag) {
                  this.apply(Publisher.Refusal.eI);
               } else {
                  if (valueAnchor3 == null) {
                     if (arg.getInt() < this.dY.getIntMain()) {
                        TrajectoryDecision trajectoryDecision = arg.getNext();
                        if ((trajectoryDecision instanceof TrajectoryDecision.Fall ? (TrajectoryDecision.Fall)trajectoryDecision : null) != null
                           ? !(trajectoryDecision instanceof TrajectoryDecision.Fall ? (TrajectoryDecision.Fall)trajectoryDecision : null).check()
                           : true) {
                           return;
                        }
                     }

                     if (!this.checkAlt()) {
                        this.apply(arg);
                        return;
                     }

                     if (dVal <= 30.0) {
                        return;
                     }
                  } else {
                     if (!this.ec.check()) {
                        this.apply(Publisher.Refusal.eJ);
                        return;
                     }

                     if (arg.getInt() < valueAnchor3.getInt() + this.dY.getIntMain()) {
                        this.apply(Publisher.Refusal.eK);
                        return;
                     }

                     if (this.ef.getAlt() == null && ValueAnchor2.computeDouble(this.dZ, valueAnchor3) - ValueAnchor2.computeDouble(this.dZ, arg) < 1.0) {
                        this.apply(Publisher.Refusal.eQ);
                        return;
                     }

                     if (this.ee.getIntAlt() - this.en < this.dY.getIntSub()) {
                        this.apply(Publisher.Refusal.eL);
                        return;
                     }

                     if (numObj == null) {
                        return;
                     }

                     int num = numObj;
                     if (valueAnchor3.getInt() - num > this.dY.getIntAux()) {
                        return;
                     }

                     if (!this.matches(valueAnchor3, arg, num)) {
                        this.apply(Publisher.Refusal.eM);
                        return;
                     }
                  }

                  Publisher.Refusal refusal = this.compute(arg);
                  if (refusal != null) {
                     Publisher.Refusal refusal2 = refusal;
                     boolean flag2 = false;
                     this.apply(refusal2);
                  }
               }
            }
         }
      }
   }

   public final void applyNext(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.ed != null && this.ec.getAlt() == null && arg.getAlt().checkExtra() && !arg.getAlt().checkNext()) {
         Solution solution = this.eg.compute(arg);
         if (solution == null) {
            this.apply(Publisher.Refusal.eN);
         } else {
            Solution solution2 = solution;
            MotionPlanResult motionPlanResult = this.eh.compute(solution2);
            MotionPlanResult.Success success = motionPlanResult instanceof MotionPlanResult.Success ? (MotionPlanResult.Success)motionPlanResult : null;
            if ((motionPlanResult instanceof MotionPlanResult.Success ? (MotionPlanResult.Success)motionPlanResult : null) == null) {
               this.apply(Publisher.Refusal.eP);
            } else {
               MotionPlanResult.Success success2 = success;
               this.apply(arg, this.compute(arg, success2, arg.getIntEx()), success2, false);
            }
         }
      }
   }

   public final void apply(@NotNull Solution arg, boolean bl) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.ej && this.ed != null && this.ec.getAlt() == null && this.es != arg && this.checkAlt()) {
         this.es = arg;

         for (ValueAnchor3 valueAnchor3 : arg.getAlt().computeList(this.ea.getAlt())) {
            if (valueAnchor3.getInt() >= this.dY.getIntMain()) {
               if (this.dZ.computeDouble(valueAnchor3.getMain()) <= 30.0) {
                  break;
               }

               if (this.compute(valueAnchor3) == null) {
                  return;
               }
            }
         }

         if (bl && this.ef.matchesAlt(arg)) {
            this.matches(arg);
         }
      }
   }

   public final void updateNext() {
      if (this.er != null) {
         ValueAnchor3 valueAnchor3 = this.er;
         if (this.checkAlt()) {
            this.er = null;
            this.applyAlt(valueAnchor3);
         }
      }
   }

   public final boolean checkAlt() {
      return this.eb.getLongAlt() >= this.dY.getLong() && this.ee.getIntAlt() >= this.dY.getIntSub();
   }

   public final void apply(ValueAnchor3 arg) {
      TrajectoryDecision trajectoryDecision = arg.getNext();
      String str = trajectoryDecision != null ? trajectoryDecision.getTextAlt() : null;
      String str2 = MovementId.REF.getTextSub();
      if (str == null ? false : MovementId.matches(str, str2)) {
         ValueAnchor3 valueAnchor3 = this.er;
         if (valueAnchor3 == null || computeDouble(this, arg, 0.0, 2, null) < computeDouble(this, valueAnchor3, 0.0, 2, null)) {
            this.er = arg;
         }
      }
   }

   public final boolean matches(boolean bl, @Nullable ValueAnchor3 arg) {
      if (this.ed == null) {
         return false;
      }

      ValueAnchor3 valueAnchor3 = this.ec.getAlt();
      if (!bl && this.ee.getIntAlt() - this.en < this.dY.getIntSub()) {
         return false;
      }

      if (!this.ec.check()) {
         return false;
      }

      Integer numObj = this.ec.getInteger();
      int num = numObj != null ? numObj : -1;
      ValueAnchor3 valueAnchor32 = this.ea.getAlt();
      int num2 = Math.max(valueAnchor32 != null ? valueAnchor32.getInt() : 0, num);
      ValueAnchor3 valueAnchor33;
      if (arg != null) {
         ValueAnchor3 valueAnchor34 = arg;
         ValueAnchor3 valueAnchor35 = valueAnchor34;
         boolean flag = false;
         valueAnchor33 = valueAnchor35.getInt() > num2 ? valueAnchor34 : null;
      } else {
         valueAnchor33 = null;
      }

      ValueAnchor3 valueAnchor36 = valueAnchor33;
      ValueAnchor3 valueAnchor37 = valueAnchor36;
      if (valueAnchor36 == null) {
         Frontier.OpenEntry openEntry;
         if (!this.ea.checkSub()) {
            openEntry = this.ea.compute(num2);
         } else {
            Iterable items = this.ea.getList();
            boolean flag2 = false;
            Iterator iter = items.iterator();
            Object obj;
            if (!iter.hasNext()) {
               obj = null;
            } else {
               Object obj2 = iter.next();
               if (!iter.hasNext()) {
                  obj = obj2;
               } else {
                  Frontier.OpenEntry openEntry2 = (Frontier.OpenEntry)obj2;
                  boolean flag3 = false;
                  double dVal = openEntry2.getDouble();

                  do {
                     Object obj3 = iter.next();
                     Frontier.OpenEntry openEntry3 = (Frontier.OpenEntry)obj3;
                     boolean flag4 = false;
                     double dVal2 = openEntry3.getDouble();
                     if (Double.compare(dVal, dVal2) > 0) {
                        obj2 = obj3;
                        dVal = dVal2;
                     }
                  } while (iter.hasNext());

                  obj = obj2;
               }
            }

            openEntry = (Frontier.OpenEntry)obj;
         }

         valueAnchor37 = openEntry != null ? openEntry.get() : null;
         if (valueAnchor37 == null) {
            return false;
         }
      }

      ValueAnchor3 valueAnchor38 = valueAnchor37;
      Publisher.CommitInputs commitInputs = new Publisher.CommitInputs(valueAnchor3, this.ea.getAlt(), this.ec.getLong(), valueAnchor36, valueAnchor38);
      if (Intrinsics.areEqual(commitInputs, this.eq)) {
         return false;
      }

      int num3 = this.ek++;
      if (valueAnchor3 != null && ValueAnchor2.computeDouble(this.dZ, valueAnchor3) - ValueAnchor2.computeDouble(this.dZ, valueAnchor38) < 1.0) {
         return this.matches(commitInputs, Publisher.Refusal.eQ);
      }

      num3 = this.computeInt(num);
      List list2 = valueAnchor38.computeList(this.ea.getAlt());
      boolean flag5 = false;
      List list3 = list2;
      ArrayList list4 = new ArrayList();
      boolean flag6 = false;

      for (Object obj4 : list3) {
         ValueAnchor3 valueAnchor39 = (ValueAnchor3)obj4;
         boolean flag7 = false;
         if (valueAnchor39.getInt() > num2) {
            list4.add(obj4);
         }
      }

      list2 = list4;
      flag5 = false;
      list3 = new ArrayList();
      list4 = new ArrayList();

      for (Object obj5 : list2) {
         ValueAnchor3 valueAnchor310 = (ValueAnchor3)obj5;
         boolean flag8 = false;
         if (valueAnchor310.getInt() <= num3) {
            list3.add(obj5);
         } else {
            list4.add(obj5);
         }
      }

      Pair pair = new Pair(list3, list4);
      list2 = (List)pair.component1();
      List list5 = (List)pair.component2();

      for (ValueAnchor3 valueAnchor311 : (Iterable<ValueAnchor3>)CollectionsKt.plus(CollectionsKt.asReversed(list2), list5)) {
         if (valueAnchor3 != null || !(this.dZ.computeDouble(valueAnchor311.getMain()) <= CoreComponent9.getDouble())) {
            if (valueAnchor3 != null && !this.matches(valueAnchor3, valueAnchor311, num)) {
               this.apply(Publisher.Refusal.eM);
            } else if (this.compute(valueAnchor311) == null) {
               return true;
            }
         }
      }

      return this.matches(commitInputs, Publisher.Refusal.eR);
   }

   public static boolean matches(Publisher arg, boolean bl, ValueAnchor3 arg2, int i, Object object) {
      if ((i & 2) != 0) {
         arg2 = null;
      }

      return arg.matches(bl, arg2);
   }

   public final boolean matches(@NotNull Solution arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.ed == null) {
         return false;
      }

      Publication publication = this.ec.getNext();
      if (publication == null && !this.ej) {
         return false;
      }

      if (arg.getInt() >= this.eo) {
         return false;
      }

      if (publication != null && this.eo != Integer.MAX_VALUE && arg.getInt() + 3.0 > this.computeDouble(publication.get())) {
         return false;
      }

      if (!this.ec.matchesAlt(arg.getAlt())) {
         return false;
      }

      if (!this.ec.check()) {
         return false;
      }

      MotionPlanResult motionPlanResult = this.eh.compute(arg);
      MotionPlanResult.Success success = motionPlanResult instanceof MotionPlanResult.Success ? (MotionPlanResult.Success)motionPlanResult : null;
      if ((motionPlanResult instanceof MotionPlanResult.Success ? (MotionPlanResult.Success)motionPlanResult : null) == null) {
         return false;
      }

      MotionPlanResult.Success success2 = success;
      ValueAnchor3 valueAnchor3 = this.compute(arg.getAlt(), success2, arg.getIntAlt());
      this.eo = arg.getInt();
      this.apply(valueAnchor3, valueAnchor3, success2, true);
      this.ef.applyAlt(arg);
      return true;
   }

   @Nullable
   public final Solution compute(@NotNull Solution arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Solution solution = arg;
      boolean flag = false;
      return !this.matches(arg) && !this.ef.check() && this.ec.getAlt() == null ? solution : null;
   }

   public final void apply(Publisher.Refusal arg) {
      int num = this.el++;
      int[] numArr = this.em;
      int num2 = arg.ordinal();
      int num3 = numArr[num2]++;
   }

   public final boolean matches(Publisher.CommitInputs arg, Publisher.Refusal arg2) {
      this.apply(arg2);
      this.eq = arg;
      return false;
   }

   public final int computeInt(int i) {
      return Math.max(i, 0) + this.dY.getIntMain() * 3;
   }

   public final boolean matches(ValueAnchor3 arg, int i) {
      TrajectoryDecision trajectoryDecision = arg.getNext();
      String str = trajectoryDecision != null ? trajectoryDecision.getTextAlt() : null;
      String str2 = MovementId.REF.getTextSub();
      if (str == null ? false : MovementId.matches(str, str2)) {
         ValueAnchor3 valueAnchor3 = arg.getSub();
         if ((valueAnchor3 != null ? valueAnchor3.getInt() : Integer.MAX_VALUE) <= this.computeInt(i)) {
            return true;
         }
      }

      return false;
   }

   public final boolean matches(ValueAnchor3 arg, ValueAnchor3 arg2, int i) {
      if (i >= 0 && this.ec.computeInt(arg2) < i + 3) {
         return false;
      } else if (arg2.matches(arg)) {
         return arg2.getInt() > arg.getInt();
      } else if (arg.matches(arg2)) {
         return false;
      } else if (i >= 0 && arg2.getInt() < i + this.dY.getIntMain()) {
         return false;
      } else {
         return this.ep ? true : computeDouble(this, arg2, 0.0, 2, null) + 3.0 <= this.computeDouble(arg);
      }
   }

   public final double computeDouble(ValueAnchor3 arg) {
      Solution solution = this.ef.getAlt();
      if (solution != null) {
         Solution solution2 = solution;
         Solution solution3 = solution2;
         boolean flag = false;
         solution = solution3.getAlt().matches(arg) ? solution2 : null;
         if (solution != null) {
            return solution.getInt();
         }
      }

      return this.computeDouble(arg, this.getDouble());
   }

   public final double getDouble() {
      return RangesKt.coerceIn((double)(this.ee.getIntAlt() - this.en - 2000) / 4000, 0.0, 1.0) * 30.0;
   }

   public final double computeDouble(ValueAnchor3 arg, double d) {
      return ValueAnchor2.computeDouble(arg, ValueAnchor2.computeDouble(this.dZ, arg), d);
   }

   public static double computeDouble(Publisher arg, ValueAnchor3 arg2, double d, int i, Object object) {
      if ((i & 2) != 0) {
         d = 0.0;
      }

      return arg.computeDouble(arg2, d);
   }

   public final Publisher.Refusal compute(ValueAnchor3 arg) {
      Solution solution = this.eg.computeAlt(arg);
      if (solution == null) {
         return Publisher.Refusal.eN;
      }

      Solution solution2;
      MovementSimulationState movementSimulationState = null;
      label27: {
         solution2 = solution;
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)CollectionsKt.lastOrNull(solution2.getList());
         if (simulatedTrajectoryFrame != null) {
            movementSimulationState = simulatedTrajectoryFrame.getAlt();
            if (movementSimulationState != null) {
               break label27;
            }
         }

         movementSimulationState = arg.getAlt();
      }

      if (movementSimulationState.check_14()) {
         return Publisher.Refusal.eO;
      }

      MotionPlanResult motionPlanResult = this.eh.compute(solution2);
      MotionPlanResult.Success success = motionPlanResult instanceof MotionPlanResult.Success ? (MotionPlanResult.Success)motionPlanResult : null;
      if ((motionPlanResult instanceof MotionPlanResult.Success ? (MotionPlanResult.Success)motionPlanResult : null) == null) {
         return Publisher.Refusal.eP;
      }

      MotionPlanResult.Success success2 = success;
      this.apply(arg, this.compute(arg, success2, arg.getIntEx()), success2, false);
      return null;
   }

   public final void apply(ValueAnchor3 arg, ValueAnchor3 arg2, MotionPlanResult.Success arg3, boolean bl) {
      this.ec.apply(arg, arg2, arg3);
      this.en = this.ee.getIntAlt();
      this.eq = null;
      this.ep = false;
      if (this.ed != null) {
         this.ed.invoke(arg3, bl);
      }
   }

   public final ValueAnchor3 compute(ValueAnchor3 arg, MotionPlanResult.Success arg2, int i) {
      List list2 = arg2.getNext().getListMain();
      ObjectRef objectRef2 = new ObjectRef();
      objectRef2.element = arg;
      if (!((SimulatedTrajectoryFrame)CollectionsKt.last(list2)).getAlt().checkNext()) {
         int num = MovementSimulationState2.compute(((SimulatedTrajectoryFrame)CollectionsKt.last(list2)).getAlt()).getIntSub();
         int num2 = arg.getInt() + 1;

         for (int num3 = list2.size(); num2 < num3; num2++) {
            if (num2 - ((ValueAnchor3)objectRef2.element).getInt() >= 10
               && MovementSimulationState2.matches(this.dZ, ((SimulatedTrajectoryFrame)list2.get(num2 - 1)).getAlt(), num)) {
               apply(list2, objectRef2, arg2, this, i, arg, num2);
            }
         }
      }

      apply(list2, objectRef2, arg2, this, i, arg, list2.size());
      return (ValueAnchor3)objectRef2.element;
   }

   public static final void apply(
      List<SimulatedTrajectoryFrame> list, ObjectRef<ValueAnchor3> objectRef, MotionPlanResult.Success arg, Publisher arg2, int i, ValueAnchor3 arg3, int j
   ) {
      List list2 = list.subList(((ValueAnchor3)objectRef.element).getInt(), j);
      MovementSimulationState movementSimulationState = ((SimulatedTrajectoryFrame)CollectionsKt.last(list2)).getAlt();
      int num = ((ValueAnchor3)objectRef.element).getInt();
      Iterable items = arg.getNext().getList();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list3 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         FrameEdit frameEdit = (FrameEdit)obj;
         boolean flag3 = false;
         int num2 = frameEdit.getInt();
         if (num <= num2 ? num2 < j : false) {
            list3.add(obj);
         }
      }

      List list4 = list3;
      Stance stance = MovementSimulationState2.compute(arg2.dZ.get(), movementSimulationState);
      int num3 = arg3.getIntAlt();
      ValueAnchor3 valueAnchor3 = (ValueAnchor3)objectRef.element;
      items = list2;
      ValueAnchor3 valueAnchor32 = valueAnchor3;
      int num4 = num3;
      int num5 = i;
      int num6 = j;
      Stance stance2 = stance;
      MovementSimulationState movementSimulationState2 = movementSimulationState;
      ObjectRef objectRef2 = objectRef;
      flag = false;
      items2 = items;
      list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      flag2 = false;

      for (Object obj2 : items2) {
         SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj2;
         ArrayList list5 = list3;
         boolean flag4 = false;
         list5.add(simulatedTrajectoryFrame.get());
      }

      List list6 = list3;
      ObjectRef objectRef3 = objectRef2;
      MovementSimulationState movementSimulationState3 = movementSimulationState2;
      stance = stance2;
      int num7 = num6;
      int num8 = num5;
      num3 = num4;
      valueAnchor3 = valueAnchor32;
      List list7 = list6;
      Object obj3 = null;
      List list8 = ValueAnchor2.computeList(arg2.ei, list2);
      int num9 = arg3.getIntAux();
      Object obj4 = null;
      List list9;
      if (list4.isEmpty()) {
         list9 = ((ValueAnchor3)objectRef.element).getListSub();
      } else {
         list9 = ((ValueAnchor3)objectRef.element).getListSub();
         items = list4;
         Collection coll = list9;
         Object obj5 = null;
         int num10 = num9;
         List list10 = list8;
         Object obj6 = null;
         list6 = list6;
         valueAnchor32 = valueAnchor32;
         num4 = num4;
         num5 = num5;
         num6 = num6;
         stance2 = stance2;
         movementSimulationState2 = movementSimulationState2;
         objectRef2 = objectRef2;
         flag = false;
         items2 = items;
         list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         flag2 = false;

         for (Object obj7 : items2) {
            FrameEdit frameEdit2 = (FrameEdit)obj7;
            ArrayList list11 = list3;
            boolean flag5 = false;
            list11.add(frameEdit2.getAlt());
         }

         List list12 = list3;
         objectRef3 = objectRef2;
         movementSimulationState3 = movementSimulationState2;
         stance = stance2;
         num7 = num6;
         num8 = num5;
         num3 = num4;
         valueAnchor3 = valueAnchor32;
         list7 = list6;
         obj3 = obj6;
         list8 = list10;
         num9 = num10;
         obj4 = obj5;
         list9 = CollectionsKt.plus(coll, list12);
      }

      Object obj8 = null;
      short shortVal = 1152;
      List list13 = list9;
      Object obj9 = obj4;
      int num11 = num9;
      List list14 = list8;
      Object obj10 = obj3;
      List list15 = list7;
      ValueAnchor3 valueAnchor33 = valueAnchor3;
      int num12 = num3;
      int num13 = num8;
      int num14 = num7;
      Stance stance3 = stance;
      MovementSimulationState movementSimulationState4 = movementSimulationState3;
      objectRef3.element = new ValueAnchor3(
         movementSimulationState4, stance3, num14, num13, num12, valueAnchor33, list15, (TrajectoryDecision)obj10, list14, num11, (List)obj9, list13, shortVal, (DefaultConstructorMarker)obj8
      );
   }

   public static final class CommitInputs {
      @Nullable
      public final ValueAnchor3 eA;
      @Nullable
      public final ValueAnchor3 eB;
      public final long eC;
      @Nullable
      public final ValueAnchor3 eD;
      @NotNull
      public final ValueAnchor3 eE;

      public CommitInputs(@Nullable ValueAnchor3 arg, @Nullable ValueAnchor3 arg2, long l, @Nullable ValueAnchor3 arg3, @NotNull ValueAnchor3 arg4) {
         super();
         Intrinsics.checkNotNullParameter(arg4, "");
         this.eA = arg;
         this.eB = arg2;
         this.eC = l;
         this.eD = arg3;
         this.eE = arg4;
      }

      @Nullable
      public final ValueAnchor3 getCore() {
         return this.eA;
      }

      @Nullable
      public final ValueAnchor3 getAux() {
         return this.eB;
      }

      public final long getLongAlt() {
         return this.eC;
      }

      @Nullable
      public final ValueAnchor3 getAlt() {
         return this.eD;
      }

      @NotNull
      public final ValueAnchor3 getNext() {
         return this.eE;
      }

      @Nullable
      public final ValueAnchor3 get() {
         return this.eA;
      }

      @Nullable
      public final ValueAnchor3 getExtra() {
         return this.eB;
      }

      public final long getLong() {
         return this.eC;
      }

      @Nullable
      public final ValueAnchor3 getSub() {
         return this.eD;
      }

      @NotNull
      public final ValueAnchor3 getMain() {
         return this.eE;
      }

      @NotNull
      public final Publisher.CommitInputs compute(
         @Nullable ValueAnchor3 arg, @Nullable ValueAnchor3 arg2, long l, @Nullable ValueAnchor3 arg3, @NotNull ValueAnchor3 arg4
      ) {
         Intrinsics.checkNotNullParameter(arg4, "");
         return new Publisher.CommitInputs(arg, arg2, l, arg3, arg4);
      }

      public static Publisher.CommitInputs compute(
         Publisher.CommitInputs arg, ValueAnchor3 arg2, ValueAnchor3 arg3, long l, ValueAnchor3 arg4, ValueAnchor3 arg5, int i, Object object
      ) {
         if ((i & 1) != 0) {
            arg2 = arg.eA;
         }

         if ((i & 2) != 0) {
            arg3 = arg.eB;
         }

         if ((i & 4) != 0) {
            l = arg.eC;
         }

         if ((i & 8) != 0) {
            arg4 = arg.eD;
         }

         if ((i & 16) != 0) {
            arg5 = arg.eE;
         }

         return arg.compute(arg2, arg3, l, arg4, arg5);
      }

      @NotNull
      @Override
      public String toString() {
         return "CommitInputs(tip=" + this.eA + ", root=" + this.eB + ", adopted=" + this.eC + ", along=" + this.eD + ", target=" + this.eE + ")";
      }

      @Override
      public int hashCode() {
         int num = this.eA == null ? 0 : this.eA.hashCode();
         num = num * 31 + (this.eB == null ? 0 : this.eB.hashCode());
         num = num * 31 + Long.hashCode(this.eC);
         num = num * 31 + (this.eD == null ? 0 : this.eD.hashCode());
         return num * 31 + this.eE.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof Publisher.CommitInputs commitInputs)) {
            return false;
         } else if (!Intrinsics.areEqual(this.eA, commitInputs.eA)) {
            return false;
         } else if (!Intrinsics.areEqual(this.eB, commitInputs.eB)) {
            return false;
         } else if (this.eC != commitInputs.eC) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.eD, commitInputs.eD) ? false : Intrinsics.areEqual(this.eE, commitInputs.eE);
         }
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public enum Refusal {
      eG("cap"),
      eH("unstoppable"),
      eI("off-incumbent"),
      eJ("unjudged"),
      eK("short"),
      eL("tempo"),
      eM("unpublishable"),
      eN("no-brake"),
      eO("submerged"),
      eP("certify"),
      eQ("no-progress"),
      eR("commit");
      public static final kotlin.enums.EnumEntries<Refusal> eT = kotlin.enums.EnumEntriesKt.enumEntries(values());


      @NotNull
      public final String eF;

      Refusal(String string2) {
         this.eF = string2;
      }

      @NotNull
      public final String getText() {
         return this.eF;
      }

      @NotNull
      public static EnumEntries<Publisher.Refusal> getEnumEntries() {
         return eT;
      }
   }
}
