package kuro.neo.pathing.world;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CoarseVoxel {
   @NotNull
   public static final CoarseVoxel.Companion rD = new CoarseVoxel.Companion();
   public final boolean rE;
   public final boolean rF;
   @Nullable
   public final Double rG;
   public final double rH;
   public final boolean rI;
   @NotNull
   public final Medium rJ;
   public final int rK;
   public final boolean rL;
   public final double rM;
   public static final double rN = 1.0;
   public static final int rO = 1;
   public static final int rP = 2;
   public static final int rQ = 4;
   public static final int rR = 8;
   public static final int rS = 15;
   @NotNull
   public static final CoarseVoxel rT = new CoarseVoxel(true, true, null, 0.0, false, null, 0, false, 0.0, 504, null);
   @NotNull
   public static final CoarseVoxel rU = new CoarseVoxel(false, false, 1.0, 0.0, false, null, 0, false, 0.0, 504, null);
   @NotNull
   public static final CoarseVoxel rV = compute(rU, false, false, null, 0.0, true, null, 0, false, 0.0, 495, null);
   @NotNull
   public static final CoarseVoxel rW = new CoarseVoxel(false, false, null, 1.0, false, Medium.tD, 0, false, 0.0, 464, null);
   @NotNull
   public static final CoarseVoxel rX = new CoarseVoxel(false, false, null, 0.0, false, Medium.tD, 0, false, 0.0, 472, null);
   @NotNull
   public static final CoarseVoxel rY = new CoarseVoxel(true, true, null, 0.0, false, Medium.tA, 0, false, 0.0, 472, null);
   @NotNull
   public static final CoarseVoxel rZ = new CoarseVoxel(false, false, null, 0.0, false, Medium.tB, 15, false, 0.0, 408, null);

   public CoarseVoxel(boolean bl, boolean bl2, @Nullable Double double_, double d, boolean bl3, @NotNull Medium arg, int i, boolean bl4, double e) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.rE = bl;
      this.rF = bl2;
      this.rG = double_;
      this.rH = d;
      this.rI = bl3;
      this.rJ = arg;
      this.rK = i;
      this.rL = bl4;
      this.rM = e;
   }

   public CoarseVoxel(
      boolean bl,
      boolean bl2,
      Double double_,
      double d,
      boolean bl3,
      Medium arg,
      int i,
      boolean bl4,
      double e,
      int j,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(bl, bl2, double_, ((j & 8) != 0 ? 0.0 : d), ((j & 16) != 0 ? false : bl3), ((j & 32) != 0 ? bl ? Medium.tz : Medium.tC : arg), ((j & 64) != 0 ? bl ? 15 : 0 : i), ((j & 128) != 0 ? false : bl4), ((j & 256) != 0 ? 1.0 : e));
   }

   public final boolean checkNext() {
      return this.rE;
   }

   public final boolean checkEx() {
      return this.rF;
   }

   @Nullable
   public final Double getDoubleCore() {
      return this.rG;
   }

   public final double getDoubleMain() {
      return this.rH;
   }

   public final boolean checkAux() {
      return this.rI;
   }

   @NotNull
   public final Medium get() {
      return this.rJ;
   }

   public final int getIntAlt() {
      return this.rK;
   }

   public final boolean checkMain() {
      return this.rL;
   }

   public final double getDoubleNext() {
      return this.rM;
   }

   public final double getDoubleSub() {
      return (this.rG != null ? this.rG : 1.0) - 1.0;
   }

   public final boolean checkCore() {
      return this.rH > 0.0;
   }

   public final boolean matches(int i) {
      return (this.rK & i) == i;
   }

   public final boolean check() {
      return this.rE;
   }

   public final boolean checkAlt() {
      return this.rF;
   }

   @Nullable
   public final Double getDoubleAlt() {
      return this.rG;
   }

   public final double getDoubleExtra() {
      return this.rH;
   }

   public final boolean checkSub() {
      return this.rI;
   }

   @NotNull
   public final Medium getSub() {
      return this.rJ;
   }

   public final int getInt() {
      return this.rK;
   }

   public final boolean checkExtra() {
      return this.rL;
   }

   public final double getDouble() {
      return this.rM;
   }

   @NotNull
   public final CoarseVoxel compute(boolean bl, boolean bl2, @Nullable Double double_, double d, boolean bl3, @NotNull Medium arg, int i, boolean bl4, double e) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new CoarseVoxel(bl, bl2, double_, d, bl3, arg, i, bl4, e);
   }

   public static CoarseVoxel compute(
      CoarseVoxel arg, boolean bl, boolean bl2, Double double_, double d, boolean bl3, Medium arg2, int i, boolean bl4, double e, int j, Object object
   ) {
      if ((j & 1) != 0) {
         bl = arg.rE;
      }

      if ((j & 2) != 0) {
         bl2 = arg.rF;
      }

      if ((j & 4) != 0) {
         double_ = arg.rG;
      }

      if ((j & 8) != 0) {
         d = arg.rH;
      }

      if ((j & 16) != 0) {
         bl3 = arg.rI;
      }

      if ((j & 32) != 0) {
         arg2 = arg.rJ;
      }

      if ((j & 64) != 0) {
         i = arg.rK;
      }

      if ((j & 128) != 0) {
         bl4 = arg.rL;
      }

      if ((j & 256) != 0) {
         e = arg.rM;
      }

      return arg.compute(bl, bl2, double_, d, bl3, arg2, i, bl4, e);
   }

   @NotNull
   @Override
   public String toString() {
      return "CoarseVoxel(fullyPassable="
         + this.rE
         + ", centerPassable="
         + this.rF
         + ", standingSurface="
         + this.rG
         + ", intrusionHeight="
         + this.rH
         + ", bouncy="
         + this.rI
         + ", medium="
         + this.rJ
         + ", openSides="
         + this.rK
         + ", partial="
         + this.rL
         + ", velocityMultiplier="
         + this.rM
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Boolean.hashCode(this.rE);
      num = num * 31 + Boolean.hashCode(this.rF);
      num = num * 31 + (this.rG == null ? 0 : this.rG.hashCode());
      num = num * 31 + Double.hashCode(this.rH);
      num = num * 31 + Boolean.hashCode(this.rI);
      num = num * 31 + this.rJ.hashCode();
      num = num * 31 + Integer.hashCode(this.rK);
      num = num * 31 + Boolean.hashCode(this.rL);
      return num * 31 + Double.hashCode(this.rM);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof CoarseVoxel coarseVoxel)) {
         return false;
      } else if (this.rE != coarseVoxel.rE) {
         return false;
      } else if (this.rF != coarseVoxel.rF) {
         return false;
      } else if (!Intrinsics.areEqual(this.rG, coarseVoxel.rG)) {
         return false;
      } else if (Double.compare(this.rH, coarseVoxel.rH) != 0) {
         return false;
      } else if (this.rI != coarseVoxel.rI) {
         return false;
      } else if (this.rJ != coarseVoxel.rJ) {
         return false;
      } else if (this.rK != coarseVoxel.rK) {
         return false;
      } else {
         return this.rL != coarseVoxel.rL ? false : Double.compare(this.rM, coarseVoxel.rM) == 0;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public final int computeInt(int i, int j) {
         return i > 0 ? 1 : (i < 0 ? 2 : (j > 0 ? 4 : (j < 0 ? 8 : 0)));
      }

      public final int computeIntAlt(int i, int j) {
         return this.computeInt(i, 0) | this.computeInt(0, j);
      }

      public final int computeIntAlt(int i) {
         return (i & 1) - ((i & 2) >>> 1);
      }

      public final int computeInt(int i) {
         return ((i & 4) >>> 2) - ((i & 8) >>> 3);
      }

      @NotNull
      public final CoarseVoxel getCore() {
         return CoarseVoxel.rT;
      }

      @NotNull
      public final CoarseVoxel get() {
         return CoarseVoxel.rU;
      }

      @NotNull
      public final CoarseVoxel getSub() {
         return CoarseVoxel.rV;
      }

      @NotNull
      public final CoarseVoxel getMain() {
         return CoarseVoxel.rW;
      }

      @NotNull
      public final CoarseVoxel getNext() {
         return CoarseVoxel.rX;
      }

      @NotNull
      public final CoarseVoxel getAlt() {
         return CoarseVoxel.rY;
      }

      @NotNull
      public final CoarseVoxel getExtra() {
         return CoarseVoxel.rZ;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
