package kuro.ui.screen;

import java.util.ArrayList;
import java.util.List;
import kuro.module.registry.RegistryComponent;
import kuro.module.registry.RegistryMode;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Util;

public final class ScreenComponent2 extends ScreenScreen3 {
   public static final List<ScreenComponent21> agz = new ArrayList<>();
   public static int ado = -1;
   public static boolean agA;
   public final long agB = Util.getMeasuringTimeMs();

   @Override
   public List<ScreenComponent21> getList() {
      return agz;
   }

   @Override
   public void update() {
      int num = RegistryComponent.REF.getList().size();
      if (num != ado || agz.isEmpty()) {
         ado = num;
         agz.clear();
         agz.add(new ScreenComponent11(RegistryMode.REF_10));
         agA = false;
      }
   }

   @Override
   public void updateAlt() {
      ScreenComponent21 screenComponent21 = agz.get(0);
      if (!agA) {
         screenComponent21.count = (this.adu - 150) / 2;
         screenComponent21.countAlt = Math.max(78, this.adv / 4);
         agA = true;
      }

      screenComponent21.count = Math.max(0, Math.min(screenComponent21.count, this.adu - 150));
      screenComponent21.countAlt = Math.max(0, Math.min(screenComponent21.countAlt, this.adv - 42));
   }

   public float getFloatAlt() {
      return (float)(Util.getMeasuringTimeMs() - this.agB) / 1000.0F;
   }

   @Override
   public void updateExtra() {
      ScreenComponent20.update();
      ScreenComponent20.apply(this.getFloatAlt());
   }

   @Override
   public void updateNext() {
      ScreenComponent20.update();
   }

   public static int computeInt(float f, float g, float h, float i, float j) {
      float fVal = (f * 0.05F + g) % 1.0F;
      return ScreenComponent14.computeInt(fVal < 0.0F ? fVal + 1.0F : fVal, h, i, j);
   }

   @Override
   public void applyAlt(DrawContext drawContext, int i, int j) {
      float fVal = ScreenComponent20.abv;
      ScreenComponent.apply(
         drawContext,
         0.0F,
         0.0F,
         this.adu,
         this.adv,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         computeInt(fVal, 0.74F, 0.8F, 0.26F, 0.96F),
         computeInt(fVal, 0.93F, 0.8F, 0.3F, 0.96F),
         0.0F,
         0.0F,
         this.adu,
         this.adv
      );
      float fVal2 = Math.max(this.adu, this.adv);

      for (int num = 0; num < 3; num++) {
         float fVal3 = this.adu * (0.5F + 0.38F * (float)Math.sin(fVal * 0.37F + num * 2.1F));
         float fVal4 = this.adv * (0.5F + 0.32F * (float)Math.cos(fVal * 0.29F + num * 1.3F));
         ScreenComponent.apply(drawContext, fVal3, fVal4, 0.0F, fVal2 * 0.42F, computeInt(fVal * 4.0F, num * 0.33F, 0.9F, 1.0F, 0.33F), 0);
      }

      this.applyAlt(drawContext, fVal);

      for (int num2 = 0; num2 < 34; num2++) {
         float fVal5 = Math.max(0.0F, (float)Math.sin(fVal * 2.3F + num2 * 1.7F));
         if (!(fVal5 <= 0.02F)) {
            float fVal6 = computeFloat(num2, 1) * this.adu;
            float fVal7 = computeFloat(num2, 2) * this.adv * 0.8F;
            apply(drawContext, fVal6, fVal7, 1.5F + 4.5F * fVal5 * computeFloat(num2, 3), ScreenComponent20.computeInt(num2 % 3 == 0 ? -19472 : -1, fVal5));
         }
      }

      this.applyNext(drawContext, fVal);
      this.apply(drawContext, fVal);
   }

   public void applyAlt(DrawContext drawContext, float f) {
      float fVal = this.adv * 0.66F;
      float fVal2 = this.adu / 2.0F;
      int num = 1728008152;
      ScreenComponent.apply(drawContext, 0.0F, fVal - 1.0F, this.adu, fVal + 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 16732120, -855683112, 0.0F, fVal, fVal2, fVal);

      for (int num2 = 0; num2 < 12; num2++) {
         float fVal3 = (num2 + f * 0.6F % 1.0F) / 12.0F;
         float fVal4 = fVal + (this.adv - fVal) * fVal3 * fVal3;
         ScreenComponent.apply(drawContext, 0.75F, ScreenComponent20.computeInt(num, 0.35F + 0.65F * fVal3), 0.0F, fVal4, this.adu, fVal4);
      }

      for (int num3 = -12; num3 <= 12; num3++) {
         ScreenComponent.apply(drawContext, 0.75F, num, fVal2 + num3 * 14, fVal, fVal2 + num3 * this.adu * 0.16F, this.adv);
      }
   }

   public void applyNext(DrawContext drawContext, float f) {
      String str = "AI SLOP";
      float fVal = 30.0F;
      float fVal2 = 0.0F;
      float[] fValArr = new float[str.length()];

      for (int num = 0; num < str.length(); num++) {
         fValArr[num] = ScreenComponent20.computeInt(this.textRenderer, String.valueOf(str.charAt(num)), fVal, true);
         fVal2 += fValArr[num];
      }

      float fVal3 = (this.adu - fVal2) / 2.0F;
      float fVal4 = 16.0F;
      ScreenComponent.apply(
         drawContext, fVal3 - 6.0F, fVal4 + 4.0F, fVal3 + fVal2 + 6.0F, fVal4 + fVal - 4.0F, 10.0F, 26.0F, ScreenComponent20.computeInt(0.85F, 0.8F, 0.4F)
      );

      for (int num2 = 0; num2 < str.length(); num2++) {
         float fVal5 = 3.0F * (float)Math.sin(f * 4.0F - num2 * 0.6F);
         ScreenComponent20.apply(
            drawContext,
            this.textRenderer,
            String.valueOf(str.charAt(num2)),
            fVal3,
            fVal4 + fVal5,
            fVal,
            ScreenComponent20.computeInt(num2 * 0.07F, 0.7F, 1.0F),
            true,
            true
         );
         fVal3 += fValArr[num2];
      }

      float fVal6 = f * 2.0F;
      apply(drawContext, (this.adu - fVal2) / 2.0F - 16.0F, fVal4 + 14.0F, 6.0F + 1.5F * (float)Math.sin(fVal6), -1);
      apply(drawContext, (this.adu + fVal2) / 2.0F + 16.0F, fVal4 + 14.0F, 6.0F + 1.5F * (float)Math.cos(fVal6), -1);
      String str2 = "now with 400% more gradients";
      float fVal7 = ScreenComponent20.computeInt(this.textRenderer, str2, 9.0F, false);
      ScreenComponent20.apply(drawContext, this.textRenderer, str2, (this.adu - fVal7) / 2.0F, fVal4 + fVal + 6.0F, 9.0F, -855638017, false, true);
   }

   public void apply(DrawContext drawContext, float f) {
      String str = "100% AI generated";
      float fVal = ScreenComponent20.computeInt(this.textRenderer, str, 8.5F, true) + 22;
      float fVal2 = 16.0F;
      float fVal3 = this.adu - fVal - 10.0F;
      float fVal4 = this.adv - fVal2 - 10.0F;
      ScreenComponent.apply(drawContext, fVal3, fVal4, fVal3 + fVal, fVal4 + fVal2, fVal2 / 2.0F, 8.0F, ScreenComponent20.computeInt(0.5F, 0.8F, 0.5F));
      ScreenComponent.apply(
         drawContext,
         fVal3,
         fVal4,
         fVal3 + fVal,
         fVal4 + fVal2,
         fVal2 / 2.0F,
         fVal2 / 2.0F,
         fVal2 / 2.0F,
         fVal2 / 2.0F,
         ScreenComponent20.computeInt(0.1F, 0.8F, 1.0F),
         ScreenComponent20.computeInt(0.45F, 0.8F, 1.0F),
         fVal3,
         fVal4,
         fVal3 + fVal,
         fVal4
      );
      apply(drawContext, fVal3 + 9.0F, fVal4 + fVal2 / 2.0F, 3.6F + 0.8F * (float)Math.sin(f * 5.0F), -1);
      ScreenComponent20.apply(drawContext, this.textRenderer, str, fVal3 + 16.0F, fVal4 + 4.0F, 8.5F, -1, true, true);
   }

   @Override
   public void apply(DrawContext drawContext, int i, int j) {
      if (agz.get(0) instanceof ScreenComponent11 screenComponent11 && screenComponent11.aft.isEmpty() && !screenComponent11.afZ) {
         float fVal = screenComponent11.count;
         float fVal2 = screenComponent11.countAlt + 42 + 3;
         float fVal3 = 150.0F;
         float fVal4 = 30.0F;
         ScreenComponent.apply(
            drawContext, fVal, fVal2, fVal + fVal3, fVal2 + fVal4, 3.0F, 3.0F, 3.0F, 3.0F, -500561334, -502653366, fVal, fVal2, fVal + fVal3 * 0.4F, fVal2 + fVal4
         );
         String str = "no slop yet" + ".".repeat(1 + (int)(ScreenComponent20.abv * 2.0F) % 3);
         ScreenComponent20.apply(
            drawContext, this.textRenderer, str, fVal + 5.0F, fVal2 + 5.0F, 9.5F, ScreenComponent20.computeInt(0.2F, 0.6F, 1.0F), true, false
         );
         ScreenComponent20.apply(drawContext, this.textRenderer, "modules are on the way", fVal + 5.0F, fVal2 + 17.0F, 8.0F, -1711276033, false, false);
      }
   }

   public static void apply(DrawContext drawContext, float f, float g, float h, int i) {
      float[] fValArr = new float[16];

      for (int num = 0; num < 8; num++) {
         double dVal = (Math.PI / 4) * num - (Math.PI / 2);
         float fVal = num % 2 == 0 ? h : h * 0.3F;
         fValArr[num * 2] = f + fVal * (float)Math.cos(dVal);
         fValArr[num * 2 + 1] = g + fVal * (float)Math.sin(dVal);
      }

      ScreenComponent.apply(drawContext, i, fValArr);
   }

   public static float computeFloat(int i, int j) {
      double dVal = Math.sin(i * 91.7 + j * 47.3) * 43758.5453;
      return (float)(dVal - Math.floor(dVal));
   }
}
