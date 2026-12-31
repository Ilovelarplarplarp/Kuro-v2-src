package kuro.ui.theme;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kuro.render.draw.DrawComponent;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent2;
import kuro.ui.layout.LayoutComponent5;
import kuro.ui.layout.LayoutComponent6;

public class ThemeComponent18 extends ThemeComponent12 {
   public static final double apX = 63.0 + ThemeComponent23.ari.getDoubleCore() + 10.0;
   public final ThemeComponent18.Part2 apY = new ThemeComponent18.Part2();
   public final List<ThemeComponent18.Part3> apZ = new ArrayList<>();
   public final ThemeComponent18.Part aqa = new ThemeComponent18.Part();

   public ThemeComponent18() {
      this.compute(1.0, 47.0, 158.0, 462.0);
      this.compute(this.apY);
      this.compute(this.aqa);
   }

   public void applyAlt(double d) {
      for (ThemeComponent18.Part3 part3 : this.apZ) {
         this.amX.remove(part3);
      }

      this.apZ.clear();
      List list = ThemeComponent6.getListAlt();

      for (int num = 0; num < list.size(); num++) {
         ThemeComponent18.Part3 part32 = new ThemeComponent18.Part3((ThemeComponent6.Entry)list.get(num), num, d);
         this.apZ.add(part32);
         part32.amW = this;
         this.amX.add(this.amX.indexOf(this.aqa), part32);
      }

      this.apply(true);
   }

   public void apply(boolean bl) {
      this.apY.UQ = ThemeComponent6.computeInt(ThemeComponent15.aki.getText()) * 34;
      if (bl) {
         this.apY.aqI.applyAlt(this.apY.UQ);
      }
   }

   public double getDouble() {
      return apX + this.apZ.size() * 34;
   }

   @Override
   public void apply(double d) {
      DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 0.0, ThemeComponent23.aqO);
      DrawComponent9.apply(this.value + this.RG - 1.0, this.valueAlt, 1.0, this.valueNext, 0.0, ThemeComponent23.Sc);
      DrawComponent9.computeDoubleAlt(ThemeComponent23.ari, "Modules", 19.0, 63.0, ThemeComponent23.aqS);
      this.applySub(d);
   }

   public class Part extends ThemeComponent12 {
      public static final double aqg = 499.0;
      public final ThemeComponent18.Part.PartImpl aqh = new ThemeComponent18.Part.PartImpl(this);
      public final ThemeComponent18.Part.PartImpl4 aqi = new ThemeComponent18.Part.PartImpl4();
      public final ThemeComponent18.Part.PartImpl3 aqj = new ThemeComponent18.Part.PartImpl3(this);
      public final ThemeComponent18.Part.PartImpl2 aqk = new ThemeComponent18.Part.PartImpl2();
      public final List<ThemeComponent18.Part.PartImpl5> aql = new ArrayList<>();
      public final LayoutComponent6 aqm = LayoutComponent6.compute(350.0, LayoutApi.PU);
      public final LayoutComponent6 aqn = LayoutComponent6.compute(340.0, LayoutApi.PU);
      public final ThemeComponent13 aqo = new ThemeComponent13(32);
      public double apx;
      public double aqp;
      public double aqq;

      public boolean matches(double d) {
         return d >= this.aqp && d < this.aqq;
      }

      public Part() {
         this.compute(this.aqh);
         this.compute(this.aqi);
         this.compute(this.aqj);
         this.compute(this.aqk);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      public void updateNext() {
         Iterator iter = this.aql.iterator();

         label29:
         while (true) {
            if (iter.hasNext()) {
               ThemeComponent18.Part.PartImpl5 partImpl5 = (ThemeComponent18.Part.PartImpl5)iter.next();
               this.amX.remove(partImpl5);
               label20:
               switch (-1346955410 ^ 1859590622) {
                  case -1594735227:
                  default:
                     break;
                  case -1050669392:
                     continue;
               }
            } else {
               this.aql.clear();
            }

            for (String str : ThemeComponent20.getList()) {
               this.aql.add(this.compute(new ThemeComponent18.Part.PartImpl5(str)));
               switch (-1108986587 + -485748640) {
                  case -1594735227:
                  default:
                     break;
                  case -1050669392:
                     continue label29;
               }
            }

            return;
         }
      }

      public boolean checkMain() {
         return this.aqo.flag;
      }

      public void updateMain() {
         ThemeComponent15.aki.update_23();
         this.aqo.apply("");
         ThemeComponent15.aki.updateEx();
      }

      public void updateAlt() {
         String iter = this.aqo.text;
         this.aqo.update();
         ThemeComponent15.aki.applySub(iter);
      }

      public void update() {
         this.aqo.update();
      }

      @Override
      public void apply(double d) {
         boolean str = ThemeComponent15.aki.checkNext();
         double dVal = str ? 27.0 : 0.0;
         double dVal2 = this.aqn.computeDouble(this.checkMain() ? 24.0 : 0.0, d);

         for (ThemeComponent18.Part.PartImpl5 partImpl52 : this.aql) {
            dVal2 += partImpl52.computeDouble(d, str);
         }

         double dVal3 = 458.0 - dVal - (ThemeComponent18.this.getDouble() + 10.0);
         double dVal4 = Math.min(dVal2, Math.max(24.0, dVal3));
         this.apx = Math.max(0.0, Math.min(this.apx, dVal2 - dVal4));
         double dVal5 = 499.0 - (41.0 + dVal + dVal4);
         this.compute(9.0, dVal5, 141.0, 499.0 - dVal5);
         DrawComponent9.apply(9.0, dVal5, 141.0, 1.0, 0.0, ThemeComponent23.Sc);
         this.aqh.compute(9.0, dVal5 + 9.0, 141.0, 32.0);
         this.aqi.compute(108.0, dVal5 + 9.0 + 8.0, 16.0, 16.0);
         this.aqh.apply(d, this.aqm.computeDouble(str ? Math.PI : 0.0, d));
         this.aqi.apply(d);
         this.aqj.compute(9.0, dVal5 + 41.0, 141.0, dVal);
         this.aqj.apply(d);
         this.aqp = dVal5 + 41.0 + dVal;
         this.aqq = this.aqp + dVal4;
         DrawComponent9.updateAlt();
         DrawComponent9.applyAlt(9.0, this.aqp, 141.0, dVal4);
         double dVal6 = this.aqp - this.apx;
         this.aqk.compute(9.0, dVal6, 141.0, this.aqn.getDouble());
         this.aqk.apply(d);
         dVal6 += this.aqn.getDouble();

         for (ThemeComponent18.Part.PartImpl5 partImpl53 : this.aql) {
            partImpl53.compute(9.0, dVal6, 141.0, partImpl53.valueNext);
            partImpl53.apply(d);
            dVal6 += partImpl53.valueNext;
         }

         DrawComponent9.updateMain();
      }

      public void applyAlt(double d) {
         this.apx -= d * 24.0;
      }

      public class PartImpl extends ThemeComponent12 {
         public final DrawData.Part aqv = new DrawData.Part(200.0, LayoutApi.PX);

         public PartImpl(ThemeComponent18.Part arg) {
            this.ana = ThemeComponent12.Mode.anc;
         }

         @Override
         public boolean checkAlt() {
            ThemeComponent15.aki.update_19();
            return true;
         }

         public void apply(double d, double e) {
            DrawData drawData = this.aqv.compute(this.amY ? ThemeComponent23.aqU : ThemeComponent23.compute("#cfcfd6"), d);
            double dVal2 = this.valueAlt + 16.0;
            DrawComponent9.apply(DrawComponent.atT, 21.0, dVal2 - 7.5, 15.0, 24.0, 1.7, drawData);
            ThemeComponent11.computeDoubleAlt(ThemeComponent23.arm, "Configs", 46.0, dVal2, drawData);
            DrawComponent9.updateAlt();
            DrawComponent9.applyAlt(e, 134.0, dVal2);
            DrawComponent9.apply(DrawComponent.atQ, 128.0, dVal2 - 6.0, 12.0, 24.0, 1.7, ThemeComponent23.aqT);
            DrawComponent9.updateMain();
         }
      }

      public class PartImpl2 extends ThemeComponent12 {
         public PartImpl2() {
            this.ana = ThemeComponent12.Mode.and;
         }

         @Override
         public boolean matches(double d, double e) {
            return Part.this.matches(e) && super.matches(d, e);
         }

         @Override
         public void apply(double d) {
            if (!(this.valueNext <= 0.01)) {
               DrawComponent9.updateAlt();
               DrawComponent9.applyAlt(this.value, this.valueAlt, this.RG, this.valueNext);
               double str = this.valueAlt + this.valueNext / 2.0;
               DrawComponent9.apply(23.5, str, 2.5, ThemeComponent23.getMain());
               DrawComponent9.apply(23.5, str, 2.5, 1.0, ThemeComponent23.getAlt());
               double drawData = ThemeComponent11.computeDouble(ThemeComponent23.arn, str) + ThemeComponent23.arn.getDoubleMain();
               Part.this.aqo.apply(ThemeComponent23.arn, 35.0, drawData, 103.0, "config name", ThemeComponent23.RN, ThemeComponent23.aqT, d);
               DrawComponent9.updateMain();
            }
         }
      }

      public class PartImpl3 extends ThemeComponent12 {
         public final DrawData.Part aqw = new DrawData.Part(200.0, LayoutApi.PX);

         public PartImpl3(ThemeComponent18.Part arg) {
            this.ana = ThemeComponent12.Mode.anc;
         }

         @Override
         public boolean check() {
            return ThemeComponent15.aki.checkNext();
         }

         @Override
         public boolean checkAlt() {
            ThemeComponent15.aki.update_11();
            return true;
         }

         @Override
         public void apply(double d) {
            if (!(this.valueNext <= 0.01)) {
               DrawData str = this.aqw.compute(this.amY ? ThemeComponent23.aqU : ThemeComponent23.aqS, d);
               DrawComponent9.updateAlt();
               DrawComponent9.apply(
                  this.value, this.valueAlt, this.RG, this.valueNext, 5.0, this.amY ? ThemeComponent23.compute("#141418") : ThemeComponent23.aqV
               );
               DrawComponent9.apply(DrawComponent.aug, this.value + 9.0, this.valueAlt + 7.0, 12.0, 24.0, 1.7, str);
               ThemeComponent11.computeDoubleAlt(ThemeComponent23.arn, "Import config", this.value + 29.0, this.valueAlt + this.valueNext / 2.0, str);
               ThemeComponent.apply(this, 5.0);
               DrawComponent9.updateMain();
            }
         }
      }

      public class PartImpl4 extends ThemeComponent12 {
         public final DrawData.Part aqs = new DrawData.Part(200.0, LayoutApi.PX);
         public final DrawData.Part aqt = new DrawData.Part(150.0, LayoutApi.PX);

         public PartImpl4() {
            this.ana = ThemeComponent12.Mode.anc;
         }

         @Override
         public boolean check() {
            return true;
         }

         @Override
         public boolean checkAlt() {
            if (Part.this.checkMain()) {
               Part.this.updateAlt();
            } else {
               Part.this.updateMain();
            }

            return true;
         }

         @Override
         public void apply(double d) {
            DrawData str = this.aqs.compute(this.amY ? ThemeComponent23.aqU : ThemeComponent23.aqT, d);
            DrawComponent9.apply(
               this.value,
               this.valueAlt,
               this.RG,
               this.valueNext,
               4.0,
               this.aqt.compute(this.amY ? ThemeComponent23.compute("#1c1c21") : ThemeComponent23.aqV, d)
            );
            DrawComponent9.apply(DrawComponent.aue, this.value + 2.0, this.valueAlt + 2.0, 12.0, 24.0, 1.7, str);
            ThemeComponent.apply(this, 4.0);
         }
      }

      public class PartImpl5 extends ThemeComponent12 {
         public final String aqx;
         public final LayoutComponent6 aqy = LayoutComponent6.compute(340.0, LayoutApi.PU);
         public final LayoutComponent6 aqz = LayoutComponent6.compute(250.0, LayoutApi.PX);
         public final DrawData.Part aqA = new DrawData.Part(200.0, LayoutApi.PX);
         public final DrawData.Part aqB = new DrawData.Part(200.0, LayoutApi.PX);
         public final DrawData.Part aqC = new DrawData.Part(150.0, LayoutApi.PX);
         public final LayoutComponent6 aqD = LayoutComponent6.compute(200.0, LayoutApi.PX);
         public final LayoutComponent6 aqE = LayoutComponent6.compute(150.0, LayoutApi.PX);
         public boolean flag = true;
         public double aqF = -1.0;

         public PartImpl5(String string) {
            this.aqx = string;
            this.ana = ThemeComponent12.Mode.anc;
         }

         @Override
         public boolean matches(double d, double e) {
            return Part.this.matches(e) && super.matches(d, e);
         }

         public boolean checkMain() {
            return this.aqx.equals(ThemeComponent20.getText());
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public double computeDouble(double d, boolean bl) {
            int drawData;
            kuro.ui.layout.LayoutComponent6 dVal2 = null;
            label67: {
               label66: {
                  if (!bl) {
                     if (this.checkMain()) {
                        break label66;
                     }

                     drawData = -2082799067 ^ -1896093956;
                  } else {
                     drawData = -1854839226 - 1331029042;
                  }

                  switch (drawData) {
                     case 220259545:
                     default:
                        drawData = 0;
                        break label67;
                     case 1109099028:
                  }
               }

               drawData = 1;
            }

            boolean dVal = (drawData != 0);
            if (this.flag) {
               double dVal7;
               label55: {
                  dVal2 = this.aqy;
                  if (dVal) {
                     dVal7 = 24.0;
                     label36:
                     switch (-1370605954 ^ 1947121593) {
                        case -891747147:
                        default:
                           break label55;
                        case -633306681:
                     }
                  } else {
                     switch (-1165533340 ^ 1630533626) {
                        case -609703778:
                        default:
                           dVal7 = 0.0;
                           break;
                        case 761478159:
                           dVal7 = 0.0;
                           break label55;
                     }
                  }

                  label54:
                  while (true) {
                     dVal2.applyAlt(dVal7);
                     dVal2 = this.aqz;
                     if (dVal) {
                        dVal7 = 1.0;
                        switch (-836771819 ^ 80143520) {
                           case -891747147:
                           default:
                              break label54;
                           case -633306681:
                        }
                     } else {
                        switch (1266639576 - 505161417) {
                           case -609703778:
                           default:
                              dVal7 = 0.0;
                              break;
                           case 761478159:
                              dVal7 = 0.0;
                              break label54;
                        }
                     }
                  }
               }

               dVal2.applyAlt(dVal7);
            }

            this.valueNext = this.aqy.computeDouble(dVal ? 24.0 : 0.0, d);
            return this.valueNext;
         }

         public boolean checkSub() {
            return this.amY && ThemeComponent15.aki.getDoubleNext() >= 124.0;
         }

         @Override
         public boolean checkAlt() {
            int num;
            if (ThemeComponent15.aki.checkNext() && this.checkSub()) {
               if (LayoutComponent2.getDouble() < this.aqF) {
                  ThemeComponent15.aki.applyNext(this.aqx);
                  return true;
               }

               num = -1364772573 + -1556490019;
            } else {
               num = -393954946 - 2101229708;
            }

            switch (num) {
               case 1373704704:
               default:
                  this.aqF = LayoutComponent2.getDouble() + 3000.0;
                  return true;
               case 1799782642:
                  ThemeComponent15.aki.applyExtra(this.aqx);
                  return true;
            }
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         @Override
         public void apply(double d) {
            label175: {
               int partImpl53;
               label152: {
                  label151: {
                     if (!ThemeComponent15.aki.checkNext()) {
                        if (this.checkMain()) {
                           break label151;
                        }

                        partImpl53 = 1350660250 - 336736042;
                     } else {
                        partImpl53 = 420048243 ^ -1349607204;
                     }

                     switch (partImpl53) {
                        case -1232613969:
                        default:
                           break;
                        case 1013924208:
                           partImpl53 = 0;
                           break label152;
                     }
                  }

                  partImpl53 = 1;
               }

               boolean str = (partImpl53 != 0);
               boolean dVal = d < this.aqF;
               if (!this.amY) {
                  this.aqF = -1.0;
               }

               double drawData = this.aqz.computeDouble(str ? 1.0 : 0.0, d);
               DrawData dVal7;
               if (dVal) {
                  dVal7 = ThemeComponent23.getAlt();
               } else {
                  int num2 = 1926488496 + 960525723;

                  label135:
                  while (true) {
                     switch (num2) {
                        case -1453669378:
                        default:
                           dVal7 = ThemeComponent23.aqT;
                           break label135;
                        case -1407953077:
                           if (this.checkMain()) {
                              dVal7 = ThemeComponent23.RZ;
                              break label135;
                           }

                           num2 = 1905993771 + -1761215609;
                           break;
                        case 144778162:
                           if (this.amY) {
                              dVal7 = ThemeComponent23.compute("#d2d2d8");
                              break label135;
                           }

                           num2 = -2099212151 ^ 733631351;
                     }
                  }
               }

               DrawData drawData2;
               DrawData drawData3;
               double partImpl52;
               double dVal8;
               label119: {
                  label118: {
                     drawData2 = this.aqA.compute(dVal7, d);
                     drawData3 = this.aqB.compute(this.checkMain() ? ThemeComponent23.getAlt() : ThemeComponent23.aqV, d);
                     partImpl52 = this.aqD.computeDouble(this.checkMain() ? 0.0 : 1.0, d);
                     dVal8 = this.aqE.computeDouble(this.amY && ThemeComponent15.aki.checkNext() ? 1.0 : 0.0, d);
                     int num3;
                     if (!dVal) {
                        if (this.checkSub()) {
                           break label118;
                        }

                        num3 = -1033528189 - 1663282675;
                     } else {
                        num3 = -889758826 - 1559514137;
                     }

                     switch (num3) {
                        case 1598156432:
                        default:
                           dVal7 = ThemeComponent23.aqT;
                           break label119;
                        case 1845694333:
                     }
                  }

                  dVal7 = ThemeComponent23.getAlt();
               }

               label108: {
                  DrawData drawData4 = this.aqC.compute(dVal7, d);
                  if (this.flag) {
                     this.aqA.apply(drawData2);
                     this.aqB.apply(drawData3);
                     this.aqD.applyAlt(partImpl52);
                     this.flag = false;
                     if (this.valueNext <= 0.01) {
                        label97:
                        switch (1713324971 + 1510685322) {
                           case -1070957003:
                           default:
                              return;
                           case 889138833:
                              break label108;
                        }
                     }

                     if (drawData <= 0.001) {
                        return;
                     }

                     partImpl53 = -485852862 - 164503991;
                  } else {
                     partImpl53 = 1970277278 + -590125773;
                  }

                  label105:
                  while (true) {
                     switch (partImpl53) {
                        case -650356853:
                        default:
                           DrawComponent9.updateAlt();
                           DrawComponent9.applyAlt(this.value, this.valueAlt, this.RG, this.valueNext);
                           DrawComponent9.apply(drawData);
                           double dVal6 = this.valueAlt + this.valueNext / 2.0;
                           DrawComponent9.apply(23.5, dVal6, 2.5, drawData3);
                           DrawComponent9.apply(23.5, dVal6, 2.5, partImpl52, drawData2);
                           String str2 = dVal ? "delete?" : ThemeComponent23.arn.formatText(this.aqx, 86.0);
                           ThemeComponent11.computeDoubleAlt(ThemeComponent23.arn, str2, 35.0, dVal6, drawData2);
                           if (dVal8 > 0.01) {
                              DrawComponent9.updateAlt();
                              DrawComponent9.apply(dVal8);
                              DrawComponent9.apply(DrawComponent.auf, 128.0, dVal6 - 6.0, 12.0, 24.0, 1.7, drawData4);
                              DrawComponent9.updateMain();
                              break label105;
                           }

                           switch (1791171550 - 902032717) {
                              case -1070957003:
                              default:
                                 return;
                              case 889138833:
                                 break label105;
                           }
                        case 1380151505:
                     }

                     if (this.valueNext <= 0.01) {
                        label81:
                        switch (1713324971 + 1510685322) {
                           case -1070957003:
                           default:
                              return;
                           case 889138833:
                              break label105;
                        }
                     }

                     if (drawData <= 0.001) {
                        return;
                     }

                     partImpl53 = -485852862 - 164503991;
                  }
               }

               DrawComponent9.updateMain();
            }
         }
      }
   }

   public static class Part2 extends ThemeComponent12 {
      public final LayoutComponent6 aqI = LayoutComponent6.compute(450.0, LayoutApi.PU);
      public final LayoutComponent6 aqJ = LayoutComponent6.compute(250.0, LayoutApi.PX);
      public double UQ;

      public Part2() {
         this.amZ = false;
      }

      @Override
      public void apply(double d) {
         double dVal = this.aqI.computeDouble(this.UQ, d);
         double dVal2 = this.aqJ.computeDouble(ThemeComponent15.aki.checkExtra() ? 0.3 : 1.0, d);
         this.compute(9.0, ThemeComponent18.apX + dVal, 141.0, 34.0);
         DrawComponent9.updateAlt();
         DrawComponent9.apply(dVal2);
         if (this.aqI.check()) {
            DrawComponent9.updateSub();
         }

         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 7.0, ThemeComponent23.getMain());
         DrawComponent9.apply(this.value, this.valueAlt + 9.0, 2.0, 16.0, 2.0, ThemeComponent23.getAlt());
         DrawComponent9.updateMain();
      }
   }

   public static class Part3 extends ThemeComponent12 {
      public final ThemeComponent6.Entry aqb;
      public final LayoutComponent5 aqc;
      public final DrawData.Part aqd = new DrawData.Part(200.0, LayoutApi.PX);
      public final DrawData.Part aqe = new DrawData.Part(200.0, LayoutApi.PX);
      public final LayoutComponent6 aqf = LayoutComponent6.compute(350.0, LayoutApi.PV);

      public Part3(ThemeComponent6.Entry arg, int i, double d) {
         this.aqb = arg;
         this.compute(9.0, ThemeComponent18.apX + i * 34, 141.0, 34.0);
         this.ana = ThemeComponent12.Mode.anc;
         this.aqc = new LayoutComponent5(200.0, i * 10 + d, LayoutApi.PU, LayoutComponent5.Mode.PB, false);
         this.aqc.updateAlt();
      }

      @Override
      public boolean checkAlt() {
         ThemeComponent15.aki.applyMain(this.aqb.amTAlt());
         return true;
      }

      @Override
      public void apply(double d) {
         boolean flag2 = this.aqb.amTAlt().equals(ThemeComponent15.aki.getText());
         DrawData.Part part = this.aqd;
         DrawData drawData;
         if (flag2) {
            drawData = ThemeComponent23.getAlt();
         } else {
            int num = 710452304 + 1312586519;

            label38:
            while (true) {
               switch (num) {
                  case -812383792:
                  default:
                     drawData = ThemeComponent23.compute("#8e8e98");
                     break label38;
                  case 2023038823:
               }

               if (this.amY) {
                  drawData = ThemeComponent23.compute("#dcdce2");
                  break;
               }

               num = -1521686611 + 709302819;
            }
         }

         DrawData drawData2 = part.compute(drawData, d);
         DrawData drawData3 = this.aqe.compute(flag2 ? ThemeComponent23.getAlt() : ThemeComponent23.aqT, d);
         double dVal = this.aqf.computeDouble(this.amY ? 1.12 : 1.0, d);
         double dVal2 = this.aqc.computeDoubleNext(d);
         DrawComponent9.updateAlt();
         if (!Double.isNaN(dVal2)) {
            DrawComponent9.apply(dVal2);
            DrawComponent9.apply(-8.0 * (1.0 - dVal2), 0.0);
            DrawComponent9.updateSub();
         }

         double dVal3 = this.valueAlt + 17.0;
         DrawComponent9.updateAlt();
         DrawComponent9.apply(dVal, dVal, 28.5, this.valueAlt + 9.5 + 7.5);
         DrawComponent9.apply(this.aqb.amVAlt(), 21.0, this.valueAlt + 9.5, 15.0, 24.0, 1.7, drawData2);
         DrawComponent9.updateMain();
         ThemeComponent11.computeDoubleAlt(flag2 ? ThemeComponent23.ark : ThemeComponent23.arj, this.aqb.getText(), 46.0, dVal3, drawData2);
         ThemeComponent11.computeDouble(ThemeComponent23.arl, String.format("%02d", ThemeComponent6.computeList(this.aqb.amTAlt()).size()), 140.0, dVal3, drawData3);
         DrawComponent9.updateMain();
      }
   }
}
