package kuro.neo.pathing.coarse;

public final class FallEdge {
   public final int count;
   public final int countAlt;
   public final int countNext;
   public final double value;
   public final boolean flag;
   public final boolean flagAlt;
   public final boolean flagNext;

   public FallEdge(int i, int j, int k, double d, boolean bl, boolean bl2, boolean bl3) {
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
      this.value = d;
      this.flag = bl;
      this.flagAlt = bl2;
      this.flagNext = bl3;
   }

   public final int getIntNext() {
      return this.count;
   }

   public final int getIntAlt() {
      return this.countAlt;
   }

   public final int getInt() {
      return this.countNext;
   }

   public final double getDouble() {
      return this.value;
   }

   public final boolean check() {
      return this.flag;
   }

   public final boolean checkAlt() {
      return this.flagAlt;
   }

   public final boolean checkNext() {
      return this.flagNext;
   }
}
