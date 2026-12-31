package kuro.ui.theme;

import kuro.module.registry.RegistryComponent4;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent5;
import kuro.ui.layout.LayoutComponent6;

public class ThemeComponent8 extends ThemeComponent12 {
   public final RegistryComponent4 arO;
   public final LayoutComponent5 arP;
   public final LayoutComponent5 arQ = new LayoutComponent5(550.0, LayoutApi.PU, LayoutComponent5.Mode.PA);
   public final DrawData.Part arR = new DrawData.Part(200.0, LayoutApi.PX);
   public final DrawData.Part arS = new DrawData.Part(250.0, LayoutApi.PX);
   public final DrawData.Part arT = new DrawData.Part(200.0, LayoutApi.PX);
   public final DrawData.Part arU = new DrawData.Part(200.0, LayoutApi.PX);
   public final DrawData.Part arV = new DrawData.Part(300.0, LayoutApi.PU);
   public final DrawData.Part arW = new DrawData.Part(250.0, LayoutApi.PX);
   public final LayoutComponent6 arX = LayoutComponent6.compute(180.0, LayoutApi.PU);
   public final LayoutComponent6 arY = LayoutComponent6.compute(350.0, LayoutApi.PV);
   public final LayoutComponent6 arZ = LayoutComponent6.compute(380.0, LayoutApi.PV);

   public ThemeComponent8(RegistryComponent4 arg, int i, boolean bl, double d) {
      this.arO = arg;
      this.ana = ThemeComponent12.Mode.anc;
      this.arP = bl ? new LayoutComponent5(200.0, Math.min(i, 8) * 8 + d, LayoutApi.PU, LayoutComponent5.Mode.PB, false) : null;
      if (this.arP != null) {
         this.arP.updateAlt();
      }
   }

   @Override
   public boolean checkAlt() {
      ThemeComponent15.aki.applyAlt(this.arO);
      return true;
   }

   @Override
   public boolean checkNext() {
      ThemeComponent15.aki.apply(this.arO);
      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void apply(double d) {
      boolean flag2 = this.arO.check_36();
      boolean flag3 = this.arO == ThemeComponent15.aki.get();
      DrawData drawData;
      if (flag3) {
         drawData = ThemeComponent23.aqP;
      } else {
         int num = 1891199807 + 217440898;

         label170:
         while (true) {
            switch (num) {
               case 403307950:
               default:
                  drawData = ThemeComponent23.aqP;
                  break label170;
               case 2108640705:
            }

            if (this.amY) {
               drawData = ThemeComponent23.aqQ;
               break;
            }

            num = -1323617828 + 1726925778;
         }
      }

      DrawData drawData2 = this.arR.compute(drawData, d);
      if (flag3) {
         drawData = ThemeComponent23.getNext();
      } else {
         int num2 = 294542930 ^ 642983102;

         label160:
         while (true) {
            switch (num2) {
               case -956588347:
               default:
                  drawData = ThemeComponent23.Sc;
                  break label160;
               case 937261804:
            }

            if (this.amY) {
               drawData = ThemeComponent23.aqR;
               break;
            }

            num2 = -521767387 - 434820960;
         }
      }

      DrawData drawData3 = this.arS.compute(drawData, d);
      if (flag2) {
         drawData = ThemeComponent23.RN;
      } else {
         int num3 = 1881520787 - 2009003747;

         label149:
         while (true) {
            switch (num3) {
               case -127482960:
               default:
                  if (this.amY) {
                     drawData = ThemeComponent23.compute("#d6d6dd");
                     break label149;
                  }

                  num3 = 2113585186 + -13595101;
                  break;
               case 2099990085:
                  drawData = ThemeComponent23.compute("#8e8e98");
                  break label149;
            }
         }
      }

      DrawData drawData4 = this.arT.compute(drawData, d);
      DrawData drawData5 = this.arU.compute(flag2 ? ThemeComponent23.aqS : ThemeComponent23.aqT, d);
      DrawData drawData6 = this.arV.compute(flag2 ? ThemeComponent23.getAlt() : ThemeComponent23.compute("#2b2b32"), d);
      if (flag2) {
         drawData = ThemeComponent23.aqU;
      } else {
         int num4 = -774245828 - 561086161;

         label137:
         while (true) {
            switch (num4) {
               case -1335331989:
               default:
                  if (this.amY) {
                     drawData = ThemeComponent23.compute("#8a8a94");
                     break label137;
                  }

                  num4 = -1359636734 + 123064927;
                  break;
               case -1236571807:
                  drawData = ThemeComponent23.compute("#6c6c76");
                  break label137;
            }
         }
      }

      DrawData drawData7;
      double dVal;
      double dVal2;
      label128: {
         drawData7 = this.arW.compute(drawData, d);
         double dVal3 = this.arX.computeDouble(this.flag ? 0.975 : 1.0, d);
         dVal = this.arY.computeDouble(flag2 ? 1.0 : 0.0, d);
         dVal2 = this.arZ.computeDouble(flag2 ? 11.0 : 0.0, d);
         DrawComponent9.updateAlt();
         int num5;
         if (this.arP == null) {
            double dVal4 = Double.NaN;
            if (!Double.isNaN(dVal4)) {
               DrawComponent9.apply(dVal4);
               DrawComponent9.apply(0.0, 4.0 * (1.0 - dVal4));
               DrawComponent9.updateSub();
               break label128;
            }

            num5 = 1583201684 + -2074777949;
         } else {
            num5 = 2121233821 - -355477766;
         }

         label125:
         while (true) {
            switch (num5) {
               case -1818255709:
               default:
                  double dVal5 = this.arP.computeDoubleNext(d);
                  if (!Double.isNaN(dVal5)) {
                     DrawComponent9.apply(dVal5);
                     DrawComponent9.apply(0.0, 4.0 * (1.0 - dVal5));
                     DrawComponent9.updateSub();
                     break label125;
                  }

                  num5 = 1583201684 + -2074777949;
                  break;
               case -491576265:
                  if (dVal3 != 1.0) {
                     DrawComponent9.updateSub();
                     DrawComponent9.apply(dVal3, dVal3, this.value + this.RG / 2.0, this.valueAlt + this.valueNext / 2.0);
                  }
                  break label125;
            }
         }
      }

      DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 8.0, drawData2);
      if (flag3) {
         DrawComponent9.apply(
            this.value + 1.0,
            this.valueAlt + 1.0,
            this.RG - 2.0,
            this.valueNext - 2.0,
            7.0,
            ThemeComponent23.getMain(),
            ThemeComponent23.getAlt().computeAlt(0.0),
            0.8
         );
      }

      DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 8.0, 1.0, drawData3);
      if (dVal > 0.001) {
         DrawComponent9.updateAlt();
         DrawComponent9.updateSub();
         DrawComponent9.apply(1.0, dVal, this.value + 1.0, this.valueAlt + 20.0);
         DrawComponent9.apply(this.value, this.valueAlt + 12.0, 2.0, 16.0, 2.0, ThemeComponent23.getAlt());
         DrawComponent9.updateMain();
      }

      double dVal6 = this.valueAlt + 20.0;
      double dVal7 = this.value + this.RG - 11.0;
      double dVal8 = dVal7 - 26.0;
      String str = ThemeComponent6.matches(this.arO.getInt()) ? ThemeComponent6.formatText(this.arO) : "";
      double dVal9 = ThemeComponent23.aru.computeDouble(str);
      String str2 = ThemeComponent15.aki.checkExtra() ? ThemeComponent6.compute(this.arO).getText() : null;
      double dVal10 = str2 == null ? 0.0 : ThemeComponent23.art.computeDouble(str2);
      double dVal11 = dVal8 - 8.0 - dVal9 - 8.0 - (this.value + 14.0) - (str2 == null ? 0.0 : dVal10 + 8.0);
      String str3 = ThemeComponent23.ars.formatText(this.arO.getTextNext(), dVal11);
      double dVal12 = Math.min(ThemeComponent23.ars.computeDouble(this.arO.getTextNext()), Math.max(0.0, dVal11));
      ThemeComponent11.computeDoubleAlt(ThemeComponent23.ars, str3, this.value + 14.0, dVal6, drawData4);
      if (str2 != null) {
         ThemeComponent11.computeDoubleAlt(ThemeComponent23.art, str2, this.value + 14.0 + dVal12 + 8.0, dVal6, ThemeComponent23.aqT);
      }

      if (!str.isEmpty()) {
         ThemeComponent11.computeDoubleAlt(ThemeComponent23.aru, str, dVal8 - 8.0 - dVal9, dVal6, drawData5);
      }

      DrawComponent9.apply(dVal8, this.valueAlt + 12.5, 26.0, 15.0, 7.5, drawData6);
      DrawComponent9.apply(dVal8 + 2.0 + 5.5 + dVal2, this.valueAlt + 12.5 + 2.0 + 5.5, 5.5, drawData7);
      double dVal13 = this.arQ.computeDoubleNext(d);
      if (!Double.isNaN(dVal13)) {
         DrawComponent9.updateAlt();
         DrawComponent9.updateSub();
         DrawComponent9.apply(0.9 * (1.0 - dVal13));
         double dVal14 = 1.0 + 0.04 * dVal13;
         DrawComponent9.apply(dVal14, dVal14, this.value + this.RG / 2.0, this.valueAlt + this.valueNext / 2.0);
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 8.0, 1.0, ThemeComponent23.getAlt());
         DrawComponent9.updateMain();
      }

      DrawComponent9.updateMain();
   }
}
