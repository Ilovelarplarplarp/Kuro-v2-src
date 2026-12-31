package kuro.module.combat.hunter;

import java.util.Locale;
import kuro.core.err.ErrComponent;
import kuro.core.perf.PerfComponent;
import kuro.core.perf.PerfComponent5;
import kuro.ui.screen.RegionmapModule;
import kuro.ui.widget.WidgetComponent4;
import kuro.ui.widget.WidgetComponent6;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class IdleModule {
   public static final String TEXT = "blatant.anchorhunter";
   public static final float AMOUNT = 164.0F;
   public static final float AMOUNTAlt = 8.0F;

   public static void apply(int i, int j, ErrComponent arg, String string) {
      MinecraftClient minecraftClient = MinecraftClient.getInstance();
      PerfComponent5.Entry mapEntry = PerfComponent5.get();
      boolean flag = RegionmapModule.matches(minecraftClient);
      if (mapEntry != null || flag) {
         PerfComponent5.Entry mapEntry2 = mapEntry != null ? mapEntry : new PerfComponent5.Entry("Idle", 0, 0L, 0, 0);
         int num = WidgetComponent4.getIntAlt();
         float fVal = (float)(0.62 + 0.38 * Math.sin(System.currentTimeMillis() / 380.0));
         apply(mapEntry2, i, j, arg, string, num, fVal);
         if (!flag && mapEntry != null) {
            apply(i, j, num);
            PerfComponent5.Entry4 entry4 = PerfComponent5.getAlt();
            if (entry4 != null && HunterComponent2.check()) {
               BlockPos blockPos = entry4.blockPosAlt();
               double dVal = HunterComponent2.getVec3d().distanceTo(Vec3d.ofCenter(blockPos));
               String str = dVal < 10.0 ? String.format(Locale.ROOT, "%.1fm", dVal) : Math.round(dVal) + "m";
               double dVal2 = blockPos.getX() + 0.5;
               double dVal3 = blockPos.getY() + 1.4;
               double dVal4 = blockPos.getZ() + 0.5;
               float[] fValArr = HunterComponent2.compute(dVal2, dVal3, dVal4);
               if (fValArr != null && fValArr[0] > 20.0F && fValArr[0] < i - 20 && fValArr[1] > 20.0F && fValArr[1] < j - 20) {
                  apply(fValArr[0], fValArr[1], str, entry4.amountAlt(), num, fVal);
               } else {
                  apply(HunterComponent2.computeAlt(dVal2, dVal3, dVal4), i, j, str, num, fVal);
               }
            }
         }
      }
   }

   public static void apply(PerfComponent5.Entry arg, int i, int j, ErrComponent arg2, String string, int k, float f) {
      int num = WidgetComponent4.getInt();
      int num2 = WidgetComponent6.computeInt(num, 0.55F);
      long longVal = arg.longValAlt() / 1000L;
      long longVal2 = PerfComponent.getLong();
      float fVal = 20.0F;
      float fVal2 = 16.0F;
      float fVal3 = 46.0F;
      float fVal4 = longVal2 >= 0L ? 20.0F : 0.0F;
      float fVal5 = 14.0F;
      float fVal6 = fVal + fVal2 + 7.0F + fVal3 + fVal4 + fVal5 + 4.0F;
      float[] fValArr = RegionmapModule.compute("blatant.anchorhunter", 164.0F, fVal6, 8.0F, 8.0F, false, false);
      float fVal7 = fValArr[2];
      float fVal8 = Math.max(2.0F, Math.min(fValArr[0], i - 164.0F * fVal7 - 2.0F));
      float fVal9 = Math.max(2.0F, Math.min(fValArr[1], j - fVal6 * fVal7 - 2.0F));
      WidgetComponent6.updateNext();

      try {
         WidgetComponent6.apply(fVal8, fVal9, fVal7);
         WidgetComponent4.apply(fVal8, fVal9, 164.0F, fVal6, 1.0F, 1.0F);
         WidgetComponent6.apply(fVal8 + 8.0F + 2.5F, fVal9 + fVal / 2.0F, 2.5F, WidgetComponent6.computeInt(k, 0.45F + 0.55F * f));
         WidgetComponent6.apply("Anchor Hunter", fVal8 + 8.0F + 9.0F, fVal9 + fVal / 2.0F, 10.0F, num, 17);
         WidgetComponent6.apply(PerfComponent.formatText(longVal * 1000L), fVal8 + 164.0F - 8.0F, fVal9 + fVal / 2.0F, 9.0F, num2, 20);
         float fVal10 = fVal9 + fVal;
         String str = formatText(arg.textAlt(), 134.0F, 8.5F);
         float fVal11 = WidgetComponent6.computeFloat(str, 8.5F) + 16.0F;
         WidgetComponent6.applyAlt(fVal8 + 8.0F, fVal10, fVal11, fVal2 - 2.0F, 7.0F, WidgetComponent6.computeInt(k, 0.14F));
         WidgetComponent6.apply(fVal8 + 8.0F + 6.5F, fVal10 + (fVal2 - 2.0F) / 2.0F, 1.8F, WidgetComponent6.computeInt(k, 0.4F + 0.6F * f));
         WidgetComponent6.apply(str, fVal8 + 8.0F + 11.0F, fVal10 + (fVal2 - 2.0F) / 2.0F, 8.5F, WidgetComponent6.computeInt(num, k, 0.35F), 17);
         fVal10 += fVal2 + 3.0F;
         WidgetComponent6.applyAlt(fVal8 + 8.0F, fVal10, 148.0F, 0.5F, 385875967);
         fVal10 += 4.0F;
         float fVal12 = 74.0F;
         apply("Mined", String.valueOf(arg.countNextAlt()), fVal8 + 8.0F, fVal10, num, num2);
         apply("Rate", formatText(arg, longVal), fVal8 + 8.0F + fVal12, fVal10, num, num2);
         apply("RTPs", String.valueOf(arg.getIntAlt()), fVal8 + 8.0F, fVal10 + 23.0F, num, num2);
         apply("In view", String.valueOf(arg.getInt()), fVal8 + 8.0F + fVal12, fVal10 + 23.0F, num, num2);
         fVal10 += fVal3;
         if (longVal2 >= 0L) {
            long longVal3 = Math.max(1L, arg2.refAlt.getLongAlt());
            float fVal13 = Math.clamp(1.0F - (float)longVal2 / (float)longVal3, 0.0F, 1.0F);
            WidgetComponent6.apply(PerfComponent.check() ? "Break in" : "Stops in", fVal8 + 8.0F, fVal10, 8.5F, num2, 9);
            WidgetComponent6.apply(PerfComponent.formatText(longVal2), fVal8 + 164.0F - 8.0F, fVal10, 8.5F, WidgetComponent6.computeInt(num, k, 0.35F), 12);
            apply(fVal8 + 8.0F, fVal10 + 12.0F, 148.0F, 3.0F, fVal13, k);
            fVal10 += fVal4;
         }

         WidgetComponent6.apply(formatText(string, 148.0F, 7.5F), fVal8 + 82.0F, fVal10 + fVal5 / 2.0F, 7.5F, WidgetComponent6.computeInt(num2, 0.8F), 18);
      } finally {
         WidgetComponent6.update();
      }
   }

   public static void apply(String string, String string2, float f, float g, int i, int j) {
      WidgetComponent6.apply(string, f, g, 8.0F, j, 9);
      WidgetComponent6.apply(string2, f, g + 9.5F, 10.5F, i, 9);
   }

   public static void apply(float f, float g, float h, float i, float j, int k) {
      WidgetComponent6.applyAlt(f, g, h, i, i / 2.0F, 654311423);
      if (j > 0.0F) {
         WidgetComponent6.applyAlt(f, g, Math.max(i, h * j), i, i / 2.0F, WidgetComponent6.computeInt(k, 0.95F));
      }
   }

   public static String formatText(PerfComponent5.Entry arg, long l) {
      return l < 60L ? "-" : Math.round(arg.countNextAlt() * 3600.0 / l) + "/h";
   }

   public static String formatText(String string, float f, float g) {
      if (WidgetComponent6.computeFloat(string, g) <= f) {
         return string;
      }

      while (string.length() > 1 && WidgetComponent6.computeFloat(string + "...", g) > f) {
         string = string.substring(0, string.length() - 1);
      }

      return string + "...";
   }

   public static void apply(float f, float g, String string, float h, int i, float j) {
      int num = WidgetComponent4.getInt();
      WidgetComponent6.apply(f, g, 10.0F, WidgetComponent6.computeInt(i, 0.14F * j));
      WidgetComponent6.apply(f, g, 6.0F, WidgetComponent6.computeInt(i, 0.28F));
      WidgetComponent6.apply(f, g, 4.0F, i);
      WidgetComponent6.apply(f, g, 1.0F, -1);
      String str = "Respawn Anchor";
      String str2 = h < 0.0F ? "Travelling" : (h <= 0.0F ? "Mining" : Math.round(h * 100.0F) + "% mined");
      float fVal = Math.max(
            WidgetComponent6.computeFloat(str, 9.0F) + 10.0F + WidgetComponent6.computeFloat(string, 9.0F), WidgetComponent6.computeFloat(str2, 8.0F)
         )
         + 16.0F;
      float fVal2 = h >= 0.0F ? 30.0F : 26.0F;
      float fVal3 = f - fVal / 2.0F;
      float fVal4 = g + 13.0F;
      WidgetComponent4.apply(fVal3, fVal4, fVal, fVal2, 1.0F, 1.0F);
      WidgetComponent6.apply(str, fVal3 + 8.0F, fVal4 + 5.0F, 9.0F, num, 9);
      WidgetComponent6.apply(string, fVal3 + fVal - 8.0F, fVal4 + 5.0F, 9.0F, i, 12);
      WidgetComponent6.apply(str2, fVal3 + 8.0F, fVal4 + 15.0F, 8.0F, WidgetComponent6.computeInt(num, 0.55F), 9);
      if (h >= 0.0F) {
         apply(fVal3 + 8.0F, fVal4 + fVal2 - 6.0F, fVal - 16.0F, 2.5F, h, i);
      }
   }

   public static void apply(float[] fs, int i, int j, String string, int k, float f) {
      float fVal = i / 2.0F;
      float fVal2 = j / 2.0F;
      double dVal = Math.atan2(fs[1] - fVal2, fs[0] - fVal);
      float fVal3 = (float)Math.cos(dVal);
      float fVal4 = (float)Math.sin(dVal);
      float fVal5 = Math.min((fVal - 40.0F) / Math.max(1.0E-4F, Math.abs(fVal3)), (fVal2 - 40.0F) / Math.max(1.0E-4F, Math.abs(fVal4)));
      float fVal6 = fVal + fVal3 * fVal5;
      float fVal7 = fVal2 + fVal4 * fVal5;
      WidgetComponent6.applyExtra(fVal + fVal3 * 18.0F, fVal2 + fVal4 * 18.0F, fVal6, fVal7, 1.0F, WidgetComponent6.computeInt(k, 0.22F));
      WidgetComponent6.apply(fVal6, fVal7, 9.0F, WidgetComponent6.computeInt(k, 0.15F * f));
      WidgetComponent6.apply(fVal6, fVal7, 4.0F, k);
      float fVal8 = WidgetComponent6.computeFloat(string, 9.0F) + 14.0F;
      float fVal9 = 15.0F;
      float fVal10 = Math.clamp(fVal6 + fVal3 * 14.0F - fVal8 / 2.0F, 6.0F, Math.max(6.0F, i - fVal8 - 6.0F));
      float fVal11 = Math.clamp(fVal7 + fVal4 * 14.0F - fVal9 / 2.0F, 6.0F, Math.max(6.0F, j - fVal9 - 6.0F));
      WidgetComponent4.apply(fVal10, fVal11, fVal8, fVal9, 1.0F, 1.0F);
      WidgetComponent6.apply(string, fVal10 + fVal8 / 2.0F, fVal11 + fVal9 / 2.0F, 9.0F, k, 18);
   }

   public static void apply(int i, int j, int k) {
      boolean flag = !MinecraftClient.getInstance().mouse.isCursorLocked();
      String str = flag ? "Mouse released  -  press the mouse key to recapture" : "Press the mouse key to release the mouse";
      int num = WidgetComponent4.getInt();
      float fVal = WidgetComponent6.computeFloat(str, 8.5F) + 22.0F;
      float fVal2 = 16.0F;
      float fVal3 = (i - fVal) / 2.0F;
      float fVal4 = j / 2.0F + 30.0F;
      WidgetComponent4.apply(fVal3, fVal4, fVal, fVal2, 1.0F, 0.92F);
      WidgetComponent6.applyAlt(fVal3 + 5.0F, fVal4 + 4.0F, 2.0F, fVal2 - 8.0F, 1.0F, WidgetComponent6.computeInt(k, flag ? 0.95F : 0.5F));
      WidgetComponent6.apply(str, fVal3 + 12.0F, fVal4 + fVal2 / 2.0F, 8.5F, flag ? num : WidgetComponent6.computeInt(num, 0.55F), 17);
   }

   public static void apply(int i) {
      long longVal = PerfComponent.getLongAlt();
      if (longVal >= 0L) {
         int num = WidgetComponent4.getInt();
         int num2 = WidgetComponent4.getIntAlt();
         String str = "Anchor Hunter break";
         String str2 = "Reconnecting to " + PerfComponent.getText() + " in " + PerfComponent.formatText(longVal);
         float fVal = Math.max(WidgetComponent6.computeFloat(str, 10.0F), WidgetComponent6.computeFloat(str2, 9.0F)) + 28.0F;
         float fVal2 = 34.0F;
         float fVal3 = (i - fVal) / 2.0F;
         float fVal4 = 8.0F;
         WidgetComponent4.apply(fVal3, fVal4, fVal, fVal2, 1.0F, 1.0F);
         WidgetComponent6.applyAlt(fVal3 + 5.0F, fVal4 + 6.0F, 2.0F, fVal2 - 12.0F, 1.0F, num2);
         WidgetComponent6.apply(str, fVal3 + 13.0F, fVal4 + 7.0F, 10.0F, num, 9);
         WidgetComponent6.apply(str2, fVal3 + 13.0F, fVal4 + 19.0F, 9.0F, WidgetComponent6.computeInt(num, num2, 0.5F), 9);
      }
   }
}
