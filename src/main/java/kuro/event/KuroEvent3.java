package kuro.event;

public enum KuroEvent3 {
   REF(4),
   REFAlt(3),
   REFNext(2),
   REFMain(1),
   REFSub(0);

   public final int count;

   KuroEvent3(int j) {
      this.count = j;
   }
}
