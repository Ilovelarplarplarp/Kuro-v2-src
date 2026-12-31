package kuro.util.timer;

public class TimerComponent {
   public long Bi;
   public boolean Bj;
   public boolean Bk;
   public long longVal;
   public long longValAlt;

   public void apply(long l) {
      this.longVal = System.currentTimeMillis() + l;
      this.Bi = l;
      this.Bk = true;
      this.Bj = false;
   }

   public void apply(double d) {
      this.longVal = System.currentTimeMillis() + (long)d;
      this.Bi = (long)d;
      this.Bk = true;
      this.Bj = false;
   }

   public boolean check() {
      return System.currentTimeMillis() >= this.longVal;
   }

   public void updateMain() {
      if (this.Bk && !this.Bj) {
         this.Bi = this.longVal - System.currentTimeMillis();
         this.Bj = true;
      }
   }

   public void updateNext() {
      if (this.Bk && this.Bj) {
         this.longVal = System.currentTimeMillis() + this.Bi;
         this.Bj = false;
      }
   }

   public long getLong() {
      return this.Bj ? this.Bi : Math.max(0L, this.longVal - System.currentTimeMillis());
   }

   public void apply(boolean bl) {
      if (this.Bk && !bl) {
         this.update();
      } else {
         this.longValAlt = System.currentTimeMillis();
      }

      this.Bk = true;
   }

   public void applyAlt(boolean bl) {
      if (this.Bk && !bl) {
         this.updateAlt();
      } else {
         this.updateSub();
      }
   }

   public long getLongAlt() {
      return this.Bk && !this.Bj ? System.currentTimeMillis() - this.longValAlt : this.Bi;
   }

   public void updateAlt() {
      if (this.Bk && !this.Bj) {
         this.Bi = System.currentTimeMillis() - this.longValAlt;
         this.Bj = true;
      }
   }

   public void update() {
      if (this.Bk && this.Bj) {
         this.longValAlt = System.currentTimeMillis() - this.Bi;
         this.Bj = false;
      }
   }

   public void updateSub() {
      this.Bk = false;
      this.Bj = false;
      this.longVal = 0L;
      this.Bi = 0L;
   }

   public boolean checkAlt() {
      return this.Bk;
   }
}
