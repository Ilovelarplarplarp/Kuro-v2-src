package kuro.neo.pathing.actions;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.lambda.interaction.managers.rotating.MouseHand;
import kuro.neo.lambda.interaction.managers.rotating.MouseLook;
import kuro.neo.pathing.physics.FallLimits;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.Turning;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MotionConstraints {
   @NotNull
   public static final MotionConstraints.Companion REF = new MotionConstraints.Companion();
   public final int count;
   public final double value;
   public final double valueAlt;
   public final int countAlt;
   @NotNull
   public final List<Double> list;
   @NotNull
   public final List<Boolean> listAlt;
   public final boolean flag;
   public final double valueNext;
   @NotNull
   public final FallLimits ref;
   public final double valueMain;
   public final boolean flagAlt;
   public final int countNext;
   @Nullable
   public final MouseLook refAlt;
   @Nullable
   public final MouseHand.Limits refNext;
   public final boolean flagNext;
   public final boolean flagMain;
   @NotNull
   public final Turning refMain;
   public final double valueSub;
   public static final double VALUE = 0.012;
   public static final double VALUEAlt = 1.6;
   public static final int COUNT = 160;

   public MotionConstraints(
      int i,
      double d,
      double e,
      int j,
      @NotNull List<Double> list,
      @NotNull List<Boolean> list2,
      boolean bl,
      double f,
      @NotNull FallLimits arg,
      double g,
      boolean bl2,
      int k,
      @Nullable MouseLook arg2,
      @Nullable MouseHand.Limits arg3,
      boolean bl3,
      boolean bl4
   ) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      Intrinsics.checkNotNullParameter(arg, "");
      this.count = i;
      this.value = d;
      this.valueAlt = e;
      this.countAlt = j;
      this.list = list;
      this.listAlt = list2;
      this.flag = bl;
      this.valueNext = f;
      this.ref = arg;
      this.valueMain = g;
      this.flagAlt = bl2;
      this.countNext = k;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.flagNext = bl3;
      this.flagMain = bl4;
      this.refMain = new Turning(this.value, this.refAlt, this.refNext);
      if (this.count <= 0) {
         String str = "Failed requirement.";
         throw new IllegalArgumentException(str.toString());
      }

      if (!(this.value > 0.0) || !(Math.abs(this.value) <= Double.MAX_VALUE)) {
         String str2 = "Failed requirement.";
         throw new IllegalArgumentException(str2.toString());
      }

      if (!(this.valueAlt > 0.0) || !(Math.abs(this.valueAlt) <= Double.MAX_VALUE)) {
         String str3 = "Failed requirement.";
         throw new IllegalArgumentException(str3.toString());
      }

      if (this.countAlt <= 0) {
         String str4 = "Failed requirement.";
         throw new IllegalArgumentException(str4.toString());
      }

      boolean flag2;
      label124: {
         if (!this.list.isEmpty()) {
            List<Double> list3 = this.list;
            boolean flag3 = false;
            if (list3 instanceof Collection && ((Collection)list3).isEmpty()) {
               flag2 = true;
            } else {
               Iterator iter = list3.iterator();

               while (true) {
                  if (!iter.hasNext()) {
                     flag2 = true;
                     break;
                  }

                  Object obj = iter.next();
                  double dVal = ((Number)obj).doubleValue();
                  boolean flag4 = false;
                  if (!(dVal > 0.0) || !(Math.abs(dVal) <= Double.MAX_VALUE)) {
                     flag2 = false;
                     break;
                  }
               }
            }

            if (flag2) {
               flag2 = true;
               break label124;
            }
         }

         flag2 = false;
      }

      if (!flag2) {
         String str5 = "Failed requirement.";
         throw new IllegalArgumentException(str5.toString());
      }

      if (this.listAlt.isEmpty()) {
         String str6 = "Failed requirement.";
         throw new IllegalArgumentException(str6.toString());
      }

      if (!(this.valueNext > 0.0) || !(Math.abs(this.valueNext) <= Double.MAX_VALUE)) {
         String str7 = "Failed requirement.";
         throw new IllegalArgumentException(str7.toString());
      }

      if (this.countNext < 0) {
         String str8 = "Failed requirement.";
         throw new IllegalArgumentException(str8.toString());
      }

      this.valueSub = this.ref.getDoubleMain();
   }

   public MotionConstraints(
      int i,
      double d,
      double e,
      int j,
      List list,
      List list2,
      boolean bl,
      double f,
      FallLimits arg,
      double g,
      boolean bl2,
      int k,
      MouseLook arg2,
      MouseHand.Limits arg3,
      boolean bl3,
      boolean bl4,
      int l,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         ((l & 1) != 0 ? 160 : i),
         ((l & 2) != 0 ? 30.0 : d),
         ((l & 4) != 0 ? 0.2 : e),
         ((l & 8) != 0 ? 3 : j),
         ((l & 16) != 0 ? CollectionsKt.listOf(new Double[]{0.25, 0.35, 0.45, 0.55, 0.7, 0.9, 1.15}) : list),
         ((l & 32) != 0 ? CollectionsKt.listOf(new Boolean[]{true, false}) : list2),
         ((l & 64) != 0 ? false : bl),
         ((l & 128) != 0 ? 1.6 : f),
         ((l & 256) != 0 ? new FallLimits(0, 0.0, 0.0, 7, null) : arg),
         ((l & 512) != 0 ? 0.0 : g),
         ((l & 1024) != 0 ? false : bl2),
         ((l & 2048) != 0 ? 60 : k),
         ((l & 4096) != 0 ? null : arg2),
         ((l & 8192) != 0 ? null : arg3),
         ((l & 16384) != 0 ? false : bl3),
         ((l & 32768) != 0 ? false : bl4)
      );
   }

   public final int getIntNext() {
      return this.count;
   }

   public final double getDoubleExtra() {
      return this.value;
   }

   public final double getDoubleCore() {
      return this.valueAlt;
   }

   public final int getIntSub() {
      return this.countAlt;
   }

   @NotNull
   public final List<Double> getListAlt() {
      return this.list;
   }

   @NotNull
   public final List<Boolean> getList() {
      return this.listAlt;
   }

   public final boolean checkAlt() {
      return this.flag;
   }

   public final double getDoubleAux() {
      return this.valueNext;
   }

   @NotNull
   public final FallLimits getAlt() {
      return this.ref;
   }

   public final double getDoubleNext() {
      return this.valueMain;
   }

   public final boolean checkExtra() {
      return this.flagAlt;
   }

   public final int getIntAlt() {
      return this.countNext;
   }

   @Nullable
   public final MouseLook getMain() {
      return this.refAlt;
   }

   @Nullable
   public final MouseHand.Limits getNext() {
      return this.refNext;
   }

   public final boolean checkMain() {
      return this.flagNext;
   }

   public final boolean checkCore() {
      return this.flagMain;
   }

   @NotNull
   public final Turning get() {
      return this.refMain;
   }

   public final double getDouble() {
      return this.valueSub;
   }

   public final double computeDouble(@NotNull FallRule arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref.computeDouble(arg);
   }

   public final int getIntMain() {
      return this.count;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final double getDoubleMain() {
      return this.valueAlt;
   }

   public final int getIntExtra() {
      return this.countAlt;
   }

   @NotNull
   public final List<Double> getListNext() {
      return this.list;
   }

   @NotNull
   public final List<Boolean> getListMain() {
      return this.listAlt;
   }

   public final boolean check() {
      return this.flag;
   }

   public final double getDoubleSub() {
      return this.valueNext;
   }

   @NotNull
   public final FallLimits getCore() {
      return this.ref;
   }

   public final double getDoubleEx() {
      return this.valueMain;
   }

   public final boolean checkAux() {
      return this.flagAlt;
   }

   public final int getInt() {
      return this.countNext;
   }

   @Nullable
   public final MouseLook getSub() {
      return this.refAlt;
   }

   @Nullable
   public final MouseHand.Limits getExtra() {
      return this.refNext;
   }

   public final boolean checkSub() {
      return this.flagNext;
   }

   public final boolean checkNext() {
      return this.flagMain;
   }

   @NotNull
   public final MotionConstraints compute(
      int i,
      double d,
      double e,
      int j,
      @NotNull List<Double> list,
      @NotNull List<Boolean> list2,
      boolean bl,
      double f,
      @NotNull FallLimits arg,
      double g,
      boolean bl2,
      int k,
      @Nullable MouseLook arg2,
      @Nullable MouseHand.Limits arg3,
      boolean bl3,
      boolean bl4
   ) {
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      Intrinsics.checkNotNullParameter(arg, "");
      return new MotionConstraints(i, d, e, j, list, list2, bl, f, arg, g, bl2, k, arg2, arg3, bl3, bl4);
   }

   public static MotionConstraints compute(
      MotionConstraints arg,
      int i,
      double d,
      double e,
      int j,
      List list,
      List list2,
      boolean bl,
      double f,
      FallLimits arg2,
      double g,
      boolean bl2,
      int k,
      MouseLook arg3,
      MouseHand.Limits arg4,
      boolean bl3,
      boolean bl4,
      int l,
      Object object
   ) {
      if ((l & 1) != 0) {
         i = arg.count;
      }

      if ((l & 2) != 0) {
         d = arg.value;
      }

      if ((l & 4) != 0) {
         e = arg.valueAlt;
      }

      if ((l & 8) != 0) {
         j = arg.countAlt;
      }

      if ((l & 16) != 0) {
         list = arg.list;
      }

      if ((l & 32) != 0) {
         list2 = arg.listAlt;
      }

      if ((l & 64) != 0) {
         bl = arg.flag;
      }

      if ((l & 128) != 0) {
         f = arg.valueNext;
      }

      if ((l & 256) != 0) {
         arg2 = arg.ref;
      }

      if ((l & 512) != 0) {
         g = arg.valueMain;
      }

      if ((l & 1024) != 0) {
         bl2 = arg.flagAlt;
      }

      if ((l & 2048) != 0) {
         k = arg.countNext;
      }

      if ((l & 4096) != 0) {
         arg3 = arg.refAlt;
      }

      if ((l & 8192) != 0) {
         arg4 = arg.refNext;
      }

      if ((l & 16384) != 0) {
         bl3 = arg.flagNext;
      }

      if ((l & 32768) != 0) {
         bl4 = arg.flagMain;
      }

      return arg.compute(i, d, e, j, list, list2, bl, f, arg2, g, bl2, k, arg3, arg4, bl3, bl4);
   }

   @NotNull
   @Override
   public String toString() {
      return "MotionConstraints(maxFrames="
         + this.count
         + ", maxYawDegreesPerFrame="
         + this.value
         + ", goalRadius="
         + this.valueAlt
         + ", stableStopFrames="
         + this.countAlt
         + ", brakeDistances="
         + this.list
         + ", sprintModes="
         + this.listAlt
         + ", touchArrival="
         + this.flag
         + ", touchRestRadius="
         + this.valueNext
         + ", fallLimits="
         + this.ref
         + ", jumpPenaltyTicks="
         + this.valueMain
         + ", avoidLavaEdges="
         + this.flagAlt
         + ", airReserve="
         + this.countNext
         + ", look="
         + this.refAlt
         + ", hand="
         + this.refNext
         + ", openDoors="
         + this.flagNext
         + ", closeDoors="
         + this.flagMain
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Integer.hashCode(this.count);
      num = num * 31 + Double.hashCode(this.value);
      num = num * 31 + Double.hashCode(this.valueAlt);
      num = num * 31 + Integer.hashCode(this.countAlt);
      num = num * 31 + this.list.hashCode();
      num = num * 31 + this.listAlt.hashCode();
      num = num * 31 + Boolean.hashCode(this.flag);
      num = num * 31 + Double.hashCode(this.valueNext);
      num = num * 31 + this.ref.hashCode();
      num = num * 31 + Double.hashCode(this.valueMain);
      num = num * 31 + Boolean.hashCode(this.flagAlt);
      num = num * 31 + Integer.hashCode(this.countNext);
      num = num * 31 + (this.refAlt == null ? 0 : this.refAlt.hashCode());
      num = num * 31 + (this.refNext == null ? 0 : this.refNext.hashCode());
      num = num * 31 + Boolean.hashCode(this.flagNext);
      return num * 31 + Boolean.hashCode(this.flagMain);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof MotionConstraints motionConstraints)) {
         return false;
      } else if (this.count != motionConstraints.count) {
         return false;
      } else if (Double.compare(this.value, motionConstraints.value) != 0) {
         return false;
      } else if (Double.compare(this.valueAlt, motionConstraints.valueAlt) != 0) {
         return false;
      } else if (this.countAlt != motionConstraints.countAlt) {
         return false;
      } else if (!Intrinsics.areEqual(this.list, motionConstraints.list)) {
         return false;
      } else if (!Intrinsics.areEqual(this.listAlt, motionConstraints.listAlt)) {
         return false;
      } else if (this.flag != motionConstraints.flag) {
         return false;
      } else if (Double.compare(this.valueNext, motionConstraints.valueNext) != 0) {
         return false;
      } else if (!Intrinsics.areEqual(this.ref, motionConstraints.ref)) {
         return false;
      } else if (Double.compare(this.valueMain, motionConstraints.valueMain) != 0) {
         return false;
      } else if (this.flagAlt != motionConstraints.flagAlt) {
         return false;
      } else if (this.countNext != motionConstraints.countNext) {
         return false;
      } else if (!Intrinsics.areEqual(this.refAlt, motionConstraints.refAlt)) {
         return false;
      } else if (!Intrinsics.areEqual(this.refNext, motionConstraints.refNext)) {
         return false;
      } else {
         return this.flagNext != motionConstraints.flagNext ? false : this.flagMain == motionConstraints.flagMain;
      }
   }

   public MotionConstraints() {
      this(0, 0.0, 0.0, 0, null, null, false, 0.0, null, 0.0, false, 0, null, null, false, false, 65535, null);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
