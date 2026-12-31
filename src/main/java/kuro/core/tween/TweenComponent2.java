package kuro.core.tween;

public class TweenComponent2 extends TweenComponent4 {
   @Override
   public void update() {
      this.longVal = System.nanoTime();
   }

   @Override
   public long getLongAlt() {
      return System.nanoTime() - this.longVal;
   }

   public double getDouble() {
      return this.getLongAlt() / 1000000.0;
   }

   @Override
   public boolean matches(long l) {
      return this.getLongAlt() >= l;
   }
}
