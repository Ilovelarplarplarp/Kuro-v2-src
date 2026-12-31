package kuro.ui.menu;

import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.render.gui.GuiComponent18;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.MessageScreen;
import net.minecraft.client.gui.screen.ProgressScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;

public final class Connecting {
   public static final double Yc = 0.45;
   public static final double Yd = 0.8;
   public static final double Ye = 0.32;
   public static final NVGColor Yf = NVGColor.create();
   public static final NVGColor Yg = NVGColor.create();
   public static final NVGPaint Yh = NVGPaint.create();
   public static double Yi;
   public static double Yj;
   public static long VK = -1L;
   public static String text = "";
   public static boolean flag;
   public static boolean Yk;
   public static Screen screen;
   public static long Yl = -1L;
   public static long Ym = -1L;
   public static long Yn = -1L;
   public static long Yo = -1L;
   public static long longVal = -1L;
   public static Runnable Yp;
   public static boolean Yq;
   public static boolean Yr;
   public static double Ys;

   public static boolean matches(Screen screen) {
      return screen instanceof ConnectScreen || screen instanceof LevelLoadingScreen || screen instanceof MessageScreen || screen instanceof ProgressScreen;
   }

   public static boolean matches(String string, Runnable runnable) {
      if (Yq || MenuComponent6.check() || !MenuComponent11.check()) {
         return false;
      }

      if (Yp != null) {
         return true;
      }

      long longVal2 = System.nanoTime();
      Yo = longVal2;
      Yp = runnable;
      text = string;
      flag = false;
      apply(longVal2);
      return true;
   }

   public static void apply(long l) {
      if (Yi <= 0.001) {
         Ym = l;
         Yj = 0.0;
         Yk = MenuComponent9.getDouble() < 200.0;
      }

      Yi = 1.0;
      Yn = -1L;
   }

   public static void updateAlt() {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      long longVal2 = System.nanoTime();
      double dVal = VK < 0L ? 0.0 : Math.min(0.1, (longVal2 - VK) / 1.0E9);
      VK = longVal2;
      if (Yp != null && computeDouble(Yo) >= 0.45) {
         Runnable task = Yp;
         Yp = null;
         longVal = longVal2 + 1500000000L;
         minecraftClient.send(() -> {
            Yq = true;

            try {
               task.run();
            } finally {
               Yq = false;
            }
         });
      }

      Screen screen2 = GuiComponent18.computeScreen(minecraftClient);
      if (screen2 != screen) {
         if (MenuComponent6.checkAlt()
            && screen2 != null
            && screen != null
            && minecraftClient.world == null
            && !(screen2 instanceof MenuScreen2)
            && !matches(screen2)
            && !matches(screen)
            && !MenuComponent11.checkNext()
            && Yi <= 0.001) {
            Yl = longVal2;
         }

         screen = screen2;
      }

      boolean flag2 = screen2 != null && matches(screen2);
      if (flag2) {
         longVal = -1L;
      }

      boolean flag3 = screen2 == null && minecraftClient.world == null && MenuComponent11.check();
      boolean flag4 = Yp != null || longVal > 0L && longVal2 < longVal && (screen2 != null || minecraftClient.world == null);
      boolean flag5 = MenuComponent6.checkAlt() && !MenuComponent11.checkNext() && (flag2 || flag3 || flag4 || Yr);
      if (flag5) {
         if (flag2 && !Yr) {
            String str = screen2.getTitle().getString();
            text = str.isBlank() ? (screen2 instanceof ConnectScreen ? "Connecting" : "Loading world") : str;
            flag = screen2 instanceof ConnectScreen;
         }

         apply(longVal2);
         double dVal2 = computeDouble(Ym);
         double dVal3 = Yr
            ? 0.1 + 0.9 * Ys
            : (
               screen2 instanceof LevelLoadingScreen
                  ? 0.35 + 0.55 * (1.0 - Math.exp(-dVal2 * 0.9))
                  : (screen2 instanceof ProgressScreen ? 0.3 : 0.12 + 0.1 * (1.0 - Math.exp(-dVal2)))
            );
         Yj = Yj + (Math.max(Yj, dVal3) - Yj) * (1.0 - Math.exp(-dVal * 6.0));
      } else if (Yi > 0.0) {
         if (Yn < 0L) {
            Yn = longVal2;
         }

         longVal = -1L;
         Yj = Yj + (1.0 - Yj) * (1.0 - Math.exp(-dVal * 10.0));
         Yi = Math.max(0.0, Yi - dVal / 0.8);
         if (Yi <= 0.0) {
            Ym = -1L;
            Yo = -1L;
         }
      }
   }

   public static boolean check() {
      return Yi > 0.001 || getDouble() > 0.001;
   }

   public static void apply(double d) {
      if (!Yr) {
         Yr = true;
         text = "Reloading resources";
         flag = false;
         if (Yi <= 0.001) {
            Yo = System.nanoTime();
            apply(Yo);
         }
      }

      Ys = d;
   }

   public static void update() {
      Yr = false;
      Ys = 1.0;
   }

   public static boolean checkNext() {
      return Yi > 0.45 && Yp == null;
   }

   public static boolean checkAlt() {
      Screen screen2 = GuiComponent18.computeScreen(MinecraftClient.getInstance());
      return screen2 != null && !matches(screen2) && Yi <= 0.001 && !MenuComponent11.checkNext();
   }

   public static double getDouble() {
      if (Yl < 0L) {
         return 0.0;
      } else {
         double dVal = (System.nanoTime() - Yl) / 1.0E9 / 0.32;
         if (dVal >= 1.0) {
            Yl = -1L;
            return 0.0;
         } else {
            return 1.0 - ImgModule.computeDoubleMain(dVal);
         }
      }
   }

   public static double computeDouble(long l) {
      return l < 0L ? 0.0 : (System.nanoTime() - l) / 1.0E9;
   }

   public static void apply(int i, int j) {
      if (Yi <= 0.001) {
         double dVal = getDouble();
         if (dVal > 0.001) {
            DrawComponent9.updateAlt();
            DrawComponent9.apply(dVal);
            ImgModule.applyAlt(i, j, 1.0);
            DrawComponent9.updateMain();
         }
      } else {
         boolean flag2 = Yn >= 0L;
         boolean flag3 = flag2 && MinecraftClient.getInstance().world != null;
         double dVal2 = flag2 ? ImgModule.computeDoubleMain(1.0 - Yi) : 0.0;
         double dVal3 = ImgModule.computeDouble(i, j);
         double dVal4 = computeDouble(Ym);
         if (flag3) {
            apply(i, j, dVal2);
         } else {
            DrawComponent9.updateAlt();
            DrawComponent9.apply(1.0 - dVal2);
            ImgModule.applyAlt(i, j, 1.0);
            DrawComponent9.updateMain();
         }

         if (Yk && Yo >= 0L && !flag2) {
            double dVal5 = ImgModule.computeDoubleMain(ImgModule.computeDouble(computeDouble(Yo), 0.0, 0.45));
            int num = MenuComponent9.getInt();
            if (num >= 0 && dVal5 < 1.0) {
               double dVal6 = 1.0 - 0.08 * dVal5;
               double dVal7 = i * dVal6;
               double dVal8 = j * dVal6;
               DrawComponent9.apply(num, (i - dVal7) / 2.0, (j - dVal8) / 2.0, dVal7, dVal8, 1.0 - dVal5);
            }
         }

         double dVal9 = Yo >= 0L ? computeDouble(Yo) - 0.15 : dVal4;
         double dVal10 = ImgModule.computeDouble(ImgModule.computeDouble(dVal9, 0.0, 0.35));
         double dVal11 = 64.0 * dVal3;
         double dVal12 = ImgModule.computeDoubleSub(dVal11);
         double dVal13 = j / 2.0 - 40.0 * dVal3;
         double dVal14 = flag2 ? 1.0 - ImgModule.computeDouble(dVal2, 0.0, flag3 ? 0.55 : 0.3) : 1.0;
         DrawComponent9.updateAlt();
         DrawComponent9.apply(dVal10 * dVal14);
         double dVal15 = (0.92 + 0.08 * dVal10) * (1.0 + 0.18 * dVal2);
         DrawComponent9.apply(dVal15, dVal15, i / 2.0, dVal13 - dVal11 / 2.0);
         ImgModule.computeDouble(i / 2.0 - dVal12 / 2.0, dVal13 - dVal11, dVal11, 1.0);
         DrawComponent9.updateMain();
         double dVal16 = ImgModule.computeDouble(ImgModule.computeDouble(dVal9, 0.12, 0.5)) * dVal14;
         if (dVal16 > 0.003) {
            DrawComponent9.updateAlt();
            DrawComponent9.apply(dVal16);
            double dVal17 = 180.0 * dVal3;
            double dVal18 = Math.max(1.0, 2.0 * dVal3);
            double dVal19 = i / 2.0 - dVal17 / 2.0;
            double dVal20 = dVal13 + 52.0 * dVal3 + 8.0 * dVal3 * (1.0 - dVal16);
            DrawComponent9.apply(dVal19, dVal20, dVal17, dVal18, dVal18 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.08));
            DrawComponent9.apply(dVal19, dVal20, dVal17 * ImgModule.computeDoubleNext(Yj), dVal18, dVal18 / 2.0, new DrawData(1.0, 1.0, 1.0, 0.75));
            double dVal21 = Math.max(0.8, dVal3 * 1.25);
            DrawData2 drawData2 = DrawData2.compute(15.0 * dVal21, 500);
            DrawComponent9.computeDoubleAlt(
               drawData2,
               text,
               i / 2.0 - drawData2.computeDouble(text) / 2.0,
               dVal20 + 22.0 * dVal3,
               new DrawData(0.7843137254901961, 0.7843137254901961, 0.807843137254902, 1.0)
            );
            if (flag) {
               DrawData2 drawData22 = DrawData2.compute(12.0 * dVal21, 400);
               String str = "Press Esc to cancel";
               DrawComponent9.computeDoubleAlt(drawData22, str, i / 2.0 - drawData22.computeDouble(str) / 2.0, j - 48.0 * dVal3, new DrawData(1.0, 1.0, 1.0, 0.35));
            }

            DrawComponent9.updateMain();
         }
      }
   }

   public static void apply(int i, int j, double d) {
      double dVal = Math.hypot(i, j) / 2.0;
      double dVal2 = dVal * 0.35;
      double dVal3 = d * (dVal + dVal2);
      long longVal2 = DrawComponent9.getLong();
      NanoVG.nvgBeginPath(longVal2);
      NanoVG.nvgRect(longVal2, 0.0F, 0.0F, i, j);
      NanoVG.nvgRadialGradient(
         longVal2,
         i / 2.0F,
         j / 2.0F,
         (float)Math.max(0.0, dVal3 - dVal2),
         (float)Math.max(1.0, dVal3),
         NanoVG.nvgRGBAf(0.0F, 0.0F, 0.0F, 0.0F, Yf),
         NanoVG.nvgRGBAf(0.0F, 0.0F, 0.0F, 1.0F, Yg),
         Yh
      );
      NanoVG.nvgFillPaint(longVal2, Yh);
      NanoVG.nvgFill(longVal2);
   }
}
