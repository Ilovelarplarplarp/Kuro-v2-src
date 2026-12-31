package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulationState2;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SpineGraft {
   @NotNull
   public static final SpineGraft.Companion iL = new SpineGraft.Companion();
   @NotNull
   public final List<SpineStep> iM;
   @NotNull
   public final Function1<Integer, GraftContext> iN;
   public final boolean iO;
   @NotNull
   public final ArrayList<Stance> iP;
   @NotNull
   public final ArrayList<Integer> iQ;
   @NotNull
   public final HashMap<Stance, List<Integer>> iR;
   @NotNull
   public final HashSet<SpineGraft.Attempt> iS;
   public final int iT;
   public int dN;
   public int iU;
   public boolean iV;
   @Nullable
   public String ir;
   @Deprecated
   public static final int iW = 2;
   @Deprecated
   public static final int iX = 2;
   @Deprecated
   public static final int iY = 8;
   @Deprecated
   public static final double iZ = 100.0;

   public SpineGraft(@NotNull List<? extends SpineStep> list, @NotNull Function1<? super Integer, GraftContext> function1, boolean bl) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(function1, "");
      this.iM = (List<SpineStep>)list;
      this.iN = (Function1<Integer,GraftContext>)function1;
      this.iO = bl;
      this.iP = new ArrayList<>(this.iM.size());
      this.iQ = new ArrayList<>(this.iM.size());
      this.iR = new HashMap<>();
      this.iS = new HashSet<>();
      SpineStep spineStep = (SpineStep)CollectionsKt.firstOrNull(this.iM);
      this.iT = spineStep != null ? spineStep.getInt() : 0;
   }

   public SpineGraft(List list, Function1 function1, boolean bl, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(list, function1, ((i & 4) != 0 ? false : bl));
   }

   public final int getIntAlt() {
      return this.dN;
   }

   public final int getInt() {
      return this.iU;
   }

   @Nullable
   public final String getText() {
      return this.ir;
   }

   @Nullable
   public final Solution computeAlt(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ValueAnchor3 valueAnchor3 = null;
      valueAnchor3 = arg;
      Iterator iter = this.iM.iterator();
      int num = 0;

      while (iter.hasNext()) {
         int num2;
         SpineStep spineStep;
         ValueAnchor3 valueAnchor32;
         num2 = num++;
         spineStep = (SpineStep)iter.next();
         SpineStep spineStep2 = spineStep;
         label61:
         if (spineStep2 instanceof SpineStep.Decide) {
            PlantMemo plantMemo = ((SpineStep.Decide)spineStep).get();
            if (plantMemo != null) {
               valueAnchor32 = plantMemo.compute(valueAnchor3);
               if (valueAnchor32 != null) {
                  break label61;
               }
            }

            Outcome outcome = (Outcome)((GraftContext)this.iN.invoke(((SpineStep.Decide)spineStep).getInt()))
               .getFunction3()
               .invoke(valueAnchor3, ((SpineStep.Decide)spineStep).getAlt(), ((SpineStep.Decide)spineStep).getList());
            if (!(outcome instanceof Outcome.Anchored)) {
               if (outcome instanceof Outcome.Arrived) {
                  return new Solution(valueAnchor3, ((Outcome.Arrived)outcome).getListAlt(), this.iO);
               }

               if (outcome instanceof Outcome.Rejected) {
                  return this.compute("rejected " + this.formatText(((Outcome.Rejected)outcome).getAlt()), num2);
               }

               if (outcome instanceof Outcome.Blocked) {
                  return this.compute("blocked", num2);
               }

               throw new NoWhenBranchMatchedException();
            }

            ValueAnchor3 valueAnchor33 = ((Outcome.Anchored)outcome).get();
            ValueAnchor3 valueAnchor34 = valueAnchor33;
            boolean flag = false;
            PlantMemo plantMemo2 = ((SpineStep.Decide)spineStep).get();
            if (plantMemo2 != null) {
               plantMemo2.apply(valueAnchor3, valueAnchor34);
            }

            valueAnchor32 = valueAnchor33;
         } else {
            if (!(spineStep2 instanceof SpineStep.Replay)) {
               throw new NoWhenBranchMatchedException();
            }

            valueAnchor32 = (ValueAnchor3)((GraftContext)this.iN.invoke(((SpineStep.Replay)spineStep).getInt()))
               .getFunction2()
               .invoke(valueAnchor3, ((SpineStep.Replay)spineStep).getList());
            if (valueAnchor32 == null) {
               return this.compute("replay", num2);
            }
         }

         ValueAnchor3 valueAnchor35 = valueAnchor32;
         if (!this.matches(valueAnchor35, num2)) {
            return this.compute("leg", num2);
         }

         valueAnchor3 = valueAnchor35;
         this.iP.add(valueAnchor3.getMain());
         this.iQ.add(valueAnchor3.getInt());
         if (spineStep instanceof SpineStep.Decide) {
            Map map = this.iR;
            Stance stance = valueAnchor3.getMain();
            boolean flag2 = false;
            Object obj = map.get(stance);
            Object obj2;
            if (obj == null) {
               boolean flag3 = false;
               List list2 = new ArrayList(1);
               map.put(stance, list2);
               obj2 = list2;
            } else {
               obj2 = obj;
            }

            Collection coll = (Collection)obj2;
            Integer numObj = num2;
            coll.add(numObj);
         }
      }

      this.iV = true;
      Solution solution = this.compute(valueAnchor3);
      if (solution == null) {
         solution = this.compute("finish", this.iM.size());
      }

      return solution;
   }

   public final String formatText(TrajectoryDiagnostic arg) {
      String str;
      if (arg instanceof TrajectoryDiagnostic.FellBelowRoute) {
         str = ((TrajectoryDiagnostic.FellBelowRoute)arg).getDoubleAlt() > 0.0 ? "FellBelowRoute floor" : "FellBelowRoute unmapped";
      } else {
         str = Reflection.getOrCreateKotlinClass(arg.getClass()).getSimpleName();
         if (str == null) {
            str = "";
         }
      }

      return str;
   }

   public final Solution compute(String string, int i) {
      this.ir = string + " " + (i * 4 < this.iM.size() ? "early" : (i * 4 >= this.iM.size() * 3 ? "late" : "mid"));
      return null;
   }

   @Nullable
   public final Integer computeInteger(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      SpineGraft spineGraft = this;
      ValueAnchor3 valueAnchor3 = arg;
      boolean flag = false;
      List list2 = spineGraft.iR.get(valueAnchor3.getMain());
      Integer numObj;
      if (list2 == null) {
         numObj = null;
      } else {
         List list3 = list2;
         List list4 = list3;
         boolean flag2 = false;
         boolean flag3;
         if (list4 instanceof Collection && ((Collection)list4).isEmpty()) {
            flag3 = true;
         } else {
            Iterator iter = list4.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag3 = true;
                  break;
               }

               Object obj = iter.next();
               int num = ((Number)obj).intValue();
               boolean flag4 = false;
               if (true) {
                  flag3 = false;
                  break;
               }
            }
         }

         if (flag3) {
            numObj = null;
         } else {
            int num2 = spineGraft.iT;
            Sequence sequence = SequencesKt.generateSequence(valueAnchor3, SpineGraft.Part.jd);
            int num3 = num2;
            boolean flag5 = false;
            int num4 = 0;

            for (Object obj2 : (Iterable)kotlin.sequences.SequencesKt.asIterable(sequence)) {
               ValueAnchor3 valueAnchor32 = (ValueAnchor3)obj2;
               boolean flag6 = false;
               if (valueAnchor32.checkAlt()) {
                  if (++num4 < 0) {
                     CollectionsKt.throwCountOverflow();
                  }
               }
            }

            int num5 = num4;
            int num6 = num3 + num5;
            List list5 = list3;
            boolean flag7 = false;
            ListIterator listIterator2 = list5.listIterator(list5.size());

            Object obj3 = null;
            label52: {
               while (listIterator2.hasPrevious()) {
                  Object obj4 = listIterator2.previous();
                  int num7 = ((Number)obj4).intValue();
                  boolean flag8 = false;
                  if (spineGraft.iM.get(num7).getInt() == num6) {
                     obj3 = obj4;
                     break label52;
                  }
               }

               obj3 = null;
            }

            Integer numObj2 = (Integer)obj3;
            if ((Integer)obj3 != null) {
               Integer numObj3 = numObj2;
               int num8 = numObj3.intValue();
               boolean flag9 = false;
               numObj = true ? numObj3 : null;
            } else {
               numObj = null;
            }
         }
      }

      Integer numObj4;
      if (numObj != null) {
         int num9 = numObj.intValue();
         flag = false;
         numObj4 = this.iQ.get(num9).intValue() - arg.getInt();
      } else {
         numObj4 = null;
      }

      return numObj4;
   }

   @Nullable
   public final Solution computeNext(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!this.iV) {
         return null;
      }

      SpineGraft spineGraft = this;
      ValueAnchor3 valueAnchor3 = arg;
      boolean flag = false;
      List list2 = spineGraft.iR.get(valueAnchor3.getMain());
      Integer numObj;
      if (list2 == null) {
         numObj = null;
      } else {
         List list3 = list2;
         List list4 = list3;
         boolean flag2 = false;
         boolean flag3;
         if (list4 instanceof Collection && ((Collection)list4).isEmpty()) {
            flag3 = true;
         } else {
            Iterator iter = list4.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag3 = true;
                  break;
               }

               Object obj = iter.next();
               int num = ((Number)obj).intValue();
               boolean flag4 = false;
               if (!this.matches(num) && arg.getInt() + 2 <= this.iQ.get(num).intValue()) {
                  flag3 = false;
                  break;
               }
            }
         }

         if (flag3) {
            numObj = null;
         } else {
            int num2 = spineGraft.iT;
            Sequence sequence = SequencesKt.generateSequence(valueAnchor3, SpineGraft.Part.jd);
            int num3 = num2;
            boolean flag5 = false;
            int num4 = 0;

            for (Object obj2 : (Iterable)kotlin.sequences.SequencesKt.asIterable(sequence)) {
               ValueAnchor3 valueAnchor32 = (ValueAnchor3)obj2;
               boolean flag6 = false;
               if (valueAnchor32.checkAlt()) {
                  if (++num4 < 0) {
                     CollectionsKt.throwCountOverflow();
                  }
               }
            }

            int num5 = num4;
            int num6 = num3 + num5;
            List list5 = list3;
            boolean flag7 = false;
            ListIterator listIterator2 = list5.listIterator(list5.size());

            Object obj3 = null;
            label77: {
               while (listIterator2.hasPrevious()) {
                  Object obj4 = listIterator2.previous();
                  int num7 = ((Number)obj4).intValue();
                  boolean flag8 = false;
                  if (spineGraft.iM.get(num7).getInt() == num6) {
                     obj3 = obj4;
                     break label77;
                  }
               }

               obj3 = null;
            }

            Integer numObj2 = (Integer)obj3;
            if ((Integer)obj3 != null) {
               Integer numObj3 = numObj2;
               int num8 = numObj3.intValue();
               boolean flag9 = false;
               numObj = !this.matches(num8) && arg.getInt() + 2 <= this.iQ.get(num8).intValue() ? numObj3 : null;
            } else {
               numObj = null;
            }
         }
      }

      if (numObj != null) {
         int num9 = numObj;
         if (!this.iS.add(new SpineGraft.Attempt(arg.getMain(), arg.getInt(), MathKt.roundToInt(arg.getDouble() * 100.0)))) {
            return null;
         }

         int num10 = this.dN++;
         Solution solution = this.compute(arg, num9 + 1);
         Solution solution2;
         if (solution != null) {
            Solution solution3 = solution;
            flag = false;
            int num11 = this.iU++;
            solution2 = solution3;
         } else {
            solution2 = null;
         }

         return solution2;
      } else {
         return null;
      }
   }

   public final Solution compute(ValueAnchor3 arg, int i) {
      ValueAnchor3 valueAnchor3 = arg;
      int num = i;

      for (int num2 = this.iM.size(); num < num2; num++) {
         SpineStep spineStep = this.iM.get(num);
         GraftContext graftContext = (GraftContext)this.iN.invoke(spineStep.getInt());
         SpineStep spineStep2 = spineStep;
         ValueAnchor3 valueAnchor32;
         if (spineStep2 instanceof SpineStep.Decide) {
            SpineStep.Decide decide = (SpineStep.Decide)spineStep;
            Object obj = this.iP.get(num);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            Outcome outcome = this.compute(valueAnchor3, decide, (Stance)obj, graftContext);
            if (!(outcome instanceof Outcome.Anchored)) {
               if (outcome instanceof Outcome.Arrived) {
                  return new Solution(valueAnchor3, ((Outcome.Arrived)outcome).getListAlt(), this.iO);
               }

               return null;
            }

            valueAnchor32 = ((Outcome.Anchored)outcome).get();
         } else {
            if (!(spineStep2 instanceof SpineStep.Replay)) {
               throw new NoWhenBranchMatchedException();
            }

            valueAnchor32 = (ValueAnchor3)graftContext.getFunction2().invoke(valueAnchor3, ((SpineStep.Replay)spineStep).getList());
            if (valueAnchor32 == null) {
               return null;
            }
         }

         ValueAnchor3 valueAnchor33 = valueAnchor32;
         if (!this.matches(valueAnchor33, num)) {
            return null;
         }

         valueAnchor3 = valueAnchor33;
         if (valueAnchor3.getInt() > this.iQ.get(num).intValue() + 2) {
            return null;
         }
      }

      return this.compute(valueAnchor3);
   }

   public final Solution compute(ValueAnchor3 arg) {
      Function1 fn = this.iN;
      SpineStep spineStep = (SpineStep)CollectionsKt.lastOrNull(this.iM);
      fn = ((GraftContext)fn.invoke(spineStep != null ? spineStep.getInt() : 0)).getFunction1();
      return fn != null ? (Solution)fn.invoke(arg) : null;
   }

   public final Integer computeInteger(ValueAnchor3 arg, Function1<? super Integer, Boolean> function1) {
      boolean flag = false;
      List list2 = this.iR.get(arg.getMain());
      if (list2 == null) {
         return null;
      }

      List list3 = list2;
      List list4 = list3;
      boolean flag2 = false;
      boolean flag3;
      if (list4 instanceof Collection && ((Collection)list4).isEmpty()) {
         flag3 = true;
      } else {
         Iterator iter = list4.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag3 = true;
               break;
            }

            Object obj = iter.next();
            if ((Boolean)function1.invoke((Integer)obj)) {
               flag3 = false;
               break;
            }
         }
      }

      if (flag3) {
         return null;
      }

      int num = this.iT;
      Sequence sequence = SequencesKt.generateSequence(arg, SpineGraft.Part.jd);
      int num2 = num;
      boolean flag4 = false;
      int num3 = 0;

      for (Object obj2 : (Iterable)kotlin.sequences.SequencesKt.asIterable(sequence)) {
         ValueAnchor3 valueAnchor3 = (ValueAnchor3)obj2;
         boolean flag5 = false;
         if (valueAnchor3.checkAlt()) {
            if (++num3 < 0) {
               CollectionsKt.throwCountOverflow();
            }
         }
      }

      int num4 = num3;
      int num5 = num2 + num4;
      List list5 = list3;
      boolean flag6 = false;
      ListIterator listIterator2 = list5.listIterator(list5.size());

      Object obj3 = null;
      while (true) {
         if (listIterator2.hasPrevious()) {
            Object obj4 = listIterator2.previous();
            int num6 = ((Number)obj4).intValue();
            boolean flag7 = false;
            if (this.iM.get(num6).getInt() != num5) {
               continue;
            }

            obj3 = obj4;
            break;
         }

         obj3 = null;
         break;
      }

      Integer numObj = (Integer)obj3;
      Integer numObj2;
      if ((Integer)obj3 != null) {
         Integer numObj3 = numObj;
         numObj2 = function1.invoke(numObj3) ? numObj3 : null;
      } else {
         numObj2 = null;
      }

      return numObj2;
   }

   public final boolean matches(int i) {
      return i + 1 < this.iM.size() && this.iM.get(i + 1).getInt() != this.iM.get(i).getInt();
   }

   public final boolean matches(ValueAnchor3 arg, int i) {
      if (!this.matches(i)) {
         return true;
      }

      MovementSimulationState movementSimulationState = arg.getAlt();
      Stance stance = (Stance)CollectionsKt.getOrNull(this.iP, i);
      if (stance == null) {
         stance = arg.getMain();
      }

      if (!MovementSimulationState2.matches(movementSimulationState, stance)) {
         return false;
      }

      arg.apply(true);
      return true;
   }

   public final Outcome compute(ValueAnchor3 arg, SpineStep.Decide arg2, Stance arg3, GraftContext arg4) {
      TrajectoryDecision trajectoryDecision = arg2.getAlt();
      Outcome outcome = (Outcome)arg4.getFunction3().invoke(arg, trajectoryDecision, arg2.getList());
      if (!(outcome instanceof Outcome.Arrived) && (!(outcome instanceof Outcome.Anchored) || !Intrinsics.areEqual(((Outcome.Anchored)outcome).get().getMain(), arg3))) {
         int num = 0;

         while (num < 8) {
            TrajectoryDecision trajectoryDecision2 = (TrajectoryDecision)arg4.getFunction1Alt().invoke(arg);
            if (trajectoryDecision2 == null) {
               return null;
            }

            TrajectoryDecision trajectoryDecision3 = trajectoryDecision2;
            if (!Intrinsics.areEqual(trajectoryDecision3, trajectoryDecision) && Intrinsics.areEqual(trajectoryDecision3.getAlt(), arg3)) {
               num++;
               Outcome outcome2 = (Outcome)arg4.getFunction3().invoke(arg, trajectoryDecision3, null);
               if (outcome2 instanceof Outcome.Arrived || outcome2 instanceof Outcome.Anchored && Intrinsics.areEqual(((Outcome.Anchored)outcome2).get().getMain(), arg3)) {
                  return outcome2;
               }
            }
         }

         return null;
      } else {
         return outcome;
      }
   }

   public static final class Attempt {
      @NotNull
      public final Stance ja;
      public final int jb;
      public final int jc;

      public Attempt(@NotNull Stance arg, int i, int j) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.ja = arg;
         this.jb = i;
         this.jc = j;
      }

      @NotNull
      public final Stance getAlt() {
         return this.ja;
      }

      public final int getIntAlt() {
         return this.jb;
      }

      public final int getInt() {
         return this.jc;
      }

      @NotNull
      public final Stance get() {
         return this.ja;
      }

      public final int getIntNext() {
         return this.jb;
      }

      public final int getIntMain() {
         return this.jc;
      }

      @NotNull
      public final SpineGraft.Attempt compute(@NotNull Stance arg, int i, int j) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new SpineGraft.Attempt(arg, i, j);
      }

      public static SpineGraft.Attempt compute(SpineGraft.Attempt arg, Stance arg2, int i, int j, int k, Object object) {
         if ((k & 1) != 0) {
            arg2 = arg.ja;
         }

         if ((k & 2) != 0) {
            i = arg.jb;
         }

         if ((k & 4) != 0) {
            j = arg.jc;
         }

         return arg.compute(arg2, i, j);
      }

      @NotNull
      @Override
      public String toString() {
         return "Attempt(stance=" + this.ja + ", elapsed=" + this.jb + ", speed=" + this.jc + ")";
      }

      @Override
      public int hashCode() {
         int num = this.ja.hashCode();
         num = num * 31 + Integer.hashCode(this.jb);
         return num * 31 + Integer.hashCode(this.jc);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof SpineGraft.Attempt attempt)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ja, attempt.ja)) {
            return false;
         } else {
            return this.jb != attempt.jb ? false : this.jc == attempt.jc;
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

   public static final class Part implements Function1<ValueAnchor3, ValueAnchor3> {
      public static final SpineGraft.Part jd = new SpineGraft.Part();

      @Override
      public final ValueAnchor3 invoke(ValueAnchor3 arg) {
         return this.compute(arg);
      }

      public final ValueAnchor3 compute(ValueAnchor3 arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.getSub();
      }
   }
}
