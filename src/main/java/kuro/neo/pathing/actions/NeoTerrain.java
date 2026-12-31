package kuro.neo.pathing.actions;

import java.util.Arrays;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NeoTerrain {
   @NotNull
   public static final NeoTerrain.Companion REF = new NeoTerrain.Companion();
   public final int count;
   public final int countAlt;
   public final int countNext;
   public final int countMain;
   public final int countSub;
   public final int countExtra;
   @NotNull
   public final byte[] byteValArray;
   public final int countCore;
   @NotNull
   public int[] countArray;
   public static final byte BYTEVAL = 0;
   public static final byte BYTEVALAlt = 1;
   public static final byte BYTEVALNext = 2;

   public NeoTerrain(int i, int j, int k, int l, int m, int n, @NotNull byte[] bs) {
      super();
      Intrinsics.checkNotNullParameter(bs, "");
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
      this.countMain = l;
      this.countSub = m;
      this.countExtra = n;
      this.byteValArray = bs;
      this.countCore = Arrays.hashCode(this.byteValArray);
      int[] numArr = new int[this.countMain * this.countSub];
      int[] numArr2 = numArr;
      NeoTerrain neoTerrain = this;
      boolean flag = false;
      int num = 0;

      for (int num2 = this.countExtra; num < num2; num++) {
         int num3 = 0;

         for (int num4 = this.countSub; num3 < num4; num3++) {
            int num5 = 0;

            for (int num6 = this.countMain; num5 < num6; num5++) {
               if (this.byteValArray[(num * this.countSub + num3) * this.countMain + num5] != 0) {
                  numArr2[num3 * this.countMain + num5] = numArr2[num3 * this.countMain + num5] | 1 << num;
               }
            }
         }
      }

      neoTerrain.countArray = numArr;
   }

   public final int getIntNext() {
      return this.count;
   }

   public final int getIntExtra() {
      return this.countAlt;
   }

   public final int getIntSub() {
      return this.countNext;
   }

   public final int getIntMain() {
      return this.countMain;
   }

   public final int getIntAlt() {
      return this.countSub;
   }

   public final int getInt() {
      return this.countExtra;
   }

   public final boolean matches(int i, int j, int k, int l) {
      int num = i - this.count;
      int num2 = j - this.countAlt;
      if (num >= 0 && num < this.countMain && num2 >= 0 && num2 < this.countSub) {
         int num3 = k - this.countNext;
         int num4 = l - this.countNext;
         if (num3 >= 0 && num4 < this.countExtra) {
            int num5 = -1 >>> 31 - num4 + num3 << num3;
            return (this.countArray[num2 * this.countMain + num] & num5) != 0;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   public final byte compute(int i, int j, int k) {
      int num = i - this.count;
      int num2 = j - this.countAlt;
      int num3 = k - this.countNext;
      return num >= 0 && num < this.countMain && num2 >= 0 && num2 < this.countSub && num3 >= 0 && num3 < this.countExtra
         ? this.byteValArray[(num3 * this.countSub + num2) * this.countMain + num]
         : 2;
   }

   @Override
   public boolean equals(@Nullable Object object) {
      return object instanceof NeoTerrain
         && ((NeoTerrain)object).countCore == this.countCore
         && ((NeoTerrain)object).count == this.count
         && ((NeoTerrain)object).countAlt == this.countAlt
         && ((NeoTerrain)object).countNext == this.countNext
         && ((NeoTerrain)object).countMain == this.countMain
         && ((NeoTerrain)object).countSub == this.countSub
         && ((NeoTerrain)object).countExtra == this.countExtra
         && Arrays.equals(((NeoTerrain)object).byteValArray, this.byteValArray);
   }

   @Override
   public int hashCode() {
      return this.countCore;
   }

   @NotNull
   @Override
   public String toString() {
      return "NeoTerrain(" + this.countMain + "x" + this.countSub + "x" + this.countExtra + ")";
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final NeoTerrain compute(
         int i, int j, int k, int l, int m, int n, @NotNull Function3<? super Integer, ? super Integer, ? super Integer, Byte> function3
      ) {
         Intrinsics.checkNotNullParameter(function3, "");
         byte[] byteValArr = new byte[l * m * n];

         for (int num = 0; num < n; num++) {
            for (int num2 = 0; num2 < m; num2++) {
               for (int num3 = 0; num3 < l; num3++) {
                  byteValArr[(num * m + num2) * l + num3] = ((Number)function3.invoke(i + num3, j + num2, k + num)).byteValue();
               }
            }
         }

         return new NeoTerrain(i, j, k, l, m, n, byteValArr);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
