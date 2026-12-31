package kuro.render.draw;

public record DrawData2(DrawComponent4 auP, double auQ, double auR, double auS) {

   public static DrawData2 compute(double d, int i) {
      return new DrawData2(DrawComponent4.compute(i), d, 0.0, 1.4);
   }

   public static DrawData2 computeNext(double d) {
      return new DrawData2(DrawComponent4.asR, d, 0.0, 1.4);
   }

   public DrawData2 computeAlt(double d) {
      return new DrawData2(this.auP, this.auQ, d * this.auQ, this.auS);
   }

   public DrawData2 compute(double d) {
      return new DrawData2(this.auP, this.auQ, this.auR, d);
   }

   public DrawData2 compute(int i) {
      return new DrawData2(DrawComponent4.compute(i), this.auQ, this.auR, this.auS);
   }

   public static double computeDouble(double d) {
      return Math.floor(d * 64.0) / 64.0;
   }

   public double computeDouble(String string) {
      if (string.isEmpty()) {
         return 0.0;
      }

      DrawComponent4.Entry mapEntry = this.auP.compute(string);
      return mapEntry.atfAlt() * this.auQ + this.auR * mapEntry.atgAlt();
   }

   public double auSAlt() {
      return Math.round(this.auP.getDouble() * this.auQ);
   }

   public double getDoubleSub() {
      return Math.round(this.auP.getDoubleAlt() * this.auQ);
   }

   public double getDoubleAlt() {
      return this.auSAlt() + this.getDoubleSub();
   }

   public double getDoubleCore() {
      return computeDouble(this.auQ * this.auS);
   }

   public double getDoubleMain() {
      return this.computeDoubleAlt(this.getDoubleCore());
   }

   public double computeDoubleAlt(double d) {
      return Math.floor((d - this.getDoubleAlt()) / 2.0) + this.auSAlt();
   }

   public String formatText(String string, double d) {
      if (this.computeDouble(string) <= d) {
         return string;
      }

      double dVal = this.computeDouble("…");

      for (int num = string.length() - 1; num > 0; num--) {
         String str = string.substring(0, num);
         if (this.computeDouble(str) + dVal <= d) {
            return str + "…";
         }
      }

      return "…";
   }

   public DrawComponent4 auPAlt() {
      return this.auP;
   }

   public double getDouble() {
      return this.auQ;
   }

   public double getDoubleNext() {
      return this.auR;
   }

   public double getDoubleExtra() {
      return this.auS;
   }
}
