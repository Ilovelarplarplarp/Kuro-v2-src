package kuro.neo.pathing.launch;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.DoubleRef;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kuro.core.CoreComponent6;
import kuro.neo.pathing.physics.PlayerPhysicsProfile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BallisticProfile {
   @NotNull
   public static final BallisticProfile.Companion REF = new BallisticProfile.Companion();
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final double valueSub;
   public final double valueExtra;
   @NotNull
   public final ConcurrentHashMap<BallisticProfile.ArcKey, Object> concurrentHashMap;
   public final double valueCore;
   public final double valueAux;
   public final double value_8;
   public static final int COUNT = 32768;
   @NotNull
   public static final Object OBJ = new Object();
   public static final int COUNTAlt = 64;
   public static final int COUNTNext = 24;
   public static final double VALUE = 0.2;
   public static final double VALUEAlt = 0.98F;
   public static final double VALUENext = 0.91F;
   public static final double VALUEMain = 0.98F;
   public static final double VALUESub = 0.01959999994337558;
   public static final double VALUEExtra = 0.02547999919623134;
   @NotNull
   public static final BallisticProfile REFAlt;

   public BallisticProfile(double d, double e, double f, double g, double h) {
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.valueMain = g;
      this.valueSub = h;
      this.valueExtra = (float)this.valueSub * 0.91F;
      this.concurrentHashMap = new ConcurrentHashMap<>();
      this.valueCore = this.computeDoubleSub(false);
      this.valueAux = this.computeDoubleSub(true);
      this.value_8 = SequencesKt.sumOfDouble(
         SequencesKt.takeWhile(SequencesKt.generateSequence(this.valueAlt, dVal -> computeDouble(this, dVal)), BallisticProfile::matches)
      );
   }

   public final double getDouble_12() {
      return this.value;
   }

   public final double getDoubleExt() {
      return this.valueAlt;
   }

   public final double getDoubleExtra() {
      return this.valueNext;
   }

   public final double getDoubleSub() {
      return this.valueMain;
   }

   public final double getDoubleEx() {
      return this.valueSub;
   }

   public final double getDouble_11() {
      return this.valueExtra;
   }

   public final double computeDoubleMain(boolean bl) {
      return bl ? this.valueAux : this.valueCore;
   }

   public final double getDouble_13() {
      return this.value_8;
   }

   public final double computeDoubleSub(boolean bl) {
      double dVal2 = this.computeDouble(bl);
      ArcSample arcSample = compute(this, bl ? LaunchMode.REFAlt : LaunchMode.REFNext, dVal2, 0.0, false, 0, 0, 0.0, 120, null);
      if (arcSample == null) {
         return dVal2;
      }

      ArcSample arcSample2 = arcSample;
      return Math.max(dVal2, arcSample2.getDoubleNext());
   }

   public final double computeDouble(double d) {
      return (d + this.value) * 0.98F;
   }

   public final double getDoubleNext() {
      return 1.0 / (1.0 - this.valueExtra);
   }

   public final double getDouble_10() {
      return (0.2 - this.value) * 0.98F;
   }

   public final double computeDoubleNext(boolean bl) {
      return this.computeDoubleAlt(bl) / (1.0 - this.valueExtra);
   }

   public final double computeDoubleAlt(boolean bl) {
      return bl ? this.valueMain : this.valueNext;
   }

   public final double computeDouble(boolean bl, float f) {
      float fVal = (float)this.valueSub;
      return this.computeDoubleAlt(bl) * (fVal * fVal * fVal) / (f * f * f);
   }

   public final double computeDouble(float f) {
      return f * 0.91F;
   }

   public final double computeDouble(boolean bl) {
      double dVal2 = this.computeDoubleAlt(bl);
      return this.valueExtra * dVal2 / (1.0 - this.valueExtra);
   }

   @NotNull
   public final ClosedFloatingPointRange<Double> computeClosedFloatingPointRange(double d, double e, double f, double g, int i, boolean bl) {
      double dVal2 = 0.0;
      dVal2 = 1.0;

      for (int num = 0; num < i; num++) {
         boolean flag2 = false;
         dVal2 *= this.valueExtra;
      }

      double dVal3 = d * dVal2 * f + e * dVal2 * g;
      double dVal4 = this.computeDoubleAlt(bl) * (i <= 0 ? 0.0 : this.valueExtra * (1.0 - dVal2) / (1.0 - this.valueExtra));
      return RangesKt.rangeTo(dVal3 - dVal4, dVal3 + dVal4);
   }

   public final double computeDouble(double d, int i, boolean bl) {
      double dVal2 = 0.0;
      dVal2 = d;

      for (int num = 0; num < i; num++) {
         boolean flag2 = false;
         dVal2 = (dVal2 + this.computeDoubleAlt(bl)) * this.valueExtra;
      }

      return dVal2;
   }

   @NotNull
   public final ClosedFloatingPointRange<Double> computeClosedFloatingPointRange(
      @NotNull ClosedFloatingPointRange<Double> closedFloatingPointRange, int i, boolean bl
   ) {
      Intrinsics.checkNotNullParameter(closedFloatingPointRange, "");
      if (i < 0) {
         boolean flag2 = false;
         String str = "a ground phase cannot be negative: " + i;
         throw new IllegalArgumentException(str.toString());
      }

      double dVal2 = 0.0;
      dVal2 = ((Number)closedFloatingPointRange.getEndInclusive()).doubleValue();

      for (int num = 0; num < i; num++) {
         boolean flag3 = false;
         dVal2 /= this.valueExtra;
      }

      double dVal3 = this.computeDouble(0.0, i, bl) >= ((Number)closedFloatingPointRange.getStart()).doubleValue()
         ? 0.0
         : ((Number)closedFloatingPointRange.getStart()).doubleValue();
      return RangesKt.rangeTo(dVal3, RangesKt.coerceAtMost(dVal2, this.computeDoubleMain(bl)));
   }

   @Nullable
   public final Double computeDouble(double d, boolean bl, int i) {
      double dVal2 = 0.0;
      double dVal3 = 0.0;

      for (int num = 0; num < i; num++) {
         boolean flag2 = false;
         double dVal4 = dVal2 + this.computeDoubleAlt(bl);
         dVal3 += dVal4;
         dVal2 = dVal4 * this.valueExtra;
         if (dVal2 >= d) {
            return dVal3;
         }
      }

      return null;
   }

   public static Double computeDouble(BallisticProfile arg, double d, boolean bl, int i, int j, Object object) {
      if ((j & 4) != 0) {
         i = 24;
      }

      return arg.computeDouble(d, bl, i);
   }

   public final int computeInt(double d, double e, boolean bl, int i) {
      if (e <= 0.0) {
         return 0;
      }

      double dVal2 = this.computeDoubleAlt(bl);
      double dVal3 = d;
      double dVal4 = 0.0;

      for (int num = 0; num < i; num++) {
         double dVal5 = dVal3 + dVal2;
         dVal4 += dVal5;
         dVal3 = dVal5 * this.valueExtra;
         if (dVal4 >= e) {
            return num + 1;
         }
      }

      return i;
   }

   @Nullable
   public final ArcSample compute(@NotNull LaunchMode arg, double d, double e, boolean bl, int i, int j, double f) {
      Intrinsics.checkNotNullParameter(arg, "");
      return compute(this, d, e, bl, arg.checkAlt(), arg.checkNext(), j, i, 0.0, 0.0, f, 0, 0.0, null, 7552, null);
   }

   public static ArcSample compute(BallisticProfile arg, LaunchMode arg2, double d, double e, boolean bl, int i, int j, double f, int k, Object object) {
      if ((k & 8) != 0) {
         bl = true;
      }

      if ((k & 16) != 0) {
         i = 24;
      }

      if ((k & 32) != 0) {
         j = Integer.MAX_VALUE;
      }

      if ((k & 64) != 0) {
         f = Double.POSITIVE_INFINITY;
      }

      return arg.compute(arg2, d, e, bl, i, j, f);
   }

   @Nullable
   public final ArcSample compute(double d, double e, double f, boolean bl, boolean bl2, boolean bl3, int i, double g, int j, int k, double h, double l) {
      if (!(e > 0.0)) {
         boolean flag2 = false;
         String str = "a bounce must fall onto something: drop=" + e;
         throw new IllegalArgumentException(str.toString());
      } else if (j < 1) {
         boolean flag3 = false;
         String str2 = "a bounce touches at least one pad: bounces=" + j;
         throw new IllegalArgumentException(str2.toString());
      } else {
         return compute(this, d, f, bl, bl2, bl3, i, k, e, g, h, j, l, null, 4096, null);
      }
   }

   public static ArcSample compute(
      BallisticProfile arg,
      double d,
      double e,
      double f,
      boolean bl,
      boolean bl2,
      boolean bl3,
      int i,
      double g,
      int j,
      int k,
      double h,
      double l,
      int m,
      Object object
   ) {
      if ((m & 8) != 0) {
         bl = false;
      }

      if ((m & 16) != 0) {
         bl2 = false;
      }

      if ((m & 32) != 0) {
         bl3 = false;
      }

      if ((m & 64) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((m & 128) != 0) {
         g = 1.0;
      }

      if ((m & 256) != 0) {
         j = 1;
      }

      if ((m & 512) != 0) {
         k = 64 * j;
      }

      if ((m & 1024) != 0) {
         h = Double.POSITIVE_INFINITY;
      }

      if ((m & 2048) != 0) {
         l = Double.POSITIVE_INFINITY;
      }

      return arg.compute(d, e, f, bl, bl2, bl3, i, g, j, k, h, l);
   }

   @Nullable
   public final ArcSample compute(double d, @NotNull double[] ds, double e, boolean bl, boolean bl2, boolean bl3, int i, int j, double f, double g) {
      boolean flag2;
      label46: {
         Intrinsics.checkNotNullParameter(ds, "");
         if (ds.length != 0) {
            double[] dValArr = ds;
            boolean flag3 = false;
            int num = 0;

            label42: {
               for (int num2 = dValArr.length; num < num2; num++) {
                  double dVal2 = dValArr[num];
                  double dVal3 = dVal2;
                  boolean flag4 = false;
                  if (!(dVal3 > 0.0)) {
                     flag2 = false;
                     break label42;
                  }
               }

               flag2 = true;
            }

            if (flag2) {
               flag2 = true;
               break label46;
            }
         }

         flag2 = false;
      }

      if (!flag2) {
         boolean flag5 = false;
         String str = Arrays.toString(ds);
         Intrinsics.checkNotNullExpressionValue(str, "");
         String str2 = "a bounce must fall onto something: depths=" + str;
         throw new IllegalArgumentException(str2.toString());
      } else {
         return this.compute(d, e, bl, bl2, bl3, i, j, ds[0], 1.0, f, ds.length, g, ds);
      }
   }

   public static ArcSample compute(
      BallisticProfile arg, double d, double[] ds, double e, boolean bl, boolean bl2, boolean bl3, int i, int j, double f, double g, int k, Object object
   ) {
      if ((k & 8) != 0) {
         bl = false;
      }

      if ((k & 16) != 0) {
         bl2 = false;
      }

      if ((k & 32) != 0) {
         bl3 = false;
      }

      if ((k & 64) != 0) {
         i = Integer.MAX_VALUE;
      }

      if ((k & 128) != 0) {
         j = 64 * ds.length;
      }

      if ((k & 256) != 0) {
         f = Double.POSITIVE_INFINITY;
      }

      if ((k & 512) != 0) {
         g = Double.POSITIVE_INFINITY;
      }

      return arg.compute(d, ds, e, bl, bl2, bl3, i, j, f, g);
   }

   @NotNull
   public final double[] compute(
      double d,
      boolean bl,
      boolean bl2,
      @NotNull int[] is,
      int i,
      double e,
      double f,
      int j,
      double g,
      double h,
      double k,
      double l,
      @Nullable HorizontalClip arg
   ) {
      Intrinsics.checkNotNullParameter(is, "");
      double[] dValArr = new double[2 * (i + 1)];
      double dVal2 = this.computeDoubleAlt(bl);
      double dVal3 = bl ? 0.02547999919623134 : 0.01959999994337558;
      DoubleRef doubleRef5 = new DoubleRef();
      doubleRef5.element = d * e;
      DoubleRef doubleRef6 = new DoubleRef();
      doubleRef6.element = d * f;
      if (bl2 && bl) {
         doubleRef5.element += 0.2 * e;
         doubleRef6.element += 0.2 * f;
      }

      doubleRef5.element += dVal2 * e;
      doubleRef6.element += dVal2 * f;
      DoubleRef doubleRef7 = new DoubleRef();
      DoubleRef doubleRef8 = new DoubleRef();
      apply(doubleRef5, doubleRef6, arg, doubleRef7, doubleRef8, 0);
      doubleRef5.element = doubleRef5.element * this.valueExtra;
      doubleRef6.element = doubleRef6.element * this.valueExtra;
      dValArr[0] = doubleRef7.element;
      dValArr[1] = doubleRef8.element;
      int num = 0;
      boolean flag2 = false;
      int num2 = 1;
      if (num2 <= i) {
         while (true) {
            boolean flag3 = flag2;
            flag2 = num < is.length && is[num] == num2;
            if (flag2) {
               num++;
            }

            double dVal4 = e;
            double dVal5 = f;
            if (num2 >= j) {
               double dVal6 = g - doubleRef7.element;
               double dVal7 = h - doubleRef8.element;
               double dVal8 = Math.hypot(dVal6, dVal7);
               if (dVal8 > 1.0E-9) {
                  dVal4 = dVal6 / dVal8;
                  dVal5 = dVal7 / dVal8;
               }
            }

            double dVal9 = flag3 ? k : dVal3;
            doubleRef5.element += dVal9 * dVal4;
            doubleRef6.element += dVal9 * dVal5;
            apply(doubleRef5, doubleRef6, arg, doubleRef7, doubleRef8, num2);
            double dVal10 = flag3 ? l : 0.91F;
            doubleRef5.element *= dVal10;
            doubleRef6.element *= dVal10;
            dValArr[2 * num2] = doubleRef7.element;
            dValArr[2 * num2 + 1] = doubleRef8.element;
            if (num2 == i) {
               break;
            }

            num2++;
         }
      }

      return dValArr;
   }

   public static double[] compute(
      BallisticProfile arg,
      double d,
      boolean bl,
      boolean bl2,
      int[] is,
      int i,
      double e,
      double f,
      int j,
      double g,
      double h,
      double k,
      double l,
      HorizontalClip arg2,
      int m,
      Object object
   ) {
      if ((m & 1024) != 0) {
         k = arg.computeDoubleAlt(bl);
      }

      if ((m & 2048) != 0) {
         l = arg.valueExtra;
      }

      if ((m & 4096) != 0) {
         arg2 = null;
      }

      return arg.compute(d, bl, bl2, is, i, e, f, j, g, h, k, l, arg2);
   }

   public final ArcSample compute(
      double d, double e, boolean bl, boolean bl2, boolean bl3, int i, int j, double f, double g, double h, int k, double l, double[] ds
   ) {
      if (d != 0.0 && d != 1.0) {
         return this.computeAlt(d, e, bl, bl2, bl3, i, j, f, g, h, k, l, ds);
      }

      BallisticProfile.ArcKey arcKey = new BallisticProfile.ArcKey(d, e, bl, bl2, bl3, i, j, f, g, h, k, l, ds != null ? ArraysKt.toList(ds) : null);
      ArcSample arcSample = (ArcSample)this.concurrentHashMap.get(arcKey);
      if (arcSample != null) {
         Object obj = arcSample;
         boolean flag2 = false;
         return obj instanceof ArcSample ? (ArcSample)obj : null;
      }

      arcSample = this.computeAlt(d, e, bl, bl2, bl3, i, j, f, g, h, k, l, ds);
      if (this.concurrentHashMap.size() >= 32768) {
         this.concurrentHashMap.clear();
      }

      Map map = this.concurrentHashMap;
      Object obj2 = arcSample;
      if (arcSample == null) {
         obj2 = OBJ;
      }

      map.put(arcKey, obj2);
      return arcSample;
   }

   public static ArcSample compute(
      BallisticProfile arg,
      double d,
      double e,
      boolean bl,
      boolean bl2,
      boolean bl3,
      int i,
      int j,
      double f,
      double g,
      double h,
      int k,
      double l,
      double[] ds,
      int m,
      Object object
   ) {
      if ((m & 128) != 0) {
         f = Double.NaN;
      }

      if ((m & 256) != 0) {
         g = 1.0;
      }

      if ((m & 512) != 0) {
         h = Double.POSITIVE_INFINITY;
      }

      if ((m & 1024) != 0) {
         k = 1;
      }

      if ((m & 2048) != 0) {
         l = Double.POSITIVE_INFINITY;
      }

      if ((m & 4096) != 0) {
         ds = null;
      }

      return arg.compute(d, e, bl, bl2, bl3, i, j, f, g, h, k, l, ds);
   }

   public final ArcSample computeAlt(
      double d, double e, boolean bl, boolean bl2, boolean bl3, int i, int j, double f, double g, double h, int k, double l, double[] ds
   ) {
      if (0 <= j ? j >= Integer.MAX_VALUE : true) {
         boolean flag2 = false;
         String str = "invalid arc tick limit: " + j;
         throw new IllegalArgumentException(str.toString());
      }

      double[] dValArr = new double[j + 1];
      double[] dValArr2 = new double[j + 1];
      double dVal2 = d;
      double dVal3 = 0.0;
      double dVal4 = 0.0;
      double dVal5 = 0.0;
      double dVal6 = -f;
      int num = 0;
      int[] numArr = Double.isNaN(f) ? null : new int[k];
      boolean flag3 = false;
      if (bl3) {
         dVal3 = this.valueAlt;
         if (bl2) {
            dVal2 += 0.2;
         }
      }

      if (bl && i > 0) {
         dVal2 += this.computeDoubleAlt(bl2);
      }

      dVal5 += dVal2;
      if (dVal3 > 0.0 && dVal4 + dVal3 > h) {
         dVal4 = h;
         dVal3 = 0.0;
      } else {
         dVal4 += dVal3;
      }

      dVal3 = (dVal3 - this.value) * 0.98F;
      dVal2 *= this.valueExtra;
      dValArr[0] = dVal4;
      dValArr2[0] = dVal5;
      double dVal7 = !bl ? 0.0 : (bl2 ? 0.02547999919623134 : 0.01959999994337558);
      int num2 = 1;
      if (num2 <= j) {
         while (true) {
            boolean flag4 = flag3;
            flag3 = false;
            if (flag4 && bl && num2 < i) {
               dVal2 += this.computeDoubleAlt(bl2);
            } else if (num2 < i) {
               dVal2 += dVal7;
            } else if (!Double.isNaN(f)) {
               dVal2 += 0.0;
            }

            dVal5 += dVal2;
            if (dVal4 >= dVal6 && dVal4 + dVal3 <= dVal6) {
               dVal4 = dVal6;
               dVal3 = -dVal3 * g;
               if (numArr != null) {
                  numArr[num] = num2;
               }

               num++;
               dVal6 = num == k ? Double.NaN : (ds != null ? -ds[num] : dVal6);
               flag3 = true;
            } else {
               if (Double.isNaN(dVal6) && dVal3 < 0.0) {
                  if (dVal4 < e) {
                     return null;
                  }

                  if (dVal4 + dVal3 <= e) {
                     if (numArr != null) {
                        int[] numArr2 = Arrays.copyOf(numArr, num);
                        Intrinsics.checkNotNullExpressionValue(numArr2, "");
                        if (numArr2 != null) {
                           return this.compute(num2, e, dVal5, dVal2, dValArr, dValArr2, numArr2);
                        }
                     }

                     return this.compute(num2, e, dVal5, dVal2, dValArr, dValArr2, CoreComponent6.get());
                  }
               }

               double dVal8 = num <= 0 && !Double.isNaN(dVal6) ? h : Math.min(h, l);
               if (dVal3 > 0.0 && dVal4 + dVal3 > dVal8) {
                  dVal4 = dVal8;
                  dVal3 = 0.0;
               } else {
                  dVal4 += dVal3;
               }
            }

            dVal3 = (dVal3 - this.value) * 0.98F;
            dVal2 *= flag4 ? this.valueExtra : 0.91F;
            dValArr[num2] = dVal4;
            dValArr2[num2] = dVal5;
            if (num2 == j) {
               break;
            }

            num2++;
         }
      }

      return null;
   }

   public final ArcSample compute(int i, double d, double e, double f, double[] ds, double[] es, int[] is) {
      ds[i] = d;
      es[i] = e;
      double[] dValArr = Arrays.copyOf(ds, i + 1);
      Intrinsics.checkNotNullExpressionValue(dValArr, "");
      double[] dValArr2 = Arrays.copyOf(es, i + 1);
      Intrinsics.checkNotNullExpressionValue(dValArr2, "");
      return new ArcSample(dValArr, dValArr2, f * 0.91F, is);
   }

   public final double getDoubleCore() {
      return this.value;
   }

   public final double getDouble() {
      return this.valueAlt;
   }

   public final double getDoubleMain() {
      return this.valueNext;
   }

   public final double getDoubleAlt() {
      return this.valueMain;
   }

   public final double getDoubleAux() {
      return this.valueSub;
   }

   @NotNull
   public final BallisticProfile compute(double d, double e, double f, double g, double h) {
      return new BallisticProfile(d, e, f, g, h);
   }

   public static BallisticProfile compute(BallisticProfile arg, double d, double e, double f, double g, double h, int i, Object object) {
      if ((i & 1) != 0) {
         d = arg.value;
      }

      if ((i & 2) != 0) {
         e = arg.valueAlt;
      }

      if ((i & 4) != 0) {
         f = arg.valueNext;
      }

      if ((i & 8) != 0) {
         g = arg.valueMain;
      }

      if ((i & 16) != 0) {
         h = arg.valueSub;
      }

      return arg.compute(d, e, f, g, h);
   }

   @NotNull
   @Override
   public String toString() {
      return "BallisticProfile(gravity="
         + this.value
         + ", jumpVelocity="
         + this.valueAlt
         + ", walkGroundAcceleration="
         + this.valueNext
         + ", sprintGroundAcceleration="
         + this.valueMain
         + ", slipperiness="
         + this.valueSub
         + ")";
   }

   @Override
   public int hashCode() {
      int num = Double.hashCode(this.value);
      num = num * 31 + Double.hashCode(this.valueAlt);
      num = num * 31 + Double.hashCode(this.valueNext);
      num = num * 31 + Double.hashCode(this.valueMain);
      return num * 31 + Double.hashCode(this.valueSub);
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof BallisticProfile ballisticProfile)) {
         return false;
      } else if (Double.compare(this.value, ballisticProfile.value) != 0) {
         return false;
      } else if (Double.compare(this.valueAlt, ballisticProfile.valueAlt) != 0) {
         return false;
      } else if (Double.compare(this.valueNext, ballisticProfile.valueNext) != 0) {
         return false;
      } else {
         return Double.compare(this.valueMain, ballisticProfile.valueMain) != 0 ? false : Double.compare(this.valueSub, ballisticProfile.valueSub) == 0;
      }
   }

   public static final void apply(DoubleRef doubleRef, DoubleRef doubleRef2, HorizontalClip arg, DoubleRef doubleRef3, DoubleRef doubleRef4, int i) {
      boolean flag2 = Math.abs(doubleRef.element) >= Math.abs(doubleRef2.element);
      byte byteVal = 2;

      for (int num = 0; num < byteVal; num++) {
         int num2 = num;
         boolean flag3 = false;
         boolean flag4 = num2 == 0 == flag2;
         double dVal2 = flag4 ? doubleRef.element : doubleRef2.element;
         double dVal3 = arg != null ? arg.allowed(flag4, doubleRef3.element, doubleRef4.element, dVal2, i) : dVal2;
         if (flag4) {
            doubleRef3.element += dVal3;
            if (dVal3 != dVal2) {
               doubleRef.element = 0.0;
            }
         } else {
            doubleRef4.element += dVal3;
            if (dVal3 != dVal2) {
               doubleRef2.element = 0.0;
            }
         }
      }
   }

   public static final double computeDouble(float f, double d) {
      return 0.98F * ((float)d * f);
   }

   public static final Double computeDouble(BallisticProfile arg, double d) {
      return (d - arg.value) * 0.98F;
   }

   public static final boolean matches(double d) {
      return d > 0.0;
   }

   static {
      PlayerPhysicsProfile playerPhysicsProfile = PlayerPhysicsProfile.REF.get();
      boolean flag2 = false;
      float fVal = 0.6F;
      float fVal2 = 0.21600002F / (fVal * fVal * fVal);
      REFAlt = new BallisticProfile(
         playerPhysicsProfile.getDouble_17(),
         (float)playerPhysicsProfile.getDoubleExtra() + (float)playerPhysicsProfile.getDouble_14(),
         computeDouble(fVal2, playerPhysicsProfile.getDouble_10()),
         computeDouble(fVal2, playerPhysicsProfile.getDouble_10() * 1.300000011920929),
         0.6F
      );
   }

   public static final class ArcKey {
      @NotNull
      public static final BallisticProfile.ArcKey.Companion REF = new BallisticProfile.ArcKey.Companion();
      public final double value;
      public final double valueAlt;
      public final boolean flag;
      public final boolean flagAlt;
      public final boolean flagNext;
      public final int count;
      public final int countAlt;
      public final double valueNext;
      public final double valueMain;
      public final double valueSub;
      public final int countNext;
      public final double valueExtra;
      @Nullable
      public final List<Double> list;
      @Deprecated
      public static final long LONGVAL = -7046029254386353131L;

      public ArcKey(
         double d, double e, boolean bl, boolean bl2, boolean bl3, int i, int j, double f, double g, double h, int k, double l, @Nullable List<Double> list
      ) {
         this.value = d;
         this.valueAlt = e;
         this.flag = bl;
         this.flagAlt = bl2;
         this.flagNext = bl3;
         this.count = i;
         this.countAlt = j;
         this.valueNext = f;
         this.valueMain = g;
         this.valueSub = h;
         this.countNext = k;
         this.valueExtra = l;
         this.list = list;
      }

      public final double getDoubleAux() {
         return this.value;
      }

      public final double getDoubleExtra() {
         return this.valueAlt;
      }

      public final boolean checkExtra() {
         return this.flag;
      }

      public final boolean check() {
         return this.flagAlt;
      }

      public final boolean checkAlt() {
         return this.flagNext;
      }

      public final int getInt() {
         return this.count;
      }

      public final int getIntNext() {
         return this.countAlt;
      }

      public final double getDouble() {
         return this.valueNext;
      }

      public final double getDoubleExt() {
         return this.valueMain;
      }

      public final double getDoubleCore() {
         return this.valueSub;
      }

      public final int getIntSub() {
         return this.countNext;
      }

      public final double getDoubleEx() {
         return this.valueExtra;
      }

      @Nullable
      public final List<Double> getListAlt() {
         return this.list;
      }

      @Override
      public int hashCode() {
         LongRef longRef2 = new LongRef();
         apply(longRef2, Double.doubleToLongBits(this.value));
         apply(longRef2, Double.doubleToLongBits(this.valueAlt));
         apply(longRef2, (this.flag ? 1L : 0L) | (this.flagAlt ? 2L : 0L) | (this.flagNext ? 4L : 0L));
         apply(longRef2, (long)this.count << 32 | this.countAlt & 4294967295L);
         apply(longRef2, Double.doubleToLongBits(this.valueNext));
         apply(longRef2, Double.doubleToLongBits(this.valueMain));
         apply(longRef2, Double.doubleToLongBits(this.valueSub));
         apply(longRef2, this.countNext);
         apply(longRef2, Double.doubleToLongBits(this.valueExtra));
         apply(longRef2, this.list != null ? this.list.hashCode() : -1L);
         return (int)(longRef2.element ^ longRef2.element >>> 32);
      }

      @Override
      public boolean equals(@Nullable Object object) {
         return object instanceof BallisticProfile.ArcKey
            && Double.compare(this.value, ((BallisticProfile.ArcKey)object).value) == 0
            && Double.compare(this.valueAlt, ((BallisticProfile.ArcKey)object).valueAlt) == 0
            && this.flag == ((BallisticProfile.ArcKey)object).flag
            && this.flagAlt == ((BallisticProfile.ArcKey)object).flagAlt
            && this.flagNext == ((BallisticProfile.ArcKey)object).flagNext
            && this.count == ((BallisticProfile.ArcKey)object).count
            && this.countAlt == ((BallisticProfile.ArcKey)object).countAlt
            && Double.compare(this.valueNext, ((BallisticProfile.ArcKey)object).valueNext) == 0
            && Double.compare(this.valueMain, ((BallisticProfile.ArcKey)object).valueMain) == 0
            && Double.compare(this.valueSub, ((BallisticProfile.ArcKey)object).valueSub) == 0
            && this.countNext == ((BallisticProfile.ArcKey)object).countNext
            && Double.compare(this.valueExtra, ((BallisticProfile.ArcKey)object).valueExtra) == 0
            && Intrinsics.areEqual(this.list, ((BallisticProfile.ArcKey)object).list);
      }

      public final double getDouble_10() {
         return this.value;
      }

      public final double getDoubleAlt() {
         return this.valueAlt;
      }

      public final boolean checkMain() {
         return this.flag;
      }

      public final boolean checkNext() {
         return this.flagAlt;
      }

      public final boolean checkSub() {
         return this.flagNext;
      }

      public final int getIntExtra() {
         return this.count;
      }

      public final int getIntMain() {
         return this.countAlt;
      }

      public final double getDouble_11() {
         return this.valueNext;
      }

      public final double getDoubleMain() {
         return this.valueMain;
      }

      public final double getDoubleSub() {
         return this.valueSub;
      }

      public final int getIntAlt() {
         return this.countNext;
      }

      public final double getDoubleNext() {
         return this.valueExtra;
      }

      @Nullable
      public final List<Double> getList() {
         return this.list;
      }

      @NotNull
      public final BallisticProfile.ArcKey compute(
         double d, double e, boolean bl, boolean bl2, boolean bl3, int i, int j, double f, double g, double h, int k, double l, @Nullable List<Double> list
      ) {
         return new BallisticProfile.ArcKey(d, e, bl, bl2, bl3, i, j, f, g, h, k, l, list);
      }

      public static BallisticProfile.ArcKey compute(
         BallisticProfile.ArcKey arg,
         double d,
         double e,
         boolean bl,
         boolean bl2,
         boolean bl3,
         int i,
         int j,
         double f,
         double g,
         double h,
         int k,
         double l,
         List list,
         int m,
         Object object
      ) {
         if ((m & 1) != 0) {
            d = arg.value;
         }

         if ((m & 2) != 0) {
            e = arg.valueAlt;
         }

         if ((m & 4) != 0) {
            bl = arg.flag;
         }

         if ((m & 8) != 0) {
            bl2 = arg.flagAlt;
         }

         if ((m & 16) != 0) {
            bl3 = arg.flagNext;
         }

         if ((m & 32) != 0) {
            i = arg.count;
         }

         if ((m & 64) != 0) {
            j = arg.countAlt;
         }

         if ((m & 128) != 0) {
            f = arg.valueNext;
         }

         if ((m & 256) != 0) {
            g = arg.valueMain;
         }

         if ((m & 512) != 0) {
            h = arg.valueSub;
         }

         if ((m & 1024) != 0) {
            k = arg.countNext;
         }

         if ((m & 2048) != 0) {
            l = arg.valueExtra;
         }

         if ((m & 4096) != 0) {
            list = arg.list;
         }

         return arg.compute(d, e, bl, bl2, bl3, i, j, f, g, h, k, l, list);
      }

      @NotNull
      @Override
      public String toString() {
         return "ArcKey(entrySpeed="
            + this.value
            + ", rise="
            + this.valueAlt
            + ", holdForward="
            + this.flag
            + ", sprint="
            + this.flagAlt
            + ", jump="
            + this.flagNext
            + ", holdTicks="
            + this.count
            + ", maxTicks="
            + this.countAlt
            + ", drop="
            + this.valueNext
            + ", bounceFactor="
            + this.valueMain
            + ", headroom="
            + this.valueSub
            + ", bounces="
            + this.countNext
            + ", reboundHeadroom="
            + this.valueExtra
            + ", floors="
            + this.list
            + ")";
      }

      public static final void apply(LongRef longRef, long l) {
         longRef.element = (longRef.element ^ l) * -7046029254386353131L;
         longRef.element = longRef.element ^ longRef.element >>> 29;
      }

      public static final class Companion {
         public Companion() {
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final BallisticProfile get() {
         return BallisticProfile.REFAlt;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
