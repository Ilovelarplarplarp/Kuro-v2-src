package kuro.core.scan;

public final class ScanComponent2 {
   public static int[] compute(int i, int j, int k, int l, int[] is, int[] js, int[] ks, int m, int n) {
      int num = k + 1;
      int[] numArr = new int[num * (l + 1)];

      for (int num2 = 0; num2 < m; num2++) {
         int num3 = Math.max(0, is[num2] - n - i);
         int num4 = Math.min(k - 1, is[num2] + n - i);
         int num5 = Math.max(0, js[num2] - n - j);
         int num6 = Math.min(l - 1, js[num2] + n - j);
         if (num3 <= num4 && num5 <= num6) {
            int num7 = ks[num2];
            numArr[num3 + num5 * num] = numArr[num3 + num5 * num] + num7;
            numArr[num4 + 1 + num5 * num] = numArr[num4 + 1 + num5 * num] - num7;
            numArr[num3 + (num6 + 1) * num] = numArr[num3 + (num6 + 1) * num] - num7;
            numArr[num4 + 1 + (num6 + 1) * num] = numArr[num4 + 1 + (num6 + 1) * num] + num7;
         }
      }

      int[] numArr2 = new int[k * l];

      for (int num8 = 0; num8 < l; num8++) {
         for (int num9 = 0; num9 < k; num9++) {
            int num10 = num9 + num8 * num;
            if (num9 > 0) {
               numArr[num10] += numArr[num10 - 1];
            }

            if (num8 > 0) {
               numArr[num10] += numArr[num10 - num];
            }

            if (num9 > 0 && num8 > 0) {
               numArr[num10] -= numArr[num10 - 1 - num];
            }

            numArr2[num9 + num8 * k] = numArr[num10];
         }
      }

      return numArr2;
   }

   public static boolean matches(int i, int j, int k, int l, int m, int n, int o) {
      return m + o >= i && m - o <= i + k - 1 && n + o >= j && n - o <= j + l - 1;
   }
}
