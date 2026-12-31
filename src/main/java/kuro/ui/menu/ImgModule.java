package kuro.ui.menu;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.stream.Stream;
import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.module.render.RenderComponent6;
import kuro.render.draw.DrawComponent8;
import kuro.render.draw.DrawComponent9;
import kuro.render.particle.ParticleComponent3;
import kuro.ui.theme.ThemeComponent9;
import kuro.ui.widget.WidgetComponent4;
import net.minecraft.client.gl.MappableRingBuffer;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class ImgModule {
   public static final NVGColor QT = NVGColor.create();
   public static final NVGColor QU = NVGColor.create();
   public static final NVGPaint QV = NVGPaint.create();
   public static final double QW = 1920.0;
   public static final double QX = 1080.0;
   public static final double QY = 330.0;
   public static final double QZ = 300.0;
   public static final double Ra = 34.0;
   public static final double Rb = -38.0;
   public static final double Rc = -6.0;
   public static final double Rd = 0.9;
   public static final double Re = 2.3;
   public static final double Rf = 2.5999999999999996;
   public static final int[] Rg = new int[1];
   public static final int[] Rh = new int[1];
   public static int Ri;
   public static int Rj;
   public static Object Rk;
   public static MappableRingBuffer Rl;
   public static boolean Rm;
   public static boolean Rn;
   public static final long Ro = System.nanoTime();
   public static final double Rp = 15.0;
   public static final String Rq = "/assets/kuroplus/menu_video/";
   public static int Rr = -1;
   public static Path[] Rs;
   public static int Rt;
   public static int Ru = -1;
   public static int Rv;
   public static int Rw;
   public static volatile String Rx = "";
   public static volatile Object[] Ry;
   public static volatile int Rz = -1;
   public static volatile long RA;
   public static Thread RB;
   public static final double RC = 0.32;
   public static final double RD = 0.5;

   public static double computeDoubleMain(double d) {
      d = computeDoubleNext(d);
      return d < 0.5 ? 4.0 * d * d * d : 1.0 - Math.pow(-2.0 * d + 2.0, 3.0) / 2.0;
   }

   public static double computeDouble(double d) {
      d = computeDoubleNext(d);
      return d >= 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * d);
   }

   public static double computeDouble(double d, double e, double f) {
      return computeDoubleNext((d - e) / (f - e));
   }

   public static double computeDoubleNext(double d) {
      return d < 0.0 ? 0.0 : (d > 1.0 ? 1.0 : d);
   }

   public static void applyAlt(double d, double e, double f) {
      long longVal = DrawComponent9.getLong();
      NanoVG.nvgBeginPath(longVal);
      NanoVG.nvgRect(longVal, 0.0F, 0.0F, (float)d, (float)e);
      NanoVG.nvgFillColor(longVal, NanoVG.nvgRGBAf(0.0F, 0.0F, 0.0F, (float)f, QT));
      NanoVG.nvgFill(longVal);
   }

   public static void apply(double d, double e, double f) {
      int num = WidgetComponent4.getIntAlt();
      float fVal = (num >> 16 & 0xFF) / 255.0F;
      float fVal2 = (num >> 8 & 0xFF) / 255.0F;
      float fVal3 = (num & 0xFF) / 255.0F;
      long longVal = DrawComponent9.getLong();
      int num2 = getInt();
      if (num2 > 0) {
         NanoVG.nvgImageSize(longVal, num2, Rg, Rh);
         double dVal = Math.max(d / Rg[0], e / Rh[0]);
         double dVal2 = Rg[0] * dVal;
         double dVal3 = Rh[0] * dVal;
         MenuComponent10.apply(num2, getIntAlt(), (d - dVal2) / 2.0, (e - dVal3) / 2.0, dVal2, dVal3, d, e, f);
      } else {
         MenuComponent10.apply(d, e, f, Rn);
      }
   }

   public static int getInt() {
      if (Ri == 0) {
         try {
            Path filePath = MenuComponent6.getPath();
            if (!Files.isRegularFile(filePath)) {
               Ri = -1;
               return -1;
            }

            Ri = computeInt(filePath);
         } catch (IOException | RuntimeException err) {
            Ri = -1;
         }
      }

      return Ri;
   }

   public static int computeInt(Path path) throws IOException {
      byte[] byteValArr = Files.readAllBytes(path);
      ByteBuffer byteBuffer = MemoryUtil.memAlloc(byteValArr.length).put(byteValArr).flip();

      try {
         int num = NanoVG.nvgCreateImageMem(DrawComponent9.getLong(), 0, byteBuffer);
         return num > 0 ? num : -1;
      } finally {
         MemoryUtil.memFree(byteBuffer);
      }
   }

   public static int getIntAlt() {
      if (Rj == 0) {
         Rj = -1;

         try {
            Path filePath = MenuComponent6.getPath().resolveSibling("kuroplus-menu-train.img");
            if (!Files.isRegularFile(MenuComponent6.getPath()) || !Files.isRegularFile(filePath)) {
               return Rj;
            }

            Rj = computeInt(filePath);
         } catch (IOException | RuntimeException err) {
            Rj = -1;
         }
      }

      return Rj;
   }

   public static boolean check() {
      return true;
   }

   public static void update() {
      if (Ri > 0) {
         NanoVG.nvgDeleteImage(DrawComponent9.getLong(), Ri);
      }

      Ri = 0;
      if (Rj > 0) {
         NanoVG.nvgDeleteImage(DrawComponent9.getLong(), Rj);
      }

      Rj = 0;
   }

   public static void apply(ThemeComponent9 arg, int i, int j) {
      DrawComponent8 drawComponent8 = new DrawComponent8().get();

      try {
         arg.apply(i, j);
         arg.get().updateNext();
      } finally {
         drawComponent8.updateAlt();
      }
   }

   public static boolean matches(ThemeComponent9 arg, int i, int j) {
      Rn = false;
      if (!Rm && !Files.isRegularFile(MenuComponent6.getPath())) {
         try {
            apply(arg, i, j);
            if (Rk == null) {
               Rk = RenderComponent6.computeObjectAlt("pipeline/menu_nebula", "post/menu_nebula", "MenuNebulaConfig");
               if (Rk == null) {
                  Rm = true;
                  return false;
               }

               Rl = RenderComponent6.computeMappableRingBuffer("Kuro menu nebula config", 32);
            }

            ParticleComponent3 particleComponent3 = RegistryComponent.REF.compute(ParticleComponent3.class);
            float[] fValArr = particleComponent3 != null ? particleComponent3.getAlt() : new float[]{0.79F, 0.83F, 0.93F};
            float[] fValArr2 = particleComponent3 != null ? particleComponent3.get() : new float[]{0.6F, 0.42F, 1.0F};
            float fVal = (float)((System.nanoTime() - Ro) / 1.0E9);
            float fVal2 = (float)i / Math.max(1, j);
            RenderComponent6.apply(Rl, std140Builder -> {
               std140Builder.putVec4(fValArr[0], fValArr[1], fValArr[2], fVal);
               std140Builder.putVec4(fValArr2[0], fValArr2[1], fValArr2[2], fVal2);
            });
            return Rn = arg.matches("Kuro menu nebula", Rk, "MenuNebulaConfig", Rl);
         } catch (Throwable err) {
            Rm = true;
            System.out.println("[Kuro+] menu nebula sky turned off: " + err);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean checkAlt() {
      if (Rs == null) {
         try (Stream<Path> stream2 = Files.list(MenuComponent6.getPathNext())) {
            Rs = stream2.filter(path -> path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jpg")).sorted().toArray(Path[]::new);
         } catch (IOException | RuntimeException err) {
            Rs = new Path[0];
         }
      }

      return Rs.length > 0;
   }

   public static void updateNext() {
      Rs = null;
      Ru = -1;
   }

   public static int computeInt(String string) {
      if (string.equals("video")) {
         return checkAlt() ? Rs.length : 0;
      }

      if (Rr < 0) {
         try (InputStream inStream = ImgModule.class.getResourceAsStream("/assets/kuroplus/menu_video/frames.txt")) {
            Rr = inStream == null ? 0 : Integer.parseInt(new String(inStream.readAllBytes(), StandardCharsets.US_ASCII).trim());
         } catch (IOException | RuntimeException err) {
            Rr = 0;
         }
      }

      return Rr;
   }

   public static byte[] compute(String string, int i) throws IOException {
      if (string.equals("video")) {
         return Files.readAllBytes(Rs[i]);
      }

      try (InputStream inStream = ImgModule.class.getResourceAsStream("/assets/kuroplus/menu_video/" + String.format(Locale.ROOT, "f%04d.jpg", i + 1))) {
         if (inStream == null) {
            throw new IOException("missing frame " + i);
         } else {
            return inStream.readAllBytes();
         }
      }
   }

   public static int computeInt(String string, double d) {
      int num = computeInt(string);
      if (num <= 0) {
         return -1;
      }

      long longVal = DrawComponent9.getLong();
      if (!string.equals(Rx)) {
         Rx = string;
         Ru = -1;
      }

      Object[] objArr = Ry;
      if (objArr != null) {
         Ry = null;
         ByteBuffer byteBuffer = (ByteBuffer)objArr[2];
         if (objArr[0].equals(string)) {
            int num2 = (Integer)objArr[3];
            int num3 = (Integer)objArr[4];
            if (Rt > 0 && (num2 != Rv || num3 != Rw)) {
               NanoVG.nvgDeleteImage(longVal, Rt);
               Rt = 0;
            }

            if (Rt <= 0) {
               Rt = NanoVG.nvgCreateImageRGBA(longVal, num2, num3, 0, byteBuffer);
               Rv = num2;
               Rw = num3;
            } else {
               NanoVG.nvgUpdateImage(longVal, Rt, byteBuffer);
            }

            Ru = (Integer)objArr[1];
         }

         STBImage.stbi_image_free(byteBuffer);
      }

      int num4 = (int)(d * 15.0) % num;
      RA = System.nanoTime();
      if (num4 != Ru) {
         Rz = num4;
         if (RB == null || !RB.isAlive()) {
            RB = new Thread(ImgModule::updateAlt, "kuro-menu-video");
            RB.setDaemon(true);
            RB.start();
         }
      }

      return Rt > 0 && Ru >= 0 ? Rt : -1;
   }

   public static void updateAlt() {
      int num = -1;
      String str = "";

      while (System.nanoTime() - RA < 2000000000L) {
         int num2 = Rz;
         String str2 = Rx;

         try {
            if (num2 >= 0 && (num2 != num || !str2.equals(str)) && Ry == null) {
               num = num2;
               str = str2;
               byte[] byteValArr = compute(str2, num2);
               ByteBuffer byteBuffer = MemoryUtil.memAlloc(byteValArr.length).put(byteValArr).flip();

               try {
                  MemoryStack memoryStack = MemoryStack.stackPush();

                  try {
                     IntBuffer intBuffer = memoryStack.mallocInt(1);
                     IntBuffer intBuffer2 = memoryStack.mallocInt(1);
                     ByteBuffer byteBuffer2 = STBImage.stbi_load_from_memory(byteBuffer, intBuffer, intBuffer2, memoryStack.mallocInt(1), 4);
                     if (byteBuffer2 != null) {
                        Ry = new Object[]{str2, num2, byteBuffer2, intBuffer.get(0), intBuffer2.get(0)};
                     }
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
               } finally {
                  MemoryUtil.memFree(byteBuffer);
               }
            } else {
               Thread.sleep(4L);
            }
         } catch (IOException | RuntimeException err3) {
         } catch (InterruptedException interruptedException) {
            return;
         }
      }
   }

   public static double computeDouble(double d, double e) {
      return Math.min(d / 1920.0, e / 1080.0);
   }

   public static void apply(double d, double e, double f, double g, double h) {
      double dVal = computeDouble(e, f);
      DrawComponent9.updateAlt();
      DrawComponent9.apply((e - 1920.0 * dVal) / 2.0, (f - 1080.0 * dVal) / 2.0 + g * dVal);
      DrawComponent9.applyAlt(dVal, dVal);
      apply(d, h);
      DrawComponent9.updateMain();
   }

   public static void apply(double d, double e) {
      MenuComponent4.Entry mapEntry = MenuComponent4.compute("BI", 'K');
      MenuComponent4.Entry mapEntry2 = MenuComponent4.compute("B", '+');
      MenuComponent4.Entry[] mapEntryArr = new MenuComponent4.Entry[]{
         MenuComponent4.compute("BI", 'u'), MenuComponent4.compute("BI", 'r'), MenuComponent4.compute("BI", 'o')
      };
      double dVal = (mapEntry.getDoubleNext() - mapEntry.getDoubleAlt()) * 330.0;
      double dVal2 = 495.0 - dVal / 2.0;
      double dVal3 = dVal2 - mapEntry.getDoubleAlt() * 330.0;
      double dVal4 = dVal2 + dVal * 0.02;
      double dVal5 = dVal4 - mapEntry2.getDoubleAlt() * 300.0;
      double dVal6 = mapEntry.getDouble() * 330.0;
      double dVal7 = mapEntry2.getDoubleSub() * 300.0;
      double dVal8 = mapEntry2.UGAlt() * 300.0;
      double[] dValArr = new double[]{mapEntryArr[0].getDouble() * 330.0, mapEntryArr[1].getDouble() * 330.0, mapEntryArr[2].getDouble() * 330.0};
      double dVal9 = dVal6 + -38.0 + dVal8;
      double dVal10 = 960.0 - dVal9 / 2.0 + 10.0;
      double dVal11 = dVal10;
      double dVal12 = dVal10 + dVal6 + -38.0 - dVal7;
      double dVal13 = dVal6 + dValArr[0] + dValArr[1] + dValArr[2] + -6.0 + dVal8;
      double dVal14 = 960.0 - dVal13 / 2.0 + 10.0;
      double dVal15 = dVal14;
      double[] dValArr2 = new double[3];
      double dVal16 = dVal14 + dVal6;

      for (int num = 0; num < 3; num++) {
         dValArr2[num] = dVal16;
         dVal16 += dValArr[num];
      }

      double dVal17 = dVal16 + -6.0 - dVal7;
      double dVal18 = (dVal15 + dVal6 + dVal16) / 2.0;
      double dVal19 = computeDouble(computeDouble(d, 0.0, 0.7));
      double dVal20 = computeDoubleMain(computeDouble(d, 0.9, 2.3));
      double dVal21 = dVal11 + (dVal15 - dVal11) * dVal20;
      double dVal22 = dVal12 + (dVal17 - dVal12) * dVal20;
      double dVal23 = (dVal21 + dVal6 + dVal22 + dVal7 - -6.0) / 2.0;
      long longVal = DrawComponent9.getLong();
      int[] numArr = new int[]{1, 0, 1};

      for (int num2 = 0; num2 < 3; num2++) {
         double dVal24 = 0.15 * numArr[num2];
         double dVal25 = computeDouble(computeDouble(d, 1.05 + dVal24, 2.3 + dVal24));
         if (!(dVal25 <= 0.003)) {
            double dVal26 = dVal23 + (dValArr2[num2] - dVal18) * dVal20;
            DrawComponent9.updateAlt();
            if (dVal20 < 1.0) {
               double dVal27 = dVal21 + dVal6 - 40.0;
               double dVal28 = dVal22 + dVal7 + 40.0 * dVal20;
               DrawComponent9.applyAlt(dVal27, 0.0, Math.max(0.0, dVal28 - dVal27), 1080.0);
            }

            apply(longVal, mapEntryArr[num2], dVal26, dVal3, 330.0, 0.75 + 0.25 * dVal25, (1.0 - dVal25) * 8.0, dVal25 * e);
            DrawComponent9.updateMain();
         }
      }

      double dVal29 = 0.96 + 0.04 * dVal19;
      apply(longVal, mapEntry, dVal21, dVal3, 330.0, dVal29, 0.0, dVal19 * e);
      apply(longVal, mapEntry2, dVal22, dVal5, 300.0, dVal29, 0.0, dVal19 * e);
      double dVal30 = dVal19 * 0.85 * e;
      double dVal31 = 46.0 + 174.0 * dVal20;
      double dVal32 = dVal2 + dVal + 70.0;
      NanoVG.nvgBeginPath(longVal);
      NanoVG.nvgRect(longVal, (float)(960.0 - dVal31 / 2.0), (float)dVal32, (float)dVal31, 2.0F);
      NanoVG.nvgFillColor(longVal, NanoVG.nvgRGBAf(0.78431374F, 0.78431374F, 0.78431374F, (float)(dVal30 * 0.6), QT));
      NanoVG.nvgFill(longVal);
      apply("KURO PLUS", 960.0, dVal32 + 40.0 + 36.689453F, 34.0, 10.0 + 8.0 * dVal20, 200, dVal30);
   }

   public static void apply(String string, double d, double e, double f, double g, int i, double h) {
      if (!(h <= 0.003)) {
         long longVal = DrawComponent9.getLong();
         double dVal = MenuComponent4.computeDouble("R", string, g / f) * f;
         double dVal2 = d - dVal / 2.0;
         NanoVG.nvgBeginPath(longVal);

         for (int num = 0; num < string.length(); num++) {
            MenuComponent4.Entry mapEntry = MenuComponent4.compute("R", string.charAt(num));
            MenuComponent4.apply(longVal, mapEntry, dVal2, e, f);
            dVal2 += mapEntry.getDouble() * f + g;
         }

         NanoVG.nvgFillColor(longVal, NanoVG.nvgRGBAf(i / 255.0F, i / 255.0F, i / 255.0F, (float)h, QT));
         NanoVG.nvgFill(longVal);
      }
   }

   public static void apply(long l, MenuComponent4.Entry arg, double d, double e, double f, double g, double h, double i) {
      if (!(i <= 0.003)) {
         double dVal = d + (arg.getDoubleSub() + arg.getDoubleMain()) / 2.0 * f;
         double dVal2 = e + (arg.getDoubleAlt() + arg.getDoubleNext()) / 2.0 * f;
         double dVal3 = dVal + (d - dVal) * g;
         double dVal4 = dVal2 + (e - dVal2) * g;
         double dVal5 = f * g;
         if (h > 0.6) {
            byte byteVal = 8;

            for (int num = 0; num < byteVal; num++) {
               double dVal6 = (Math.PI * 2) * num / byteVal;
               apply(l, arg, dVal3 + Math.cos(dVal6) * h * 0.7, dVal4 + Math.sin(dVal6) * h * 0.7, dVal5, i * 1.6 / byteVal);
            }

            apply(l, arg, dVal3, dVal4, dVal5, i * 0.35);
         } else {
            apply(l, arg, dVal3, dVal4, dVal5, i);
         }
      }
   }

   public static void apply(long l, MenuComponent4.Entry arg, double d, double e, double f, double g) {
      NanoVG.nvgBeginPath(l);
      MenuComponent4.apply(l, arg, d, e, f);
      NanoVG.nvgFillColor(l, NanoVG.nvgRGBAf(1.0F, 1.0F, 1.0F, (float)Math.min(1.0, g), QT));
      NanoVG.nvgFill(l);
   }

   public static double computeDoubleSub(double d) {
      MenuComponent4.Entry mapEntry = MenuComponent4.compute("BI", 'K');
      MenuComponent4.Entry mapEntry2 = MenuComponent4.compute("B", '+');
      double dVal = d / (mapEntry.getDoubleNext() - mapEntry.getDoubleAlt());
      double dVal2 = dVal * 300.0 / 330.0;
      double dVal3 = -mapEntry.getDoubleSub() * dVal;

      for (char ch : "Kuro".toCharArray()) {
         dVal3 += MenuComponent4.compute("BI", ch).getDouble() * dVal;
      }

      return dVal3 + -0.01818181818181818 * dVal + mapEntry2.UGAlt() * dVal2;
   }

   public static double computeDouble(double d, double e, double f, double g) {
      return computeDouble(d, e, f, g, Double.POSITIVE_INFINITY);
   }

   public static double computeDouble(double d, double e, double f, double g, double h) {
      MenuComponent4.Entry mapEntry = MenuComponent4.compute("BI", 'K');
      MenuComponent4.Entry mapEntry2 = MenuComponent4.compute("B", '+');
      double dVal = f / (mapEntry.getDoubleNext() - mapEntry.getDoubleAlt());
      double dVal2 = dVal * 300.0 / 330.0;
      double dVal3 = e - mapEntry.getDoubleAlt() * dVal;
      double dVal4 = d - mapEntry.getDoubleSub() * dVal;
      long longVal = DrawComponent9.getLong();
      String str = "Kuro";

      for (int num = 0; num < str.length(); num++) {
         MenuComponent4.Entry mapEntry3 = MenuComponent4.compute("BI", str.charAt(num));
         double dVal5 = computeDouble(computeDouble(h, num * 0.07, num * 0.07 + 0.45));
         if (dVal5 > 0.003) {
            NanoVG.nvgBeginPath(longVal);
            MenuComponent4.apply(longVal, mapEntry3, dVal4, dVal3 + (1.0 - dVal5) * f * 0.35, dVal);
            NanoVG.nvgFillColor(longVal, NanoVG.nvgRGBAf(1.0F, 1.0F, 1.0F, (float)(g * dVal5), QT));
            NanoVG.nvgFill(longVal);
         }

         dVal4 += mapEntry3.getDouble() * dVal;
      }

      double dVal6 = dVal4 + -0.01818181818181818 * dVal - mapEntry2.getDoubleSub() * dVal2;
      double dVal7 = e + f * 0.02 - mapEntry2.getDoubleAlt() * dVal2;
      apply(longVal, mapEntry2, dVal6, dVal7, dVal2, g, h - 0.32);
      return dVal6 + mapEntry2.getDoubleMain() * dVal2 - d;
   }

   public static double computeDoubleAlt(double d) {
      d = computeDoubleNext(d);
      double dVal = 1.9;
      return 1.0 + (dVal + 1.0) * Math.pow(d - 1.0, 3.0) + dVal * Math.pow(d - 1.0, 2.0);
   }

   public static int getIntNext() {
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      return clickGUIModule == null ? -7502088 : clickGUIModule.getIntAlt();
   }

   public static void apply(long l, MenuComponent4.Entry arg, double d, double e, double f, double g, double h) {
      if (!(h <= 0.0)) {
         double dVal = computeDouble(h, 0.0, 0.5);
         g *= computeDoubleNext(dVal * 3.0);
         double dVal2 = Math.exp(-Math.max(0.0, h - 0.3) * 3.5) * computeDoubleNext(dVal * 2.0);
         double dVal3 = System.nanoTime() / 1.0E9;
         int num = getIntNext();
         float fVal = (num >> 16 & 0xFF) / 255.0F;
         float fVal2 = (num >> 8 & 0xFF) / 255.0F;
         float fVal3 = (num & 0xFF) / 255.0F;
         float fVal4 = (float)(d + arg.getDoubleSub() * f);
         float fVal5 = (float)(d + arg.getDoubleMain() * f);
         float fVal6 = (float)(e + arg.getDoubleAlt() * f);
         float fVal7 = (float)(e + arg.getDoubleNext() * f);
         float fVal8 = (fVal4 + fVal5) / 2.0F;
         float fVal9 = (fVal6 + fVal7) / 2.0F;
         float fVal10 = Math.max(fVal5 - fVal4, fVal7 - fVal6);
         double dVal4 = 0.5 + 0.5 * Math.sin(dVal3 * Math.PI * 2.0 / 2.8);
         float fVal11 = (float)(g * Math.min(1.0, 0.22 + 0.28 * dVal4 + 0.6 * dVal2));
         NanoVG.nvgRadialGradient(
            l, fVal8, fVal9, fVal10 * 0.15F, fVal10 * 1.1F, NanoVG.nvgRGBAf(fVal, fVal2, fVal3, fVal11, QT), NanoVG.nvgRGBAf(fVal, fVal2, fVal3, 0.0F, QU), QV
         );
         NanoVG.nvgBeginPath(l);
         NanoVG.nvgCircle(l, fVal8, fVal9, fVal10 * 1.1F);
         NanoVG.nvgFillPaint(l, QV);
         NanoVG.nvgFill(l);
         double dVal5 = (1.0 + 0.035 * dVal4) * (0.3 + 0.7 * computeDoubleAlt(dVal));
         double dVal6 = fVal8 + (d - fVal8) * dVal5;
         double dVal7 = fVal9 + (e - fVal9) * dVal5;
         double dVal8 = f * dVal5;
         float fVal12 = (float)(0.18 + 0.12 * dVal4);
         NanoVG.nvgBeginPath(l);
         MenuComponent4.apply(l, arg, dVal6, dVal7, dVal8);
         NanoVG.nvgFillColor(l, NanoVG.nvgRGBAf(1.0F - (1.0F - fVal) * fVal12, 1.0F - (1.0F - fVal2) * fVal12, 1.0F - (1.0F - fVal3) * fVal12, (float)g, QT));
         NanoVG.nvgFill(l);
         double dVal9 = h < 1.4 ? (h - 0.35) / 0.9 : dVal3 % 3.6 / 0.9;
         if (dVal9 > 0.0 && dVal9 < 1.0) {
            float fVal13 = fVal10 * 0.35F;
            float fVal14 = (float)(fVal4 - fVal10 + (fVal5 - fVal4 + 2.0F * fVal10) * computeDoubleMain(dVal9));
            float fVal15 = (float)(g * 0.85 * Math.sin(dVal9 * Math.PI));

            for (int num2 = 0; num2 < 2; num2++) {
               float fVal16 = num2 == 0 ? fVal14 - fVal13 : fVal14;
               float fVal17 = num2 == 0 ? fVal14 : fVal14 + fVal13;
               NanoVG.nvgSave(l);
               NanoVG.nvgIntersectScissor(l, fVal16, fVal6 - fVal10, fVal17 - fVal16, fVal7 - fVal6 + 2.0F * fVal10);
               NanoVG.nvgLinearGradient(
                  l,
                  fVal16,
                  fVal9,
                  fVal17,
                  fVal9,
                  NanoVG.nvgRGBAf(1.0F, 1.0F, 1.0F, num2 == 0 ? 0.0F : fVal15, QT),
                  NanoVG.nvgRGBAf(1.0F, 1.0F, 1.0F, num2 == 0 ? fVal15 : 0.0F, QU),
                  QV
               );
               NanoVG.nvgBeginPath(l);
               MenuComponent4.apply(l, arg, dVal6, dVal7, dVal8);
               NanoVG.nvgFillPaint(l, QV);
               NanoVG.nvgFill(l);
               NanoVG.nvgRestore(l);
            }
         }
      }
   }
}
