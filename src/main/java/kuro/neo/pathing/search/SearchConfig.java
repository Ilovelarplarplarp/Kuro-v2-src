package kuro.neo.pathing.search;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.coarse.CoarseRoutePlan;
import kuro.neo.pathing.core.MovementId;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SearchConfig {
   @NotNull
   public static final SearchConfig.Companion fz = new SearchConfig.Companion();
   public final int fA;
   public final long fB;
   public final int fC;
   public final int fD;
   public final int fE;
   public final int fF;
   public final int fG;
   public final int fH;
   public final double fI;
   public final int fJ;
   public final boolean fK;
   @Nullable
   public final Exploration fL;
   public static final int fM = 20;
   public static final int fN = 20;
   public static final int fO = 120000;
   public static final long fP = 200L;
   public static final int fQ = 3;
   public static final int fR = 2;
   public static final int fS = 400;
   public static final int fT = 10;

   public SearchConfig(int i, long l, int j, int k, int m, int n, int o, int p, double d, int q, boolean bl, @Nullable Exploration arg) {
      this.fA = i;
      this.fB = l;
      this.fC = j;
      this.fD = k;
      this.fE = m;
      this.fF = n;
      this.fG = o;
      this.fH = p;
      this.fI = d;
      this.fJ = q;
      this.fK = bl;
      this.fL = arg;
      if (this.fA <= 0) {
         String str = "Failed requirement.";
         throw new IllegalArgumentException(str.toString());
      }

      if (this.fB < 0L) {
         String str2 = "Failed requirement.";
         throw new IllegalArgumentException(str2.toString());
      }

      if (this.fC <= 0) {
         String str3 = "Failed requirement.";
         throw new IllegalArgumentException(str3.toString());
      }

      if (this.fD < 0) {
         String str4 = "Failed requirement.";
         throw new IllegalArgumentException(str4.toString());
      }

      if (this.fH <= 0) {
         String str5 = "Failed requirement.";
         throw new IllegalArgumentException(str5.toString());
      }

      if (!(this.fI > 0.0) || !(this.fI <= 1.0)) {
         String str6 = "Failed requirement.";
         throw new IllegalArgumentException(str6.toString());
      }
   }

   public SearchConfig(
      int i,
      long l,
      int j,
      int k,
      int m,
      int n,
      int o,
      int p,
      double d,
      int q,
      boolean bl,
      Exploration arg,
      int r,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(((r & 1) != 0 ? 8000 : i), ((r & 2) != 0 ? 250L : l), ((r & 4) != 0 ? 20 : j), ((r & 8) != 0 ? 30 : k), ((r & 16) != 0 ? 0 : m), ((r & 32) != 0 ? 0 : n), ((r & 64) != 0 ? 0 : o), ((r & 128) != 0 ? 3 : p), ((r & 256) != 0 ? 1.0 : d), ((r & 512) != 0 ? 3000 : q), ((r & 1024) != 0 ? false : bl), ((r & 2048) != 0 ? null : arg));
   }

   public final int getInt_15() {
      return this.fA;
   }

   public final long getLong() {
      return this.fB;
   }

   public final int getIntMain() {
      return this.fC;
   }

   public final int getIntAux() {
      return this.fD;
   }

   public final int getInt_11() {
      return this.fE;
   }

   public final int getIntSub() {
      return this.fF;
   }

   public final int getIntExt() {
      return this.fG;
   }

   public final int getInt_12() {
      return this.fH;
   }

   public final double getDouble() {
      return this.fI;
   }

   public final int getIntEx() {
      return this.fJ;
   }

   public final boolean checkAlt() {
      return this.fK;
   }

   @Nullable
   public final Exploration get() {
      return this.fL;
   }

   public final int computeInt(@NotNull CoarseRoutePlan arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      int num;
      if (this.fE > 0) {
         num = this.fE;
         List list = arg.getList();
         int num2 = num;
         boolean flag = false;
         if (list instanceof Collection && ((Collection)list).isEmpty()) {
            num = 0;
         } else {
            int num3 = 0;

            for (Object obj : list) {
               CoarseEdge coarseEdge = (CoarseEdge)obj;
               boolean flag2 = false;
               if (MovementId.matches(coarseEdge.getText(), MovementId.REF.getTextNext())) {
                  if (++num3 < 0) {
                     CollectionsKt.throwCountOverflow();
                  }
               }
            }

            num = num3;
         }

         int num4 = num;
         num = num2 + num4 * 10;
      } else {
         num = 0;
      }

      return num;
   }

   public final int getIntExtra() {
      return this.fA;
   }

   public final long getLongAlt() {
      return this.fB;
   }

   public final int getInt_13() {
      return this.fC;
   }

   public final int getInt() {
      return this.fD;
   }

   public final int getIntAlt() {
      return this.fE;
   }

   public final int getInt_10() {
      return this.fF;
   }

   public final int getIntNext() {
      return this.fG;
   }

   public final int getInt_14() {
      return this.fH;
   }

   public final double getDoubleAlt() {
      return this.fI;
   }

   public final int getIntCore() {
      return this.fJ;
   }

   public final boolean check() {
      return this.fK;
   }

   @Nullable
   public final Exploration getAlt() {
      return this.fL;
   }

   @NotNull
   public final SearchConfig compute(int i, long l, int j, int k, int m, int n, int o, int p, double d, int q, boolean bl, @Nullable Exploration arg) {
      return new SearchConfig(i, l, j, k, m, n, o, p, d, q, bl, arg);
   }

   public static SearchConfig compute(
      SearchConfig arg, int i, long l, int j, int k, int m, int n, int o, int p, double d, int q, boolean bl, Exploration arg2, int r, Object object
   ) {
      if ((r & 1) != 0) {
         i = arg.fA;
      }

      if ((r & 2) != 0) {
         l = arg.fB;
      }

      if ((r & 4) != 0) {
         j = arg.fC;
      }

      if ((r & 8) != 0) {
         k = arg.fD;
      }

      if ((r & 16) != 0) {
         m = arg.fE;
      }

      if ((r & 32) != 0) {
         n = arg.fF;
      }

      if ((r & 64) != 0) {
         o = arg.fG;
      }

      if ((r & 128) != 0) {
         p = arg.fH;
      }

      if ((r & 256) != 0) {
         d = arg.fI;
      }

      if ((r & 512) != 0) {
         q = arg.fJ;
      }

      if ((r & 1024) != 0) {
         bl = arg.fK;
      }

      if ((r & 2048) != 0) {
         arg2 = arg.fL;
      }

      return arg.compute(i, l, j, k, m, n, o, p, d, q, bl, arg2);
   }

   @NotNull
   @Override
   public String toString() {
      return "SearchConfig(maxExpansions="
         + this.fA
         + ", safePrefixDelayMillis="
         + this.fB
         + ", horizonCommitFrames="
         + this.fC
         + ", horizonRunwayFrames="
         + this.fD
         + ", localHorizonFrames="
         + this.fE
         + ", minCommitExpansions="
         + this.fF
         + ", maxFinalCommitFrames="
         + this.fG
         + ", frontierPerKey="
         + this.fH
         + ", maxTemperature="
         + this.fI
         + ", stallExpansions="
         + this.fJ
         + ", lastResortFromStart="
         + this.fK
         + ", exploration="
         + this.fL
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.fA);
      num = num * 31 + Long.hashCode(this.fB);
      num = num * 31 + Integer.hashCode(this.fC);
      num = num * 31 + Integer.hashCode(this.fD);
      num = num * 31 + Integer.hashCode(this.fE);
      num = num * 31 + Integer.hashCode(this.fF);
      num = num * 31 + Integer.hashCode(this.fG);
      num = num * 31 + Integer.hashCode(this.fH);
      num = num * 31 + Double.hashCode(this.fI);
      num = num * 31 + Integer.hashCode(this.fJ);
      num = num * 31 + Boolean.hashCode(this.fK);
      return num * 31 + (this.fL == null ? 0 : this.fL.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof SearchConfig searchConfig)) {
         return false;
      } else if (this.fA != searchConfig.fA) {
         return false;
      } else if (this.fB != searchConfig.fB) {
         return false;
      } else if (this.fC != searchConfig.fC) {
         return false;
      } else if (this.fD != searchConfig.fD) {
         return false;
      } else if (this.fE != searchConfig.fE) {
         return false;
      } else if (this.fF != searchConfig.fF) {
         return false;
      } else if (this.fG != searchConfig.fG) {
         return false;
      } else if (this.fH != searchConfig.fH) {
         return false;
      } else if (Double.compare(this.fI, searchConfig.fI) != 0) {
         return false;
      } else if (this.fJ != searchConfig.fJ) {
         return false;
      } else {
         return this.fK != searchConfig.fK ? false : Intrinsics.areEqual(this.fL, searchConfig.fL);
      }
   }

   public SearchConfig() {
      this(0, 0L, 0, 0, 0, 0, 0, 0, 0.0, 0, false, null, 4095, null);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final SearchConfig compute(int i, int j, int k, long l) {
         return new SearchConfig(k, l, j, i, i + j * 3, 400, j * 2, 0, 0.0, 0, false, null, 3968, null);
      }

      public static SearchConfig compute(SearchConfig.Companion arg, int i, int j, int k, long l, int m, Object object) {
         if ((m & 1) != 0) {
            i = 20;
         }

         if ((m & 2) != 0) {
            j = 20;
         }

         if ((m & 4) != 0) {
            k = 120000;
         }

         if ((m & 8) != 0) {
            l = 200L;
         }

         return arg.compute(i, j, k, l);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
