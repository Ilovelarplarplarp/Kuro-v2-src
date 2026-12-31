package kuro.event;

public abstract class Event {
   public final boolean flag;
   public boolean flagAlt;

   public Event(boolean bl) {
      this.flag = bl;
   }

   public Event() {
      this(false);
   }

   public final boolean checkMain() {
      return this.flag;
   }

   public final boolean checkSub() {
      return this.flagAlt;
   }

   public final boolean check() {
      if (!this.flag) {
         KuroEvent4.apply(this);
         return false;
      } else {
         this.flagAlt = true;
         return true;
      }
   }

   public final void update() {
      this.flagAlt = false;
   }

   public final void applyAlt(boolean bl) {
      if (bl && !this.flag) {
         KuroEvent4.apply(this);
      } else {
         this.flagAlt = bl;
      }
   }
}
