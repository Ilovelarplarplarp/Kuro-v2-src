package kuro.ui.layout;

public final class LayoutComponent3 {
   public final double Qa;
   public double value;
   public double Qb = Double.NaN;
   public boolean Qc;

   public LayoutComponent3(double d) {
      this.Qa = d;
   }

   public double computeDouble(double d, double e) {
      double dVal = 0.0;
      label31: {
         label33: {
            int num;
            if (this.Qc) {
               if (!LayoutComponent.check()) {
                  break label33;
               }

               num = -349190591 + -1548151457;
            } else {
               num = 1823629033 - 467316334;
            }

            label28:
            while (true) {
               switch (num) {
                  case -1897342048:
                  default:
                     if (Double.isNaN(this.Qb)) {
                        dVal = 0.0;
                        break label28;
                     }

                     num = 189431448 ^ -781944695;
                     break;
                  case -634517999:
                     dVal = Math.max(0.0, e - this.Qb);
                     break label28;
                  case 1356312699:
                     break label33;
               }
            }

            double dVal2 = dVal;
            this.value = this.value + (d - this.value) * (1.0 - Math.exp(-dVal2 / this.Qa));
            if (Math.abs(d - this.value) < 1.0E-5) {
               this.value = d;
            }
            break label31;
         }

         this.Qc = true;
         this.value = d;
      }

      this.Qb = e;
      return this.value;
   }

   public void apply(double d) {
      this.Qc = true;
      this.value = d;
   }

   public double getDouble() {
      return this.value;
   }
}
