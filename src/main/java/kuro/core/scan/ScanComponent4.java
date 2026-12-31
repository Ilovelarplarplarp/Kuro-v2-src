package kuro.core.scan;

import java.util.Arrays;
import java.util.function.LongPredicate;

public final class ScanComponent4 {
   public static long computeLong(int i, int j) {
      return i & 4294967295L | (long)j << 32;
   }

   public static ScanComponent4.Part compute(int[] is, int[] js, int[] ks, int i) {
      return compute(is, js, ks, i, 6, 25000L, l -> false);
   }

   public static ScanComponent4.Part compute(int[] is, int[] js, int[] ks, int i, int j, long l, LongPredicate longPredicate) {
      if (i <= 0) {
         return null;
      }

      int num = Math.clamp(j, 3, 12);
      long longVal = Math.max(5000L, l);
      LongPredicate longPredicate2 = longPredicate != null ? longPredicate : lx -> false;
      Integer[] numObjArr = new Integer[i];

      for (int num2 = 0; num2 < i; num2++) {
         numObjArr[num2] = num2;
      }

      Arrays.sort(numObjArr, (integer, integer2) -> Integer.compare(is[integer], is[integer2]));
      ScanComponent4.Part part = null;
      int num3 = 0;

      while (num3 < i) {
         int num4 = num3 + 1;

         while (num4 < i && (long)is[numObjArr[num4]] - is[numObjArr[num4 - 1]] < longVal) {
            num4++;
         }

         ScanComponent4.Part part2 = compute(numObjArr, num3, num4, is, js, ks, num, longPredicate2);
         if (matches(part2, part)) {
            part = part2;
         }

         num3 = num4;
      }

      if (part != null && !part.flagAlt && i >= 5) {
         ScanComponent4.Part part3 = compute(numObjArr, 0, i, is, js, ks, num, longPredicate2);
         if (matches(part3, part)) {
            part = part3;
         }
      }

      return part;
   }

   public static boolean matches(ScanComponent4.Part arg, ScanComponent4.Part arg2) {
      if (arg == null) {
         return false;
      } else if (arg2 == null) {
         return true;
      } else if (arg.flagAlt != arg2.flagAlt) {
         return arg.flagAlt;
      } else if (arg.flagNext != arg2.flagNext) {
         return arg.flagNext;
      } else {
         return arg.getInt() != arg2.getInt() ? arg.getInt() > arg2.getInt() : arg.countExtra > arg2.countExtra;
      }
   }

   public static ScanComponent4.Part compute(Integer[] integers, int i, int j, int[] is, int[] js, int[] ks, int k, LongPredicate longPredicate) {
      int num = j - i;
      long[] longValArr = new long[num];
      int[] numArr = new int[num];
      int[] numArr2 = new int[num];
      int[] numArr3 = new int[num];
      int num2 = 0;

      label124:
      for (int num3 = i; num3 < j; num3++) {
         int num4 = integers[num3];
         long longVal = computeLong(js[num4], ks[num4]);

         for (int num5 = 0; num5 < num2; num5++) {
            if (longValArr[num5] == longVal) {
               numArr3[num5]++;
               continue label124;
            }
         }

         longValArr[num2] = longVal;
         numArr[num2] = js[num4];
         numArr2[num2] = ks[num4];
         numArr3[num2] = 1;
         num2++;
      }

      ScanComponent4.Part part = new ScanComponent4.Part();
      part.countExtra = num2;
      if (num2 == 0) {
         return part;
      }

      double dVal = 0.0;
      double dVal2 = 0.0;
      double dVal3 = 0.0;
      int num6 = Integer.MAX_VALUE;
      int num7 = Integer.MIN_VALUE;
      int num8 = Integer.MAX_VALUE;
      int num9 = Integer.MIN_VALUE;

      for (int num10 = 0; num10 < num2; num10++) {
         double dVal4 = 1.0 + (num2 - num10) * 0.15;
         double dVal5 = numArr3[num10] * dVal4;
         dVal2 += numArr[num10] * dVal5;
         dVal3 += numArr2[num10] * dVal5;
         dVal += dVal5;
         num6 = Math.min(num6, numArr[num10]);
         num7 = Math.max(num7, numArr[num10]);
         num8 = Math.min(num8, numArr2[num10]);
         num9 = Math.max(num9, numArr2[num10]);
      }

      part.count = part.countNext = (int)Math.round(dVal2 / dVal);
      part.countAlt = part.countMain = (int)Math.round(dVal3 / dVal);
      int num11 = k <= 4 ? 5 : 6;
      if (num2 < num11) {
         return part;
      }

      int num12 = Math.max(k + 6, 13);
      int num13 = num7 - num12;
      int num14 = num6 + num12;
      int num15 = num9 - num12;
      int num16 = num8 + num12;
      if (num2 >= 6 && num13 <= num14 && num15 <= num16) {
         ScanComponent4.Part2 part2 = compute(numArr, numArr2, num2, num13, num14, num15, num16, false);
         if (part2 == null) {
            return part;
         }

         ScanComponent4.Part2 part22 = compute(numArr, numArr2, num2, num13, num14, num15, num16, true);
         if (part22 == null) {
            return part;
         }

         part.count = part2.count;
         part.countAlt = part2.countAlt;
         part.value = part2.value;
         part.countSub = part2.countNext;
         part.flag = part2.flag;
         int num17 = k <= 4 ? 7 : 9;
         part.flagAlt = num2 >= num17 && part2.value >= 0.84 && part2.countNext <= 1 && !part2.flag;
         part.countNext = part22.count;
         part.countMain = part22.countAlt;
         part.countAux = part22.countMain - 3;
         part.count_9 = part22.countSub + 3;
         part.count_8 = part22.countExtra - 3;
         part.count_10 = part22.countCore + 3;
         part.flagNext = !part.flagAlt && part22.value >= 0.8 && part.count_9 - part.countAux + 1 <= 13 && part.count_10 - part.count_8 + 1 <= 13;
         if (part.flagAlt) {
            part.countNext = part.count;
            part.countMain = part.countAlt;
            return part;
         }
      }

      int num18 = num7 - num6 + 1;
      int num19 = num9 - num8 + 1;
      int num20 = (k + 1) * 2 + 3;
      if (num18 <= num20 && num19 <= num20) {
         ScanComponent4.Part3 part3 = compute(numArr, numArr2, numArr3, num2, num6, num7, num8, num9, k, longPredicate);
         if (part3 != null && part3.value >= 0.85) {
            if (part3.flag) {
               part.count = part.countNext = part3.count;
               part.countAlt = part.countMain = part3.countAlt;
               part.countSub = part3.countNext;
               part.flag = false;
               part.value = Math.max(part.value, part3.valueAlt);
               part.flagAlt = true;
               part.flagNext = false;
               part.countAux = part3.count - 1;
               part.count_9 = part3.count + 1;
               part.count_8 = part3.countAlt - 1;
               part.count_10 = part3.countAlt + 1;
               return part;
            }

            if (part.value < 0.75 || !part.flagNext) {
               part.count = part.countNext = part3.count;
               part.countAlt = part.countMain = part3.countAlt;
               part.countSub = part3.countNext;
               part.flag = part3.countMain < 4;
               part.countCore = part3.countMain;
               part.value = Math.max(part.value, part3.valueAlt);
               part.countAux = part3.countSub - 1;
               part.count_9 = part3.countExtra + 1;
               part.count_8 = part3.countCore - 1;
               part.count_10 = part3.countAux + 1;
               if (part3.countNext <= 3 && part3.value >= 0.88) {
                  part.flagNext = true;
               }
            }
         }
      }

      return part;
   }

   public static ScanComponent4.Part3 compute(int[] is, int[] js, int[] ks, int i, int j, int k, int l, int m, int n, LongPredicate longPredicate) {
      int num = j - 2;
      int num2 = k + 2;
      int num3 = l - 2;
      int num4 = m + 2;
      int num5 = num2 - num + 1;
      int num6 = num4 - num3 + 1;
      if (num5 > 0 && num6 > 0 && num5 * num6 <= 2500) {
         double dVal = 0.0;

         for (int num7 = 0; num7 < i; num7++) {
            dVal += 1.0 + Math.min(3, ks[num7] - 1) * 0.35;
         }

         if (dVal <= 0.0) {
            return null;
         }

         double[] dValArr = new double[num5 * num6];
         double[] dValArr2 = new double[num5 * num6];
         int[] numArr = new int[num5 * num6];
         double dVal2 = Double.NEGATIVE_INFINITY;
         int num8 = (j + k) / 2;
         int num9 = (l + m) / 2;

         for (int num10 = num3; num10 <= num4; num10++) {
            if (Thread.currentThread().isInterrupted()) {
               return null;
            }

            for (int num11 = num; num11 <= num2; num11++) {
               double dVal3 = 0.0;
               double dVal4 = 0.0;
               double dVal5 = 0.0;
               double dVal6 = 0.0;

               for (int num12 = 0; num12 < i; num12++) {
                  double dVal7 = 1.0 + Math.min(3, ks[num12] - 1) * 0.35;
                  int num13 = is[num12] - num11;
                  int num14 = js[num12] - num10;
                  int num15 = Math.max(Math.abs(num13), Math.abs(num14));
                  if (num15 <= n) {
                     dVal3 += dVal7;
                     dVal5 += num13 * dVal7;
                     dVal6 += num14 * dVal7;
                  } else if (num15 == n + 1) {
                     dVal3 += dVal7 * 0.45;
                     dVal4 += dVal7 * 0.35;
                  } else {
                     dVal4 += dVal7 * (1.5 + (num15 - n - 1) * 0.8);
                  }
               }

               double dVal8 = dVal3 / dVal;
               int num16 = computeInt(num11, num10, n, longPredicate);
               double dVal9 = Math.hypot(dVal5 / dVal, dVal6 / dVal) * 0.08;
               double dVal10 = dVal8 * 10.0 - dVal4 / dVal * 6.0 + num16 * 0.45 - dVal9;
               int num17 = num11 - num + (num10 - num3) * num5;
               dValArr[num17] = dVal10;
               dValArr2[num17] = dVal8;
               numArr[num17] = num16;
               if (dVal10 > dVal2) {
                  dVal2 = dVal10;
                  num8 = num11;
                  num9 = num10;
               }
            }
         }

         double dVal11 = 0.0;
         double dVal12 = 0.0;
         double dVal13 = 0.0;
         int num18 = Integer.MAX_VALUE;
         int num19 = Integer.MIN_VALUE;
         int num20 = Integer.MAX_VALUE;
         int num21 = Integer.MIN_VALUE;
         int num22 = 0;

         for (int num23 = num3; num23 <= num4; num23++) {
            for (int num24 = num; num24 <= num2; num24++) {
               int num25 = num24 - num + (num23 - num3) * num5;
               if (dValArr[num25] >= dVal2 - 0.35) {
                  double dVal14 = 1.0 + (dValArr[num25] - (dVal2 - 0.35));
                  dVal11 += num24 * dVal14;
                  dVal12 += num23 * dVal14;
                  dVal13 += dVal14;
                  num18 = Math.min(num18, num24);
                  num19 = Math.max(num19, num24);
                  num20 = Math.min(num20, num23);
                  num21 = Math.max(num21, num23);
               }
            }
         }

         int num26 = dVal13 > 0.0 ? (int)Math.round(dVal11 / dVal13) : num8;
         int num27 = dVal13 > 0.0 ? (int)Math.round(dVal12 / dVal13) : num9;

         for (int num28 = num3; num28 <= num4; num28++) {
            for (int num29 = num; num29 <= num2; num29++) {
               int num30 = num29 - num + (num28 - num3) * num5;
               if (dValArr[num30] >= dVal2 - 0.35) {
                  num22 = Math.max(num22, Math.max(Math.abs(num29 - num26), Math.abs(num28 - num27)));
               }
            }
         }

         int num31 = Math.clamp(num26 - num, 0, num5 - 1) + Math.clamp(num27 - num3, 0, num6 - 1) * num5;
         double dVal15 = dValArr2[num31];
         int num32 = numArr[num31];
         int num33 = n <= 4 ? 5 : 6;
         boolean flag2 = i >= num33 && dVal15 >= 0.9 && num32 >= 4 && num22 <= 1;
         double dVal16 = Math.clamp(0.55 + dVal15 * 0.25 + num32 * 0.045 - num22 * 0.03, 0.0, 0.96);
         ScanComponent4.Part3 part3 = new ScanComponent4.Part3();
         part3.count = num26;
         part3.countAlt = num27;
         part3.countNext = num22;
         part3.value = dVal15;
         part3.countMain = num32;
         part3.flag = flag2;
         part3.valueAlt = dVal16;
         part3.countSub = num18;
         part3.countExtra = num19;
         part3.countCore = num20;
         part3.countAux = num21;
         return part3;
      } else {
         return null;
      }
   }

   public static int computeInt(int i, int j, int k, LongPredicate longPredicate) {
      int num = k + 1;
      int num2 = 0;
      int num3 = 0;
      int num4 = 0;
      int num5 = 0;

      for (int num6 = -k; num6 <= k; num6++) {
         if (longPredicate.test(computeLong(i + num6, j - num)) || longPredicate.test(computeLong(i + num6, j - num - 1))) {
            num2++;
         }

         if (longPredicate.test(computeLong(i + num6, j + num)) || longPredicate.test(computeLong(i + num6, j + num + 1))) {
            num3++;
         }

         if (longPredicate.test(computeLong(i - num, j + num6)) || longPredicate.test(computeLong(i - num - 1, j + num6))) {
            num4++;
         }

         if (longPredicate.test(computeLong(i + num, j + num6)) || longPredicate.test(computeLong(i + num + 1, j + num6))) {
            num5++;
         }
      }

      int num7 = Math.max(2, k);
      int num8 = 0;
      if (num2 >= num7) {
         num8++;
      }

      if (num3 >= num7) {
         num8++;
      }

      if (num4 >= num7) {
         num8++;
      }

      if (num5 >= num7) {
         num8++;
      }

      return num8;
   }

   public static ScanComponent4.Part2 compute(int[] is, int[] js, int i, int j, int k, int l, int m, boolean bl) {
      double[] dValArr = new double[i];

      for (int num = 0; num < i; num++) {
         dValArr[num] = num;
      }

      int num2 = k - j + 1;
      int num3 = m - l + 1;
      double[] dValArr2 = new double[num2 * num3];
      double dVal = -2.0;
      int num4 = 0;
      int num5 = 0;
      double[] dValArr3 = new double[i];

      for (int num6 = l; num6 <= m; num6++) {
         if (Thread.currentThread().isInterrupted()) {
            return null;
         }

         for (int num7 = j; num7 <= k; num7++) {
            for (int num8 = 0; num8 < i; num8++) {
               int num9 = is[num8] - num7;
               int num10 = js[num8] - num6;
               dValArr3[num8] = bl ? (double)num9 * num9 + (double)num10 * num10 : Math.max(Math.abs(num9), Math.abs(num10));
            }

            double dVal2 = computeDouble(dValArr, compute(dValArr3));
            dValArr2[num7 - j + (num6 - l) * num2] = dVal2;
            if (dVal2 > dVal) {
               dVal = dVal2;
               num4 = num7;
               num5 = num6;
            }
         }
      }

      ScanComponent4.Part2 part2 = new ScanComponent4.Part2();
      double dVal3 = 0.0;
      double dVal4 = 0.0;
      double dVal5 = 0.0;
      part2.countMain = part2.countExtra = Integer.MAX_VALUE;
      part2.countSub = part2.countCore = Integer.MIN_VALUE;

      for (int num11 = l; num11 <= m; num11++) {
         for (int num12 = j; num12 <= k; num12++) {
            double dVal6 = dValArr2[num12 - j + (num11 - l) * num2];
            if (!(dVal6 < dVal - 0.02)) {
               double dVal7 = 1.0 + (dVal6 - (dVal - 0.02)) * 25.0;
               dVal5 += dVal7;
               dVal3 += num12 * dVal7;
               dVal4 += num11 * dVal7;
               part2.countNext = Math.max(part2.countNext, Math.max(Math.abs(num12 - num4), Math.abs(num11 - num5)));
               part2.countMain = Math.min(part2.countMain, num12);
               part2.countSub = Math.max(part2.countSub, num12);
               part2.countExtra = Math.min(part2.countExtra, num11);
               part2.countCore = Math.max(part2.countCore, num11);
            }
         }
      }

      part2.count = dVal5 > 0.0 ? (int)Math.round(dVal3 / dVal5) : num4;
      part2.countAlt = dVal5 > 0.0 ? (int)Math.round(dVal4 / dVal5) : num5;
      part2.value = dVal;
      part2.flag = num4 == j || num4 == k || num5 == l || num5 == m;
      return part2;
   }

   public static ScanComponent4.Entry compute(int i, int j, int k, int l, LongPredicate longPredicate) {
      return compute(i, j, k, l, 6, longPredicate);
   }

   public static ScanComponent4.Entry compute(int i, int j, int k, int l, int m, LongPredicate longPredicate) {
      int num = Math.clamp(m, 3, 12);
      int num2 = num + 1;
      int[][] numArr = new int[][]{
         {i, j - num2}, {i + num2, j - num2}, {i + num2, j}, {i + num2, j + num2}, {i, j + num2}, {i - num2, j + num2}, {i - num2, j}, {i - num2, j - num2}
      };
      ScanComponent4.Entry mapEntry = null;
      double dVal = -1.0;
      int num3 = Math.max(2, num - 1);

      for (int[] numArr2 : numArr) {
         int num4 = numArr2[0];
         int num5 = numArr2[1];
         int num6 = 0;

         for (int num7 = -num3; num7 <= num3; num7++) {
            for (int num8 = -num3; num8 <= num3; num8++) {
               if (!longPredicate.test(computeLong(num4 + num7, num5 + num8))) {
                  num6++;
               }
            }
         }

         if (num6 >= 3) {
            int num9 = Math.max(Math.abs(num4 - k), Math.abs(num5 - l));
            if (num9 > 1) {
               double dVal2 = num6 / (1.0 + num9 / 6.0);
               if (dVal2 > dVal) {
                  dVal = dVal2;
                  mapEntry = new ScanComponent4.Entry(num4, num5, num6, num6);
               }
            }
         }
      }

      if (mapEntry != null) {
         return mapEntry;
      }

      byte byteVal = 21;
      int[][] numArr3 = new int[byteVal + 1][byteVal + 1];

      for (int num10 = 0; num10 < byteVal; num10++) {
         for (int num11 = 0; num11 < byteVal; num11++) {
            int num12 = longPredicate.test(computeLong(i - 10 + num10, j - 10 + num11)) ? 0 : 1;
            numArr3[num10 + 1][num11 + 1] = numArr3[num10][num11 + 1] + numArr3[num10 + 1][num11] - numArr3[num10][num11] + num12;
         }
      }

      int num13 = numArr3[byteVal][byteVal];
      if (num13 < 4) {
         return null;
      }

      ScanComponent4.Entry mapEntry2 = null;
      double dVal3 = -1.0;

      for (int num14 = 0; num14 < byteVal; num14++) {
         for (int num15 = 0; num15 < byteVal; num15++) {
            int num16 = Math.max(0, num14 - num3);
            int num17 = Math.min(byteVal, num14 + num3 + 1);
            int num18 = Math.max(0, num15 - num3);
            int num19 = Math.min(byteVal, num15 + num3 + 1);
            int num20 = numArr3[num17][num19] - numArr3[num16][num19] - numArr3[num17][num18] + numArr3[num16][num18];
            if (num20 != 0) {
               int num21 = i - 10 + num14;
               int num22 = j - 10 + num15;
               int num23 = Math.max(Math.abs(num21 - k), Math.abs(num22 - l));
               if (num23 > 1) {
                  double dVal4 = num20 / (1.0 + num23 / 8.0);
                  if (dVal4 > dVal3) {
                     dVal3 = dVal4;
                     mapEntry2 = new ScanComponent4.Entry(num21, num22, num20, num13);
                  }
               }
            }
         }
      }

      return mapEntry2;
   }

   public static int computeInt(int i, int j, int k, int l, LongPredicate longPredicate) {
      return computeInt(i, j, k, l, 6, longPredicate);
   }

   public static int computeInt(int i, int j, int k, int l, int m, LongPredicate longPredicate) {
      int num = Math.max(2, Math.clamp(m, 3, 12) - 1);
      int num2 = 0;

      for (int num3 = Math.max(i - 10, k - num); num3 <= Math.min(i + 10, k + num); num3++) {
         for (int num4 = Math.max(j - 10, l - num); num4 <= Math.min(j + 10, l + num); num4++) {
            if (!longPredicate.test(computeLong(num3, num4))) {
               num2++;
            }
         }
      }

      return num2;
   }

   public static double[] compute(double[] ds) {
      int num = ds.length;
      Integer[] numObjArr = new Integer[num];

      for (int num2 = 0; num2 < num; num2++) {
         numObjArr[num2] = num2;
      }

      Arrays.sort(numObjArr, (integer, integer2) -> Double.compare(ds[integer], ds[integer2]));
      double[] dValArr = new double[num];
      int num3 = 0;

      while (num3 < num) {
         int num4 = num3;

         while (num4 + 1 < num && ds[numObjArr[num4 + 1]] == ds[numObjArr[num3]]) {
            num4++;
         }

         double dVal = (num3 + num4) / 2.0;

         for (int num5 = num3; num5 <= num4; num5++) {
            dValArr[numObjArr[num5]] = dVal;
         }

         num3 = num4 + 1;
      }

      return dValArr;
   }

   public static double computeDouble(double[] ds, double[] es) {
      int num = ds.length;
      double dVal = 0.0;
      double dVal2 = 0.0;

      for (int num2 = 0; num2 < num; num2++) {
         dVal += ds[num2];
         dVal2 += es[num2];
      }

      dVal /= num;
      dVal2 /= num;
      double dVal3 = 0.0;
      double dVal4 = 0.0;
      double dVal5 = 0.0;

      for (int num3 = 0; num3 < num; num3++) {
         double dVal6 = ds[num3] - dVal;
         double dVal7 = es[num3] - dVal2;
         dVal3 += dVal6 * dVal7;
         dVal4 += dVal6 * dVal6;
         dVal5 += dVal7 * dVal7;
      }

      return dVal4 != 0.0 && dVal5 != 0.0 ? dVal3 / Math.sqrt(dVal4 * dVal5) : 0.0;
   }

   public record Entry(int count, int countAlt, int countNext, int countMain) {

      public int countMainAlt() {
         return this.count;
      }

      public int getIntNext() {
         return this.countAlt;
      }

      public int getIntAlt() {
         return this.countNext;
      }

      public int getInt() {
         return this.countMain;
      }
   }

   public static final class Part {
      public int count;
      public int countAlt;
      public int countNext;
      public int countMain;
      public double value;
      public int countSub = -1;
      public boolean flag;
      public int countExtra;
      public int countCore;
      public boolean flagAlt;
      public boolean flagNext;
      public int countAux;
      public int count_8;
      public int count_9;
      public int count_10;

      public int getInt() {
         if (this.flagAlt) {
            return 100;
         }

         if (this.countExtra >= 5 && this.countSub >= 0) {
            double dVal = Math.clamp((this.countExtra - 5) / 4.0, 0.0, 1.0);
            double dVal2 = Math.clamp((6.0 - this.countSub) / 5.0, 0.0, 1.0);
            double dVal3 = Math.clamp((this.value - 0.55) / 0.3, 0.0, 1.0);
            double dVal4 = this.countCore * 0.08;
            double dVal5 = Math.clamp(0.55 * dVal2 + 0.45 * dVal3 + dVal4, 0.0, 1.0);
            double dVal6 = 30.0 + 69.0 * (0.45 * dVal + 0.55 * dVal5 * Math.min(1.0, 0.35 + dVal));
            if (this.flag && this.countCore < 3) {
               dVal6 = Math.min(dVal6, 88.0);
            }

            return (int)Math.min(99L, Math.round(dVal6));
         } else {
            return (int)Math.round(Math.min(this.countExtra, 5) * 30.0 / 5.0);
         }
      }

      public String getText() {
         if (this.flagAlt) {
            return null;
         } else if (this.countExtra < 6) {
            return "more signal";
         } else if (this.countSub < 0) {
            return "a tighter signal";
         } else if (this.flag) {
            return "perimeter sweep (" + this.countCore + "/4 sides)";
         } else {
            return this.countSub > 1 ? "one spot to stand out" : "a clearer signal";
         }
      }
   }

   public static final class Part2 {
      public int count;
      public int countAlt;
      public int countNext;
      public int countMain;
      public int countSub;
      public int countExtra;
      public int countCore;
      public double value;
      public boolean flag;
   }

   public static final class Part3 {
      public int count;
      public int countAlt;
      public int countNext;
      public double value;
      public int countMain;
      public boolean flag;
      public double valueAlt;
      public int countSub;
      public int countExtra;
      public int countCore;
      public int countAux;
   }
}
