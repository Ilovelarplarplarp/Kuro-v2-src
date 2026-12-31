package kuro.neo.pathing.session;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.search.PublishedPath2;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Telemetry {
   @NotNull
   public static final Telemetry.Companion qN = new Telemetry.Companion();
   @Nullable
   public final PublishedPath2 qO;
   public final double qP;
   public final int qQ;
   public final int qR;
   public final int qS;
   @NotNull
   public final List<Vec3d> qT;
   public final int qU;
   public final int qV;
   public final int qW;
   public final int qX;
   public final int qY;
   public final int qZ;
   @NotNull
   public final String ra;
   @Nullable
   public final RehearsalView rb;
   @NotNull
   public static final Telemetry rc = new Telemetry(null, 0.0, 0, 0, 0, CollectionsKt.emptyList(), 0, 0, 0, 0, 0, 0, null, null, 16320, null);

   public Telemetry(
      @Nullable PublishedPath2 arg,
      double d,
      int i,
      int j,
      int k,
      @NotNull List<? extends Vec3d> list,
      int l,
      int m,
      int n,
      int o,
      int p,
      int q,
      @NotNull String string,
      @Nullable RehearsalView arg2
   ) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(string, "");
      this.qO = arg;
      this.qP = d;
      this.qQ = i;
      this.qR = j;
      this.qS = k;
      this.qT = (List<Vec3d>)list;
      this.qU = l;
      this.qV = m;
      this.qW = n;
      this.qX = o;
      this.qY = p;
      this.qZ = q;
      this.ra = string;
      this.rb = arg2;
   }

   public Telemetry(
      PublishedPath2 arg,
      double d,
      int i,
      int j,
      int k,
      List list,
      int l,
      int m,
      int n,
      int o,
      int p,
      int q,
      String string,
      RehearsalView arg2,
      int r,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, d, i, j, k, list, ((r & 64) != 0 ? 0 : l), ((r & 128) != 0 ? 0 : m), ((r & 256) != 0 ? 0 : n), ((r & 512) != 0 ? 0 : o), ((r & 1024) != 0 ? 0 : p), ((r & 2048) != 0 ? 0 : q), ((r & 4096) != 0 ? "" : string), ((r & 8192) != 0 ? null : arg2));
   }

   @Nullable
   public final PublishedPath2 getSub() {
      return this.qO;
   }

   public final double getDouble() {
      return this.qP;
   }

   public final int getIntExt() {
      return this.qQ;
   }

   public final int getInt_10() {
      return this.qR;
   }

   public final int getIntMain() {
      return this.qS;
   }

   @NotNull
   public final List<Vec3d> getList() {
      return this.qT;
   }

   public final int getInt_13() {
      return this.qU;
   }

   public final int getIntNext() {
      return this.qV;
   }

   public final int getInt_11() {
      return this.qW;
   }

   public final int getIntCore() {
      return this.qX;
   }

   public final int getInt() {
      return this.qY;
   }

   public final int getIntAlt() {
      return this.qZ;
   }

   @NotNull
   public final String getText() {
      return this.ra;
   }

   @Nullable
   public final RehearsalView getAlt() {
      return this.rb;
   }

   @Nullable
   public final PublishedPath2 getMain() {
      return this.qO;
   }

   public final double getDoubleAlt() {
      return this.qP;
   }

   public final int getIntAux() {
      return this.qQ;
   }

   public final int getInt_17() {
      return this.qR;
   }

   public final int getIntSub() {
      return this.qS;
   }

   @NotNull
   public final List<Vec3d> getListAlt() {
      return this.qT;
   }

   public final int getInt_15() {
      return this.qU;
   }

   public final int getIntEx() {
      return this.qV;
   }

   public final int getInt_14() {
      return this.qW;
   }

   public final int getIntExtra() {
      return this.qX;
   }

   public final int getInt_12() {
      return this.qY;
   }

   public final int getInt_16() {
      return this.qZ;
   }

   @NotNull
   public final String getTextAlt() {
      return this.ra;
   }

   @Nullable
   public final RehearsalView getNext() {
      return this.rb;
   }

   @NotNull
   public final Telemetry compute(
      @Nullable PublishedPath2 arg,
      double d,
      int i,
      int j,
      int k,
      @NotNull List<? extends Vec3d> list,
      int l,
      int m,
      int n,
      int o,
      int p,
      int q,
      @NotNull String string,
      @Nullable RehearsalView arg2
   ) {
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(string, "");
      return new Telemetry(arg, d, i, j, k, list, l, m, n, o, p, q, string, arg2);
   }

   public static Telemetry compute(
      Telemetry arg,
      PublishedPath2 arg2,
      double d,
      int i,
      int j,
      int k,
      List list,
      int l,
      int m,
      int n,
      int o,
      int p,
      int q,
      String string,
      RehearsalView arg3,
      int r,
      Object object
   ) {
      if ((r & 1) != 0) {
         arg2 = arg.qO;
      }

      if ((r & 2) != 0) {
         d = arg.qP;
      }

      if ((r & 4) != 0) {
         i = arg.qQ;
      }

      if ((r & 8) != 0) {
         j = arg.qR;
      }

      if ((r & 16) != 0) {
         k = arg.qS;
      }

      if ((r & 32) != 0) {
         list = arg.qT;
      }

      if ((r & 64) != 0) {
         l = arg.qU;
      }

      if ((r & 128) != 0) {
         m = arg.qV;
      }

      if ((r & 256) != 0) {
         n = arg.qW;
      }

      if ((r & 512) != 0) {
         o = arg.qX;
      }

      if ((r & 1024) != 0) {
         p = arg.qY;
      }

      if ((r & 2048) != 0) {
         q = arg.qZ;
      }

      if ((r & 4096) != 0) {
         string = arg.ra;
      }

      if ((r & 8192) != 0) {
         arg3 = arg.rb;
      }

      return arg.compute(arg2, d, i, j, k, list, l, m, n, o, p, q, string, arg3);
   }

   @NotNull
   @Override
   public String toString() {
      return "Telemetry(published="
         + this.qO
         + ", maxDeviation="
         + this.qP
         + ", adopted="
         + this.qQ
         + ", recoveries="
         + this.qR
         + ", rejectedImprovements="
         + this.qS
         + ", trail="
         + this.qT
         + ", holds="
         + this.qU
         + ", repairs="
         + this.qV
         + ", pushes="
         + this.qW
         + ", leg="
         + this.qX
         + ", queuedWaypoints="
         + this.qY
         + ", sessionRestarts="
         + this.qZ
         + ", cadence="
         + this.ra
         + ", rehearsal="
         + this.rb
         + ")";
   }

   @Override
   public int hashCode() {
      int num = this.qO == null ? 0 : this.qO.hashCode();
      num = num * 31 + Double.hashCode(this.qP);
      num = num * 31 + Integer.hashCode(this.qQ);
      num = num * 31 + Integer.hashCode(this.qR);
      num = num * 31 + Integer.hashCode(this.qS);
      num = num * 31 + this.qT.hashCode();
      num = num * 31 + Integer.hashCode(this.qU);
      num = num * 31 + Integer.hashCode(this.qV);
      num = num * 31 + Integer.hashCode(this.qW);
      num = num * 31 + Integer.hashCode(this.qX);
      num = num * 31 + Integer.hashCode(this.qY);
      num = num * 31 + Integer.hashCode(this.qZ);
      num = num * 31 + this.ra.hashCode();
      return num * 31 + (this.rb == null ? 0 : this.rb.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof Telemetry telemetry)) {
         return false;
      } else if (!Intrinsics.areEqual(this.qO, telemetry.qO)) {
         return false;
      } else if (Double.compare(this.qP, telemetry.qP) != 0) {
         return false;
      } else if (this.qQ != telemetry.qQ) {
         return false;
      } else if (this.qR != telemetry.qR) {
         return false;
      } else if (this.qS != telemetry.qS) {
         return false;
      } else if (!Intrinsics.areEqual(this.qT, telemetry.qT)) {
         return false;
      } else if (this.qU != telemetry.qU) {
         return false;
      } else if (this.qV != telemetry.qV) {
         return false;
      } else if (this.qW != telemetry.qW) {
         return false;
      } else if (this.qX != telemetry.qX) {
         return false;
      } else if (this.qY != telemetry.qY) {
         return false;
      } else if (this.qZ != telemetry.qZ) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.ra, telemetry.ra) ? false : Intrinsics.areEqual(this.rb, telemetry.rb);
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final Telemetry get() {
         return Telemetry.rc;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
