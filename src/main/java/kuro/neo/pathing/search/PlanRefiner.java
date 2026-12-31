package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.families.MovementCatalog;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.coarse.SwitchableValueField;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulationState2;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PlanRefiner {
   @NotNull
   public static final PlanRefiner.Companion cK = new PlanRefiner.Companion();
   @NotNull
   public final MovementCatalog cL;
   @NotNull
   public final List<PlanLeg> cM;
   @NotNull
   public final MovementSimulationState cN;
   @NotNull
   public final PlayerPhysicsProfile cO;
   @NotNull
   public final SnapshotSimulationEnvironment cP;
   @NotNull
   public final MotionConstraints cQ;
   public final int cR;
   @NotNull
   public final Function0<Boolean> cS;
   @NotNull
   public final SearchProbe cT;
   public long cU;
   public long cV;
   @NotNull
   public final HashMap<String, Integer> cW;
   @NotNull
   public final IdentityHashMap<PlanSegment, PlantMemo> cX;
   @Nullable
   public Object cY;
   public static final int cZ = 2;
   @NotNull
   public static final List<PlanRefiner.Level> da;

   public PlanRefiner(
      @NotNull MovementCatalog arg,
      @NotNull List<PlanLeg> list,
      @NotNull MovementSimulationState arg2,
      @NotNull PlayerPhysicsProfile arg3,
      @NotNull SnapshotSimulationEnvironment arg4,
      @NotNull MotionConstraints arg5,
      int i,
      @NotNull Function0<Boolean> function0,
      @NotNull SearchProbe arg6
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      Intrinsics.checkNotNullParameter(function0, "");
      Intrinsics.checkNotNullParameter(arg6, "");
      this.cL = arg;
      this.cM = list;
      this.cN = arg2;
      this.cO = arg3;
      this.cP = arg4;
      this.cQ = arg5;
      this.cR = i;
      this.cS = function0;
      this.cT = arg6;
      this.cW = new HashMap<>();
      this.cX = new IdentityHashMap<>();
   }

   public PlanRefiner(
      MovementCatalog arg,
      List list,
      MovementSimulationState arg2,
      PlayerPhysicsProfile arg3,
      SnapshotSimulationEnvironment arg4,
      MotionConstraints arg5,
      int i,
      Function0 function0,
      SearchProbe arg6,
      int j,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, list, arg2, arg3, arg4, arg5, i, function0, ((j & 256) != 0 ? SearchProbe.hG.get() : arg6));
   }

   @NotNull
   public final List<Boolean> getList() {
      return this.cQ.getList();
   }

   public final long getLongAlt() {
      return this.cU;
   }

   public final long getLong() {
      return this.cV;
   }

   @NotNull
   public final HashMap<String, Integer> getHashMap() {
      return this.cW;
   }

   public final PlanRefiner.Plan compute(String string) {
      this.cW.merge(string, 1, (a, b) -> (Integer)a + (Integer)b);
      return null;
   }

   @Nullable
   public final PlanRefiner.Plan compute(@NotNull PlanRefiner.Plan arg, int i, @NotNull PlanRefiner.Level arg2, @Nullable Exploration arg3, int j) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Object obj = CollectionsKt.getOrNull(arg.getList(), i);
      PlanSegment.Move move = obj instanceof PlanSegment.Move ? (PlanSegment.Move)obj : null;
      if ((obj instanceof PlanSegment.Move ? (PlanSegment.Move)obj : null) == null) {
         return null;
      }

      PlanSegment.Move move2 = move;
      int num = move2.getIntAlt();
      List list3 = this.computeList(arg.getListAlt());
      List list4 = list3;
      boolean flag = false;
      int num2;
      if (list4 instanceof Collection && ((Collection)list4).isEmpty()) {
         num2 = 0;
      } else {
         int num3 = 0;

         for (Object obj2 : list4) {
            LegTouch legTouch = (LegTouch)obj2;
            boolean flag2 = false;
            if (legTouch.getIntAlt() <= num) {
               if (++num3 < 0) {
                  CollectionsKt.throwCountOverflow();
               }
            }
         }

         num2 = num3;
      }

      int num4 = RangesKt.coerceAtMost(num2, CollectionsKt.getLastIndex(this.cM));
      List list5 = arg.getList();
      boolean flag3 = false;
      ListIterator listIterator2 = list5.listIterator(list5.size());

      int num5 = -1;
      while (true) {
         if (listIterator2.hasPrevious()) {
            PlanSegment planSegment = (PlanSegment)listIterator2.previous();
            boolean flag4 = false;
            if (!(planSegment instanceof PlanSegment.Move)) {
               continue;
            }

            num5 = listIterator2.nextIndex();
            break;
         }

         num5 = -1;
         break;
      }

      int num6 = num5 + 1;
      if (this.cY != this.cP.getObject()) {
         this.cX.clear();
         this.cY = this.cP.getObject();
      }

      if (this.cX.size() > arg.getList().size() * 2) {
         Set set = this.cX.keySet();
         Set set2 = Collections.newSetFromMap(new IdentityHashMap());
         Set set3 = set2;
         Set set4 = set;
         boolean flag5 = false;
         set3.addAll(arg.getList());
         Intrinsics.checkNotNullExpressionValue(set2, "");
         set4.retainAll(set2);
      }

      Iterable items = arg.getList().subList(i, num6);
      boolean flag6 = false;
      Iterable items2 = items;
      ArrayList list6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag7 = false;

      for (Object obj3 : items2) {
         PlanSegment planSegment2 = (PlanSegment)obj3;
         ArrayList list7 = list6;
         boolean flag8 = false;
         List list8 = list3;
         boolean flag9 = false;
         int num7;
         if (list8 instanceof Collection && ((Collection)list8).isEmpty()) {
            num7 = 0;
         } else {
            int num8 = 0;

            for (Object obj4 : list8) {
               LegTouch legTouch2 = (LegTouch)obj4;
               boolean flag10 = false;
               if (legTouch2.getIntAlt() <= planSegment2.getIntAlt()) {
                  if (++num8 < 0) {
                     CollectionsKt.throwCountOverflow();
                  }
               }
            }

            num7 = num8;
         }

         int num9 = RangesKt.coerceAtMost(num7, CollectionsKt.getLastIndex(this.cM));
         PlanSegment planSegment3 = planSegment2;
         SpineStep spineStep;
         if (planSegment3 instanceof PlanSegment.Move) {
            TrajectoryDecision trajectoryDecision = ((PlanSegment.Move)planSegment2).getNext();
            int num10 = num9;
            Map map = this.cX;
            PlanSegment planSegment4 = planSegment2;
            boolean flag11 = false;
            Object obj5 = map.get(planSegment4);
            Object obj6;
            if (obj5 == null) {
               int num11 = num9;
               TrajectoryDecision trajectoryDecision2 = trajectoryDecision;
               boolean flag12 = false;
               PlantMemo plantMemo = new PlantMemo();
               trajectoryDecision = trajectoryDecision2;
               num10 = num11;
               PlantMemo plantMemo2 = plantMemo;
               map.put(planSegment4, plantMemo2);
               obj6 = plantMemo2;
            } else {
               obj6 = (PlantMemo)obj5;
            }

            obj6 = obj6;
            List list9 = ((PlanSegment.Move)planSegment2).getListAlt();
            List list10 = list9;
            PlantMemo plantMemo3 = (PlantMemo)obj6;
            int num12 = num10;
            TrajectoryDecision trajectoryDecision3 = trajectoryDecision;
            flag11 = false;
            boolean flag13 = !list10.isEmpty();
            List list11 = flag13 ? list9 : null;
            PlantMemo plantMemo4 = plantMemo3;
            int num13 = num12;
            TrajectoryDecision trajectoryDecision4 = trajectoryDecision3;
            spineStep = new SpineStep.Decide(trajectoryDecision4, num13, plantMemo4, list11);
         } else {
            if (!(planSegment3 instanceof PlanSegment.Terminal)) {
               throw new NoWhenBranchMatchedException();
            }

            spineStep = new SpineStep.Replay(((PlanSegment.Terminal)planSegment2).getList(), num9);
         }

         list7.add(spineStep);
      }

      List list12 = list6;
      SwitchableValueField switchableValueField = new SwitchableValueField(this.cM.get(num4).getAlt());
      ObjectRef objectRef2 = new ObjectRef();
      CoarseRoutePlan coarseRoutePlan = this.cM.get(num4).get();
      MovementCatalog movementCatalog = this.cL;
      MovementSimulationState movementSimulationState = move2.get();
      PlayerPhysicsProfile playerPhysicsProfile = this.cO;
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this.cP;
      MotionConstraints motionConstraints = this.cQ;
      int num14 = arg2.getIntNext();
      int num15 = arg2.getIntAlt();
      int num16 = arg2.getInt();
      boolean flag14 = arg2.check();
      SearchConfig searchConfig = new SearchConfig(num14, 0L, 0, 0, 0, 0, 0, num16, 0.0, num15, flag14, arg3, 382, null);
      Function0 function02 = this.cS;
      Stance stance = ((PlanLeg)CollectionsKt.last(this.cM)).get().get();
      num16 = this.cR;
      SearchProbe searchProbe = this.cT;
      FixedLegs fixedLegs = new FixedLegs(this.cM, num4, switchableValueField);
      Spine spine = new Spine(list12, this.cM);
      SearchLoop searchLoop = new SearchLoop(
         coarseRoutePlan,
         movementCatalog,
         switchableValueField,
         movementSimulationState,
         playerPhysicsProfile,
         snapshotSimulationEnvironment,
         motionConstraints,
         searchConfig,
         null,
         null,
         null,
         function02,
         null,
         stance,
         searchProbe,
         stats -> computeUnit(this, objectRef2, (SearchStats)stats),
         num16,
         fixedLegs,
         spine,
         null,
         530176,
         null
      );
      MotionPlanResult motionPlanResult = searchLoop.getNext();
      MotionPlanResult.Success success = motionPlanResult instanceof MotionPlanResult.Success ? (MotionPlanResult.Success)motionPlanResult : null;
      if ((motionPlanResult instanceof MotionPlanResult.Success ? (MotionPlanResult.Success)motionPlanResult : null) == null) {
         PlanRefiner planRefiner = this;
         String str = Reflection.getOrCreateKotlinClass(motionPlanResult.getClass()).getSimpleName();
         String str2 = (String)objectRef2.element;
         if ((String)objectRef2.element != null) {
            String str3 = str2;
            String str4 = str;
            PlanRefiner planRefiner2 = this;
            boolean flag15 = false;
            String str5 = ", plant " + str3;
            planRefiner = planRefiner2;
            str = str4;
            if (str5 != null) {
               return planRefiner2.compute("search " + str4 + str5);
            }
         }

         return planRefiner.compute("search " + str + "");
      } else {
         MotionPlanResult.Success success2 = success;
         int num17 = num + success2.getNext().getListMain().size();
         if (num17 >= arg.getInt() + j) {
            return this.compute(num17 == arg.getInt() ? "same" : "worse");
         }

         if (num17 == arg.getInt()) {
            Object obj7 = CollectionsKt.firstOrNull(success2.getNext().getListAlt());
            if (Intrinsics.areEqual(
               (obj7 instanceof PlanSegment.Move ? (PlanSegment.Move)obj7 : null) != null
                  ? (obj7 instanceof PlanSegment.Move ? (PlanSegment.Move)obj7 : null).getNext()
                  : null,
               move2.getNext()
            )) {
               return this.compute("same");
            }
         }

         Iterable items3 = success2.getNext().getListAlt();
         boolean flag16 = false;
         Iterable items4 = items3;
         ArrayList list13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
         boolean flag17 = false;

         for (Object obj8 : items4) {
            PlanSegment planSegment5 = (PlanSegment)obj8;
            ArrayList list14 = list13;
            boolean flag18 = false;
            list14.add(PlanSegment3.compute(planSegment5, num));
         }

         List list15 = list13;
         Iterable items5 = arg.getListAlt();
         boolean flag19 = false;
         Iterable items6 = items5;
         ArrayList list16 = new ArrayList();
         boolean flag20 = false;

         for (Object obj9 : items6) {
            LegTouch legTouch3 = (LegTouch)obj9;
            boolean flag21 = false;
            if (legTouch3.getIntAlt() <= num) {
               list16.add(obj9);
            }
         }

         ArrayList list17 = list16;
         Iterable items7 = success2.getList();
         ArrayList list18 = list17;
         boolean flag22 = false;
         Iterable items8 = items7;
         ArrayList list19 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items7, 10));
         flag20 = false;

         for (Object obj10 : items8) {
            LegTouch legTouch4 = (LegTouch)obj10;
            ArrayList list20 = list19;
            boolean flag23 = false;
            list20.add(new LegTouch(legTouch4.getIntAlt() + num, legTouch4.get()));
         }

         List list21 = CollectionsKt.plus(list18, list19);
         Iterable items9 = this.computeList(list21);
         boolean flag24 = false;
         Iterable items10 = items9;
         ArrayList list22 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items9, 10));
         flag20 = false;

         for (Object obj11 : items10) {
            LegTouch legTouch5 = (LegTouch)obj11;
            list18 = list22;
            boolean flag25 = false;
            list18.add(legTouch5.get());
         }

         List list23 = list22;
         Iterable items11 = list3;
         List list24 = list23;
         boolean flag26 = false;
         Iterable items12 = items11;
         ArrayList list25 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items11, 10));
         flag20 = false;

         for (Object obj12 : items12) {
            LegTouch legTouch6 = (LegTouch)obj12;
            ArrayList list26 = list25;
            boolean flag27 = false;
            list26.add(legTouch6.get());
         }

         if (!Intrinsics.areEqual(list24, list25)) {
            return this.compute("touches");
         }

         this.cW.merge("gain", 1, (a, b) -> (Integer)a + (Integer)b);
         return new PlanRefiner.Plan(CollectionsKt.plus(arg.getList().subList(0, i), list15), list21);
      }
   }

   public static PlanRefiner.Plan compute(PlanRefiner arg, PlanRefiner.Plan arg2, int i, PlanRefiner.Level arg3, Exploration arg4, int j, int k, Object object) {
      if ((k & 8) != 0) {
         arg4 = null;
      }

      if ((k & 16) != 0) {
         j = 0;
      }

      return arg.compute(arg2, i, arg3, arg4, j);
   }

   public final List<LegTouch> computeList(List<LegTouch> list) {
      int num = 0;
      Iterable items = list;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list3 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         LegTouch legTouch = (LegTouch)obj;
         boolean flag3 = false;
         boolean flag4 = num < this.cM.size() && Intrinsics.areEqual(legTouch.get(), this.cM.get(num).get().get());
         boolean flag5 = flag4;
         boolean flag6 = false;
         if (flag5) {
            num++;
         }

         if (flag4) {
            list3.add(obj);
         }
      }

      return list3;
   }

   @Nullable
   public final MotionPlanResult.Success compute(@NotNull PlanRefiner.Plan arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseVoxelView coarseVoxelView = ((PlanLeg)CollectionsKt.first(this.cM)).getAlt().get();
      ValueAnchor3 valueAnchor3 = new ValueAnchor3(
         this.cN, MovementSimulationState2.compute(coarseVoxelView, this.cN), 0, 0, 0, null, CollectionsKt.emptyList(), null, null, 0, null, null, 3968, null
      );
      Iterable items = arg.getListAlt();
      boolean flag = false;
      int num = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(items, 10)), 16);
      Iterable items2 = items;
      Map map = new LinkedHashMap(num);
      boolean flag2 = false;

      for (Object obj : items2) {
         Map map2 = map;
         LegTouch legTouch = (LegTouch)obj;
         boolean flag3 = false;
         Pair pair = TuplesKt.to(legTouch.getIntAlt(), legTouch.get());
         map2.put(pair.getFirst(), pair.getSecond());
      }

      Map map3 = map;

      for (PlanSegment planSegment : arg.getList()) {
      ValueAnchor3 valueAnchor32;
         MovementSimulationState movementSimulationState = planSegment.getAlt();
         Stance stance = (Stance)map3.get(planSegment.getIntNext());
         if (stance == null) {
            stance = MovementSimulationState2.compute(coarseVoxelView, planSegment.getAlt());
         }

         int num2 = planSegment.getIntNext();
         List list3 = planSegment.getList();
         TrajectoryDecision trajectoryDecision = (planSegment instanceof PlanSegment.Move ? (PlanSegment.Move)planSegment : null) != null
            ? (planSegment instanceof PlanSegment.Move ? (PlanSegment.Move)planSegment : null).getNext()
            : null;
         List list4 = (planSegment instanceof PlanSegment.Move ? (PlanSegment.Move)planSegment : null) != null
            ? (planSegment instanceof PlanSegment.Move ? (PlanSegment.Move)planSegment : null).getListAlt()
            : null;
         if (list4 == null) {
            list4 = CollectionsKt.emptyList();
         }

         valueAnchor32 = new ValueAnchor3(
            movementSimulationState, stance, num2, 0, 0, valueAnchor3, list3, trajectoryDecision, null, 0, list4, null, 2816, null
         );
         valueAnchor3 = valueAnchor32;
         if (map3.containsKey(planSegment.getIntNext())) {
            valueAnchor3.apply(true);
         }
      }

      Certifier certifier = new Certifier(
         this.cN,
         this.cO,
         this.cP,
         this.cS,
         new RouteState(((PlanLeg)CollectionsKt.first(this.cM)).get(), this.cP),
         new AttemptAccumulator(SearchProbe.hG.get()),
         null,
         64,
         null
      );
      MotionPlanResult motionPlanResult = certifier.compute(new Solution(valueAnchor3, CollectionsKt.emptyList(), false, 4, null));
      return motionPlanResult instanceof MotionPlanResult.Success ? (MotionPlanResult.Success)motionPlanResult : null;
   }

   public static final Integer computeIntegerAlt(Function2 function2, Object object, Object object2) {
      return (Integer)function2.invoke(object, object2);
   }

   public static final Unit computeUnit(PlanRefiner arg, ObjectRef objectRef, SearchStats arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      arg.cU = arg.cU + arg2.getInt_37();
      arg.cV = arg.cV + arg2.getInt_49();
      objectRef.element = arg2.getTextMain();
      return Unit.INSTANCE;
   }

   public static final Integer computeInteger(Function2 function2, Object object, Object object2) {
      return (Integer)function2.invoke(object, object2);
   }

   static {
      PlanRefiner.Level[] levelArr = new PlanRefiner.Level[]{new PlanRefiner.Level(3000, 800, 3, false), new PlanRefiner.Level(6000, 1500, 6, true)};
      da = CollectionsKt.listOf(levelArr);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final PlanRefiner.Plan compute(@NotNull MotionPlanResult.Success arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new PlanRefiner.Plan(arg.getNext().getListAlt(), arg.getList());
      }

      @NotNull
      public final List<PlanRefiner.Level> getList() {
         return PlanRefiner.da;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Level {
      public final int db;
      public final int dc;
      public final int dd;
      public final boolean de;

      public Level(int i, int j, int k, boolean bl) {
         this.db = i;
         this.dc = j;
         this.dd = k;
         this.de = bl;
      }

      public final int getIntNext() {
         return this.db;
      }

      public final int getIntAlt() {
         return this.dc;
      }

      public final int getInt() {
         return this.dd;
      }

      public final boolean check() {
         return this.de;
      }
   }

   public static final class Plan {
      @NotNull
      public final List<PlanSegment> df;
      @NotNull
      public final List<LegTouch> dg;

      public Plan(@NotNull List<? extends PlanSegment> list, @NotNull List<LegTouch> list2) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(list2, "");
         this.df = (List<PlanSegment>)list;
         this.dg = list2;
      }

      @NotNull
      public final List<PlanSegment> getList() {
         return this.df;
      }

      @NotNull
      public final List<LegTouch> getListAlt() {
         return this.dg;
      }

      public final int getInt() {
         PlanSegment planSegment = (PlanSegment)CollectionsKt.lastOrNull(this.df);
         return planSegment != null ? planSegment.getIntNext() : 0;
      }
   }
}
