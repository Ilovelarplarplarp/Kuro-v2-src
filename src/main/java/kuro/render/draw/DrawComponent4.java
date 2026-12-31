package kuro.render.draw;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.harfbuzz.HarfBuzz;
import org.lwjgl.util.harfbuzz.hb_glyph_info_t;
import org.lwjgl.util.harfbuzz.hb_glyph_position_t;
import org.lwjgl.util.harfbuzz.hb_glyph_info_t.Buffer;

public final class DrawComponent4 {
   public static final DrawComponent4 asN = new DrawComponent4("Inter-400");
   public static final DrawComponent4 asO = new DrawComponent4("Inter-500");
   public static final DrawComponent4 asP = new DrawComponent4("Inter-600");
   public static final DrawComponent4 asQ = new DrawComponent4("Inter-700");
   public static final DrawComponent4 asR = new DrawComponent4("JetBrainsMono-400");
   public static final DrawComponent4 asS = new DrawComponent4("JetBrainsMono-500");
   public final String asT;
   public ByteBuffer asU;
   public STBTTFontinfo asV;
   public long asW;
   public long asX;
   public int asY;
   public double asZ;
   public double value;
   public final Map<String, DrawComponent4.Entry> ata = new HashMap<>();

   public static DrawComponent4 compute(int i) {
      return switch (i) {
         case 500 -> asO;
         case 600 -> asP;
         case 700 -> asQ;
         default -> asN;
      };
   }

   public DrawComponent4(String string) {
      this.asT = string;
   }

   public void update() {
      if (this.asU == null) {
         String str = "/assets/kuroplus/ui/fonts/" + this.asT + ".ttf";

         try (InputStream inStream = DrawComponent4.class.getResourceAsStream(str)) {
            if (inStream == null) {
               throw new IOException("missing " + str);
            }

            byte[] byteValArr = inStream.readAllBytes();
            this.asU = MemoryUtil.memAlloc(byteValArr.length).put(byteValArr).flip();
         } catch (IOException ioErr) {
            throw new IllegalStateException("Kuro+ could not load font " + this.asT, ioErr);
         }

         this.asV = STBTTFontinfo.malloc();
         if (!STBTruetype.stbtt_InitFont(this.asV, this.asU)) {
            throw new IllegalStateException("stb_truetype rejected " + this.asT);
         }

         long longVal = HarfBuzz.hb_blob_create(this.asU, 1, 0L, null);
         long longVal2 = HarfBuzz.hb_face_create(longVal, 0);
         this.asY = HarfBuzz.hb_face_get_upem(longVal2);
         this.asW = HarfBuzz.hb_font_create(longVal2);
         HarfBuzz.hb_font_set_scale(this.asW, this.asY, this.asY);
         this.asX = HarfBuzz.hb_buffer_create();
         MemoryStack memoryStack = MemoryStack.stackPush();

         try {
            IntBuffer intBuffer = memoryStack.mallocInt(1);
            IntBuffer intBuffer2 = memoryStack.mallocInt(1);
            IntBuffer intBuffer3 = memoryStack.mallocInt(1);
            if (!STBTruetype.stbtt_GetFontVMetricsOS2(this.asV, intBuffer, intBuffer2, intBuffer3)) {
               STBTruetype.stbtt_GetFontVMetrics(this.asV, intBuffer, intBuffer2, intBuffer3);
            }

            this.asZ = (double)intBuffer.get(0) / this.asY;
            this.value = (double)(-intBuffer2.get(0)) / this.asY;
         } catch (Throwable err) {
            if (memoryStack != null) {
               try {
                  memoryStack.close();
               } catch (Throwable err2) {
                  err.addSuppressed(err2);
               }
            }

            throw err;
         }

         if (memoryStack != null) {
            memoryStack.close();
         }
      }
   }

   public DrawComponent4.Entry compute(String string) {
      this.update();
      DrawComponent4.Entry mapEntry = this.ata.get(string);
      if (mapEntry != null) {
         return mapEntry;
      }

      long longVal = this.asX;
      HarfBuzz.hb_buffer_reset(longVal);
      HarfBuzz.hb_buffer_add_utf16(longVal, string, 0, string.length());
      HarfBuzz.hb_buffer_guess_segment_properties(longVal);
      HarfBuzz.hb_shape(this.asW, longVal, null);
      Buffer buffer = HarfBuzz.hb_buffer_get_glyph_infos(longVal);
      org.lwjgl.util.harfbuzz.hb_glyph_position_t.Buffer buffer2 = HarfBuzz.hb_buffer_get_glyph_positions(longVal);
      int num = buffer.remaining();
      int[] numArr = new int[num];
      double[] dValArr = new double[num];
      double[] dValArr2 = new double[num];
      int[] numArr2 = new int[num];
      double dVal = 0.0;
      int num2 = 0;

      for (int num3 = 0; num3 < num; num3++) {
         numArr[num3] = ((hb_glyph_info_t)buffer.get(num3)).codepoint();
         dValArr[num3] = (dVal + ((hb_glyph_position_t)buffer2.get(num3)).x_offset()) / this.asY;
         dValArr2[num3] = (double)(-((hb_glyph_position_t)buffer2.get(num3)).y_offset()) / this.asY;
         dVal += ((hb_glyph_position_t)buffer2.get(num3)).x_advance();
         boolean flag = num3 == num - 1 || ((hb_glyph_info_t)buffer.get(num3 + 1)).cluster() != ((hb_glyph_info_t)buffer.get(num3)).cluster();
         if (flag) {
            numArr2[num3] = ++num2;
         }
      }

      mapEntry = new DrawComponent4.Entry(numArr, dValArr, dValArr2, numArr2, dVal / this.asY, num2);
      if (this.ata.size() >= 4096) {
         this.ata.clear();
      }

      this.ata.put(string, mapEntry);
      return mapEntry;
   }

   public double getDouble() {
      this.update();
      return this.asZ;
   }

   public double getDoubleAlt() {
      this.update();
      return this.value;
   }

   public record Entry(int[] atb, double[] atc, double[] atd, int[] ate, double atf, int atg) {

      public int[] ateAlt() {
         return this.atb;
      }

      public double[] atdAlt() {
         return this.atc;
      }

      public double[] getAlt() {
         return this.atd;
      }

      public int[] get() {
         return this.ate;
      }

      public double atfAlt() {
         return this.atf;
      }

      public int atgAlt() {
         return this.atg;
      }
   }
}
