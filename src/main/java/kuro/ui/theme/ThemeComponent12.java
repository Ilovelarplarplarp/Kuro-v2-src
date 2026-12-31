package kuro.ui.theme;

import java.util.ArrayList;
import java.util.List;

public abstract class ThemeComponent12 {
   public ThemeComponent12 amW;
   public final List<ThemeComponent12> amX = new ArrayList<>();
   public double value;
   public double valueAlt;
   public double RG;
   public double valueNext;
   public boolean amY;
   public boolean flag;
   public boolean amZ = true;
   public ThemeComponent12.Mode ana;

   public <T extends ThemeComponent12> T compute(T arg) {
      arg.amW = this;
      this.amX.add(arg);
      return (T)arg;
   }

   public void updateExtra() {
      for (ThemeComponent12 themeComponent12 : this.amX) {
         themeComponent12.amW = null;
      }

      this.amX.clear();
   }

   public ThemeComponent12 compute(double d, double e, double f, double g) {
      this.value = d;
      this.valueAlt = e;
      this.RG = f;
      this.valueNext = g;
      return this;
   }

   public boolean matches(double d, double e) {
      return d >= this.value && d < this.value + this.RG && e >= this.valueAlt && e < this.valueAlt + this.valueNext;
   }

   public ThemeComponent12 compute(double d, double e) {
      if (!this.amZ) {
         return null;
      }

      int num = -2048944318 - -1537605129;

      while (true) {
         int num2;
         switch (num) {
            case -877272557:
            default:
               return this.matches(d, e) ? this : null;
            case -511339189:
               num2 = this.amX.size() - 1;
         }

         label37:
         while (num2 >= 0) {
            ThemeComponent12 themeComponent12 = this.amX.get(num2).compute(d, e);
            if (themeComponent12 != null) {
               return themeComponent12;
            }

            num = -1911070975 - 95190295;

            while (true) {
               switch (num) {
                  case -2006261270:
                  default:
                     num2--;
                     num = -882627204 + -1978574483;
                     break;
                  case 1433765609:
                     continue label37;
               }
            }
         }

         num = 133505440 - 1010777997;
      }
   }

   public void apply(double d) {
      this.applySub(d);
   }

   public void applySub(double d) {
      for (ThemeComponent12 themeComponent12 : this.amX) {
         themeComponent12.apply(d);
      }
   }

   public ThemeComponent12.Mode getAlt() {
      ThemeComponent12 themeComponent12 = this;

      label23:
      while (themeComponent12 != null) {
         if (themeComponent12.ana != null) {
            return themeComponent12.ana;
         }

         int num = 471923188 - 195191152;

         while (true) {
            switch (num) {
               case 276732036:
               default:
                  themeComponent12 = themeComponent12.amW;
                  num = 913759498 + -220001121;
                  break;
               case 693758377:
                  continue label23;
            }
         }
      }

      return ThemeComponent12.Mode.anb;
   }

   public boolean matches(ThemeComponent12 arg) {
      ThemeComponent12 themeComponent12 = arg;

      label23:
      while (themeComponent12 != null) {
         if (themeComponent12 == this) {
            return true;
         }

         int num = 139319877 - 2058161290;

         while (true) {
            switch (num) {
               case -1918841413:
               default:
                  themeComponent12 = themeComponent12.amW;
                  num = -147285943 + 1451626203;
                  break;
               case 1304340260:
                  continue label23;
            }
         }
      }

      return false;
   }

   public <T> T computeObject(Class<T> class_) {
      ThemeComponent12 themeComponent12 = this;

      label23:
      while (themeComponent12 != null) {
         if (class_.isInstance(themeComponent12)) {
            return (T)themeComponent12;
         }

         int num = 234318274 ^ 1301221443;

         while (true) {
            switch (num) {
               case 1081637249:
               default:
                  themeComponent12 = themeComponent12.amW;
                  num = 75258459 - -1413045152;
                  break;
               case 1488303611:
                  continue label23;
            }
         }
      }

      return null;
   }

   public double getDoubleExtra() {
      return 0.0;
   }

   public boolean checkAlt() {
      return false;
   }

   public boolean checkNext() {
      return false;
   }

   public boolean matches(double d, double e, int i) {
      return false;
   }

   public boolean checkExtra() {
      return false;
   }

   public boolean check() {
      return false;
   }

   public enum Mode {
      anb,
      anc,
      and,
      ane,
      anf;
   }
}
