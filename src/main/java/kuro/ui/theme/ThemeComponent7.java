package kuro.ui.theme;

import kuro.render.draw.DrawComponent;
import kuro.render.draw.DrawComponent9;
import kuro.render.draw.DrawData;
import kuro.render.draw.DrawData2;
import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent2;
import kuro.ui.layout.LayoutComponent6;
import net.minecraft.client.MinecraftClient;

public class ThemeComponent7 extends ThemeComponent12 {
   public static final double apH = 530.0;
   public static final DrawData apI = DrawData.compute("#3390ff").computeAlt(1.0);
   public static final DrawData2 apJ = ThemeComponent23.aro;
   public final DrawData.Part apK = new DrawData.Part(200.0, LayoutApi.PX);
   public final DrawData.Part apL = new DrawData.Part(200.0, LayoutApi.PX);
   public final DrawData.Part apM = new DrawData.Part(200.0, LayoutApi.PX);
   public final LayoutComponent6 apN = LayoutComponent6.compute(200.0, LayoutApi.PX);
   public boolean flag;
   public String text = "";
   public int apO;
   public int apP;
   public double apQ;
   public double apR;
   public boolean apS;
   public String apT = "";
   public int apU;
   public static final double apV = 208.0;
   public static final double apW = 339.0;

   public ThemeComponent7() {
      this.compute(171.0, 59.0, 415.0, 34.0);
      this.ana = ThemeComponent12.Mode.and;
   }

   @Override
   public boolean check() {
      return true;
   }

   public void update() {
      if (!this.flag) {
         this.flag = true;
         this.apP = 0;
         this.apO = this.text.length();
         this.apP = this.apO;
      }

      this.apQ = LayoutComponent2.getDouble();
   }

   public void updateAlt() {
      this.flag = false;
      this.apS = false;
   }

   public void apply(String string) {
      this.text = string;
      this.apO = this.apP = Math.min(this.apO, string.length());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public boolean matches(double d, double e, int i) {
      if (i != 0) {
         return true;
      }

      label33: {
         boolean flag2 = this.flag;
         this.update();
         int num = this.computeInt(d);
         int num2;
         if (!flag2) {
            if (d < 208.0) {
               num = this.text.length();
               if (ThemeComponent15.aki.checkAux()) {
                  this.apO = num;
                  break label33;
               }

               num2 = -873407865 - -95895762;
            } else {
               num2 = 1601381698 ^ -1269724187;
            }
         } else {
            num2 = 1601381698 ^ -1269724187;
         }

         label29:
         while (true) {
            switch (num2) {
               case -777512103:
               default:
                  this.apO = this.apP = num;
                  break label29;
               case -350048601:
            }

            if (ThemeComponent15.aki.checkAux()) {
               this.apO = num;
               break;
            }

            num2 = -873407865 - -95895762;
         }
      }

      this.apS = true;
      this.apQ = LayoutComponent2.getDouble();
      return true;
   }

   @Override
   public boolean checkExtra() {
      int num = Math.min(this.apO, this.text.length());
      this.apP = this.computeInt(num);
      this.apO = this.computeIntAlt(num);
      return true;
   }

   public void applyAlt(double d) {
      if (this.apS) {
         this.apO = this.computeInt(d);
         this.apQ = LayoutComponent2.getDouble();
      }
   }

   public void updateNext() {
      this.apS = false;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public int computeInt(double d) {
      double dVal = d - 208.0 + this.apR;
      int num = 0;
      double dVal2 = Double.MAX_VALUE;
      int num2 = 0;

      label28:
      while (num2 <= this.text.length()) {
         double dVal3 = Math.abs(apJ.computeDouble(this.text.substring(0, num2)) - dVal);
         if (dVal3 < dVal2) {
            dVal2 = dVal3;
            num = num2;
         } else {
            switch (-414022711 - 421629400) {
               case -1017418611:
               default:
                  continue;
               case -835652111:
            }
         }

         label23:
         while (true) {
            num2++;
            label18:
            switch (-603056470 + -414362141) {
               case -1017418611:
               default:
                  continue label28;
               case -835652111:
            }
         }
      }

      return num;
   }

   public int getIntAlt() {
      return Math.min(this.apO, this.apP);
   }

   public int getInt() {
      return Math.max(this.apO, this.apP);
   }

   public void applyAlt(String string) {
      this.apT = this.text;
      this.apU = this.apO;
      this.text = this.text.substring(0, this.getIntAlt()) + string + this.text.substring(this.getInt());
      this.apO = this.apP = this.getIntAlt() + string.length();
      this.apQ = LayoutComponent2.getDouble();
      ThemeComponent15.aki.apply(this.text);
   }

   public boolean matches(int i) {
      if (this.flag && i >= 32 && i != 127) {
         this.applyAlt(new String(Character.toChars(i)));
         return true;
      } else {
         return false;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean matches(int i, boolean bl, boolean bl2) {
      if (!this.flag) {
         return false;
      }

      int num = -1811120691 + 1117732455;

      while (true) {
         label239: {
            label238:
            switch (num) {
               case -693388236:
               default:
                  MinecraftClient minecraftClient = MinecraftClient.getInstance();
                  switch (i) {
                     case 65:
                        num = -1560931895 + 202254171;
                        break;
                     case 67:
                     case 88:
                        if (!bl) {
                           return false;
                        }

                        if (this.getIntAlt() != this.getInt()) {
                           minecraftClient.keyboard.setClipboard(this.text.substring(this.getIntAlt(), this.getInt()));
                           if (i == 88) {
                              this.applyAlt("");
                           }
                        }

                        num = 1265534990 ^ -1993456778;
                        break label239;
                     case 86:
                        if (!bl) {
                           return false;
                        }

                        String str = minecraftClient.keyboard.getClipboard().replaceAll("[\\r\\n\\t]", " ");
                        this.applyAlt(str);
                        num = 1265534990 ^ -1993456778;
                        break label239;
                     case 90:
                        num = -1106395840 ^ -452417762;
                        break;
                     case 259:
                        num = 1896130467 - 315108209;
                        break;
                     case 261:
                        num = -2047222838 + 1943586541;
                        break;
                     case 262:
                     case 263:
                        num = 878281264 + -1184085822;
                        continue;
                     case 264:
                     case 269:
                        num = -1746244973 - -1085707596;
                        break label238;
                     case 265:
                     case 268:
                        num = -14914836 + 1299351375;
                        break label238;
                     default:
                        return false;
                  }

                  label219: {
                     ThemeComponent7 themeComponent7;
                     int num2;
                     switch (num) {
                        case -1358677724:
                        default:
                           if (!bl) {
                              return false;
                           }

                           num = -77856385 ^ -1035230884;
                           break label239;
                        case -103636297:
                           if (this.getIntAlt() != this.getInt()) {
                              num = -923288257 ^ -1701123006;
                              break label239;
                           }

                           themeComponent7 = this;
                           if (bl) {
                              num2 = this.computeIntAlt(this.apO);
                              switch (1798003372 + 2084262117) {
                                 case -459647982:
                                 default:
                                    this.apP = num2;
                                    if (this.getIntAlt() != this.getInt()) {
                                       this.applyAlt("");
                                    }
                                    break label219;
                                 case -412701807:
                                    this.apP = num2;
                                    if (this.getIntAlt() != this.getInt()) {
                                       this.applyAlt("");
                                    }
                                    break label219;
                              }
                           }

                           num2 = 410189257 - -597694486;
                           break;
                        case 1527061086:
                           if (!bl) {
                              return false;
                           }

                           num = 832180500 + -282804890;
                           break label239;
                        case 1581022258:
                           if (this.getIntAlt() != this.getInt()) {
                              num = 1890176269 + 1654028848;
                              break label239;
                           }

                           themeComponent7 = this;
                           if (bl) {
                              num2 = this.computeInt(this.apO);
                              switch (572758204 ^ -960901970) {
                                 case -459647982:
                                 default:
                                    this.apP = num2;
                                    if (this.getIntAlt() != this.getInt()) {
                                       this.applyAlt("");
                                    }
                                    break label219;
                                 case -412701807:
                                    this.apP = num2;
                                    if (this.getIntAlt() != this.getInt()) {
                                       this.applyAlt("");
                                    }
                                    break label219;
                              }
                           }

                           num2 = -420040275 ^ -655286545;
                     }

                     switch (num2) {
                        case 1007883743:
                        default:
                           themeComponent7.apP = Math.min(this.text.length(), this.apO + 1);
                           if (this.getIntAlt() != this.getInt()) {
                              this.applyAlt("");
                           }
                           break;
                        case 1040691010:
                           themeComponent7.apP = Math.max(0, this.apO - 1);
                           if (this.getIntAlt() != this.getInt()) {
                              this.applyAlt("");
                           }
                     }
                  }

                  num = 1265534990 ^ -1993456778;
                  break label239;
               case -305804558:
                  boolean flag2 = i == 263;
                  if (!bl2 && this.getIntAlt() != this.getInt()) {
                     if (flag2) {
                        int num3 = this.getIntAlt();
                        switch (172091950 - 843195778) {
                           case -671103828:
                           default:
                              this.apO = num3;
                              break;
                           case 748917788:
                              this.apO = num3;
                        }

                        num = -1195977430 - 462386788;
                     } else {
                        switch (-715587134 + -874589818) {
                           case -1590176952:
                           default:
                              this.apO = this.getInt();
                              break;
                           case -220770866:
                              this.apO = this.computeIntAlt(this.apO);
                        }

                        num = -1195977430 - 462386788;
                     }
                  } else {
                     if (!bl) {
                        this.apO = Math.max(0, Math.min(this.text.length(), this.apO + (flag2 ? -1 : 1)));
                        if (!bl2) {
                           this.apP = this.apO;
                           num = 1265534990 ^ -1993456778;
                        } else {
                           num = -890669237 - -1972005307;
                        }
                        break label239;
                     }

                     if (flag2) {
                        int num4 = this.computeInt(this.apO);
                        switch (-1749772902 - 1796276606) {
                           case -671103828:
                           default:
                              this.apO = num4;
                              break;
                           case 748917788:
                              this.apO = num4;
                        }

                        num = -1195977430 - 462386788;
                     } else {
                        switch (-843431489 ^ 1064111217) {
                           case -1590176952:
                           default:
                              this.apO = this.getInt();
                              break;
                           case -220770866:
                              this.apO = this.computeIntAlt(this.apO);
                        }

                        num = -1195977430 - 462386788;
                     }
                  }
            }

            switch (num) {
               case -1658364218:
               default:
                  if (!bl2) {
                     this.apP = this.apO;
                     num = 1265534990 ^ -1993456778;
                  } else {
                     num = -890669237 - -1972005307;
                  }
                  break;
               case -660537377:
                  this.apO = this.text.length();
                  if (!bl2) {
                     this.apP = this.apO;
                  }

                  num = 1265534990 ^ -1993456778;
                  break;
               case 1284436539:
                  this.apO = 0;
                  if (!bl2) {
                     this.apP = this.apO;
                  }

                  num = 1265534990 ^ -1993456778;
            }
         }

         while (true) {
            switch (num) {
               case -1035941000:
               default:
                  this.apQ = LayoutComponent2.getDouble();
                  return true;
               case -750762179:
                  if (this.getIntAlt() != this.getInt()) {
                     this.applyAlt("");
                  }
                  break;
               case 549375610:
                  String str2 = this.text;
                  this.text = this.apT;
                  this.apT = str2;
                  this.apO = this.apP = Math.min(this.apU, this.text.length());
                  ThemeComponent15.aki.apply(this.text);
                  break;
               case 957849635:
                  this.apP = 0;
                  this.apO = this.text.length();
               case 1081336070:
                  break;
               case 1382895997:
                  if (this.getIntAlt() != this.getInt()) {
                     this.applyAlt("");
                  }
            }

            num = 1265534990 ^ -1993456778;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public int computeInt(int i) {
      label30:
      while (true) {
         int num;
         if (i > 0) {
            if (this.text.charAt(i - 1) == ' ') {
               i--;
               num = 1232223446 + 940799285;
            } else {
               num = 90918591 + -1039688959;
            }
         } else {
            num = 90918591 + -1039688959;
         }

         while (true) {
            switch (num) {
               case -2121944565:
               default:
                  continue label30;
               case -948770368:
            }

            if (i <= 0 || this.text.charAt(i - 1) == ' ') {
               return i;
            }

            i--;
            num = 90918591 + -1039688959;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public int computeIntAlt(int i) {
      int num = this.text.length();

      label29:
      while (true) {
         int num2;
         if (i < num) {
            if (this.text.charAt(i) == ' ') {
               i++;
               num2 = -349830889 - -1440365505;
            } else {
               num2 = 1401320171 + 1663369010;
            }
         } else {
            num2 = 1401320171 + 1663369010;
         }

         while (true) {
            switch (num2) {
               case -1230278115:
               default:
                  if (i >= num || this.text.charAt(i) == ' ') {
                     return i;
                  }

                  i++;
                  num2 = 1401320171 + 1663369010;
                  break;
               case 1090534616:
                  continue label29;
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void apply(double d) {
      double dVal;
      double dVal2;
      double dVal3;
      double dVal4;
      label75: {
         DrawData drawData = this.apK.compute(this.flag ? ThemeComponent23.getNext() : ThemeComponent23.aqR, d);
         DrawData drawData2 = this.apL.compute(this.flag ? ThemeComponent23.compute("#121216") : ThemeComponent23.aqV, d);
         DrawData drawData3 = this.apM.compute(this.flag ? ThemeComponent23.compute("#d0d0d8") : ThemeComponent23.compute("#80808a"), d);
         dVal = this.apN.computeDouble(this.flag ? 0.0 : 1.0, d);
         DrawComponent9.apply(this.value, this.valueAlt, this.RG, this.valueNext, 8.0, drawData2, drawData);
         DrawComponent9.apply(DrawComponent.atX, 183.0, 69.0, 14.0, 24.0, 1.7, drawData3);
         double dVal5 = 67.25;
         dVal2 = dVal5 + apJ.getDoubleMain();
         dVal3 = apJ.computeDouble(this.text.substring(0, Math.min(this.apO, this.text.length())));
         dVal4 = apJ.computeDouble(this.text);
         if (dVal3 - this.apR > 338.0) {
            this.apR = dVal3 - 339.0 + 1.0;
         } else {
            label67:
            switch (1370237983 - 1478551781) {
               case -108313798:
               default:
                  break;
               case 1526449385:
                  break label75;
            }
         }

         label72:
         while (true) {
            if (dVal3 - this.apR < 0.0) {
               this.apR = dVal3;
               break;
            }

            switch (1261825166 - -264624219) {
               case -108313798:
               default:
                  break;
               case 1526449385:
                  break label72;
            }
         }
      }

      this.apR = Math.max(0.0, Math.min(this.apR, Math.max(0.0, dVal4 + 1.0 - 339.0)));
      DrawComponent9.updateAlt();
      DrawComponent9.applyAlt(206.0, 66.25, 343.0, 19.5);
      int num;
      if (this.text.isEmpty()) {
         DrawComponent9.computeDouble(apJ, "Search", 208.0, dVal2, ThemeComponent23.compute("#5f5f69"));
         num = 2115727443 + -1355713455;
      } else {
         num = 1210870131 ^ 593797913;
      }

      label58:
      while (true) {
         switch (num) {
            case 760013988:
               break label58;
            case 1799932522:
               if (!this.flag || this.getIntAlt() == this.getInt()) {
                  num = 1347772259 ^ -1467133648;
                  break;
               } else {
                  double dVal6 = apJ.computeDouble(this.text.substring(0, this.getIntAlt())) - this.apR;
                  double dVal7 = apJ.computeDouble(this.text.substring(0, this.getInt())) - this.apR;
                  DrawComponent9.apply(208.0 + dVal6, dVal2 - apJ.auSAlt(), dVal7 - dVal6, apJ.getDoubleAlt(), 0.0, apI);
               }
            case -120058285:
            default:
               DrawComponent9.computeDouble(apJ, this.text, 208.0 - this.apR, dVal2, ThemeComponent23.RN);
               break label58;
         }
      }

      if (this.flag && this.getIntAlt() == this.getInt() && (d - this.apQ) % 1060.0 < 530.0) {
         DrawComponent9.apply(208.0 + dVal3 - this.apR, dVal2 - apJ.auSAlt(), 1.0, apJ.getDoubleAlt(), 0.0, ThemeComponent23.RN);
      }

      DrawComponent9.updateMain();
      DrawComponent9.updateAlt();
      DrawComponent9.apply(dVal);
      DrawComponent9.apply(558.0, 67.0, 18.0, 18.0, 4.0, 1.0, ThemeComponent23.aqR);
      DrawComponent9.computeDoubleAlt(ThemeComponent23.arp, "/", 564.0, 69.0, ThemeComponent23.aqS);
      DrawComponent9.updateMain();
   }
}
