package kuro.ui.theme;

import java.util.ArrayList;
import java.util.List;
import kuro.module.registry.RegistryComponent4;
import kuro.render.draw.DrawComponent9;

public class ThemeComponent16 extends ThemeComponent12 {
   public static final double amK = 107.0 + ThemeComponent23.arq.getDoubleCore() + 9.0;
   public final ThemeComponent7 amL = new ThemeComponent7();
   public final ThemeComponent2 amM = new ThemeComponent2();
   public final List<ThemeComponent8> amN = new ArrayList<>();
   public String amO;

   public ThemeComponent16() {
      this.compute(159.0, 47.0, 440.0, 462.0);
      this.compute(this.amL);
      this.compute(this.amM);
      this.amM.compute(171.0, amK, 419.0, 509.0 - amK);
      this.amM.apG = () -> ThemeComponent15.aki.update_10();
   }

   public void apply(List<RegistryComponent4> list, boolean bl, double d, String string) {
      this.amM.updateExtra();
      this.amN.clear();
      this.amO = list.isEmpty() ? "No modules match “" + string + "”" : null;

      for (int num = 0; num < list.size(); num++) {
         this.amN.add(this.amM.compute(new ThemeComponent8((RegistryComponent4)list.get(num), num, bl, d)));
      }

      this.update();
      this.amM.updateAlt();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void update() {
      double dVal;
      double dVal2;
      label36: {
         int num = (this.amN.size() + 1) / 2;
         if (this.amO != null) {
            dVal = 40.0 + ThemeComponent23.arv.getDoubleCore() + 40.0 + 12.0;
            label28:
            switch (-1151988086 ^ -580770585) {
               case 37586771:
               default:
                  dVal2 = 0.0;
                  break label36;
               case 1714694765:
            }
         } else {
            dVal = num * 40 + Math.max(0, num - 1) * 6 + 12;
         }

         label33:
         while (true) {
            double dVal3 = dVal;
            this.amM.apw = dVal3;
            dVal = 415.0;
            if (this.amM.checkSub()) {
               dVal2 = 4.0;
               break;
            }

            switch (1573307067 - 1535720296) {
               case 37586771:
               default:
                  dVal2 = 0.0;
                  break label33;
               case 1714694765:
            }
         }
      }

      double dVal4 = dVal - dVal2;
      double dVal5 = (dVal4 - 6.0) / 2.0;

      for (int num2 = 0; num2 < this.amN.size(); num2++) {
         int num3 = num2 / 2;
         int num4 = num2 % 2;
         this.amN.get(num2).compute(171.0 + num4 * (dVal5 + 6.0), amK + num3 * 46, dVal5, 40.0);
      }
   }

   public ThemeComponent8 compute(RegistryComponent4 arg) {
      label23:
      for (ThemeComponent8 themeComponent8 : this.amN) {
         if (themeComponent8.arO == arg) {
            return themeComponent8;
         }

         int num = 2113512164 - -1360923299;

         while (true) {
            switch (num) {
               case -820531833:
               default:
                  num = -1726590876 + -763284267;
                  break;
               case 1805092153:
                  continue label23;
            }
         }
      }

      return null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void apply(double d) {
      DrawComponent9.apply(this.value + this.RG - 1.0, this.valueAlt, 1.0, this.valueNext, 0.0, ThemeComponent23.Sc);
      this.amL.apply(d);
      double dVal = 107.0 + ThemeComponent23.arq.getDoubleMain();
      List list2 = ThemeComponent15.aki.getList();
      if (ThemeComponent15.aki.checkExtra()) {
         DrawComponent9.computeDouble(ThemeComponent23.arq, "Results", 173.0, dVal, ThemeComponent23.RN);
         String str = list2.size() + " found";
         DrawComponent9.computeDouble(ThemeComponent23.arr, str, 584.0 - ThemeComponent23.arr.computeDouble(str), dVal, ThemeComponent23.aqS);
      } else {
         ThemeComponent6.Entry mapEntry = ThemeComponent6.compute(ThemeComponent15.aki.getText());
         DrawComponent9.computeDouble(ThemeComponent23.arq, mapEntry == null ? "" : mapEntry.getText(), 173.0, dVal, ThemeComponent23.RN);
         int num = 0;

         label41:
         for (RegistryComponent4 registryComponent4 : (Iterable<RegistryComponent4>)list2) {
            if (registryComponent4.check_36()) {
               num++;
            } else {
               label31:
               switch (-181130793 ^ -15446888) {
                  case 169895247:
                  default:
                     break;
                  case 1860187957:
                     continue;
               }
            }

            label36:
            while (true) {
               switch (-2011122147 - 423657192) {
                  case 169895247:
                  default:
                     break;
                  case 1860187957:
                     continue label41;
               }
            }
         }

         String str2 = String.valueOf(num);
         String str3 = " / " + list2.size();
         double dVal2 = 584.0 - ThemeComponent23.arr.computeDouble(str2 + str3);
         double dVal3 = DrawComponent9.computeDouble(ThemeComponent23.arr, str2, dVal2, dVal, ThemeComponent23.getAlt());
         DrawComponent9.computeDouble(ThemeComponent23.arr, str3, dVal2 + dVal3, dVal, ThemeComponent23.aqS);
      }

      this.update();
      this.amM.applyNext(d);
      this.amM.apply(d);
      if (this.amO != null) {
         double dVal4 = ThemeComponent23.arv.computeDouble(this.amO);
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(this.amM.value, this.amM.valueAlt, this.amM.RG, this.amM.valueNext);
         DrawComponent9.computeDoubleAlt(ThemeComponent23.arv, this.amO, 171.0 + (415.0 - dVal4) / 2.0, amK + 40.0, ThemeComponent23.aqS);
         DrawComponent9.updateMain();
      }
   }
}
