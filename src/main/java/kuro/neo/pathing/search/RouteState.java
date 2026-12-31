package kuro.neo.pathing.search;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView2;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import org.jetbrains.annotations.NotNull;

public final class RouteState {
   @NotNull
   public final SnapshotSimulationEnvironment fv;
   @NotNull
   public CoarseRoutePlan fw;
   @NotNull
   public HorizontalPoint2 fx;
   @NotNull
   public Map<Stance, Integer> fy;
   public long longVal;

   public RouteState(@NotNull CoarseRoutePlan arg, @NotNull SnapshotSimulationEnvironment arg2) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.fv = arg2;
      this.fw = arg;
      this.fx = CoarseVoxelView2.compute(this.getNext(), this.fv);
      this.fy = this.computeMap(arg);
      this.longVal = arg.getLongAlt();
   }

   @NotNull
   public final CoarseRoutePlan get() {
      return this.fw;
   }

   @NotNull
   public final Stance getNext() {
      return this.fw.get();
   }

   @NotNull
   public final HorizontalPoint2 getAlt() {
      return this.fx;
   }

   @NotNull
   public final Map<Stance, Integer> getMap() {
      return this.fy;
   }

   public final long getLong() {
      return this.longVal;
   }

   public final void apply(long l) {
      this.longVal = Math.max(this.longVal, l);
   }

   public final void apply(@NotNull CoarseRoutePlan arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.fw = arg;
      this.fx = CoarseVoxelView2.compute(this.getNext(), this.fv);
      this.fy = this.computeMap(arg);
   }

   public final Map<Stance, Integer> computeMap(CoarseRoutePlan arg) {
      Iterable items = CollectionsKt.withIndex(arg.getListAlt());
      boolean flag = false;
      int num = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(items, 10)), 16);
      Iterable items2 = items;
      Map map = new LinkedHashMap(num);
      boolean flag2 = false;

      for (Object obj : items2) {
         Map map2 = map;
         IndexedValue indexedValue = (IndexedValue)obj;
         boolean flag3 = false;
         int num2 = indexedValue.component1();
         Stance stance = (Stance)indexedValue.component2();
         Pair pair = TuplesKt.to(stance, num2);
         map2.put(pair.getFirst(), pair.getSecond());
      }

      return map;
   }
}
