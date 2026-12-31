package kuro.ui.theme;

import java.util.List;
import java.util.function.IntConsumer;
import kuro.render.draw.DrawComponent;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent6;

public class ThemeComponent14 {
   public List<String> amx = List.of();
   public int amy;
   public IntConsumer amz;
   public ThemeComponent12 amA;
   public boolean Yw;
   public boolean amB;
   public double amC;
   public double QB;
   public double amD;
   public double amE;
   public double Qy = 1.0;
   public final LayoutComponent6 amF = LayoutComponent6.compute(160.0, LayoutApi.PX);
   public final LayoutComponent6 amG = new LayoutComponent6(2, 240.0, LayoutApi.PU);
   public DrawData.Part[] amH = new DrawData.Part[0];
   public DrawData.Part[] amI = new DrawData.Part[0];
   public int amJ = -1;

   public void apply(ThemeComponent12 arg, double[] ds, double d, int i, List<String> list, int j, IntConsumer intConsumer) {
      this.amA = arg;
      this.amx = list;
      this.amy = j;
      this.amz = intConsumer;
      this.Qy = d;
      this.amH = new DrawData.Part[list.size()];
      this.amI = new DrawData.Part[list.size()];

      for (int num = 0; num < list.size(); num++) {
         this.amH[num] = new DrawData.Part(120.0, LayoutApi.PX);
         this.amI[num] = new DrawData.Part(120.0, LayoutApi.PX);
      }

      double dVal = 0.0;

      for (String str : list) {
         dVal = Math.max(dVal, ThemeComponent23.arJ.computeDouble(str) + 12.0 + 11.0);
      }

      this.amD = Math.max(ds[2] / d, 14.0 + dVal + 9.0 + 4.0 + 1.0);
      this.amE = list.size() * 28 + 10;
      this.amC = ds[0];
      double dVal2 = ds[1] + ds[3];
      this.amB = dVal2 + 6.0 + this.amE * d > i - 8;
      this.QB = this.amB ? ds[1] - 5.0 * d - this.amE : dVal2 + 5.0 * d;
      this.Yw = true;
      this.amJ = -1;
   }

   public void close() {
      this.Yw = false;
      this.amJ = -1;
   }

   public double[] get() {
      return new double[]{this.amB ? 4.0 : -4.0, 0.92};
   }

   public double[] compute(double d, double e) {
      double dVal = this.amB ? this.amE : 0.0;
      return new double[]{(d - this.amC) / this.Qy, (e - (this.QB + dVal)) / this.Qy + dVal};
   }

   public boolean matches(double d, double e) {
      if (!this.Yw) {
         return false;
      }

      double[] dValArr = this.compute(d, e);
      return dValArr[0] >= 0.0 && dValArr[0] < this.amD && dValArr[1] >= 0.0 && dValArr[1] < this.amE;
   }

   public int computeInt(double d, double e) {
      if (!this.matches(d, e)) {
         return -1;
      }

      double[] dValArr = this.compute(d, e);
      int num = (int)Math.floor((dValArr[1] - 5.0) / 28.0);
      return dValArr[0] >= 5.0 && dValArr[0] < this.amD - 5.0 && num >= 0 && num < this.amx.size() && dValArr[1] >= 5.0 ? num : -1;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void apply(double d) {
      double dVal = this.amF.computeDouble(this.Yw ? 1.0 : 0.0, d);
      double[] dValArr = this.amG.compute(this.Yw ? new double[]{0.0, 1.0} : this.get(), d);
      int num;
      if (!(dVal <= 0.001)) {
         if (this.amx.isEmpty()) {
            return;
         }

         num = -89593465 + 1036317341;

         double dVal2 = 0.0;
         label115:
         while (true) {
            switch (num) {
               case 946723876:
               default:
                  if (this.amB) {
                     dVal2 = this.amE;
                     break label115;
                  }

                  num = -1723768274 ^ -96839733;
                  break;
               case 1669019109:
                  dVal2 = 0.0;
                  break label115;
            }
         }

         double dVal3 = dVal2;
         DrawComponent9.updateAlt();
         DrawComponent9.updateSub();
         DrawComponent9.apply(this.amC, this.QB);
         DrawComponent9.apply(0.0, dVal3);
         DrawComponent9.applyAlt(this.Qy, this.Qy);
         DrawComponent9.apply(0.0, dValArr[0]);
         DrawComponent9.applyAlt(1.0, dValArr[1]);
         DrawComponent9.apply(0.0, -dVal3);
         DrawComponent9.apply(dVal);
         DrawComponent9.apply(0.0, 0.0, this.amD, this.amE, 8.0, 0.0, 16.0, 36.0, 0.0, DrawData.compute(0, 0, 0, 0.55));
         DrawComponent9.apply(0.0, 0.0, this.amD, this.amE, 8.0, ThemeComponent23.compute("#15151a"), ThemeComponent23.compute("#303037"));
         int num2 = 0;

         label106:
         while (num2 < this.amx.size()) {
            if (this.Yw) {
               if (num2 == this.amJ) {
                  boolean flag = true;
                  boolean flag2 = num2 == this.amy;
                  DrawData drawData = this.amH[num2].compute(flag ? ThemeComponent23.compute("#202026") : ThemeComponent23.aqV, d);
                  DrawData drawData2 = this.amI[num2]
                     .compute(flag2 ? ThemeComponent23.getAlt() : (flag ? ThemeComponent23.aqU : ThemeComponent23.compute("#9a9aa4")), d);
                  double dVal4 = 5 + num2 * 28;
                  DrawComponent9.apply(5.0, dVal4, this.amD - 10.0, 28.0, 5.0, drawData);
                  ThemeComponent11.computeDoubleAlt(ThemeComponent23.arJ, this.amx.get(num2), 14.0, dVal4 + 14.0, drawData2);
                  if (flag2) {
                     DrawComponent9.apply(DrawComponent.atR, this.amD - 5.0 - 9.0 - 11.0, dVal4 + 8.5, 11.0, 24.0, 2.2, drawData2);
                     num2++;
                     num = -2119447808 - -1224016420;
                  } else {
                     num = 473376151 - -459618746;
                  }
               } else {
                  num = -80419624 ^ 394475898;
               }
            } else {
               num = -80419624 ^ 394475898;
            }

            while (true) {
               switch (num) {
                  case -895431388:
                  default:
                     continue label106;
                  case -323494494:
                     boolean flag3 = false;
                     boolean flag4 = num2 == this.amy;
                     DrawData drawData3 = this.amH[num2].compute(flag3 ? ThemeComponent23.compute("#202026") : ThemeComponent23.aqV, d);
                     DrawData drawData4 = this.amI[num2]
                        .compute(flag4 ? ThemeComponent23.getAlt() : (flag3 ? ThemeComponent23.aqU : ThemeComponent23.compute("#9a9aa4")), d);
                     double dVal5 = 5 + num2 * 28;
                     DrawComponent9.apply(5.0, dVal5, this.amD - 10.0, 28.0, 5.0, drawData3);
                     ThemeComponent11.computeDoubleAlt(ThemeComponent23.arJ, this.amx.get(num2), 14.0, dVal5 + 14.0, drawData4);
                     if (flag4) {
                        DrawComponent9.apply(DrawComponent.atR, this.amD - 5.0 - 9.0 - 11.0, dVal5 + 8.5, 11.0, 24.0, 2.2, drawData4);
                        num2++;
                        num = -2119447808 - -1224016420;
                     } else {
                        num = 473376151 - -459618746;
                     }
                     continue;
                  case 932994897:
               }

               num2++;
               num = -2119447808 - -1224016420;
            }
         }

         num = 2057644327 ^ 1918940062;
      } else {
         num = -937159931 - -1253860709;
      }

      switch (num) {
         case 147167929:
         default:
            DrawComponent9.updateMain();
            return;
         case 316700778:
      }
   }
}
