package kuro.core.stats;

public record StatsData(boolean flag, int count) {
   public static final StatsData REF = new StatsData(false, 0);

   public boolean flagAlt() {
      return this.flag;
   }

   public int countAlt() {
      return this.count;
   }
}
