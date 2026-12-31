package kuro.neo.pathing.actions;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.FallLimits;
import kuro.neo.pathing.world.snapshot.HazardRules;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SimpleMoveOptions {
   @NotNull
   public static final SimpleMoveOptions.Companion REF = new SimpleMoveOptions.Companion();
   public final boolean flag;
   public final boolean flagAlt;
   public final int count;
   public final int countAlt;
   public final boolean flagNext;
   public final boolean flagMain;
   public final boolean flagSub;
   public final boolean flagExtra;
   public final int countNext;
   public final int countMain;
   public final boolean flagCore;
   public final boolean flagAux;
   public final boolean flag_8;
   public final int countSub;
   public final boolean flag_9;
   public final boolean flag_10;
   @NotNull
   public final FallLimits ref;
   @NotNull
   public final HazardRules refAlt;
   public final boolean flag_11;
   public final int countExtra;
   public final double value;
   public final double valueAlt;
   public static final double VALUE = 2.0 / CoarseMoveRates.REF.getDoubleAlt();
   public static final int COUNT = 60;
   public static final int COUNTAlt = 3;
   public static final int COUNTNext = 4;
   public static final int COUNTMain = 5;
   public static final int COUNTSub = 8;
   public static final int COUNTExtra = 3;

   public SimpleMoveOptions(
      boolean bl,
      boolean bl2,
      int i,
      int j,
      boolean bl3,
      boolean bl4,
      boolean bl5,
      boolean bl6,
      int k,
      int l,
      boolean bl7,
      boolean bl8,
      boolean bl9,
      int m,
      boolean bl10,
      boolean bl11,
      @NotNull FallLimits arg,
      @NotNull HazardRules arg2,
      boolean bl12,
      int n,
      double d,
      double e
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.flag = bl;
      this.flagAlt = bl2;
      this.count = i;
      this.countAlt = j;
      this.flagNext = bl3;
      this.flagMain = bl4;
      this.flagSub = bl5;
      this.flagExtra = bl6;
      this.countNext = k;
      this.countMain = l;
      this.flagCore = bl7;
      this.flagAux = bl8;
      this.flag_8 = bl9;
      this.countSub = m;
      this.flag_9 = bl10;
      this.flag_10 = bl11;
      this.ref = arg;
      this.refAlt = arg2;
      this.flag_11 = bl12;
      this.countExtra = n;
      this.value = d;
      this.valueAlt = e;
      if (this.count < 0) {
         boolean flag2 = false;
         String str = "maxWalkOffDepth must be non-negative";
         throw new IllegalArgumentException(str.toString());
      }

      if (this.countAlt < 1) {
         boolean flag3 = false;
         String str2 = "maxDropSpan must reach at least the adjacent stance";
         throw new IllegalArgumentException(str2.toString());
      }

      if (this.countNext < 2) {
         boolean flag4 = false;
         String str3 = "maxJumpSpan must reach past the adjacent stance";
         throw new IllegalArgumentException(str3.toString());
      }

      if (this.countSub < 3) {
         boolean flag5 = false;
         String str4 = "a bounce needs a fall deep enough to rebound from";
         throw new IllegalArgumentException(str4.toString());
      }

      if (this.countMain < 0) {
         boolean flag6 = false;
         String str5 = "maxJumpDrop must be non-negative";
         throw new IllegalArgumentException(str5.toString());
      }

      if (!(this.valueAlt >= 0.0)) {
         boolean flag7 = false;
         String str6 = "frontierTicksPerBlock must be non-negative";
         throw new IllegalArgumentException(str6.toString());
      }

      int num = this.countExtra;
      if (0 <= num ? num >= 300 : true) {
         boolean flag8 = false;
         String str7 = "airReserve must leave air to spend";
         throw new IllegalArgumentException(str7.toString());
      }
   }

   public SimpleMoveOptions(
      boolean bl,
      boolean bl2,
      int i,
      int j,
      boolean bl3,
      boolean bl4,
      boolean bl5,
      boolean bl6,
      int k,
      int l,
      boolean bl7,
      boolean bl8,
      boolean bl9,
      int m,
      boolean bl10,
      boolean bl11,
      FallLimits arg,
      HazardRules arg2,
      boolean bl12,
      int n,
      double d,
      double e,
      int o,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(((o & 1) != 0 ? true : bl), ((o & 2) != 0 ? true : bl2), ((o & 4) != 0 ? 3 : i), ((o & 8) != 0 ? 2 : j), ((o & 16) != 0 ? false : bl3), ((o & 32) != 0 ? true : bl4), ((o & 64) != 0 ? true : bl5), ((o & 128) != 0 ? true : bl6), ((o & 256) != 0 ? 5 : k), ((o & 512) != 0 ? 1 : l), ((o & 1024) != 0 ? true : bl7), ((o & 2048) != 0 ? true : bl8), ((o & 4096) != 0 ? false : bl9), ((o & 8192) != 0 ? 8 : m), ((o & 16384) != 0 ? true : bl10), ((o & 32768) != 0 ? false : bl11), ((o & 65536) != 0 ? new FallLimits(0, 0.0, 0.0, 7, null) : arg), ((o & 131072) != 0 ? HazardRules.vl.get() : arg2), ((o & 262144) != 0 ? false : bl12), ((o & 524288) != 0 ? 60 : n), ((o & 1048576) != 0 ? 0.0 : d), ((o & 2097152) != 0 ? VALUE : e));
   }

   public final boolean check_20() {
      return this.flag;
   }

   public final boolean checkExtra() {
      return this.flagAlt;
   }

   public final int getIntAux() {
      return this.count;
   }

   public final int getIntExt() {
      return this.countAlt;
   }

   public final boolean check_16() {
      return this.flagNext;
   }

   public final boolean checkNext() {
      return this.flagMain;
   }

   public final boolean checkEx() {
      return this.flagSub;
   }

   public final boolean checkMain() {
      return this.flagExtra;
   }

   public final int getIntNext() {
      return this.countNext;
   }

   public final int getIntCore() {
      return this.countMain;
   }

   public final boolean checkExt() {
      return this.flagCore;
   }

   public final boolean check_18() {
      return this.flagAux;
   }

   public final boolean check_22() {
      return this.flag_8;
   }

   public final int getIntAlt() {
      return this.countSub;
   }

   public final boolean check() {
      return this.flag_9;
   }

   public final boolean checkCore() {
      return this.flag_10;
   }

   @NotNull
   public final FallLimits getMain() {
      return this.ref;
   }

   @NotNull
   public final HazardRules getAlt() {
      return this.refAlt;
   }

   public final boolean checkAux() {
      return this.flag_11;
   }

   public final int getInt_10() {
      return this.countExtra;
   }

   public final double getDoubleSub() {
      return this.value;
   }

   public final double getDoubleNext() {
      return this.valueAlt;
   }

   public final boolean checkSub() {
      return this.flag;
   }

   public final boolean check_21() {
      return this.flagAlt;
   }

   public final int getIntMain() {
      return this.count;
   }

   public final int getIntSub() {
      return this.countAlt;
   }

   public final boolean check_11() {
      return this.flagNext;
   }

   public final boolean checkAlt() {
      return this.flagMain;
   }

   public final boolean check_10() {
      return this.flagSub;
   }

   public final boolean check_15() {
      return this.flagExtra;
   }

   public final int getIntExtra() {
      return this.countNext;
   }

   public final int getIntEx() {
      return this.countMain;
   }

   public final boolean check_12() {
      return this.flagCore;
   }

   public final boolean check_13() {
      return this.flagAux;
   }

   public final boolean check_23() {
      return this.flag_8;
   }

   public final int getInt_11() {
      return this.countSub;
   }

   public final boolean check_14() {
      return this.flag_9;
   }

   public final boolean check_19() {
      return this.flag_10;
   }

   @NotNull
   public final FallLimits get() {
      return this.ref;
   }

   @NotNull
   public final HazardRules getNext() {
      return this.refAlt;
   }

   public final boolean check_17() {
      return this.flag_11;
   }

   public final int getInt() {
      return this.countExtra;
   }

   public final double getDouble() {
      return this.value;
   }

   public final double getDoubleAlt() {
      return this.valueAlt;
   }

   @NotNull
   public final SimpleMoveOptions compute(
      boolean bl,
      boolean bl2,
      int i,
      int j,
      boolean bl3,
      boolean bl4,
      boolean bl5,
      boolean bl6,
      int k,
      int l,
      boolean bl7,
      boolean bl8,
      boolean bl9,
      int m,
      boolean bl10,
      boolean bl11,
      @NotNull FallLimits arg,
      @NotNull HazardRules arg2,
      boolean bl12,
      int n,
      double d,
      double e
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return new SimpleMoveOptions(bl, bl2, i, j, bl3, bl4, bl5, bl6, k, l, bl7, bl8, bl9, m, bl10, bl11, arg, arg2, bl12, n, d, e);
   }

   public static SimpleMoveOptions compute(
      SimpleMoveOptions arg,
      boolean bl,
      boolean bl2,
      int i,
      int j,
      boolean bl3,
      boolean bl4,
      boolean bl5,
      boolean bl6,
      int k,
      int l,
      boolean bl7,
      boolean bl8,
      boolean bl9,
      int m,
      boolean bl10,
      boolean bl11,
      FallLimits arg2,
      HazardRules arg3,
      boolean bl12,
      int n,
      double d,
      double e,
      int o,
      Object object
   ) {
      if ((o & 1) != 0) {
         bl = arg.flag;
      }

      if ((o & 2) != 0) {
         bl2 = arg.flagAlt;
      }

      if ((o & 4) != 0) {
         i = arg.count;
      }

      if ((o & 8) != 0) {
         j = arg.countAlt;
      }

      if ((o & 16) != 0) {
         bl3 = arg.flagNext;
      }

      if ((o & 32) != 0) {
         bl4 = arg.flagMain;
      }

      if ((o & 64) != 0) {
         bl5 = arg.flagSub;
      }

      if ((o & 128) != 0) {
         bl6 = arg.flagExtra;
      }

      if ((o & 256) != 0) {
         k = arg.countNext;
      }

      if ((o & 512) != 0) {
         l = arg.countMain;
      }

      if ((o & 1024) != 0) {
         bl7 = arg.flagCore;
      }

      if ((o & 2048) != 0) {
         bl8 = arg.flagAux;
      }

      if ((o & 4096) != 0) {
         bl9 = arg.flag_8;
      }

      if ((o & 8192) != 0) {
         m = arg.countSub;
      }

      if ((o & 16384) != 0) {
         bl10 = arg.flag_9;
      }

      if ((o & 32768) != 0) {
         bl11 = arg.flag_10;
      }

      if ((o & 65536) != 0) {
         arg2 = arg.ref;
      }

      if ((o & 131072) != 0) {
         arg3 = arg.refAlt;
      }

      if ((o & 262144) != 0) {
         bl12 = arg.flag_11;
      }

      if ((o & 524288) != 0) {
         n = arg.countExtra;
      }

      if ((o & 1048576) != 0) {
         d = arg.value;
      }

      if ((o & 2097152) != 0) {
         e = arg.valueAlt;
      }

      return arg.compute(bl, bl2, i, j, bl3, bl4, bl5, bl6, k, l, bl7, bl8, bl9, m, bl10, bl11, arg2, arg3, bl12, n, d, e);
   }

   @NotNull
   @Override
   public String toString() {
      return "SimpleMoveOptions(allowDiagonal="
         + this.flag
         + ", allowStepUp="
         + this.flagAlt
         + ", maxWalkOffDepth="
         + this.count
         + ", maxDropSpan="
         + this.countAlt
         + ", allowClimbing="
         + this.flagNext
         + ", allowSwimming="
         + this.flagMain
         + ", allowDiving="
         + this.flagSub
         + ", allowJumpCandidates="
         + this.flagExtra
         + ", maxJumpSpan="
         + this.countNext
         + ", maxJumpDrop="
         + this.countMain
         + ", allowOffAxisJumps="
         + this.flagCore
         + ", allowDeepDropJumps="
         + this.flagAux
         + ", allowSlimeBounces="
         + this.flag_8
         + ", maxBounceDrop="
         + this.countSub
         + ", allowDeepFalls="
         + this.flag_9
         + ", allowNeoJumps="
         + this.flag_10
         + ", fallLimits="
         + this.ref
         + ", hazards="
         + this.refAlt
         + ", avoidMobs="
         + this.flag_11
         + ", airReserve="
         + this.countExtra
         + ", jumpPenaltyTicks="
         + this.value
         + ", frontierTicksPerBlock="
         + this.valueAlt
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Boolean.hashCode(this.flag);
      num = num * 31 + Boolean.hashCode(this.flagAlt);
      num = num * 31 + Integer.hashCode(this.count);
      num = num * 31 + Integer.hashCode(this.countAlt);
      num = num * 31 + Boolean.hashCode(this.flagNext);
      num = num * 31 + Boolean.hashCode(this.flagMain);
      num = num * 31 + Boolean.hashCode(this.flagSub);
      num = num * 31 + Boolean.hashCode(this.flagExtra);
      num = num * 31 + Integer.hashCode(this.countNext);
      num = num * 31 + Integer.hashCode(this.countMain);
      num = num * 31 + Boolean.hashCode(this.flagCore);
      num = num * 31 + Boolean.hashCode(this.flagAux);
      num = num * 31 + Boolean.hashCode(this.flag_8);
      num = num * 31 + Integer.hashCode(this.countSub);
      num = num * 31 + Boolean.hashCode(this.flag_9);
      num = num * 31 + Boolean.hashCode(this.flag_10);
      num = num * 31 + this.ref.hashCode();
      num = num * 31 + this.refAlt.hashCode();
      num = num * 31 + Boolean.hashCode(this.flag_11);
      num = num * 31 + Integer.hashCode(this.countExtra);
      num = num * 31 + Double.hashCode(this.value);
      return num * 31 + Double.hashCode(this.valueAlt);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof SimpleMoveOptions simpleMoveOptions)) {
         return false;
      } else if (this.flag != simpleMoveOptions.flag) {
         return false;
      } else if (this.flagAlt != simpleMoveOptions.flagAlt) {
         return false;
      } else if (this.count != simpleMoveOptions.count) {
         return false;
      } else if (this.countAlt != simpleMoveOptions.countAlt) {
         return false;
      } else if (this.flagNext != simpleMoveOptions.flagNext) {
         return false;
      } else if (this.flagMain != simpleMoveOptions.flagMain) {
         return false;
      } else if (this.flagSub != simpleMoveOptions.flagSub) {
         return false;
      } else if (this.flagExtra != simpleMoveOptions.flagExtra) {
         return false;
      } else if (this.countNext != simpleMoveOptions.countNext) {
         return false;
      } else if (this.countMain != simpleMoveOptions.countMain) {
         return false;
      } else if (this.flagCore != simpleMoveOptions.flagCore) {
         return false;
      } else if (this.flagAux != simpleMoveOptions.flagAux) {
         return false;
      } else if (this.flag_8 != simpleMoveOptions.flag_8) {
         return false;
      } else if (this.countSub != simpleMoveOptions.countSub) {
         return false;
      } else if (this.flag_9 != simpleMoveOptions.flag_9) {
         return false;
      } else if (this.flag_10 != simpleMoveOptions.flag_10) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, simpleMoveOptions.ref)) {
         return false;
      } else if (!Intrinsics.areEqual(this.refAlt, simpleMoveOptions.refAlt)) {
         return false;
      } else if (this.flag_11 != simpleMoveOptions.flag_11) {
         return false;
      } else if (this.countExtra != simpleMoveOptions.countExtra) {
         return false;
      } else {
         return Double.compare(this.value, simpleMoveOptions.value) != 0 ? false : Double.compare(this.valueAlt, simpleMoveOptions.valueAlt) == 0;
      }
   }

   public SimpleMoveOptions() {
      this(false, false, 0, 0, false, false, false, false, 0, 0, false, false, false, 0, false, false, null, null, false, 0, 0.0, 0.0, 4194303, null);
   }

   public static final class Companion {
      public Companion() {
      }

      public final double getDouble() {
         return SimpleMoveOptions.VALUE;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
