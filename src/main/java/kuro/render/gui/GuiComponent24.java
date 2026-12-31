package kuro.render.gui;

public class GuiComponent24 {
   public long Eq = System.currentTimeMillis();

   public boolean matches(float f) {
      return (float)(System.currentTimeMillis() - this.Eq) > f;
   }

   public float getFloat() {
      return (float)(System.currentTimeMillis() - this.Eq);
   }

   public void update() {
      this.Eq = System.currentTimeMillis();
   }
}
