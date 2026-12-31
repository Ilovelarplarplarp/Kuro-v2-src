package kuro.neo.pathing.session;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kuro.core.CoreComponent12;
import kuro.neo.pathing.coarse.CoarsePlanner;
import kuro.neo.pathing.coarse.CoarsePlanningState;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.coarse.FieldLabels;
import kuro.neo.pathing.coarse.SharedEdges;
import kuro.neo.pathing.coarse.SimpleMoveLibrary;
import kuro.neo.pathing.coarse.SpeedClass;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.debug.PlanningDebugChannel;
import kuro.neo.pathing.graph.LongDStarLite;
import kuro.neo.pathing.world.streaming.PathingWorld;
import kuro.neo.pathing.world.streaming.WorldEventBatch;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class CoarseService implements AutoCloseable {
   @NotNull
   public static final CoarseService.Companion lM = new CoarseService.Companion();
   @Nullable
   public final PathingWorld lN;
   @NotNull
   public final Function0<List<CoarsePlanningState>> lO;
   public final int lP;
   public final boolean lQ;
   @NotNull
   public final Stance[] lR;
   @NotNull
   public final HashMap<Integer, Stance> lS;
   @NotNull
   public final ReentrantLock lT;
   public final Condition lU;
   @NotNull
   public final CoarseService.Frame[] lV;
   @NotNull
   public final CoarseService.Failure[] lW;
   @Nullable
   public CoarseService.Request lX;
   @Nullable
   public final PathingWorld.WorldEvents lY;
   @NotNull
   public final Stance[] lZ;
   @NotNull
   public SpeedClass[] ma;
   @NotNull
   public boolean[] mb;
   @NotNull
   public final int[] mc;
   @Nullable
   public volatile List<CoarsePlanningState> md;
   public long longVal;
   @NotNull
   public final AtomicLongArray me;
   @NotNull
   public final boolean[] mf;
   public long bb;
   public int mg;
   public volatile boolean flag;
   @Nullable
   public volatile PhaseTimings mh;
   public volatile int mi;
   public static final long mj = 8000L;
   public static final long mk = 1000L;
   public static final long ml = 100L;
   public static final long mm = 100000000L;
   public static final long mn = 250L;
   public static final long mo = 25L;
   public static final int mp = 12;
   public static final long mq = 300000000L;
   public static final long mr = 1000L;
   public static final int ms = 3000;
   public static final int mt = 128;
   public static final int mu = 48;
   public static final int mv = 4128;
   public static final int mw = 2;

   public CoarseService(
      @Nullable PathingWorld arg,
      @NotNull List<Stance> list,
      @NotNull Function0<? extends List<CoarsePlanningState>> function0,
      @NotNull List<Stance> list2,
      int i,
      boolean bl
   ) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(function0, "");
      Intrinsics.checkNotNullParameter(list2, "");
      this.lN = arg;
      this.lO = (Function0)function0;
      this.lP = i;
      this.lQ = bl;
      Collection coll = list;
      int num = 0;
      Collection coll2 = coll;
      this.lR = (Stance[])coll2.toArray(new Stance[0]);
      this.lS = new HashMap<>();
      this.lT = new ReentrantLock();
      this.lU = this.lT.newCondition();
      this.lV = new CoarseService.Frame[list.size()];
      this.lW = new CoarseService.Failure[list.size()];
      this.lY = this.lN != null ? this.lN.getSub() : null;
      coll = list2;
      num = 0;
      coll2 = coll;
      this.lZ = (Stance[])coll2.toArray(new Stance[0]);
      int num2 = 0;
      num = list.size();
      SpeedClass[] speedClassArr = new SpeedClass[num];
      CoarseService coarseService = this;

      while (num2 < num) {
         int num3 = num2;
         speedClassArr[num3] = SpeedClass.REFAlt;
         num2++;
      }

      coarseService.ma = speedClassArr;
      int num4 = 0;
      num = list.size();
      boolean[] flagArr = new boolean[num];
      coarseService = this;

      while (num4 < num) {
         int num5 = num4;
         flagArr[num5] = true;
         num4++;
      }

      coarseService.mb = flagArr;
      this.mc = new int[list.size()];
      this.me = new AtomicLongArray(list.size());
      this.mf = new boolean[list.size()];
      this.mg = -1;
      this.mi = -1;
   }

   public CoarseService(
      PathingWorld arg, List list, Function0 function0, List list2, int i, boolean bl, int j, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, list, function0, list2, i, ((j & 32) != 0 ? true : bl));
   }

   public final int getIntAlt() {
      return this.lP;
   }

   public CoarseService(@Nullable PathingWorld arg, @NotNull List<CoarsePlanningState> list, @NotNull List<Stance> list2, int i, boolean bl) {
      this(arg, list.stream().map(CoarsePlanningState::getNext).toList(), () -> computeList(list), list2, i, bl);
   }

   public CoarseService(PathingWorld arg, List list, List list2, int i, boolean bl, int j, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, list, list2, i, ((j & 16) != 0 ? true : bl));
   }

   public final List<CoarsePlanningState> getList() {
      List list3 = this.md;
      if (this.md == null) {
         list3 = this.getListAlt();
      }

      return list3;
   }

   // $VF: Extended synchronized range to monitorexit
   public final List<CoarsePlanningState> getListAlt() {
      synchronized (this) {
         boolean flag2 = false;
         List list3 = this.md;
         if (this.md == null) {
            Object obj = this.lO.invoke();
            List list4 = (List)obj;
            boolean flag3 = false;
            this.md = list4;
            list3 = (List)obj;
         }

         return list3;
      }
   }

   public final int getInt() {
      return this.lR.length;
   }

   @NotNull
   public final SimpleMoveLibrary get() {
      return ((CoarsePlanningState)CollectionsKt.first(this.getList())).getAlt().getSub();
   }

   @NotNull
   public final Stance computeNext(int i) {
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         return this.lR[i];
      } finally {
         lock2.unlock();
      }
   }

   public final void apply(int i, @NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         if (!Intrinsics.areEqual(this.lR[i], arg)) {
            this.lR[i] = arg;
            this.lS.put(i, arg);
            this.lW[i] = null;
            this.lU.signalAll();
         }

         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   @NotNull
   public final CoarsePlanner computeAlt(int i) {
      return this.getList().get(i).getAlt();
   }

   public final void updateAlt() {
      Thread thread = new Thread(() -> apply(this), "NeoPathfinder-PathPlanner-coarse");
      Thread thread2 = thread;
      boolean flag2 = false;
      thread2.setDaemon(true);
      thread2.setPriority(1);
      thread.start();
   }

   @Override
   public void close() {
      this.flag = true;
      if (this.lY != null) {
         this.lY.close();
      }

      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         this.lU.signalAll();
         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   public final void apply(int i, @NotNull Stance arg, @NotNull SpeedClass arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         CoarseService.Request request = this.lX;
         if (request == null || request.getInt() != i || !Intrinsics.areEqual(request.get(), arg) || request.getAlt() != arg2) {
            this.lX = new CoarseService.Request(i, arg, arg2);
         }

         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   @Nullable
   public final CoarseService.Frame compute(int i) {
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         return this.lV[i];
      } finally {
         lock2.unlock();
      }
   }

   @NotNull
   public final String getText() {
      StringBuilder sb = new StringBuilder();
      StringBuilder sb2 = sb;
      boolean flag2 = false;
      Lock lock2 = this.lT;
      lock2.lock();

      CoarseService.Request request;
      try {
         boolean flag3 = false;
         request = this.lX;
      } finally {
         lock2.unlock();
      }

      int num = request != null ? request.getInt() : 0;
      PhaseTimings phaseTimings = this.mh;
      if (phaseTimings == null) {
         sb2.append("idle");
      } else {
         sb2.append("settling leg ").append(this.mi).append(" for ").append(phaseTimings.getLong()).append(" ms");
         String str = phaseTimings.getText();
         if (str != null) {
            String str2 = str;
            boolean flag4 = false;
            sb2.append(" (").append(str2).append(')');
         } else {
            str = null;
         }
      }

      Lock lock3 = this.lT;
      lock3.lock();

      Pair pair;
      try {
         boolean flag5 = false;
         pair = TuplesKt.to(this.lV[num], this.lW[num]);
      } finally {
         lock3.unlock();
      }

      Pair pair2 = pair;
      CoarseService.Frame frame2 = (CoarseService.Frame)pair2.component1();
      CoarseService.Failure failure = (CoarseService.Failure)pair2.component2();
      if (frame2 == null) {
         sb2.append(", no frame for leg ").append(num);
      } else {
         sb2.append(", leg ").append(num).append(" frame #").append(frame2.getLong());
         sb2.append(' ').append((System.nanoTime() - frame2.getLongAlt()) / 1000000L).append(" ms old from ").append(frame2.getMain());
         sb2.append(", route ").append(frame2.get().getListAlt().size()).append(" nodes to ").append(frame2.get().get());
      }

      if (failure != null) {
         CoarseService.Failure failure2 = failure;
         boolean flag6 = false;
         sb2.append(", failure from ").append(failure2.get()).append(": ").append(failure2.getText());
      }

      return sb.toString();
   }

   @Nullable
   public final CoarseService.Frame compute(int i, long l, @NotNull Function1<? super CoarseService.Frame, Boolean> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         long longVal2 = l * 1000000L;
         CoarseService.Frame frame2 = this.computeSub(i);
         if (frame2 != null) {
            CoarseService.Frame frame3 = frame2;
            frame2 = function1.invoke(frame3) ? frame3 : null;
         } else {
            frame2 = null;
         }

         CoarseService.Frame frame4 = frame2;

         while (frame4 == null && !this.flag && longVal2 > 0L) {
            try {
               longVal2 = this.lU.awaitNanos(longVal2);
            } catch (InterruptedException ie) {
               Thread.currentThread().interrupt();
               throw new RuntimeException(ie);
            }
            frame2 = this.computeSub(i);
            if (frame2 != null) {
               CoarseService.Frame frame5 = frame2;
               frame2 = function1.invoke(frame5) ? frame5 : null;
            } else {
               frame2 = null;
            }

            frame4 = frame2;
         }

         return frame4;
      } finally {
         lock2.unlock();
      }
   }

   public static CoarseService.Frame compute(CoarseService arg, int i, long l, Function1 function1, int j, Object object) {
      if ((j & 4) != 0) {
         function1 = frame -> matches((CoarseService.Frame)frame);
      }

      return arg.compute(i, l, function1);
   }

   public final CoarseService.Frame computeSub(int i) {
      CoarseService.Frame frame2 = this.lV[i];
      if (this.lV[i] != null) {
         CoarseService.Frame frame3 = frame2;
         CoarseService.Frame frame4 = frame3;
         boolean flag2 = false;
         frame2 = !Intrinsics.areEqual(this.lW[i] != null ? this.lW[i].get() : null, frame4.getMain()) ? frame3 : null;
      } else {
         frame2 = null;
      }

      return frame2;
   }

   @Nullable
   public final CoarseService.Frame computeMain(int i) {
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;

         CoarseService.Frame frame2;
         for (frame2 = this.computeSub(i);
            frame2 == null && !this.flag && !Intrinsics.areEqual(this.lW[i] != null ? this.lW[i].get() : null, this.lZ[i]);
            frame2 = this.computeSub(i)
         ) {
            try {
               this.lU.awaitNanos(100000000L);
            } catch (InterruptedException ie) {
               Thread.currentThread().interrupt();
               throw new RuntimeException(ie);
            }
         }

         return frame2;
      } finally {
         lock2.unlock();
      }
   }

   @Nullable
   public final CoarseService.Frame compute(int i, @NotNull Stance arg, @NotNull SpeedClass arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.apply(i, arg, arg2);
      Lock lock2 = this.lT;
      lock2.lock();

      CoarseService.Frame frame2;
      try {
         boolean flag2 = false;
         frame2 = this.computeSub(i);
      } finally {
         lock2.unlock();
      }

      CoarseService.Frame frame3;
      if (frame2 != null) {
         CoarseService.Frame frame4 = frame2;
         frame2 = frame4;
         boolean flag3 = false;
         frame3 = frame2.getAlt().matches(arg) ? frame4 : null;
      } else {
         frame3 = null;
      }

      return frame3;
   }

   @Nullable
   public final CoarseService.Frame compute(
      int i, @NotNull Stance arg, @NotNull Function0<Boolean> function0, @NotNull Function1<? super Stance, Boolean> function1
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(function0, "");
      Intrinsics.checkNotNullParameter(function1, "");
      Stance stance = this.lR[i];
      long longVal2 = System.nanoTime() + 8000000000L;
      ObjectRef objectRef2 = new ObjectRef();
      long longVal3 = 0L;

      while (!function0.invoke() && !this.flag) {
         this.apply(i, arg, SpeedClass.REFAlt);
         CoarseService.Frame frame2 = this.compute(i, 100L, CoarseService::matches);
         if (frame2 != null) {
            objectRef2.element = frame2;
            if ((Boolean)function1.invoke(frame2.get().get()) || !this.matches(stance)) {
               return frame2;
            }
         } else if (objectRef2.element != null || !this.matches(i, arg)) {
            longVal3 = 0L;
         } else if (longVal3 == 0L) {
            longVal3 = System.nanoTime();
         } else if (System.nanoTime() - longVal3 > 1000000000L) {
            return null;
         }

         if (objectRef2.element != null && (!this.matches(i) || System.nanoTime() > longVal2)) {
            return (CoarseService.Frame)objectRef2.element;
         }
      }

      return (CoarseService.Frame)objectRef2.element;
   }

   public static CoarseService.Frame compute(CoarseService arg, int i, Stance arg2, Function0 function0, Function1 function1, int j, Object object) {
      if ((j & 8) != 0) {
         function1 = frame -> matches((CoarseService.Frame)frame);
      }

      return arg.compute(i, arg2, function0, function1);
   }

   public final boolean matches(Stance arg) {
      if (this.lN == null) {
         return false;
      }

      PathingWorld pathingWorld = this.lN;
      return !pathingWorld.matchesAlt(arg.getIntExtra() >> 4, arg.getInt() >> 4) && pathingWorld.matches(arg.getIntExtra() >> 4, arg.getInt() >> 4);
   }

   public final boolean matches(int i) {
      if (this.lN == null) {
         return false;
      }

      PathingWorld pathingWorld = this.lN;
      return this.mh != null || this.me.get(i) != pathingWorld.getLongExtra();
   }

   @Nullable
   public final String formatText(int i, @NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         CoarseService.Failure failure = this.lW[i];
         if (this.lW[i] != null) {
            CoarseService.Failure failure2 = failure;
            CoarseService.Failure failure3 = failure2;
            boolean flag3 = false;
            failure = Intrinsics.areEqual(failure3.get(), arg) ? failure2 : null;
            if (failure != null) {
               return failure.getText();
            }
         }

         return null;
      } finally {
         lock2.unlock();
      }
   }

   public final void updateMain() {
      while (!this.flag) {
         if (!this.check()) {
            return;
         }
      }
   }

   public final boolean matches(int i, Stance arg) {
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         return Intrinsics.areEqual(this.lW[i] != null ? this.lW[i].get() : null, arg);
      } finally {
         lock2.unlock();
      }
   }

   public final void updateNext() {
      try {
         this.getListAlt();

         while (!this.flag) {
            long longVal2 = System.nanoTime();
            boolean flag2 = this.check();
            if (!flag2) {
               this.update();
            }

            long longVal3 = 100000000L - (System.nanoTime() - longVal2);
            if (longVal3 > 0L && !this.flag) {
               Thread.sleep(longVal3 / 1000000L);
            }
         }
      } catch (Throwable err) {
         Throwable err2 = err;
         CoreComponent12.getLogger().error("The coarse planner thread failed", err);
         this.flag = true;
         Lock lock2 = this.lT;
         lock2.lock();

         try {
            boolean flag3 = false;
            int num = 0;

            for (int num2 = this.lR.length; num < num2; num++) {
               this.lW[num] = new CoarseService.Failure(this.lZ[num], "the coarse planner crashed: " + err2.getMessage());
            }

            this.lU.signalAll();
            Unit unit = Unit.INSTANCE;
         } finally {
            lock2.unlock();
         }
      }
   }

   public final void update() {
      if (this.lN != null) {
         PathingWorld pathingWorld = this.lN;
         long longVal2 = this.longVal;
         Lock lock2 = this.lT;
         lock2.lock();

         CoarseService.Request request;
         try {
            boolean flag2 = false;
            request = this.lX;
         } finally {
            lock2.unlock();
         }

         CoarseService.Request request2 = request;
         long longVal3 = System.nanoTime() + 250000000L;

         while (!this.flag && System.nanoTime() < longVal3) {
            if (pathingWorld.matches(longVal2, 25L)) {
               return;
            }

            Lock lock3 = this.lT;
            lock3.lock();

            boolean flag3;
            try {
               flag3 = false;
               flag3 = this.lX != request2 || !this.lS.isEmpty();
            } finally {
               lock3.unlock();
            }

            if (flag3) {
               return;
            }
         }
      }
   }

   public final boolean check() {
      WorldEventBatch worldEventBatch = this.lY != null ? this.lY.get() : null;
      Lock lock2 = this.lT;
      lock2.lock();

      HashMap map2;
      try {
         boolean flag2 = false;
         HashMap map3 = new HashMap<>(this.lS);
         boolean flag3 = false;
         this.lS.clear();
         map2 = map3;
      } finally {
         lock2.unlock();
      }

      HashMap map4 = map2;

      for (Entry mapEntry : (Iterable<Entry>)map4.entrySet()) {
         Integer numObj = (Integer)mapEntry.getKey();
         Stance stance = (Stance)mapEntry.getValue();
         List list3 = this.getList();
         Intrinsics.checkNotNull(numObj);
         CoarsePlanningState coarsePlanningState = (CoarsePlanningState)list3.get(numObj);
         Intrinsics.checkNotNull(stance);
         coarsePlanningState.apply(stance, this.lZ[numObj], this.ma[numObj]);
         this.mb[numObj] = true;
      }

      if (worldEventBatch != null && !worldEventBatch.check()) {
         this.longVal = worldEventBatch.getLong();
         HashSet set2 = new HashSet();
         int num = 0;

         for (int num2 = this.getList().size(); num < num2; num++) {
            this.getList().get(num).apply(worldEventBatch, 0, set2);
            this.mb[num] = true;
         }
      }

      Lock lock3 = this.lT;
      lock3.lock();

      CoarseService.Request request;
      try {
         boolean flag4 = false;
         request = this.lX;
      } finally {
         lock3.unlock();
      }

      CoarseService.Request request2 = request;
      int num3 = request2 != null ? request2.getInt() : 0;
      if (request2 != null) {
         this.applyAlt(num3, request2.get(), request2.getAlt());
      }

      Iterable items = (Iterable)RangesKt.until(num3 + 1, this.getList().size());
      int num4 = 0;
      Iterator iter = items.iterator();

      Object obj;
      while (true) {
         if (iter.hasNext()) {
            Object obj2 = iter.next();
            int num5 = ((Number)obj2).intValue();
            boolean flag5 = false;
            if (!this.mb[num5]) {
               continue;
            }

            obj = obj2;
            break;
         }

         obj = null;
         break;
      }

      Integer numObj2 = (Integer)obj;
      boolean flag6 = this.mb[num3] || this.matchesAlt(num3);
      int num6;
      if (numObj2 == null || flag6 && this.mg != num3) {
         if (!flag6) {
            return false;
         }

         num6 = num3;
      } else {
         num6 = numObj2;
      }

      num4 = num6;
      this.mg = num4;
      this.apply(num4);
      return true;
   }

   public final void applyAlt(int i, Stance arg, SpeedClass arg2) {
      if (!Intrinsics.areEqual(this.lZ[i], arg) || this.ma[i] != arg2) {
         this.lZ[i] = arg;
         this.ma[i] = arg2;
         this.getList().get(i).getAlt().apply(arg, arg2);
      }
   }

   public final boolean matchesAlt(int i) {
      Lock lock2 = this.lT;
      lock2.lock();

      CoarseService.Frame frame2;
      try {
         boolean flag2 = false;
         frame2 = this.lV[i];
      } finally {
         lock2.unlock();
      }

      if (frame2 == null) {
         return this.formatText(i, this.lZ[i]) == null;
      }

      CoarseService.Frame frame3 = frame2;
      Stance stance = this.lZ[i];
      if (Intrinsics.areEqual(frame3.getMain(), stance)) {
         return false;
      }

      int num = Math.max(
         Math.abs(stance.getIntExtra() - frame3.getMain().getIntExtra()),
         Math.max(Math.abs(stance.getIntSub() - frame3.getMain().getIntSub()), Math.abs(stance.getInt() - frame3.getMain().getInt()))
      );
      return num > 12 || System.nanoTime() - frame3.getLongAlt() > 300000000L;
   }

   public final void apply(int i) {
      this.mb[i] = false;
      long longVal2 = this.longVal;
      PhaseTimings phaseTimings = new PhaseTimings();
      CoarsePlanner coarsePlanner = this.getList().get(i).getAlt();
      long longVal3 = coarsePlanner.getLongNext();
      long longVal4 = coarsePlanner.getLong();
      long longVal5 = coarsePlanner.getLongAlt();
      this.mi = i;
      this.mh = phaseTimings;

      try {
         this.apply(i, phaseTimings);
      } finally {
         if (!this.mf[i]) {
            this.me.set(i, longVal2);
         }

         this.mh = null;
      }

      long longVal6 = phaseTimings.getLong();
      if (longVal6 >= 1000L) {
         Logger logger = CoreComponent12.getLogger();
         Object[] objArr = new Object[]{
            i, this.lZ[i], coarsePlanner.getIntAlt(), coarsePlanner.getInt(), coarsePlanner.getLongNext() - longVal3, coarsePlanner.getLong() - longVal4, coarsePlanner.getLongAlt() - longVal5, phaseTimings
         };
         logger.info(
            "Coarse leg {} from {} settled ({} graph nodes, {} anchors, {} stances synced, {} exact edge checks, {} predecessor edge checks): {}", objArr
         );
      }
   }

   public final void apply(int i, PhaseTimings arg) {
      CoarsePlanningState coarsePlanningState = this.getList().get(i);
      CoarsePlanner coarsePlanner = coarsePlanningState.getAlt();
      Stance stance = this.lZ[i];
      this.mf[i] = arg.<Boolean>computeObject("sync", () -> matches(this, i, stance));
      if (this.mf[i]) {
         this.mb[i] = true;
      }

      LongDStarLite.ComputeResult computeResult = arg.computeObject("repair", () -> computeAlt(coarsePlanner, this));
      if (!this.flag) {
         if (!computeResult.checkExtra() && !computeResult.checkSub()) {
            String str;
            label183: {
               str = computeResult.getText();
               if (str != null) {
                  String str2 = str;
                  boolean flag2 = false;
                  str = "; stalled: " + str2;
                  if ("; stalled: " + str2 != null) {
                     break label183;
                  }
               }

               str = "";
            }

            String str3 = str;
            this.apply(i, stance, "coarse search did not converge within " + this.lP + " expansions" + str3);
         } else {
            CoarseRoutePlan coarseRoutePlan;
            if (computeResult.checkSub()) {
               coarseRoutePlan = null;
            } else {
               Lock lock2 = this.lT;
               lock2.lock();

               CoarseService.Frame frame2;
               try {
                  boolean flag3 = false;
                  frame2 = this.lV[i];
               } finally {
                  lock2.unlock();
               }

               boolean flag4 = frame2 != null;
               if (this.lQ && flag4 && !this.mf[i]) {
                  arg.computeObject("field", () -> compute(coarsePlanner, this));
               }

               if (!flag4) {
                  this.mb[i] = true;
               }

               coarseRoutePlan = arg.computeObject("route", () -> compute(coarsePlanningState, this));
            }

            CoarseRoutePlan coarseRoutePlan2 = coarseRoutePlan;
            if (!this.flag) {
               if (coarseRoutePlan2 == null) {
                  SharedEdges sharedEdges = coarsePlanningState.getMain();
                  if (!coarsePlanningState.matches(stance, this.ma[i])) {
                     String str4 = coarsePlanner.getText();
                     if (str4 != null && str4.contains("unreachable-start") && this.mc[i] < 2) {
                        int[] numArr = this.mc;
                        int num = numArr[i]++;
                        Logger logger = CoreComponent12.getLogger();
                        Object[] objArr = new Object[]{i, stance, str4, this.mc[i], 2};
                        logger.info("Coarse leg {} cannot reach its own start {} ({}); rebuilding the planner around the start (attempt {}/{})", objArr);
                        coarsePlanningState.apply(stance, this.ma[i]);
                        this.mb[i] = true;
                     } else {
                        String str5 = str4;
                        if (str4 == null) {
                           str5 = coarsePlanner.getTextAlt();
                        }

                        String str6 = str5;
                        this.apply(i, stance, "no coarse route to the goal: " + str6);
                     }
                  } else {
                     Logger logger2 = CoreComponent12.getLogger();
                     Object[] objArr2 = new Object[]{stance, coarsePlanningState.getNext(), i};
                     logger2.info("Remembered terrain leaves no coarse route from {} to {}; planning leg {} without it", objArr2);
                     int num2 = 0;

                     for (int num3 = this.getList().size(); num2 < num3; num2++) {
                        if (num2 != i && sharedEdges != null && this.getList().get(num2).getMain() == sharedEdges) {
                           this.getList().get(num2).apply(this.lZ[num2], this.ma[num2]);
                        }
                     }

                     int num4 = 0;

                     for (int num5 = this.getList().size(); num4 < num5; num4++) {
                        if (num4 == i || sharedEdges != null && this.getList().get(num4).getMain() == coarsePlanningState.getMain()) {
                           this.mb[num4] = true;
                        }
                     }
                  }
               } else {
                  this.apply(i, stance, coarseRoutePlan2, arg);
                  if (arg.<Boolean>computeObject("recall", () -> matches(coarsePlanningState, coarseRoutePlan2, stance))) {
                     SharedEdges sharedEdges2 = coarsePlanningState.getMain();
                     int num6 = 0;

                     for (int num7 = this.getList().size(); num6 < num7; num6++) {
                        if (num6 == i || sharedEdges2 != null && this.getList().get(num6).getMain() == sharedEdges2) {
                           this.mb[num6] = true;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public final void apply(int i, Stance arg, CoarseRoutePlan arg2, PhaseTimings arg3) {
      CoarsePlanner coarsePlanner = this.getList().get(i).getAlt();
      this.bb++;
      CoarseService.Frame frame2 = new CoarseService.Frame(
         this.bb, arg, this.getList().get(i).getNext(), arg2, arg3.computeObject("labels", () -> compute(this, arg, coarsePlanner, arg2, i)), coarsePlanner.getInt(), System.nanoTime()
      );
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         this.lV[i] = frame2;
         this.lW[i] = null;
         this.mc[i] = 0;
         this.lU.signalAll();
         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }

      PlanningDebugChannel.REF.applyAlt(coarsePlanner, new Vec3d(arg.getIntExtra() + 0.5, arg.getIntSub(), arg.getInt() + 0.5));
      PlanningDebugChannel.REF.apply(new PlanningDebugChannel.CoarseSample(frame2.getLong(), coarsePlanner.getIntAlt(), frame2.getInt(), arg3.getLong()));
   }

   public final void apply(int i, Stance arg, String string) {
      Lock lock2 = this.lT;
      lock2.lock();

      try {
         boolean flag2 = false;
         this.lW[i] = new CoarseService.Failure(arg, string);
         this.lU.signalAll();
         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   public static final List computeList(List list) {
      return list;
   }

   public static final void apply(CoarseService arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      arg.updateNext();
   }

   public static final boolean matches(CoarseService.Frame arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return true;
   }

   public static final boolean matches(Stance arg, ObjectRef objectRef, CoarseService.Frame arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return Intrinsics.areEqual(arg2.getMain(), arg) && arg2 != objectRef.element;
   }

   public static final boolean matches(CoarseService arg, int i, Stance arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return Intrinsics.areEqual(arg2, arg.lR[i]);
   }

   public static final boolean matches(CoarsePlanner arg, Stance arg2) {
      return arg.matches(3000, arg2);
   }

   public static final LongDStarLite.ComputeResult computeAlt(CoarsePlanner arg, CoarseService arg2) {
      return arg.compute(arg2.lP, () -> CoarseService.matches(arg2));
   }

   public static final LongDStarLite.ComputeResult compute(CoarsePlanner arg, CoarseService arg2) {
      return CoarsePlanner.computeAlt(arg, 0L, () -> CoarseService.matches(arg2), 1, null);
   }

   public static final CoarseRoutePlan compute(CoarsePlanningState arg, CoarseService arg2) {
      return arg.compute(arg2.longVal, () -> CoarseService.matches(arg2), arg2.lP);
   }

   public static final boolean matches(CoarsePlanningState arg, CoarseRoutePlan arg2, Stance arg3) {
      return arg.matches(arg2, arg3);
   }

   public static final FieldLabels compute(CoarseService arg, Stance arg2, CoarsePlanner arg3, CoarseRoutePlan arg4, int i) {
      Lock lock2 = arg.lT;
      lock2.lock();

      CoarseService.Request request;
      try {
         boolean flag2 = false;
         request = arg.lX;
      } finally {
         lock2.unlock();
      }

      Stance stance;
      label50: {
         if (request != null) {
            request = request;
            CoarseService.Request request2 = request;
            boolean flag3 = false;
            CoarseService.Request request3 = request2.getInt() == i ? request : null;
            if (request3 != null) {
               stance = request3.get();
               if (stance != null) {
                  break label50;
               }
            }
         }

         stance = arg2;
      }

      Stance stance2 = stance;
      Stance[] stanceArr = new Stance[]{arg2, stance2};
      return arg3.compute(CollectionsKt.listOf(stanceArr), arg4.getListAlt(), 128, 48, 4128);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Failure {
      @NotNull
      public final Stance mx;
      @NotNull
      public final String my;

      public Failure(@NotNull Stance arg, @NotNull String string) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(string, "");
         this.mx = arg;
         this.my = string;
      }

      @NotNull
      public final Stance get() {
         return this.mx;
      }

      @NotNull
      public final String getText() {
         return this.my;
      }
   }

   public static final class Frame {
      public final long mz;
      @NotNull
      public final Stance mA;
      @NotNull
      public final Stance mB;
      @NotNull
      public final CoarseRoutePlan mC;
      @NotNull
      public final FieldLabels mD;
      public final int mE;
      public final long mF;

      public Frame(long l, @NotNull Stance arg, @NotNull Stance arg2, @NotNull CoarseRoutePlan arg3, @NotNull FieldLabels arg4, int i, long m) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(arg3, "");
         Intrinsics.checkNotNullParameter(arg4, "");
         this.mz = l;
         this.mA = arg;
         this.mB = arg2;
         this.mC = arg3;
         this.mD = arg4;
         this.mE = i;
         this.mF = m;
      }

      public final long getLong() {
         return this.mz;
      }

      @NotNull
      public final Stance getMain() {
         return this.mA;
      }

      @NotNull
      public final Stance getNext() {
         return this.mB;
      }

      @NotNull
      public final CoarseRoutePlan get() {
         return this.mC;
      }

      @NotNull
      public final FieldLabels getAlt() {
         return this.mD;
      }

      public final int getInt() {
         return this.mE;
      }

      public final long getLongAlt() {
         return this.mF;
      }
   }

   public static final class Request {
      public final int mG;
      @NotNull
      public final Stance mH;
      @NotNull
      public final SpeedClass mI;

      public Request(int i, @NotNull Stance arg, @NotNull SpeedClass arg2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         this.mG = i;
         this.mH = arg;
         this.mI = arg2;
      }

      public final int getInt() {
         return this.mG;
      }

      @NotNull
      public final Stance get() {
         return this.mH;
      }

      @NotNull
      public final SpeedClass getAlt() {
         return this.mI;
      }
   }

   public static final boolean matches(CoarseService self) { return self.flag; }
}
