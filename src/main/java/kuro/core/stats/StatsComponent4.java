package kuro.core.stats;

public final class StatsComponent4 {
   public int count;
   public int countAlt;
   public int countNext;

   public StatsComponent4() {
   }

   public StatsComponent4(int i, int j, int k) {
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
   }

   public void update() {
      this.count = 0;
      this.countAlt = 0;
      this.countNext = 0;
   }

   public StatsComponent4 get() {
      return new StatsComponent4(this.count, this.countAlt, this.countNext);
   }
}
