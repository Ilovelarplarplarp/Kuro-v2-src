package kuro.core.net;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class NetComponent10 {
   public static final int COUNT = 16;
   public static final int COUNTAlt = 6;
   public static final int COUNTNext = 22;
   public static final int COUNTMain = 12;
   public static final int COUNTSub = 1;
   public static final int COUNTExtra = 4;
   public static final int COUNTCore = 8;
   public static final int COUNTAux = 3;
   public static final int COUNT_8 = 20;
   public static final int COUNT_9 = 4000;
   public static final double VALUE = 0.02;
   public static final double VALUEAlt = 0.6;
   public static final double VALUENext = 3000.0;
   public final double[] valueArray = new double[264];
   public final double[] valueArrayAlt = new double[12];
   public final double[] valueArrayNext = new double[12];
   public double value;
   public long longVal;
   public final double[] valueArrayMain = new double[6];
   public final long[] longValArray = new long[5];
   public final NetComponent6 ref = new NetComponent6();
   public double valueAlt = 0.5;
   public final double[][] valueArrayArray = new double[8][];
   public final int[] countArray = new int[8];
   public int count;
   public int countAlt = -1000;
   public final List<double[]> list = new ArrayList<>();
   public final List<Boolean> listAlt = new ArrayList<>();
   public static final int COUNT_10 = 5;

   public NetComponent10(Random random) {
      for (int num = 0; num < this.valueArray.length; num++) {
         this.valueArray[num] = (random.nextDouble() * 2.0 - 1.0) * 0.5;
      }
   }

   public void apply(double... ds) {
      for (int num = 0; num < 6; num++) {
         this.valueArrayMain[num] = num < ds.length ? computeDouble(ds[num]) : 0.0;
      }
   }

   public static int computeInt(double[] ds) {
      return (int)Math.max(0L, Math.min(4L, Math.round(ds[15] * 4.0)));
   }

   public static double computeDouble(long[] ls, int i) {
      double dVal = ls[i] + (i > 0 ? ls[i - 1] : 0L) * 0.5 + (i < 4 ? ls[i + 1] : 0L) * 0.5;
      return Math.min(1.0, dVal / 600.0);
   }

   public static double[] computeAlt(NetComponent14.Entry arg) {
      return compute(arg, null);
   }

   public static double[] compute(NetComponent14.Entry arg, double[] ds) {
      double[] dValArr = Arrays.copyOf(compute(arg), 22);
      if (ds != null) {
         System.arraycopy(ds, 0, dValArr, 16, 6);
      }

      return dValArr;
   }

   public static double[] compute(NetComponent14.Entry arg) {
      return new double[]{
         computeDouble(arg.value_10Alt() / 20.0),
         arg.getDoubleEx() * 2.0 - 1.0,
         arg.getDoubleSub() * 2.0 - 1.0,
         computeDouble((arg.getDoubleExt() - 3.0) / 1.5),
         computeDouble(arg.getDoubleExt() - arg.getDoubleMain()),
         computeDouble(arg.getDoubleAlt() / 0.4),
         computeDouble(arg.flagSubAlt()),
         computeDouble(arg.checkAlt()),
         computeDouble(arg.checkMain()),
         computeDouble(arg.check()),
         computeDouble(arg.checkNext()),
         arg.getDouble() * 2.0 - 1.0,
         arg.getDoubleCore() * 2.0 - 1.0,
         arg.getDoubleNext() * 2.0 - 1.0,
         arg.getDoubleExtra() * 2.0 - 1.0,
         computeDouble(arg.getDoubleAux() / 4.0)
      };
   }

   public static double computeDouble(boolean bl) {
      return bl ? 1.0 : -1.0;
   }

   public static double computeDouble(double d) {
      return Double.isNaN(d) ? 0.0 : Math.max(-1.0, Math.min(1.0, d));
   }

   public double computeDouble(NetComponent14.Entry arg) {
      return this.computeDouble(compute(arg, this.valueArrayMain), new double[12]);
   }

   public double computeDouble(double[] ds, double[] es) {
      double dVal = this.value;

      for (int num = 0; num < 12; num++) {
         double dVal2 = this.valueArrayAlt[num];

         for (int num2 = 0; num2 < 22; num2++) {
            dVal2 += this.valueArray[num * 22 + num2] * ds[num2];
         }

         es[num] = Math.tanh(dVal2);
         dVal += this.valueArrayNext[num] * es[num];
      }

      return 1.0 / (1.0 + Math.exp(-dVal));
   }

   public double computeDoubleAlt(NetComponent14.Entry arg) {
      if (this.longVal == 0L) {
         return 0.0;
      }

      double[] dValArr = compute(arg, this.valueArrayMain);
      return Math.max(-1.0, Math.min(1.0, (this.computeDouble(dValArr, new double[12]) - this.valueAlt) * 2.0))
         * 0.6
         * Math.min(1.0, this.longVal / 3000.0)
         * computeDouble(this.longValArray, computeInt(dValArr));
   }

   public long getLong() {
      return this.longVal;
   }

   public void apply(double[] ds, boolean bl) {
      double[] dValArr = new double[12];
      double dVal = this.computeDouble(ds, dValArr) - (bl ? 1.0 : 0.0);

      for (int num = 0; num < 12; num++) {
         double dVal2 = dVal * this.valueArrayNext[num] * (1.0 - dValArr[num] * dValArr[num]);
         this.valueArrayNext[num] = this.valueArrayNext[num] - 0.02 * dVal * dValArr[num];
         this.valueArrayAlt[num] = this.valueArrayAlt[num] - 0.02 * dVal2;

         for (int num2 = 0; num2 < 22; num2++) {
            this.valueArray[num * 22 + num2] = this.valueArray[num * 22 + num2] - 0.02 * dVal2 * ds[num2];
         }
      }

      this.value -= 0.02 * dVal;
      this.valueAlt = this.valueAlt + ((bl ? 1.0 : 0.0) - this.valueAlt) * 0.002;
      this.longValArray[computeInt(ds)]++;
      this.ref.apply(ds, 0, bl ? 1.0 : 0.0);
      this.longVal++;
   }

   public void apply(double[] ds, double d) {
      this.ref.flag = true;
      this.apply(ds, d > 0.5);
      this.ref.flag = false;
   }

   public void apply(NetComponent14.Entry arg, int i) {
      if (!(arg.getDoubleExt() > 4.5) && i - this.countAlt >= 4) {
         this.countAlt = i;
         this.valueArrayArray[this.count] = compute(arg, this.valueArrayMain);
         this.countArray[this.count] = i;
         this.count = (this.count + 1) % 8;
      }
   }

   public void apply(boolean bl, int i) {
      for (int num = 0; num < 8; num++) {
         if (this.valueArrayArray[num] != null) {
            int num2 = i - this.countArray[num];
            if (num2 >= 3 && num2 <= 20) {
               this.apply(this.valueArrayArray[num], bl);
               if (this.list.size() < 4000) {
                  this.list.add(this.valueArrayArray[num]);
                  this.listAlt.add(bl);
               }
            }

            if (num2 >= 3) {
               this.valueArrayArray[num] = null;
            }
         }
      }
   }

   public void apply(boolean bl) {
      if (bl) {
         for (int num = 0; num < this.list.size(); num++) {
            this.apply(this.list.get(num), this.listAlt.get(num));
         }
      }

      this.list.clear();
      this.listAlt.clear();
      Arrays.fill(this.valueArrayArray, null);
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
         dataOut.writeLong(this.longVal);

         for (double dVal : this.valueArray) {
            dataOut.writeDouble(dVal);
         }

         for (double dVal2 : this.valueArrayAlt) {
            dataOut.writeDouble(dVal2);
         }

         for (double dVal3 : this.valueArrayNext) {
            dataOut.writeDouble(dVal3);
         }

         dataOut.writeDouble(this.value);
         dataOut.writeDouble(this.valueAlt);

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
         if (dataIn.readInt() != 1 || dataIn.readInt() != 22 || dataIn.readInt() != 12) {
            return false;
         }

         long longVal2 = dataIn.readLong();
         double[] dValArr = new double[this.valueArray.length];
         double[] dValArr2 = new double[12];
         double[] dValArr3 = new double[12];

         for (int num = 0; num < dValArr.length; num++) {
            dValArr[num] = dataIn.readDouble();
         }

         for (int num2 = 0; num2 < 12; num2++) {
            dValArr2[num2] = dataIn.readDouble();
         }

         for (int num3 = 0; num3 < 12; num3++) {
            dValArr3[num3] = dataIn.readDouble();
         }

         double dVal = dataIn.readDouble();
         double dVal2 = dataIn.readDouble();
         long[] longValArr = new long[5];

         try {
            for (int num4 = 0; num4 < 5; num4++) {
               longValArr[num4] = Math.max(0L, dataIn.readLong());
            }
         } catch (EOFException eOFException) {
            longValArr = new long[5];
         }

         for (double dVal3 : dValArr) {
            if (!Double.isFinite(dVal3)) {
               return false;
            }
         }

         for (double dVal4 : dValArr3) {
            if (!Double.isFinite(dVal4)) {
               return false;
            }
         }

         if (!Double.isFinite(dVal) || !(dVal2 >= 0.0) || !(dVal2 <= 1.0) || longVal2 < 0L) {
            return false;
         }

         System.arraycopy(dValArr, 0, this.valueArray, 0, dValArr.length);
         System.arraycopy(dValArr2, 0, this.valueArrayAlt, 0, 12);
         System.arraycopy(dValArr3, 0, this.valueArrayNext, 0, 12);
         this.value = dVal;
         this.valueAlt = dVal2;
         System.arraycopy(longValArr, 0, this.longValArray, 0, 5);
         this.longVal = longVal2;
         return true;
      } catch (IOException ioErr) {
         return false;
      }
   }
}
