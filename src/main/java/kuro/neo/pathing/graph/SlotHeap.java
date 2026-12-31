package kuro.neo.pathing.graph;

import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

public final class SlotHeap {
   @NotNull
   public static final SlotHeap.Companion REF = new SlotHeap.Companion();
   @NotNull
   public int[] countArray;
   @NotNull
   public double[] valueArray;
   @NotNull
   public double[] valueArrayAlt;
   @NotNull
   public int[] countArrayAlt;
   public int count;

   public SlotHeap(int i) {
      this.countArray = new int[RangesKt.coerceAtLeast(i, 1)];
      this.valueArray = new double[this.countArray.length];
      this.valueArrayAlt = new double[this.countArray.length];
      int num = 0;
      int num2 = this.countArray.length;
      int[] numArr = new int[num2];
      SlotHeap slotHeap = this;

      while (num < num2) {
         int num3 = num;
         numArr[num3] = -1;
         num++;
      }

      slotHeap.countArrayAlt = numArr;
   }

   public SlotHeap(int i, int j, DefaultConstructorMarker defaultConstructorMarker) {
      this(((j & 1) != 0 ? 64 : i));
   }

   public final void applyAlt(int i, double d, double e) {
      int num = this.computeInt(i);
      if (num >= 0) {
         this.apply(num, d, e);
      } else {
         this.applyNext(this.count + 1);
         int num2 = this.count++;
         int num3 = num2;
         this.apply(num3, i, d, e);
         this.applyMain(num3);
      }
   }

   public final boolean matchesAlt(int i) {
      int num = this.computeInt(i);
      if (num < 0) {
         return false;
      }

      this.countArrayAlt[i] = -1;
      this.apply(num);
      return true;
   }

   public final int getIntAlt() {
      if (this.count == 0) {
         throw new NoSuchElementException("Priority queue is empty");
      } else {
         return this.countArray[0];
      }
   }

   public final double getDoubleAlt() {
      return this.count == 0 ? Double.POSITIVE_INFINITY : this.valueArray[0];
   }

   public final double getDouble() {
      return this.count == 0 ? Double.POSITIVE_INFINITY : this.valueArrayAlt[0];
   }

   public final boolean matchesAlt(double d, double e) {
      return REF.computeInt(this.getDoubleAlt(), this.getDouble(), d, e) < 0;
   }

   public final boolean matches(double d, double e) {
      return REF.computeInt(this.getDoubleAlt(), this.getDouble(), d, e) > 0;
   }

   public final boolean matches(int i) {
      return this.computeInt(i) >= 0;
   }

   public final boolean check() {
      return this.count == 0;
   }

   public final int getInt() {
      return this.count;
   }

   @NotNull
   public final int[] get() {
      int[] numArr = Arrays.copyOf(this.countArray, this.count);
      Intrinsics.checkNotNullExpressionValue(numArr, "");
      return numArr;
   }

   public final int computeInt(int i) {
      return i < this.countArrayAlt.length ? this.countArrayAlt[i] : -1;
   }

   public final void applyNext(int i) {
      if (i > this.countArray.length) {
         int num = Math.max(i, this.countArray.length * 2);
         int[] numArr = Arrays.copyOf(this.countArray, num);
         Intrinsics.checkNotNullExpressionValue(numArr, "");
         this.countArray = numArr;
         double[] dValArr = Arrays.copyOf(this.valueArray, num);
         Intrinsics.checkNotNullExpressionValue(dValArr, "");
         this.valueArray = dValArr;
         double[] dValArr2 = Arrays.copyOf(this.valueArrayAlt, num);
         Intrinsics.checkNotNullExpressionValue(dValArr2, "");
         this.valueArrayAlt = dValArr2;
      }
   }

   public final void apply(int i, double d, double e) {
      int num = REF.computeInt(d, e, this.valueArray[i], this.valueArrayAlt[i]);
      if (num != 0) {
         this.valueArray[i] = d;
         this.valueArrayAlt[i] = e;
         if (num < 0) {
            this.applyMain(i);
         } else {
            this.applyAlt(i);
         }
      }
   }

   public final void apply(int i) {
      this.count += -1;
      int num = this.count;
      if (i != num) {
         this.apply(i, this.countArray[num], this.valueArray[num], this.valueArrayAlt[num]);
         int num2 = i - 1 >>> 1;
         if (i > 0 && REF.computeInt(this.valueArray[i], this.valueArrayAlt[i], this.valueArray[num2], this.valueArrayAlt[num2]) < 0) {
            this.applyMain(i);
         } else {
            this.applyAlt(i);
         }
      }
   }

   public final void apply(int i, int j, double d, double e) {
      this.countArray[i] = j;
      this.valueArray[i] = d;
      this.valueArrayAlt[i] = e;
      if (j >= this.countArrayAlt.length) {
         int num = this.countArrayAlt.length;
         int[] numArr = Arrays.copyOf(this.countArrayAlt, Math.max(j + 1, num * 2));
         Intrinsics.checkNotNullExpressionValue(numArr, "");
         this.countArrayAlt = numArr;
         ArraysKt.fill(this.countArrayAlt, -1, num, this.countArrayAlt.length);
      }

      this.countArrayAlt[j] = i;
   }

   public final void applyMain(int i) {
      int num = i;
      int num2 = this.countArray[num];
      double dVal = this.valueArray[num];
      double dVal2 = this.valueArrayAlt[num];

      while (num > 0) {
         int num3 = num - 1 >>> 1;
         if (REF.computeInt(dVal, dVal2, this.valueArray[num3], this.valueArrayAlt[num3]) >= 0) {
            break;
         }

         this.apply(num, this.countArray[num3], this.valueArray[num3], this.valueArrayAlt[num3]);
         num = num3;
      }

      this.apply(num, num2, dVal, dVal2);
   }

   public final void applyAlt(int i) {
      int num = i;
      int num2 = this.count;
      int num3 = this.countArray[num];
      double dVal = this.valueArray[num];
      double dVal2 = this.valueArrayAlt[num];
      int num4 = num2 >>> 1;

      while (num < num4) {
         int num5 = (num << 1) + 1;
         int num6 = num5 + 1;
         if (num6 < num2 && REF.computeInt(this.valueArray[num6], this.valueArrayAlt[num6], this.valueArray[num5], this.valueArrayAlt[num5]) < 0) {
            num5 = num6;
         }

         if (REF.computeInt(dVal, dVal2, this.valueArray[num5], this.valueArrayAlt[num5]) <= 0) {
            break;
         }

         this.apply(num, this.countArray[num5], this.valueArray[num5], this.valueArrayAlt[num5]);
         num = num5;
      }

      this.apply(num, num3, dVal, dVal2);
   }

   public SlotHeap() {
      this(0, 1, null);
   }

   public static final class Companion {
      public Companion() {
      }

      public final int computeInt(double d, double e, double f, double g) {
         int num = Double.compare(d, f);
         return num != 0 ? num : Double.compare(e, g);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
