package kuro.neo.pathing.launch;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.Via;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BounceSolution {
   public final boolean flag;
   public final boolean flagAlt;
   public final boolean flagNext;
   public final int count;
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   @NotNull
   public final ArcSample ref;
   public final double valueMain;
   public final boolean flagMain;
   @Nullable
   public final Via refAlt;

   public BounceSolution(
      boolean bl, boolean bl2, boolean bl3, int i, double d, double e, double f, @NotNull ArcSample arg, double g, boolean bl4, @Nullable Via arg2
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.flag = bl;
      this.flagAlt = bl2;
      this.flagNext = bl3;
      this.count = i;
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.ref = arg;
      this.valueMain = g;
      this.flagMain = bl4;
      this.refAlt = arg2;
   }

   public BounceSolution(
      boolean bl,
      boolean bl2,
      boolean bl3,
      int i,
      double d,
      double e,
      double f,
      ArcSample arg,
      double g,
      boolean bl4,
      Via arg2,
      int j,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(bl, bl2, bl3, i, d, e, f, arg, g, ((j & 512) != 0 ? false : bl4), ((j & 1024) != 0 ? null : arg2));
   }

   public final boolean checkAux() {
      return this.flag;
   }

   public final boolean checkCore() {
      return this.flagAlt;
   }

   public final boolean checkAlt() {
      return this.flagNext;
   }

   public final int getIntAlt() {
      return this.count;
   }

   public final double getDoubleExtra() {
      return this.value;
   }

   public final double getDoubleCore() {
      return this.valueAlt;
   }

   public final double getDouble() {
      return this.valueNext;
   }

   @NotNull
   public final ArcSample getMain() {
      return this.ref;
   }

   public final double getDoubleMain() {
      return this.valueMain;
   }

   public final boolean check() {
      return this.flagMain;
   }

   @Nullable
   public final Via getNext() {
      return this.refAlt;
   }

   public final int getInt() {
      return this.ref.getInt();
   }

   public final double getDoubleSub() {
      return this.ref.getNext()[ArcSample2.computeIntAlt(this.ref)];
   }

   @NotNull
   public final List<Double> getList() {
      Iterable items = ArcSample2.computeListAlt(this.ref);
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         int num = ((Number)obj).intValue();
         ArrayList list2 = list;
         boolean flag4 = false;
         list2.add(this.ref.getNext()[num]);
      }

      return list;
   }

   public final boolean checkSub() {
      return this.flag;
   }

   public final boolean checkExtra() {
      return this.flagAlt;
   }

   public final boolean checkNext() {
      return this.flagNext;
   }

   public final int getIntNext() {
      return this.count;
   }

   public final double getDoubleAux() {
      return this.value;
   }

   public final double getDoubleEx() {
      return this.valueAlt;
   }

   public final double getDoubleAlt() {
      return this.valueNext;
   }

   @NotNull
   public final ArcSample get() {
      return this.ref;
   }

   public final double getDoubleNext() {
      return this.valueMain;
   }

   public final boolean checkMain() {
      return this.flagMain;
   }

   @Nullable
   public final Via getAlt() {
      return this.refAlt;
   }

   @NotNull
   public final BounceSolution compute(
      boolean bl, boolean bl2, boolean bl3, int i, double d, double e, double f, @NotNull ArcSample arg, double g, boolean bl4, @Nullable Via arg2
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      return new BounceSolution(bl, bl2, bl3, i, d, e, f, arg, g, bl4, arg2);
   }

   public static BounceSolution compute(
      BounceSolution arg,
      boolean bl,
      boolean bl2,
      boolean bl3,
      int i,
      double d,
      double e,
      double f,
      ArcSample arg2,
      double g,
      boolean bl4,
      Via arg3,
      int j,
      Object object
   ) {
      if ((j & 1) != 0) {
         bl = arg.flag;
      }

      if ((j & 2) != 0) {
         bl2 = arg.flagAlt;
      }

      if ((j & 4) != 0) {
         bl3 = arg.flagNext;
      }

      if ((j & 8) != 0) {
         i = arg.count;
      }

      if ((j & 16) != 0) {
         d = arg.value;
      }

      if ((j & 32) != 0) {
         e = arg.valueAlt;
      }

      if ((j & 64) != 0) {
         f = arg.valueNext;
      }

      if ((j & 128) != 0) {
         arg2 = arg.ref;
      }

      if ((j & 256) != 0) {
         g = arg.valueMain;
      }

      if ((j & 512) != 0) {
         bl4 = arg.flagMain;
      }

      if ((j & 1024) != 0) {
         arg3 = arg.refAlt;
      }

      return arg.compute(bl, bl2, bl3, i, d, e, f, arg2, g, bl4, arg3);
   }

   @NotNull
   @Override
   public String toString() {
      return "BounceSolution(sprint="
         + this.flag
         + ", holdForward="
         + this.flagAlt
         + ", jump="
         + this.flagNext
         + ", holdTicks="
         + this.count
         + ", speed="
         + this.value
         + ", speedSlack="
         + this.valueAlt
         + ", launchOffset="
         + this.valueNext
         + ", arc="
         + this.ref
         + ", contactDepth="
         + this.valueMain
         + ", pressesWall="
         + this.flagMain
         + ", via="
         + this.refAlt
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Boolean.hashCode(this.flag);
      num = num * 31 + Boolean.hashCode(this.flagAlt);
      num = num * 31 + Boolean.hashCode(this.flagNext);
      num = num * 31 + Integer.hashCode(this.count);
      num = num * 31 + Double.hashCode(this.value);
      num = num * 31 + Double.hashCode(this.valueAlt);
      num = num * 31 + Double.hashCode(this.valueNext);
      num = num * 31 + this.ref.hashCode();
      num = num * 31 + Double.hashCode(this.valueMain);
      num = num * 31 + Boolean.hashCode(this.flagMain);
      return num * 31 + (this.refAlt == null ? 0 : this.refAlt.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof BounceSolution bounceSolution)) {
         return false;
      } else if (this.flag != bounceSolution.flag) {
         return false;
      } else if (this.flagAlt != bounceSolution.flagAlt) {
         return false;
      } else if (this.flagNext != bounceSolution.flagNext) {
         return false;
      } else if (this.count != bounceSolution.count) {
         return false;
      } else if (Double.compare(this.value, bounceSolution.value) != 0) {
         return false;
      } else if (Double.compare(this.valueAlt, bounceSolution.valueAlt) != 0) {
         return false;
      } else if (Double.compare(this.valueNext, bounceSolution.valueNext) != 0) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, bounceSolution.ref)) {
         return false;
      } else if (Double.compare(this.valueMain, bounceSolution.valueMain) != 0) {
         return false;
      } else {
         return this.flagMain != bounceSolution.flagMain ? false : Intrinsics.areEqual(this.refAlt, bounceSolution.refAlt);
      }
   }
}
