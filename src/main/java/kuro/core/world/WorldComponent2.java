package kuro.core.world;

public class WorldComponent2 extends WorldComponent8 {
   public final Runnable runnable;

   public WorldComponent2(String string, String string2, Runnable runnable) {
      super(string, string2, false);
      this.runnable = runnable;
   }

   @Override
   public Boolean getBoolean() {
      return false;
   }

   @Override
   public void apply(Boolean boolean_) {
      if (Boolean.TRUE.equals(boolean_)) {
         this.runnable.run();
      }
   }
}
