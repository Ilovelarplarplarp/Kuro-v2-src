package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.MovementKeys;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlanImprover {
   @NotNull
   public static final PlanImprover.Companion bZ = new PlanImprover.Companion();
   @NotNull
   public final PlanRefiner ca;
   @NotNull
   public final Random cb;
   @NotNull
   public final List<PlanRefiner.Level> cc;
   @NotNull
   public PlanRefiner.Plan cd;
   public int ce;
   @NotNull
   public PlanRefiner.Plan cf;
   public double value;
   public int cg;
   @NotNull
   public final HashMap<PlanImprover.JunctionKey, Integer> ch;
   @Deprecated
   public static final double ci = 3.0;
   @Deprecated
   public static final double cj = 0.3;
   @Deprecated
   public static final double ck = 0.995;
   @Deprecated
   public static final int cl = 200;
   @Deprecated
   public static final double cm = 0.5;
   @Deprecated
   public static final int cn = 3;
   @Deprecated
   public static final int co = 4;
   @Deprecated
   public static final double cp = 4.0;
   @Deprecated
   public static final double cq = 12.0;
   @Deprecated
   public static final int cr = 2;
   @Deprecated
   public static final int cs = 3;
   @Deprecated
   public static final double ct = 4.0;
   @Deprecated
   public static final int cu = 3;
   @Deprecated
   public static final double cv = 0.33;
   @Deprecated
   public static final int cw = 2;
   @Deprecated
   public static final int cx = 20;
   @Deprecated
   public static final double cy = 1.0;
   @Deprecated
   public static final double cz = 20.0;
   @Deprecated
   public static final double cA = 1.0;
   @Deprecated
   public static final int cB = 10;
   @Deprecated
   public static final double cC = 10.0;
   @NotNull
   public static final List<MovementKeys> cD;

   public PlanImprover(@NotNull PlanRefiner arg, @NotNull PlanRefiner.Plan arg2, @NotNull Random random, @NotNull List<PlanRefiner.Level> list) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(random, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.ca = arg;
      this.cb = random;
      this.cc = list;
      this.cd = arg2;
      this.cf = arg2;
      this.value = 3.0;
      this.ch = new HashMap<>();
   }

   public PlanImprover(PlanRefiner arg, PlanRefiner.Plan arg2, Random random, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, arg2, random, ((i & 8) != 0 ? PlanRefiner.cK.getList() : list));
   }

   @NotNull
   public final PlanRefiner.Plan get() {
      return this.cd;
   }

   public final int getInt() {
      return this.ce;
   }

   public final double getDouble() {
      return this.value;
   }

   public final void apply(@NotNull PlanRefiner.Plan arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.cd = arg;
      this.cf = arg;
      this.cg = 0;
   }

   @Nullable
   public final PlanRefiner.Plan compute(int i, boolean bl) {
      int num = this.ce++;
      if (!bl && this.cf != this.cd) {
         this.cf = this.cd;
      }

      Iterable items = (Iterable)CollectionsKt.getIndices(this.cf.getList());
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      int num2 = 0;

      for (Object obj : items2) {
         int num3 = ((Number)obj).intValue();
         boolean flag2 = false;
         if (this.cf.getList().get(num3) instanceof PlanSegment.Move && this.cf.getList().get(num3).getIntAlt() >= i) {
            list2.add(obj);
         }
      }

      List list3 = list2;
      if (list3.isEmpty()) {
         return null;
      }

      int num4 = this.computeInt(list3);
      Object obj2 = this.cf.getList().get(num4);
      Intrinsics.checkNotNull(obj2);
      PlanSegment.Move move = (PlanSegment.Move)obj2;
      this.ch.merge(this.compute(move), 1, (a, b) -> (Integer)a + (Integer)b);
      long longVal = this.cb.nextLong();
      int num5 = 3 + this.cb.nextInt(4);
      double dVal = 4.0 + this.cb.nextDouble() * 12.0;
      int num6 = 2 + this.cb.nextInt(3);
      double dVal2 = this.cb.nextDouble() * 4.0;
      TrajectoryDecision trajectoryDecision = move.getNext();
      double dVal3 = dVal2;
      int num7 = num6;
      double dVal4 = dVal;
      int num8 = num5;
      long longVal2 = longVal;
      boolean flag3 = false;
      boolean flag4 = this.cb.nextDouble() < 0.5;
      TrajectoryDecision trajectoryDecision2 = flag4 ? trajectoryDecision : null;
      List list4 = this.computeList(this.cf, num4);
      byte byteVal = 2;
      List list5 = list4;
      TrajectoryDecision trajectoryDecision3 = trajectoryDecision2;
      double dVal5 = dVal3;
      int num9 = num7;
      double dVal6 = dVal4;
      int num10 = num8;
      long longVal3 = longVal2;
      Exploration exploration = new Exploration(longVal3, num10, dVal6, num9, dVal5, trajectoryDecision3, list5, byteVal);
      PlanRefiner.Level level = this.cc.get(this.cb.nextInt(this.cc.size()));
      num2 = bl ? (int)Math.ceil(this.value) : 0;
      PlanRefiner.Plan plan = this.ca.compute(this.cf, num4, level, exploration, num2);
      this.value = RangesKt.coerceAtLeast(this.value * 0.995, 0.3);
      int num11 = this.cg++;
      if (plan != null) {
         num11 = plan.getInt() - this.cf.getInt();
         if (num11 < 0 || this.cb.nextDouble() < Math.exp(-num11 / this.value)) {
            this.cf = plan;
         }

         if (plan.getInt() < this.cd.getInt()) {
            this.cd = plan;
            this.cf = plan;
            this.cg = 0;
            return plan;
         }
      }

      if (this.cg >= 200) {
         this.cf = this.cd;
         this.value = 3.0;
         this.cg = 0;
      }

      return null;
   }

   public final List<TrajectoryDecision> computeList(PlanRefiner.Plan arg, int i) {
      Object obj = arg.getList().get(i);
      Intrinsics.checkNotNull(obj);
      PlanSegment.Move move = (PlanSegment.Move)obj;
      MovementSimulationState movementSimulationState = move.get();
      if (movementSimulationState.checkNext() && !movementSimulationState.checkExtra()) {
         int num = move.getIntAlt() + 20;
         Iterable items = arg.getList().subList(i, arg.getList().size());
         boolean flag = false;
         Iterator iter = items.iterator();

         while (true) {
            if (iter.hasNext()) {
               Object obj2 = iter.next();
               PlanSegment planSegment = (PlanSegment)obj2;
               boolean flag2 = false;
               if (planSegment.getIntNext() < num) {
                  continue;
               }

               obj = obj2;
               break;
            }

            obj = null;
            break;
         }

         PlanSegment planSegment2 = (PlanSegment)obj;
         if ((PlanSegment)obj == null) {
            planSegment2 = (PlanSegment)CollectionsKt.last(arg.getList());
         }

         PlanSegment planSegment3 = planSegment2;
         double dVal = planSegment3.getAlt().getVec3d().x - movementSimulationState.getVec3d().x;
         double dVal2 = planSegment3.getAlt().getVec3d().z - movementSimulationState.getVec3d().z;
         if (Math.hypot(dVal, dVal2) < 1.0) {
            return CollectionsKt.emptyList();
         }

         double dVal3 = Math.toDegrees(Math.atan2(dVal2, dVal)) - 90.0;
         ArrayList list2 = new ArrayList();

         for (double dVal4 = -20.0 + this.cb.nextDouble() * 1.0; dVal4 <= 20.0; dVal4++) {
            for (int num2 = 0; num2 < 11; num2++) {
               for (boolean flag3 : this.ca.getList()) {
                  for (MovementKeys movementKeys : cD) {
                     list2.add(
                        new TrajectoryDecision.Heading(flag3, move.getNext().getAlt(), dVal3 + dVal4, num2, null, movementKeys, null, 0.0, 0.0, false, 976, null)
                     );
                  }
               }
            }
         }

         return list2;
      } else {
         return CollectionsKt.emptyList();
      }
   }

   public final PlanImprover.JunctionKey compute(PlanSegment.Move arg) {
      return new PlanImprover.JunctionKey(arg.getNext(), Math.round(arg.get().getVec3d().x * 10.0), Math.round(arg.get().getVec3d().z * 10.0));
   }

   public final int computeInt(List<Integer> list) {
      int num = 0;
      int num2 = list.size();
      double[] dValArr = new double[num2];

      while (num < num2) {
         int num3 = num;
         double dVal = 0.0;
         int num4 = ((Number)list.get(num3)).intValue();
         int num5 = num4;
         int num6 = Math.min(this.cf.getList().size(), num4 + 3);
         int num7 = num3;
         double[] dValArr2 = dValArr;

         while (num5 < num6) {
            dVal += this.computeDouble(this.cf.getList().get(num5));
            num5++;
         }

         double dVal2 = 1.0 + dVal;
         HashMap map = this.ch;
         Object obj = this.cf.getList().get(num4);
         Intrinsics.checkNotNull(obj);
         Integer numObj = (Integer)map.get(this.compute((PlanSegment.Move)obj));
         dValArr2[num7] = dVal2 / (1 + (numObj != null ? numObj : 0));
         num++;
      }

      double[] dValArr3 = dValArr;
      double dVal3 = this.cb.nextDouble() * ArraysKt.sum(dValArr3);
      int num8 = 0;

      for (int num9 = list.size(); num8 < num9; num8++) {
         dVal3 -= dValArr3[num8];
         if (dVal3 <= 0.0) {
            return ((Number)list.get(num8)).intValue();
         }
      }

      return ((Number)CollectionsKt.last(list)).intValue();
   }

   public final double computeDouble(PlanSegment arg) {
      int num = arg.getIntNext() - arg.getIntAlt();
      double dVal = Math.hypot(arg.getAlt().getVec3d().x - arg.get().getVec3d().x, arg.getAlt().getVec3d().z - arg.get().getVec3d().z);
      return RangesKt.coerceAtLeast(num - dVal / 0.33, 0.0);
   }

   public static final Integer computeInteger(Function2 function2, Object object, Object object2) {
      return (Integer)function2.invoke(object, object2);
   }

   static {
      MovementKeys[] movementKeysArr = new MovementKeys[]{MovementKeys.REF.getMain(), MovementKeys.REF.getAlt()};
      cD = CollectionsKt.listOf(movementKeysArr);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final List<MovementKeys> getList() {
         return PlanImprover.cD;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class JunctionKey {
      @NotNull
      public final TrajectoryDecision cE;
      public final long cF;
      public final long cG;

      public JunctionKey(@NotNull TrajectoryDecision arg, long l, long m) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.cE = arg;
         this.cF = l;
         this.cG = m;
      }

      @NotNull
      public final TrajectoryDecision get() {
         return this.cE;
      }

      public final long getLongNext() {
         return this.cF;
      }

      public final long getLongMain() {
         return this.cG;
      }

      @NotNull
      public final TrajectoryDecision getAlt() {
         return this.cE;
      }

      public final long getLongAlt() {
         return this.cF;
      }

      public final long getLong() {
         return this.cG;
      }

      @NotNull
      public final PlanImprover.JunctionKey compute(@NotNull TrajectoryDecision arg, long l, long m) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new PlanImprover.JunctionKey(arg, l, m);
      }

      public static PlanImprover.JunctionKey compute(PlanImprover.JunctionKey arg, TrajectoryDecision arg2, long l, long m, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.cE;
         }

         if ((i & 2) != 0) {
            l = arg.cF;
         }

         if ((i & 4) != 0) {
            m = arg.cG;
         }

         return arg.compute(arg2, l, m);
      }

      @NotNull
      @Override
      public String toString() {
         return "JunctionKey(decision=" + this.cE + ", x=" + this.cF + ", z=" + this.cG + ")";
      }

      @Override
      public int hashCode() {
         int num = this.cE.hashCode();
         num = num * 31 + Long.hashCode(this.cF);
         return num * 31 + Long.hashCode(this.cG);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof PlanImprover.JunctionKey junctionKey)) {
            return false;
         } else if (!Intrinsics.areEqual(this.cE, junctionKey.cE)) {
            return false;
         } else {
            return this.cF != junctionKey.cF ? false : this.cG == junctionKey.cG;
         }
      }
   }
}
