package kuro.neo.pathing.actions;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Via;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TemplateSpec {
   public final int count;
   public final int countAlt;
   public final int countNext;
   @NotNull
   public final String text;
   public final double value;
   @NotNull
   public final List<CellCondition> list;
   @Nullable
   public final MotionTemplate.ArcSpec ref;
   @Nullable
   public final Double doubleVal;
   @Nullable
   public final Via refAlt;
   @Nullable
   public final CellPredicate refNext;
   public final double valueAlt;

   public TemplateSpec(
      int i,
      int j,
      int k,
      String string,
      double d,
      List<CellCondition> list,
      MotionTemplate.ArcSpec arg,
      Double double_,
      Via arg2,
      CellPredicate arg3,
      double e
   ) {
      super();
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
      this.text = string;
      this.value = d;
      this.list = list;
      this.ref = arg;
      this.doubleVal = double_;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.valueAlt = e;
   }

   public TemplateSpec(
      int i,
      int j,
      int k,
      String string,
      double d,
      List list,
      MotionTemplate.ArcSpec arg,
      Double double_,
      Via arg2,
      CellPredicate arg3,
      double e,
      int l,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(i, j, k, string, d, list, ((l & 64) != 0 ? null : arg), ((l & 128) != 0 ? null : double_), ((l & 256) != 0 ? null : arg2), ((l & 512) != 0 ? CellPredicate.REF.get_13() : arg3), ((l & 1024) != 0 ? Double.POSITIVE_INFINITY : e), null);
   }

   public final int getIntAlt() {
      return this.count;
   }

   public final int getIntExtra() {
      return this.countAlt;
   }

   public final int getInt() {
      return this.countNext;
   }

   @NotNull
   public final String getText() {
      return this.text;
   }

   public final double getDoubleMain() {
      return this.value;
   }

   @NotNull
   public final List<CellCondition> getListAlt() {
      return this.list;
   }

   @Nullable
   public final MotionTemplate.ArcSpec get() {
      return this.ref;
   }

   @Nullable
   public final Double getDouble() {
      return this.doubleVal;
   }

   @Nullable
   public final Via getMain() {
      return this.refAlt;
   }

   @Nullable
   public final CellPredicate getExtra() {
      return this.refNext;
   }

   public final double getDoubleNext() {
      return this.valueAlt;
   }

   @NotNull
   public final MotionTemplate compute(int i) {
      int num = i;
      int num2 = this.count;
      int num3 = this.countAlt;
      int num4 = this.countNext;
      String str = this.text;
      double dVal = this.value;
      CellCondition cellCondition;
      if (this.refNext != null) {
         CellPredicate cellPredicate = this.refNext;
         double dVal2 = this.value;
         String str2 = this.text;
         int num5 = this.countNext;
         int num6 = this.countAlt;
         int num7 = this.count;
         int num8 = i;
         boolean flag = false;
         CellCondition cellCondition2 = new CellCondition(0, 0, 0, cellPredicate);
         num = num8;
         num2 = num7;
         num3 = num6;
         num4 = num5;
         str = str2;
         dVal = dVal2;
         cellCondition = cellCondition2;
      } else {
         cellCondition = null;
      }

      List list2 = CollectionsKt.plus(CollectionsKt.listOfNotNull(cellCondition), this.list);
      Object obj = null;
      double dVal3 = this.valueAlt;
      Via via = this.refAlt;
      Double dObj = this.doubleVal;
      MotionTemplate.ArcSpec arcSpec = this.ref;
      List list3 = list2;
      double dVal4 = dVal;
      String str3 = str;
      int num9 = num4;
      int num10 = num3;
      int num11 = num2;
      int num12 = num;
      return new MotionTemplate(num12, num11, num10, num9, str3, dVal4, list3, arcSpec, dObj, via, dVal3, (DefaultConstructorMarker)obj);
   }

   public final int getIntMain() {
      return this.count;
   }

   public final int getIntSub() {
      return this.countAlt;
   }

   public final int getIntNext() {
      return this.countNext;
   }

   @NotNull
   public final String getTextAlt() {
      return this.text;
   }

   public final double getDoubleSub() {
      return this.value;
   }

   @NotNull
   public final List<CellCondition> getList() {
      return this.list;
   }

   @Nullable
   public final MotionTemplate.ArcSpec getAlt() {
      return this.ref;
   }

   @Nullable
   public final Double getDoubleAlt() {
      return this.doubleVal;
   }

   @Nullable
   public final Via getNext() {
      return this.refAlt;
   }

   @Nullable
   public final CellPredicate getSub() {
      return this.refNext;
   }

   public final double getDoubleExtra() {
      return this.valueAlt;
   }

   @NotNull
   public final TemplateSpec compute(
      int i,
      int j,
      int k,
      @NotNull String string,
      double d,
      @NotNull List<CellCondition> list,
      @Nullable MotionTemplate.ArcSpec arg,
      @Nullable Double double_,
      @Nullable Via arg2,
      @Nullable CellPredicate arg3,
      double e
   ) {
      Intrinsics.checkNotNullParameter(string, "");
      Intrinsics.checkNotNullParameter(list, "");
      return new TemplateSpec(i, j, k, string, d, list, arg, double_, arg2, arg3, e, null);
   }

   public static TemplateSpec compute(
      TemplateSpec arg,
      int i,
      int j,
      int k,
      String string,
      double d,
      List list,
      MotionTemplate.ArcSpec arg2,
      Double double_,
      Via arg3,
      CellPredicate arg4,
      double e,
      int l,
      Object object
   ) {
      if ((l & 1) != 0) {
         i = arg.count;
      }

      if ((l & 2) != 0) {
         j = arg.countAlt;
      }

      if ((l & 4) != 0) {
         k = arg.countNext;
      }

      if ((l & 8) != 0) {
         string = arg.text;
      }

      if ((l & 16) != 0) {
         d = arg.value;
      }

      if ((l & 32) != 0) {
         list = arg.list;
      }

      if ((l & 64) != 0) {
         arg2 = arg.ref;
      }

      if ((l & 128) != 0) {
         double_ = arg.doubleVal;
      }

      if ((l & 256) != 0) {
         arg3 = arg.refAlt;
      }

      if ((l & 512) != 0) {
         arg4 = arg.refNext;
      }

      if ((l & 1024) != 0) {
         e = arg.valueAlt;
      }

      return arg.compute(i, j, k, string, d, list, arg2, double_, arg3, arg4, e);
   }

   @NotNull
   @Override
   public String toString() {
      return "TemplateSpec(dx="
         + this.count
         + ", dy="
         + this.countAlt
         + ", dz="
         + this.countNext
         + ", movement="
         + MovementId.formatTextAlt(this.text)
         + ", cost="
         + this.value
         + ", conditions="
         + this.list
         + ", arc="
         + this.ref
         + ", strideCost="
         + this.doubleVal
         + ", via="
         + this.refAlt
         + ", departure="
         + this.refNext
         + ", maxRise="
         + this.valueAlt
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.count);
      num = num * 31 + Integer.hashCode(this.countAlt);
      num = num * 31 + Integer.hashCode(this.countNext);
      num = num * 31 + MovementId.computeInt(this.text);
      num = num * 31 + Double.hashCode(this.value);
      num = num * 31 + this.list.hashCode();
      num = num * 31 + (this.ref == null ? 0 : this.ref.hashCode());
      num = num * 31 + (this.doubleVal == null ? 0 : this.doubleVal.hashCode());
      num = num * 31 + (this.refAlt == null ? 0 : this.refAlt.hashCode());
      num = num * 31 + (this.refNext == null ? 0 : this.refNext.hashCode());
      return num * 31 + Double.hashCode(this.valueAlt);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof TemplateSpec templateSpec)) {
         return false;
      } else if (this.count != templateSpec.count) {
         return false;
      } else if (this.countAlt != templateSpec.countAlt) {
         return false;
      } else if (this.countNext != templateSpec.countNext) {
         return false;
      } else if (!MovementId.matches(this.text, templateSpec.text)) {
         return false;
      } else if (Double.compare(this.value, templateSpec.value) != 0) {
         return false;
      } else if (!Intrinsics.areEqual(this.list, templateSpec.list)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, templateSpec.ref)) {
         return false;
      } else if (!Intrinsics.areEqual(this.doubleVal, templateSpec.doubleVal)) {
         return false;
      } else if (!Intrinsics.areEqual(this.refAlt, templateSpec.refAlt)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.refNext, templateSpec.refNext) ? false : Double.compare(this.valueAlt, templateSpec.valueAlt) == 0;
      }
   }

   public TemplateSpec(
      int i,
      int j,
      int k,
      String string,
      double d,
      List list,
      MotionTemplate.ArcSpec arg,
      Double double_,
      Via arg2,
      CellPredicate arg3,
      double e,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(i, j, k, string, d, list, arg, double_, arg2, arg3, e);
   }
}
