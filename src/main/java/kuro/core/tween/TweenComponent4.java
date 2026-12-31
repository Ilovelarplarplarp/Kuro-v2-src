package kuro.core.tween;

public class TweenComponent4 {
   public long longVal;

   public TweenComponent4() {
      this.update();
   }

   public void update() {
      this.longVal = System.currentTimeMillis();
   }

   public void apply(long l) {
      this.longVal = System.currentTimeMillis() + l;
   }

   public long getLong() {
      return this.longVal;
   }

   public long getLongAlt() {
      return System.currentTimeMillis() - this.longVal;
   }

   public boolean matches(long l) {
      return this.getLongAlt() >= l;
   }

   public boolean matches(double d) {
      return this.getLongAlt() >= d;
   }
}
