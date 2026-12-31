package kuro.ui.theme;

import kuro.render.draw.DrawComponent7;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent6;

public class ThemeComponent4 extends ThemeComponent12 {
   public final boolean amr;
   public final Runnable ams;
   public DrawComponent7 XK;
   public String text;
   public final DrawData.Part amt = new DrawData.Part(150.0, LayoutApi.PX);
   public final DrawData.Part amu = new DrawData.Part(150.0, LayoutApi.PX);
   public final LayoutComponent6 amv = LayoutComponent6.compute(150.0, LayoutApi.PX);

   public ThemeComponent4(DrawComponent7 arg, boolean bl, String string, Runnable runnable) {
      this.XK = arg;
      this.amr = bl;
      this.text = string;
      this.ams = runnable;
      this.ana = ThemeComponent12.Mode.anc;
   }

   @Override
   public boolean check() {
      return true;
   }

   @Override
   public boolean checkAlt() {
      this.ams.run();
      return true;
   }

   @Override
   public boolean matches(double d, double e, int i) {
      return true;
   }

   @Override
   public boolean checkExtra() {
      return true;
   }

   @Override
   public void apply(double d) {
      DrawData drawData;
      DrawData drawData2;
      label31: {
         drawData = this.amt.compute(this.amY ? ThemeComponent23.aqU : ThemeComponent23.compute("#85858f"), d);
         int num;
         if (this.amY) {
            if (this.amr) {
               drawData2 = ThemeComponent23.getAlt();
               break label31;
            }

            num = 1567990075 - 187338043;
         } else {
            num = -899620035 + -463182609;
         }

         switch (num) {
            case -1362802644:
            default:
               drawData2 = ThemeComponent23.aqV;
               break;
            case 1380652032:
               drawData2 = ThemeComponent23.compute("#1c1c21");
         }
      }

      DrawData drawData3 = this.amu.compute(drawData2, d);
      double dVal = this.amv.computeDouble(this.flag ? 0.9 : 1.0, d);
      DrawComponent9.updateAlt();
      if (dVal != 1.0) {
         DrawComponent9.updateSub();
         DrawComponent9.apply(dVal, dVal, this.value + this.RG / 2.0, this.valueAlt + this.valueNext / 2.0);
      }

      DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 6.0, drawData3);
      DrawComponent9.apply(this.XK, this.value + 6.5, this.valueAlt + 6.5, 15.0, 24.0, 1.7, drawData);
      ThemeComponent.apply(this, 6.0);
      DrawComponent9.updateMain();
   }
}
