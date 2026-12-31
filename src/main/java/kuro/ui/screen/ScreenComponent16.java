package kuro.ui.screen;

import java.util.Comparator;
import kuro.cosmetics.knife.KnifeComponent2;
import kuro.cosmetics.knife.KnifeComponent6;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public final class ScreenComponent16 {
   public static final float agf = 17.0F;
   public static final float agg = 120.0F;
   public static final float[] agh = KnifeComponent2.computeAlt(-0.45F, 0.75F, 0.5F);
   public final KnifeComponent2 agi = new KnifeComponent2();
   public final float[] agj = new float[3];
   public float agk;
   public float agl;
   public float agm;
   public float agn;
   public float ago;
   public float agp;
   public float amount;

   public void apply(DrawContext drawContext, TextRenderer textRenderer, float f, float g, float h, float i, float j, float k, int l) {
      this.amount = h;
      this.ago = f;
      this.agp = g;
      float fVal = (float)Math.toRadians(i);
      float fVal2 = (float)Math.toRadians(j);
      this.agk = (float)Math.cos(fVal);
      this.agl = (float)Math.sin(fVal);
      this.agm = (float)Math.cos(fVal2);
      this.agn = (float)Math.sin(fVal2);
      KnifeComponent6.Part part = KnifeComponent6.Part.compute(k, l);
      this.agi.update();
      float[][] fValArr = KnifeComponent6.compute(this.agi, part);

      for (KnifeComponent2.Part part2 : this.agi.Hx) {
         float fVal3 = 0.0F;
         int num = 0;

         for (KnifeComponent2.Entry mapEntry : part2.HH) {
            for (byte byteVal = 0; byteVal < mapEntry.HBAlt().length; byteVal += 3) {
               this.apply(mapEntry.HBAlt()[byteVal], mapEntry.HBAlt()[byteVal + 1], mapEntry.HBAlt()[byteVal + 2]);
               fVal3 += this.agj[2];
               num++;
            }
         }

         part2.HK = num == 0 ? 0.0F : fVal3 / num;
      }

      this.agi.Hx.sort(Comparator.comparingDouble(arg -> arg.HK));
      this.apply(drawContext);

      for (KnifeComponent2.Part part3 : this.agi.Hx) {
         for (KnifeComponent2.Entry mapEntry2 : part3.HI) {
            this.apply(drawContext, mapEntry2, false);
         }

         for (KnifeComponent2.Entry mapEntry3 : part3.HH) {
            this.apply(drawContext, mapEntry3, true);
         }

         for (KnifeComponent2.Entry mapEntry4 : part3.HJ) {
            this.apply(drawContext, mapEntry4, true);
         }
      }

      this.apply(drawContext, textRenderer, fValArr[0], "6", part.Ih);
      this.apply(drawContext, textRenderer, fValArr[1], "7", part.Ii);
   }

   public void apply(float f, float g, float h) {
      float fVal = f * this.agk + h * this.agl;
      float fVal2 = -f * this.agl + h * this.agk;
      float fVal3 = g - 17.0F;
      this.agj[0] = fVal;
      this.agj[1] = fVal3 * this.agm - fVal2 * this.agn;
      this.agj[2] = fVal3 * this.agn + fVal2 * this.agm;
   }

   public void apply(DrawContext drawContext, KnifeComponent2.Entry arg, boolean bl) {
      float[] fValArr = arg.HBAlt();
      int num = fValArr.length / 3;
      float[] fValArr2 = new float[num * 2];
      float fVal = 0.0F;
      float fVal2 = 0.0F;
      float fVal3 = 0.0F;

      for (int num2 = 0; num2 < num; num2++) {
         this.apply(fValArr[num2 * 3], fValArr[num2 * 3 + 1], fValArr[num2 * 3 + 2]);
         fVal += this.agj[0];
         fVal2 += this.agj[1];
         fVal3 += this.agj[2];
         float fVal4 = 120.0F / (120.0F - this.agj[2]);
         fValArr2[num2 * 2] = this.ago + this.agj[0] * this.amount * fVal4;
         fValArr2[num2 * 2 + 1] = this.agp - this.agj[1] * this.amount * fVal4;
      }

      fVal /= num;
      fVal2 /= num;
      fVal3 /= num;
      float fVal5 = arg.HGAlt() * this.agk + arg.getFloatAlt() * this.agl;
      float fVal6 = -arg.HGAlt() * this.agl + arg.getFloatAlt() * this.agk;
      float fVal7 = arg.getFloat() * this.agm - fVal6 * this.agn;
      float fVal8 = arg.getFloat() * this.agn + fVal6 * this.agm;
      if (!(fVal5 * -fVal + fVal7 * -fVal2 + fVal8 * (120.0F - fVal3) <= 0.0F)) {
         int num3 = arg.HCAlt();
         if (bl) {
            float fVal9 = Math.max(0.0F, fVal5 * agh[0] + fVal7 * agh[1] + fVal8 * agh[2]);
            num3 = KnifeComponent2.computeInt(num3, arg.getFloatNext() + (1.0F - arg.getFloatNext()) * (0.5F + 0.55F * fVal9));
         }

         ScreenComponent.apply(drawContext, num3, fValArr2);
      }
   }

   public void apply(DrawContext drawContext) {
      byte byteVal = 24;
      float[] fValArr = new float[byteVal * 2];

      for (int num = 0; num < byteVal; num++) {
         double dVal = (Math.PI * 2) * num / byteVal;
         this.apply(7.0F * (float)Math.cos(dVal), 0.0F, 0.5F + 3.6F * (float)Math.sin(dVal));
         float fVal = 120.0F / (120.0F - this.agj[2]);
         fValArr[num * 2] = this.ago + this.agj[0] * this.amount * fVal;
         fValArr[num * 2 + 1] = this.agp - this.agj[1] * this.amount * fVal;
      }

      ScreenComponent.apply(drawContext, 1711276032, fValArr);
   }

   public void apply(DrawContext drawContext, TextRenderer textRenderer, float[] fs, String string, float f) {
      this.apply(fs[0], fs[1] + 3.6F + Math.max(0.0F, f) * 0.8F, fs[2]);
      float fVal = 120.0F / (120.0F - this.agj[2]);
      float fVal2 = this.ago + this.agj[0] * this.amount * fVal;
      float fVal3 = this.agp - this.agj[1] * this.amount * fVal;
      float fVal4 = this.amount * (2.6F + 1.4F * Math.max(0.0F, f));
      float fVal5 = ScreenComponent20.computeInt(textRenderer, string, fVal4, true);
      float fVal6 = fVal2 - fVal5 / 2.0F;
      float fVal7 = fVal3 - fVal4 / 2.0F;
      float fVal8 = Math.max(0.6F, fVal4 * 0.07F);

      for (int num = -1; num <= 1; num++) {
         for (int num2 = -1; num2 <= 1; num2++) {
            if (num != 0 || num2 != 0) {
               ScreenComponent20.apply(drawContext, textRenderer, string, fVal6 + num * fVal8, fVal7 + num2 * fVal8, fVal4, -15331317, true, false);
            }
         }
      }

      ScreenComponent20.apply(drawContext, textRenderer, string, fVal6, fVal7, fVal4, f > 0.0F ? -7859 : -1, true, false);
   }
}
