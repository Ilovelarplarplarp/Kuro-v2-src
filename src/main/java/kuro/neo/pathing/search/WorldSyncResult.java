package kuro.neo.pathing.search;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.VoxelPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface WorldSyncResult permits WorldSyncResult.Changed, WorldSyncResult.Quiet, WorldSyncResult.Woken {
   @NotNull
   default Set<VoxelPos> getSetNext() {
      return SetsKt.emptySet();
   }

   @NotNull
   default Set<PathingChunk> getSetMain() {
      return SetsKt.emptySet();
   }

   @Nullable
   default Long getLong() {
      return null;
   }

   final class Changed implements WorldSyncResult {
      @Nullable
      public final CoarseRoutePlan kI;
      @NotNull
      public final Set<VoxelPos> kJ;
      @NotNull
      public final Set<PathingChunk> kK;
      @Nullable
      public final Long kL;

      public Changed(@Nullable CoarseRoutePlan arg, @NotNull Set<VoxelPos> set, @NotNull Set<PathingChunk> set2, @Nullable Long long_) {
         super();
         Intrinsics.checkNotNullParameter(set, "");
         Intrinsics.checkNotNullParameter(set2, "");
         this.kI = arg;
         this.kJ = set;
         this.kK = set2;
         this.kL = long_;
      }

      public Changed(CoarseRoutePlan arg, Set set, Set set2, Long long_, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(arg, ((i & 2) != 0 ? SetsKt.emptySet() : set), ((i & 4) != 0 ? SetsKt.emptySet() : set2), ((i & 8) != 0 ? null : long_));
      }

      @Nullable
      public final CoarseRoutePlan get() {
         return this.kI;
      }

      @NotNull
      @Override
      public Set<VoxelPos> getSetNext() {
         return this.kJ;
      }

      @NotNull
      @Override
      public Set<PathingChunk> getSetMain() {
         return this.kK;
      }

      @Nullable
      @Override
      public Long getLong() {
         return this.kL;
      }

      @Nullable
      public final CoarseRoutePlan getAlt() {
         return this.kI;
      }

      @NotNull
      public final Set<VoxelPos> getSetAlt() {
         return this.kJ;
      }

      @NotNull
      public final Set<PathingChunk> getSet() {
         return this.kK;
      }

      @Nullable
      public final Long getLongAlt() {
         return this.kL;
      }

      @NotNull
      public final WorldSyncResult.Changed compute(
         @Nullable CoarseRoutePlan arg, @NotNull Set<VoxelPos> set, @NotNull Set<PathingChunk> set2, @Nullable Long long_
      ) {
         Intrinsics.checkNotNullParameter(set, "");
         Intrinsics.checkNotNullParameter(set2, "");
         return new WorldSyncResult.Changed(arg, set, set2, long_);
      }

      public static WorldSyncResult.Changed compute(WorldSyncResult.Changed arg, CoarseRoutePlan arg2, Set set, Set set2, Long long_, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.kI;
         }

         if ((i & 2) != 0) {
            set = arg.kJ;
         }

         if ((i & 4) != 0) {
            set2 = arg.kK;
         }

         if ((i & 8) != 0) {
            long_ = arg.kL;
         }

         return arg.compute(arg2, set, set2, long_);
      }

      @NotNull
      @Override
      public String toString() {
         return "Changed(route=" + this.kI + ", mutations=" + this.kJ + ", chunks=" + this.kK + ", revision=" + this.kL + ")";
      }

      @Override
      public int hashCode() {
         int num = this.kI == null ? 0 : this.kI.hashCode();
         num = num * 31 + this.kJ.hashCode();
         num = num * 31 + this.kK.hashCode();
         return num * 31 + (this.kL == null ? 0 : this.kL.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof WorldSyncResult.Changed changed)) {
            return false;
         } else if (!Intrinsics.areEqual(this.kI, changed.kI)) {
            return false;
         } else if (!Intrinsics.areEqual(this.kJ, changed.kJ)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.kK, changed.kK) ? false : Intrinsics.areEqual(this.kL, changed.kL);
         }
      }
   }

   final class Part {
      @Deprecated
      @NotNull
      public static Set<VoxelPos> computeSetAlt(@NotNull WorldSyncResult arg) {
         return arg.getSetNext();
      }

      @Deprecated
      @NotNull
      public static Set<PathingChunk> computeSet(@NotNull WorldSyncResult arg) {
         return arg.getSetMain();
      }

      @Deprecated
      @Nullable
      public static Long computeLong(@NotNull WorldSyncResult arg) {
         return arg.getLong();
      }
   }

   final class Quiet implements WorldSyncResult {
      @NotNull
      public static final WorldSyncResult.Quiet kM = new WorldSyncResult.Quiet();

      @NotNull
      @Override
      public String toString() {
         return "Quiet";
      }

      @Override
      public int hashCode() {
         return -2063108808;
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return this == object ? true : object instanceof WorldSyncResult.Quiet;
      }
   }

   final class Woken implements WorldSyncResult {
      @NotNull
      public final Set<VoxelPos> kN;
      @NotNull
      public final Set<PathingChunk> kO;
      @Nullable
      public final Long kP;

      public Woken(@NotNull Set<VoxelPos> set, @NotNull Set<PathingChunk> set2, @Nullable Long long_) {
         super();
         Intrinsics.checkNotNullParameter(set, "");
         Intrinsics.checkNotNullParameter(set2, "");
         this.kN = set;
         this.kO = set2;
         this.kP = long_;
      }

      public Woken(Set set, Set set2, Long long_, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(((i & 1) != 0 ? SetsKt.emptySet() : set), ((i & 2) != 0 ? SetsKt.emptySet() : set2), ((i & 4) != 0 ? null : long_));
      }

      @NotNull
      @Override
      public Set<VoxelPos> getSetNext() {
         return this.kN;
      }

      @NotNull
      @Override
      public Set<PathingChunk> getSetMain() {
         return this.kO;
      }

      @Nullable
      @Override
      public Long getLong() {
         return this.kP;
      }

      @NotNull
      public final Set<VoxelPos> getSet() {
         return this.kN;
      }

      @NotNull
      public final Set<PathingChunk> getSetAlt() {
         return this.kO;
      }

      @Nullable
      public final Long getLongAlt() {
         return this.kP;
      }

      @NotNull
      public final WorldSyncResult.Woken compute(@NotNull Set<VoxelPos> set, @NotNull Set<PathingChunk> set2, @Nullable Long long_) {
         Intrinsics.checkNotNullParameter(set, "");
         Intrinsics.checkNotNullParameter(set2, "");
         return new WorldSyncResult.Woken(set, set2, long_);
      }

      public static WorldSyncResult.Woken compute(WorldSyncResult.Woken arg, Set set, Set set2, Long long_, int i, Object object) {
         if ((i & 1) != 0) {
            set = arg.kN;
         }

         if ((i & 2) != 0) {
            set2 = arg.kO;
         }

         if ((i & 4) != 0) {
            long_ = arg.kP;
         }

         return arg.compute(set, set2, long_);
      }

      @NotNull
      @Override
      public String toString() {
         return "Woken(mutations=" + this.kN + ", chunks=" + this.kO + ", revision=" + this.kP + ")";
      }

      @Override
      public int hashCode() {
         int num = this.kN.hashCode();
         num = num * 31 + this.kO.hashCode();
         return num * 31 + (this.kP == null ? 0 : this.kP.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof WorldSyncResult.Woken woken)) {
            return false;
         } else if (!Intrinsics.areEqual(this.kN, woken.kN)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.kO, woken.kO) ? false : Intrinsics.areEqual(this.kP, woken.kP);
         }
      }

      public Woken() {
         this(null, null, null, 7, null);
      }
   }
}
