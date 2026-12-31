package kuro.ui.screen;

import kuro.module.client.ClickGUIModule;
import kuro.module.registry.RegistryComponent;
import kuro.ui.model.TargetModule;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public final class ScreenComponent20 {
   public static final int aaQ = 5;
   public static final float aaR = 3.0F;
   public static final float aaS = 9.5F;
   public static final float aaT = 10.0F;
   public static final float aaU = 3.0F;
   public static boolean aaV = true;
   public static final int aaW = -1184270;
   public static final int aaX = -3881778;
   public static final int aaY = -7434596;
   public static final int aaZ = -4934476;
   public static final int aba = -3618616;
   public static final int abb = -1728053248;
   public static final int abc = -2302748;
   public static final int abd = -2565920;
   public static final int abe = -4276540;
   public static final int abf = -904915939;
   public static final int abg = -803726040;
   public static final int abh = -1071634893;
   public static final int abi = 318767103;
   public static final int abj = -9671560;
   public static final int abk = 587202559;
   public static final int abl = -14013902;
   public static int count;
   public static int abm;
   public static int abn;
   public static int abo;
   public static int abp;
   public static int abq;
   public static boolean abr = true;
   public static double abs = 1.0;
   public static double abt = 1.0;
   public static boolean abu;
   public static float abv;

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, float j) {
      ScreenComponent.apply(drawContext, f + 1.0F, g + 2.5F, f + h - 1.0F, g + i + 1.5F, 10.0F, 7.0F, computeInt(-16777216, 0.28F * j));
   }

   public static void update() {
      abu = false;
      ClickGUIModule clickGUIModule = RegistryComponent.REF.compute(ClickGUIModule.class);
      abr = clickGUIModule == null || clickGUIModule.refNext.getBoolean();
      abs = clickGUIModule == null ? 1.0 : clickGUIModule.refMain.getDoubleMain() / 100.0;
      abt = clickGUIModule == null ? 1.0 : clickGUIModule.refSub.getDoubleMain() / 130.0;
      int num = clickGUIModule == null ? -9790504 : clickGUIModule.getIntAlt();
      abo = num;
      abm = num;
      count = num;
      abq = computeInt(num, 0.085F);
      abn = computeDouble(num) > 0.65 ? -15724528 : -1;
      abp = -300871403;
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i) {
      TargetModule targetModule = RegistryComponent.REF.compute(TargetModule.class);
      if (targetModule == null || targetModule.refAlt.getBoolean()) {
         int num = targetModule != null ? targetModule.getIntAlt() : -1072688099;
         float fVal = Math.min(8.0F, (i - g) * 0.3F);
         ScreenComponent.apply(drawContext, f, g, h, i, fVal, 5.0F, 1073741824);
         ScreenComponent.apply(drawContext, f, g, h, i, fVal, num);
         ScreenComponent.applyAlt(drawContext, f, g, h, i, fVal, 0.6F, targetModule != null ? targetModule.getIntNext() : 587202559);
      }
   }

   public static void applyAlt(DrawContext drawContext, float f, float g, float h, int i) {
      double dVal = Math.toRadians(90.0F * Math.max(0.0F, Math.min(1.0F, h)));
      float fVal = (float)Math.cos(dVal);
      float fVal2 = (float)Math.sin(dVal);
      float[] fValArr = new float[]{-1.2F, -2.5F, 1.3F, 0.0F, -1.2F, 2.5F};
      float[] fValArr2 = new float[6];

      for (byte byteVal = 0; byteVal < 6; byteVal += 2) {
         fValArr2[byteVal] = f + fValArr[byteVal] * fVal - fValArr[byteVal + 1] * fVal2;
         fValArr2[byteVal + 1] = g + fValArr[byteVal] * fVal2 + fValArr[byteVal + 1] * fVal;
      }

      ScreenComponent.apply(drawContext, 1.1F, i, fValArr2);
   }

   public static void applyNext(DrawContext drawContext, float f, float g, int i) {
      ScreenComponent.apply(drawContext, 1.6F, i, f - 2.2F, g + 2.2F, f + 2.0F, g - 2.0F);
      ScreenComponent.apply(drawContext, 1.0F, i, f - 3.0F, g + 3.0F, f - 2.2F, g + 2.2F);
      ScreenComponent.apply(drawContext, f + 2.4F, g - 2.4F, 0.9F, i);
   }

   public static float computeFloat(DrawContext drawContext, TextRenderer textRenderer, String string, float f, float g) {
      float fVal = 7.5F;
      float fVal2 = computeInt(textRenderer, string, fVal, false) + 6;
      float fVal3 = 9.0F;
      float fVal4 = f - fVal2;
      ScreenComponent.apply(drawContext, fVal4, g - fVal3 / 2.0F, f, g + fVal3 / 2.0F, 2.0F, -1071634893);
      apply(drawContext, textRenderer, string, fVal4 + 3.0F, g - 3.6F, fVal, -7434596, false, false);
      return fVal4;
   }

   public static void apply(DrawContext drawContext, float f, float g, float h) {
      float fVal = 14.0F;
      float fVal2 = 7.5F;
      float fVal3 = f - fVal;
      ScreenComponent.apply(drawContext, fVal3, g - fVal2 / 2.0F, f, g + fVal2 / 2.0F, fVal2 / 2.0F, computeInt(-14013902, count, h));
      float fVal4 = fVal3 + fVal2 / 2.0F + (fVal - fVal2) * h;
      ScreenComponent.apply(drawContext, fVal4, g, fVal2 / 2.0F - 1.2F, -723720);
   }

   public static void apply(DrawContext drawContext, String string, float f, float g, int i) {
      switch (string) {
         case "Combat":
            ScreenComponent.apply(drawContext, 1.3F, i, f - 3.0F, g + 3.0F, f + 3.0F, g - 3.0F);
            ScreenComponent.apply(drawContext, 1.3F, i, f - 3.2F, g + 0.6F, f - 0.6F, g + 3.2F);
            ScreenComponent.apply(drawContext, 1.1F, i, f - 3.8F, g + 3.8F, f - 2.6F, g + 2.6F);
            break;
         case "Movement":
            ScreenComponent.apply(
               drawContext, i, f + 1.0F, g - 4.0F, f - 2.6F, g + 0.6F, f - 0.2F, g + 0.6F, f - 1.0F, g + 4.0F, f + 2.6F, g - 0.6F, f + 0.2F, g - 0.6F
            );
            break;
         case "Render":
            ScreenComponent.apply(drawContext, f, g, 3.4F, 1.0F, i);
            ScreenComponent.apply(drawContext, f, g, 1.4F, i);
            break;
         case "World":
            ScreenComponent.apply(drawContext, f, g, 3.6F, 1.0F, i);
            ScreenComponent.apply(drawContext, 0.9F, i, f - 3.6F, g, f + 3.6F, g);
            ScreenComponent.apply(drawContext, 0.9F, i, f, g - 3.6F, f, g + 3.6F);
            break;
         case "Misc":
            ScreenComponent.apply(drawContext, f, g, 2.6F, 1.2F, i);

            for (int num = 0; num < 6; num++) {
               double dVal = (Math.PI / 3) * num;
               ScreenComponent.apply(drawContext, f + (float)Math.cos(dVal) * 3.8F, g + (float)Math.sin(dVal) * 3.8F, 0.9F, i);
            }
            break;
         case "HUD":
            ScreenComponent.applyAlt(drawContext, f - 4.0F, g - 3.0F, f + 4.0F, g + 3.0F, 1.0F, 1.0F, i);
            ScreenComponent.applyNext(drawContext, f - 2.5F, g - 1.5F, f + 0.5F, g - 0.5F, i);
            break;
         case "Player":
            ScreenComponent.apply(drawContext, f, g - 1.8F, 1.8F, i);
            ScreenComponent.apply(drawContext, f - 3.2F, g + 0.8F, f + 3.2F, g + 3.8F, 1.5F, i);
            break;
         default:
            ScreenComponent.applyAlt(drawContext, f - 3.0F, g - 4.0F, f + 3.0F, g + 4.0F, 1.0F, 1.0F, i);
            ScreenComponent.apply(drawContext, 0.9F, i, f - 1.5F, g - 1.2F, f + 1.5F, g - 1.2F);
            ScreenComponent.apply(drawContext, 0.9F, i, f - 1.5F, g + 1.2F, f + 1.5F, g + 1.2F);
      }
   }

   public static void apply(float f) {
      abu = true;
      abv = f;
      count = abo = ScreenComponent14.computeInt(f * 0.25F % 1.0F, 0.7F, 1.0F, 1.0F);
      abm = ScreenComponent14.computeInt((f * 0.25F + 0.5F) % 1.0F, 0.75F, 1.0F, 1.0F);
      abn = -1;
   }

   public static int computeInt(float f, float g, float h) {
      float fVal = (abv * 0.25F + f) % 1.0F;
      if (fVal < 0.0F) {
         fVal++;
      }

      return ScreenComponent14.computeInt(fVal, g, 1.0F, h);
   }

   public static double computeDouble(int i) {
      return (0.299 * (i >> 16 & 0xFF) + 0.587 * (i >> 8 & 0xFF) + 0.114 * (i & 0xFF)) / 255.0;
   }

   public static boolean check() {
      return aaV && ScreenComponent.check();
   }

   public static int computeInt(TextRenderer textRenderer, String string) {
      return computeInt(textRenderer, string, 9.5F, false);
   }

   public static int computeInt(TextRenderer textRenderer, String string, float f, boolean bl) {
      if (string == null || string.isEmpty()) {
         return 0;
      } else {
         return matches(string) ? Math.round(ScreenComponent.computeFloat(string, f, bl)) : textRenderer.getWidth(string);
      }
   }

   public static void applyAlt(DrawContext drawContext, TextRenderer textRenderer, String string, int i, int j, int k) {
      apply(drawContext, textRenderer, string, i, j, 9.5F, k, false, false);
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, String string, float f, float g, float h, int i, boolean bl, boolean bl2) {
      if (string != null && !string.isEmpty() && i >>> 24 != 0) {
         if (matches(string)) {
            ScreenComponent.apply(drawContext, string, f, g - 0.5F, h, i, bl, bl2);
         } else {
            drawContext.drawText(textRenderer, string, Math.round(f), Math.round(g), i, bl2);
         }
      }
   }

   public static void apply(DrawContext drawContext, TextRenderer textRenderer, String string, int i, int j, int k) {
      applyAlt(drawContext, textRenderer, string, i - computeInt(textRenderer, string), j, k);
   }

   public static void applyNext(DrawContext drawContext, TextRenderer textRenderer, String string, int i, int j, int k) {
      applyAlt(drawContext, textRenderer, string, i - computeInt(textRenderer, string) / 2, j, k);
   }

   public static String formatText(TextRenderer textRenderer, String string, int i) {
      return formatText(textRenderer, string, 9.5F, false, i);
   }

   public static String formatText(TextRenderer textRenderer, String string, float f, boolean bl, float g) {
      if (string != null && !(g <= 0.0F)) {
         if (computeInt(textRenderer, string, f, bl) <= g) {
            return string;
         }

         String str = "…";
         if (computeInt(textRenderer, str, f, bl) > g) {
            return "";
         }

         int num = string.length();

         do {
            num = string.offsetByCodePoints(num, -1);
         } while (num > 0 && computeInt(textRenderer, string.substring(0, num) + str, f, bl) > g);

         return string.substring(0, num) + str;
      } else {
         return "";
      }
   }

   public static boolean matches(String string) {
      return check() && ScreenComponent.matches(string);
   }

   public static int computeInt(int i, int j, float f) {
      int num = 0;

      for (byte byteVal = 0; byteVal < 32; byteVal += 8) {
         int num2 = i >>> byteVal & 0xFF;
         int num3 = j >>> byteVal & 0xFF;
         num |= Math.round(num2 + (num3 - num2) * f) << byteVal;
      }

      return num;
   }

   public static int computeInt(int i, float f) {
      return Math.round((i >>> 24) * f) << 24 | i & 16777215;
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, int i) {
      float fVal = 2.6F;
      float fVal2 = 1.3F * h;
      ScreenComponent.apply(drawContext, 1.1F, i, f - fVal, g - fVal2, f, g + fVal2, f + fVal, g - fVal2);
   }

   public static void apply(DrawContext drawContext, float f, float g, int i) {
      ScreenComponent.apply(drawContext, f, g, 2.1F, i);
   }

   public static void applyAlt(DrawContext drawContext, float f, float g, int i) {
      ScreenComponent.apply(drawContext, f + 2.8F, g + 2.8F, 2.3F, 1.1F, i);
      ScreenComponent.apply(drawContext, 1.3F, i, f + 4.6F, g + 4.6F, f + 6.6F, g + 6.6F);
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, float i, float j, int k) {
      ScreenComponent.applyNext(drawContext, f, g, h, g + j, k);
      ScreenComponent.applyNext(drawContext, f, i - j, h, i, k);
      ScreenComponent.applyNext(drawContext, f, g + j, f + j, i - j, k);
      ScreenComponent.applyNext(drawContext, h - j, g + j, h, i - j, k);
   }

   static {
      update();
   }
}
