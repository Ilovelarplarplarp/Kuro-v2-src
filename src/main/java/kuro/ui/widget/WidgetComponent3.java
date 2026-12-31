package kuro.ui.widget;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public final class WidgetComponent3 {
   public static int computeInt(int i, int j) {
      return j << 24 | i & 16777215;
   }

   public static int computeIntAlt(int i, float f) {
      int num = i >> 24 & 0xFF;
      int num2 = i >> 16 & 0xFF;
      int num3 = i >> 8 & 0xFF;
      int num4 = i & 0xFF;
      num2 = Math.min(255, (int)(num2 + (255 - num2) * f));
      num3 = Math.min(255, (int)(num3 + (255 - num3) * f));
      num4 = Math.min(255, (int)(num4 + (255 - num4) * f));
      return num << 24 | num2 << 16 | num3 << 8 | num4;
   }

   public static int computeInt(int i, float f) {
      int num = i >> 24 & 0xFF;
      int num2 = i >> 16 & 0xFF;
      int num3 = i >> 8 & 0xFF;
      int num4 = i & 0xFF;
      num2 = Math.max(0, (int)(num2 * (1.0F - f)));
      num3 = Math.max(0, (int)(num3 * (1.0F - f)));
      num4 = Math.max(0, (int)(num4 * (1.0F - f)));
      return num << 24 | num2 << 16 | num3 << 8 | num4;
   }

   public static void apply(DrawContext drawContext, int i, int j, int k, int l, int m) {
      drawContext.fill(i, j, i + k, j + l, m);
   }

   public static void applyAlt(DrawContext drawContext, int i, int j, int k, int l) {
      if (k > 0) {
         drawContext.fill(i, j, i + k, j + 1, l);
      }
   }

   public static void apply(DrawContext drawContext, int i, int j, int k, int l) {
      if (k > 0) {
         drawContext.fill(i, j, i + 1, j + k, l);
      }
   }

   public static void apply(DrawContext drawContext, int i, int j, int k, int l, int m, int n) {
      if (m > 0 && k >= m * 2 && l >= m * 2) {
         drawContext.fill(i + m, j, i + k - m, j + m, n);
         drawContext.fill(i, j + m, i + k, j + l - m, n);
         drawContext.fill(i + m, j + l - m, i + k - m, j + l, n);

         for (int num = 0; num < m; num++) {
            int num2 = computeIntAlt(m, num);
            int num3 = j + num;
            int num4 = j + l - num - 1;
            drawContext.fill(i + num2, num3, i + m, num3 + 1, n);
            drawContext.fill(i + k - m, num3, i + k - num2, num3 + 1, n);
            drawContext.fill(i + num2, num4, i + m, num4 + 1, n);
            drawContext.fill(i + k - m, num4, i + k - num2, num4 + 1, n);
         }
      } else {
         apply(drawContext, i, j, k, l, n);
      }
   }

   public static void applyNext(DrawContext drawContext, int i, int j, int k, int l, int m, int n) {
      if (m > 0 && k >= m * 2) {
         drawContext.fill(i + m, j, i + k - m, j + m, n);
         drawContext.fill(i, j + m, i + k, j + l, n);

         for (int num = 0; num < m; num++) {
            int num2 = computeIntAlt(m, num);
            int num3 = j + num;
            drawContext.fill(i + num2, num3, i + m, num3 + 1, n);
            drawContext.fill(i + k - m, num3, i + k - num2, num3 + 1, n);
         }
      } else {
         apply(drawContext, i, j, k, l, n);
      }
   }

   public static int computeIntAlt(int i, int j) {
      double dVal = i - j - 0.5;
      double dVal2 = Math.sqrt(Math.max(0.0, i * i - dVal * dVal));
      return (int)Math.ceil(i - dVal2);
   }

   public static void applySub(DrawContext drawContext, int i, int j, int k, int l, int m, int n) {
      for (int num = m; num > 0; num--) {
         int num2 = (n >> 24 & 0xFF) / (m + 1);
         int num3 = computeInt(n, num2);
         drawContext.fill(i - num, j - num, i + k + num, j - num + 1, num3);
         drawContext.fill(i - num, j + l + num - 1, i + k + num, j + l + num, num3);
         drawContext.fill(i - num, j - num, i - num + 1, j + l + num, num3);
         drawContext.fill(i + k + num - 1, j - num, i + k + num, j + l + num, num3);
      }
   }

   public static void applyAlt(DrawContext drawContext, int i, int j, int k, int l, int m, int n) {
      for (int num = 0; num < l; num++) {
         float fVal = (float)num / l;
         int num2 = computeInt(m, n, fVal);
         drawContext.fill(i, j + num, i + k, j + num + 1, num2);
      }
   }

   public static void applyMain(DrawContext drawContext, int i, int j, int k, int l, int m, int n) {
      for (int num = 0; num < k; num++) {
         float fVal = (float)num / k;
         int num2 = computeInt(m, n, fVal);
         drawContext.fill(i + num, j, i + num + 1, j + l, num2);
      }
   }

   public static int computeInt(int i, int j, float f) {
      int num = i >> 24 & 0xFF;
      int num2 = j >> 24 & 0xFF;
      int num3 = i >> 16 & 0xFF;
      int num4 = j >> 16 & 0xFF;
      int num5 = i >> 8 & 0xFF;
      int num6 = j >> 8 & 0xFF;
      int num7 = i & 0xFF;
      int num8 = j & 0xFF;
      int num9 = (int)(num + (num2 - num) * f);
      int num10 = (int)(num3 + (num4 - num3) * f);
      int num11 = (int)(num5 + (num6 - num5) * f);
      int num12 = (int)(num7 + (num8 - num7) * f);
      return num9 << 24 | num10 << 16 | num11 << 8 | num12;
   }

   public static void apply(DrawContext drawContext, String string, int i, int j, int k, boolean bl) {
      TextRenderer textRenderer2 = MinecraftClient.getInstance().textRenderer;
      drawContext.drawText(textRenderer2, string, i, j, k, bl);
   }

   public static void apply(DrawContext drawContext, String string, int i, int j, int k, int l, boolean bl) {
      TextRenderer textRenderer2 = MinecraftClient.getInstance().textRenderer;
      int num = textRenderer2.getWidth(string);
      drawContext.drawText(textRenderer2, string, i + (k - num) / 2, j, l, bl);
   }

   public static void apply(DrawContext drawContext, int i, int j, int k, int l, boolean bl) {
      apply(drawContext, i, j, k, l, 4, bl ? -266460878 : -267053278);
   }

   public static void apply(DrawContext drawContext, String string, int i, int j, int k) {
      apply(drawContext, string, i, j, k, true);
   }

   public static void apply(DrawContext drawContext, String string, int i, int j, int k, int l) {
      TextRenderer textRenderer2 = MinecraftClient.getInstance().textRenderer;
      int num = textRenderer2.getWidth(string);
      drawContext.drawText(textRenderer2, string, i + k - num - 6, j, l, true);
   }
}
