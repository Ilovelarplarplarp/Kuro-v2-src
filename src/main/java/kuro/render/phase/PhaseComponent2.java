package kuro.render.phase;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class PhaseComponent2 {
   public static final int COUNT = 800;
   public static final int COUNTAlt = 500;
   public static final ArrayDeque<String> ARRAYDEQUE = new ArrayDeque<>(816);
   public static boolean flag = false;
   public static File file;
   public static PrintWriter printWriter;

   public static synchronized void apply(String string) {
      try {
         if (string == null) {
            return;
         }

         if (string.length() > 500) {
            string = string.substring(0, 500) + "…";
         }

         ARRAYDEQUE.addLast(string);

         while (ARRAYDEQUE.size() > 800) {
            ARRAYDEQUE.removeFirst();
         }

         if (printWriter != null) {
            printWriter.println(string);
         }
      } catch (Throwable err2) {
      }
   }

   public static synchronized void apply(File file) {
      try {
         if (file == null) {
            return;
         }

         if (file.equals(PhaseComponent2.file) && printWriter != null) {
            return;
         }

         File file2 = file.getParentFile();
         if (file2 != null) {
            file2.mkdirs();
         }

         if (printWriter != null) {
            try {
               printWriter.close();
            } catch (Throwable err2) {
            }
         }

         PhaseComponent2.file = file;
         printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file, true), StandardCharsets.UTF_8), true);
         printWriter.println("=== Kami log session " + new Date() + " ===");

         for (String str : ARRAYDEQUE) {
            printWriter.println(str);
         }
      } catch (Throwable err3) {
         Throwable err4 = err3;

         try {
            System.err.println("[Kami] kami log file failed (" + file + "): " + err4);
         } catch (Throwable err5) {
         }
      }
   }

   public static synchronized List<String> getListAlt() {
      return new ArrayList<>(ARRAYDEQUE);
   }

   public static synchronized void apply(List<String> list) {
      if (list != null) {
         for (String str : list) {
            apply(str);
         }
      }
   }

   public static synchronized List<String> getList() {
      ArrayList list2 = new ArrayList();

      for (String str : ARRAYDEQUE) {
         String str2 = str.toLowerCase(Locale.ROOT);
         if (str2.contains("kami")
            || str2.contains("kuro")
            || str2.contains("[ct]")
            || str2.contains("ct]")
            || str2.contains("clickgui")
            || str2.contains("overlay")) {
            list2.add(str);
         }
      }

      return list2;
   }

   public static synchronized void update() {
      if (!flag) {
         flag = true;

         try {
            PrintStream printStream2 = System.out;
            PrintStream printStream3 = System.err;
            System.setOut(new PrintStream(new PhaseComponent2.Part(printStream2), true, StandardCharsets.UTF_8));
            System.setErr(new PrintStream(new PhaseComponent2.Part(printStream3), true, StandardCharsets.UTF_8));
            apply("[Kami] log terminal attached (ring buffer, 800 lines)");
         } catch (Throwable err2) {
            Throwable err3 = err2;

            try {
               System.err.println("[Kami] log tee install failed: " + err3);
            } catch (Throwable err4) {
            }
         }
      }
   }

   public static final class Part extends OutputStream {
      public final PrintStream printStream;
      public final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

      public Part(PrintStream printStream) {
         this.printStream = printStream;
      }

      @Override
      public synchronized void write(int i) {
         try {
            this.printStream.write(i);
         } catch (Throwable err2) {
         }

         if (i == 10) {
            this.update();
         } else if (i != 13) {
            this.byteArrayOutputStream.write(i);
            if (this.byteArrayOutputStream.size() > 564) {
               this.update();
            }
         }
      }

      @Override
      public synchronized void write(byte[] bs, int i, int j) {
         for (int num = 0; num < j; num++) {
            this.write(bs[i + num] & 255);
         }
      }

      public void update() {
         try {
            if (this.byteArrayOutputStream.size() > 0) {
               PhaseComponent2.apply(this.byteArrayOutputStream.toString(StandardCharsets.UTF_8));
               this.byteArrayOutputStream.reset();
            } else {
               PhaseComponent2.apply("");
            }
         } catch (Throwable err3) {
         }
      }

      @Override
      public void flush() {
         try {
            this.printStream.flush();
         } catch (Throwable err3) {
         }
      }
   }
}
