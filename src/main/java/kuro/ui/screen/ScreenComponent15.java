package kuro.ui.screen;

public final class ScreenComponent15 {
   public static ScreenComponent15.Entry compute(int i, int j, int k, int l, int m, int n) {
      if (k >= 1 && l >= 0 && l < k) {
         int num = (k + 1) / 2;
         boolean flag = l >= num;
         int num2 = flag ? l - num : l;
         int num3 = num2 % 2;
         int num4 = num2 / 2;
         int num5 = (num + 1) / 2;
         byte byteVal = 14;
         int num6 = Math.max(18, (i - m * 4 - byteVal * 2 - 220) / 2);
         int num7 = flag ? i - num6 - m - num3 * (m + byteVal) : num6 + num3 * (m + byteVal);
         byte byteVal2 = 28;
         int num8 = Math.max(n + 30, (j - 112) / num5);
         return new ScreenComponent15.Entry(Math.clamp(num7, 0, Math.max(0, i - m)), byteVal2 + num4 * num8);
      } else {
         throw new IllegalArgumentException("Invalid orbit slot");
      }
   }

   public record Entry(int afR, int afS) {

      public int afSAlt() {
         return this.afR;
      }

      public int getInt() {
         return this.afS;
      }
   }
}
