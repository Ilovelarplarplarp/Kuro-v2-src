package kuro.ui.layout;

public final class LayoutComponent5 {
   public final double Pt;
   public final LayoutApi Pu;
   public final LayoutComponent5.Mode Pv;
   public final boolean Pw;
   public double Px;
   public double Py = Double.NaN;
   public boolean flag;

   public LayoutComponent5(double d, LayoutApi arg, LayoutComponent5.Mode arg2) {
      this(d, 0.0, arg, arg2, false);
   }

   public LayoutComponent5(double d, double e, LayoutApi arg, LayoutComponent5.Mode arg2, boolean bl) {
      this.Pt = d;
      this.Px = e;
      this.Pu = arg;
      this.Pv = arg2;
      this.Pw = bl;
   }

   public LayoutComponent5 compute(double d) {
      this.Px = d;
      return this;
   }

   public void updateAlt() {
      this.flag = true;
      this.Py = Double.NaN;
   }

   public void update() {
      this.flag = false;
      this.Py = Double.NaN;
   }

   public boolean check() {
      int num;
      if (!this.flag) {
         if (!Double.isNaN(this.Py)) {
            return true;
         }

         num = -1422646566 + 1568884704;
      } else {
         num = 1443694965 + -1733003266;
      }

      switch (num) {
         case -289308301:
         default:
            return true;
         case 146238138:
            return false;
      }
   }

   public void apply(double d) {
      if (this.flag) {
         this.flag = false;
         this.Py = d;
      }
   }

   public double computeDoubleAlt(double d) {
      this.apply(d);
      return Double.isNaN(this.Py) ? Double.NaN : d - this.Py - LayoutComponent.computeDoubleAlt(this.Px);
   }

   public double computeDouble(double d) {
      double dVal = this.computeDoubleAlt(d);
      if (Double.isNaN(dVal)) {
         return Double.NaN;
      }

      double dVal2;
      int num;
      label69: {
         label68: {
            label67: {
               double dVal3 = LayoutComponent.computeDouble(this.Pt);
               int num2;
               if (dVal < 0.0) {
                  if (this.Pv != LayoutComponent5.Mode.PB) {
                     if (this.Pv == LayoutComponent5.Mode.PC) {
                        break label68;
                     }

                     num2 = 1504918603 - 291333330;
                  } else {
                     num2 = 2019711083 - -1585705719;
                  }
               } else {
                  int num3 = 1381069839 ^ -1013526074;

                  label63:
                  while (true) {
                     switch (num3) {
                        case -1849186871:
                        default:
                           if (this.Pw) {
                              return dVal % dVal3 / dVal3;
                           }

                           num3 = 2011060658 - 1071348346;
                           break;
                        case 939712312:
                           if (!(dVal >= dVal3)) {
                              return dVal / dVal3;
                           }

                           if (this.Pv != LayoutComponent5.Mode.PA) {
                              if (this.Pv == LayoutComponent5.Mode.PC) {
                                 break label67;
                              }

                              num2 = -1367583270 ^ 516696040;
                           } else {
                              num2 = 2014733080 ^ -1427620775;
                           }
                           break label63;
                     }
                  }
               }

               switch (num2) {
                  case -1330613710:
                  default:
                     return Double.NaN;
                  case -755081407:
                     break;
                  case -689550494:
                     break label68;
                  case 1213585273:
                     return Double.NaN;
               }
            }

            dVal2 = 1.0;
            num = 800665112 + 1168839875;
            break label69;
         }

         dVal2 = 0.0;
         num = -2090342638 - -675669565;
      }

      switch (num) {
         case -1414673073:
         default:
            return dVal2;
         case 1969504987:
            return dVal2;
      }
   }

   public double computeDoubleNext(double d) {
      double dVal = this.computeDouble(d);
      if (Double.isNaN(dVal)) {
         return dVal;
      }

      int num = 1667233991 + 1314373407;

      while (true) {
         switch (num) {
            case -1313359898:
            default:
               if (dVal <= 0.0) {
                  return 0.0;
               }

               num = -1944398014 ^ -2048525291;
               break;
            case -1167494211:
               return this.Pu.apply(dVal);
            case 167717719:
               if (dVal >= 1.0) {
                  return 1.0;
               }

               num = 1152352775 + 1975120310;
         }
      }
   }

   public boolean matches(double d) {
      double dVal = this.computeDoubleAlt(d);
      return !this.Pw && !Double.isNaN(dVal) && dVal >= LayoutComponent.computeDouble(this.Pt);
   }

   public double computeDouble(double d, double e, double f, double g) {
      double dVal = this.computeDoubleNext(d);
      return Double.isNaN(dVal) ? g : e + (f - e) * dVal;
   }

   public enum Mode {
      Pz,
      PA,
      PB,
      PC;
   }
}
