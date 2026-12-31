package kuro.render.draw;

import java.util.ArrayList;
import java.util.List;
import org.lwjgl.nanovg.NanoVG;

public final class DrawComponent7 {
   public static final int auD = 0;
   public static final int auE = 1;
   public static final int auF = 2;
   public static final int auG = 3;
   public static final int auH = 4;
   public static final int auI = 5;
   public final List<double[]> auJ = new ArrayList<>();
   public String auK;
   public int anM;

   public static DrawComponent7 compute(String string) {
      return new DrawComponent7().computeAlt(string);
   }

   public DrawComponent7 compute(double d, double e, double f) {
      this.auJ.add(new double[]{4.0, d, e, f});
      return this;
   }

   public DrawComponent7 compute(double d, double e, double f, double g, double h) {
      this.auJ.add(new double[]{5.0, d, e, f, g, h});
      return this;
   }

   public void apply(long l) {
      for (double[] dValArr : this.auJ) {
         switch ((int)dValArr[0]) {
            case 0:
               NanoVG.nvgMoveTo(l, (float)dValArr[1], (float)dValArr[2]);
               break;
            case 1:
               NanoVG.nvgLineTo(l, (float)dValArr[1], (float)dValArr[2]);
               break;
            case 2:
               NanoVG.nvgBezierTo(l, (float)dValArr[1], (float)dValArr[2], (float)dValArr[3], (float)dValArr[4], (float)dValArr[5], (float)dValArr[6]);
               break;
            case 3:
               NanoVG.nvgClosePath(l);
               break;
            case 4:
               NanoVG.nvgCircle(l, (float)dValArr[1], (float)dValArr[2], (float)dValArr[3]);
               break;
            case 5:
               NanoVG.nvgRoundedRect(l, (float)dValArr[1], (float)dValArr[2], (float)dValArr[3], (float)dValArr[4], (float)dValArr[5]);
         }
      }
   }

   public List<double[]> getList() {
      ArrayList list = new ArrayList();

      for (double[] dValArr : this.auJ) {
         if (dValArr[0] == 0.0 || dValArr[0] == 1.0) {
            list.add(new double[]{dValArr[1], dValArr[2]});
         }
      }

      return list;
   }

   public DrawComponent7 computeAlt(String string) {
      this.auK = string;
      this.anM = 0;
      double dVal = 0.0;
      double dVal2 = 0.0;
      double dVal3 = 0.0;
      double dVal4 = 0.0;
      double dVal5 = 0.0;
      double dVal6 = 0.0;
      char ch = 0;
      char ch2 = 0;

      while (true) {
         this.update();
         if (this.anM >= this.auK.length()) {
            return this;
         }

         char ch3 = this.auK.charAt(this.anM);
         if (Character.isLetter(ch3)) {
            ch = ch3;
            this.anM++;
         } else if (ch == 'M') {
            ch = 'L';
         } else if (ch == 'm') {
            ch = 'l';
         }

         boolean flag = Character.isLowerCase(ch);
         double dVal7 = flag ? dVal : 0.0;
         double dVal8 = flag ? dVal2 : 0.0;
         switch (Character.toUpperCase(ch)) {
            case 'A':
               double dVal9 = this.getDouble();
               double dVal10 = this.getDouble();
               double dVal11 = this.getDouble();
               boolean flag2 = this.check();
               boolean flag3 = this.check();
               double dVal12 = dVal7 + this.getDouble();
               double dVal13 = dVal8 + this.getDouble();
               this.apply(dVal, dVal2, dVal9, dVal10, dVal11, flag2, flag3, dVal12, dVal13);
               dVal = dVal12;
               dVal2 = dVal13;
               break;
            case 'B':
            case 'D':
            case 'E':
            case 'F':
            case 'G':
            case 'I':
            case 'J':
            case 'K':
            case 'N':
            case 'O':
            case 'P':
            case 'R':
            case 'T':
            case 'U':
            case 'W':
            case 'X':
            case 'Y':
            default:
               throw new IllegalArgumentException("bad svg path command " + ch + " in " + this.auK);
            case 'C':
               double dVal14 = dVal7 + this.getDouble();
               double dVal15 = dVal8 + this.getDouble();
               double dVal16 = dVal7 + this.getDouble();
               double dVal17 = dVal8 + this.getDouble();
               dVal = dVal7 + this.getDouble();
               dVal2 = dVal8 + this.getDouble();
               this.auJ.add(new double[]{2.0, dVal14, dVal15, dVal16, dVal17, dVal, dVal2});
               dVal5 = dVal16;
               dVal6 = dVal17;
               break;
            case 'H':
               dVal = (flag ? dVal : 0.0) + this.getDouble();
               this.auJ.add(new double[]{1.0, dVal, dVal2});
               break;
            case 'L':
               dVal = dVal7 + this.getDouble();
               dVal2 = dVal8 + this.getDouble();
               this.auJ.add(new double[]{1.0, dVal, dVal2});
               break;
            case 'M':
               dVal = dVal7 + this.getDouble();
               dVal2 = dVal8 + this.getDouble();
               dVal3 = dVal;
               dVal4 = dVal2;
               this.auJ.add(new double[]{0.0, dVal, dVal2});
               break;
            case 'Q':
               double dVal18 = dVal7 + this.getDouble();
               double dVal19 = dVal8 + this.getDouble();
               double dVal20 = dVal7 + this.getDouble();
               double dVal21 = dVal8 + this.getDouble();
               this.auJ
                  .add(
                     new double[]{
                        2.0,
                        dVal + 0.6666666666666666 * (dVal18 - dVal),
                        dVal2 + 0.6666666666666666 * (dVal19 - dVal2),
                        dVal20 + 0.6666666666666666 * (dVal18 - dVal20),
                        dVal21 + 0.6666666666666666 * (dVal19 - dVal21),
                        dVal20,
                        dVal21
                     }
                  );
               dVal = dVal20;
               dVal2 = dVal21;
               break;
            case 'S':
               boolean flag4 = "CcSs".indexOf(ch2) >= 0;
               double dVal22 = flag4 ? 2.0 * dVal - dVal5 : dVal;
               double dVal23 = flag4 ? 2.0 * dVal2 - dVal6 : dVal2;
               double dVal24 = dVal7 + this.getDouble();
               double dVal25 = dVal8 + this.getDouble();
               dVal = dVal7 + this.getDouble();
               dVal2 = dVal8 + this.getDouble();
               this.auJ.add(new double[]{2.0, dVal22, dVal23, dVal24, dVal25, dVal, dVal2});
               dVal5 = dVal24;
               dVal6 = dVal25;
               break;
            case 'V':
               dVal2 = (flag ? dVal2 : 0.0) + this.getDouble();
               this.auJ.add(new double[]{1.0, dVal, dVal2});
               break;
            case 'Z':
               this.auJ.add(new double[]{3.0});
               dVal = dVal3;
               dVal2 = dVal4;
         }

         ch2 = ch;
      }
   }

   public void update() {
      while (
         this.anM < this.auK.length()
            && (this.auK.charAt(this.anM) == ' ' || this.auK.charAt(this.anM) == ',' || this.auK.charAt(this.anM) == '\n' || this.auK.charAt(this.anM) == '\t')
      ) {
         this.anM++;
      }
   }

   public boolean check() {
      this.update();
      return this.auK.charAt(this.anM++) == '1';
   }

   public double getDouble() {
      this.update();
      int num = this.anM;
      if (this.anM < this.auK.length() && (this.auK.charAt(this.anM) == '-' || this.auK.charAt(this.anM) == '+')) {
         this.anM++;
      }

      boolean flag = false;

      while (this.anM < this.auK.length()) {
         char ch = this.auK.charAt(this.anM);
         if (Character.isDigit(ch)) {
            this.anM++;
         } else if (ch == '.' && !flag) {
            flag = true;
            this.anM++;
         } else {
            if (ch != 'e' && ch != 'E') {
               break;
            }

            this.anM++;
            if (this.anM < this.auK.length() && (this.auK.charAt(this.anM) == '-' || this.auK.charAt(this.anM) == '+')) {
               this.anM++;
            }
         }
      }

      return Double.parseDouble(this.auK.substring(num, this.anM));
   }

   public void apply(double d, double e, double f, double g, double h, boolean bl, boolean bl2, double i, double j) {
      if (f != 0.0 && g != 0.0) {
         f = Math.abs(f);
         g = Math.abs(g);
         double dVal = Math.toRadians(h);
         double dVal2 = Math.cos(dVal);
         double dVal3 = Math.sin(dVal);
         double dVal4 = (d - i) / 2.0;
         double dVal5 = (e - j) / 2.0;
         double dVal6 = dVal2 * dVal4 + dVal3 * dVal5;
         double dVal7 = -dVal3 * dVal4 + dVal2 * dVal5;
         double dVal8 = dVal6 * dVal6 / (f * f) + dVal7 * dVal7 / (g * g);
         if (dVal8 > 1.0) {
            double dVal9 = Math.sqrt(dVal8);
            f *= dVal9;
            g *= dVal9;
         }

         double dVal10 = f * f * g * g - f * f * dVal7 * dVal7 - g * g * dVal6 * dVal6;
         double dVal11 = f * f * dVal7 * dVal7 + g * g * dVal6 * dVal6;
         double dVal12 = Math.sqrt(Math.max(0.0, dVal10 / dVal11)) * (bl == bl2 ? -1 : 1);
         double dVal13 = dVal12 * f * dVal7 / g;
         double dVal14 = -dVal12 * g * dVal6 / f;
         double dVal15 = dVal2 * dVal13 - dVal3 * dVal14 + (d + i) / 2.0;
         double dVal16 = dVal3 * dVal13 + dVal2 * dVal14 + (e + j) / 2.0;
         double dVal17 = computeDouble(1.0, 0.0, (dVal6 - dVal13) / f, (dVal7 - dVal14) / g);
         double dVal18 = computeDouble((dVal6 - dVal13) / f, (dVal7 - dVal14) / g, (-dVal6 - dVal13) / f, (-dVal7 - dVal14) / g);
         if (!bl2 && dVal18 > 0.0) {
            dVal18 -= Math.PI * 2;
         } else if (bl2 && dVal18 < 0.0) {
            dVal18 += Math.PI * 2;
         }

         int num = (int)Math.ceil(Math.abs(dVal18) / (Math.PI / 2) - 1.0E-9);
         double dVal19 = dVal18 / num;
         double dVal20 = 1.3333333333333333 * Math.tan(dVal19 / 4.0);

         for (int num2 = 0; num2 < num; num2++) {
            double dVal21 = dVal17 + num2 * dVal19;
            double dVal22 = dVal21 + dVal19;
            double dVal23 = Math.cos(dVal21);
            double dVal24 = Math.sin(dVal21);
            double dVal25 = Math.cos(dVal22);
            double dVal26 = Math.sin(dVal22);
            double[] dValArr = compute(dVal23 - dVal20 * dVal24, dVal24 + dVal20 * dVal23, f, g, dVal2, dVal3, dVal15, dVal16);
            double[] dValArr2 = compute(dVal25 + dVal20 * dVal26, dVal26 - dVal20 * dVal25, f, g, dVal2, dVal3, dVal15, dVal16);
            double[] dValArr3 = compute(dVal25, dVal26, f, g, dVal2, dVal3, dVal15, dVal16);
            this.auJ.add(new double[]{2.0, dValArr[0], dValArr[1], dValArr2[0], dValArr2[1], dValArr3[0], dValArr3[1]});
         }
      } else {
         this.auJ.add(new double[]{1.0, i, j});
      }
   }

   public static double[] compute(double d, double e, double f, double g, double h, double i, double j, double k) {
      double dVal = d * f;
      double dVal2 = e * g;
      return new double[]{h * dVal - i * dVal2 + j, i * dVal + h * dVal2 + k};
   }

   public static double computeDouble(double d, double e, double f, double g) {
      return Math.atan2(d * g - e * f, d * f + e * g);
   }
}
