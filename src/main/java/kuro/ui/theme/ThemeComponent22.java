package kuro.ui.theme;

import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent5;

public class ThemeComponent22 extends ThemeComponent12 {
   public final LayoutComponent5 aml = new LayoutComponent5(380.0, LayoutApi.PU, LayoutComponent5.Mode.Pz);
   public final LayoutComponent5 amm = new LayoutComponent5(380.0, LayoutApi.PU, LayoutComponent5.Mode.Pz);
   public final ThemeComponent22.Part amn = new ThemeComponent22.Part();
   public String amo = "0";
   public String amp = "";

   public ThemeComponent22() {
      this.compute(1.0, 509.0, 898.0, 30.0);
      this.compute(this.amn);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void apply(double d) {
      DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 0.0, ThemeComponent23.aqO);
      DrawComponent9.apply(this.value, this.valueAlt, this.RG, 1.0, 0.0, ThemeComponent23.Sc);
      double dVal = this.valueAlt + 1.0 + 14.5;
      DrawComponent9.apply(15.0, dVal - 2.5, 5.0, 5.0, 2.5, 0.0, 0.0, 8.0, 0.0, ThemeComponent23.getAlt());
      DrawComponent9.apply(17.5, dVal, 2.5, ThemeComponent23.getAlt());
      DrawData2 drawData2 = ThemeComponent23.arH;
      double dVal2 = ThemeComponent11.computeDouble(drawData2, dVal) + drawData2.getDoubleMain();
      double dVal3 = 28.0;
      dVal3 += this.computeDouble(this.aml, this.amo, dVal3, dVal2, d);
      dVal3 += DrawComponent9.computeDouble(drawData2, " active · ", dVal3, dVal2, ThemeComponent23.aqS);
      this.computeDouble(this.amm, this.amp, dVal3, dVal2, d);
      DrawData2 drawData22 = ThemeComponent23.arG;
      DrawData2 drawData23 = ThemeComponent23.arI;
      double dVal4 = ThemeComponent11.computeDouble(drawData22, dVal) + drawData22.getDoubleMain();
      String[][] strArr = new String[][]{{"LMB", "toggle"}, {"RMB", "edit"}, {ThemeComponent15.aki.getTextAlt(), "close"}};
      double[] dValArr = new double[3];
      double dVal5 = 0.0;

      for (int num = 0; num < 3; num++) {
         dValArr[num] = drawData23.computeDouble(strArr[num][0]) + 12.0 + 5.0 + drawData22.computeDouble(strArr[num][1]);
         dVal5 += dValArr[num] + (num > 0 ? 14 : 0);
      }

      double dVal6 = 885.0 - dVal5;
      int num2 = 0;

      label58:
      while (num2 < 3) {
         int num3;
         if (num2 == 2) {
            this.amn.compute(dVal6, ThemeComponent11.computeDouble(drawData22, dVal), dValArr[num2], drawData22.getDoubleCore());
            if (num2 == 2) {
               DrawData drawData = this.amn.amq.compute(this.amn.amY ? ThemeComponent23.aqU : ThemeComponent23.aqS, d);
               double dVal7 = drawData23.computeDouble(strArr[num2][0]) + 12.0;
               double dVal8 = dVal4 - drawData23.auSAlt() - 2.0 - 1.0;
               DrawComponent9.apply(dVal6, dVal8, dVal7, drawData23.getDoubleAlt() + 6.0, 4.0, 1.0, ThemeComponent23.compute("#36363d"));
               DrawComponent9.computeDouble(drawData23, strArr[num2][0], dVal6 + 6.0, dVal4, ThemeComponent23.RZ);
               DrawComponent9.computeDouble(drawData22, strArr[num2][1], dVal6 + dVal7 + 5.0, dVal4, drawData);
               dVal6 += dValArr[num2] + 14.0;
               num2++;
               num3 = -2093123942 + 2027803985;
            } else {
               num3 = 944339709 + -570416198;
            }
         } else {
            num3 = 1167645911 ^ -1586083583;
         }

         while (true) {
            switch (num3) {
               case -454126122:
               default:
                  if (num2 == 2) {
                     DrawData drawData3 = this.amn.amq.compute(this.amn.amY ? ThemeComponent23.aqU : ThemeComponent23.aqS, d);
                     double dVal9 = drawData23.computeDouble(strArr[num2][0]) + 12.0;
                     double dVal10 = dVal4 - drawData23.auSAlt() - 2.0 - 1.0;
                     DrawComponent9.apply(dVal6, dVal10, dVal9, drawData23.getDoubleAlt() + 6.0, 4.0, 1.0, ThemeComponent23.compute("#36363d"));
                     DrawComponent9.computeDouble(drawData23, strArr[num2][0], dVal6 + 6.0, dVal4, ThemeComponent23.RZ);
                     DrawComponent9.computeDouble(drawData22, strArr[num2][1], dVal6 + dVal9 + 5.0, dVal4, drawData3);
                     dVal6 += dValArr[num2] + 14.0;
                     num2++;
                     num3 = -2093123942 + 2027803985;
                  } else {
                     num3 = 944339709 + -570416198;
                  }
                  continue;
               case -65319957:
                  continue label58;
               case 373923511:
            }

            DrawData drawData4 = ThemeComponent23.aqS;
            double dVal11 = drawData23.computeDouble(strArr[num2][0]) + 12.0;
            double dVal12 = dVal4 - drawData23.auSAlt() - 2.0 - 1.0;
            DrawComponent9.apply(dVal6, dVal12, dVal11, drawData23.getDoubleAlt() + 6.0, 4.0, 1.0, ThemeComponent23.compute("#36363d"));
            DrawComponent9.computeDouble(drawData23, strArr[num2][0], dVal6 + 6.0, dVal4, ThemeComponent23.RZ);
            DrawComponent9.computeDouble(drawData22, strArr[num2][1], dVal6 + dVal11 + 5.0, dVal4, drawData4);
            dVal6 += dValArr[num2] + 14.0;
            num2++;
            num3 = -2093123942 + 2027803985;
         }
      }

      ThemeComponent.apply(this.amn, 0.0);
   }

   public double computeDouble(LayoutComponent5 arg, String string, double d, double e, double f) {
      double dVal = arg.computeDoubleNext(f);
      DrawComponent9.updateAlt();
      if (!Double.isNaN(dVal)) {
         DrawComponent9.apply(0.2 + 0.8 * dVal);
         DrawComponent9.apply(0.0, -4.0 * (1.0 - dVal));
      }

      double dVal2 = DrawComponent9.computeDouble(ThemeComponent23.arH, string, d, e, ThemeComponent23.RZ);
      DrawComponent9.updateMain();
      return dVal2;
   }

   public void apply(int i, boolean bl) {
      this.amo = String.valueOf(i);
      if (bl) {
         this.aml.updateAlt();
      }
   }

   public void apply(String string, boolean bl) {
      this.amp = string;
      if (bl) {
         this.amm.updateAlt();
      }
   }

   public static class Part extends ThemeComponent12 {
      public final DrawData.Part amq = new DrawData.Part(200.0, LayoutApi.PX);

      public Part() {
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         ThemeComponent15.aki.update_18();
         return true;
      }
   }
}
