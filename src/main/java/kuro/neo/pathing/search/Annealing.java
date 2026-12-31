package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.coarse.ValueField;
import kuro.neo.pathing.core.Stance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Annealing {
   @NotNull
   public static final Annealing.Companion REF = new Annealing.Companion();
   @NotNull
   public final ValueField ref;
   @NotNull
   public final Frontier refAlt;
   @NotNull
   public final ActionSet refNext;
   @NotNull
   public final ExpansionBudget refMain;
   public final double value;
   public double valueAlt;
   public int count;
   @NotNull
   public final ArrayList<ValueAnchor3> list;
   public boolean flag;
   @NotNull
   public final ArrayList<ValueAnchor3> listAlt;
   public double valueNext;
   public double valueMain;
   public int countAlt;
   @Nullable
   public ValueAnchor3 refSub;
   @Deprecated
   public static final double VALUE = 0.3;
   @Deprecated
   public static final double VALUEAlt = 1.6;
   @Deprecated
   public static final int COUNT = 120;
   @Deprecated
   public static final double VALUENext = 2.0;

   public Annealing(@NotNull ValueField arg, @NotNull Frontier arg2, @NotNull ActionSet arg3, @NotNull ExpansionBudget arg4, double d) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.refMain = arg4;
      this.value = d;
      this.valueAlt = 0.3;
      this.list = new ArrayList<>();
      this.listAlt = new ArrayList<>();
      this.valueNext = Double.POSITIVE_INFINITY;
      this.valueMain = Double.POSITIVE_INFINITY;
   }

   public final double getDouble() {
      return this.valueAlt;
   }

   public final boolean checkNext() {
      return this.valueAlt >= this.value;
   }

   public final int getInt() {
      return this.count;
   }

   @NotNull
   public final List<ValueAnchor3> getList() {
      return this.list;
   }

   public final boolean checkExtra() {
      return !this.list.isEmpty() && !this.checkNext();
   }

   @Nullable
   public final TrajectoryDecision compute(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.refNext.compute(arg, this.valueAlt, this.flag, this.count);
   }

   @Nullable
   public final Double computeDouble(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.refNext.computeDouble(arg, this.valueAlt, this.flag, this.count);
   }

   public final void apply(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      double dVal = this.ref.computeDouble(arg);
      if (dVal < this.valueMain) {
         this.valueMain = dVal;
      }

      if (this.valueMain <= this.valueNext - 2.0) {
         this.valueNext = this.valueMain;
         if (this.checkSub()) {
            int num = this.count++;
         }
      }
   }

   public final void apply(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!this.checkNext()) {
         this.list.add(arg);
      } else if (!this.flag) {
         this.listAlt.add(arg);
      }
   }

   public final void update() {
      this.list.clear();
      this.listAlt.clear();
   }

   public final boolean checkCore() {
      if (this.flag) {
         return false;
      }

      this.flag = true;
      int num = this.count++;
      Iterator<ValueAnchor3> iter = this.listAlt.iterator();
      Intrinsics.checkNotNullExpressionValue(iter, "");
      Iterator iter2 = iter;

      while (iter2.hasNext()) {
         ValueAnchor3 valueAnchor3 = (ValueAnchor3)iter2.next();
         Intrinsics.checkNotNullExpressionValue(valueAnchor3, "");
         if (this.refAlt.matches(valueAnchor3)) {
            Double dObj = this.computeDouble(valueAnchor3);
            if (dObj != null) {
               valueAnchor3.applyNext(dObj);
               this.refAlt.applyNext(valueAnchor3);
            }
         }
      }

      this.listAlt.clear();
      return true;
   }

   public final void updateAlt() {
      this.list.removeIf(item -> !matches(this, item));
      if (!this.refAlt.checkNext() && this.refMain.getIntAlt() - this.countAlt >= 120) {
         this.check();
      }
   }

   public final boolean checkAlt() {
      if (this.list.isEmpty()) {
         return false;
      }

      this.list.removeIf(item -> !matchesAlt(this, item));
      return this.check();
   }

   public final boolean check() {
      this.countAlt = this.refMain.getIntAlt();
      if (!this.checkMain()) {
         return false;
      }

      int num = this.count++;
      Iterable items = this.list;
      boolean flag2 = false;

      for (Object obj : items) {
         ValueAnchor3 valueAnchor3 = (ValueAnchor3)obj;
         boolean flag3 = false;
         Double dObj = this.computeDouble(valueAnchor3);
         if (dObj != null) {
            double dVal = dObj.doubleValue();
            boolean flag4 = false;
            valueAnchor3.applyNext(dVal);
         }

         this.refAlt.applyNext(valueAnchor3);
      }

      this.list.clear();
      return true;
   }

   public final void updateNext() {
      ValueAnchor3 valueAnchor3 = this.refAlt.getAlt();
      if (valueAnchor3 != null) {
         ValueAnchor3 valueAnchor32 = valueAnchor3;
         if (valueAnchor32 != this.refSub) {
            this.refSub = valueAnchor32;
            this.countAlt = this.refMain.getIntAlt();
            if (this.checkSub()) {
               int num = this.count++;
            }

            this.applyNext(valueAnchor32.getMain());
         }
      }
   }

   public final void applyAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.checkSub();
      int num = this.count++;
      this.applyNext(arg);
   }

   public final boolean checkMain() {
      if (this.checkNext()) {
         return false;
      }

      this.valueAlt = RangesKt.coerceAtMost(this.valueAlt * 1.6, this.value);
      return true;
   }

   public final boolean checkSub() {
      if (this.valueAlt <= 0.3) {
         return false;
      }

      this.valueAlt = RangesKt.coerceAtLeast(this.valueAlt / 1.6, 0.3);
      return true;
   }

   public final void applyNext(Stance arg) {
      this.valueNext = Double.POSITIVE_INFINITY;
      this.valueMain = Double.POSITIVE_INFINITY;
      this.apply(arg);
   }

   public static final boolean matches(Annealing arg, ValueAnchor3 arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.refAlt.matches(arg2);
   }

   public static final boolean matchesAlt(Annealing arg, ValueAnchor3 arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.refAlt.matches(arg2);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
