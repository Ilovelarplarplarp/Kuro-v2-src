package kuro.ui.screen;

public final class ScreenComponent4 {
   public static ScreenComponent4.Entry compute(int i, int j, int k, int l, int m) {
      if (k >= 1 && l >= 0 && l < k) {
         byte byteVal = 12;
         int num = (i - k * m - (k - 1) * byteVal) / 2;
         return new ScreenComponent4.Entry(num + l * (m + byteVal), (int)(j * 0.22F));
      } else {
         throw new IllegalArgumentException("Invalid column");
      }
   }

   public record Entry(int aaw, int aax) {

      public int aaxAlt() {
         return this.aaw;
      }

      public int getInt() {
         return this.aax;
      }
   }
}
