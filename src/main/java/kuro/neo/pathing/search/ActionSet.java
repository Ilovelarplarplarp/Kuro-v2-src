package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.DecisionPrice;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.PricedDecision;
import kuro.neo.pathing.actions.ProposalContext;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.families.MovementCatalog;
import kuro.neo.pathing.coarse.MomentumRules;
import kuro.neo.pathing.coarse.ValueField;
import kuro.neo.pathing.core.Stance;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ActionSet {
   @NotNull
   public static final ActionSet.Companion REF = new ActionSet.Companion();
   @NotNull
   public final MovementCatalog ref;
   @NotNull
   public final ValueField refAlt;
   @NotNull
   public final MotionConstraints refNext;
   @Nullable
   public final Exploration refMain;
   @NotNull
   public final Function0<Boolean> function0;
   @Deprecated
   public static final double VALUE = 4.0;
   public static final int COUNT = 3;
   public static final double VALUEAlt = 4.0;
   public static final int COUNTAlt = 2;
   public static final double VALUENext = 0.1;
   public static final double VALUEMain = 12.0;
   public static final double VALUESub = 2.0;
   public static final int COUNTNext = 4;

   public ActionSet(
      @NotNull MovementCatalog arg,
      @NotNull ValueField arg2,
      @NotNull MotionConstraints arg3,
      @Nullable Exploration arg4,
      @NotNull Function0<Boolean> function0
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(function0, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.refMain = arg4;
      this.function0 = function0;
   }

   public ActionSet(
      MovementCatalog arg,
      ValueField arg2,
      MotionConstraints arg3,
      Exploration arg4,
      Function0 function0,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, ((i & 8) != 0 ? null : arg4), ((i & 16) != 0 ? ActionSet::check : function0));
   }

   public final List<PricedDecision> computeList(ValueAnchor3 arg, double d, boolean bl) {
      if (arg.getSub() != null && arg.check() && (Boolean)this.function0.invoke()) {
         return CollectionsKt.emptyList();
      }

      List list2 = this.refAlt
         .computeList(arg.getMain(), this.refMain != null ? this.refMain.getIntMain() : 3, this.refMain != null ? this.refMain.getDouble() : 4.0);
      if (list2.isEmpty()) {
         return CollectionsKt.emptyList();
      }

      HashMap map2 = new HashMap(list2.size());
      Iterable items = list2;
      boolean flag = false;

      for (Object obj : items) {
         CoarseEdge coarseEdge = (CoarseEdge)obj;
         boolean flag2 = false;
         map2.put(coarseEdge.getCore(), coarseEdge.getDoubleAlt() + this.refAlt.computeDouble(coarseEdge.getCore(), MomentumRules.REF.compute(coarseEdge, this.refAlt.get())));
      }

      Iterable items2 = map2.values();
      Intrinsics.checkNotNullExpressionValue(items2, "");
      double dVal = CollectionsKt.minOrThrow((Iterable<Double>)items2);
      Iterable items3 = list2;
      boolean flag3 = false;
      int num = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(items3, 10)), 16);
      Iterable items4 = items3;
      Map map3 = new LinkedHashMap(num);
      boolean flag4 = false;

      for (Object obj2 : items4) {
         CoarseEdge coarseEdge2 = (CoarseEdge)obj2;
         Map map4 = map3;
         boolean flag5 = false;
         map4.put(coarseEdge2.getCore(), obj2);
      }

      Map map5 = map3;
      HashMap map6 = new HashMap(list2.size());
      ArrayList list3 = new ArrayList();
      boolean flag6 = arg.getAlt().check() && this.refNext.getList().contains(true);
      ProposalContext proposalContext = new ProposalContext(arg, list2, this.refNext, this.refAlt.get(), this.refAlt);

      for (Movement movement : this.ref.getListAlt()) {
         Iterable items5 = movement.computeList(proposalContext);
         boolean flag7 = false;

         for (Object obj3 : items5) {
            TrajectoryDecision trajectoryDecision = (TrajectoryDecision)obj3;
            boolean flag8 = false;
            apply(flag6, this, map5, list2, map2, dVal, list3, map6, arg, bl, trajectoryDecision);
         }
      }

      for (CoarseEdge coarseEdge3 : (Iterable<CoarseEdge>)CollectionsKt.take(list2, this.refMain != null ? this.refMain.getIntSub() : 2)) {
         DecisionContext2 decisionContext2 = compute(map6, arg, this, bl, coarseEdge3);
         Movement movement2 = this.ref.compute(coarseEdge3.getText());
         if (movement2 != null) {
            items2 = movement2.computeList(decisionContext2);
            if (items2 != null) {
               Iterable items6 = items2;
               boolean flag9 = false;

               for (Object obj4 : items6) {
                  TrajectoryDecision trajectoryDecision2 = (TrajectoryDecision)obj4;
                  boolean flag10 = false;
                  apply(flag6, this, map5, list2, map2, dVal, list3, map6, arg, bl, trajectoryDecision2);
               }
            }
         }

         for (Movement movement3 : this.ref.getListAlt()) {
            if (movement3 != movement2 && movement3.matches(coarseEdge3)) {
               Iterable items7 = movement3.computeList(decisionContext2);
               boolean flag11 = false;

               for (Object obj5 : items7) {
                  TrajectoryDecision trajectoryDecision3 = (TrajectoryDecision)obj5;
                  boolean flag12 = false;
                  apply(flag6, this, map5, list2, map2, dVal, list3, map6, arg, bl, trajectoryDecision3);
               }
            }
         }
      }

      if (list3.isEmpty()) {
         return CollectionsKt.emptyList();
      }

      if (this.refMain == null) {
         CollectionsKt.sortWith(list3, (item0, item1) -> computeInt(this, (PricedDecision)item0, (PricedDecision)item1));
      } else {
         Iterable items8 = list3;
         boolean flag13 = false;
         Iterable items9 = items8;
         ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items8, 10));
         boolean flag14 = false;

         for (Object obj6 : items9) {
            PricedDecision pricedDecision = (PricedDecision)obj6;
            ArrayList list5 = list4;
            boolean flag15 = false;
            list5.add(TuplesKt.to(pricedDecision, this.computeDouble(pricedDecision.getAlt()) + this.refMain.computeDouble(arg.getMain(), arg.getInt(), pricedDecision.get())));
         }

         List list6 = list4;
         list3.clear();
         Iterable items10 = list6;
         flag13 = false;
         Iterable items11 = CollectionsKt.sortedWith(items10, new ActionSet$Part());
         Collection coll = list3;
         boolean flag16 = false;

         for (Object obj7 : items11) {
            Pair pair = (Pair)obj7;
            Collection coll2 = coll;
            boolean flag17 = false;
            coll2.add((PricedDecision)pair.getFirst());
         }
      }

      Iterable items12 = list3;
      boolean flag18 = false;
      Iterable items13 = items12;
      ArrayList list7 = new ArrayList();
      boolean flag19 = false;

      for (Object obj8 : items13) {
         PricedDecision pricedDecision2 = (PricedDecision)obj8;
         boolean flag20 = false;
         if (pricedDecision2.getAlt().getDoubleMain() <= d) {
            list7.add(obj8);
         }
      }

      List list8 = list7;
      if (!list8.isEmpty()) {
         return list8;
      }

      Iterator iter = list3.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      PricedDecision pricedDecision3 = (PricedDecision)iter.next();
      boolean flag21 = false;
      double dVal2 = pricedDecision3.getAlt().getDoubleMain();

      while (iter.hasNext()) {
         PricedDecision pricedDecision4 = (PricedDecision)iter.next();
         boolean flag22 = false;
         double dVal3 = pricedDecision4.getAlt().getDoubleMain();
         dVal2 = Math.min(dVal2, dVal3);
      }

      double dVal4 = dVal2;
      items13 = list3;
      boolean flag23 = false;
      Iterable items14 = items13;
      ArrayList list9 = new ArrayList();
      boolean flag24 = false;

      for (Object obj9 : items14) {
         PricedDecision pricedDecision5 = (PricedDecision)obj9;
         boolean flag25 = false;
         if (pricedDecision5.getAlt().getDoubleMain() <= dVal4 + 0.1) {
            list9.add(obj9);
         }
      }

      return list9;
   }

   @NotNull
   public final List<TrajectoryDecision> computeList(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.refMain == null) {
         return CollectionsKt.emptyList();
      }

      Exploration exploration = this.refMain;
      if (arg.getSub() == null) {
         Iterable items = exploration.getListAlt();
         boolean flag = false;
         Iterable items2 = items;
         ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag2 = false;

         for (Object obj : items2) {
            TrajectoryDecision trajectoryDecision = (TrajectoryDecision)obj;
            ArrayList list3 = list2;
            boolean flag3 = false;
            list3.add(
               trajectoryDecision instanceof TrajectoryDecision.Heading
                  ? TrajectoryDecision.Heading.compute(
                     (TrajectoryDecision.Heading)trajectoryDecision, false, null, 0.0, null, null, null, null, 0.0, this.refNext.getDouble(), false, 767, null
                  )
                  : trajectoryDecision
            );
         }

         return list2;
      } else if (arg.getAlt().checkNext() && !arg.getAlt().checkExtra()) {
         CoarseEdge coarseEdge = (CoarseEdge)CollectionsKt.firstOrNull(this.refAlt.computeList(arg.getMain(), exploration.getIntMain(), exploration.getDouble()));
         if (coarseEdge != null) {
            Stance stance = coarseEdge.getCore();
            if (stance != null) {
               Stance stance2 = stance;
               Vec3d vec = arg.getAlt().getVec3d();
               Vec3d vec2 = arg.getAlt().getVec3dNext();
               double dVal = vec2.horizontalLength() > 0.012
                  ? Math.toDegrees(Math.atan2(vec2.z, vec2.x)) - 90.0
                  : Math.toDegrees(Math.atan2(stance2.getInt() + 0.5 - vec.z, stance2.getIntExtra() + 0.5 - vec.x)) - 90.0;
               ArrayList list4 = new ArrayList();

               for (double dVal2 = -12.0; dVal2 <= 12.0; dVal2 += 2.0) {
                  for (int num = 0; num < 5; num++) {
                     for (boolean flag4 : this.refNext.getList()) {
                        list4.add(
                           new TrajectoryDecision.Heading(flag4, stance2, dVal + dVal2, num, null, null, null, 0.0, this.refNext.getDouble(), false, 752, null)
                        );
                     }
                  }
               }

               return list4;
            }
         }

         return CollectionsKt.emptyList();
      } else {
         return CollectionsKt.emptyList();
      }
   }

   public final boolean matches(TrajectoryDecision arg) {
      TrajectoryDecision trajectoryDecision = arg;
      return trajectoryDecision instanceof TrajectoryDecision.Walk
         ? !((TrajectoryDecision.Walk)arg).checkExtra()
         : (trajectoryDecision instanceof TrajectoryDecision.Heading ? !((TrajectoryDecision.Heading)arg).checkSub() : false);
   }

   @Nullable
   public final TrajectoryDecision compute(@NotNull ValueAnchor3 arg, double d, boolean bl, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list2 = this.computeList(arg, d, bl, i);

      while (arg.getIntNext() < list2.size()) {
         int num = arg.getIntNext();
         arg.apply(num + 1);
         TrajectoryDecision trajectoryDecision = ((PricedDecision)list2.get(num)).get();
         if (arg.matches(trajectoryDecision)) {
            return trajectoryDecision;
         }
      }

      return null;
   }

   @Nullable
   public final Double computeDouble(@NotNull ValueAnchor3 arg, double d, boolean bl, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list2 = this.computeList(arg, d, bl, i);

      while (arg.getIntNext() < list2.size()) {
         PricedDecision pricedDecision = (PricedDecision)list2.get(arg.getIntNext());
         if (!arg.matchesAlt(pricedDecision.get())) {
            return this.computeDouble(pricedDecision.getAlt());
         }

         int num = arg.getIntNext();
         arg.apply(num + 1);
      }

      return null;
   }

   public final List<PricedDecision> computeList(ValueAnchor3 arg, double d, boolean bl, int i) {
      Integer numObj = arg.getInteger();
      List list2 = arg.getListMain();
      if (list2 != null && Intrinsics.areEqual(arg.getIntegerAlt(), numObj) && arg.getIntMain() == i) {
         return list2;
      }

      List list3 = this.computeList(arg, d, bl);
      List list4 = list3;
      boolean flag = false;
      arg.apply(list4);
      arg.apply(0);
      arg.apply(numObj);
      arg.applyAlt(i);
      return list3;
   }

   public final double computeDouble(DecisionPrice arg) {
      return arg.getDoubleAlt() + 4.0 * arg.getDoubleMain();
   }

   public static final DecisionContext2 compute(HashMap<Stance, DecisionContext2> hashMap, ValueAnchor3 arg, ActionSet arg2, boolean bl, CoarseEdge arg3) {
      Map map2 = hashMap;
      Stance stance = arg3.getCore();
      boolean flag = false;
      Object obj = map2.get(stance);
      Object obj2;
      if (obj == null) {
         boolean flag2 = false;
         DecisionContext2 decisionContext2 = new DecisionContext2(arg, arg3, arg2.refNext, arg2.refAlt.get(), arg2.refAlt, bl);
         map2.put(stance, decisionContext2);
         obj2 = decisionContext2;
      } else {
         obj2 = obj;
      }

      return (DecisionContext2)obj2;
   }

   public static final void apply(
      boolean bl,
      ActionSet arg,
      Map<Stance, CoarseEdge> map,
      List<CoarseEdge> list,
      HashMap<Stance, Double> hashMap,
      double d,
      ArrayList<PricedDecision> arrayList,
      HashMap<Stance, DecisionContext2> hashMap2,
      ValueAnchor3 arg2,
      boolean bl2,
      TrajectoryDecision arg3
   ) {
      if (!bl || !arg.matches(arg3)) {
         CoarseEdge coarseEdge = (CoarseEdge)map.get(arg3.getAlt());
         if (coarseEdge == null) {
            coarseEdge = (CoarseEdge)CollectionsKt.first(list);
         }

         double dVal;
         DecisionPrice decisionPrice = null;
         label18: {
            CoarseEdge coarseEdge2 = coarseEdge;
            dVal = ((Number)MapsKt.getValue(hashMap, coarseEdge2.getCore())).doubleValue() - d;
            Movement movement = arg.ref.compute(arg3.getTextAlt());
            if (movement != null) {
               decisionPrice = movement.compute(arg3, compute(hashMap2, arg2, arg, bl2, coarseEdge2));
               if (decisionPrice != null) {
                  break label18;
               }
            }

            decisionPrice = DecisionPrice.REF.get();
         }

         DecisionPrice decisionPrice2 = decisionPrice;
         arrayList.add(new PricedDecision(arg3, decisionPrice2.compute(new DecisionPrice(dVal, 0.0, 2, null))));
      }
   }

   public static final boolean check() {
      return true;
   }

   public static final int computeInt(ActionSet arg, PricedDecision arg2, PricedDecision arg3) {
      return Double.compare(arg.computeDouble(arg2.getAlt()), arg.computeDouble(arg3.getAlt()));
   }

   public static final int computeInt(Function2 function2, Object object, Object object2) {
      return ((Number)function2.invoke(object, object2)).intValue();
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
