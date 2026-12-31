package kuro.neo.pathing.session;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.search.PublishedPath2;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WalkTelemetry {
   @NotNull
   public static final WalkTelemetry.Companion rd = new WalkTelemetry.Companion();
   @Nullable
   public volatile PublishedPath2 qO;
   public double qP;
   public int lv;
   public int qR;
   public int qS;
   public int qU;
   public int gQ;
   public int qW;
   @NotNull
   public final ArrayDeque<Vec3d> re = new ArrayDeque();
   public int rf;
   public long rg;
   public int rh;
   public long ri = System.currentTimeMillis();
   @Nullable
   public volatile Telemetry rj;
   @NotNull
   public final Object rk = new Object();
   public volatile int rl;
   public static final int rm = 4096;

   @Nullable
   public final PublishedPath2 get() {
      return this.qO;
   }

   public final void apply(@Nullable PublishedPath2 arg) {
      this.qO = arg;
      this.rj = null;
   }

   public final double getDouble() {
      return this.qP;
   }

   public final int getIntAlt() {
      return this.lv;
   }

   public final int getIntExtra() {
      return this.qR;
   }

   public final int getIntSub() {
      return this.qS;
   }

   public final int getIntNext() {
      return this.qU;
   }

   public final int getIntCore() {
      return this.gQ;
   }

   public final int getIntMain() {
      return this.qW;
   }

   // $VF: Extended synchronized range to monitorexit
   public final void apply(Function0<Unit> function0) {
      boolean flag = false;
      synchronized (this.rk) {
         boolean flag2 = false;
         function0.invoke();
         this.rj = null;
         Unit unit = Unit.INSTANCE;
         InlineMarker.finallyStart(1);
         InlineMarker.finallyEnd(1);
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void apply(@NotNull Vec3d vec3d, double d) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      WalkTelemetry walkTelemetry = this;
      boolean flag = false;
      synchronized (walkTelemetry.rk) {
         boolean flag2 = false;
         boolean flag3 = false;
         if (this.re.size() == 4096) {
            this.re.removeFirst();
         }

         this.re.addLast(vec3d);
         this.qP = Math.max(this.qP, d);
         walkTelemetry.rj = null;
         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void apply(int i) {
      WalkTelemetry walkTelemetry = this;
      boolean flag = false;
      synchronized (walkTelemetry.rk) {
         boolean flag2 = false;
         boolean flag3 = false;
         long longVal = System.currentTimeMillis();
         this.rf = this.rf + RangesKt.coerceAtLeast(i - this.rh, 0);
         this.rg = this.rg + RangesKt.coerceAtLeast(longVal - this.ri, 0L);
         this.rh = i;
         this.ri = longVal;
         int num = this.lv++;
         walkTelemetry.rj = null;
         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void update() {
      WalkTelemetry walkTelemetry = this;
      boolean flag = false;
      synchronized (walkTelemetry.rk) {
         boolean flag2 = false;
         boolean flag3 = false;
         int num = this.qU++;
         walkTelemetry.rj = null;
         Unit unit = Unit.INSTANCE;
      }
   }

   public final int getInt() {
      return this.rl;
   }

   // $VF: Extended synchronized range to monitorexit
   public final void updateNext() {
      WalkTelemetry walkTelemetry = this;
      boolean flag = false;
      synchronized (walkTelemetry.rk) {
         boolean flag2 = false;
         boolean flag3 = false;
         int num = this.rl++;
         walkTelemetry.rj = null;
         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void updateExtra() {
      WalkTelemetry walkTelemetry = this;
      boolean flag = false;
      synchronized (walkTelemetry.rk) {
         boolean flag2 = false;
         boolean flag3 = false;
         int num = this.gQ++;
         walkTelemetry.rj = null;
         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void updateSub() {
      WalkTelemetry walkTelemetry = this;
      boolean flag = false;
      synchronized (walkTelemetry.rk) {
         boolean flag2 = false;
         boolean flag3 = false;
         int num = this.qR++;
         walkTelemetry.rj = null;
         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void updateAlt() {
      WalkTelemetry walkTelemetry = this;
      boolean flag = false;
      synchronized (walkTelemetry.rk) {
         boolean flag2 = false;
         boolean flag3 = false;
         int num = this.qW++;
         walkTelemetry.rj = null;
         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void updateMain() {
      WalkTelemetry walkTelemetry = this;
      boolean flag = false;
      synchronized (walkTelemetry.rk) {
         boolean flag2 = false;
         boolean flag3 = false;
         int num = this.qS++;
         walkTelemetry.rj = null;
         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @NotNull
   public final Telemetry getAlt() {
      if (this.rj != null) {
         Telemetry telemetry = this.rj;
         boolean flag = false;
         return telemetry;
      }

      synchronized (this.rk) {
         boolean flag2 = false;
         Telemetry telemetry2 = this.rj;
         if (this.rj == null) {
            Telemetry telemetry3 = new Telemetry(
               this.qO,
               this.qP,
               this.lv,
               this.qR,
               this.qS,
               new ArrayList((Collection)this.re),
               this.qU,
               this.gQ,
               this.qW,
               0,
               0,
               0,
               this.getText(),
               null,
               11776,
               null
            );
            Telemetry telemetry4 = telemetry3;
            boolean flag3 = false;
            this.rj = telemetry4;
            telemetry2 = telemetry3;
         }

         return telemetry2;
      }
   }

   @NotNull
   public final String getText() {
      synchronized (this.rk) {
         boolean flag = false;
         if (this.lv == 0) {
            return "no adoptions";
         }

         long longVal = RangesKt.coerceAtLeast(this.rg, 1L);
         String str = "%d adoption(s) added %d frames over %d ms (%.1f frames/s produced vs %d consumed)";
         Object[] objArr = new Object[]{this.lv, this.rf, longVal, this.rf * 1000.0 / longVal, 20};
         objArr = objArr;
         String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
         Intrinsics.checkNotNullExpressionValue(str2, "");
         return str2;
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
