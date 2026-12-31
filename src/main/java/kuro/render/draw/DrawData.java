package kuro.render.draw;

import kuro.ui.layout.LayoutApi;
import kuro.ui.layout.LayoutComponent6;

public record DrawData(double asG, double asH, double asI, double asJ) {
   public static final DrawData asK = new DrawData(0.0, 0.0, 0.0, 0.0);
   public static final DrawData asL = new DrawData(1.0, 1.0, 1.0, 1.0);

   public static DrawData compute(String string) {
      String str = string.startsWith("#") ? string.substring(1) : string;
      int num = Integer.parseInt(str, 16);
      return new DrawData((num >> 16 & 0xFF) / 255.0, (num >> 8 & 0xFF) / 255.0, (num & 0xFF) / 255.0, 1.0);
   }

   public static DrawData compute(int i, int j, int k, double d) {
      return new DrawData(i / 255.0, j / 255.0, k / 255.0, d);
   }

   public DrawData computeAlt(double d) {
      return new DrawData(this.asG, this.asH, this.asI, d);
   }

   public DrawData compute(double d) {
      return new DrawData(this.asG, this.asH, this.asI, this.asJ * d);
   }

   public DrawData compute(DrawData arg, double d) {
      return new DrawData(
         this.asG * d + arg.asG * (1.0 - d), this.asH * d + arg.asH * (1.0 - d), this.asI * d + arg.asI * (1.0 - d), this.asJ * d + arg.asJ * (1.0 - d)
      );
   }

   public double[] get() {
      return new double[]{this.asG * this.asJ, this.asH * this.asJ, this.asI * this.asJ, this.asJ};
   }

   public static DrawData compute(double[] ds) {
      double dVal = ds[3];
      return dVal <= 1.0E-9 ? asK : new DrawData(ds[0] / dVal, ds[1] / dVal, ds[2] / dVal, dVal);
   }

   public double asJAlt() {
      return this.asG;
   }

   public double getDoubleNext() {
      return this.asH;
   }

   public double getDouble() {
      return this.asI;
   }

   public double getDoubleAlt() {
      return this.asJ;
   }

   public static final class Part {
      public final LayoutComponent6 asM;

      public Part(double d, LayoutApi arg) {
         this.asM = new LayoutComponent6(4, d, arg);
      }

      public Part(double d, double e, LayoutApi arg) {
         this.asM = new LayoutComponent6(4, d, e, arg);
      }

      public DrawData compute(DrawData arg, double d) {
         return DrawData.compute(this.asM.compute(arg.get(), d));
      }

      public void apply(DrawData arg) {
         this.asM.apply(arg.get());
      }

      public DrawData get() {
         return DrawData.compute(this.asM.get());
      }
   }
}
