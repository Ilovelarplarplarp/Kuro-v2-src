package kuro.neo.pathing.search;

import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SearchStats {
   @NotNull
   public final SearchExit hL;
   public final int hM;
   public final int hN;
   public final int hO;
   public final double hP;
   public final int hQ;
   public final int hR;
   public final int hS;
   public final int hT;
   public final int hU;
   public final int hV;
   public final int hW;
   public final int hX;
   public final int hY;
   public final int hZ;
   public final int ia;
   public final int ib;
   public final int ic;
   public final int id;
   public final int ie;
   public final int count;
   public final int ig;
   public final int ih;
   @Nullable
   public final Integer ii;
   public final int ij;
   public final int ik;
   public final long il;
   @Nullable
   public final String im;
   @NotNull
   public final Map<String, Integer> in;
   @Nullable
   public final Stance io;
   public final int ip;
   public final int iq;
   @Nullable
   public final String ir;

   public SearchStats(
      @NotNull SearchExit arg,
      int i,
      int j,
      int k,
      double d,
      int l,
      int m,
      int n,
      int o,
      int p,
      int q,
      int r,
      int s,
      int t,
      int u,
      int v,
      int w,
      int x,
      int y,
      int z,
      int aa,
      int ab,
      int ac,
      @Nullable Integer integer,
      int ad,
      int ae,
      long af,
      @Nullable String string,
      @NotNull Map<String, Integer> map,
      @Nullable Stance arg2,
      int ag,
      int ah,
      @Nullable String string2
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(map, "");
      this.hL = arg;
      this.hM = i;
      this.hN = j;
      this.hO = k;
      this.hP = d;
      this.hQ = l;
      this.hR = m;
      this.hS = n;
      this.hT = o;
      this.hU = p;
      this.hV = q;
      this.hW = r;
      this.hX = s;
      this.hY = t;
      this.hZ = u;
      this.ia = v;
      this.ib = w;
      this.ic = x;
      this.id = y;
      this.ie = z;
      this.count = aa;
      this.ig = ab;
      this.ih = ac;
      this.ii = integer;
      this.ij = ad;
      this.ik = ae;
      this.il = af;
      this.im = string;
      this.in = map;
      this.io = arg2;
      this.ip = ag;
      this.iq = ah;
      this.ir = string2;
   }

   public SearchStats(
      SearchExit arg,
      int i,
      int j,
      int k,
      double d,
      int l,
      int m,
      int n,
      int o,
      int p,
      int q,
      int r,
      int s,
      int t,
      int u,
      int v,
      int w,
      int x,
      int y,
      int z,
      int aa,
      int ab,
      int ac,
      Integer integer,
      int ad,
      int ae,
      long af,
      String string,
      Map map,
      Stance arg2,
      int ag,
      int ah,
      String string2,
      int ai,
      int aj,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, i, j, k, d, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, aa, ab, ac, integer, ((ai & 16777216) != 0 ? 0 : ad), ((ai & 33554432) != 0 ? 0 : ae), ((ai & 67108864) != 0 ? 0L : af), ((ai & 134217728) != 0 ? null : string), ((ai & 268435456) != 0 ? MapsKt.emptyMap() : map), ((ai & 536870912) != 0 ? null : arg2), ((ai & 1073741824) != 0 ? 0 : ag), ((ai & -2147483648) != 0 ? 0 : ah), ((aj & 1) != 0 ? null : string2));
   }

   @NotNull
   public final SearchExit getMain() {
      return this.hL;
   }

   public final int getInt_37() {
      return this.hM;
   }

   public final int getInt_11() {
      return this.hN;
   }

   public final int getIntNext() {
      return this.hO;
   }

   public final double getDoubleAlt() {
      return this.hP;
   }

   public final int getInt_33() {
      return this.hQ;
   }

   public final int getInt_12() {
      return this.hR;
   }

   public final int getInt_38() {
      return this.hS;
   }

   public final int getInt_36() {
      return this.hT;
   }

   public final int getInt_13() {
      return this.hU;
   }

   public final int getIntEx() {
      return this.hV;
   }

   public final int getInt_34() {
      return this.hW;
   }

   public final int getInt_16() {
      return this.hX;
   }

   public final int getInt_40() {
      return this.hY;
   }

   public final int getInt_28() {
      return this.hZ;
   }

   public final int getInt_30() {
      return this.ia;
   }

   public final int getInt_23() {
      return this.ib;
   }

   public final int getInt_17() {
      return this.ic;
   }

   public final int getInt_27() {
      return this.id;
   }

   public final int getInt_44() {
      return this.ie;
   }

   public final int getIntExtra() {
      return this.count;
   }

   public final int getIntCore() {
      return this.ig;
   }

   public final int getInt_20() {
      return this.ih;
   }

   @Nullable
   public final Integer getIntegerAlt() {
      return this.ii;
   }

   public final int getInt_29() {
      return this.ij;
   }

   public final int getInt_22() {
      return this.ik;
   }

   public final long getLong() {
      return this.il;
   }

   @Nullable
   public final String getTextNext() {
      return this.im;
   }

   @NotNull
   public final Map<String, Integer> getMap() {
      return this.in;
   }

   @Nullable
   public final Stance get() {
      return this.io;
   }

   public final int getIntAux() {
      return this.ip;
   }

   public final int getInt_49() {
      return this.iq;
   }

   @Nullable
   public final String getTextMain() {
      return this.ir;
   }

   @NotNull
   @Override
   public String toString() {
      StringBuilder sb = new StringBuilder();
      StringBuilder sb2 = sb;
      boolean flag = false;
      sb2.append("exit=").append(this.hL);
      sb2.append(" expansions=").append(this.hM);
      sb2.append(" window=").append(this.hN).append('/').append(this.hO);
      String str = " temp=%.2f";
      Object[] objArr = new Object[]{this.hP};
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      sb2.append(str2);
      sb2.append(" open=").append(this.hQ);
      sb2.append(" parked=").append(this.hR);
      sb2.append(" blocked=").append(this.hS);
      sb2.append(" spent=").append(this.hT);
      sb2.append(" restarts=").append(this.hU);
      sb2.append(" route=").append(this.hW).append('/').append(this.hV);
      sb2.append(" commits=").append(this.hX);
      sb2.append(" refusals=").append(this.hY);
      if (!this.in.isEmpty()) {
         sb2.append(CollectionsKt.joinToString(this.in.entrySet(), ", ", " (", ")", -1, "...", SearchStats::computeCharSequence));
      }

      if (this.hZ > 0) {
         sb2.append(" repairs=").append(this.hZ);
      }

      if (this.ib > 0) {
         sb2.append(" first=").append(this.ia).append(" solutions=").append(this.ib);
      }

      if (this.ij > 0) {
         sb2.append(" certified=").append(this.ij).append(" replayed=").append(this.il);
      }

      if (this.ik > 0) {
         sb2.append(" certify-failures=").append(this.ik).append(" (last: ").append(this.im).append(')');
      }

      if (this.io != null) {
         Stance stance = this.io;
         boolean flag2 = false;
         sb2.append(" root=f").append(this.ie).append(' ').append(stance);
      }

      return sb.toString();
   }

   @NotNull
   public final SearchExit getAlt() {
      return this.hL;
   }

   public final int getInt_18() {
      return this.hM;
   }

   public final int getIntMain() {
      return this.hN;
   }

   public final int getInt_14() {
      return this.hO;
   }

   public final double getDouble() {
      return this.hP;
   }

   public final int getInt_43() {
      return this.hQ;
   }

   public final int getIntExt() {
      return this.hR;
   }

   public final int getInt() {
      return this.hS;
   }

   public final int getInt_45() {
      return this.hT;
   }

   public final int getInt_19() {
      return this.hU;
   }

   public final int getInt_47() {
      return this.hV;
   }

   public final int getInt_24() {
      return this.hW;
   }

   public final int getInt_41() {
      return this.hX;
   }

   public final int getInt_26() {
      return this.hY;
   }

   public final int getInt_42() {
      return this.hZ;
   }

   public final int getInt_10() {
      return this.ia;
   }

   public final int getInt_39() {
      return this.ib;
   }

   public final int getInt_46() {
      return this.ic;
   }

   public final int getInt_48() {
      return this.id;
   }

   public final int getIntAlt() {
      return this.ie;
   }

   public final int getInt_31() {
      return this.count;
   }

   public final int getInt_15() {
      return this.ig;
   }

   public final int getInt_32() {
      return this.ih;
   }

   @Nullable
   public final Integer getInteger() {
      return this.ii;
   }

   public final int getIntSub() {
      return this.ij;
   }

   public final int getInt_21() {
      return this.ik;
   }

   public final long getLongAlt() {
      return this.il;
   }

   @Nullable
   public final String getTextAlt() {
      return this.im;
   }

   @NotNull
   public final Map<String, Integer> getMapAlt() {
      return this.in;
   }

   @Nullable
   public final Stance getNext() {
      return this.io;
   }

   public final int getInt_25() {
      return this.ip;
   }

   public final int getInt_35() {
      return this.iq;
   }

   @Nullable
   public final String getText() {
      return this.ir;
   }

   @NotNull
   public final SearchStats compute(
      @NotNull SearchExit arg,
      int i,
      int j,
      int k,
      double d,
      int l,
      int m,
      int n,
      int o,
      int p,
      int q,
      int r,
      int s,
      int t,
      int u,
      int v,
      int w,
      int x,
      int y,
      int z,
      int aa,
      int ab,
      int ac,
      @Nullable Integer integer,
      int ad,
      int ae,
      long af,
      @Nullable String string,
      @NotNull Map<String, Integer> map,
      @Nullable Stance arg2,
      int ag,
      int ah,
      @Nullable String string2
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(map, "");
      return new SearchStats(arg, i, j, k, d, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, aa, ab, ac, integer, ad, ae, af, string, map, arg2, ag, ah, string2);
   }

   public static SearchStats compute(
      SearchStats arg,
      SearchExit arg2,
      int i,
      int j,
      int k,
      double d,
      int l,
      int m,
      int n,
      int o,
      int p,
      int q,
      int r,
      int s,
      int t,
      int u,
      int v,
      int w,
      int x,
      int y,
      int z,
      int aa,
      int ab,
      int ac,
      Integer integer,
      int ad,
      int ae,
      long af,
      String string,
      Map map,
      Stance arg3,
      int ag,
      int ah,
      String string2,
      int ai,
      int aj,
      Object object
   ) {
      if ((ai & 1) != 0) {
         arg2 = arg.hL;
      }

      if ((ai & 2) != 0) {
         i = arg.hM;
      }

      if ((ai & 4) != 0) {
         j = arg.hN;
      }

      if ((ai & 8) != 0) {
         k = arg.hO;
      }

      if ((ai & 16) != 0) {
         d = arg.hP;
      }

      if ((ai & 32) != 0) {
         l = arg.hQ;
      }

      if ((ai & 64) != 0) {
         m = arg.hR;
      }

      if ((ai & 128) != 0) {
         n = arg.hS;
      }

      if ((ai & 256) != 0) {
         o = arg.hT;
      }

      if ((ai & 512) != 0) {
         p = arg.hU;
      }

      if ((ai & 1024) != 0) {
         q = arg.hV;
      }

      if ((ai & 2048) != 0) {
         r = arg.hW;
      }

      if ((ai & 4096) != 0) {
         s = arg.hX;
      }

      if ((ai & 8192) != 0) {
         t = arg.hY;
      }

      if ((ai & 16384) != 0) {
         u = arg.hZ;
      }

      if ((ai & 32768) != 0) {
         v = arg.ia;
      }

      if ((ai & 65536) != 0) {
         w = arg.ib;
      }

      if ((ai & 131072) != 0) {
         x = arg.ic;
      }

      if ((ai & 262144) != 0) {
         y = arg.id;
      }

      if ((ai & 524288) != 0) {
         z = arg.ie;
      }

      if ((ai & 1048576) != 0) {
         aa = arg.count;
      }

      if ((ai & 2097152) != 0) {
         ab = arg.ig;
      }

      if ((ai & 4194304) != 0) {
         ac = arg.ih;
      }

      if ((ai & 8388608) != 0) {
         integer = arg.ii;
      }

      if ((ai & 16777216) != 0) {
         ad = arg.ij;
      }

      if ((ai & 33554432) != 0) {
         ae = arg.ik;
      }

      if ((ai & 67108864) != 0) {
         af = arg.il;
      }

      if ((ai & 134217728) != 0) {
         string = arg.im;
      }

      if ((ai & 268435456) != 0) {
         map = arg.in;
      }

      if ((ai & 536870912) != 0) {
         arg3 = arg.io;
      }

      if ((ai & 1073741824) != 0) {
         ag = arg.ip;
      }

      if ((ai & -2147483648) != 0) {
         ah = arg.iq;
      }

      if ((aj & 1) != 0) {
         string2 = arg.ir;
      }

      return arg.compute(arg2, i, j, k, d, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, aa, ab, ac, integer, ad, ae, af, string, map, arg3, ag, ah, string2);
   }

   @Override
   public int hashCode() {
      int num = this.hL.hashCode();
      num = num * 31 + Integer.hashCode(this.hM);
      num = num * 31 + Integer.hashCode(this.hN);
      num = num * 31 + Integer.hashCode(this.hO);
      num = num * 31 + Double.hashCode(this.hP);
      num = num * 31 + Integer.hashCode(this.hQ);
      num = num * 31 + Integer.hashCode(this.hR);
      num = num * 31 + Integer.hashCode(this.hS);
      num = num * 31 + Integer.hashCode(this.hT);
      num = num * 31 + Integer.hashCode(this.hU);
      num = num * 31 + Integer.hashCode(this.hV);
      num = num * 31 + Integer.hashCode(this.hW);
      num = num * 31 + Integer.hashCode(this.hX);
      num = num * 31 + Integer.hashCode(this.hY);
      num = num * 31 + Integer.hashCode(this.hZ);
      num = num * 31 + Integer.hashCode(this.ia);
      num = num * 31 + Integer.hashCode(this.ib);
      num = num * 31 + Integer.hashCode(this.ic);
      num = num * 31 + Integer.hashCode(this.id);
      num = num * 31 + Integer.hashCode(this.ie);
      num = num * 31 + Integer.hashCode(this.count);
      num = num * 31 + Integer.hashCode(this.ig);
      num = num * 31 + Integer.hashCode(this.ih);
      num = num * 31 + (this.ii == null ? 0 : this.ii.hashCode());
      num = num * 31 + Integer.hashCode(this.ij);
      num = num * 31 + Integer.hashCode(this.ik);
      num = num * 31 + Long.hashCode(this.il);
      num = num * 31 + (this.im == null ? 0 : this.im.hashCode());
      num = num * 31 + this.in.hashCode();
      num = num * 31 + (this.io == null ? 0 : this.io.hashCode());
      num = num * 31 + Integer.hashCode(this.ip);
      num = num * 31 + Integer.hashCode(this.iq);
      return num * 31 + (this.ir == null ? 0 : this.ir.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof SearchStats searchStats)) {
         return false;
      } else if (this.hL != searchStats.hL) {
         return false;
      } else if (this.hM != searchStats.hM) {
         return false;
      } else if (this.hN != searchStats.hN) {
         return false;
      } else if (this.hO != searchStats.hO) {
         return false;
      } else if (Double.compare(this.hP, searchStats.hP) != 0) {
         return false;
      } else if (this.hQ != searchStats.hQ) {
         return false;
      } else if (this.hR != searchStats.hR) {
         return false;
      } else if (this.hS != searchStats.hS) {
         return false;
      } else if (this.hT != searchStats.hT) {
         return false;
      } else if (this.hU != searchStats.hU) {
         return false;
      } else if (this.hV != searchStats.hV) {
         return false;
      } else if (this.hW != searchStats.hW) {
         return false;
      } else if (this.hX != searchStats.hX) {
         return false;
      } else if (this.hY != searchStats.hY) {
         return false;
      } else if (this.hZ != searchStats.hZ) {
         return false;
      } else if (this.ia != searchStats.ia) {
         return false;
      } else if (this.ib != searchStats.ib) {
         return false;
      } else if (this.ic != searchStats.ic) {
         return false;
      } else if (this.id != searchStats.id) {
         return false;
      } else if (this.ie != searchStats.ie) {
         return false;
      } else if (this.count != searchStats.count) {
         return false;
      } else if (this.ig != searchStats.ig) {
         return false;
      } else if (this.ih != searchStats.ih) {
         return false;
      } else if (!Intrinsics.areEqual(this.ii, searchStats.ii)) {
         return false;
      } else if (this.ij != searchStats.ij) {
         return false;
      } else if (this.ik != searchStats.ik) {
         return false;
      } else if (this.il != searchStats.il) {
         return false;
      } else if (!Intrinsics.areEqual(this.im, searchStats.im)) {
         return false;
      } else if (!Intrinsics.areEqual(this.in, searchStats.in)) {
         return false;
      } else if (!Intrinsics.areEqual(this.io, searchStats.io)) {
         return false;
      } else if (this.ip != searchStats.ip) {
         return false;
      } else {
         return this.iq != searchStats.iq ? false : Intrinsics.areEqual(this.ir, searchStats.ir);
      }
   }

   public static final CharSequence computeCharSequence(Entry entry) {
      Intrinsics.checkNotNullParameter(entry, "");
      return entry.getKey() + " " + entry.getValue();
   }
}
