package kuro.neo.pathing.search;

import java.util.Collection;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.execution.ImprovementArbiter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VirtualPacing implements ExecutionFeedback, SearchClock {
   @NotNull
   public static final VirtualPacing.Companion ko = new VirtualPacing.Companion();
   public final long kp;
   @NotNull
   public final ArrayDeque<VirtualPacing.Offer> kq;
   public long cU;
   public long kr;
   @Nullable
   public PublishedPath2 ks;
   @Nullable
   public Integer kt;
   public long ku;
   public long kv;
   public long kw;
   public int kx;
   @Deprecated
   public static final long ky = 50L;
   @Deprecated
   public static final int kz = 1;

   public VirtualPacing(long l) {
      this.kp = l;
      this.kq = new ArrayDeque();
      this.kx = -1;
   }

   public final long getLongMain() {
      return this.kw;
   }

   public final int getIntAlt() {
      return this.kx;
   }

   @Override
   public boolean check() {
      return true;
   }

   @Override
   public long getLongAlt() {
      return this.cU * this.kp / 1000 + this.kr;
   }

   @Override
   public void update() {
      long longVal = this.cU++;
   }

   @Override
   public void apply(long l) {
      this.kr += l;
   }

   public final int getInt() {
      return (int)(this.getLongAlt() / 50L);
   }

   public final void apply(@NotNull PublishedPath2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ((Collection)this.kq).add(new VirtualPacing.Offer(this.getInt() + 1, arg));
   }

   @Override
   public long getLongNext() {
      return this.ku;
   }

   @Override
   public long getLong() {
      return this.kv;
   }

   @Nullable
   @Override
   public Integer getInteger() {
      int num = this.getInt();
      PublishedPath2 publishedPath2 = this.ks;
      Integer numObj = this.kt;
      if (publishedPath2 != null && numObj != null) {
         int num2 = num - numObj - publishedPath2.getAlt().get().getInt();
         if (num2 > 0) {
            this.kw += num2;
            this.kt = numObj + num2;
         }
      }

      while (!((Collection)this.kq).isEmpty() && ((VirtualPacing.Offer)this.kq.first()).getInt() <= num) {
         this.apply(((VirtualPacing.Offer)this.kq.removeFirst()).get(), num);
      }

      if (this.ks == null) {
         return null;
      } else {
         PublishedPath2 publishedPath22 = this.ks;
         if (this.kt != null) {
            int num3 = this.kt;
            return RangesKt.coerceIn(num - num3, 0, publishedPath22.getAlt().get().getInt());
         } else {
            return null;
         }
      }
   }

   public final void apply(PublishedPath2 arg, int i) {
      PublishedPath2 publishedPath2 = this.ks;
      Integer numObj;
      if (publishedPath2 != null) {
         PublishedPath2 publishedPath22 = publishedPath2;
         boolean flag = false;
         numObj = RangesKt.coerceIn(i - (this.kt != null ? this.kt : i), 0, publishedPath22.getAlt().get().getInt());
      } else {
         numObj = null;
      }

      Integer numObj2 = numObj;
      ImprovementArbiter.Verdict verdict = ImprovementArbiter.compute(ImprovementArbiter.REF, publishedPath2, numObj2, false, arg, false, 16, null);
      if (Intrinsics.areEqual(verdict, ImprovementArbiter.Verdict.BeginFresh.REF)) {
         this.ks = arg;
         this.kt = i;
         if (this.kx < 0) {
            this.kx = i;
         }

         this.ku = arg.getInt();
      } else if (verdict instanceof ImprovementArbiter.Verdict.Adopt) {
         this.ks = arg;
         this.ku = arg.getInt();
      } else if (verdict instanceof ImprovementArbiter.Verdict.Keep) {
         this.kv = Math.max(this.kv, arg.getInt());
      } else if (!Intrinsics.areEqual(verdict, ImprovementArbiter.Verdict.DeferForObservation.REF)) {
         throw new NoWhenBranchMatchedException();
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Offer {
      public final int kA;
      @NotNull
      public final PublishedPath2 kB;

      public Offer(int i, @NotNull PublishedPath2 arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.kA = i;
         this.kB = arg;
      }

      public final int getInt() {
         return this.kA;
      }

      @NotNull
      public final PublishedPath2 get() {
         return this.kB;
      }
   }
}
