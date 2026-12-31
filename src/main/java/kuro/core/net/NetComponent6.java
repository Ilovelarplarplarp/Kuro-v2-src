package kuro.core.net;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class NetComponent6 {
   public static final int COUNT = 93;
   public static final long LONGVAL = 67108864L;
   public final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
   public boolean flag;

   public void apply(double[] ds, int i, double d) {
      if (!this.flag && this.byteArrayOutputStream.size() <= 8388608) {
         ByteBuffer byteBuffer = ByteBuffer.allocate(93);

         for (double dVal : ds) {
            byteBuffer.putFloat((float)dVal);
         }

         byteBuffer.put((byte)i).putFloat((float)d);
         this.byteArrayOutputStream.write(byteBuffer.array(), 0, 93);
      }
   }

   public void apply(Path path) throws IOException {
      if (this.byteArrayOutputStream.size() != 0) {
         Path filePath = computePath(path);
         if (!Files.exists(filePath) || Files.size(filePath) < 67108864L) {
            Files.write(filePath, this.byteArrayOutputStream.toByteArray(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         }

         this.byteArrayOutputStream.reset();
      }
   }

   public static Path computePath(Path path) {
      return path.resolveSibling(path.getFileName() + ".samples");
   }

   public static void apply(Path path, int i, NetComponent6.Contract arg) throws IOException {
      if (Files.isRegularFile(path)) {
         byte[] byteValArr = Files.readAllBytes(path);
         int num = byteValArr.length / 93;
         ByteBuffer byteBuffer = ByteBuffer.wrap(byteValArr);

         for (int num2 = Math.max(0, num - i); num2 < num; num2++) {
            byteBuffer.position(num2 * 93);
            double[] dValArr = new double[22];

            for (int num3 = 0; num3 < dValArr.length; num3++) {
               dValArr[num3] = byteBuffer.getFloat();
            }

            byte byteVal = byteBuffer.get();
            double dVal = byteBuffer.getFloat();
            if (Double.isFinite(dVal)) {
               arg.sample(dValArr, byteVal, dVal);
            }
         }
      }
   }

   public interface Contract {
      void sample(double[] ds, int i, double d);
   }
}
