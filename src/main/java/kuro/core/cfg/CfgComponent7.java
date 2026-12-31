package kuro.core.cfg;

import kuro.event.Event;

public class CfgComponent7 extends Event {
   public final int count;
   public final int countAlt;

   public CfgComponent7(int i, int j) {
      this.count = i;
      this.countAlt = j;
   }

   public int getIntAlt() {
      return this.count;
   }

   public int getInt() {
      return this.countAlt;
   }

   public boolean checkNext() {
      return this.countAlt == 1;
   }

   public boolean checkAlt() {
      return this.countAlt == 0;
   }
}
