package kuro.neo.pathing.world.streaming;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.core.VoxelPos;
import org.jetbrains.annotations.NotNull;

public final class RevisionLog {
   @NotNull
   public final ReentrantLock Af;
   public final Condition Ag;
   public long Ah;
   public boolean flag;
   @NotNull
   public final ArrayList<RevisionLog.Pending> Ai;
   @NotNull
   public final ArrayList<WorldMutation.Cell> Aj;
   @NotNull
   public final HashMap<PathingChunk, Long> Ak;

   public RevisionLog(@NotNull ReentrantLock reentrantLock) {
      super();
      Intrinsics.checkNotNullParameter(reentrantLock, "");
      this.Af = reentrantLock;
      this.Ag = this.Af.newCondition();
      this.Ai = new ArrayList<>();
      this.Aj = new ArrayList<>();
      this.Ak = new HashMap<>();
   }

   public RevisionLog(ReentrantLock reentrantLock, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(((i & 1) != 0 ? new ReentrantLock() : reentrantLock));
   }

   public final long getLong() {
      Lock lock2 = this.Af;
      lock2.lock();

      try {
         boolean flag2 = false;
         return this.Ah;
      } finally {
         lock2.unlock();
      }
   }

   @NotNull
   public final RevisionLog.Subscription get() {
      Lock lock2 = this.Af;
      lock2.lock();

      try {
         boolean flag2 = false;
         return new RevisionLog.Subscription();
      } finally {
         lock2.unlock();
      }
   }

   public final void apply(@NotNull PathingSection arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Lock lock2 = this.Af;
      lock2.lock();

      try {
         boolean flag2 = false;
         long longVal = this.Ah++;
         Iterator<RevisionLog.Pending> iter = this.Ai.iterator();
         Intrinsics.checkNotNullExpressionValue(iter, "");
         Iterator iter2 = iter;

         while (iter2.hasNext()) {
            RevisionLog.Pending pending = (RevisionLog.Pending)iter2.next();
            Intrinsics.checkNotNullExpressionValue(pending, "");
            pending.getHashSet().add(arg);
         }

         this.Ag.signalAll();
         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   public final void apply(@NotNull Collection<PathingSection> collection) {
      Intrinsics.checkNotNullParameter(collection, "");
      Lock lock2 = this.Af;
      lock2.lock();

      try {
         boolean flag2 = false;
         long longVal = this.Ah++;
         Iterator<RevisionLog.Pending> iter = this.Ai.iterator();
         Intrinsics.checkNotNullExpressionValue(iter, "");
         Iterator iter2 = iter;

         while (iter2.hasNext()) {
            RevisionLog.Pending pending = (RevisionLog.Pending)iter2.next();
            Intrinsics.checkNotNullExpressionValue(pending, "");
            CollectionsKt.addAll(pending.getHashSet(), collection);
         }

         this.Ag.signalAll();
         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   public final void apply(@NotNull VoxelPos arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Lock lock2 = this.Af;
      lock2.lock();

      try {
         boolean flag2 = false;
         Collection coll = this.Aj;
         this.Ah++;
         coll.add(new WorldMutation.Cell(arg, this.Ah));
         Iterator iter = this.Ai.iterator();
         Intrinsics.checkNotNullExpressionValue(iter, "");
         Iterator iter2 = iter;

         while (iter2.hasNext()) {
            Object obj = iter2.next();
            Intrinsics.checkNotNullExpressionValue(obj, "");
            RevisionLog.Pending pending = (RevisionLog.Pending)obj;
            pending.getHashSetNext().add(arg);
         }

         this.Ag.signalAll();
         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   public final void apply(@NotNull PathingChunk arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Lock lock2 = this.Af;
      lock2.lock();

      try {
         boolean flag2 = false;
         this.Ah++;
         long longVal = this.Ah;
         this.Ak.put(arg, longVal);
         Iterator<RevisionLog.Pending> iter = this.Ai.iterator();
         Intrinsics.checkNotNullExpressionValue(iter, "");
         Iterator iter2 = iter;

         while (iter2.hasNext()) {
            RevisionLog.Pending pending = (RevisionLog.Pending)iter2.next();
            Intrinsics.checkNotNullExpressionValue(pending, "");
            pending.getHashSetAlt().add(arg);
         }

         this.Ag.signalAll();
         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   public final void updateAlt() {
      Lock lock2 = this.Af;
      lock2.lock();

      try {
         boolean flag2 = false;
         this.Ag.signalAll();
         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   @NotNull
   public final List<WorldMutation> computeList(long l) {
      Lock lock2 = this.Af;
      lock2.lock();

      ArrayList list;
      try {
         boolean flag2 = false;
         if (this.Ah <= l) {
            return CollectionsKt.emptyList();
         }

         ArrayList list2 = new ArrayList();
         int num = this.Aj.size() + -1;
         if (0 <= num) {
            do {
               int num2 = num--;
               Object obj = this.Aj.get(num2);
               Intrinsics.checkNotNullExpressionValue(obj, "");
               WorldMutation.Cell cell = (WorldMutation.Cell)obj;
               if (cell.getLongAlt() <= l) {
                  break;
               }

               list2.add(cell);
            } while (0 <= num);
         }

         for (Entry mapEntry : this.Ak.entrySet()) {
            PathingChunk pathingChunk = (PathingChunk)mapEntry.getKey();
            long longVal = ((Number)mapEntry.getValue()).longValue();
            if (longVal > l) {
               list2.add(new WorldMutation.Chunk(pathingChunk, longVal));
            }
         }

         list = list2;
      } finally {
         lock2.unlock();
      }

      return list;
   }

   public final boolean matches(long l, long m) {
      Lock lock2 = this.Af;
      lock2.lock();

      try {
         boolean flag2 = false;
         long longVal = m * 1000000L;

         while (!this.flag && this.Ah <= l && longVal > 0L) {
            try {
               longVal = this.Ag.awaitNanos(longVal);
            } catch (InterruptedException ie) {
               Thread.currentThread().interrupt();
               throw new RuntimeException(ie);
            }
         }

         return this.Ah > l;
      } finally {
         lock2.unlock();
      }
   }

   public final void update() {
      Lock lock2 = this.Af;
      lock2.lock();

      try {
         boolean flag2 = false;
         this.flag = true;
         this.Ag.signalAll();
         Unit unit = Unit.INSTANCE;
      } finally {
         lock2.unlock();
      }
   }

   public RevisionLog() {
      this(null, 1, null);
   }

   public static final class Pending {
      @NotNull
      public final HashSet<PathingSection> Al = new HashSet<>();
      @NotNull
      public final HashSet<PathingChunk> Am = new HashSet<>();
      @NotNull
      public final HashSet<VoxelPos> An = new HashSet<>();

      @NotNull
      public final HashSet<PathingSection> getHashSet() {
         return this.Al;
      }

      @NotNull
      public final HashSet<PathingChunk> getHashSetAlt() {
         return this.Am;
      }

      @NotNull
      public final HashSet<VoxelPos> getHashSetNext() {
         return this.An;
      }
   }

   public final class Subscription {
      @NotNull
      public RevisionLog.Pending Ao;

      public Subscription() {
         RevisionLog.Pending pending = new RevisionLog.Pending();
         RevisionLog revisionLog = RevisionLog.this;
         RevisionLog.Pending pending2 = pending;
         RevisionLog.Subscription subscription = this;
         boolean flag2 = false;
         revisionLog.Ai.add(pending2);
         subscription.Ao = pending;
      }

      @NotNull
      public final WorldEventBatch get() {
         Lock lock2 = RevisionLog.this.Af;
         RevisionLog pending = RevisionLog.this;
         lock2.lock();

         try {
            boolean revisionLog = false;
            WorldEventBatch pending2 = new WorldEventBatch(
               pending.Ah, new HashSet<>(this.Ao.getHashSet()), new HashSet<>(this.Ao.getHashSetAlt()), new HashSet<>(this.Ao.getHashSetNext())
            );
            this.Ao.getHashSet().clear();
            this.Ao.getHashSetAlt().clear();
            this.Ao.getHashSetNext().clear();
            return pending2;
         } finally {
            lock2.unlock();
         }
      }

      public final void update() {
         Lock lock2 = RevisionLog.this.Af;
         RevisionLog pending = RevisionLog.this;
         lock2.lock();

         try {
            boolean revisionLog = false;
            pending.Ai.remove(this.Ao);
            Unit unit = Unit.INSTANCE;
         } finally {
            lock2.unlock();
         }
      }
   }
}
