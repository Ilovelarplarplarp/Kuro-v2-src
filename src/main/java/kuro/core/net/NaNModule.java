package kuro.core.net;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class NaNModule {
   public static final String TEXT = "tick,x,y,z,vx,vy,vz,yaw,pitch,ground,hurt,hp,charge,sprint,ping,aimyaw,aimpitch,crosshair,fall,food,armour,combo,keys,state,hold,swing,tx,ty,tz,tvx,tvy,tvz,tyaw,tground,thurt,thp,reach,tswing,tpitch,tsprint,tblock,tping,tarmour,item,titem,"
      + IntStream.range(0, 16).mapToObj(i -> "n" + i).collect(Collectors.joining(","));
   public static final String TEXTAlt = "#result,";
   public static final int COUNT = 50000;
   public static final int COUNTAlt = 600;
   public final ArrayDeque<String> arrayDeque = new ArrayDeque<>();
   public long longVal;
   public BufferedWriter bufferedWriter;
   public int count;

   public static String formatText(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
      String str = (bl ? "W" : "") + (bl2 ? "A" : "") + (bl3 ? "S" : "") + (bl4 ? "D" : "") + (bl5 ? "J" : "") + (bl6 ? "R" : "");
      return str.isEmpty() ? "-" : str;
   }

   public static String formatText(int i, double[] ds, String string, String string2, String string3, boolean bl, double[] es) {
      StringBuilder sb = new StringBuilder(160).append(i);

      for (double dVal : ds) {
         sb.append(',').append(formatText(dVal));
      }

      sb.append(',')
         .append(string)
         .append(',')
         .append(string2)
         .append(',')
         .append(string3 != null && !string3.isEmpty() ? string3 : "-")
         .append(',')
         .append(bl ? 1 : 0);

      for (double dVal2 : es) {
         sb.append(',').append(formatText(dVal2));
      }

      return sb.toString();
   }

   public static String formatText(
      int i, double[] ds, String string, String string2, String string3, boolean bl, double[] es, String string4, String string5, double[] fs
   ) {
      StringBuilder sb = new StringBuilder(formatText(i, ds, string, string2, string3, bl, es));
      sb.append(',').append(formatText(string4)).append(',').append(formatText(string5));

      for (int num = 0; num < 16; num++) {
         sb.append(',').append(fs == null ? "NaN" : formatText(fs[num]));
      }

      return sb.toString();
   }

   public static String formatText(String string) {
      return string != null && !string.isBlank() ? string.replace("minecraft:", "").replace(',', '_') : "-";
   }

   public static double[] compute(NetComponent14.Entry arg) {
      return arg == null ? null : NetComponent10.computeAlt(arg);
   }

   public static String formatText(double d) {
      return d == Math.rint(d) ? Long.toString((long)d) : String.format(Locale.ROOT, "%.3f", d);
   }

   public void applyAlt(Path path, String string) {
      if (this.arrayDeque.size() >= 600) {
         this.arrayDeque.removeFirst();
      }

      this.arrayDeque.addLast(string);
      this.longVal = System.currentTimeMillis();
      if (this.count < 50000) {
         try {
            if (this.bufferedWriter == null) {
               Files.createDirectories(path);
               this.bufferedWriter = Files.newBufferedWriter(
                  path.resolve("fight-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".csv")
               );
               this.bufferedWriter.write(TEXT);
               this.bufferedWriter.newLine();
            }

            this.bufferedWriter.write(string);
            this.bufferedWriter.newLine();
            this.count++;
         } catch (IOException ioErr) {
            this.count = 50000;
         }
      }
   }

   public void apply(String string) {
      if (this.bufferedWriter != null) {
         try {
            this.bufferedWriter.write("#result," + string);
            this.bufferedWriter.newLine();
         } catch (IOException ioErr) {
         }

         this.close();
      }
   }

   public boolean check() {
      return this.bufferedWriter != null;
   }

   public void apply(Path path, String string) {
      if (!this.arrayDeque.isEmpty()) {
         boolean flag = System.currentTimeMillis() - this.longVal < 60000L;
         ArrayList list = new ArrayList(this.arrayDeque.size() + 2);
         list.add("# " + string.replace('\n', ' ').replace('\r', ' '));
         list.add(TEXT);
         list.addAll(this.arrayDeque);
         this.arrayDeque.clear();
         if (flag) {
            try {
               Files.createDirectories(path);
               Files.write(path.resolve("kick-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")) + ".csv"), list);
            } catch (IOException ioErr) {
            }
         }
      }
   }

   public void close() {
      try {
         if (this.bufferedWriter != null) {
            this.bufferedWriter.close();
         }
      } catch (IOException ioErr) {
      }

      this.bufferedWriter = null;
      this.count = 0;
   }
}
