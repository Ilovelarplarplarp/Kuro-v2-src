package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RolloutCrew {
   @NotNull
   public static final RolloutCrew.Companion eU = new RolloutCrew.Companion();
   @NotNull
   public final AnchorRollout eV;
   @Nullable
   public volatile RolloutCrew.Round eW;
   public volatile boolean flag;
   @NotNull
   public List<Thread> eX;
   @Deprecated
   public static final int eY = 3;
   @Deprecated
   public static final int eZ = 100;
   @Deprecated
   public static final int fa = 2000;

   public RolloutCrew(int i, @NotNull AnchorRollout arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.eV = arg;
      RolloutCrew rolloutCrew = this;
      ArrayList list2 = new ArrayList(i);

      for (int num = 0; num < i; num++) {
         int num2 = num;
         int num3 = num2;
         ArrayList list3 = list2;
         boolean flag2 = false;
         Thread thread = new Thread(() -> apply(this, num3), "PathPlanner-rollout-" + num3);
         Thread thread2 = thread;
         boolean flag3 = false;
         thread2.setDaemon(true);
         thread2.setPriority(1);
         thread2.start();
         list3.add(thread);
      }

      rolloutCrew.eX = list2;
   }

   public final void apply(@NotNull List<AnchorRollout.PreparedRollout> list) {
      Intrinsics.checkNotNullParameter(list, "");
      this.applyAlt(this.compute(list));
   }

   @NotNull
   public final RolloutCrew.Round compute(@NotNull List<AnchorRollout.PreparedRollout> list) {
      Intrinsics.checkNotNullParameter(list, "");
      RolloutCrew.Round round = new RolloutCrew.Round(list);
      this.eW = round;
      Iterable items = this.eX;
      boolean flag2 = false;

      for (Object obj : items) {
         Thread thread = (Thread)obj;
         boolean flag3 = false;
         LockSupport.unpark(thread);
      }

      return round;
   }

   public final void applyAlt(@NotNull RolloutCrew.Round arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.apply(arg);

      while (arg.getAtomicIntegerAlt().get() > 0) {
         Thread.onSpinWait();
      }
   }

   public final void update() {
      this.flag = true;
      Iterable items = this.eX;
      boolean flag2 = false;

      for (Object obj : items) {
         Thread thread = (Thread)obj;
         boolean flag3 = false;
         LockSupport.unpark(thread);
      }
   }

   public final void apply(boolean bl) {
      RolloutCrew.Round round = null;
      short shortVal = 2000;

      while (!this.flag) {
         int num = 0;

         RolloutCrew.Round round2;
         for (round2 = this.eW; round2 == round && !this.flag; round2 = this.eW) {
            if (num < shortVal) {
               num++;
               Thread.onSpinWait();
            } else {
               LockSupport.park(this);
            }
         }

         if (bl) {
            shortVal = (short)(num < shortVal ? Math.min(shortVal * 2, 2000) : Math.max(shortVal / 2, 100));
         }

         round = round2;
         if (round2 != null) {
            this.apply(round2);
         }
      }
   }

   public final void apply(RolloutCrew.Round arg) {
      while (true) {
         int num = arg.getAtomicInteger().getAndIncrement();
         if (num >= arg.getList().size()) {
            return;
         }

         try {
            this.eV.apply(arg.getList().get(num));
         } finally {
            arg.getAtomicIntegerAlt().decrementAndGet();
         }
      }
   }

   public static final void apply(RolloutCrew arg, int i) {
      arg.apply(i >= 3);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Round {
      @NotNull
      public final List<AnchorRollout.PreparedRollout> fb;
      @NotNull
      public final AtomicInteger fc;
      @NotNull
      public final AtomicInteger fd;

      public Round(@NotNull List<AnchorRollout.PreparedRollout> list) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         this.fb = list;
         this.fc = new AtomicInteger();
         this.fd = new AtomicInteger(this.fb.size());
      }

      @NotNull
      public final List<AnchorRollout.PreparedRollout> getList() {
         return this.fb;
      }

      @NotNull
      public final AtomicInteger getAtomicInteger() {
         return this.fc;
      }

      @NotNull
      public final AtomicInteger getAtomicIntegerAlt() {
         return this.fd;
      }
   }
}
