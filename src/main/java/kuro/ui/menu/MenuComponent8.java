package kuro.ui.menu;

public final class MenuComponent8 {
   public static final double ZM = 260.0;
   public static final double ZN = 24.0;
   public static final double ZO = 6.0;
   public static final double ZP = 14.0;
   public static final double ZQ = 18.0;
   public static final double ZR = 18.0;
   public static final double ZS = 40.0;
   public static final double ZT = 94.0;
   public static final double ZU = 202.0;
   public final double ZV;
   public final double ZW;
   public final double ZX;
   public final double ZY;
   public final double ZZ;
   public final double aaa;
   public final double aab;
   public final double aac;
   public final double aad;
   public final double aae;
   public final double aaf;
   public final double aag;
   public final double aah;

   public MenuComponent8(double d) {
      this.ZV = MenuComponent16.computeDouble(d, 94.0, 202.0);
      this.ZW = 24.0 * this.ZV;
      this.ZX = 6.0 * this.ZV;
      double dVal = this.ZX + 14.0 * this.ZV;
      this.ZY = Math.round(d / 2.0 - (94.0 + 202.0 * this.ZV) / 2.0) + 40.0;
      this.ZZ = this.ZY + 18.0;
      this.aaa = this.ZZ + 18.0;
      this.aab = this.aaa + this.ZW + this.ZX;
      this.aac = this.aab + this.ZW + dVal;
      this.aad = this.aac + 18.0;
      this.aae = this.aad + this.ZW + this.ZX;
      this.aaf = this.aae + this.ZW + this.ZX;
      this.aag = this.aaf + this.ZW + dVal;
      this.aah = this.aag + this.ZW;
   }

   public static MenuComponent8 compute(double d) {
      return new MenuComponent8(d);
   }
}
