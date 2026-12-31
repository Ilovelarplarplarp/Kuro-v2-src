package kuro.neo.pathing.session;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kuro.neo.pathing.search.ExecutionFeedback;
import org.jetbrains.annotations.Nullable;

public final class PlanningSession implements ExecutionFeedback {
   public volatile boolean pN;
   public volatile boolean pO;
   public long pP;
   @Nullable
   public PlanningJob pQ;
   @Nullable
   public volatile Integer pR;
   public volatile long eC;
   public volatile long pS;

   public PlanningSession(boolean bl) {
      this.pN = bl;
      this.pP = -1L;
   }

   public PlanningSession(boolean bl, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(((i & 1) != 0 ? true : bl));
   }

   public final boolean check() {
      return this.pO;
   }

   public final long getLongAlt() {
      return this.pP;
   }

   public final void applyAlt(long l) {
      this.pP = l;
   }

   @Nullable
   public final PlanningJob get() {
      return this.pQ;
   }

   public final void apply(@Nullable PlanningJob arg) {
      this.pQ = arg;
   }

   public final void update() {
      this.pN = true;
   }

   public final void apply(@Nullable Integer integer) {
      this.pR = integer;
   }

   public final void apply(int i, long l) {
      this.pR = i;
      this.eC = l;
   }

   public final void apply(long l) {
      this.pS = Math.max(this.pS, l);
   }

   @Nullable
   @Override
   public Integer getInteger() {
      return this.pN ? this.pR : null;
   }

   @Override
   public long getLongNext() {
      return this.pN ? this.eC : Long.MAX_VALUE;
   }

   @Override
   public long getLong() {
      return this.pN ? this.pS : 0L;
   }

   public final void updateAlt() {
      this.pO = true;
   }

   public PlanningSession() {
      this(false, 1, null);
   }
}
