package kuro.neo.pathing.session;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.debug.ServerCorrections;
import kuro.neo.pathing.execution.ExecutionDeviation;
import kuro.neo.pathing.execution.TrajectoryExecutionCursor;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.search.PublishedPath2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Replay {
   @NotNull
   public static final Replay.Companion qj = new Replay.Companion();
   @NotNull
   public final PublishedPath2 qk;
   @NotNull
   public final TrajectoryExecutionCursor ql;
   public final boolean qm;
   @Nullable
   public PublishedPath2 qn;
   public boolean flag;
   public long qo;
   public int qp;
   @Nullable
   public String qq;
   @Nullable
   public Integer qr;
   @Nullable
   public ExecutionDeviation qs;
   public long qt;
   public int qu;
   public int qv;
   @NotNull
   public final ArrayDeque<Pair<Integer, MovementSimulationState>> qw;
   @Deprecated
   public static final int qx = 48;

   public Replay(@NotNull PublishedPath2 arg, @NotNull TrajectoryExecutionCursor arg2, boolean bl) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.qk = arg;
      this.ql = arg2;
      this.qm = bl;
      this.qt = Long.MIN_VALUE;
      this.qu = -1;
      this.qv = ServerCorrections.REF.getInt();
      this.qw = new ArrayDeque(48);
   }

   public Replay(PublishedPath2 arg, TrajectoryExecutionCursor arg2, boolean bl, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, arg2, ((i & 4) != 0 ? false : bl));
   }

   @NotNull
   public final PublishedPath2 getMain() {
      return this.qk;
   }

   @NotNull
   public final TrajectoryExecutionCursor get() {
      return this.ql;
   }

   public final boolean checkAlt() {
      return this.qm;
   }

   @Nullable
   public final PublishedPath2 getNext() {
      return this.qn;
   }

   public final void apply(@Nullable PublishedPath2 arg) {
      this.qn = arg;
   }

   public final boolean check() {
      return this.flag;
   }

   public final void apply(boolean bl) {
      this.flag = bl;
   }

   public final long getLong() {
      return this.qo;
   }

   public final void applyAlt(long l) {
      this.qo = l;
   }

   public final int getInt() {
      return this.qp;
   }

   public final void applyNext(int i) {
      this.qp = i;
   }

   @Nullable
   public final String getText() {
      return this.qq;
   }

   public final void apply(@Nullable String string) {
      this.qq = string;
   }

   @Nullable
   public final Integer getInteger() {
      return this.qr;
   }

   public final void apply(@Nullable Integer integer) {
      this.qr = integer;
   }

   @Nullable
   public final ExecutionDeviation getAlt() {
      return this.qs;
   }

   public final void apply(@Nullable ExecutionDeviation arg) {
      this.qs = arg;
   }

   public final long getLongAlt() {
      return this.qt;
   }

   public final void apply(long l) {
      this.qt = l;
   }

   public final int getIntNext() {
      return this.qu;
   }

   public final void apply(int i) {
      this.qu = i;
   }

   public final int getIntAlt() {
      return this.qv;
   }

   public final void applyAlt(int i) {
      this.qv = i;
   }

   @NotNull
   public final ArrayDeque<Pair<Integer, MovementSimulationState>> getArrayDeque() {
      return this.qw;
   }

   public final void apply(int i, @NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.qw.size() == 48) {
         this.qw.removeFirst();
      }

      this.qw.addLast(TuplesKt.to(i, arg));
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
