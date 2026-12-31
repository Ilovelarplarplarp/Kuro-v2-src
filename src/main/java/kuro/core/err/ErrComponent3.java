package kuro.core.err;

public final class ErrComponent3 {
   public boolean flag = false;
   public boolean flagAlt = false;
   public int count = 14;
   public boolean flagNext = true;
   public boolean flagMain = false;
   public boolean flagSub = true;
   public int countAlt = 10;

   public void update() {
      this.count = Math.clamp(this.count, 1, 19);
      this.countAlt = Math.clamp(this.countAlt, 1, 100);
   }
}
