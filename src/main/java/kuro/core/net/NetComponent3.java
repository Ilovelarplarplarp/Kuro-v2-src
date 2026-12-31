package kuro.core.net;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Random;

public final class NetComponent3 {
   public static final int COUNT = 22;
   public static final int COUNTAlt = 12;
   public static final int COUNTNext = 1;
   public static final int COUNTMain = 8;
   public static final int COUNTSub = 40;
   public static final double VALUE = 0.02;
   public static final double VALUEAlt = 0.25;
   public static final double VALUENext = 2000.0;
   public static final double VALUEMain = 0.08;
   public final int count;
   public final Random random;
   public final double[] valueArray = new double[264];
   public final double[] valueArrayAlt = new double[12];
   public final double[] valueArrayNext;
   public final double[] valueArrayMain;
   public long longVal;
   public final long[] longValArray = new long[5];
   public final NetComponent6 ref = new NetComponent6();
   public final double[] valueArraySub = new double[6];
   public final double[][] valueArrayArray = new double[8][];
   public final int[] countArray = new int[8];
   public final int[] countArrayAlt = new int[8];
   public final int[] countArrayNext = new int[8];
   public int countAlt;

   public NetComponent3(int i, Random random) {
      this.count = i;
      this.random = random;
      this.valueArrayNext = new double[i * 12];
      this.valueArrayMain = new double[i];

      for (int num = 0; num < this.valueArray.length; num++) {
         this.valueArray[num] = (random.nextDouble() * 2.0 - 1.0) * 0.5;
      }
   }

   public void apply(double... ds) {
      for (int num = 0; num < this.valueArraySub.length; num++) {
         this.valueArraySub[num] = num < ds.length && !Double.isNaN(ds[num]) ? Math.max(-1.0, Math.min(1.0, ds[num])) : 0.0;
      }
   }

   public double[] compute(double[] ds, double[] es) {
      for (int num = 0; num < 12; num++) {
         double dVal = this.valueArrayAlt[num];

         for (int num2 = 0; num2 < 22; num2++) {
            dVal += this.valueArray[num * 22 + num2] * ds[num2];
         }

         es[num] = Math.tanh(dVal);
      }

      double[] dValArr = new double[this.count];

      for (int num3 = 0; num3 < this.count; num3++) {
         dValArr[num3] = this.valueArrayMain[num3];

         for (int num4 = 0; num4 < 12; num4++) {
            dValArr[num3] += this.valueArrayNext[num3 * 12 + num4] * es[num4];
         }
      }

      return dValArr;
   }

   public double[] compute(NetComponent14.Entry arg) {
      return this.compute(NetComponent10.compute(arg, this.valueArraySub), new double[12]);
   }

   public int computeInt(NetComponent14.Entry arg, int i, boolean[] bls, double d, boolean bl, int j, int k) {
      double[] dValArr = NetComponent10.compute(arg, this.valueArraySub);
      double[] dValArr2 = this.compute(dValArr, new double[12]);
      double dVal = Math.min(1.0, this.longVal / 2000.0) * NetComponent10.computeDouble(this.longValArray, NetComponent10.computeInt(dValArr));
      double[] dValArr3 = new double[this.count];
      int num = i;
      int num2 = 0;

      for (int num3 = 0; num3 < this.count; num3++) {
         dValArr3[num3] = dValArr2[num3] * dVal + (num3 == i ? 0.25 : 0.0);
         if (bls[num3] && num3 != i) {
            num2++;
         }

         if (bls[num3] && dValArr3[num3] > dValArr3[num]) {
            num = num3;
         }
      }

      int num4 = num;
      if (bl) {
         double dVal2 = 0.0;
         double[] dValArr4 = new double[this.count];

         for (int num5 = 0; num5 < this.count; num5++) {
            if (bls[num5]) {
               dVal2 += dValArr4[num5] = Math.exp((dValArr3[num5] - dValArr3[num]) / 0.08);
            }
         }

         double dVal3 = this.random.nextDouble() * dVal2;

         for (int num6 = 0; num6 < this.count; num6++) {
            if (bls[num6]) {
               num4 = num6;
               if ((dVal3 -= dValArr4[num6]) <= 0.0) {
                  break;
               }
            }
         }
      } else if (num2 > 0 && d > 0.0 && this.random.nextDouble() < d) {
         int num7 = this.random.nextInt(num2);

         for (int num8 = 0; num8 < this.count; num8++) {
            if (bls[num8] && num8 != i && num7-- == 0) {
               num4 = num8;
            }
         }
      }

      this.valueArrayArray[this.countAlt] = dValArr;
      this.countArray[this.countAlt] = num4;
      this.countArrayAlt[this.countAlt] = j;
      this.countArrayNext[this.countAlt] = k;
      this.countAlt = (this.countAlt + 1) % 8;
      return num4;
   }

   public void apply(int i, int j) {
      for (int num = 0; num < 8; num++) {
         if (this.valueArrayArray[num] != null && i - this.countArrayAlt[num] >= 40) {
            this.apply(this.valueArrayArray[num], this.countArray[num], Math.max(-1.0, Math.min(1.0, (j - this.countArrayNext[num]) / 2.0)));
            this.valueArrayArray[num] = null;
         }
      }
   }

   public void update() {
      Arrays.fill(this.valueArrayArray, null);
   }

   public void apply(double[] ds, int i, double d) {
      double[] dValArr = new double[12];
      double dVal = this.compute(ds, dValArr)[i] - d;

      for (int num = 0; num < 12; num++) {
         double dVal2 = dVal * this.valueArrayNext[i * 12 + num] * (1.0 - dValArr[num] * dValArr[num]);
         this.valueArrayNext[i * 12 + num] = this.valueArrayNext[i * 12 + num] - 0.02 * dVal * dValArr[num];
         this.valueArrayAlt[num] = this.valueArrayAlt[num] - 0.02 * dVal2;

         for (int num2 = 0; num2 < 22; num2++) {
            this.valueArray[num * 22 + num2] = this.valueArray[num * 22 + num2] - 0.02 * dVal2 * ds[num2];
         }
      }

      this.valueArrayMain[i] = this.valueArrayMain[i] - 0.02 * dVal;
      this.longValArray[NetComponent10.computeInt(ds)]++;
      this.ref.apply(ds, i, d);
      this.longVal++;
   }

   public void applyAlt(double[] ds, int i, double d) {
      if (i >= 0 && i < this.count) {
         this.ref.flag = true;
         this.apply(ds, i, Math.max(-1.0, Math.min(1.0, d)));
         this.ref.flag = false;
      }
   }

   public long getLong() {
      return this.longVal;
   }

   public void apply(Path path) throws IOException {
      if (path.getParent() != null) {
         Files.createDirectories(path.getParent());
      }

      Path filePath = path.resolveSibling(path.getFileName() + ".tmp");

      try (DataOutputStream dataOut = new DataOutputStream(Files.newOutputStream(filePath))) {
         dataOut.writeInt(1);
         dataOut.writeInt(22);
         dataOut.writeInt(12);
         dataOut.writeInt(this.count);
         dataOut.writeLong(this.longVal);

         for (double[] dValArr : new double[][]{this.valueArray, this.valueArrayAlt, this.valueArrayNext, this.valueArrayMain}) {
            for (double dVal : dValArr) {
               dataOut.writeDouble(dVal);
            }
         }

         for (long longVal2 : this.longValArray) {
            dataOut.writeLong(longVal2);
         }
      }

      Files.move(filePath, path, StandardCopyOption.REPLACE_EXISTING);
      this.ref.apply(path);
   }

   public boolean matches(Path path) {
      if (!Files.isRegularFile(path)) {
         return false;
      }

      try (DataInputStream dataIn = new DataInputStream(Files.newInputStream(path))) {
         if (dataIn.readInt() != 1 || dataIn.readInt() != 22 || dataIn.readInt() != 12 || dataIn.readInt() != this.count) {
            return false;
         }

         long longVal2 = dataIn.readLong();
         double[][] dValArr = new double[][]{new double[this.valueArray.length], new double[12], new double[this.valueArrayNext.length], new double[this.count]};

         for (double[] dValArr2 : dValArr) {
            for (int num = 0; num < dValArr2.length; num++) {
               if (!Double.isFinite(dValArr2[num] = dataIn.readDouble())) {
                  return false;
               }
            }
         }

         if (longVal2 < 0L) {
            return false;
         }

         long[] longValArr = new long[this.longValArray.length];

         try {
            for (int num2 = 0; num2 < longValArr.length; num2++) {
               longValArr[num2] = Math.max(0L, dataIn.readLong());
            }
         } catch (EOFException eOFException) {
            longValArr = new long[this.longValArray.length];
         }

         System.arraycopy(longValArr, 0, this.longValArray, 0, longValArr.length);
         System.arraycopy(dValArr[0], 0, this.valueArray, 0, this.valueArray.length);
         System.arraycopy(dValArr[1], 0, this.valueArrayAlt, 0, 12);
         System.arraycopy(dValArr[2], 0, this.valueArrayNext, 0, this.valueArrayNext.length);
         System.arraycopy(dValArr[3], 0, this.valueArrayMain, 0, this.count);
         this.longVal = longVal2;
         return true;
      } catch (IOException ioErr) {
         return false;
      }
   }
}
