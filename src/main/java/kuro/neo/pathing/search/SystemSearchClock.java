package kuro.neo.pathing.search;

public final class SystemSearchClock implements SearchClock {
   public final long jw = System.nanoTime();

   @Override
   public long getLongAlt() {
      return (System.nanoTime() - this.jw) / 1000000;
   }
}
