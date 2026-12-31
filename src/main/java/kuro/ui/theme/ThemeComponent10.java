package kuro.ui.theme;

import java.util.Locale;
import kuro.render.draw.DrawComponent;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent6;
import kuro.ui.widget.WidgetComponent5;

public final class ThemeComponent10 extends ThemeComponent12 {
   public static final double alu = 240.0;
   public static final double alv = 120.0;
   public static final double alw = 420.0;
   public static final double alx = 300.0;
   public static final double aly = 260.0;
   public static final double alz = 186.0;
   public static final double alA = 380.0;
   public static final double alB = 108.0;
   public static final double alC = 320.0;
   public static final double alD = 370.0;
   public static final int alE = 4194304;
   public static final DrawData2 alF = DrawData2.computeNext(10.5);
   public final LayoutComponent6 alG = LayoutComponent6.compute(160.0, LayoutApi.PX);
   public final ThemeComponent10.Part5 alH = new ThemeComponent10.Part5();
   public final ThemeComponent10.Part alI = new ThemeComponent10.Part();
   public final ThemeComponent10.Part7 alJ = new ThemeComponent10.Part7();
   public final ThemeComponent10.Part3 alK = new ThemeComponent10.Part3();
   public final ThemeComponent10.Part2 alL = new ThemeComponent10.Part2(this);
   public final ThemeComponent10.Part4 alM = new ThemeComponent10.Part4();
   public final ThemeComponent10.Part6 alN = new ThemeComponent10.Part6(this);
   public final ThemeComponent13 alO = new ThemeComponent13(40);
   public boolean flag;
   public String text = "";
   public String Ov = "";

   public ThemeComponent10() {
      this.compute(0.0, 0.0, 900.0, 540.0);
      this.compute(this.alH);
      this.alH.compute(this.alI);
      this.alH.compute(this.alJ);
      this.alH.compute(this.alK);
      this.alH.compute(this.alL);
      this.alH.compute(this.alM);
      this.alH.compute(this.alN);
   }

   public boolean checkSub() {
      return this.flag;
   }

   public void updateMain() {
      this.alG.applyAlt(0.0);
      this.flag = true;
      this.text = "";
      this.Ov = "";
      this.alO.text = "";
      this.alO.update();
      this.update();
   }

   public void close() {
      this.flag = false;
      this.alI.flag = false;
      this.alO.update();
   }

   @Override
   public ThemeComponent12 compute(double d, double e) {
      return this.flag ? super.compute(d, e) : null;
   }

   @Override
   public boolean checkAlt() {
      ThemeComponent15.aki.update_13();
      return true;
   }

   @Override
   public void apply(double d) {
      double dVal = this.alG.computeDouble(this.flag ? 1.0 : 0.0, d);
      if (!(dVal <= 0.001)) {
         DrawComponent9.updateAlt();
         DrawComponent9.apply(dVal);
         DrawComponent9.apply(0.0, 0.0, 900.0, 540.0, 0.0, DrawData.compute(0, 0, 0, 0.62));
         DrawComponent9.updateAlt();
         DrawComponent9.updateSub();
         double dVal2 = 0.98 + 0.02 * dVal;
         DrawComponent9.apply(dVal2, dVal2, 450.0, 270.0);
         this.alH.apply(d);
         DrawComponent9.updateMain();
         DrawComponent9.updateMain();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean matches(int i, boolean bl, boolean bl2) {
      if (!this.flag) {
         return false;
      }

      int num = -2010856768 - -2062717949;

      label125:
      while (true) {
         label121:
         while (true) {
            label118:
            switch (num) {
               case -303733116:
               default:
                  if (i == 257) {
                     if (!bl2) {
                        this.updateNext();
                        return true;
                     }

                     num = 401857259 + -1544400498;
                     break label121;
                  }

                  if (i == 335) {
                     if (!bl2) {
                        this.updateNext();
                        return true;
                     }

                     num = 401857259 + -1544400498;
                     break label121;
                  }

                  num = -146682099 ^ -545941907;

                  while (true) {
                     switch (num) {
                        case -2009771542:
                        default:
                           if (i == 86 && bl) {
                              this.updateSub();
                              return true;
                           }

                           num = 1749795689 - -378895563;
                           break label121;
                        case -972390803:
                           if (i == 259) {
                              label91:
                              switch (-780022776 ^ 1035475303) {
                                 case -617727816:
                                 default:
                                    this.updateAlt();
                                    return true;
                                 case -331754129:
                                    break label118;
                                 case 1947157308:
                                    break label125;
                              }
                           }

                           if (i == 261) {
                              break label118;
                           }

                           num = -1935270171 - 74501371;
                           continue;
                        case 674519392:
                     }

                     if (this.alO.flag) {
                        if (this.alO.matches(i, bl)) {
                           this.Ov = "";
                           return true;
                        }

                        num = -85076141 ^ -1167696978;
                        break label121;
                     }

                     num = 2138877320 ^ -1183394843;
                  }
               case 51861181:
                  if (i == 256) {
                     ThemeComponent15.aki.update_13();
                     return true;
                  }

                  num = 54238141 + 454627953;
                  continue;
               case 508866094:
                  if (i != 258) {
                     num = 1446143590 + -1749876706;
                     continue;
                  }

                  if (this.alO.flag) {
                     this.update();
                     num = 1711113102 - 133650959;
                     break label121;
                  }

                  switch (1856015249 ^ -1248939223) {
                     case -617727816:
                     default:
                        this.updateAlt();
                        return true;
                     case -331754129:
                        break;
                     case 1947157308:
                        break label125;
                  }
            }

            while (this.text.isEmpty()) {
               label110:
               switch (1279005331 + 668151977) {
                  case -617727816:
                  default:
                     this.updateAlt();
                     return true;
                  case -331754129:
                     break;
                  case 1947157308:
                     break label125;
               }
            }

            int num2 = this.text.offsetByCodePoints(this.text.length(), -1);
            this.text = this.text.substring(0, num2);
            break label125;
         }

         switch (num) {
            case -1142543239:
            default:
               return true;
            case 1082887421:
               return true;
            case 1577462143:
               return true;
            case 2128691252:
               return true;
         }
      }

      this.Ov = "";
      return true;
   }

   public boolean matches(int i) {
      if (!this.flag) {
         return false;
      }

      int num = 1959719659 + -228998579;

      while (true) {
         switch (num) {
            case 1496967630:
            default:
               if (i >= 32 && i != 127 && i != 10 && i != 13 && this.text.length() < 4194304) {
                  this.text = this.text + new String(Character.toChars(i));
                  this.Ov = "";
                  return true;
               }

               num = 1507662909 - 1299276879;
               break;
            case 1730721080:
               if (!this.alO.flag) {
                  num = 531025788 - -965941842;
                  continue;
               }

               if (this.alO.matches(i)) {
                  this.Ov = "";
                  return true;
               }

               num = -892468359 + 1251679402;
         }

         switch (num) {
            case 208386030:
            default:
               return true;
            case 359211043:
               return true;
         }
      }
   }

   public void update() {
      this.alO.update();
      this.alI.flag = true;
   }

   public void updateAlt() {
      this.alI.flag = false;
      this.alO.apply(this.alO.text);
   }

   public void updateSub() {
      String str = WidgetComponent5.getText();
      if (str.isBlank()) {
         this.Ov = "Clipboard is empty.";
      } else {
         int num = -260808673 + 1263561971;

         while (true) {
            switch (num) {
               case 530472106:
               default:
                  this.text = str.strip();
                  this.Ov = "";
                  this.update();
                  return;
               case 1002753298:
            }

            if (str.length() > 4194304) {
               this.Ov = "That config is too large.";
               return;
            }

            num = 1425808011 ^ 1264731681;
         }
      }
   }

   public void updateNext() {
      if (this.text.isBlank()) {
         this.Ov = "Paste a config first.";
      } else {
         if (ThemeComponent15.aki.formatText(this.text, this.alO.text) == null) {
            this.Ov = "Invalid config code or profile JSON.";
         }
      }
   }

   public String getText() {
      String str = this.text.stripLeading();
      if (str.startsWith("r1:")) {
         return "Share code";
      } else {
         return str.startsWith("{") ? "Profile JSON" : "Config text";
      }
   }

   public boolean checkMain() {
      String str = this.text.stripLeading();
      int num;
      if (!str.startsWith("r1:")) {
         if (str.startsWith("{")) {
            return true;
         }

         num = -1934934184 ^ -2122916146;
      } else {
         num = 478362102 + -1868437542;
      }

      switch (num) {
         case -1390075440:
         default:
            return true;
         case 232645014:
            return false;
      }
   }

   public String getTextAlt() {
      return this.text.isEmpty() ? "" : this.getText() + " · " + String.format(Locale.ROOT, "%,d", this.text.length()) + " chars";
   }

   public abstract class Base extends ThemeComponent12 {
      public final String alP;
      public final boolean alQ;
      public final DrawData.Part alR = new DrawData.Part(160.0, LayoutApi.PX);
      public final DrawData.Part alS = new DrawData.Part(160.0, LayoutApi.PX);
      public final DrawData.Part alT = new DrawData.Part(160.0, LayoutApi.PX);

      public Base(ThemeComponent10 arg, String string, boolean bl) {
         this.alP = string;
         this.alQ = bl;
         this.ana = ThemeComponent12.Mode.anc;
      }

      public boolean checkMain() {
         return true;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public void apply(double d) {
         boolean flag2;
         DrawData drawData;
         label87: {
            flag2 = this.checkMain();
            int num;
            if (this.alQ) {
               if (flag2) {
                  if (this.amY) {
                     drawData = ThemeComponent23.getAlt();
                     break label87;
                  }

                  num = 12501951 - -851144846;
               } else {
                  num = 1236645375 - -784292205;
               }
            } else {
               num = -1581085746 - -527008061;
            }

            label86:
            while (true) {
               switch (num) {
                  case -1054077685:
                  default:
                     if (this.amY) {
                        drawData = ThemeComponent23.compute("#3b3b44");
                        break label86;
                     }

                     num = 151493538 - -1416933101;
                     break;
                  case 863646797:
                     drawData = ThemeComponent23.getNext();
                     break label86;
                  case 1568426639:
                     drawData = ThemeComponent23.aqR;
                     break label86;
                  case 2020937580:
                     drawData = ThemeComponent23.aqR;
                     break label86;
               }
            }
         }

         DrawData drawData2;
         label75: {
            drawData2 = this.alR.compute(drawData, d);
            int num2;
            if (this.alQ) {
               if (flag2) {
                  if (this.amY) {
                     drawData = ThemeComponent23.compute(0.2);
                     break label75;
                  }

                  num2 = -484459342 ^ 739671157;
               } else {
                  num2 = 1305228821 ^ -322664412;
               }
            } else {
               num2 = 1828443278 - -1841366504;
            }

            label70:
            while (true) {
               switch (num2) {
                  case -1593262543:
                  default:
                     drawData = ThemeComponent23.aqV;
                     break label70;
                  case -821444409:
                     drawData = ThemeComponent23.getMain();
                     break label70;
                  case -625157514:
                     if (this.amY) {
                        drawData = ThemeComponent23.compute("#1b1b20");
                        break label70;
                     }

                     num2 = -291043976 + 1457569466;
                     break;
                  case 1166525490:
                     drawData = ThemeComponent23.aqV;
                     break label70;
               }
            }
         }

         DrawData drawData3;
         label62: {
            drawData3 = this.alS.compute(drawData, d);
            int num3;
            if (this.alQ) {
               if (flag2) {
                  if (this.amY) {
                     drawData = ThemeComponent23.aqU;
                     break label62;
                  }

                  num3 = -483388865 ^ -429124419;
               } else {
                  num3 = 1795943573 - -194364742;
               }
            } else {
               num3 = -625363809 - 1166368354;
            }

            label61:
            while (true) {
               switch (num3) {
                  case -1791732163:
                  default:
                     if (this.amY) {
                        drawData = ThemeComponent23.aqU;
                        break label61;
                     }

                     num3 = 75973003 + 779399654;
                     break;
                  case 89917058:
                     drawData = ThemeComponent23.getAlt();
                     break label61;
                  case 855372657:
                     drawData = ThemeComponent23.aqS;
                     break label61;
                  case 1990308315:
                     drawData = ThemeComponent23.aqT;
                     break label61;
               }
            }
         }

         DrawData drawData4 = this.alT.compute(drawData, d);
         this.ana = flag2 ? ThemeComponent12.Mode.anc : ThemeComponent12.Mode.anb;
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 7.0, drawData3, drawData2);
         ThemeComponent11.computeDoubleAlt(
            ThemeComponent23.arm,
            this.alP,
            this.value + (this.RG - ThemeComponent23.arm.computeDouble(this.alP)) / 2.0,
            this.valueAlt + this.valueNext / 2.0,
            drawData4
         );
         ThemeComponent.apply(this, 7.0);
      }
   }

   public class Part extends ThemeComponent12 {
      public final DrawData.Part alY = new DrawData.Part(200.0, LayoutApi.PX);
      public boolean flag;

      public Part() {
         this.compute(260.0, 186.0, 380.0, 108.0);
         this.ana = ThemeComponent12.Mode.and;
      }

      @Override
      public boolean matches(double d, double e, int i) {
         if (i == 0) {
            ThemeComponent10.this.update();
         }

         return true;
      }

      @Override
      public boolean checkAlt() {
         return true;
      }

      @Override
      public void apply(double d) {
         DrawData.Part part = this.alY;
         DrawData drawData;
         if (!ThemeComponent10.this.Ov.isEmpty()) {
            drawData = DrawData.compute(255, 107, 107, 0.55);
         } else {
            int num = 1589957479 + 1902523931;

            label44:
            while (true) {
               switch (num) {
                  case -2052895969:
                  default:
                     drawData = ThemeComponent23.aqR;
                     break label44;
                  case -802485886:
               }

               if (this.flag) {
                  drawData = ThemeComponent23.getNext();
                  break;
               }

               num = 1781839986 - -460231341;
            }
         }

         DrawData drawData2 = part.compute(drawData, d);
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 9.0, DrawData.compute("#0b0b0e"), drawData2);
         if (ThemeComponent10.this.text.isEmpty()) {
            double dVal = this.value + this.RG / 2.0;
            DrawComponent9.apply(DrawComponent.aug, dVal - 9.0, this.valueAlt + 22.0, 18.0, 24.0, 1.7, ThemeComponent23.aqT);
            String str = "Paste config here";
            DrawComponent9.computeDoubleAlt(
               ThemeComponent23.arD, str, dVal - ThemeComponent23.arD.computeDouble(str) / 2.0, this.valueAlt + 49.0, ThemeComponent23.aqS
            );
            String str2 = "Ctrl+V or click Paste";
            DrawComponent9.computeDoubleAlt(
               ThemeComponent23.arD, str2, dVal - ThemeComponent23.arD.computeDouble(str2) / 2.0, this.valueAlt + 67.0, ThemeComponent23.aqT
            );
         } else {
            DrawComponent9.computeDoubleAlt(
               ThemeComponent23.arD,
               ThemeComponent23.arD.formatText(ThemeComponent10.this.getTextAlt(), ThemeComponent10.this.alJ.value - 12.0 - (this.value + 12.0)),
               this.value + 12.0,
               this.valueAlt + 10.0,
               ThemeComponent10.this.checkMain() ? ThemeComponent23.getAlt() : ThemeComponent23.aqS
            );
            double dVal2 = this.value + 12.0;
            double dVal3 = this.valueAlt + 38.0;
            double dVal4 = this.RG - 24.0;
            DrawComponent9.updateAlt();
            DrawComponent9.applyAlt(dVal2, dVal3, dVal4, this.valueNext - 48.0);
            String str3 = ThemeComponent10.this.text.length() > 1200 ? ThemeComponent10.this.text.substring(0, 1200) : ThemeComponent10.this.text;
            String[] strArr = str3.split("\\R", -1);
            double dVal5 = ThemeComponent10.alF.getDoubleCore();

            for (int num2 = 0; num2 < Math.min(4, strArr.length); num2++) {
               String str4 = strArr[num2].replace('\t', ' ');
               if (str4.length() > 180) {
                  str4 = str4.substring(0, 180) + "…";
               }

               DrawComponent9.computeDoubleAlt(
                  ThemeComponent10.alF, ThemeComponent10.alF.formatText(str4, dVal4), dVal2, dVal3 + num2 * dVal5, ThemeComponent23.RZ
               );
            }

            DrawComponent9.updateMain();
         }
      }
   }

   public class Part2 extends ThemeComponent10.Base {
      public Part2(ThemeComponent10 arg) {
         super(arg, "Cancel", false);
         this.compute(474.0, 370.0, 74.0, 30.0);
      }

      public boolean checkSub() {
         ThemeComponent15.aki.update_13();
         return true;
      }
   }

   public class Part3 extends ThemeComponent12 {
      public final DrawData.Part alW = new DrawData.Part(200.0, LayoutApi.PX);

      public Part3() {
         this.compute(260.0, 320.0, 380.0, 30.0);
         this.ana = ThemeComponent12.Mode.and;
      }

      @Override
      public boolean matches(double d, double e, int i) {
         if (i == 0) {
            ThemeComponent10.this.updateAlt();
         }

         return true;
      }

      @Override
      public boolean checkAlt() {
         return true;
      }

      @Override
      public void apply(double d) {
         DrawComponent9.computeDoubleAlt(ThemeComponent23.arD, "Name (optional)", this.value, this.valueAlt - 16.0, ThemeComponent23.aqT);
         DrawComponent9.apply(
            this.value,
            this.valueAlt,
            this.RG,
            this.valueNext,
            7.0,
            ThemeComponent10.this.alO.flag ? ThemeComponent23.compute("#141418") : ThemeComponent23.aqV,
            this.alW.compute(ThemeComponent10.this.alO.flag ? ThemeComponent23.getNext() : ThemeComponent23.aqR, d)
         );
         double dVal = this.valueAlt + (this.valueNext - ThemeComponent23.arA.getDoubleCore()) / 2.0 + ThemeComponent23.arA.getDoubleMain();
         if (ThemeComponent10.this.alO.flag) {
            ThemeComponent10.this.alO
               .apply(ThemeComponent23.arA, this.value + 12.0, dVal, this.RG - 24.0, "e.g. pvp", ThemeComponent23.RN, ThemeComponent23.aqT, d);
         } else {
            int num = -250648699 + -1501801908;

            while (true) {
               switch (num) {
                  case -1810313704:
                  default:
                     DrawComponent9.computeDouble(ThemeComponent23.arA, ThemeComponent10.this.alO.text, this.value + 12.0, dVal, ThemeComponent23.RN);
                     return;
                  case -1752450607:
               }

               if (ThemeComponent10.this.alO.text.isEmpty()) {
                  DrawComponent9.computeDouble(ThemeComponent23.arA, "e.g. pvp", this.value + 12.0, dVal, ThemeComponent23.aqT);
                  break;
               }

               num = -1464211971 ^ 1017195493;
            }
         }
      }
   }

   public class Part4 extends ThemeComponent10.Base {
      public kuro.ui.theme.ThemeComponent10 ame;

      public Part4() {
         super(ThemeComponent10.this, "Import", true);
         this.compute(558.0, 370.0, 82.0, 30.0);
      }

      @Override
      public boolean checkMain() {
         return !ThemeComponent10.this.text.isBlank();
      }

      public boolean checkSub() {
         ThemeComponent10.this.updateNext();
         return true;
      }
   }

   public class Part5 extends ThemeComponent12 {
      public Part5() {
         this.compute(240.0, 120.0, 420.0, 300.0);
      }

      @Override
      public boolean checkAlt() {
         return true;
      }

      @Override
      public void apply(double d) {
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 14.0, 0.0, 18.0, 44.0, 0.0, DrawData.compute(0, 0, 0, 0.55));
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 14.0, ThemeComponent23.compute("#121216"), ThemeComponent23.aqR);
         DrawComponent9.computeDoubleAlt(ThemeComponent23.arw, "Import config", this.value + 20.0, this.valueAlt + 18.0, ThemeComponent23.RN);
         DrawComponent9.computeDoubleAlt(
            ThemeComponent23.arx, "Paste a share code or profile JSON.", this.value + 20.0, this.valueAlt + 43.0, ThemeComponent23.aqS
         );
         if (!ThemeComponent10.this.Ov.isEmpty()) {
            double dVal = ThemeComponent10.this.alL.value - 16.0 - (this.value + 20.0);
            ThemeComponent11.computeDoubleAlt(
               ThemeComponent23.arD,
               ThemeComponent23.arD.formatText(ThemeComponent10.this.Ov, dVal),
               this.value + 20.0,
               385.0,
               ThemeComponent23.compute("#ff6b6b")
            );
         }

         this.applySub(d);
      }
   }

   public class Part6 extends ThemeComponent12 {
      public final DrawData.Part alV = new DrawData.Part(160.0, LayoutApi.PX);

      public Part6(ThemeComponent10 arg) {
         this.compute(626.0, 134.0, 20.0, 20.0);
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         ThemeComponent15.aki.update_13();
         return true;
      }

      @Override
      public void apply(double d) {
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 6.0, this.amY ? ThemeComponent23.compute("#1c1c22") : ThemeComponent23.aqV);
         DrawComponent9.apply(
            DrawComponent.atW,
            this.value + 4.0,
            this.valueAlt + 4.0,
            12.0,
            24.0,
            1.8,
            this.alV.compute(this.amY ? ThemeComponent23.aqU : ThemeComponent23.aqT, d)
         );
         ThemeComponent.apply(this, 6.0);
      }
   }

   public class Part7 extends ThemeComponent12 {
      public final DrawData.Part ama = new DrawData.Part(200.0, LayoutApi.PX);
      public final DrawData.Part amb = new DrawData.Part(200.0, LayoutApi.PX);
      public final DrawData.Part amc = new DrawData.Part(200.0, LayoutApi.PX);

      public Part7() {
         this.compute(570.0, 194.0, 58.0, 22.0);
         this.ana = ThemeComponent12.Mode.anc;
      }

      @Override
      public boolean check() {
         return true;
      }

      @Override
      public boolean checkAlt() {
         ThemeComponent10.this.updateSub();
         return true;
      }

      @Override
      public void apply(double d) {
         DrawComponent9.apply(
            this.value,
            this.valueAlt,
            this.RG,
            this.valueNext,
            6.0,
            this.amc.compute(this.amY ? ThemeComponent23.compute("#1c1c22") : ThemeComponent23.aqV, d),
            this.amb.compute(this.amY ? ThemeComponent23.compute("#3b3b44") : ThemeComponent23.aqR, d)
         );
         String str = "Paste";
         ThemeComponent11.computeDoubleAlt(
            ThemeComponent23.arD,
            str,
            this.value + (this.RG - ThemeComponent23.arD.computeDouble(str)) / 2.0,
            this.valueAlt + this.valueNext / 2.0,
            this.ama.compute(this.amY ? ThemeComponent23.aqU : ThemeComponent23.aqS, d)
         );
         ThemeComponent.apply(this, 6.0);
      }
   }
}
