package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongHeapPriorityQueue;
import it.unimi.dsi.fastutil.longs.LongIterable;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import it.unimi.dsi.fastutil.longs.Long2DoubleMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.LongPredicate;
import java.util.function.LongToDoubleFunction;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.graph.CoarseRouteCandidate;
import kuro.neo.pathing.graph.EdgeList;
import kuro.neo.pathing.graph.EdgeRelevance;
import kuro.neo.pathing.graph.FilteredEdgeProvider;
import kuro.neo.pathing.graph.LongDStarLite;
import kuro.neo.pathing.graph.LongEdgeProvider;
import kuro.neo.pathing.graph.LongGraph;
import kuro.neo.pathing.graph.LongRouteCandidate;
import kuro.neo.pathing.graph.RelevantEdgeProvider;
import kuro.neo.pathing.graph.ValuedEdgeProvider;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarsePlanner {
   @NotNull
   public static final CoarsePlanner.Companion REF = new CoarsePlanner.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final SimpleMoveLibrary refAlt;
   @NotNull
   public final Stance refNext;
   @Nullable
   public final SharedEdges refMain;
   public final long longVal;
   @NotNull
   public LongOpenHashSet longOpenHashSet;
   @NotNull
   public CoarseEdgeCache refSub;
   @NotNull
   public final MomentumRules refExtra;
   @NotNull
   public final FrontierIndex refCore;
   public boolean flag;
   @NotNull
   public final LongGraph refAux;
   public boolean flagAlt;
   @NotNull
   public final LongDStarLite ref_8;
   @NotNull
   public final Long2ObjectOpenHashMap<LongArrayList> long2ObjectOpenHashMap;
   public int count;
   public long longValAlt;
   @Nullable
   public String text;
   @NotNull
   public final EdgeList ref_9;
   @NotNull
   public LongOpenHashSet[] longOpenHashSetArray;
   @NotNull
   public final ArrayList<CellBox> list;
   @NotNull
   public final EdgeList ref_10;
   @Deprecated
   public static final int COUNT = 64;
   @Deprecated
   public static final int COUNTAlt = 200000;
   @Deprecated
   public static final double VALUE = 36.0;
   @Deprecated
   public static final int COUNTNext = 20000;
   @Deprecated
   public static final int COUNTMain = 512;
   @Deprecated
   public static final int COUNTSub = 2;
   @Deprecated
   public static final int COUNTExtra = 16;

   public CoarsePlanner(
      @NotNull CoarseVoxelView arg,
      @NotNull SimpleMoveLibrary arg2,
      @NotNull Stance arg3,
      @NotNull Stance arg4,
      @NotNull Collection<Stance> collection,
      @Nullable CoarsePlanner arg5,
      @Nullable SharedEdges arg6
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(collection, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg4;
      this.refMain = arg6;
      this.longVal = PackedStance.REF.computeLong(this.refNext, SpeedClass.REFAlt);
      LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
      LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
      CoarsePlanner coarsePlanner = this;
      boolean flag2 = false;

      for (Stance stance : collection) {
         if (!Intrinsics.areEqual(stance, this.refNext)) {
            longOpenHashSet3.add(PackedStance.REF.computeLong(stance, SpeedClass.REFAlt));
         }
      }

      CoarsePlanner coarsePlanner2;
      CoarseEdgeCache coarseEdgeCache;
      label74: {
         coarsePlanner.longOpenHashSet = longOpenHashSet2;
         coarsePlanner2 = this;
         if (this.refMain != null) {
            coarseEdgeCache = this.refMain.compute(this.ref, this.refAlt);
            if (coarseEdgeCache != null) {
               break label74;
            }
         }

         if (arg5 != null && arg5.refSub != null) {
            CoarseEdgeCache coarseEdgeCache2 = arg5.refSub;
            coarsePlanner = this;
            boolean flag3 = false;
            boolean flag4 = arg5.refMain == null && !this.matches(arg5.refNext) && !this.matches(this.refNext);
            coarsePlanner2 = coarsePlanner;
            coarseEdgeCache = flag4 ? coarseEdgeCache2 : null;
         } else {
            coarseEdgeCache = null;
         }

         if (coarseEdgeCache == null) {
            coarseEdgeCache = new CoarseEdgeCache(this.ref.getAlt(), this.refAlt, CollectionsKt.listOf(this.refNext));
         }
      }

      coarsePlanner2.refSub = coarseEdgeCache;
      this.refExtra = new MomentumRules(this.refAlt.getListNext());
      this.refCore = new FrontierIndex(this.ref, this.refAlt, this.refNext, (st, flag) -> { this.apply((Stance)st, (Boolean)flag); return kotlin.Unit.INSTANCE; });
      this.flag = FrontierAnchors.REF.matches(this.ref, this.refNext);
      LongEdgeProvider longEdgeProvider = (k, edges) -> apply(this, k, edges);
      ValuedEdgeProvider valuedEdgeProvider = (k, edges, fn) -> apply(this, k, edges, fn);
      LongEdgeProvider longEdgeProvider2 = (item0, item1) -> applyAlt(this, item0, item1);
      FilteredEdgeProvider filteredEdgeProvider = (k, edges, pred) -> apply(this, k, edges, pred);
      RelevantEdgeProvider relevantEdgeProvider = (k, edges, rel) -> apply(this, k, edges, rel);
      this.refAux = new LongGraph(longEdgeProvider, longEdgeProvider2, valuedEdgeProvider, filteredEdgeProvider, relevantEdgeProvider);
      this.flagAlt = !this.ref.check();
      this.ref_8 = new LongDStarLite(
         this.refAux,
         PackedStance.REF.computeLong(this.compute(arg3), SpeedClass.REFAlt),
         this.longVal,
         (item0, item1) -> computeDouble(this, item0, item1),
         k -> PackedStance.REF.formatText(k)
      );
      this.refCore.update();
      if (this.refMain != null) {
         this.refMain.applyAlt(this);
      }

      this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
      this.ref_9 = new EdgeList(0, 1, null);
      int num = 0;
      int num2 = CoarsePlanner.SyncMode.getEnumEntries().size();
      LongOpenHashSet[] longOpenHashSetArr = new LongOpenHashSet[num2];
      coarsePlanner = this;

      while (num < num2) {
         int num3 = num;
         longOpenHashSetArr[num3] = new LongOpenHashSet();
         num++;
      }

      coarsePlanner.longOpenHashSetArray = longOpenHashSetArr;
      this.list = new ArrayList<>();
      this.ref_10 = new EdgeList(0, 1, null);
   }

   public CoarsePlanner(
      CoarseVoxelView arg,
      SimpleMoveLibrary arg2,
      Stance arg3,
      Stance arg4,
      Collection collection,
      CoarsePlanner arg5,
      SharedEdges arg6,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, arg4, ((i & 16) != 0 ? CollectionsKt.emptyList() : collection), ((i & 32) != 0 ? null : arg5), ((i & 64) != 0 ? null : arg6));
   }

   @NotNull
   public final CoarseVoxelView getMain() {
      return this.ref;
   }

   @NotNull
   public final SimpleMoveLibrary getSub() {
      return this.refAlt;
   }

   @NotNull
   public final Stance getNext() {
      return this.refNext;
   }

   public final boolean matches(Stance arg) {
      return this.ref.compute(arg.getIntExtra(), arg.getIntSub(), arg.getInt()) == Medium.tB;
   }

   public final void applyAlt(long l, EdgeList arg) {
      double dVal = this.refCore.computeDouble(l);
      if (!Double.isNaN(dVal)) {
         if (!this.flag) {
            arg.applyAlt(this.longVal, dVal);
         } else {
            long longVal2 = PackedStance.REF.computeLong(l);
            FrontierIndex frontierIndex = this.refCore;
            boolean flag2 = false;
            LongIterator longIterator = frontierIndex.getLongSet().iterator();
            Intrinsics.checkNotNullExpressionValue(longIterator, "");
            LongIterator longIterator2 = longIterator;

            while (longIterator2.hasNext()) {
               long longVal3 = longIterator2.nextLong();
               boolean flag3 = false;
               if (longVal3 != longVal2) {
                  arg.apply(PackedStance.REF.computeLong(longVal3, SpeedClass.REFNext), this.computeDouble(longVal2, longVal3));
               }
            }
         }
      }
   }

   public final void apply(long l, EdgeList arg) {
      if (this.longOpenHashSet.contains(PackedStance.REF.computeLong(l))) {
         arg.applyAlt(this.longVal, 0.0);
      }
   }

   public final void applyNext(long l, EdgeList arg) {
      if (l == this.longVal) {
         LongIterator longIterator = this.longOpenHashSet.iterator();
         Intrinsics.checkNotNullExpressionValue(longIterator, "");
         LongIterator longIterator2 = longIterator;

         while (longIterator2.hasNext()) {
            long longVal2 = longIterator2.nextLong();
            arg.apply(PackedStance.REF.computeLong(longVal2, SpeedClass.REFNext), 0.0);
            arg.apply(longVal2, 0.0);
         }
      }
   }

   public final void applyMain(long l, EdgeList arg) {
      if (!this.flag) {
         if (l == this.longVal) {
            FrontierIndex frontierIndex = this.refCore;
            boolean flag2 = false;
            ObjectIterator objectIterator = frontierIndex.getFastEntrySet().fastIterator();

            while (objectIterator.hasNext()) {
               Entry mapEntry = (Entry)objectIterator.next();
               Stance stance = PackedStance.REF.compute(mapEntry.getLongKey());
               double dVal = mapEntry.getDoubleValue();
               Stance stance2 = stance;
               boolean flag3 = false;
               arg.apply(PackedStance.REF.computeLong(stance2, SpeedClass.REFNext), dVal);
               arg.apply(PackedStance.REF.computeLong(stance2, SpeedClass.REFAlt), dVal);
            }
         }
      } else if (PackedStance.REF.computeAlt(l) == SpeedClass.REFNext && !Double.isNaN(this.refCore.computeDouble(l))) {
         long longVal2 = PackedStance.REF.computeLong(l);
         FrontierIndex frontierIndex2 = this.refCore;
         boolean flag4 = false;
         LongIterator longIterator = frontierIndex2.getLongSet().iterator();
         Intrinsics.checkNotNullExpressionValue(longIterator, "");
         LongIterator longIterator2 = longIterator;

         while (longIterator2.hasNext()) {
            long longVal3 = longIterator2.nextLong();
            boolean flag5 = false;
            if (longVal3 != longVal2) {
               double dVal2 = this.computeDouble(longVal3, longVal2);
               arg.apply(PackedStance.REF.computeLong(longVal3, SpeedClass.REFNext), dVal2);
               arg.apply(longVal3, dVal2);
            }
         }
      }
   }

   public final double computeDouble(long l, long m) {
      return this.refCore.computeDouble(l, m, this.refExtra.computeDouble(l, m, true));
   }

   @Nullable
   public final SharedEdges get() {
      return this.refMain;
   }

   public final void updateAlt() {
      if (this.refMain != null) {
         this.refMain.apply(this);
      }
   }

   public final int getIntAlt() {
      return this.ref_8.getInt();
   }

   public final void apply(@NotNull Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
      Intrinsics.checkNotNullParameter(function3, "");
      this.ref_8.apply(l -> apply(this, function3, l));
   }

   public final void apply(@NotNull CellBox arg, @NotNull Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(function3, "");
      this.apply(this.computeLongOpenHashSet(CollectionsKt.listOf(arg)), l -> computeUnit(arg, this, function3, l));
   }

   public final void apply(LongOpenHashSet longOpenHashSet, Function1<? super Long, Unit> function1) {
      if (longOpenHashSet == null) {
         this.ref_8.apply(l -> apply(function1, l));
      } else {
         this.updateMain();
         LongIterator longIterator = longOpenHashSet.iterator();
         Intrinsics.checkNotNullExpressionValue(longIterator, "");
         LongIterator longIterator2 = longIterator;

         while (longIterator2.hasNext()) {
            LongArrayList longArrayList2 = (LongArrayList)this.long2ObjectOpenHashMap.get(longIterator2.nextLong());
            if (longArrayList2 != null) {
               LongArrayList longArrayList3 = longArrayList2;
               int num = 0;

               for (int num2 = longArrayList3.size(); num < num2; num++) {
                  function1.invoke(longArrayList3.getLong(num));
               }
            }
         }
      }
   }

   public final LongOpenHashSet computeLongOpenHashSet(List<CellBox> list) {
      this.updateMain();
      long longVal2 = 0L;

      for (CellBox cellBox : list) {
         longVal2 += ((long)(cellBox.getIntRange().getLast() >> 4) - (cellBox.getIntRange().getFirst() >> 4) + 1L)
            * ((long)(cellBox.getIntRangeNext().getLast() >> 4) - (cellBox.getIntRangeNext().getFirst() >> 4) + 1L);
      }

      if (longVal2 > this.long2ObjectOpenHashMap.size()) {
         return null;
      }

      LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();

      for (CellBox cellBox2 : list) {
         int num = cellBox2.getIntRange().getFirst() >> 4;
         int num2 = cellBox2.getIntRange().getLast() >> 4;
         if (num <= num2) {
            while (true) {
               int num3 = cellBox2.getIntRangeNext().getFirst() >> 4;
               int num4 = cellBox2.getIntRangeNext().getLast() >> 4;
               if (num3 <= num4) {
                  while (true) {
                     longOpenHashSet2.add(PathingChunk.REF.computeLong(num, num3));
                     if (num3 == num4) {
                        break;
                     }

                     num3++;
                  }
               }

               if (num == num2) {
                  break;
               }

               num++;
            }
         }
      }

      return longOpenHashSet2;
   }

   public final void updateMain() {
      int num = this.ref_8.getInt();

      while (this.count < num) {
         LongDStarLite longDStarLite = this.ref_8;
         int num2 = this.count++;
         long longVal2 = longDStarLite.computeLong(num2);
         ((LongArrayList)this.long2ObjectOpenHashMap
               .computeIfAbsent(
                  PathingChunk.REF.computeLong(PackedStance.REF.computeIntNext(longVal2) >> 4, PackedStance.REF.computeIntAlt(longVal2) >> 4),
                  CoarsePlanner::computeLongArrayList
               ))
            .add(longVal2);
      }
   }

   public final double computeDouble(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return Math.min(
         this.ref_8.computeDoubleNext(PackedStance.REF.computeLong(arg, SpeedClass.REFNext)),
         this.ref_8.computeDoubleNext(PackedStance.REF.computeLong(arg, SpeedClass.REFAlt))
      );
   }

   public final boolean matchesAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref_8.getAlt().matches(PackedStance.REF.computeLong(arg, SpeedClass.REFNext))
         || this.ref_8.getAlt().matches(PackedStance.REF.computeLong(arg, SpeedClass.REFAlt));
   }

   @NotNull
   public final List<CoarseEdge> computeList(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list5 = this.refSub.computeListAlt(arg);
      if (list5 == null) {
         list5 = CollectionsKt.emptyList();
      }

      return list5;
   }

   public final long getLong() {
      return this.refSub.getLongAlt();
   }

   public final long getLongAlt() {
      return this.refSub.getLong();
   }

   public final long getLongNext() {
      return this.longValAlt;
   }

   @NotNull
   public final Map<Stance, Double> computeMap(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      HashMap map = new HashMap();

      for (SpeedClass speedClass : SpeedClass.getEnumEntries()) {
         EdgeList edgeList = new EdgeList(0, 1, null);
         EdgeList edgeList2 = edgeList;
         boolean flag2 = false;
         MomentumRules.apply(this.refExtra, this.refSub, PackedStance.REF.computeLong(arg, speedClass), edgeList2, true, null, 16, null);
         EdgeList edgeList3 = edgeList;
         int num = 0;

         for (int num2 = edgeList3.getInt(); num < num2; num++) {
            long longVal2 = edgeList3.computeLong(num);
            Stance stance = PackedStance.REF.compute(longVal2);
            if (!Intrinsics.areEqual(stance, arg)) {
               map.merge(stance, edgeList3.computeDouble(num), (item0, item1) -> Math.min((Double)item0, (Double)item1));
            }
         }
      }

      return map;
   }

   @NotNull
   public final LongDStarLite.ComputeResult compute(int i, @NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      this.text = null;
      int num = 0;
      CoarsePlanner.ForwardClosure forwardClosure = null;

      LongDStarLite.ComputeResult computeResult;
      CoarsePlanner.ForwardClosure forwardClosure2;
      do {
         int num2 = Math.min(512, i - num);
         computeResult = this.ref_8.compute(Long.MAX_VALUE, num2, function0);
         num += computeResult.getIntAlt();
         if (!computeResult.checkExt() || num >= i) {
            return LongDStarLite.ComputeResult.compute(computeResult, num, false, false, false, false, null, false, 126, null);
         }

         CoarsePlanner.ForwardClosure forwardClosure3 = forwardClosure;
         if (forwardClosure == null) {
            CoarsePlanner.ForwardClosure forwardClosure4 = new CoarsePlanner.ForwardClosure(this.ref_8.getLong());
            CoarsePlanner.ForwardClosure forwardClosure5 = forwardClosure4;
            boolean flag2 = false;
            forwardClosure = forwardClosure5;
            forwardClosure3 = forwardClosure4;
         }

         forwardClosure2 = forwardClosure3;
      } while (!forwardClosure2.matches(256));

      this.text = "the start's forward closure of " + forwardClosure2.getInt() + " nodes reaches neither the goal nor the frontier";
      return LongDStarLite.ComputeResult.compute(computeResult, num, false, false, false, false, null, true, 62, null);
   }

   public static LongDStarLite.ComputeResult compute(CoarsePlanner arg, int i, Function0 function0, int j, Object object) {
      if ((j & 1) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((j & 2) != 0) {
         function0 = CoarsePlanner::checkNext;
      }

      return arg.compute(i, function0);
   }

   @Nullable
   public final String getText() {
      return this.text;
   }

   public final void apply(@NotNull Stance arg, @NotNull SpeedClass arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref_8.apply(PackedStance.REF.computeLong(this.compute(arg), arg2));
   }

   public static void apply(CoarsePlanner arg, Stance arg2, SpeedClass arg3, int i, Object object) {
      if ((i & 2) != 0) {
         arg3 = SpeedClass.REFAlt;
      }

      arg.apply(arg2, arg3);
   }

   public final Stance compute(Stance arg) {
      if (this.refSub.matchesAlt(arg)) {
         return arg;
      }

      boolean flag2 = this.ref.compute(arg.getIntExtra(), arg.getIntSub(), arg.getInt()) != Medium.tB
         && this.ref.compute(arg.getIntExtra(), arg.getIntSub() + 1, arg.getInt()) == Medium.tB;
      Stance stance = flag2 ? arg.computeAlt(0, 1, 0) : arg;
      return !Intrinsics.areEqual(stance, arg) && this.refSub.matchesAlt(stance) ? stance : DiveMovement.REF.compute(this.ref, stance);
   }

   public final int getInt() {
      return this.refCore.getInt();
   }

   @NotNull
   public final Map<Stance, Double> getMap() {
      HashMap map = new HashMap();
      HashMap map2 = map;
      boolean flag2 = false;
      FrontierIndex frontierIndex = this.refCore;
      boolean flag3 = false;
      ObjectIterator objectIterator = frontierIndex.getFastEntrySet().fastIterator();

      while (objectIterator.hasNext()) {
         Entry mapEntry = (Entry)objectIterator.next();
         Stance stance = PackedStance.REF.compute(mapEntry.getLongKey());
         double dVal = mapEntry.getDoubleValue();
         Stance stance2 = stance;
         boolean flag4 = false;
         map2.put(stance2, dVal);
      }

      return map;
   }

   public final boolean matchesNext(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.refCore.matches(arg);
   }

   public final void apply(Stance arg, boolean bl) {
      if (this.ref_8.checkSub()) {
         long longVal2 = PackedStance.REF.computeLong(arg, SpeedClass.REFNext);
         long longVal3 = PackedStance.REF.computeLong(arg, SpeedClass.REFAlt);
         if (this.flag) {
            FrontierIndex frontierIndex = this.refCore;
            boolean flag2 = false;
            LongIterator longIterator = frontierIndex.getLongSet().iterator();
            Intrinsics.checkNotNullExpressionValue(longIterator, "");
            LongIterator longIterator2 = longIterator;

            while (longIterator2.hasNext()) {
               long longVal4 = longIterator2.nextLong();
               boolean flag3 = false;
               if (longVal4 != longVal3) {
                  double dVal = this.computeDouble(longVal4, longVal3);
                  long[] longValArr = new long[]{PackedStance.REF.computeLong(longVal4, SpeedClass.REFNext), longVal4};
                  long[] longValArr2 = longValArr;
                  int num = 0;

                  for (int num2 = longValArr2.length; num < num2; num++) {
                     long longVal5 = longValArr2[num];
                     if (bl) {
                        this.ref_8.apply(longVal5, longVal2, dVal);
                     } else {
                        this.ref_8.applyAlt(longVal5, longVal2, dVal);
                     }
                  }
               }
            }
         }

         this.ref_8.applyAlt(longVal2);
         this.ref_8.applyAlt(longVal3);
      }
   }

   public final void update() {
      boolean flag2 = FrontierAnchors.REF.matches(this.ref, this.refNext);
      if (flag2 != this.flag) {
         this.flag = flag2;
         FrontierIndex frontierIndex = this.refCore;
         boolean flag3 = false;
         LongIterator longIterator = frontierIndex.getLongSet().iterator();
         Intrinsics.checkNotNullExpressionValue(longIterator, "");
         LongIterator longIterator2 = longIterator;

         while (longIterator2.hasNext()) {
            long longVal2 = longIterator2.nextLong();
            boolean flag4 = false;
            this.ref_8.applyAlt(PackedStance.REF.computeLong(longVal2, SpeedClass.REFNext));
            this.ref_8.applyAlt(longVal2);
         }
      }
   }

   @NotNull
   public final LongDStarLite.ComputeResult compute(double d, long l, int i, @NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      return this.ref_8.compute(d, l, i, function0);
   }

   public static LongDStarLite.ComputeResult compute(CoarsePlanner arg, double d, long l, int i, Function0 function0, int j, Object object) {
      if ((j & 2) != 0) {
         l = DurationKt.toDuration(50, DurationUnit.MILLISECONDS);
      }

      if ((j & 4) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((j & 8) != 0) {
         function0 = CoarsePlanner::checkMain;
      }

      return arg.compute(d, l, i, function0);
   }

   @NotNull
   public final LongDStarLite.ComputeResult computeAlt(long l, @NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      return this.compute(36.0, l, 20000, function0);
   }

   public static LongDStarLite.ComputeResult computeAlt(CoarsePlanner arg, long l, Function0 function0, int i, Object object) {
      if ((i & 1) != 0) {
         l = Long.MAX_VALUE;
      }

      if ((i & 2) != 0) {
         function0 = CoarsePlanner::checkSub;
      }

      return arg.computeAlt(l, function0);
   }

   @Nullable
   public final CoarseRouteCandidate<Stance> compute(@NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      LongRouteCandidate longRouteCandidate = this.ref_8.compute(200000, function0);
      if (longRouteCandidate == null) {
         return null;
      }

      LongRouteCandidate longRouteCandidate2 = longRouteCandidate;
      LongArrayList longArrayList2 = longRouteCandidate2.getLongArrayListAlt();
      ArrayList list5 = new ArrayList(longArrayList2.size());
      long longVal2 = 0L;
      int num = 0;

      for (int num2 = ((Collection)longArrayList2).size(); num < num2; num++) {
         long longVal3 = longArrayList2.getLong(num);
         if (num > 0 && !this.matches(longVal2, longVal3)) {
            break;
         }

         if (num == 0 || !PackedStance.REF.matches(longVal2, longVal3)) {
            list5.add(PackedStance.REF.compute(longVal3));
         }

         longVal2 = longVal3;
      }

      return new CoarseRouteCandidate<>(list5, longRouteCandidate2.getDouble(), longRouteCandidate2.check());
   }

   public static CoarseRouteCandidate compute(CoarsePlanner arg, Function0 function0, int i, Object object) {
      if ((i & 1) != 0) {
         function0 = CoarsePlanner::checkAlt;
      }

      return arg.compute(function0);
   }

   public final boolean matches(long l, long m) {
      this.ref_9.update();
      MomentumRules.apply(this.refExtra, this.refSub, l, this.ref_9, false, null, 24, null);
      return this.ref_9.matchesAlt(m);
   }

   @Nullable
   public final CoarseRoutePlan compute(long l, @NotNull Function0<Boolean> function0) {
      Intrinsics.checkNotNullParameter(function0, "");
      CoarseRouteCandidate coarseRouteCandidate = this.compute(function0);
      if (coarseRouteCandidate == null) {
         return null;
      }

      CoarseRouteCandidate coarseRouteCandidate2 = coarseRouteCandidate;
      List list5 = coarseRouteCandidate2.getList();
      Iterable items = list5;
      boolean flag2 = false;
      Iterator iter = items.iterator();
      List list6;
      if (!iter.hasNext()) {
         list6 = CollectionsKt.emptyList();
      } else {
         List list7 = new ArrayList();
         Object obj = iter.next();

         while (iter.hasNext()) {
            Object obj2 = iter.next();
            Stance stance = (Stance)obj2;
            Stance stance2 = (Stance)obj;
            List list8 = list7;
            boolean flag3 = false;
            CoarseEdge coarseEdge = this.compute(stance2, stance);
            if (coarseEdge == null) {
               return null;
            }

            list8.add(coarseEdge);
            obj = obj2;
         }

         list6 = list7;
      }

      List list9 = list6;
      double dVal = coarseRouteCandidate2.getDoubleAlt();
      items = list9;
      Collection coll = new HashSet();
      double dVal2 = dVal;
      List list10 = list9;
      List list11 = list5;
      long longVal2 = l;
      boolean flag4 = false;

      for (Object obj3 : items) {
         CoarseEdge coarseEdge2 = (CoarseEdge)obj3;
         boolean flag5 = false;
         Iterable items2 = coarseEdge2.getSetAlt();
         CollectionsKt.addAll(coll, items2);
      }

      Collection coll2 = coll;
      Set set = (Set)coll2;
      double dVal3 = dVal2;
      List list12 = list10;
      List list13 = list11;
      long longVal3 = longVal2;
      return new CoarseRoutePlan(longVal3, list13, list12, dVal3, set);
   }

   public static CoarseRoutePlan compute(CoarsePlanner arg, long l, Function0 function0, int i, Object object) {
      if ((i & 2) != 0) {
         function0 = CoarsePlanner::checkExtra;
      }

      return arg.compute(l, function0);
   }

   public final CoarseEdge compute(Stance arg, Stance arg2) {
      Sequence sequence = SequencesKt.filter(CollectionsKt.asSequence(this.refSub.computeListNext(arg)), edge -> matches(arg2, edge));
      Function1[] fnArr = new Function1[]{item -> computeComparableAlt((CoarseEdge)item), item -> computeComparable((CoarseEdge)item)};
      return (CoarseEdge)SequencesKt.minWithOrNull(sequence, ComparisonsKt.compareBy(fnArr));
   }

   @NotNull
   public final String getTextAlt() {
      StringBuilder sb = new StringBuilder();
      StringBuilder sb2 = sb;
      boolean flag2 = false;
      sb2.append("start=").append(PackedStance.REF.compute(this.ref_8.getLong()));
      String str = " g=%.1f rhs=%.1f";
      Object[] objArr = new Object[]{this.ref_8.computeDoubleNext(this.ref_8.getLong()), this.ref_8.computeDoubleMain(this.ref_8.getLong())};
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      sb2.append(str2);
      sb2.append(" nodes=").append(this.getIntAlt());
      sb2.append(" queue=").append(this.ref_8.getAlt().getInt());
      sb2.append(" descent=").append(this.ref_8.getText());
      return sb.toString();
   }

   @Nullable
   public final CoarseRoutePlan compute(long l, @NotNull Function0<Boolean> function0, int i) {
      Intrinsics.checkNotNullParameter(function0, "");
      byte byteVal = 64;
      int num = 0;

      while (true) {
         if (num >= byteVal) {
            return null;
         }

         boolean flag2 = false;
         if ((Boolean)function0.invoke()) {
            return null;
         }

         CoarseRouteCandidate coarseRouteCandidate = compute(this, null, 1, null);
         if (coarseRouteCandidate == null) {
            break;
         }

         List list5 = coarseRouteCandidate.getList();
         if (list5 == null) {
            break;
         }

         List list6 = list5;
         if (!this.matches(list6)) {
            return compute(this, l, null, 2, null);
         }

         this.compute(i, function0);
         CoarseRoutePlan coarseRoutePlan = compute(this, l, null, 2, null);
         if (coarseRoutePlan != null) {
            CoarseRoutePlan coarseRoutePlan2 = coarseRoutePlan;
            boolean flag3 = false;
            return coarseRoutePlan2;
         }

         num++;
      }

      return null;
   }

   public static CoarseRoutePlan compute(CoarsePlanner arg, long l, Function0 function0, int i, int j, Object object) {
      if ((j & 2) != 0) {
         function0 = CoarsePlanner::check;
      }

      if ((j & 4) != 0) {
         i = Integer.MAX_VALUE;
      }

      return arg.compute(l, function0, i);
   }

   public final boolean matches(Iterable<Stance> iterable) {
      this.refSub.apply(iterable);
      if (this.refMain != null) {
         this.refMain.apply(iterable, this);
      }

      LongArrayList longArrayList2 = new LongArrayList();

      for (Stance stance : iterable) {
         longArrayList2.add(PackedStance.REF.computeLong(stance, SpeedClass.REFNext));
         longArrayList2.add(PackedStance.REF.computeLong(stance, SpeedClass.REFAlt));
      }

      return LongDStarLite.matches(this.ref_8, (LongIterable)longArrayList2, false, 2, null);
   }

   @NotNull
   public final CoarseValueField getAlt() {
      return new CoarseValueField(
         this.ref,
         this.refAlt,
         this.refNext,
         (st, sp) -> this.computeDouble(st, sp),
         st -> this.refSub.computeListNext(st),
         () -> this.ref_8.getLongAlt()
      );
   }

   @NotNull
   public final FieldLabels compute(@NotNull Stance arg, int i, int j) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.compute(CollectionsKt.listOf(arg), CollectionsKt.emptyList(), i, 0, j);
   }

   @NotNull
   public final FieldLabels compute(@NotNull List<Stance> list, @NotNull List<Stance> list2, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
      IntRef intRef3 = new IntRef();
      intRef3.element = Integer.MAX_VALUE;
      IntRef intRef4 = new IntRef();
      intRef4.element = Integer.MIN_VALUE;

      for (Stance stance : list2) {
         int num = stance.getIntExtra() - j >> 4;
         int num2 = stance.getIntExtra() + j >> 4;
         if (num <= num2) {
            while (true) {
               int num3 = stance.getInt() - j >> 4;
               int num4 = stance.getInt() + j >> 4;
               if (num3 <= num4) {
                  while (true) {
                     longOpenHashSet2.add(PathingChunk.REF.computeLong(num, num3));
                     if (num3 == num4) {
                        break;
                     }

                     num3++;
                  }
               }

               if (num == num2) {
                  break;
               }

               num++;
            }
         }

         intRef3.element = Math.min(intRef3.element, stance.getIntSub() - k);
         intRef4.element = Math.max(intRef4.element, stance.getIntSub() + k);
      }

      Long2DoubleOpenHashMap long2DoubleOpenHashMap2 = new Long2DoubleOpenHashMap();
      Long2DoubleOpenHashMap long2DoubleOpenHashMap3 = long2DoubleOpenHashMap2;
      boolean flag2 = false;
      long2DoubleOpenHashMap3.defaultReturnValue(Double.POSITIVE_INFINITY);
      Long2DoubleOpenHashMap long2DoubleOpenHashMap4 = long2DoubleOpenHashMap2;
      Iterable items = list;
      flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         Stance stance2 = (Stance)obj;
         ArrayList list6 = list5;
         boolean flag4 = false;
         list6.add(
            new CellBox(
               new IntRange(stance2.getIntExtra() - i, stance2.getIntExtra() + i),
               new IntRange(stance2.getIntSub() - k, stance2.getIntSub() + k),
               new IntRange(stance2.getInt() - i, stance2.getInt() + i)
            )
         );
      }

      List list7 = list5;
      LongOpenHashSet longOpenHashSet3 = this.computeLongOpenHashSet(list7);
      if (longOpenHashSet3 != null) {
         LongOpenHashSet longOpenHashSet4 = longOpenHashSet3;
         LongOpenHashSet longOpenHashSet5 = longOpenHashSet4;
         flag3 = false;
         longOpenHashSet5.addAll((LongCollection)longOpenHashSet2);
         longOpenHashSet3 = longOpenHashSet4;
      } else {
         longOpenHashSet3 = null;
      }

      LongOpenHashSet longOpenHashSet6 = longOpenHashSet3;
      this.apply(longOpenHashSet6, l -> computeUnit(list, intRef3, intRef4, longOpenHashSet2, this, long2DoubleOpenHashMap4, i, k, l));
      return new FieldLabels(long2DoubleOpenHashMap4);
   }

   public final double computeDouble(Stance arg, SpeedClass arg2) {
      long longVal2 = PackedStance.REF.computeLong(arg, arg2);
      return Math.min(this.ref_8.computeDoubleNext(longVal2), this.ref_8.computeDoubleMain(longVal2));
   }

   public final void applyAlt(@NotNull Iterable<PathingChunk> iterable) {
      Intrinsics.checkNotNullParameter(iterable, "");
      Iterable items = iterable;
      CellBox.Companion companion = CellBox.REF;
      CoarsePlanner coarsePlanner = this;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         PathingChunk pathingChunk = (PathingChunk)obj;
         ArrayList list6 = list5;
         boolean flag4 = false;
         list6.add(companion.compute(pathingChunk));
      }

      apply(coarsePlanner, list5, 0, false, 6, null);
   }

   public final void apply(@NotNull List<CellBox> list, int i, boolean bl) {
      Intrinsics.checkNotNullParameter(list, "");
      if (this.refMain != null) {
         this.refMain.apply(list, i, bl);
      } else {
         this.apply(list, bl);
         this.refSub.apply(list, bl);
         this.apply(i);
      }
   }

   public static void apply(CoarsePlanner arg, List list, int i, boolean bl, int j, Object object) {
      if ((j & 2) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((j & 4) != 0) {
         bl = false;
      }

      arg.apply(list, i, bl);
   }

   public final void apply(@NotNull List<CellBox> list, boolean bl) {
      Intrinsics.checkNotNullParameter(list, "");
      this.update();
      this.refCore.apply(list);
      Iterable items = list;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         CellBox cellBox = (CellBox)obj;
         ArrayList list6 = list5;
         boolean flag4 = false;
         list6.add(this.refAlt.compute(cellBox, this.ref));
      }

      List list7 = list5;
      if (!list.isEmpty()) {
         boolean flag5;
         label51: {
            if (!bl) {
               List<CellBox> list8 = list;
               boolean flag6 = false;
               if (list8 instanceof Collection && ((Collection)list8).isEmpty()) {
                  flag5 = true;
               } else {
                  Iterator iter = list8.iterator();

                  while (true) {
                     if (!iter.hasNext()) {
                        flag5 = true;
                        break;
                     }

                     Object obj2 = iter.next();
                     CellBox cellBox2 = (CellBox)obj2;
                     boolean flag7 = false;
                     if (!this.matches(cellBox2)) {
                        flag5 = false;
                        break;
                     }
                  }
               }

               if (flag5) {
                  flag5 = true;
                  break label51;
               }
            }

            flag5 = false;
         }

         boolean flag8 = flag5;
         LongOpenHashSet longOpenHashSet2 = this.longOpenHashSetArray[(bl
               ? CoarsePlanner.SyncMode.REFNext
               : (flag8 ? CoarsePlanner.SyncMode.REFAlt : CoarsePlanner.SyncMode.REF))
            .ordinal()];
         if (flag8) {
            CollectionsKt.addAll(this.list, list7);
         }

         items2 = this.refSub.computeListAlt(list);
         List var7List = this.refSub.computeListNext(list);
         List list9 = CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(list7, var7List), this.refSub.computeList(list)), items2);
         CellBox cellBox3 = CellBox.REF.computeAlt(list9);
         final List capVar6 = (List)items2;
         this.apply(this.computeLongOpenHashSet(list9), l -> computeUnit(cellBox3, list7, bl, this, capVar6, var7List, this.refSub.computeList(list), longOpenHashSet2, l));
      }
   }

   public final void apply(int i) {
      if (this.flagAlt == this.ref.check()) {
         this.flagAlt = !this.ref.check();
         this.ref_8.update();
      }

      matches(this, i, null, 2, null);
   }

   public final void apply(@NotNull Iterable<Stance> iterable) {
      Intrinsics.checkNotNullParameter(iterable, "");

      for (Stance stance : iterable) {
         long longVal2 = PackedStance.REF.computeLong(PackedStance.REF.computeLong(stance, SpeedClass.REFAlt));
         if (this.ref_8.matchesAlt(longVal2) || this.ref_8.matchesAlt(PackedStance.REF.computeLong(longVal2, SpeedClass.REFNext))) {
            this.longOpenHashSetArray[CoarsePlanner.SyncMode.REF.ordinal()].add(longVal2);
         }
      }
   }

   public final boolean matches(int i, @Nullable Stance arg) {
      LongOpenHashSet[] longOpenHashSetArr = this.longOpenHashSetArray;
      int num = 0;
      int num2 = 0;
      int num3 = longOpenHashSetArr.length;

      boolean flag2;
      while (true) {
         if (num2 >= num3) {
            flag2 = true;
            break;
         }

         LongOpenHashSet longOpenHashSet2 = longOpenHashSetArr[num2];
         LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
         boolean flag3 = false;
         if (!longOpenHashSet3.isEmpty()) {
            flag2 = false;
            break;
         }

         num2++;
      }

      if (flag2 && this.list.isEmpty()) {
         return false;
      }

      if (i <= 0) {
         return true;
      }

      label74: {
         if (arg != null) {
            longOpenHashSetArr = this.longOpenHashSetArray;
            num = 0;
            num2 = 0;

            for (int num4 = longOpenHashSetArr.length; num2 < num4; num2++) {
               LongOpenHashSet longOpenHashSet4 = longOpenHashSetArr[num2];
               LongOpenHashSet longOpenHashSet5 = longOpenHashSet4;
               int num5 = num;
               boolean flag4 = false;
               int num6 = longOpenHashSet5.size();
               num = num5 + num6;
            }

            if (num > i) {
               this.apply(arg, i);
               break label74;
            }
         }

         int num7 = i;

         for (CoarsePlanner.SyncMode syncMode : CoarsePlanner.SyncMode.getEnumEntries()) {
            num7 -= this.computeInt(syncMode, num7);
         }
      }

      this.updateNext();
      longOpenHashSetArr = this.longOpenHashSetArray;
      boolean flag5 = false;
      num2 = 0;
      num3 = longOpenHashSetArr.length;

      while (true) {
         if (num2 >= num3) {
            flag2 = false;
            break;
         }

         LongOpenHashSet longOpenHashSet6 = longOpenHashSetArr[num2];
         LongOpenHashSet longOpenHashSet7 = longOpenHashSet6;
         boolean flag6 = false;
         if (!((Collection)longOpenHashSet7).isEmpty()) {
            flag2 = true;
            break;
         }

         num2++;
      }

      return flag2;
   }

   public static boolean matches(CoarsePlanner arg, int i, Stance arg2, int j, Object object) {
      if ((j & 1) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((j & 2) != 0) {
         arg2 = null;
      }

      return arg.matches(i, arg2);
   }

   public final void apply(Stance arg, int i) {
      LongOpenHashSet[] longOpenHashSetArr = this.longOpenHashSetArray;
      int num = 0;
      int num2 = 0;

      for (int num3 = longOpenHashSetArr.length; num2 < num3; num2++) {
         LongOpenHashSet longOpenHashSet2 = longOpenHashSetArr[num2];
         LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
         int num4 = num;
         boolean flag2 = false;
         int num5 = longOpenHashSet3.size();
         num = num4 + num5;
      }

      long[] longValArr = new long[num];
      int[] numArr = new int[longValArr.length];
      num = 0;

      for (CoarsePlanner.SyncMode syncMode : CoarsePlanner.SyncMode.getEnumEntries()) {
         LongIterator longIterator = this.longOpenHashSetArray[syncMode.ordinal()].iterator();
         Intrinsics.checkNotNullExpressionValue(longIterator, "");

         for (LongIterator longIterator2 = longIterator; longIterator2.hasNext(); longValArr[num++] = longIterator2.nextLong()) {
            numArr[num] = syncMode.ordinal();
         }
      }

      int num6 = 0;
      int num7 = num;
      long[] longValArr2 = new long[num7];

      while (num6 < num7) {
         int num8 = num6;
         long longVal2 = longValArr[num8];
         long longVal3 = PackedStance.REF.computeIntNext(longVal2) - arg.getIntExtra();
         long longVal4 = PackedStance.REF.computeInt(longVal2) - arg.getIntSub();
         long longVal5 = PackedStance.REF.computeIntAlt(longVal2) - arg.getInt();
         longValArr2[num8] = Math.min(longVal3 * longVal3 + longVal4 * longVal4 + longVal5 * longVal5, 2147483647L) << 32 | num8;
         num6++;
      }

      long[] longValArr3 = longValArr2;
      ArraysKt.sort(longValArr3);
      num7 = 0;
      int num9 = CoarsePlanner.SyncMode.getEnumEntries().size();
      LongArrayList[] longArrayListArr = new LongArrayList[num9];

      while (num7 < num9) {
         int num10 = num7;
         longArrayListArr[num10] = new LongArrayList();
         num7++;
      }

      LongArrayList[] longArrayListArr2 = longArrayListArr;

      for (int num11 = 0; num11 < i; num11++) {
         int num12 = (int)longValArr3[num11];
         longArrayListArr2[numArr[num12]].add(longValArr[num12]);
      }

      for (CoarsePlanner.SyncMode syncMode2 : CoarsePlanner.SyncMode.getEnumEntries()) {
         long[] longValArr4 = longArrayListArr2[syncMode2.ordinal()].toLongArray();
         Intrinsics.checkNotNullExpressionValue(longValArr4, "");
         this.apply(syncMode2, longValArr4);
      }
   }

   public final int computeInt(CoarsePlanner.SyncMode arg, int i) {
      LongOpenHashSet longOpenHashSet2 = this.longOpenHashSetArray[arg.ordinal()];
      if (!longOpenHashSet2.isEmpty() && i > 0) {
         long[] longValArr = longOpenHashSet2.toLongArray();
         Intrinsics.checkNotNull(longValArr);
         ArraysKt.sort(longValArr);
         int num = Math.min(i, longValArr.length);
         long[] longValArr2 = Arrays.copyOf(longValArr, num);
         Intrinsics.checkNotNullExpressionValue(longValArr2, "");
         this.apply(arg, longValArr2);
         return num;
      } else {
         return 0;
      }
   }

   public final void apply(CoarsePlanner.SyncMode arg, long[] ls) {
      if (ls.length != 0) {
         ArraysKt.sort(ls);
         this.longValAlt += ls.length;
         LongOpenHashSet longOpenHashSet2 = this.longOpenHashSetArray[arg.ordinal()];
         LongArrayList longArrayList2 = new LongArrayList(ls.length * 2);
         int num = 0;

         for (int num2 = ls.length; num < num2; num++) {
            long longVal2 = ls[num];
            longOpenHashSet2.remove(longVal2);
            longArrayList2.add(PackedStance.REF.computeLong(longVal2, SpeedClass.REFNext));
            longArrayList2.add(longVal2);
         }

         this.ref_8.matches((LongIterable)longArrayList2, arg == CoarsePlanner.SyncMode.REF);
         if (arg == CoarsePlanner.SyncMode.REFAlt) {
            this.apply(longArrayList2);
         }
      }
   }

   public final void apply(LongArrayList longArrayList) {
      LongArrayList longArrayList2 = new LongArrayList();
      int num = 0;

      for (int num2 = longArrayList.size(); num < num2; num++) {
         long longVal2 = longArrayList.getLong(num);
         if (this.ref_8.matchesNext(longVal2)) {
            this.ref_10.update();
            MomentumRules.apply(this.refExtra, this.refSub, longVal2, this.ref_10, null, null, false, 24, null);
            this.applyMain(longVal2, this.ref_10);
            this.applyNext(longVal2, this.ref_10);
            int num3 = 0;

            for (int num4 = this.ref_10.getInt(); num3 < num4; num3++) {
               long longVal3 = this.ref_10.computeLong(num3);
               boolean flag2 = false;
               if (!this.ref_8.matchesAlt(longVal3)) {
                  longArrayList2.add(longVal3);
               }
            }
         }
      }

      this.ref_8.matches((LongIterable)longArrayList2);
   }

   public final void updateNext() {
      if (!this.list.isEmpty()) {
         Long2LongOpenHashMap long2LongOpenHashMap = new Long2LongOpenHashMap();
         IntRange intRange2 = this.ref.getIntRange();
         Iterator<CellBox> iter = this.list.iterator();
         Intrinsics.checkNotNullExpressionValue(iter, "");
         Iterator<CellBox> iter2 = iter;

         while (iter2.hasNext()) {
            CellBox cellBox = iter2.next();
            Intrinsics.checkNotNullExpressionValue(cellBox, "");
            IntRange intRange3 = cellBox.getIntRangeNext();
            int num = intRange3.getFirst();
            int num2 = intRange3.getLast();
            if (num <= num2) {
               while (true) {
                  int num3 = Math.max(cellBox.getIntRangeAlt().getFirst(), intRange2.getFirst());
                  int num4 = Math.min(cellBox.getIntRangeAlt().getLast(), intRange2.getLast());
                  if (num3 <= num4) {
                     while (true) {
                        int num5 = cellBox.getIntRange().getFirst() >> 6;
                        int num6 = cellBox.getIntRange().getLast() >> 6;
                        if (num5 <= num6) {
                           while (true) {
                              long longVal2 = BlockPos.asLong(num5, num3, num);
                              long2LongOpenHashMap.put(longVal2, long2LongOpenHashMap.get(longVal2) | this.computeLong(num5, cellBox.getIntRange()));
                              if (num5 == num6) {
                                 break;
                              }

                              num5++;
                           }
                        }

                        if (num3 == num4) {
                           break;
                        }

                        num3++;
                     }
                  }

                  if (num == num2) {
                     break;
                  }

                  num++;
               }
            }
         }

         this.list.clear();
         long[] longValArr = ((LongSet)long2LongOpenHashMap.keySet()).toLongArray();
         Intrinsics.checkNotNull(longValArr);
         ArraysKt.sort(longValArr);
         LongArrayList longArrayList2 = new LongArrayList();
         long[] longValArr2 = longValArr;
         int num7 = 0;

         for (int num8 = longValArr2.length; num7 < num8; num7++) {
            long longVal3 = longValArr2[num7];
            int num9 = BlockPos.unpackLongY(longVal3);
            int num10 = BlockPos.unpackLongZ(longVal3);
            this.refSub.apply(BlockPos.unpackLongX(longVal3), num9, num10, long2LongOpenHashMap.get(longVal3), k -> computeUnit(num9, num10, this, longArrayList2, k));
         }

         this.ref_8.matches((LongIterable)longArrayList2);
      }
   }

   public final boolean matches(CellBox arg) {
      return arg.getIntRange().getLast() - arg.getIntRange().getFirst() < 16
         && arg.getIntRangeAlt().getLast() - arg.getIntRangeAlt().getFirst() < 16
         && arg.getIntRangeNext().getLast() - arg.getIntRangeNext().getFirst() < 16;
   }

   public final long computeLong(int i, IntRange intRange) {
      int num = Math.max(intRange.getFirst() - (i << 6), 0);
      int num2 = Math.min(intRange.getLast() - (i << 6), 63);
      return num > num2 ? 0L : -1L >>> 63 - num2 & -1L << num;
   }

   public static final void apply(CoarsePlanner arg, long l, EdgeList arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      MomentumRules.apply(arg.refExtra, arg.refSub, l, arg2, false, null, 24, null);
      arg.applyAlt(l, arg2);
      arg.apply(l, arg2);
   }

   public static final void apply(CoarsePlanner arg, long l, EdgeList arg2, LongToDoubleFunction longToDoubleFunction) {
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(longToDoubleFunction, "");
      MomentumRules.apply(arg.refExtra, arg.refSub, l, arg2, false, longToDoubleFunction, 8, null);
      arg.applyAlt(l, arg2);
      arg.apply(l, arg2);
   }

   public static final void applyAlt(CoarsePlanner arg, long l, EdgeList arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      MomentumRules.apply(arg.refExtra, arg.refSub, l, arg2, null, null, false, 56, null);
      arg.applyMain(l, arg2);
      arg.applyNext(l, arg2);
   }

   public static final void apply(CoarsePlanner arg, long l, EdgeList arg2, LongPredicate longPredicate) {
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(longPredicate, "");
      MomentumRules.apply(arg.refExtra, arg.refSub, l, arg2, longPredicate, null, false, 48, null);
      arg.applyMain(l, arg2);
      arg.applyNext(l, arg2);
   }

   public static final void apply(CoarsePlanner arg, long l, EdgeList arg2, EdgeRelevance arg3) {
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      MomentumRules.apply(arg.refExtra, arg.refSub, l, arg2, null, arg3, false, 40, null);
      arg.applyMain(l, arg2);
      arg.applyNext(l, arg2);
   }

   public static final double computeDouble(CoarsePlanner arg, long l, long m) {
      return arg.refExtra.computeDouble(l, m, arg.flagAlt && m != arg.longVal);
   }

   public static final void apply(CoarsePlanner arg, Function3 function3, long l) {
      if (PackedStance.REF.computeAlt(l) != SpeedClass.REFNext || !arg.ref_8.matchesAlt(PackedStance.REF.computeLong(l, SpeedClass.REFAlt))) {
         function3.invoke(PackedStance.REF.computeIntNext(l), PackedStance.REF.computeInt(l), PackedStance.REF.computeIntAlt(l));
      }
   }

   public static final Unit computeUnit(CellBox arg, CoarsePlanner arg2, Function3 function3, long l) {
      int num = PackedStance.REF.computeIntNext(l);
      int num2 = PackedStance.REF.computeInt(l);
      int num3 = PackedStance.REF.computeIntAlt(l);
      if (arg.matches(num, num2, num3)
         && (PackedStance.REF.computeAlt(l) != SpeedClass.REFNext || !arg2.ref_8.matchesAlt(PackedStance.REF.computeLong(l, SpeedClass.REFAlt)))) {
         function3.invoke(num, num2, num3);
      }

      return Unit.INSTANCE;
   }

   public static final void apply(Function1 function1, long l) {
      function1.invoke(l);
   }

   public static final LongArrayList computeLongArrayList(long l) {
      return new LongArrayList();
   }

   public static final Double computeDouble(Function2 function2, Object object, Object object2) {
      return (Double)function2.invoke(object, object2);
   }

   public static final boolean checkNext() {
      return false;
   }

   public static final boolean checkMain() {
      return false;
   }

   public static final boolean checkSub() {
      return false;
   }

   public static final boolean checkAlt() {
      return false;
   }

   public static final boolean checkExtra() {
      return false;
   }

   public static final boolean matches(Stance arg, CoarseEdge arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return Intrinsics.areEqual(arg2.getCore(), arg);
   }

   public static final Comparable computeComparableAlt(CoarseEdge arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getDoubleAlt();
   }

   public static final Comparable computeComparable(CoarseEdge arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getInt();
   }

   public static final boolean check() {
      return false;
   }

   public static final Unit computeUnit(
      List list,
      IntRef intRef,
      IntRef intRef2,
      LongOpenHashSet longOpenHashSet,
      CoarsePlanner arg,
      Long2DoubleOpenHashMap long2DoubleOpenHashMap,
      int i,
      int j,
      long l
   ) {
      int num = PackedStance.REF.computeIntNext(l);
      int num2 = PackedStance.REF.computeInt(l);
      int num3 = PackedStance.REF.computeIntAlt(l);
      List list5 = list;
      boolean flag2 = false;
      boolean flag3;
      if (list5 instanceof Collection && ((Collection)list5).isEmpty()) {
         flag3 = false;
      } else {
         Iterator iter = list5.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag3 = false;
               break;
            }

            Object obj = iter.next();
            Stance stance = (Stance)obj;
            boolean flag4 = false;
            if (Math.abs(num - stance.getIntExtra()) <= i && Math.abs(num3 - stance.getInt()) <= i && Math.abs(num2 - stance.getIntSub()) <= j) {
               flag3 = true;
               break;
            }
         }
      }

      if (flag3
         || (intRef.element <= num2 ? num2 <= intRef2.element : false) && longOpenHashSet.contains(PathingChunk.REF.computeLong(num >> 4, num3 >> 4))) {
         double dVal = arg.ref_8.computeDouble(l);
         if (Math.abs(dVal) <= Double.MAX_VALUE) {
            long2DoubleOpenHashMap.put(l, dVal);
         }

         return Unit.INSTANCE;
      } else {
         return Unit.INSTANCE;
      }
   }

   public static final Unit computeUnit(
      CellBox arg, List list, boolean bl, CoarsePlanner arg2, List list2, List list3, List list4, LongOpenHashSet longOpenHashSet, long l
   ) {
      if (!arg.matches(PackedStance.REF.computeIntNext(l), PackedStance.REF.computeInt(l), PackedStance.REF.computeIntAlt(l))) {
         return Unit.INSTANCE;
      }

      long longVal2 = PackedStance.REF.computeLong(l);
      if (CoarseEdgeCache.REF.matches(list, longVal2) && (!bl || !arg2.refSub.matches(longVal2))
         || arg2.refSub.matches(list2, longVal2)
         || arg2.refSub.matchesAlt(list3, longVal2)
         || CoarseEdgeCache.REF.matches(list4, longVal2)) {
         longOpenHashSet.add(longVal2);
      }

      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(int i, int j, CoarsePlanner arg, LongArrayList longArrayList, int k) {
      for (SpeedClass speedClass : SpeedClass.getEnumEntries()) {
         long longVal2 = PackedStance.REF.computeLong(k, i, j, speedClass);
         boolean flag2 = false;
         if (!arg.ref_8.matchesAlt(longVal2)) {
            longArrayList.add(longVal2);
         }
      }

      return Unit.INSTANCE;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public final class ForwardClosure {
      public kuro.neo.pathing.coarse.CoarsePlanner refAlt;

      @NotNull
      public LongOpenHashSet longOpenHashSet;
      @NotNull
      public LongHeapPriorityQueue longHeapPriorityQueue;
      public boolean flag;
      @NotNull
      public final EdgeList ref;

      public ForwardClosure(long l) {
         LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
         LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
         CoarsePlanner.ForwardClosure forwardClosure = this;
         boolean flag2 = false;
         longOpenHashSet3.add(l);
         forwardClosure.longOpenHashSet = longOpenHashSet2;
         LongHeapPriorityQueue longHeapPriorityQueue2 = new LongHeapPriorityQueue((a, b) -> CoarsePlanner.ForwardClosure.computeInt(CoarsePlanner.this, a, b));
         LongHeapPriorityQueue longHeapPriorityQueue3 = longHeapPriorityQueue2;
         forwardClosure = this;
         flag2 = false;
         longHeapPriorityQueue3.enqueue(l);
         forwardClosure.longHeapPriorityQueue = longHeapPriorityQueue2;
         this.ref = new EdgeList(0, 1, null);
      }

      public final int getInt() {
         return this.longOpenHashSet.size();
      }

      public final boolean matches(int i) {
         if (this.flag) {
            return false;
         }

         CoarsePlanner coarsePlanner = CoarsePlanner.this;

         for (int num = 0; num < i; num++) {
            boolean longOpenHashSet3 = false;
            if (this.longHeapPriorityQueue.isEmpty()) {
               return true;
            }

            long flag2 = this.longHeapPriorityQueue.dequeueLong();
            if (Math.abs(coarsePlanner.ref_8.computeDoubleMain(flag2)) <= Double.MAX_VALUE) {
               this.flag = true;
               return false;
            }

            this.ref.update();
            coarsePlanner.refAux.computeAlt(flag2, this.ref);
            int longHeapPriorityQueue2 = 0;

            for (int longHeapPriorityQueue3 = this.ref.getInt(); longHeapPriorityQueue2 < longHeapPriorityQueue3; longHeapPriorityQueue2++) {
               long longVal2 = this.ref.computeLong(longHeapPriorityQueue2);
               if (longVal2 == coarsePlanner.longVal) {
                  this.flag = true;
                  return false;
               }

               if (this.longOpenHashSet.add(longVal2)) {
                  this.longHeapPriorityQueue.enqueue(longVal2);
               }
            }
         }

         return false;
      }

      public static final int computeInt(CoarsePlanner arg, long l, long m) {
         return Double.compare(arg.ref_8.computeDoubleSub(l), arg.ref_8.computeDoubleSub(m));
      }
   }

   public enum SyncMode {
      REF,
      REFAlt,
      REFNext;
      public static final kotlin.enums.EnumEntries<SyncMode> enumEntries = kotlin.enums.EnumEntriesKt.enumEntries(values());


      @NotNull
      public static EnumEntries<CoarsePlanner.SyncMode> getEnumEntries() {
         return enumEntries;
      }
   }
}
