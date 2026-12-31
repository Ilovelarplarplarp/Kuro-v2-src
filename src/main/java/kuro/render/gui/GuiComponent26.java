package kuro.render.gui;

import java.util.Random;

public class GuiComponent26 {
   public static final GuiComponent26 azp = new GuiComponent26();
   public final Random azq = new Random();

   public Random getRandom() {
      return this.azq;
   }

   public int computeInt(int i, int j) {
      return i >= j ? i : i + this.azq.nextInt(j - i + 1);
   }

   public float computeFloat(float f, float g) {
      return GuiComponent17.computeFloatNext(f + this.azq.nextFloat() * (g - f), f, g);
   }

   public double computeDouble(double d, double e) {
      return d >= e ? d : d + this.azq.nextDouble() * (e - d);
   }
}
