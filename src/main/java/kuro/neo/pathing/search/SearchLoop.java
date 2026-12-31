package kuro.neo.pathing.search;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.core.CoreComponent9;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.InputTape;
import kuro.neo.pathing.actions.MotionConstraints;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.families.MovementCatalog;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.coarse.ValueField;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulationState2;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import kuro.neo.pathing.rollout.TrajectoryRolloutEngine;
import kuro.neo.pathing.rollout.TrajectoryRolloutTermination;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SearchLoop {
   @NotNull
   public static final SearchLoop.Companion gc = new SearchLoop.Companion();
   @NotNull
   public final ValueField gd;
   @NotNull
   public final MovementSimulationState ge;
   @NotNull
   public final PlayerPhysicsProfile gf;
   @NotNull
   public final SnapshotSimulationEnvironment gg;
   @NotNull
   public final MotionConstraints gh;
   @NotNull
   public final SearchConfig gi;
   @NotNull
   public final ExecutionFeedback gj;
   @NotNull
   public final SearchClock gk;
   @NotNull
   public final Function0<Boolean> gl;
   @Nullable
   public final WorldLink gm;
   @Nullable
   public final Stance gn;
   @NotNull
   public final SearchProbe go;
   @Nullable
   public final Function1<SearchStats, Unit> gp;
   @Nullable
   public final LegSource gq;
   @Nullable
   public final Spine gr;
   @NotNull
   public final List<CellEdit> gs;
   public final int gt;
   public final int gu;
   public final boolean gv;
   @NotNull
   public HashSet<MovementId> gw;
   @NotNull
   public RouteState gx;
   @NotNull
   public final AttemptAccumulator gy;
   @NotNull
   public final ExpansionBudget gz;
   @NotNull
   public final Frontier gA;
   @NotNull
   public final Publications gB;
   @NotNull
   public final Incumbent gC;
   @NotNull
   public final ActionSet gD;
   @NotNull
   public final Annealing gE;
   @NotNull
   public final RoutePoints gF;
   @NotNull
   public final VisitIndex gG;
   @NotNull
   public final AnchorRollout gH;
   @Nullable
   public final RolloutCrew gI;
   @NotNull
   public final Certifier gJ;
   @NotNull
   public final Finisher gK;
   @NotNull
   public final Publisher gL;
   @NotNull
   public final StallRecovery gM;
   @NotNull
   public final MovementCatalog gN;
   @NotNull
   public final HashMap<Integer, GraftContext> gO;
   @Nullable
   public SpineGraft gP;
   public int gQ;
   public int gR;
   public int gS;
   public long gT;
   @Nullable
   public ValueAnchor3 gU;
   @Nullable
   public ValueAnchor3 gV;
   public int gW;
   public int gX;
   @NotNull
   public final ArrayDeque<ValueAnchor3> gY;
   public int gZ;
   @NotNull
   public SearchExit ha;
   @Nullable
   public List<AnchorRollout.PreparedRollout> hb;
   public boolean hc;
   @Nullable
   public Stance hd;
   @Nullable
   public long[] he;
   @Deprecated
   public static final int hf = 32;
   @Deprecated
   public static final int hg = 64;
   @Deprecated
   public static final long hh = 100L;
   @Deprecated
   public static final int hi = 2;
   @Deprecated
   public static final int hj = 8;
   @Deprecated
   public static final int hk = 3;
   @Deprecated
   public static final int hl = 5;
   @Deprecated
   public static final int hm = 12;
   @Deprecated
   public static final int hn = 4;
   @Deprecated
   public static final int ho = 6;
   @Deprecated
   public static final int hp = 8;

   public SearchLoop(
      @NotNull CoarseRoutePlan arg,
      @NotNull MovementCatalog arg2,
      @NotNull ValueField arg3,
      @NotNull MovementSimulationState arg4,
      @NotNull PlayerPhysicsProfile arg5,
      @NotNull SnapshotSimulationEnvironment arg6,
      @NotNull MotionConstraints arg7,
      @NotNull SearchConfig arg8,
      @Nullable Function2<? super MotionPlanResult.Success, ? super Boolean, Unit> function2,
      @NotNull ExecutionFeedback arg9,
      @NotNull SearchClock arg10,
      @NotNull Function0<Boolean> function0,
      @Nullable WorldLink arg11,
      @Nullable Stance arg12,
      @NotNull SearchProbe arg13,
      @Nullable Function1<? super SearchStats, Unit> function1,
      int i,
      @Nullable LegSource arg14,
      @Nullable Spine arg15,
      @NotNull List<CellEdit> list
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
      Intrinsics.checkNotNullParameter(function0, "");
      Intrinsics.checkNotNullParameter(arg13, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.gd = arg3;
      this.ge = arg4;
      this.gf = arg5;
      this.gg = arg6;
      this.gh = arg7;
      this.gi = arg8;
      this.gj = arg9;
      this.gk = arg10;
      this.gl = function0;
      this.gm = arg11;
      this.gn = arg12;
      this.go = arg13;
      this.gp = (Function1<SearchStats,Unit>)function1;
      this.gq = arg14;
      this.gr = arg15;
      this.gs = list;
      this.gt = RangesKt.coerceAtLeast(i, 1);
      this.gu = this.gt > 1 ? this.gt * 3 : 1;
      this.gv = this.gm != null;
      Iterable items = arg.getList();
      HashSet set3 = new HashSet();
      SearchLoop searchLoop = this;
      boolean flag = false;

      for (Object obj : items) {
         CoarseEdge coarseEdge = (CoarseEdge)obj;
         Collection coll = set3;
         boolean flag2 = false;
         coll.add(MovementId.compute(coarseEdge.getText()));
      }

      items = set3;
      set3 = new HashSet();
      searchLoop = searchLoop;
      flag = false;

      for (Object obj2 : items) {
         String str = ((MovementId)obj2).getText_16();
         boolean flag3 = false;
         if (!arg2.matches(str)) {
            set3.add(obj2);
         }
      }

      searchLoop.gw = set3;
      RouteState routeState = new RouteState(arg, this.gg);
      RouteState routeState2 = routeState;
      searchLoop = this;
      flag = false;
      if (this.gm != null) {
         Long longObj = this.gm.getLong();
         if (longObj != null) {
            long longVal = longObj.longValue();
            boolean flag4 = false;
            routeState2.apply(longVal);
         }
      }

      searchLoop.gx = routeState;
      this.gy = new AttemptAccumulator(this.go);
      this.gz = new ExpansionBudget(this.gi.getInt_15(), this.gk);
      this.gA = new Frontier(this.gd, this.gh, this.gi, this.gx.getMap(), this.gi.computeInt(arg));
      this.gB = new Publications(this.gj);
      this.gC = new Incumbent(this.gB, this.gA, this.gi, this.gj, this.gz);
      this.gD = new ActionSet(arg2, this.gd, this.gh, this.gi.get(), () -> matches(this));
      this.gE = new Annealing(this.gd, this.gA, this.gD, this.gz, this.gi.getDouble());
      this.gF = new RoutePoints(this.gg);
      this.gG = new VisitIndex(() -> computeAlt(this));
      this.gH = new AnchorRollout(arg2, this.gd, this.gh, this.gg, this.gf, this.gx, this.gy, this.go, this.gF, this.gG, () -> matchesAlt(this));
      this.gI = i > 1 ? new RolloutCrew(i - 1, this.gH) : null;
      this.gJ = new Certifier(this.ge, this.gf, this.gg, this.gl, this.gx, this.gy, this.gB);
      this.gK = new Finisher(this.gd, this.gg, this.gh, new RolloutGate(this.gf, this.gg, this.gh, this.gx), this.gy, this.gx, this.gF);
      this.gL = new Publisher(this.gi, this.gd, this.gA, this.gk, this.gB, function2, this.gz, this.gC, this.gK, this.gJ, this.go, this.gv);
      this.gM = new StallRecovery(this.gA, this.gB, this.gm);
      this.gN = arg2;
      this.gO = new HashMap<>();
      SearchLoop searchLoop2 = this;
      SpineGraft spineGraft;
      if (this.gr != null) {
         Spine spine = this.gr;
         searchLoop = this;
         boolean flag5 = false;
         spineGraft = new SpineGraft(spine.getListAlt(), idx -> this.compute(idx), this.gh.checkMain() && this.gh.checkCore());
         searchLoop2 = searchLoop;
      } else {
         spineGraft = null;
      }

      long[] longValArr = null;
      label68: {
         searchLoop2.gP = spineGraft;
         this.gR = -1;
         this.gS = -1;
         this.gT = -100L;
         this.gW = -1;
         this.gY = new ArrayDeque();
         this.ha = SearchExit.fW;
         this.hd = this.gq != null ? this.gq.getAlt() : null;
         searchLoop2 = this;
         if (this.gm != null) {
            long[] longValArr2 = this.gm.get();
            if (longValArr2 != null) {
               long[] longValArr3 = longValArr2;
               long[] longValArr4 = longValArr3;
               searchLoop = this;
               boolean flag6 = false;
               if (longValArr4.length != 0) {
                  this.gd.apply(this.compute(longValArr4));
               }

               searchLoop2 = searchLoop;
               longValArr = longValArr3;
               break label68;
            }
         }

         longValArr = null;
      }

      searchLoop2.he = longValArr;
   }

   public SearchLoop(
      CoarseRoutePlan arg,
      MovementCatalog arg2,
      ValueField arg3,
      MovementSimulationState arg4,
      PlayerPhysicsProfile arg5,
      SnapshotSimulationEnvironment arg6,
      MotionConstraints arg7,
      SearchConfig arg8,
      Function2 function2,
      ExecutionFeedback arg9,
      SearchClock arg10,
      Function0 function0,
      WorldLink arg11,
      Stance arg12,
      SearchProbe arg13,
      Function1 function1,
      int i,
      LegSource arg14,
      Spine arg15,
      List list,
      int j,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, arg4, arg5, arg6, arg7, ((j & 128) != 0 ? new SearchConfig(0, 0L, 0, 0, 0, 0, 0, 0, 0.0, 0, false, null, 4095, null) : arg8), ((j & 256) != 0 ? null : function2), ((j & 512) != 0 ? ExecutionFeedback.p.get() : arg9), ((j & 1024) != 0 ? new SystemSearchClock() : arg10), ((j & 2048) != 0 ? SearchLoop::checkNext : function0), ((j & 4096) != 0 ? null : arg11), ((j & 8192) != 0 ? null : arg12), ((j & 16384) != 0 ? SearchProbe.hG.get() : arg13), ((j & 32768) != 0 ? null : function1), ((j & 65536) != 0 ? 1 : i), ((j & 131072) != 0 ? null : arg14), ((j & 262144) != 0 ? null : arg15), ((j & 524288) != 0 ? CollectionsKt.emptyList() : list));
   }

   @NotNull
   public final MotionPlanResult getNext() {
      MotionPlanResult motionPlanResult;
      try {
         motionPlanResult = this.get();
      } finally {
         if (this.gI != null) {
            this.gI.update();
         }
      }

      return motionPlanResult;
   }

   public final MotionPlanResult get() {
      if ((Boolean)this.gl.invoke()) {
         return MotionPlanResult.Cancelled.bE;
      }

      if (!this.gw.isEmpty()) {
         return new MotionPlanResult.UnsupportedRoute(this.gw);
      }

      ValueAnchor3 valueAnchor3 = this.getMain();
      if (this.gv) {
         this.gL.applyNext(valueAnchor3);
      }

      if (this.gi.checkAlt()) {
         this.gE.checkCore();
      }

      Solution solution = this.gP != null ? this.gP.computeAlt(valueAnchor3) : null;
      if (solution != null) {
         this.gC.apply(solution);
      } else {
         this.applyCore(valueAnchor3);
      }

      this.applySub(valueAnchor3);

      while (true) {
         SearchExit searchExit = this.getSub();
         if (searchExit != null) {
            SearchExit searchExit2 = searchExit;
            boolean flag = false;
            Solution solution2 = this.gC.get();
            if (solution2 != null) {
               Solution solution3 = solution2;
               boolean flag2 = false;
               MotionPlanResult motionPlanResult = this.compute(solution3);
               if (motionPlanResult != null) {
                  return motionPlanResult;
               }
            }

            return this.compute(searchExit2);
         }

         if ((Boolean)this.gl.invoke()) {
            return MotionPlanResult.Cancelled.bE;
         }

         Integer numObj = this.gj.getInteger();
         if (numObj != null) {
            int num = numObj.intValue();
            boolean flag3 = false;
            MotionPlanResult motionPlanResult2 = this.computeAlt(num);
            if (motionPlanResult2 != null) {
               MotionPlanResult motionPlanResult3 = motionPlanResult2;
               boolean flag4 = false;
               return motionPlanResult3;
            }
         }

         this.update();
         if (!this.gA.checkExtra()) {
            Collection coll = this.hb;
            if (coll == null || coll.isEmpty()) {
               SearchExit searchExit3 = this.getAlt();
               if (searchExit3 != null) {
                  searchExit = searchExit3;
                  return this.compute(searchExit);
               }
               continue;
            }
         }

         List list2 = null;
         label102: {
            this.updateAlt();
            if (this.hb != null) {
               List list3 = this.hb;
               List list4 = list3;
               boolean flag5 = false;
               list2 = !list4.isEmpty() ? list3 : null;
               if (list2 != null) {
                  break label102;
               }
            }

            list2 = this.getList();
            if (list2 == null) {
               Solution solution4 = this.gC.getAlt();
               if (solution4 == null) {
                  String str = "Required value was null.";
                  throw new IllegalStateException(str.toString());
               }

               return this.compute(solution4);
            }
         }

         List list5 = list2;
         this.hb = null;
         this.apply(list5);
         if (this.hc) {
            Solution solution5 = this.gC.getAlt();
            if (solution5 == null) {
               String str2 = "Required value was null.";
               throw new IllegalStateException(str2.toString());
            }

            return this.compute(solution5);
         }
      }
   }

   public final void applySub(ValueAnchor3 arg) {
      Exploration exploration = this.gi.get();
      if (exploration != null) {
         Exploration exploration2 = exploration;
         if (this.gP != null) {
            SpineGraft spineGraft = this.gP;
            Iterable items = null;
            items = CollectionsKt.listOf(arg);
            int num = exploration2.getInt() + 1;

            for (int num2 = 0; num2 < num; num2++) {
               boolean flag = false;
               if ((Boolean)this.gl.invoke()) {
                  return;
               }

               List list2 = (List)items;
               boolean flag2 = false;
               List list3 = list2;
               ArrayList list4 = new ArrayList();
               boolean flag3 = false;

               for (Object obj : list3) {
                  ValueAnchor3 valueAnchor3 = (ValueAnchor3)obj;
                  boolean flag4 = false;
                  Iterable items2 = this.gD.computeList(valueAnchor3);
                  boolean flag5 = false;
                  Iterable items3 = items2;
                  ArrayList list5 = new ArrayList();
                  boolean flag6 = false;
                  Iterable items4 = items3;
                  boolean flag7 = false;

                  for (Object obj2 : items4) {
                     Object obj3 = obj2;
                     boolean flag8 = false;
                     TrajectoryDecision trajectoryDecision = (TrajectoryDecision)obj3;
                     boolean flag9 = false;
                     AnchorRollout.PreparedRollout preparedRollout = AnchorRollout.computeAlt(this.gH, valueAnchor3, trajectoryDecision, null, 4, null);
                     if (preparedRollout != null) {
                        AnchorRollout.PreparedRollout preparedRollout2 = preparedRollout;
                        boolean flag10 = false;
                        list5.add(preparedRollout2);
                     }
                  }

                  ArrayList list6 = list5;
                  CollectionsKt.addAll(list4, list6);
               }

               List list7 = list4;
               if (list7.isEmpty()) {
                  return;
               }

               if (list7.size() > 1 && this.gI != null) {
                  this.gI.apply(list7);
               } else {
                  list2 = list7;
                  flag2 = false;

                  for (Object obj4 : list2) {
                     AnchorRollout.PreparedRollout preparedRollout3 = (AnchorRollout.PreparedRollout)obj4;
                     boolean flag11 = false;
                     this.gH.apply(preparedRollout3);
                  }
               }

               list2 = new ArrayList();

               for (AnchorRollout.PreparedRollout preparedRollout4 : (Iterable<AnchorRollout.PreparedRollout>)list7) {
                  Outcome outcome = this.compute(preparedRollout4.getSub(), preparedRollout4.getCore(), this.gH.compute(preparedRollout4));
                  Outcome.Anchored anchored = outcome instanceof Outcome.Anchored ? (Outcome.Anchored)outcome : null;
                  if ((outcome instanceof Outcome.Anchored ? (Outcome.Anchored)outcome : null) != null) {
                     Outcome.Anchored anchored2 = anchored;
                     boolean flag12 = false;
                     list2.add(anchored2.get());
                  }
               }

               list3 = list2;
               boolean flag13 = false;
               Iterable items5 = list3;
               ArrayList list8 = new ArrayList();
               boolean flag14 = false;

               for (Object obj5 : items5) {
                  ValueAnchor3 valueAnchor32 = (ValueAnchor3)obj5;
                  boolean flag15 = false;
                  Integer numObj = spineGraft.computeInteger(valueAnchor32);
                  if ((numObj != null ? numObj : Integer.MIN_VALUE) > 0) {
                     list8.add(obj5);
                  }
               }

               list3 = list8;
               boolean flag16 = false;
               List list9 = CollectionsKt.sortedWith(list3, new SearchLoop$Part(spineGraft));
               Iterable items6 = list2;
               flag3 = false;
               Iterable items7 = items6;
               ArrayList list10 = new ArrayList();
               boolean flag17 = false;

               for (Object obj6 : items7) {
                  ValueAnchor3 valueAnchor33 = (ValueAnchor3)obj6;
                  boolean flag18 = false;
                  Integer numObj2 = spineGraft.computeInteger(valueAnchor33);
                  if ((numObj2 != null ? numObj2 : Integer.MIN_VALUE) <= 0) {
                     list10.add(obj6);
                  }
               }

               items6 = list10;
               flag3 = false;
               list3 = CollectionsKt.sortedWith(items6, new SearchLoop$Part2(this));
               items = CollectionsKt.plus(CollectionsKt.take(this.computeList(list9, 6), 12), CollectionsKt.take(this.computeList(list3, 6), 4));
            }
         }
      }
   }

   public final List<ValueAnchor3> computeList(List<ValueAnchor3> list, int i) {
      LinkedHashMap map = new LinkedHashMap();
      Iterable items = list;
      boolean flag = false;

      for (Object obj : items) {
         ValueAnchor3 valueAnchor3 = (ValueAnchor3)obj;
         boolean flag2 = false;
         Map map2 = map;
         Stance stance = valueAnchor3.getMain();
         boolean flag3 = false;
         Object obj2 = map2.get(stance);
         Object obj3;
         if (obj2 == null) {
            boolean flag4 = false;
            List list2 = new ArrayList();
            map2.put(stance, list2);
            obj3 = list2;
         } else {
            obj3 = obj2;
         }

         ((Collection)obj3).add(valueAnchor3);
      }

      Iterable items2 = map.values();
      Intrinsics.checkNotNullExpressionValue(items2, "");
      items = items2;
      flag = false;
      Iterable items3 = items;
      ArrayList list3 = new ArrayList();
      boolean flag5 = false;

      for (Object obj4 : items3) {
         List list4 = (List)obj4;
         boolean flag6 = false;
         if (list4.size() <= i) {
            Intrinsics.checkNotNull(list4);
            items2 = list4;
         } else {
            Intrinsics.checkNotNull(list4);
            items2 = list4;
            Function1[] fnArr = new Function1[]{item -> computeComparable((ValueAnchor3)item), item -> computeComparableAlt((ValueAnchor3)item)};
            List list5 = CollectionsKt.sortedWith(items2, ComparisonsKt.compareBy(fnArr));
            ArrayList list6 = new ArrayList(i);

            for (int num = 0; num < i; num++) {
               int num2 = num;
               int num3 = num2;
               ArrayList list7 = list6;
               boolean flag7 = false;
               list7.add((ValueAnchor3)list5.get(num3 * (list5.size() - 1) / (i - 1)));
            }

            items2 = list6;
         }

         Iterable items4 = items2;
         CollectionsKt.addAll(list3, items4);
      }

      return list3;
   }

   public final ValueAnchor3 getMain() {
      Stance stance = MovementSimulationState2.compute(this.gd.get(), this.ge);
      Stance stance2;
      if (this.gd.matches(stance)) {
         stance2 = stance;
      } else {
         label84: {
            stance2 = MovementSimulationState2.computeAlt(this.ge);
            if (stance2 != null) {
               Stance stance3 = stance2;
               Stance stance4 = stance3;
               boolean flag = false;
               stance2 = this.gd.matches(stance4) && MovementSimulationState2.matches(this.gd.get(), stance4, this.ge) ? stance3 : null;
               if (stance2 != null) {
                  break label84;
               }
            }

            List list2 = MovementSimulationState2.computeList(this.ge);
            boolean flag2 = false;
            List list3 = this.ge.checkNext() ? list2 : null;
            if (list3 == null) {
               stance2 = null;
            } else {
               Iterable items = list3;
               boolean flag3 = false;
               Iterator iter = items.iterator();

               while (true) {
                  if (!iter.hasNext()) {
                     stance2 = null;
                     break;
                  }

                  Object obj = iter.next();
                  Stance stance5 = (Stance)obj;
                  boolean flag4 = false;
                  if (this.gd.matchesAlt(stance5) && this.gd.matches(stance5)) {
                     stance2 = (Stance)obj;
                     break;
                  }
               }

               stance2 = stance2;
            }

            if (stance2 == null) {
               stance2 = stance;
            }
         }
      }

      Stance stance6 = stance2;
      ValueAnchor3 valueAnchor3 = new ValueAnchor3(this.ge, stance6, 0, 0, 0, null, CollectionsKt.emptyList(), null, null, 0, null, this.gs, 1920, null);
      Exploration exploration = this.gi.get();
      if (exploration != null) {
         TrajectoryDecision trajectoryDecision = exploration.getAlt();
         if (trajectoryDecision != null) {
            TrajectoryDecision trajectoryDecision2 = trajectoryDecision;
            boolean flag5 = false;
            valueAnchor3.matches(trajectoryDecision2);
         }
      }

      this.gA.apply(valueAnchor3, (Integer)null);
      this.gE.apply(stance6);
      return valueAnchor3;
   }

   public final SearchExit getSub() {
      return this.gA.checkAlt()
            && !this.gA.checkNext()
            && !this.gE.checkExtra()
            && !this.check_10()
            && !this.checkCore()
            && !this.checkSub()
            && !this.checkExt()
            && !this.check_11()
         ? SearchExit.fX
         : (this.gz.check() && !this.checkExtra() && !this.checkExt() && !this.checkEx() ? SearchExit.fW : null);
   }

   public final boolean checkExtra() {
      return this.gC.check() && this.gj.getInteger() != null;
   }

   public final boolean checkCore() {
      return this.gm != null && !this.check();
   }

   public final boolean checkExt() {
      return this.gv && this.gC.getAlt() != null && this.check();
   }

   public final boolean checkMain() {
      if (!this.checkExt()) {
         return false;
      }

      Solution solution = this.gC.getAlt();
      if (solution == null) {
         String str = "Required value was null.";
         throw new IllegalStateException(str.toString());
      }

      Solution solution2 = solution;
      if (!this.gC.check() && this.gC.matchesAlt(solution2) && this.gL.compute(solution2) != null) {
         return false;
      }

      Integer numObj = this.gj.getInteger();
      int num = numObj != null ? numObj : -1;
      if (num != this.gW) {
         this.gW = num;
         this.gX = 0;
      }

      int num2 = this.gX++;
      if (num2 >= 5) {
         return false;
      }

      this.matches(true);
      this.updateNext();
      return true;
   }

   public final boolean matches(boolean bl) {
      if (this.gm == null) {
         return false;
      }

      WorldLink worldLink = this.gm;
      this.gk.apply(200L);
      return (!bl || !this.gk.check()) && worldLink.matches(200L);
   }

   public static boolean matches(SearchLoop arg, boolean bl, int i, Object object) {
      if ((i & 1) != 0) {
         bl = false;
      }

      return arg.matches(bl);
   }

   public final boolean check_10() {
      return !this.gC.checkNext() && this.gM.checkAlt();
   }

   public final MotionPlanResult computeAlt(int i) {
      this.gA.apply(this.gB);
      this.updateCore();
      this.gE.updateNext();
      this.gC.update();
      Solution solution = this.gC.get();
      if (solution != null) {
         Solution solution2 = solution;
         boolean flag = false;
         if (i >= solution2.getIntNext() - 2) {
            return this.compute(solution2);
         }
      }

      solution = this.gC.getAlt();
      if (solution != null) {
         Solution solution3 = solution;
         boolean flag2 = false;
         if (this.check() && this.gC.matchesAlt(solution3)) {
            ValueAnchor3 valueAnchor3 = this.gB.getAlt();
            Integer numObj = valueAnchor3 != null ? valueAnchor3.getInt() : null;
            boolean flag3 = numObj != null && numObj - i <= this.gi.getIntAux();
            boolean flag4 = flag3 && this.gB.matches(solution3.getAlt());
            if (this.gC.matches(solution3) || flag4) {
               solution = this.gL.compute(solution3);
               if (solution != null) {
                  Solution solution4 = solution;
                  boolean flag5 = false;
                  return this.compute(solution4);
               }
            }
         }
      }

      ValueAnchor3 valueAnchor32 = this.gB.getAlt();
      if (valueAnchor32 == null) {
         return null;
      }

      ValueAnchor3 valueAnchor33 = valueAnchor32;
      boolean flag6 = valueAnchor33.getInt() - i <= this.gi.getIntMain();
      if (!flag6) {
         this.gz.update();
      }

      Publisher publisher = this.gL;
      Solution solution5 = this.gC.getAlt();
      boolean flag7 = publisher.matches(flag6, solution5 != null ? solution5.getAlt() : null);
      if (!flag7 && flag6) {
         Solution solution6 = this.gC.getAlt();
         if (solution6 != null) {
            Solution solution7 = solution6;
            Solution solution8 = solution7;
            boolean flag8 = false;
            Solution solution9 = this.check() && this.gC.matchesAlt(solution8) ? solution7 : null;
            if (solution9 != null) {
               solution8 = solution9;
               flag8 = false;
               solution = this.gL.compute(solution8);
               if (solution != null) {
                  Solution solution10 = solution;
                  boolean flag9 = false;
                  return this.compute(solution10);
               }
            }
         }
      }

      return null;
   }

   public final void update() {
      if (this.gB.getAlt() != this.gU) {
         this.gU = this.gB.getAlt();
         this.gM.updateNext();
         this.gz.update();
      }

      if (this.gB.getAlt() == null) {
         this.gL.updateNext();
      }

      if (this.gB.getAlt() == null && this.gA.checkSub()) {
         Publisher.matches(this.gL, false, null, 2, null);
      }

      if (this.gB.getAlt() == null) {
         Solution solution = this.gC.getAlt();
         if (solution != null) {
            Solution solution2 = solution;
            boolean flag = false;
            this.gL.apply(solution2, this.check());
         }
      }
   }

   public final SearchExit getAlt() {
      if (this.gM.checkNext()) {
         if (matches(this, false, 1, null)) {
            this.updateNext();
            this.gA.updateNext();
            this.gM.apply(this.gA.checkExtra());
         }

         return null;
      } else {
         if (this.gE.checkAlt()) {
            return null;
         }

         if (!this.gA.checkSub() && !this.gA.checkNext() && this.checkEx()) {
            return null;
         }

         if (!this.check() && this.gM.check()) {
            matches(this, false, 1, null);
            this.updateNext();
            this.gA.updateNext();
            return null;
         }

         if (this.gA.check()) {
            return null;
         }

         ValueAnchor3 valueAnchor3;
         label85: {
            Solution solution = this.gC.getAlt();
            if (solution != null) {
               Solution solution2 = solution;
               Solution solution3 = solution2;
               boolean flag = false;
               Solution solution4 = !this.gC.matchesAlt(solution3) ? solution2 : null;
               if (solution4 != null) {
                  valueAnchor3 = solution4.getAlt();
                  break label85;
               }
            }

            valueAnchor3 = null;
         }

         ValueAnchor3 valueAnchor32 = valueAnchor3;
         if (!this.gA.checkSub() && valueAnchor32 == null) {
            SearchExit searchExit = SearchExit.fY;
            boolean flag2 = false;
            return !this.checkSub() && !this.checkMain() && !this.check_11() ? searchExit : null;
         }

         if (this.gL.matches(true, valueAnchor32)) {
            return null;
         }

         SearchExit searchExit2 = SearchExit.fZ;
         boolean flag3 = false;
         return !this.checkMain() && !this.check_11() ? searchExit2 : null;
      }
   }

   public final boolean check_11() {
      if (this.gC.getAlt() == null && this.gE.checkCore()) {
         this.gM.update();
         return true;
      } else {
         return false;
      }
   }

   public final void updateAlt() {
      if (this.gz.getIntAlt() / 64 != this.gR) {
         this.gR = this.gz.getIntAlt() / 64;
         this.updateNext();
      }

      if (this.gz.getIntAlt() / 32 != this.gS) {
         this.gS = this.gz.getIntAlt() / 32;
         this.updateSub();
         this.updateExtra();
      }
   }

   public final List<AnchorRollout.PreparedRollout> getList() {
      ArrayList list2 = new ArrayList(this.gu);

      while (list2.size() < this.gu) {
         Frontier.OpenEntry openEntry = this.gA.get();
         if (openEntry == null) {
            break;
         }

         Frontier.OpenEntry openEntry2 = openEntry;
         switch (this.compute(openEntry2)) {
            case hr:
               break;
            case hs:
               return null;
            case hq:
               ValueAnchor3 valueAnchor3 = openEntry2.get();
               this.applyNext(valueAnchor3);
               TrajectoryDecision trajectoryDecision = this.gE.compute(valueAnchor3);
               if (trajectoryDecision == null) {
                  this.gE.apply(valueAnchor3);
               } else {
                  this.gz.updateAlt();
                  this.gE.updateAlt();
                  AnchorRollout.PreparedRollout preparedRollout = AnchorRollout.computeAlt(this.gH, valueAnchor3, trajectoryDecision, null, 4, null);
                  if (preparedRollout == null) {
                     this.compute(valueAnchor3, trajectoryDecision, new Outcome.Rejected(new TrajectoryDiagnostic.NoStop(0, 0.0, valueAnchor3.getDouble())));
                     this.applyAlt(valueAnchor3);
                  } else {
                     list2.add(preparedRollout);
                  }
               }
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }
      }

      return list2;
   }

   public final SearchLoop.Verdict compute(Frontier.OpenEntry arg) {
      ValueAnchor3 valueAnchor3 = arg.get();
      if (!this.gB.matchesAlt(valueAnchor3)) {
         return SearchLoop.Verdict.hr;
      } else if (valueAnchor3.getInt() >= this.gA.getInt() && this.gd.computeDouble(valueAnchor3.getMain()) > CoreComponent9.getDouble()) {
         this.gA.apply(arg);
         return SearchLoop.Verdict.hr;
      } else {
         Solution solution = this.gC.getAlt();
         if (solution == null) {
            return SearchLoop.Verdict.hq;
         } else {
            Solution solution2 = solution;
            if (!this.check() && this.gr == null) {
               return SearchLoop.Verdict.hq;
            } else {
               boolean flag = !this.gv && this.gC.matchesAlt(solution2) && this.gC.matches(solution2);
               if (arg.getDoubleAlt() >= solution2.getInt()) {
                  return flag ? SearchLoop.Verdict.hs : SearchLoop.Verdict.hr;
               } else {
                  return flag && this.gC.checkAlt() ? SearchLoop.Verdict.hs : SearchLoop.Verdict.hq;
               }
            }
         }
      }
   }

   public final void applyNext(ValueAnchor3 arg) {
      double dVal = this.gd.computeDouble(arg.getMain());
      if (dVal <= CoreComponent9.getDouble() && this.gA.matches(arg)) {
         Solution solution = this.gC.getAlt();
         boolean flag = false;
         if (solution == null || arg.getInt() + dVal < solution.getIntNext()) {
            this.applyExtra(arg);
         }
      }
   }

   public final void applyExtra(ValueAnchor3 arg) {
      if (!this.checkAux()) {
         Solution solution = this.gK.computeSub(arg);
         if (solution != null) {
            Solution solution2 = solution;
            Incumbent incumbent = this.gC;
            Solution solution3 = solution2;
            boolean flag = false;
            incumbent.apply(solution3);
         }
      }
   }

   public final void apply(List<AnchorRollout.PreparedRollout> list) {
      if (list.size() > 1 && this.gI != null) {
         RolloutCrew.Round round = this.gI.compute(list);
         List list2 = this.getList();
         if (list2 == null) {
            this.hc = true;
         } else {
            this.hb = list2;
         }

         this.gI.applyAlt(round);
      } else {
         Iterable items = list;
         boolean flag = false;

         for (Object obj : items) {
            AnchorRollout.PreparedRollout preparedRollout = (AnchorRollout.PreparedRollout)obj;
            boolean flag2 = false;
            this.gH.apply(preparedRollout);
         }
      }

      for (AnchorRollout.PreparedRollout preparedRollout2 : list) {
         if (this.gA.matches(preparedRollout2.getSub())) {
            Outcome outcome = this.gH.compute(preparedRollout2);
            this.compute(preparedRollout2.getSub(), preparedRollout2.getCore(), outcome);
            this.applyAlt(preparedRollout2.getSub());
         }
      }
   }

   public final MotionPlanResult compute(SearchExit arg) {
      this.ha = arg;
      Solution solution = this.gC.getAlt();
      if (solution == null) {
         solution = this.gC.getNext();
         if (solution != null) {
            Solution solution2 = solution;
            boolean flag = false;
            return this.compute(solution2);
         }

         int num = this.gy.getInt();
         PlanAttempt planAttempt = this.gy.get();
         Stance stance = (Stance)CollectionsKt.getOrNull(this.gx.get().getListAlt(), this.gA.getIntExtra());
         SearchStats searchStats = this.getExtra();
         SearchStats searchStats2 = searchStats;
         Stance stance2 = stance;
         PlanAttempt planAttempt2 = planAttempt;
         int num2 = num;
         boolean flag2 = false;
         if (this.gp != null) {
            this.gp.invoke(searchStats2);
         }

         Unit unit = Unit.INSTANCE;
         SearchStats searchStats3 = searchStats;
         Stance stance3 = stance2;
         PlanAttempt planAttempt3 = planAttempt2;
         int num3 = num2;
         return new MotionPlanResult.NoSafeStop(num3, planAttempt3, stance3, searchStats3);
      } else {
         Solution solution3 = solution;
         boolean flag3 = false;
         ValueAnchor3 valueAnchor3 = this.gB.getAlt();
         int num4 = valueAnchor3 != null ? valueAnchor3.getInt() : -1;

         while (!this.gC.matchesAlt(solution3) && this.gL.matches(true, solution3.getAlt())) {
            valueAnchor3 = this.gB.getAlt();
            int num5 = valueAnchor3 != null ? valueAnchor3.getInt() : -1;
            if (num5 <= num4) {
               break;
            }

            num4 = num5;
         }

         return this.compute(solution3);
      }
   }

   public final void applyAlt(ValueAnchor3 arg) {
      Double dObj = this.gE.computeDouble(arg);
      if (dObj != null) {
         arg.applyNext(dObj);
         this.gA.apply(arg);
      } else {
         this.gE.apply(arg);
      }
   }

   public final Outcome compute(ValueAnchor3 arg, TrajectoryDecision arg2, Outcome arg3) {
      Outcome outcome;
      if (arg3 instanceof Outcome.Blocked) {
         this.gA.apply(arg, arg2);
         boolean flag = this.gm != null ? this.gm.matches(((Outcome.Blocked)arg3).getAlt().getIntMain(), ((Outcome.Blocked)arg3).getAlt().getIntNext()) : true;
         this.go.apply(((Outcome.Blocked)arg3).getInt(), ((Outcome.Blocked)arg3).getAlt(), flag, arg.getMain(), arg2.getTextAlt());
         outcome = flag
            ? new Outcome.Rejected(new TrajectoryDiagnostic.UnknownTerrain(((Outcome.Blocked)arg3).getInt(), ((Outcome.Blocked)arg3).getAlt()))
            : arg3;
      } else {
         outcome = arg3;
      }

      Outcome outcome2 = outcome;
      TrajectoryDiagnostic trajectoryDiagnostic = (outcome2 instanceof Outcome.Rejected ? (Outcome.Rejected)outcome2 : null) != null
         ? (outcome2 instanceof Outcome.Rejected ? (Outcome.Rejected)outcome2 : null).getAlt()
         : null;
      this.go.apply(arg.getMain(), arg2, trajectoryDiagnostic);
      Outcome outcome3 = outcome2;
      if (outcome3 instanceof Outcome.Anchored) {
         ValueAnchor3 valueAnchor3 = ((Outcome.Anchored)outcome2).get();
         this.gE.apply(valueAnchor3.getMain());
         boolean flag2 = Intrinsics.areEqual(valueAnchor3.getMain(), this.gx.getNext()) && MovementSimulationState2.matches(valueAnchor3.getAlt(), this.gx.getNext());
         CoarseRoutePlan coarseRoutePlan = flag2 ? (this.gq != null ? this.gq.compute(this.gx.getNext()) : null) : null;
         if (coarseRoutePlan != null) {
            this.apply(valueAnchor3, coarseRoutePlan);
         } else {
            if (flag2) {
               this.applyMain(valueAnchor3);
            }

            Frontier frontier = this.gA;
            Solution solution = this.gC.getAlt();
            frontier.apply(valueAnchor3, solution != null ? solution.getInt() : null);
            if (this.gP != null) {
               Solution solution2 = this.gP.computeNext(valueAnchor3);
               if (solution2 != null) {
                  Solution solution3 = solution2;
                  Incumbent incumbent = this.gC;
                  Solution solution4 = solution3;
                  boolean flag3 = false;
                  incumbent.apply(solution4);
               }
            }
         }

         this.gL.applyAlt(valueAnchor3);
      } else if (outcome3 instanceof Outcome.Arrived) {
         if (!this.checkAux()) {
            this.gC.apply(new Solution(arg, ((Outcome.Arrived)outcome2).getListAlt(), this.gh.checkMain() && this.gh.checkCore()));
         }
      } else if (!(outcome3 instanceof Outcome.Blocked)) {
         if (!(outcome3 instanceof Outcome.Rejected)) {
            throw new NoWhenBranchMatchedException();
         }

         if (arg2.checkNext()) {
            Integer numObj = MovementSimulationState2.computeInteger(((Outcome.Rejected)outcome2).getAlt());
            if (numObj != null) {
               int num = numObj.intValue();
               boolean flag4 = false;
               Integer numObj2 = arg.getInteger();
               arg.applyAlt(numObj2 != null ? Integer.valueOf(RangesKt.coerceAtMost(numObj2.intValue(), num)) : Integer.valueOf(num));
            }
         }
      }

      return outcome2;
   }

   public final GraftContext compute(int i) {
      Map map = this.gO;
      Integer numObj = i;
      boolean flag = false;
      Object obj = map.get(numObj);
      Object obj2;
      if (obj == null) {
         boolean flag2 = false;
         if (this.gr == null) {
            String str = "Required value was null.";
            throw new IllegalStateException(str.toString());
         }

         List list2 = this.gr.getList();
         PlanLeg planLeg = (PlanLeg)list2.get(i);
         RouteState routeState = new RouteState(planLeg.get(), this.gg);
         AnchorRollout anchorRollout = new AnchorRollout(this.gN, planLeg.getAlt(), this.gh, this.gg, this.gf, routeState, this.gy, this.go, this.gF, null, () -> matches(this));
         ActionSet actionSet = new ActionSet(this.gN, planLeg.getAlt(), this.gh, this.gi.get(), () -> matches(this));
         Finisher finisher = i == CollectionsKt.getLastIndex(list2)
            ? new Finisher(planLeg.getAlt(), this.gg, this.gh, new RolloutGate(this.gf, this.gg, this.gh, routeState), this.gy, routeState, this.gF)
            : null;
         Function3 function3 = (anchor, decision, list) -> compute(this, anchorRollout, (ValueAnchor3)anchor, (TrajectoryDecision)decision, (List)list);
         Function2 fn2 = (anchor, list) -> compute(this, planLeg, (ValueAnchor3)anchor, (List)list);
         Function1 fn = anchor -> compute(actionSet, this, (ValueAnchor3)anchor);
         Function1 fn3;
         if (finisher != null) {
            Finisher finisher2 = finisher;
            Function1 fn4 = fn;
            Function2 fn22 = fn2;
            Function3 function32 = function3;
            boolean flag3 = false;
            Function1 fn5 = anchor -> compute(finisher2, (ValueAnchor3)anchor);
            function3 = function32;
            fn2 = fn22;
            fn = fn4;
            fn3 = fn5;
         } else {
            fn3 = null;
         }

         Function1 fn6 = fn3;
         Function1 fn7 = fn;
         Function2 fn23 = fn2;
         Function3 function33 = function3;
         GraftContext graftContext = new GraftContext(function33, fn23, fn7, fn6);
         map.put(numObj, graftContext);
         obj2 = graftContext;
      } else {
         obj2 = obj;
      }

      return (GraftContext)obj2;
   }

   public final ValueAnchor3 compute(ValueAnchor3 arg, List<MovementSimulationInput> list, ValueField arg2) {
      if (list.isEmpty()) {
         return arg;
      }

      TrajectoryRollout trajectoryRollout = TrajectoryRolloutEngine.compute(
         TrajectoryRolloutEngine.REF, arg.getAlt(), this.gf, arg.compute(this.gg), new InputTape(list), list.size(), null, null, 96, null
      );
      if (trajectoryRollout.check() && trajectoryRollout.getListNext().size() == list.size()) {
         Stance stance;
         int num;
         int num2;
         int num3;
         List list2;
         MovementSimulationState movementSimulationState;
         ValueAnchor3 valueAnchor3;
         List list3;
         Object obj;
         Object obj2;
         byte byteVal;
         Object obj3;
         label26: {
            MovementSimulationState movementSimulationState2 = ((SimulatedTrajectoryFrame)CollectionsKt.last(trajectoryRollout.getListNext())).getAlt();
            stance = MovementSimulationState2.compute(arg2.get(), movementSimulationState2);
            num = arg.getInt() + list.size();
            num2 = arg.getIntEx() + MovementSimulationState2.computeIntAlt(arg.getAlt(), trajectoryRollout.getListNext());
            num3 = arg.getIntAlt() + MovementSimulationState2.computeInt((MovementSimulationInput)CollectionsKt.lastOrNull(arg.getList()), trajectoryRollout.getListNext());
            List list4 = trajectoryRollout.computeList(list.size());
            List list5 = list4;
            Object obj4 = null;
            byte byteVal2 = 0;
            Object obj5 = null;
            Object obj6 = null;
            List list6 = list;
            ValueAnchor3 valueAnchor32 = arg;
            int num4 = num3;
            int num5 = num2;
            int num6 = num;
            Stance stance2 = stance;
            MovementSimulationState movementSimulationState3 = movementSimulationState2;
            boolean flag = false;
            boolean flag2 = !list5.isEmpty();
            movementSimulationState = movementSimulationState3;
            stance = stance2;
            num = num6;
            num2 = num5;
            num3 = num4;
            valueAnchor3 = valueAnchor32;
            list3 = list6;
            obj = obj6;
            obj2 = obj5;
            byteVal = byteVal2;
            obj3 = obj4;
            list2 = flag2 ? list4 : null;
            if ((flag2 ? list4 : null) != null) {
               List list7 = list2;
               obj4 = obj4;
               byteVal2 = byteVal2;
               obj5 = obj5;
               obj6 = obj6;
               list6 = list6;
               valueAnchor32 = valueAnchor32;
               num4 = num4;
               num5 = num5;
               num6 = num6;
               stance2 = stance2;
               movementSimulationState3 = movementSimulationState3;
               boolean flag3 = false;
               List list8 = CollectionsKt.plus(arg.getListSub(), list7);
               movementSimulationState = movementSimulationState3;
               stance = stance2;
               num = num6;
               num2 = num5;
               num3 = num4;
               valueAnchor3 = valueAnchor32;
               list3 = list6;
               obj = obj6;
               obj2 = obj5;
               byteVal = byteVal2;
               obj3 = obj4;
               list2 = list8;
               if (list8 != null) {
                  break label26;
               }
            }

            list2 = arg.getListSub();
         }

         Object obj7 = null;
         short shortVal = 1920;
         List list9 = list2;
         Object obj8 = obj3;
         byte byteVal3 = byteVal;
         Object obj9 = obj2;
         Object obj10 = obj;
         List list10 = list3;
         ValueAnchor3 valueAnchor33 = valueAnchor3;
         int num7 = num3;
         int num8 = num2;
         int num9 = num;
         Stance stance3 = stance;
         MovementSimulationState movementSimulationState4 = movementSimulationState;
         return new ValueAnchor3(
            movementSimulationState4,
            stance3,
            num9,
            num8,
            num7,
            valueAnchor33,
            list10,
            (TrajectoryDecision)obj10,
            (List)obj9,
            byteVal3,
            (List)obj8,
            list9,
            shortVal,
            (DefaultConstructorMarker)obj7
         );
      } else {
         return null;
      }
   }

   public final void applyMain(ValueAnchor3 arg) {
      if (this.gh.checkAlt()) {
         Solution solution = this.gK.compute(arg, this.gh.getDoubleAux());
         if (solution != null) {
            Solution solution2 = solution;
            Incumbent incumbent = this.gC;
            Solution solution3 = solution2;
            boolean flag = false;
            incumbent.apply(solution3);
         }
      } else if (this.gC.getAlt() == null && !this.gC.matches(arg.getInt())) {
         Solution solution4 = this.gK.compute(arg, this.gh.getDoubleCore());
         if (solution4 != null) {
            Solution solution5 = solution4;
            Incumbent incumbent2 = this.gC;
            Solution solution6 = solution5;
            boolean flag2 = false;
            incumbent2.applyNext(solution6);
         }
      }
   }

   public final void applyCore(ValueAnchor3 arg) {
      ValueAnchor3 valueAnchor3 = arg;
      int num = 0;
      int num2 = (this.gx.get().getListAlt().size() + 4) * 8 * 2;

      while (num < num2 && !this.gl.invoke()) {
         double dVal = this.gd.computeDouble(valueAnchor3.getMain());
         if (!(Math.abs(dVal) <= Double.MAX_VALUE)) {
            break;
         }

         if (dVal <= CoreComponent9.getDouble()) {
            this.applyExtra(valueAnchor3);
            if (valueAnchor3.check()) {
               break;
            }
         }

         ValueAnchor3 valueAnchor32 = null;
         int num3 = 0;

         while (num3 < 8) {
            TrajectoryDecision trajectoryDecision = this.gE.compute(valueAnchor3);
            if (trajectoryDecision == null) {
               break;
            }

            TrajectoryDecision trajectoryDecision2 = trajectoryDecision;
            num3++;
            num++;
            this.gz.updateAlt();
            Outcome outcome = this.compute(valueAnchor3, trajectoryDecision2, AnchorRollout.compute(this.gH, valueAnchor3, trajectoryDecision2, null, 4, null));
            if (outcome instanceof Outcome.Blocked) {
               break;
            }

            if (outcome instanceof Outcome.Anchored) {
               valueAnchor32 = ((Outcome.Anchored)outcome).get();
               break;
            }
         }

         if (valueAnchor32 == null) {
            break;
         }

         valueAnchor3 = valueAnchor32;
      }
   }

   public final void updateNext() {
      ValueAnchor3 valueAnchor3 = this.gA.getAlt();
      if (valueAnchor3 != null) {
         ValueAnchor3 valueAnchor32 = valueAnchor3;
         this.updateAux();
         if (this.gm != null) {
            WorldSyncResult worldSyncResult = this.gm.compute(this.gx.get(), valueAnchor32);
            if (worldSyncResult != null) {
               WorldSyncResult worldSyncResult2 = worldSyncResult;
               Long longObj = worldSyncResult2.getLong();
               if (longObj != null) {
                  Long longObj2 = longObj;
                  RouteState routeState = this.gx;
                  long longVal = longObj2.longValue();
                  boolean flag = false;
                  routeState.apply(longVal);
               }

               if (!worldSyncResult2.getSetNext().isEmpty() || !worldSyncResult2.getSetMain().isEmpty()) {
                  Certifier certifier = this.gJ;
                  Set set3 = worldSyncResult2.getSetNext();
                  Set set4 = worldSyncResult2.getSetMain();
                  Integer numObj = this.gB.getInteger();
                  certifier.apply(set3, set4, numObj != null ? numObj : 0);
               }

               this.apply(worldSyncResult2.getSetNext(), worldSyncResult2.getSetMain());
               WorldSyncResult worldSyncResult3 = worldSyncResult2;
               if (Intrinsics.areEqual(worldSyncResult3, WorldSyncResult.Quiet.kM)) {
                  return;
               }

               if (worldSyncResult3 instanceof WorldSyncResult.Woken) {
                  if (this.gA.checkNext()) {
                     this.gK.update();
                     this.gA.updateNext();
                  }
               } else {
                  if (!(worldSyncResult3 instanceof WorldSyncResult.Changed)) {
                     throw new NoWhenBranchMatchedException();
                  }

                  this.gK.update();
                  this.gL.update();
                  CoarseRoutePlan coarseRoutePlan = ((WorldSyncResult.Changed)worldSyncResult2).get();
                  Stance stance = this.gq != null ? this.gq.getAlt() : null;
                  if (coarseRoutePlan != null && stance != null && !Intrinsics.areEqual(stance, this.hd) && Intrinsics.areEqual(coarseRoutePlan.get(), stance)) {
                     this.hd = stance;
                     this.gx.apply(coarseRoutePlan);
                     this.updateMain();
                  } else if (coarseRoutePlan != null
                     && (!Intrinsics.areEqual(coarseRoutePlan.getListAlt(), this.gx.get().getListAlt()) || !Intrinsics.areEqual(coarseRoutePlan.get(), this.gx.get().get()))) {
                     if (!Intrinsics.areEqual(coarseRoutePlan.get(), this.gx.get().get())) {
                        this.gC.updateAlt();
                     }

                     this.gx.apply(coarseRoutePlan);
                     this.gA.apply(this.gx.getMap());
                  } else {
                     this.gA.updateAlt();
                  }

                  this.gA.updateNext();
               }

               return;
            }
         }
      }
   }

   public final void updateMain() {
      this.gC.updateAlt();
      this.gL.updateAlt();
      ValueAnchor3 valueAnchor3 = this.gB.get();
      if (valueAnchor3 != null) {
         this.gA.applyMain(valueAnchor3);
         this.gA.applyAlt(valueAnchor3);
         this.updateCore();
         this.apply(valueAnchor3.getMain());
      }

      this.gA.apply(this.gx.getMap());
   }

   public final void updateAux() {
      if (this.gm != null) {
         long[] longValArr = this.gm.get();
         if (longValArr != null) {
            long[] longValArr2 = longValArr;
            long[] longValArr3 = this.he;
            if (longValArr2 != longValArr3) {
               this.he = longValArr2;
               this.gd.apply(this.compute(longValArr2));
               LongOpenHashSet longOpenHashSet;
               if (longValArr3 != null) {
                  long[] longValArr4 = longValArr3;
                  boolean flag = false;
                  longOpenHashSet = new LongOpenHashSet(longValArr4);
               } else {
                  longOpenHashSet = null;
               }

               LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
               long[] longValArr5 = longValArr2;
               boolean flag2 = false;
               long[] longValArr6 = longValArr5;
               ArrayList list2 = new ArrayList();
               boolean flag3 = false;
               int num = 0;

               for (int num2 = longValArr6.length; num < num2; num++) {
                  long longVal = longValArr6[num];
                  long longVal2 = longVal;
                  boolean flag4 = false;
                  if (longOpenHashSet2 != null ? !longOpenHashSet2.contains(longVal2) : true) {
                     list2.add(longVal);
                  }
               }

               ArrayList list3 = list2;
               flag2 = false;
               Iterable items = list3;
               list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
               flag3 = false;

               for (Object obj : items) {
                  long longVal3 = ((Number)obj).longValue();
                  ArrayList list4 = list2;
                  boolean flag5 = false;
                  list4.add(new VoxelPos(BlockPos.unpackLongX(longVal3), BlockPos.unpackLongY(longVal3), BlockPos.unpackLongZ(longVal3)));
               }

               List list5 = list2;
               if (!list5.isEmpty() && (this.matches(list5) || this.checkAlt())) {
                  return;
               }
            }

            if (!this.gJ.check()) {
               return;
            }

            ValueAnchor3 valueAnchor3;
            label56: {
               this.gJ.apply(false);
               Publication publication = this.gB.getNext();
               if (publication != null) {
                  valueAnchor3 = publication.get();
                  if (valueAnchor3 != null) {
                     break label56;
                  }
               }

               valueAnchor3 = this.gA.getAlt();
               if (valueAnchor3 == null) {
                  return;
               }
            }

            this.apply(valueAnchor3);
            return;
         }
      }
   }

   public final boolean checkAlt() {
      ValueAnchor3 valueAnchor3;
      label63: {
         Publication publication = this.gB.getNext();
         if (publication != null) {
            valueAnchor3 = publication.get();
            if (valueAnchor3 != null) {
               break label63;
            }
         }

         valueAnchor3 = this.gA.getAlt();
         if (valueAnchor3 == null) {
            return false;
         }
      }

      ValueAnchor3 valueAnchor32 = valueAnchor3;
      Solution solution = this.gC.getAlt();
      Frontier.OpenEntry openEntry;
      if (this.gA.checkSub()) {
         Iterable items = this.gA.getList();
         boolean flag = false;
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
               boolean flag2 = false;
               double dVal = openEntry2.getDouble();

               do {
                  Object obj3 = iter.next();
                  Frontier.OpenEntry openEntry3 = (Frontier.OpenEntry)obj3;
                  boolean flag3 = false;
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
      } else {
         openEntry = this.gA.compute(valueAnchor32.getInt());
      }

      ValueAnchor3 valueAnchor33 = openEntry != null ? openEntry.get() : null;
      ValueAnchor3 valueAnchor34 = solution != null ? solution.getAlt() : null;
      List list2 = solution != null ? solution.getList() : null;
      if (list2 == null) {
         list2 = CollectionsKt.emptyList();
      }

      if (!this.matches(valueAnchor32, valueAnchor34, list2) && !this.matches(valueAnchor32, valueAnchor33, CollectionsKt.emptyList())) {
         return false;
      }

      this.apply(valueAnchor32);
      return true;
   }

   public final boolean matches(ValueAnchor3 arg, ValueAnchor3 arg2, List<SimulatedTrajectoryFrame> list) {
      if (arg2 != null && arg2 != arg && arg2.matches(arg)) {
         ArrayList list2 = new ArrayList();

         for (ValueAnchor3 valueAnchor3 : arg2.computeList(arg)) {
            CollectionsKt.addAll(list2, valueAnchor3.getList());
         }

         Iterable items = list;
         Collection coll = list2;
         boolean flag = false;

         for (Object obj : items) {
            SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj;
            Collection coll2 = coll;
            boolean flag2 = false;
            coll2.add(simulatedTrajectoryFrame.get());
         }

         TrajectoryRollout trajectoryRollout = TrajectoryRolloutEngine.compute(
            TrajectoryRolloutEngine.REF, arg.getAlt(), this.gf, arg.compute(this.gg), new InputTape(list2), list2.size(), null, null, 96, null
         );
         return trajectoryRollout.getNext() instanceof TrajectoryRolloutTermination.Rejected;
      } else {
         return false;
      }
   }

   public final long[] compute(long[] ls) {
      List list2 = this.gx.get().getListAlt();
      long[] longValArr = ls;
      boolean flag = false;
      long[] longValArr2 = longValArr;
      ArrayList list3 = new ArrayList();
      boolean flag2 = false;
      int num = 0;

      for (int num2 = longValArr2.length; num < num2; num++) {
         long longVal = longValArr2[num];
         long longVal2 = longVal;
         boolean flag3 = false;
         int num3 = BlockPos.unpackLongX(longVal2);
         int num4 = BlockPos.unpackLongY(longVal2);
         int num5 = BlockPos.unpackLongZ(longVal2);
         List list4 = list2;
         boolean flag4 = false;
         boolean flag5;
         if (list4 instanceof Collection && ((Collection)list4).isEmpty()) {
            flag5 = false;
         } else {
            Iterator iter = list4.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag5 = false;
                  break;
               }

               Object obj = iter.next();
               Stance stance = (Stance)obj;
               boolean flag6 = false;
               if (Math.abs(stance.getIntExtra() - num3) <= 8 && Math.abs(stance.getInt() - num5) <= 8 && Math.abs(stance.getIntSub() - num4) <= 8) {
                  flag5 = true;
                  break;
               }
            }
         }

         if (flag5) {
            list3.add(longVal);
         }
      }

      return CollectionsKt.toLongArray(list3);
   }

   public final boolean matches(List<VoxelPos> list) {
      Publication publication = this.gB.getNext();
      if (publication == null) {
         return false;
      }

      Publication publication2 = publication;
      TrajectoryPlan2 trajectoryPlan2 = publication2.getAlt().getNext();
      int num = Math.max(this.gB.getInt(), 0);
      if (!trajectoryPlan2.matches(list, num, trajectoryPlan2.get().getInt())) {
         return false;
      }

      Integer numObj = TrajectoryPlan.computeInteger(trajectoryPlan2, this.gg, num);
      if (numObj != null) {
         int num2 = numObj;
         Integer numObj2 = PlanSegment2.computeInteger(trajectoryPlan2.getListAlt(), num2, num, 3);
         if (numObj2 != null) {
            int num3 = numObj2;
            ValueAnchor3 valueAnchor3 = publication2.get().computeAlt(num3);
            if (valueAnchor3 == null) {
               return false;
            }

            ValueAnchor3 valueAnchor32 = valueAnchor3;
            this.gJ.apply(CollectionsKt.toSet(list), SetsKt.emptySet(), num);
            this.apply(valueAnchor32);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public final void apply(Set<VoxelPos> set, Set<PathingChunk> set2) {
      ValueAnchor3 valueAnchor3 = this.gB.compute(set, set2);
      if (valueAnchor3 != null) {
         this.apply(valueAnchor3);
      }
   }

   public final void apply(ValueAnchor3 arg) {
      this.gA.applyMain(arg);
      this.gA.applyAlt(arg);
      this.updateCore();
      this.gL.updateAlt();
      int num = this.gQ++;
      this.gC.apply(arg);
      this.apply(arg.getMain());
      this.gA.apply(this.gx.getMap());
   }

   public final boolean checkSub() {
      if (!this.gA.checkMain() && !this.gv) {
         return false;
      }

      Solution solution = this.gC.getAlt();
      if (solution != null) {
         Solution solution2 = solution;
         boolean flag = false;
         solution = this.check() ? solution2 : null;
         if (solution != null) {
            Solution solution3 = solution;
            Integer numObj = this.gj.getInteger();
            int num;
            if (numObj != null) {
               num = numObj;
            } else {
               if (!this.gv) {
                  return false;
               }

               num = 0;
            }

            int num2 = num;
            int num3 = num2 + this.gi.getIntMain() + 3;
            Iterable items = solution3.getAlt().computeList(this.gA.getAlt());
            boolean flag2 = false;
            Iterator iter = items.iterator();

            Object obj = null;
            label999: {
               while (true) {
                  if (!iter.hasNext()) {
                     obj = null;
                     break label999;
                  }

                  Object obj2 = iter.next();
                  ValueAnchor3 valueAnchor3 = (ValueAnchor3)obj2;
                  boolean flag3 = false;
                  if (valueAnchor3.getInt() < num3) {
                     continue;
                  }

                  obj = obj2;
                  break label999;
               }
            }

            ValueAnchor3 valueAnchor32 = (ValueAnchor3)obj;
            if ((ValueAnchor3)obj == null) {
               return false;
            }

            ValueAnchor3 valueAnchor33 = valueAnchor32;
            if (this.gA.checkMain()) {
               this.gA.updateMain();
            } else if (valueAnchor33 == this.gV) {
               return false;
            }

            this.gV = valueAnchor33;
            valueAnchor33.update();
            this.gE.update();
            this.apply(valueAnchor33.getMain());
            this.gA.applyAlt(valueAnchor33);
            return true;
         }
      }

      return false;
   }

   public final boolean checkEx() {
      if (this.gC.getAlt() != null) {
         return false;
      }

      ValueAnchor3 valueAnchor3 = this.gM.get();
      if (valueAnchor3 == null) {
         return false;
      }

      ValueAnchor3 valueAnchor32 = valueAnchor3;
      this.gE.update();
      this.apply(valueAnchor32.getMain());
      this.gA.applyAlt(valueAnchor32);
      this.updateCore();
      return true;
   }

   public final void apply(ValueAnchor3 arg, CoarseRoutePlan arg2) {
      this.gx.apply(arg2);
      arg.apply(true);
      this.gY.addLast(arg);
      this.gG.update();
      if (this.gr == null) {
         this.gC.updateAlt();
      }

      this.gE.update();
      this.apply(arg.getMain());
      this.gA.updateSub();
      this.gA.apply(this.gx.getMap());
      this.gA.applyAlt(arg);
      if (this.gY.size() > this.gZ) {
         this.gZ = this.gY.size();
         this.gM.updateAlt();
      }

      this.gL.update();
   }

   public final void apply(Stance arg) {
      this.gK.update();
      this.gz.update();
      this.gE.applyAlt(arg);
   }

   public final void updateCore() {
      ValueAnchor3 valueAnchor3 = this.gA.getAlt();
      if (valueAnchor3 != null) {
         ValueAnchor3 valueAnchor32 = valueAnchor3;
         if (this.gq != null) {
            LegSource legSource = this.gq;

            while (!((Collection)this.gY).isEmpty() && !valueAnchor32.matches((ValueAnchor3)this.gY.last())) {
               ((ValueAnchor3)this.gY.removeLast()).apply(false);
               this.gG.update();
               this.gx.apply(legSource.getNext());
               if (this.gr == null) {
                  this.gC.updateAlt();
               }

               this.gE.update();
               this.apply(valueAnchor32.getMain());
               this.gA.apply(this.gx.getMap());
               this.gL.update();
            }
         }
      }
   }

   public final boolean check() {
      Stance stance;
      label20: {
         if (this.gq != null) {
            stance = this.gq.getAlt();
            if (stance != null) {
               break label20;
            }
         }

         stance = this.gn;
      }

      Stance stance2 = stance;
      boolean flag = false;
      return stance2 == null || Intrinsics.areEqual(this.gx.getNext(), stance2);
   }

   public final boolean checkAux() {
      return this.gq != null ? this.gq.check() : false;
   }

   public final MotionPlanResult compute(Solution arg) {
      this.ha = SearchExit.fV;
      if (this.gp != null) {
         this.gp.invoke(this.getExtra());
      }

      return this.gJ.compute(arg);
   }

   public final void updateSub() {
      if (this.gL.check() && this.go.checkExtra()) {
         List list2 = this.gA.checkSub() ? this.gA.getList() : this.gA.getListAlt();
         if (!list2.isEmpty()) {
            this.go.apply(ValueAnchor4.computeList(list2, this.gB.getAlt()));
         }
      }
   }

   public final void updateExtra() {
      long longVal = this.gk.getLongAlt();
      if (longVal - this.gT >= 100L) {
         this.gT = longVal;
         this.go.apply(this.getExtra());
         if (this.go.checkSub()) {
            SearchProbe searchProbe = this.go;
            List list2 = this.gE.getList();
            List list3 = this.gA.getList();
            List list4 = this.gA.getListAlt();
            Solution solution = this.gC.getAlt();
            searchProbe.apply(ValueAnchor4.compute(list2, list3, list4, solution != null ? solution.getAlt() : null, this.gB.getAlt()));
         }
      }
   }

   public final SearchStats getExtra() {
      SearchExit searchExit = this.ha;
      int num = this.gz.getIntAlt();
      int num2 = this.gz.getInt();
      int num3 = this.gi.getInt_15();
      double dVal = this.gE.getDouble();
      int num4 = this.gA.getIntSub();
      int num5 = this.gA.getIntCore();
      int num6 = this.gA.getIntMain();
      int num7 = this.gE.getList().size();
      int num8 = this.gM.getInt();
      int num9 = this.gx.get().getListAlt().size();
      int num10 = this.gA.getIntExtra();
      int num11 = this.gL.getInt();
      int num12 = this.gL.getIntAlt();
      int num13 = this.gQ;
      int num14 = this.gC.getInt();
      int num15 = this.gC.getIntAlt();
      int num16 = this.gA.getIntAlt();
      int num17 = this.gA.getIntNext();
      ValueAnchor3 valueAnchor3 = this.gA.getAlt();
      int num18 = valueAnchor3 != null ? valueAnchor3.getInt() : -1;
      ValueAnchor3 valueAnchor32 = this.gB.getAlt();
      int num19 = valueAnchor32 != null ? valueAnchor32.getInt() : -1;
      int num20 = this.gA.getInt();
      int num21 = this.gB.getInt();
      Solution solution = this.gC.getAlt();
      Integer numObj = solution != null ? solution.getInt() : null;
      int num22 = this.gJ.getInt();
      int num23 = this.gJ.getIntAlt();
      long longVal = this.gJ.getLong();
      String str = this.gJ.getText();
      Map map = this.gL.getMap();
      ValueAnchor3 valueAnchor33 = this.gA.getAlt();
      return new SearchStats(
         searchExit,
         num,
         num2,
         num3,
         dVal,
         num4,
         num5,
         num6,
         num7,
         num8,
         num9,
         num10,
         num11,
         num12,
         num13,
         num14,
         num15,
         num16,
         num17,
         num18,
         num19,
         num20,
         num21,
         numObj,
         num22,
         num23,
         longVal,
         str,
         map,
         valueAnchor33 != null ? valueAnchor33.getMain() : null,
         this.gP != null ? this.gP.getIntAlt() : 0,
         this.gP != null ? this.gP.getInt() : 0,
         this.gP != null ? this.gP.getText() : null
      );
   }

   public static final boolean checkNext() {
      return false;
   }

   public static final boolean matches(SearchLoop arg) {
      return arg.gq != null ? !arg.gq.check() : true;
   }

   public static final ValueAnchor3 computeAlt(SearchLoop arg) {
      return arg.gA.getAlt();
   }

   public static final boolean matchesAlt(SearchLoop arg) {
      return arg.gh.checkAlt() || (arg.gq != null ? arg.gq.check() : false);
   }

   public static final Comparable computeComparable(ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getAlt().getVec3d().x;
   }

   public static final Comparable computeComparableAlt(ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getAlt().getVec3d().z;
   }

   public static final boolean matches(SearchLoop arg, int i, List list) {
      return arg.gh.checkAlt() || i < CollectionsKt.getLastIndex(list);
   }

   public static final boolean matches(int i, List list) {
      return i == CollectionsKt.getLastIndex(list);
   }

   public static final Outcome compute(SearchLoop arg, AnchorRollout arg2, ValueAnchor3 arg3, TrajectoryDecision arg4, List list) {
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      arg.gz.updateAlt();
      return arg2.computeAlt(arg3, arg4, list);
   }

   public static final ValueAnchor3 compute(SearchLoop arg, PlanLeg arg2, ValueAnchor3 arg3, List list) {
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(list, "");
      return arg.compute(arg3, list, arg2.getAlt());
   }

   public static final TrajectoryDecision compute(ActionSet arg, SearchLoop arg2, ValueAnchor3 arg3) {
      Intrinsics.checkNotNullParameter(arg3, "");
      return arg.compute(arg3, arg2.gi.getDouble(), false, 0);
   }

   public static final Solution compute(Finisher arg, ValueAnchor3 arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.computeMain(arg2);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public enum Verdict {
      hq,
      hr,
      hs;
      public static final kotlin.enums.EnumEntries<Verdict> hu = kotlin.enums.EnumEntriesKt.enumEntries(values());


      @NotNull
      public static EnumEntries<SearchLoop.Verdict> getEnumEntries() {
         return hu;
      }
   }
}
