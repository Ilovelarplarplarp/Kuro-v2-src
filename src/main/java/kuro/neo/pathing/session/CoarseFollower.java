package kuro.neo.pathing.session;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.core.CoreComponent13;
import kuro.neo.pathing.actions.BodyState;
import kuro.neo.pathing.coarse.BreathingStops;
import kuro.neo.pathing.coarse.CoarsePlanner;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.coarse.CoarseValueField;
import kuro.neo.pathing.coarse.FieldEdges;
import kuro.neo.pathing.coarse.FieldLabels;
import kuro.neo.pathing.coarse.SimpleMoveLibrary;
import kuro.neo.pathing.coarse.SpeedClass;
import kuro.neo.pathing.coarse.SwitchableValueField;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.debug.PlanningDebugChannel;
import kuro.neo.pathing.search.LegSource;
import kuro.neo.pathing.search.PlanLeg;
import kuro.neo.pathing.search.WorldLink;
import kuro.neo.pathing.search.WorldSyncResult;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.streaming.PathingWorld;
import kuro.neo.pathing.world.streaming.WorldEventBatch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class CoarseFollower implements AutoCloseable, WorldLink, LegSource {
   @NotNull
   public static final CoarseFollower.Companion lj = new CoarseFollower.Companion();
   @NotNull
   public final CoarseService lk;
   @Nullable
   public final PathingWorld ll;
   @NotNull
   public final CoarseVoxelView lm;
   public int jf;
   public final boolean ln;
   public final boolean lo;
   public final boolean lp;
   @Nullable
   public final PathingWorld.WorldEvents lq;
   @Nullable
   public final Long lr;
   @NotNull
   public FieldEdges ls;
   @NotNull
   public CoarseService.Frame lt;
   public boolean lu;
   public int lv;
   public long lw;
   @Nullable
   public CoarseFollower.Breath lx;
   @NotNull
   public List<Stance> list;
   @NotNull
   public final ArrayDeque<CoarseFollower.Position> ly;
   @Nullable
   public CoarseRoutePlan lz;
   @NotNull
   public final HashSet<Pair<Stance, Stance>> lA;
   @NotNull
   public final HashMap<Integer, List<CoarseService.Frame>> lB;
   @NotNull
   public final SwitchableValueField lC;
   @Deprecated
   public static final int lD = 16;

   public CoarseFollower(
      @NotNull CoarseService arg,
      @Nullable PathingWorld arg2,
      @NotNull CoarseVoxelView arg3,
      int i,
      @NotNull CoarseService.Frame arg4,
      int j,
      boolean bl,
      boolean bl2,
      boolean bl3
   ) {
      super();
      Long longObj;
      label25: {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(arg4, "");
         this.lk = arg;
         this.ll = arg2;
         this.lm = arg3;
         this.jf = i;
         this.ln = bl;
         this.lo = bl2;
         this.lp = bl3;
         this.lq = this.ll != null ? this.ll.getSub() : null;
         if (this.lq != null) {
            WorldEventBatch worldEventBatch = this.lq.get();
            if (worldEventBatch != null) {
               longObj = worldEventBatch.getLong();
               break label25;
            }
         }

         longObj = null;
      }

      this.lr = longObj;
      CoarseVoxelView coarseVoxelView = this.lm;
      SimpleMoveLibrary simpleMoveLibrary = this.lk.get();
      int num = this.lk.getInt();
      CoarseService coarseService = this.lk;
      SimpleMoveLibrary simpleMoveLibrary2 = simpleMoveLibrary;
      CoarseVoxelView coarseVoxelView2 = coarseVoxelView;
      CoarseFollower coarseFollower = this;
      ArrayList list2 = new ArrayList(num);

      for (int num2 = 0; num2 < num; num2++) {
         int num3 = num2;
         int num4 = num3;
         ArrayList list3 = list2;
         boolean flag = false;
         list3.add(coarseService.computeNext(num4));
      }

      List list4 = list2;
      List list5 = list4;
      SimpleMoveLibrary simpleMoveLibrary3 = simpleMoveLibrary2;
      CoarseVoxelView coarseVoxelView3 = coarseVoxelView2;
      coarseFollower.ls = new FieldEdges(coarseVoxelView3, simpleMoveLibrary3, list5);
      this.lt = arg4;
      this.list = CollectionsKt.emptyList();
      this.ly = new ArrayDeque();
      this.lA = new HashSet<>();
      this.lB = new HashMap<>();
      this.lC = new SwitchableValueField(this.ls.compute(arg4.getNext(), arg4.getAlt(), arg4.getLong()));
      Map map = this.lB;
      Integer numObj = this.jf;
      CoarseService.Frame[] frameArr = new CoarseService.Frame[]{arg4};
      list2 = CollectionsKt.arrayListOf(frameArr);
      map.put(numObj, list2);
      this.apply(arg4.get(), (Stance)CollectionsKt.first(arg4.get().getListAlt()), j);
   }

   public CoarseFollower(
      CoarseService arg,
      PathingWorld arg2,
      CoarseVoxelView arg3,
      int i,
      CoarseService.Frame arg4,
      int j,
      boolean bl,
      boolean bl2,
      boolean bl3,
      int k,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, i, arg4, ((k & 32) != 0 ? 300 : j), ((k & 64) != 0 ? true : bl), ((k & 128) != 0 ? false : bl2), ((k & 256) != 0 ? true : bl3));
   }

   @Nullable
   @Override
   public Long getLong() {
      return this.lr;
   }

   @NotNull
   public final SwitchableValueField getMain() {
      return this.lC;
   }

   @NotNull
   public final CoarseRoutePlan getSub() {
      if (this.lx != null) {
         CoarseRoutePlan coarseRoutePlan = this.lx.getAlt();
         if (coarseRoutePlan != null) {
            return coarseRoutePlan;
         }
      }

      return this.lt.get();
   }

   public final int getInt() {
      return this.lt.getInt();
   }

   @NotNull
   public final String getText() {
      return "coarse frames=" + this.lv + " sync=" + this.lw / 1000000L + "ms";
   }

   @NotNull
   @Override
   public WorldSyncResult compute(@NotNull CoarseRoutePlan arg, @NotNull BodyState arg2) {
      long longVal;
      WorldEventBatch worldEventBatch;
      label60: {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         longVal = System.nanoTime();
         this.lk.apply(this.jf, arg2.getMain(), SpeedClass.REF.compute(arg2.getDouble()));
         if (this.lq != null) {
            worldEventBatch = this.lq.get();
            if (worldEventBatch != null) {
               WorldEventBatch worldEventBatch2 = worldEventBatch;
               WorldEventBatch worldEventBatch3 = worldEventBatch2;
               boolean flag = false;
               worldEventBatch = !worldEventBatch3.check() ? worldEventBatch2 : null;
               break label60;
            }
         }

         worldEventBatch = null;
      }

      WorldEventBatch worldEventBatch4 = worldEventBatch;
      if (worldEventBatch4 != null) {
         this.ls.apply(worldEventBatch4);
         this.lC.update();
      }

      Set set = worldEventBatch4 != null ? worldEventBatch4.getSetNext() : null;
      if (set == null) {
         set = SetsKt.emptySet();
      }

      Set set2 = set;
      Set set3 = worldEventBatch4 != null ? worldEventBatch4.getSetAlt() : null;
      if (set3 == null) {
         set3 = SetsKt.emptySet();
      }

      Set set4 = set3;
      CoarseService.Frame frame = this.lk.compute(this.jf);
      WorldSyncResult worldSyncResult;
      if (this.lx != null) {
         worldSyncResult = worldEventBatch4 != null ? new WorldSyncResult.Woken(set2, set4, worldEventBatch4.getLong()) : WorldSyncResult.Quiet.kM;
      } else if (frame != null && frame != this.lt) {
         this.apply(frame);
         this.apply(frame.get(), arg2.getMain(), arg2.getAlt().getIntNext());
         worldSyncResult = new WorldSyncResult.Changed(this.getSub(), set2, set4, worldEventBatch4 != null ? worldEventBatch4.getLong() : null);
      } else {
         worldSyncResult = worldEventBatch4 != null ? new WorldSyncResult.Woken(set2, set4, worldEventBatch4.getLong()) : WorldSyncResult.Quiet.kM;
      }

      WorldSyncResult worldSyncResult2 = worldSyncResult;
      this.lw = this.lw + (System.nanoTime() - longVal);
      return worldSyncResult2;
   }

   @Override
   public boolean matches(long l) {
      if (this.ll == null) {
         return false;
      }

      PathingWorld pathingWorld = this.ll;
      long longVal = pathingWorld.getLongExtra();
      long longVal2 = System.nanoTime() + l * 1000000L;

      while (this.lk.compute(this.jf) == this.lt) {
         long longVal3 = (longVal2 - System.nanoTime()) / 1000000L;
         if (longVal3 <= 0L) {
            return false;
         }

         if (pathingWorld.matches(longVal, Math.min(longVal3, 25L))) {
            return true;
         }
      }

      return true;
   }

   @Override
   public boolean matches(int i, int j) {
      return this.ll != null ? this.ll.matches(i, j) : true;
   }

   @Nullable
   @Override
   public long[] get() {
      return this.lp ? (this.ll != null ? this.ll.getMain() : null) : null;
   }

   @NotNull
   @Override
   public Stance getAlt() {
      return this.lk.computeNext(this.lk.getInt() - 1);
   }

   @Override
   public boolean check() {
      CoarseFollower.Breath breath = this.lx;
      return breath != null && (!this.list.isEmpty() || !Intrinsics.areEqual(breath.get(), this.lk.computeNext(this.jf)))
         || !this.lu && this.jf + 1 < this.lk.getInt();
   }

   @Nullable
   @Override
   public CoarseRoutePlan compute(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!this.check()) {
         return null;
      }

      CoarseFollower.Breath breath = this.lx;
      if (breath == null || !Intrinsics.areEqual(arg, breath.get()) || this.list.isEmpty() && Intrinsics.areEqual(breath.get(), this.lk.computeNext(this.jf))) {
         long longVal = System.nanoTime();
         CoarseService.Frame frame = this.lk.computeMain(this.jf + 1);
         if (frame == null) {
            Logger logger = CoreComponent13.getLogger();
            Object[] objArr = new Object[]{this.jf + 1, this.lk.computeNext(this.jf + 1), null, null};
            String str = this.lk.formatText(this.jf + 1, arg);
            if (str == null) {
               str = "closed";
            }

            objArr[2] = str;
            objArr[3] = arg;
            logger.warn("Route leg {} toward {} has no coarse route ({}); finishing at {} instead", objArr);
            this.lu = true;
            return null;
         } else {
            this.ly.addLast(this.getExtra());
            this.lx = null;
            this.list = CollectionsKt.emptyList();
            int num = this.jf++;
            this.lB.put(this.jf, new ArrayList<>());
            this.apply(frame);
            Logger logger2 = CoreComponent13.getLogger();
            Object[] objArr2 = new Object[]{arg, frame.getNext(), frame.get().getListAlt().size(), (System.nanoTime() - longVal) / 1000000L};
            logger2.info("Leg handoff at {}: next goal {}, route {} nodes, waited {} ms", objArr2);
            return frame.get();
         }
      } else {
         this.ly.addLast(this.getExtra());

         while (!this.list.isEmpty()) {
            Stance stance = (Stance)CollectionsKt.first(this.list);
            this.list = CollectionsKt.drop(this.list, 1);
            CoarseFollower.Breath breath2 = this.compute(arg, stance);
            if (breath2 != null) {
               CoarseFollower.Breath breath3 = breath2;
               this.apply(breath3);
               Logger logger3 = CoreComponent13.getLogger();
               Object[] objArr3 = new Object[]{arg, stance, breath3.getAlt().getListAlt().size()};
               logger3.info("Breathing handoff at {}: next stop {}, route {} nodes", objArr3);
               return breath3.getAlt();
            }
         }

         this.lx = null;
         CoarseService.Frame frame2 = this.lk.compute(this.jf);
         if (frame2 == null) {
            frame2 = this.lt;
         }

         CoarseService.Frame frame3 = frame2;
         this.apply(frame3);
         CoreComponent13.getLogger().info("Breathing stops done at {}: back on the route toward {}", arg, frame3.getNext());
         return frame3.get();
      }
   }

   @NotNull
   @Override
   public CoarseRoutePlan getNext() {
      CoarseFollower.Position position = (CoarseFollower.Position)this.ly.removeLastOrNull();
      if (position == null) {
         int num = this.jf;
         this.jf = num + -1;
         CoarseService.Frame frame = this.lk.compute(this.jf);
         if (frame == null) {
            boolean flag = false;
            String str = "leg " + this.jf + " was walked without a coarse frame";
            throw new IllegalStateException(str.toString());
         } else {
            this.apply(frame);
            CoreComponent13.getLogger().info("Leg rewind: back toward {}", this.lt.getNext());
            return this.lt.get();
         }
      } else {
         this.jf = position.getInt();
         this.list = position.getList();
         CoarseFollower.Breath breath = position.get();
         if (breath != null) {
            this.lt = position.getAlt();
            this.apply(breath);
         } else {
            this.lx = null;
            CoarseService.Frame frame2 = this.lk.compute(this.jf);
            if (frame2 == null) {
               frame2 = position.getAlt();
            }

            this.apply(frame2);
         }

         CoreComponent13.getLogger().info("Leg rewind: back toward {}", this.getSub().get());
         return this.getSub();
      }
   }

   @Nullable
   public final List<PlanLeg> computeList(int i) {
      if (this.lx == null && this.list.isEmpty()) {
         Iterable items = (Iterable)RangesKt.until(i, this.lk.getInt());
         boolean flag = false;
         Iterable items2 = items;
         ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean flag2 = false;
         Iterator iter = items2.iterator();

         while (iter.hasNext()) {
            ArrayList list3;
            List list4;
            label55: {
               int num = ((IntIterator)iter).nextInt();
               int num2 = num;
               list3 = list2;
               boolean flag3 = false;
               list4 = this.lB.get(num2);
               if (list4 != null) {
                  List list5 = list4;
                  List list6 = list5;
                  boolean flag4 = false;
                  list4 = !list6.isEmpty() ? list5 : null;
                  if (list4 != null) {
                     break label55;
                  }
               }

               CoarseService.Frame frame = this.lk.compute(num2);
               if (frame == null) {
                  return null;
               }

               list4 = CollectionsKt.listOf(frame);
            }

            List list7 = list4;
            CoarseService.Frame frame2 = (CoarseService.Frame)CollectionsKt.first(list7);
            CoarseRoutePlan coarseRoutePlan = frame2.get();
            FieldEdges fieldEdges = this.ls;
            Stance stance = frame2.getNext();
            Iterable items3 = list7;
            FieldLabels.Companion companion = FieldLabels.REF;
            Stance stance2 = stance;
            FieldEdges fieldEdges2 = fieldEdges;
            CoarseRoutePlan coarseRoutePlan2 = coarseRoutePlan;
            boolean flag5 = false;
            Iterable items4 = items3;
            ArrayList list8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
            boolean flag6 = false;

            for (Object obj : items4) {
               CoarseService.Frame frame3 = (CoarseService.Frame)obj;
               ArrayList list9 = list8;
               boolean flag7 = false;
               list9.add(frame3.getAlt());
            }

            List list10 = list8;
            CoarseValueField coarseValueField = fieldEdges2.compute(stance2, companion.compute(list10), ((CoarseService.Frame)CollectionsKt.last(list7)).getLong());
            CoarseRoutePlan coarseRoutePlan3 = coarseRoutePlan2;
            list3.add(new PlanLeg(coarseRoutePlan3, coarseValueField));
         }

         return list2;
      } else {
         return null;
      }
   }

   @Override
   public void close() {
      if (this.lq != null) {
         this.lq.close();
      }
   }

   public final CoarseFollower.Position getExtra() {
      return new CoarseFollower.Position(this.jf, this.lt, this.lx, this.list);
   }

   public final void apply(CoarseRoutePlan arg, Stance arg2, int i) {
      if (this.ln && arg != this.lz) {
         this.lz = arg;
         List list2 = BreathingStops.REF.computeList(this.lm, this.lk.get(), arg.getListAlt(), i, this.lk.getIntAlt(), this.lA);
         if (!list2.isEmpty()) {
            List list3 = list2;

            while (!list3.isEmpty()) {
               CoarseFollower.Breath breath = this.compute(arg2, (Stance)CollectionsKt.first(list3));
               list3 = CollectionsKt.drop(list3, 1);
               if (breath != null) {
                  this.list = list3;
                  this.apply(breath);
                  Logger logger = CoreComponent13.getLogger();
                  Object[] objArr = new Object[]{list2, arg.get(), breath.getAlt().getListAlt().size()};
                  logger.info("Breathing stops {} on the way to {}: first stop route {} nodes", objArr);
                  return;
               }
            }
         }
      }
   }

   public final CoarseFollower.Breath compute(Stance arg, Stance arg2) {
      CoarsePlanner coarsePlanner = new CoarsePlanner(this.lm, this.lk.get(), arg, arg2, null, null, null, 112, null);
      if (!CoarsePlanner.compute(coarsePlanner, this.lk.getIntAlt(), null, 2, null).checkExtra()) {
         return null;
      }

      CoarsePlanner.computeAlt(coarsePlanner, 0L, null, 3, null);
      CoarseRoutePlan coarseRoutePlan = CoarsePlanner.compute(coarsePlanner, this.lt.getLong(), null, 2, null);
      if (coarseRoutePlan == null) {
         return null;
      }

      CoarseRoutePlan coarseRoutePlan2 = coarseRoutePlan;
      return new CoarseFollower.Breath(arg2, coarseRoutePlan2, coarsePlanner.getAlt());
   }

   public final void apply(CoarseFollower.Breath arg) {
      this.lx = arg;
      this.lC.apply(arg.getNext());
      PlanningDebugChannel.REF.apply(arg.getAlt());
   }

   public final void apply(CoarseService.Frame arg) {
      this.lt = arg;
      List list2 = this.lB.get(this.jf);
      if (list2 != null) {
         List list3 = list2;
         boolean flag = false;
         if (list3.isEmpty() || this.lo) {
            if (list3.size() >= 16) {
               list3.remove(1);
            }

            list3.add(arg);
         }
      }

      this.lC.apply(this.ls.compute(arg.getNext(), arg.getAlt(), arg.getLong()));
      int num = this.lv++;
      PlanningDebugChannel.REF.apply(arg.get());
   }

   public static final class Breath {
      @NotNull
      public final Stance lE;
      @NotNull
      public final CoarseRoutePlan lF;
      @NotNull
      public final CoarseValueField lG;

      public Breath(@NotNull Stance arg, @NotNull CoarseRoutePlan arg2, @NotNull CoarseValueField arg3) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         this.lE = arg;
         this.lF = arg2;
         this.lG = arg3;
      }

      @NotNull
      public final Stance get() {
         return this.lE;
      }

      @NotNull
      public final CoarseRoutePlan getAlt() {
         return this.lF;
      }

      @NotNull
      public final CoarseValueField getNext() {
         return this.lG;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Position {
      public final int lH;
      @NotNull
      public final CoarseService.Frame lI;
      @Nullable
      public final CoarseFollower.Breath lJ;
      @NotNull
      public final List<Stance> lK;

      public Position(int i, @NotNull CoarseService.Frame arg, @Nullable CoarseFollower.Breath arg2, @NotNull List<Stance> list) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         this.lH = i;
         this.lI = arg;
         this.lJ = arg2;
         this.lK = list;
      }

      public final int getInt() {
         return this.lH;
      }

      @NotNull
      public final CoarseService.Frame getAlt() {
         return this.lI;
      }

      @Nullable
      public final CoarseFollower.Breath get() {
         return this.lJ;
      }

      @NotNull
      public final List<Stance> getList() {
         return this.lK;
      }
   }
}
