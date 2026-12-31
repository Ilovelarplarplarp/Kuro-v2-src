package kuro.neo.pathing.search;

import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kuro.neo.pathing.actions.BodyState;
import kuro.neo.pathing.actions.PricedDecision;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ValueAnchor3 implements BodyState {
   @NotNull
   public final MovementSimulationState jM;
   @NotNull
   public final Stance jN;
   public final int jO;
   public final int jP;
   public final int jQ;
   @Nullable
   public final ValueAnchor3 jR;
   @NotNull
   public final List<MovementSimulationInput> jS;
   @Nullable
   public final TrajectoryDecision jT;
   @NotNull
   public final List<Vec3d> jU;
   public final int jV;
   @NotNull
   public final List<Stance> jW;
   @NotNull
   public final List<CellEdit> jX;
   @Nullable
   public volatile SnapshotSimulationEnvironment jY;
   public final double jZ;
   public boolean ka;
   @Nullable
   public List<PricedDecision> kb;
   @Nullable
   public Integer kc;
   public int count;
   public int kd;
   public double ke;
   @NotNull
   public final HashSet<TrajectoryDecision> kf;
   @Nullable
   public Integer kg;
   public int kh;
   public boolean flag;
   public int ki;
   public long kj;
   public int kk;
   public double kl;
   public double km;

   public ValueAnchor3(
      @NotNull MovementSimulationState arg,
      @NotNull Stance arg2,
      int i,
      int j,
      int k,
      @Nullable ValueAnchor3 arg3,
      @NotNull List<MovementSimulationInput> list,
      @Nullable TrajectoryDecision arg4,
      @NotNull List<? extends Vec3d> list2,
      int l,
      @NotNull List<Stance> list3,
      @NotNull List<CellEdit> list4
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      Intrinsics.checkNotNullParameter(list3, "");
      Intrinsics.checkNotNullParameter(list4, "");
      this.jM = arg;
      this.jN = arg2;
      this.jO = i;
      this.jP = j;
      this.jQ = k;
      this.jR = arg3;
      this.jS = list;
      this.jT = arg4;
      this.jU = (List<Vec3d>)list2;
      this.jV = l;
      this.jW = list3;
      this.jX = list4;
      this.jZ = this.getAlt().getVec3dNext().horizontalLength();
      this.count = -1;
      this.kf = new HashSet<>();
      this.kh = -1;
      this.ki = -1;
      this.kj = Long.MIN_VALUE;
      this.kk = -1;
      this.kl = Double.NaN;
   }

   public ValueAnchor3(
      MovementSimulationState arg,
      Stance arg2,
      int i,
      int j,
      int k,
      ValueAnchor3 arg3,
      List list,
      TrajectoryDecision arg4,
      List list2,
      int l,
      List list3,
      List list4,
      int m,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         arg,
         arg2,
         i,
         j,
         k,
         arg3,
         list,
         ((m & 128) != 0 ? null : arg4),
         ((m & 256) != 0 ? CollectionsKt.emptyList() : list2),
         ((m & 512) != 0 ? 0 : l),
         ((m & 1024) != 0 ? CollectionsKt.emptyList() : list3),
         ((m & 2048) != 0 ? (arg3 != null && arg3.jX != null ? arg3.jX : CollectionsKt.emptyList()) : list4)
      );
   }

   @NotNull
   @Override
   public MovementSimulationState getAlt() {
      return this.jM;
   }

   @NotNull
   @Override
   public Stance getMain() {
      return this.jN;
   }

   public final int getInt() {
      return this.jO;
   }

   public final int getIntEx() {
      return this.jP;
   }

   public final int getIntAlt() {
      return this.jQ;
   }

   @Nullable
   public final ValueAnchor3 getSub() {
      return this.jR;
   }

   @NotNull
   public final List<MovementSimulationInput> getList() {
      return this.jS;
   }

   @Nullable
   public final TrajectoryDecision getNext() {
      return this.jT;
   }

   @NotNull
   public final List<Vec3d> getListNext() {
      return this.jU;
   }

   public final int getIntAux() {
      return this.jV;
   }

   @NotNull
   public final List<Stance> getListAlt() {
      return this.jW;
   }

   @NotNull
   public final List<CellEdit> getListSub() {
      return this.jX;
   }

   @NotNull
   public final SnapshotSimulationEnvironment compute(@NotNull SnapshotSimulationEnvironment arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.jX.isEmpty()) {
         return arg;
      }

      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this.jY;
      if (snapshotSimulationEnvironment != null) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
         boolean flag2 = false;
         return snapshotSimulationEnvironment2;
      }

      SnapshotSimulationEnvironment snapshotSimulationEnvironment3;
      label31: {
         if (this.jR != null) {
            ValueAnchor3 valueAnchor3 = this.jR;
            ValueAnchor3 valueAnchor32 = valueAnchor3;
            boolean flag3 = false;
            ValueAnchor3 valueAnchor33 = valueAnchor32.jX == this.jX ? valueAnchor3 : null;
            if ((valueAnchor32.jX == this.jX ? valueAnchor3 : null) != null) {
               snapshotSimulationEnvironment3 = valueAnchor33.compute(arg);
               break label31;
            }
         }

         snapshotSimulationEnvironment3 = null;
      }

      snapshotSimulationEnvironment = snapshotSimulationEnvironment3;
      snapshotSimulationEnvironment3 = snapshotSimulationEnvironment;
      if (snapshotSimulationEnvironment == null) {
         snapshotSimulationEnvironment3 = arg.computeAlt(this.jX);
      }

      SnapshotSimulationEnvironment snapshotSimulationEnvironment4 = snapshotSimulationEnvironment3;
      SnapshotSimulationEnvironment snapshotSimulationEnvironment5 = snapshotSimulationEnvironment4;
      boolean flag4 = false;
      this.jY = snapshotSimulationEnvironment5;
      return snapshotSimulationEnvironment4;
   }

   @Override
   public double getDouble() {
      return this.jZ;
   }

   public final boolean checkAlt() {
      return this.ka;
   }

   public final void apply(boolean bl) {
      this.ka = bl;
   }

   @Nullable
   public final List<PricedDecision> getListMain() {
      return this.kb;
   }

   public final void apply(@Nullable List<PricedDecision> list) {
      this.kb = list;
   }

   @Nullable
   public final Integer getIntegerAlt() {
      return this.kc;
   }

   public final void apply(@Nullable Integer integer) {
      this.kc = integer;
   }

   public final int getIntMain() {
      return this.count;
   }

   public final void applyAlt(int i) {
      this.count = i;
   }

   public final int getIntNext() {
      return this.kd;
   }

   public final void apply(int i) {
      this.kd = i;
   }

   public final double getDoubleAlt() {
      return this.ke;
   }

   public final void applyNext(double d) {
      this.ke = d;
   }

   public final boolean matches(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.kf.add(arg);
   }

   public final boolean matchesAlt(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.kf.contains(arg);
   }

   public final void apply(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.kf.remove(arg);
      this.kd = 0;
   }

   public final void update() {
      this.kf.clear();
      this.kd = 0;
   }

   @Nullable
   @Override
   public Integer getInteger() {
      return this.kg;
   }

   public void applyAlt(@Nullable Integer integer) {
      this.kg = integer;
   }

   public final int getIntCore() {
      return this.kh;
   }

   public final void applySub(int i) {
      this.kh = i;
   }

   public final boolean check() {
      return this.flag;
   }

   public final void applyAlt(boolean bl) {
      this.flag = bl;
   }

   public final int getIntExtra() {
      return this.ki;
   }

   public final void applyNext(int i) {
      this.ki = i;
   }

   public final long getLong() {
      return this.kj;
   }

   public final void apply(long l) {
      this.kj = l;
   }

   public final int getIntSub() {
      return this.kk;
   }

   public final void applyMain(int i) {
      this.kk = i;
   }

   public final double getDoubleMain() {
      return this.kl;
   }

   public final void applyAlt(double d) {
      this.kl = d;
   }

   public final double getDoubleNext() {
      return this.km;
   }

   public final void apply(double d) {
      this.km = d;
   }

   @NotNull
   public final ValueAnchor3 getExtra() {
      return new ValueAnchor3(this.getAlt(), this.getMain(), this.jO, this.jP, this.jQ, this.jR, this.jS, this.jT, this.jU, this.jV, null, this.jX, 1024, null);
   }

   @NotNull
   public final ValueAnchor3 get() {
      return new ValueAnchor3(
         this.getAlt(), this.getMain(), this.jO, this.jP, this.jQ, this, CollectionsKt.emptyList(), null, null, this.jV, null, this.jX, 1408, null
      );
   }

   @NotNull
   public final List<ValueAnchor3> computeList(@Nullable ValueAnchor3 arg) {
      return CollectionsKt.asReversed(
         SequencesKt.toList(SequencesKt.takeWhile(SequencesKt.generateSequence(this, ValueAnchor3::compute), va -> matches(this, va)))
      );
   }

   public final boolean matches(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");

      for (ValueAnchor3 valueAnchor3 = this; valueAnchor3 != null && valueAnchor3.jO >= arg.jO; valueAnchor3 = valueAnchor3.jR) {
         if (valueAnchor3 == arg) {
            return true;
         }
      }

      return false;
   }

   @Nullable
   public final ValueAnchor3 compute(int i) {
      ValueAnchor3 valueAnchor3 = this;

      while (valueAnchor3 != null && valueAnchor3.jO > i) {
         valueAnchor3 = valueAnchor3.jR;
      }

      return valueAnchor3;
   }

   @Nullable
   public final ValueAnchor3 computeAlt(int i) {
      ValueAnchor3 valueAnchor3 = this.compute(i);
      if (valueAnchor3 != null) {
         ValueAnchor3 valueAnchor32 = valueAnchor3;
         ValueAnchor3 valueAnchor33 = valueAnchor32;
         boolean flag2 = false;
         valueAnchor3 = valueAnchor33.jO == i ? valueAnchor32 : null;
      } else {
         valueAnchor3 = null;
      }

      return valueAnchor3;
   }

   public static final ValueAnchor3 compute(ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.jR;
   }

   public static final boolean matches(ValueAnchor3 arg, ValueAnchor3 arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg2 != arg && arg2.jR != null;
   }
}
