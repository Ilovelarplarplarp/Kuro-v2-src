package kuro.core.event;

public class EventComponent extends EventComponent4 {
   public void updateMain() {
      this.updateExtra();
   }

   public void updateNext() {
      this.updateAlt();
   }

   public boolean checkNext() {
      return this.checkAlt();
   }
}
