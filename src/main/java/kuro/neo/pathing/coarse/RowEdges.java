package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntArrays;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RowEdges {
   @NotNull
   public static final RowEdges.Companion REF = new RowEdges.Companion();
   @NotNull
   public final short[] shortValArray;
   @Nullable
   public final short[] shortValArrayAlt;
   @Nullable
   public final short[] shortValArrayNext;
   public final long longVal;
   public final int count;
   @NotNull
   public final long[] longValArray;
   @NotNull
   public final int[] countArray;
   @NotNull
   public final double[] valueArray;
   @Nullable
   public Int2DoubleOpenHashMap int2DoubleOpenHashMap;
   public boolean flag;
   public final int countAlt;
   @NotNull
   public static final RowEdges REFAlt = new RowEdges(new short[0], null, null, 0L, 0, new long[0], new int[0], new double[0]);
   public static final int COUNT = 0;
   public static final int COUNTAlt = 1;
   public static final int COUNTNext = 2;
   public static final int COUNTMain = 3;
   public static final int COUNTSub = 4;
   @NotNull
   public static final int[] COUNTARRAY;
   public static final int COUNTExtra = 160;
   public static final int COUNTCore = 12;

   public RowEdges(short[] ss, short[] ts, short[] us, long l, int i, long[] ls, int[] is, double[] ds) {
      this.shortValArray = ss;
      this.shortValArrayAlt = ts;
      this.shortValArrayNext = us;
      this.longVal = l;
      this.count = i;
      this.longValArray = ls;
      this.countArray = is;
      this.valueArray = ds;
      this.countAlt = 160
         + this.shortValArray.length * 2
         + (this.shortValArrayAlt != null ? this.shortValArrayAlt.length : 0) * 2
         + (this.shortValArrayNext != null ? this.shortValArrayNext.length : 0) * 2
         + this.longValArray.length * 8
         + this.countArray.length * 12;
   }

   public final boolean check() {
      return this.flag;
   }

   public final void apply(boolean bl) {
      this.flag = bl;
   }

   public final int getInt() {
      return this.shortValArray.length;
   }

   public final int getIntAlt() {
      return this.countAlt;
   }

   public final int computeIntSub(int i) {
      return this.shortValArray[i] & 65535;
   }

   public final int computeIntMain(int i) {
      int num;
      if (this.shortValArrayAlt != null) {
         short[] shortValArr = this.shortValArrayAlt;
         boolean flag2 = false;
         num = shortValArr[i] & '\uffff';
      } else {
         num = i;
      }

      return num;
   }

   public final int computeIntAlt(int i) {
      short[] shortValArr = this.shortValArrayNext;
      Intrinsics.checkNotNull(this.shortValArrayNext);
      return shortValArr[i] & 65535;
   }

   public final int computeInt(int i) {
      long longVal2 = 1L << i;
      return (this.longVal & longVal2) == 0L ? -1 : Long.bitCount(this.longVal & longVal2 - 1L);
   }

   public final long computeLongNext(int i) {
      return this.computeLong(i, 0);
   }

   public final long computeLongMain(int i) {
      return this.computeLong(i, 1);
   }

   public final long computeLong(int i) {
      return this.computeLong(i, 2);
   }

   public final long computeLongAlt(int i) {
      return this.computeLong(i, 3);
   }

   public final boolean matches(int i, int j) {
      return this.matches(i, 0, j);
   }

   public final boolean matchesAlt(int i, int j) {
      return this.matches(i, 1, j);
   }

   public final boolean matchesNext(int i, int j) {
      return this.matches(i, 2, j);
   }

   public final boolean matchesMain(int i, int j) {
      return this.matches(i, 3, j);
   }

   public final double computeDouble(int i, int j) {
      int num = REF.computeInt(i, j);
      int num2 = Arrays.binarySearch(this.countArray, num);
      double dVal;
      if (num2 >= 0) {
         dVal = this.valueArray[num2];
      } else {
         Int2DoubleOpenHashMap int2DoubleOpenHashMap2 = this.int2DoubleOpenHashMap;
         Intrinsics.checkNotNull(this.int2DoubleOpenHashMap);
         dVal = int2DoubleOpenHashMap2.get(num);
      }

      return dVal;
   }

   public final int computeIntNext(int i) {
      int num = REF.computeInt(i, 0);
      int num2 = 0;
      int num3 = this.countArray.length;

      while (num2 < num3) {
         int num4 = num2 + num3 >>> 1;
         if (this.countArray[num4] < num) {
            num2 = num4 + 1;
         } else {
            num3 = num4;
         }
      }

      return num2;
   }

   public final double computeDouble(int i, int j, int k) {
      int num = REF.computeInt(i, j);
      int num2 = Arrays.binarySearch(this.countArray, k, Math.min(k + 64, this.countArray.length), num);
      double dVal;
      if (num2 >= 0) {
         dVal = this.valueArray[num2];
      } else {
         Int2DoubleOpenHashMap int2DoubleOpenHashMap2 = this.int2DoubleOpenHashMap;
         Intrinsics.checkNotNull(this.int2DoubleOpenHashMap);
         dVal = int2DoubleOpenHashMap2.get(num);
      }

      return dVal;
   }

   public final void apply(int i, int j, boolean bl, boolean bl2, double d) {
      int num = this.computeInt(j);
      if (num >= 0) {
         this.apply(i, num);
         if (bl) {
            this.apply(i, 0, num);
            if (bl2) {
               this.apply(i, 1, num);
            }

            if (!Double.isNaN(d)) {
               this.apply(i, 2, num);
               Int2DoubleOpenHashMap int2DoubleOpenHashMap2 = this.int2DoubleOpenHashMap;
               if (this.int2DoubleOpenHashMap == null) {
                  Int2DoubleOpenHashMap int2DoubleOpenHashMap3 = new Int2DoubleOpenHashMap();
                  Int2DoubleOpenHashMap int2DoubleOpenHashMap4 = int2DoubleOpenHashMap3;
                  boolean flag2 = false;
                  this.int2DoubleOpenHashMap = int2DoubleOpenHashMap4;
                  int2DoubleOpenHashMap2 = int2DoubleOpenHashMap3;
               }

               int2DoubleOpenHashMap2.put(REF.computeInt(this.computeIntSub(i), j), d);
            }
         }
      }
   }

   public final int computeInt(int i, @NotNull int[] is) {
      Intrinsics.checkNotNullParameter(is, "");
      int num = 0;
      int num2 = this.shortValArray.length - 1;
      int num3 = is[i];

      while (num <= num2) {
         int num4 = num + num2 >>> 1;
         int num5 = is[this.computeIntSub(num4)];
         if (num5 < num3) {
            num = num4 + 1;
         } else {
            if (num5 <= num3) {
               return num4;
            }

            num2 = num4 - 1;
         }
      }

      return -1;
   }

   public final int computeInt(int i, int j) {
      return (i << 2) + j << this.count;
   }

   public final long computeLong(int i, int j) {
      int num = this.computeInt(i, j);
      long longVal2 = this.longValArray[num >>> 6];
      long longVal3 = this.count == 6 ? longVal2 : longVal2 >>> (num & 63) & (1L << (1 << this.count)) - 1L;
      return longVal3 != 0L && this.longVal != -1L ? Long.expand(longVal3, this.longVal) : longVal3;
   }

   public final boolean matches(int i, int j, int k) {
      if (k < 0) {
         return false;
      }

      int num = this.computeInt(i, j) + k;
      return (this.longValArray[num >>> 6] & 1L << (num & 63)) != 0L;
   }

   public final void apply(int i, int j, int k) {
      int num = this.computeInt(i, j) + k;
      this.longValArray[num >>> 6] = this.longValArray[num >>> 6] | 1L << (num & 63);
   }

   public final void apply(int i, int j) {
      int num = this.computeInt(i, 3) + j;
      this.longValArray[num >>> 6] = this.longValArray[num >>> 6] & ~(1L << (num & 63));
   }

   public RowEdges(short[] ss, short[] ts, short[] us, long l, int i, long[] ls, int[] is, double[] ds, DefaultConstructorMarker defaultConstructorMarker) {
      this(ss, ts, us, l, i, ls, is, ds);
   }

   static {
      int num = 0;
      int[] numArr = new int[65];

      while (num < 65) {
         int num2 = num;
         numArr[num2] = num2 <= 1 ? 0 : 32 - Integer.numberOfLeadingZeros(num2 - 1);
         num++;
      }

      COUNTARRAY = numArr;
   }

   public static final class Builder {
      @NotNull
      public final IntArrayList intArrayList = new IntArrayList();
      @NotNull
      public final LongArrayList longArrayList = new LongArrayList();
      @NotNull
      public final IntArrayList intArrayListAlt = new IntArrayList();
      @NotNull
      public final DoubleArrayList doubleArrayList = new DoubleArrayList();

      public final void apply(int i, int j, double d) {
         this.intArrayListAlt.add(RowEdges.REF.computeInt(i, j));
         this.doubleArrayList.add(d);
      }

      public final void apply(int i, long l, long m, long n, long o) {
         this.intArrayList.add(i);
         this.longArrayList.add(l);
         this.longArrayList.add(m);
         this.longArrayList.add(n);
         this.longArrayList.add(o);
      }

      public static void apply(RowEdges.Builder arg, int i, long l, long m, long n, long o, int j, Object object) {
         if ((j & 16) != 0) {
            o = 0L;
         }

         arg.apply(i, l, m, n, o);
      }

      @NotNull
      public final RowEdges compute(@Nullable TemplateGroups arg) {
         if (this.intArrayList.isEmpty()) {
            return RowEdges.REF.get();
         }

         int num = 0;
         int num2 = this.intArrayList.size();
         int[] numArr = new int[num2];

         while (num < num2) {
            int num3 = num;
            numArr[num3] = num3;
            num++;
         }

         int[] numArr2 = numArr;
         int[] numArr3 = arg != null ? arg.getSub() : null;
         if (numArr3 != null) {
            IntArrays.quickSort(numArr2, (a, b) -> computeInt(numArr3, this, a, b));
         }

         int num4 = 0;
         int num5 = this.intArrayListAlt.size();
         int[] numArr4 = new int[num5];

         while (num4 < num5) {
            int num6 = num4;
            numArr4[num6] = num6;
            num4++;
         }

         int[] numArr5 = numArr4;
         IntArrays.quickSort(numArr5, (a, b) -> computeInt(this, a, b));
         long longVal2 = 0L;
         int num7 = 0;

         for (int num8 = this.longArrayList.size(); num7 < num8; num7++) {
            longVal2 |= this.longArrayList.getLong(num7);
         }

         int num9 = RowEdges.COUNTARRAY[Long.bitCount(longVal2)];
         long[] longValArr = new long[(numArr2.length << 2 << num9) + 63 >>> 6];
         int num10 = 0;

         for (int num11 = numArr2.length; num10 < num11; num10++) {
            for (int num12 = 0; num12 < 4; num12++) {
               long longVal3 = this.longArrayList.getLong(numArr2[num10] * 4 + num12);
               if (longVal3 != 0L) {
                  long longVal4 = longVal2 == -1L ? longVal3 : Long.compress(longVal3, longVal2);
                  int num13 = (num10 << 2) + num12 << num9;
                  longValArr[num13 >>> 6] = longValArr[num13 >>> 6] | longVal4 << (num13 & 63);
               }
            }
         }

         int num14 = 0;
         int num15 = numArr2.length;
         short[] shortValArr = new short[num15];

         while (num14 < num15) {
            int num16 = num14;
            shortValArr[num16] = (short)this.intArrayList.getInt(numArr2[num16]);
            num14++;
         }

         short[] shortValArr2 = shortValArr;
         short[] shortValArr3;
         if (numArr3 == null) {
            shortValArr3 = null;
         } else {
            int num17 = 0;
            int num18 = numArr2.length;
            int[] numArr6 = new int[num18];

            while (num17 < num18) {
               int num19 = num17;
               numArr6[num19] = num19;
               num17++;
            }

            int[] numArr7 = numArr6;
            final int[] var64_ref = numArr3;
            IntArrays.quickSort(numArr7, (a, b) -> computeInt(this, a, b));
            int num20 = 0;
            num18 = numArr2.length;
            short[] shortValArr4 = new short[num18];

            while (num20 < num18) {
               int num21 = num20;
               shortValArr4[num21] = (short)numArr7[num21];
               num20++;
            }

            shortValArr3 = shortValArr4;
         }

         short[] shortValArr5 = shortValArr3;
         if (arg == null) {
            shortValArr3 = null;
         } else {
            shortValArr = new short[arg.getInt() + 1];
            short[] shortValArr6 = shortValArr;
            boolean flag2 = false;
            int num22 = 0;
            int num23 = 0;

            for (int num24 = shortValArr6.length; num23 < num24; num23++) {
               while (num22 < shortValArr2.length) {
                  int num25 = arg.getExtra()[shortValArr2[num22] & 65535];
                  if (0 <= num25 ? num25 >= num23 : true) {
                     break;
                  }

                  num22++;
               }

               shortValArr6[num23] = (short)num22;
            }

            shortValArr3 = shortValArr;
         }

         short[] shortValArr7 = shortValArr3;
         int num26 = 0;
         int num27 = numArr5.length;
         int[] numArr8 = new int[num27];
         long[] longValArr2 = longValArr;
         int num28 = num9;
         long longVal5 = longVal2;
         short[] shortValArr8 = shortValArr7;
         short[] shortValArr9 = shortValArr5;
         short[] shortValArr10 = shortValArr2;

         while (num26 < num27) {
            int num29 = num26;
            numArr8[num29] = this.intArrayListAlt.getInt(numArr5[num29]);
            num26++;
         }

         int num30 = 0;
         num27 = numArr5.length;
         double[] dValArr = new double[num27];
         int[] numArr9 = numArr8;
         longValArr2 = longValArr2;
         num28 = num28;
         longVal5 = longVal5;
         shortValArr8 = shortValArr8;
         shortValArr9 = shortValArr9;
         shortValArr10 = shortValArr10;

         while (num30 < num27) {
            int num31 = num30;
            dValArr[num31] = this.doubleArrayList.getDouble(numArr5[num31]);
            num30++;
         }

         Object obj = null;
         double[] dValArr2 = dValArr;
         int[] numArr10 = numArr9;
         long[] longValArr3 = longValArr2;
         int num32 = num28;
         long longVal6 = longVal5;
         short[] shortValArr11 = shortValArr8;
         short[] shortValArr12 = shortValArr9;
         short[] shortValArr13 = shortValArr10;
         return new RowEdges(shortValArr13, shortValArr12, shortValArr11, longVal6, num32, longValArr3, numArr10, dValArr2, (DefaultConstructorMarker)obj);
      }

      public static RowEdges compute(RowEdges.Builder arg, TemplateGroups arg2, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = null;
         }

         return arg.compute(arg2);
      }

      public static final int computeInt(int[] is, RowEdges.Builder arg, int i, int j) {
         return Intrinsics.compare(is[arg.intArrayList.getInt(i)], is[arg.intArrayList.getInt(j)]);
      }

      public static final int computeInt(RowEdges.Builder arg, int i, int j) {
         return Intrinsics.compare(arg.intArrayListAlt.getInt(i), arg.intArrayListAlt.getInt(j));
      }

      public static final int computeInt(short[] ss, int i, int j) {
         return Intrinsics.compare(ss[i] & 65535, ss[j] & 65535);
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final RowEdges get() {
         return RowEdges.REFAlt;
      }

      public final int computeInt(int i, int j) {
         return i << 6 | j;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
