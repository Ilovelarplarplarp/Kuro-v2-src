package kuro.core.event;

public class EventComponent3 extends EventComponent4 {
   public volatile int count;

   public void updateMain() {
      this.apply(true);
   }

   public boolean checkNext() {
      return this.checkAlt();
   }

   public void updateNext() {
      this.count = 1;
   }

   public void updateSub() {
      this.count = 0;
   }

   public boolean checkMain() {
      if (this.count > 0) {
         this.count--;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void updateAlt() {
      super.updateAlt();
      this.count = 0;
   }
}
