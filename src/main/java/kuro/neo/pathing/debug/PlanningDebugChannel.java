package kuro.neo.pathing.debug;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.neo.lambda.Lambda;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.coarse.CoarsePlanner;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.rollout.TrajectoryDiagnostic;
import kuro.neo.pathing.rollout.TrajectoryRollout;
import kuro.neo.pathing.search.CandidatePath;
import kuro.neo.pathing.search.SearchProbe;
import kuro.neo.pathing.search.SearchStats;
import kuro.neo.pathing.search.SearchTreeView;
import kuro.neo.pathing.world.CoarseVoxelView;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class PlanningDebugChannel implements SearchProbe {
   @NotNull
   public static final PlanningDebugChannel REF = new PlanningDebugChannel();
   public static final int COUNT = 500;
   public static volatile boolean flag;
   @Nullable
   public static volatile CoarseRoutePlan ref;
   @Nullable
   public static volatile List<PlanningDebugChannel.Attempt> list;
   @NotNull
   public static volatile List<CandidatePath> listAlt = CollectionsKt.emptyList();
   @NotNull
   public static volatile List<ImprovementDiff> listNext = CollectionsKt.emptyList();
   @Nullable
   public static volatile SearchTreeView refAlt;
   @Nullable
   public static volatile SearchStats refNext;
   public static volatile boolean flagAlt;
   public static volatile boolean flagNext;
   public static volatile long longVal;
   public static volatile boolean flagMain;
   @Nullable
   public static volatile PlanningDebugChannel.CoarseSample refMain;
   @Nullable
   public static volatile SearchStats refSub;
   @NotNull
   public static volatile String text = "";
   @Nullable
   public static volatile PlanningDebugChannel.GraphSample refExtra;
   @NotNull
   public static volatile PlanningDebugChannel.GraphViewLimits refCore = new PlanningDebugChannel.GraphViewLimits(0.0, 0, 0, 7, null);
   @NotNull
   public static final ArrayDeque<PlanningDebugChannel.Attempt> arrayDeque = new ArrayDeque();
   public static final boolean FLAG = Boolean.getBoolean("lambda.pathing.dumpFailures");
   public static final int COUNTAlt = 32;
   public static final long LONGVAL = 1500L;
   public static final int COUNTNext = 2;

   public final boolean checkNext() {
      return flag;
   }

   @Nullable
   public final CoarseRoutePlan getNext() {
      return ref;
   }

   // $VF: Extended synchronized range to monitorexit
   @NotNull
   public final List<PlanningDebugChannel.Attempt> getList() {
      List list3 = list;
      if (list == null) {
         synchronized (arrayDeque) {
            boolean flag2 = false;
            ArrayList list4 = new ArrayList((Collection)arrayDeque);
            ArrayList list5 = list4;
            boolean flag3 = false;
            list = list5;
            ArrayList list6 = list4;
            list3 = list6;
         }

         list3 = list3;
      }

      return list3;
   }

   @NotNull
   public final List<CandidatePath> getListNext() {
      return listAlt;
   }

   @NotNull
   public final List<ImprovementDiff> getListAlt() {
      return listNext;
   }

   public final void apply(@NotNull ImprovementDiff arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      listNext = CollectionsKt.takeLast(CollectionsKt.plus(listNext, arg), 500);
   }

   @Override
   public boolean checkExtra() {
      return flag;
   }

   @Override
   public boolean checkSub() {
      return flag && flagAlt;
   }

   @Override
   public void apply(@NotNull List<CandidatePath> list) {
      Intrinsics.checkNotNullParameter(list, "");
      if (flag) {
         listAlt = list;
      }
   }

   @Nullable
   public final SearchTreeView get() {
      return refAlt;
   }

   @Nullable
   public final SearchStats getSub() {
      return refNext;
   }

   public final boolean check() {
      return flagAlt;
   }

   public final void apply(boolean bl) {
      flagAlt = bl;
   }

   public final boolean checkAlt() {
      return flagNext;
   }

   public final void applyNext(boolean bl) {
      flagNext = bl;
   }

   public final void applyAlt(@NotNull CoarsePlanner arg, @NotNull Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      if (flag && flagNext) {
         if (System.currentTimeMillis() - longVal >= 1500L) {
            this.apply(arg, vec3d);
         }
      }
   }

   public final boolean checkMain() {
      return flagMain;
   }

   public final void applyAlt(boolean bl) {
      flagMain = bl;
   }

   @Nullable
   public final PlanningDebugChannel.CoarseSample getAlt() {
      return refMain;
   }

   public final void apply(@NotNull PlanningDebugChannel.CoarseSample arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (flag) {
         refMain = arg;
      }
   }

   @Nullable
   public final SearchStats getExtra() {
      return refSub;
   }

   @NotNull
   public final String getText() {
      return text;
   }

   public final void apply(@NotNull SearchStats arg, @NotNull String string) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(string, "");
      refSub = arg;
      text = string;
   }

   @Override
   public void apply(@NotNull SearchTreeView arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (flag) {
         refAlt = arg;
      }
   }

   @Override
   public void apply(@NotNull SearchStats arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (flag) {
         refNext = arg;
      }
   }

   @Override
   public void apply(int i, @NotNull PathingSection arg, boolean bl, @NotNull Stance arg2, @NotNull String string) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(string, "");
      if (FLAG) {
         Logger logger = Lambda.REF.getLogger();
         Object[] objArr = new Object[]{arg.getIntMain(), arg.getInt(), arg.getIntNext(), bl, i, arg2, MovementId.compute(string)};
         logger.info("[blocked] section ({}, {}, {}) loadable={} frame={} anchor={} action={}", objArr);
      }
   }

   @Nullable
   public final PlanningDebugChannel.GraphSample getMain() {
      return refExtra;
   }

   public final void apply(@NotNull CoarsePlanner arg, @NotNull Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      if (flag) {
         longVal = System.currentTimeMillis();
         Stance stance = arg.getNext();
         CoarseVoxelView coarseVoxelView = arg.getMain();
         PlanningDebugChannel.GraphViewLimits graphViewLimits = refCore;
         double dVal = graphViewLimits.getDouble() * graphViewLimits.getDouble();
         int num = (int)Math.ceil(graphViewLimits.getDouble()) + 1;
         int num2 = (int)Math.floor(vec3d.x);
         int num3 = (int)Math.floor(vec3d.y);
         int num4 = (int)Math.floor(vec3d.z);
         CellBox cellBox = new CellBox(new IntRange(num2 - num, num2 + num), new IntRange(num3 - num, num3 + num), new IntRange(num4 - num, num4 + num));
         ArrayList list3 = new ArrayList();
         arg.apply(cellBox, (x, y, z) -> computeUnit(vec3d, dVal, list3, arg, x, y, z));
         List list4 = list3;
         Function1[] fnArr = new Function1[]{item -> computeComparable((PlanningDebugChannel.SampledStance)item), item -> computeComparableAlt((PlanningDebugChannel.SampledStance)item)};
         CollectionsKt.sortWith(list4, ComparisonsKt.compareBy(fnArr));
         list4 = list3.subList(0, Math.min(list3.size(), graphViewLimits.getIntNext()));
         Intrinsics.checkNotNullExpressionValue(list4, "");
         List list5 = list4;
         HashSet set = new HashSet(list5);
         boolean flag2 = false;
         Iterable items = set;
         ArrayList list6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
         boolean flag3 = false;

         for (Object obj : items) {
            PlanningDebugChannel.SampledStance sampledStance = (PlanningDebugChannel.SampledStance)obj;
            ArrayList list7 = list6;
            boolean flag4 = false;
            list7.add(sampledStance.get());
         }

         List list8 = list6;
         set = CollectionsKt.toHashSet(list8);
         items = list5;
         boolean flag5 = false;
         Iterable items2 = items;
         ArrayList list9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag6 = false;

         for (Object obj2 : items2) {
            PlanningDebugChannel.SampledStance sampledStance2 = (PlanningDebugChannel.SampledStance)obj2;
            ArrayList list10 = list9;
            boolean flag7 = false;
            list10.add(
               new PlanningDebugChannel.GraphNode(
                  REF.computeVec3d(coarseVoxelView, sampledStance2.get()), sampledStance2.getDoubleAlt(), arg.matchesAlt(sampledStance2.get()), arg.matchesNext(sampledStance2.get())
               )
            );
         }

         List list11 = list9;
         int num5 = 0;
         list6 = new ArrayList();
         Iterable items3 = list8;
         boolean flag8 = false;

         for (Object obj3 : items3) {
            Stance stance2 = (Stance)obj3;
            boolean flag9 = false;
            Map map = arg.computeMap(stance2);
            HashMap map2 = new HashMap();
            Iterable items4 = arg.computeList(stance2);
            boolean flag10 = false;

            for (Object obj4 : items4) {
               CoarseEdge coarseEdge = (CoarseEdge)obj4;
               boolean flag11 = false;
               CoarseEdge coarseEdge2 = (CoarseEdge)map2.get(coarseEdge.getCore());
               if (coarseEdge2 == null || coarseEdge.getDoubleAlt() < coarseEdge2.getDoubleAlt()) {
                  map2.put(coarseEdge.getCore(), coarseEdge);
               }
            }

            Map map3 = map;
            boolean flag12 = false;
            LinkedHashMap map4 = new LinkedHashMap();

            for (Entry mapEntry : (Iterable<Entry>)map3.entrySet()) {
               Stance stance3 = (Stance)mapEntry.getKey();
               boolean flag13 = false;
               if (set.contains(stance3) && (!Intrinsics.areEqual(stance3, stance) || !arg.matchesNext(stance2))) {
                  map4.put(mapEntry.getKey(), mapEntry.getValue());
               }
            }

            Map map5 = map4;
            if (!map5.isEmpty()) {
               Iterable items5 = map5.entrySet();
               boolean flag14 = false;
               Iterator iter = items5.iterator();
               Object obj5;
               if (!iter.hasNext()) {
                  obj5 = null;
               } else {
                  Object obj6 = iter.next();
                  if (!iter.hasNext()) {
                     obj5 = obj6;
                  } else {
                     Entry mapEntry2 = (Entry)obj6;
                     boolean flag15 = false;
                     Stance stance4 = (Stance)mapEntry2.getKey();
                     double dVal2 = ((Number)mapEntry2.getValue()).doubleValue();
                     double dVal3 = dVal2 + arg.computeDouble(stance4);

                     do {
                        Object obj7 = iter.next();
                        Entry mapEntry3 = (Entry)obj7;
                        boolean flag16 = false;
                        Stance stance5 = (Stance)mapEntry3.getKey();
                        double dVal4 = ((Number)mapEntry3.getValue()).doubleValue();
                        double dVal5 = dVal4 + arg.computeDouble(stance5);
                        if (Double.compare(dVal3, dVal5) > 0) {
                           obj6 = obj7;
                           dVal3 = dVal5;
                        }
                     } while (iter.hasNext());

                     obj5 = obj6;
                  }
               }

               Stance stance6 = null;
               label149: {
                  Entry mapEntry4 = (Entry)obj5;
                  if (mapEntry4 != null) {
                     Entry mapEntry5 = mapEntry4;
                     Entry mapEntry6 = mapEntry5;
                     boolean flag17 = false;
                     Stance stance7 = (Stance)mapEntry6.getKey();
                     double dVal6 = ((Number)mapEntry6.getValue()).doubleValue();
                     Entry mapEntry7 = Math.abs(dVal6 + arg.computeDouble(stance7)) <= Double.MAX_VALUE ? mapEntry5 : null;
                     if (mapEntry7 != null) {
                        stance6 = (Stance)mapEntry7.getKey();
                        break label149;
                     }
                  }

                  stance6 = null;
               }

               Stance stance8 = stance6;
               num5 += map5.size();
               if (list6.size() < graphViewLimits.getIntAlt()) {
                  Map map6 = map5;
                  boolean flag18 = false;

                  for (Entry mapEntry8 : (Iterable<Entry>)map6.entrySet()) {
                     Entry mapEntry9 = mapEntry8;
                     boolean flag19 = false;
                     Stance stance9 = (Stance)mapEntry9.getKey();
                     double dVal7 = ((Number)mapEntry9.getValue()).doubleValue();
                     if (list6.size() < graphViewLimits.getIntAlt()) {
                        Collection coll = list6;
                        Vec3d vec = REF.computeVec3d(coarseVoxelView, stance2);
                        Vec3d vec2 = REF.computeVec3d(coarseVoxelView, stance9);
                        boolean flag20 = Intrinsics.areEqual(stance9, stance8);
                        double dVal8 = arg.computeDouble(stance9);
                        CoarseEdge coarseEdge3 = (CoarseEdge)map2.get(stance9);
                        coll.add(
                           new PlanningDebugChannel.GraphEdge(vec, vec2, dVal7, flag20, dVal8, coarseEdge3 != null ? coarseEdge3.getText() : null, null)
                        );
                     }
                  }
               }
            }
         }

         Iterable items6 = list11;
         flag6 = false;
         Iterable items7 = items6;
         ArrayList list12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items6, 10));
         boolean flag21 = false;

         for (Object obj8 : items7) {
            PlanningDebugChannel.GraphNode graphNode = (PlanningDebugChannel.GraphNode)obj8;
            ArrayList list13 = list12;
            boolean flag22 = false;
            list13.add(graphNode.getDouble());
         }

         items6 = list12;
         flag6 = false;
         items7 = items6;
         list12 = new ArrayList();
         flag21 = false;

         for (Object obj9 : items7) {
            double dVal9 = ((Number)obj9).doubleValue();
            boolean flag23 = false;
            if (Math.abs(dVal9) <= Double.MAX_VALUE) {
               list12.add(obj9);
            }
         }

         List list14 = list12;
         List list15 = list6;
         Double dObj = CollectionsKt.minOrNull((Iterable<Double>)list14);
         double dVal10 = dObj != null ? dObj : 0.0;
         Double dObj2 = CollectionsKt.maxOrNull((Iterable<Double>)list14);
         refExtra = new PlanningDebugChannel.GraphSample(list11, list15, dVal10, dObj2 != null ? dObj2 : 0.0, arg.getIntAlt(), num5);
      }
   }

   public final Vec3d computeVec3d(CoarseVoxelView arg, Stance arg2) {
      return new Vec3d(
         arg2.getIntExtra() + 0.5, arg2.getIntSub() + arg.computeDouble(arg2.getIntExtra(), arg2.getIntSub() - 1, arg2.getInt()), arg2.getInt() + 0.5
      );
   }

   public final double computeDouble(Stance arg, Vec3d vec3d) {
      double dVal = arg.getIntExtra() + 0.5 - vec3d.x;
      double dVal2 = arg.getIntSub() - vec3d.y;
      double dVal3 = arg.getInt() + 0.5 - vec3d.z;
      return dVal * dVal + dVal2 * dVal2 + dVal3 * dVal3;
   }

   public final void apply(boolean bl, @NotNull PlanningDebugChannel.GraphViewLimits arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      refCore = arg;
      this.updateAlt();
      flag = bl;
   }

   public static void apply(PlanningDebugChannel arg, boolean bl, PlanningDebugChannel.GraphViewLimits arg2, int i, Object object) {
      if ((i & 2) != 0) {
         arg2 = new PlanningDebugChannel.GraphViewLimits(0.0, 0, 0, 7, null);
      }

      arg.apply(bl, arg2);
   }

   public final void apply(@NotNull CoarseRoutePlan arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (flag) {
         ref = arg;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @Override
   public void apply(@NotNull TrajectoryRollout arg, boolean bl, @Nullable TrajectoryDiagnostic arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (flag) {
         synchronized (arrayDeque) {
            boolean flag2 = false;
            ((Collection)arrayDeque).add(new PlanningDebugChannel.Attempt(arg, bl));

            while (arrayDeque.size() > 32) {
               arrayDeque.removeFirst();
            }

            list = null;
            Unit unit = Unit.INSTANCE;
         }
      }
   }

   public final void update() {
      flag = false;
      ref = null;
      refSub = null;
      text = "";
      refExtra = null;
      refMain = null;
      listNext = CollectionsKt.emptyList();
      this.updateAlt();
   }

   // $VF: Extended synchronized range to monitorexit
   public final void updateAlt() {
      synchronized (arrayDeque) {
         boolean flag2 = false;
         arrayDeque.clear();
         list = null;
         Unit unit = Unit.INSTANCE;
      }

      listAlt = CollectionsKt.emptyList();
      refAlt = null;
      refNext = null;
   }

   public static final Unit computeUnit(Vec3d vec3d, double d, ArrayList arrayList, CoarsePlanner arg, int i, int j, int k) {
      Stance stance = new Stance(i, j, k);
      double dVal = REF.computeDouble(stance, vec3d);
      if (dVal <= d) {
         arrayList.add(new PlanningDebugChannel.SampledStance(stance, dVal, arg.computeDouble(stance)));
      }

      return Unit.INSTANCE;
   }

   public static final Comparable computeComparable(PlanningDebugChannel.SampledStance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return !(Math.abs(arg.getDoubleAlt()) <= Double.MAX_VALUE);
   }

   public static final Comparable computeComparableAlt(PlanningDebugChannel.SampledStance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getDouble();
   }

   public static final class Attempt {
      @NotNull
      public final TrajectoryRollout ref;
      public final boolean flag;
      @NotNull
      public final Lazy lazy;

      public Attempt(@NotNull TrajectoryRollout arg, boolean bl) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref = arg;
         this.flag = bl;
         this.lazy = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> computeArrayList(this));
      }

      public final boolean check() {
         return this.flag;
      }

      @NotNull
      public final List<Vec3d> getList() {
         Lazy lazy2 = this.lazy;
         return (List<Vec3d>)lazy2.getValue();
      }

      public static final ArrayList computeArrayList(PlanningDebugChannel.Attempt arg) {
         List lazy2 = arg.ref.getListNext();
         ArrayList list3 = new ArrayList(lazy2.size() / 2 + 2);
         list3.add(arg.ref.get().getVec3d());
         int num = lazy2.size() + -1;
         byte byteVal = 0;
         int num2 = ProgressionUtilKt.getProgressionLastElement(0, num, 2);
         if (byteVal <= num2) {
            while (true) {
               list3.add(((SimulatedTrajectoryFrame)lazy2.get(byteVal)).getAlt().getVec3d());
               if (byteVal == num2) {
                  break;
               }

               byteVal += 2;
            }
         }

         if (!lazy2.isEmpty() && (lazy2.size() - 1) % 2 != 0) {
            list3.add(((SimulatedTrajectoryFrame)CollectionsKt.last(lazy2)).getAlt().getVec3d());
         }

         return list3;
      }
   }

   public static final class CoarseSample {
      public final long longVal;
      public final int count;
      public final int countAlt;
      public final long longValAlt;

      public CoarseSample(long l, int i, int j, long m) {
         this.longVal = l;
         this.count = i;
         this.countAlt = j;
         this.longValAlt = m;
      }

      public final long getLongAlt() {
         return this.longVal;
      }

      public final int getInt() {
         return this.count;
      }

      public final int getIntAlt() {
         return this.countAlt;
      }

      public final long getLong() {
         return this.longValAlt;
      }
   }

   public static final class GraphEdge {
      @NotNull
      public final Vec3d vec3d;
      @NotNull
      public final Vec3d vec3dAlt;
      public final double value;
      public final boolean flag;
      public final double valueAlt;
      @Nullable
      public final String text;

      public GraphEdge(Vec3d vec3d, Vec3d vec3d2, double d, boolean bl, double e, String string) {
         super();
         Intrinsics.checkNotNullParameter(vec3d, "");
         Intrinsics.checkNotNullParameter(vec3d2, "");
         this.vec3d = vec3d;
         this.vec3dAlt = vec3d2;
         this.value = d;
         this.flag = bl;
         this.valueAlt = e;
         this.text = string;
      }

      @NotNull
      public final Vec3d getVec3d() {
         return this.vec3d;
      }

      @NotNull
      public final Vec3d getVec3dAlt() {
         return this.vec3dAlt;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final boolean check() {
         return this.flag;
      }

      public final double getDouble() {
         return this.valueAlt;
      }

      @Nullable
      public final String getText() {
         return this.text;
      }

      public GraphEdge(Vec3d vec3d, Vec3d vec3d2, double d, boolean bl, double e, String string, DefaultConstructorMarker defaultConstructorMarker) {
         this(vec3d, vec3d2, d, bl, e, string);
      }
   }

   public static final class GraphNode {
      @NotNull
      public final Vec3d vec3d;
      public final double value;
      public final boolean flag;
      public final boolean flagAlt;

      public GraphNode(@NotNull Vec3d vec3d, double d, boolean bl, boolean bl2) {
         super();
         Intrinsics.checkNotNullParameter(vec3d, "");
         this.vec3d = vec3d;
         this.value = d;
         this.flag = bl;
         this.flagAlt = bl2;
      }

      @NotNull
      public final Vec3d getVec3d() {
         return this.vec3d;
      }

      public final double getDouble() {
         return this.value;
      }

      public final boolean checkAlt() {
         return this.flag;
      }

      public final boolean check() {
         return this.flagAlt;
      }
   }

   public static final class GraphSample {
      @NotNull
      public final List<PlanningDebugChannel.GraphNode> list;
      @NotNull
      public final List<PlanningDebugChannel.GraphEdge> listAlt;
      public final double value;
      public final double valueAlt;
      public final int count;
      public final int countAlt;

      public GraphSample(
         @NotNull List<PlanningDebugChannel.GraphNode> list, @NotNull List<PlanningDebugChannel.GraphEdge> list2, double d, double e, int i, int j
      ) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(list2, "");
         this.list = list;
         this.listAlt = list2;
         this.value = d;
         this.valueAlt = e;
         this.count = i;
         this.countAlt = j;
      }

      @NotNull
      public final List<PlanningDebugChannel.GraphNode> getListAlt() {
         return this.list;
      }

      @NotNull
      public final List<PlanningDebugChannel.GraphEdge> getList() {
         return this.listAlt;
      }

      public final double getDouble() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }

      public final int getIntAlt() {
         return this.count;
      }

      public final int getInt() {
         return this.countAlt;
      }
   }

   public static final class GraphViewLimits {
      public final double value;
      public final int count;
      public final int countAlt;

      public GraphViewLimits(double d, int i, int j) {
         this.value = d;
         this.count = i;
         this.countAlt = j;
      }

      public GraphViewLimits(double d, int i, int j, int k, DefaultConstructorMarker defaultConstructorMarker) {
         this(((k & 1) != 0 ? 48.0 : d), ((k & 2) != 0 ? 3072 : i), ((k & 4) != 0 ? 12288 : j));
      }

      public final double getDouble() {
         return this.value;
      }

      public final int getIntNext() {
         return this.count;
      }

      public final int getIntAlt() {
         return this.countAlt;
      }

      public final double getDoubleAlt() {
         return this.value;
      }

      public final int getIntMain() {
         return this.count;
      }

      public final int getInt() {
         return this.countAlt;
      }

      @NotNull
      public final PlanningDebugChannel.GraphViewLimits compute(double d, int i, int j) {
         return new PlanningDebugChannel.GraphViewLimits(d, i, j);
      }

      public static PlanningDebugChannel.GraphViewLimits compute(PlanningDebugChannel.GraphViewLimits arg, double d, int i, int j, int k, Object object) {
         if ((k & 1) != 0) {
            d = arg.value;
         }

         if ((k & 2) != 0) {
            i = arg.count;
         }

         if ((k & 4) != 0) {
            j = arg.countAlt;
         }

         return arg.compute(d, i, j);
      }

      @NotNull
      @Override
      public String toString() {
         return "GraphViewLimits(radius=" + this.value + ", cells=" + this.count + ", edges=" + this.countAlt + ")";
      }

      @Override
      public int hashCode() {
         int num = Double.hashCode(this.value);
         num = num * 31 + Integer.hashCode(this.count);
         return num * 31 + Integer.hashCode(this.countAlt);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof PlanningDebugChannel.GraphViewLimits graphViewLimits)) {
            return false;
         } else if (Double.compare(this.value, graphViewLimits.value) != 0) {
            return false;
         } else {
            return this.count != graphViewLimits.count ? false : this.countAlt == graphViewLimits.countAlt;
         }
      }

      public GraphViewLimits() {
         this(0.0, 0, 0, 7, null);
      }
   }

   public static final class SampledStance {
      @NotNull
      public final Stance ref;
      public final double value;
      public final double valueAlt;

      public SampledStance(@NotNull Stance arg, double d, double e) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref = arg;
         this.value = d;
         this.valueAlt = e;
      }

      @NotNull
      public final Stance get() {
         return this.ref;
      }

      public final double getDouble() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }
   }
}
