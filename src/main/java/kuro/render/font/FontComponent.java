package kuro.render.font;

import java.util.function.Supplier;

public class FontComponent {
   public final Supplier<Float> aAv;
   public final Supplier<FontMode> aAw;
   public long aAx = 0L;
   public final boolean aAy;
   public boolean aAz = false;

   public FontComponent(Supplier<Float> supplier, boolean bl, Supplier<FontMode> supplier2) {
      this.aAv = supplier;
      this.aAy = bl;
      this.apply(bl);
      this.aAw = supplier2;
   }

   public FontComponent(float f, boolean bl, FontMode arg) {
      this(() -> f, bl, () -> arg);
   }

   public float getFloat() {
      return (float)this.aAw.get().computeDouble(this.getDouble());
   }

   public void update() {
      this.aAz = this.aAy;
      this.aAx = (long)(
         this.aAy
            ? System.currentTimeMillis() - (1.0 - this.getDouble()) * this.aAv.get().floatValue()
            : System.currentTimeMillis() - this.getDouble() * this.aAv.get().floatValue()
      );
   }

   public boolean check() {
      return this.aAz;
   }

   public void apply(boolean bl) {
      this.aAx = (long)(
         !bl
            ? System.currentTimeMillis() - (1.0 - this.getDouble()) * this.aAv.get().floatValue()
            : System.currentTimeMillis() - this.getDouble() * this.aAv.get().floatValue()
      );
      this.aAz = bl;
   }

   public double getDouble() {
      return this.aAz
         ? this.computeDouble((float)(System.currentTimeMillis() - this.aAx) / this.aAv.get())
         : this.computeDouble(1.0F - (float)(System.currentTimeMillis() - this.aAx) / this.aAv.get());
   }

   public double computeDouble(double d) {
      return d < 0.0 ? 0.0 : Math.min(d, 1.0);
   }
}
