package kuro.core.world;

public class WorldComponent6 extends WorldComponent9<Integer> {
   public int count;

   public WorldComponent6(String string, int i) {
      this(string, "", i);
   }

   public WorldComponent6(String string, String string2, int i) {
      super(string, string2);
      this.count = i;
   }

   public Integer getInteger() {
      return this.count;
   }

   public void apply(Integer integer) {
      if (integer != null) {
         this.count = integer;
         this.applyAlt(integer);
      }
   }

   public int getInt() {
      return this.count >> 16 & 0xFF;
   }

   public int getIntAlt() {
      return this.count >> 8 & 0xFF;
   }

   public int getIntMain() {
      return this.count & 0xFF;
   }

   public int getIntNext() {
      return this.count >> 24 & 0xFF;
   }

   @Override
   public Integer getObject() {
      return this.getInteger();
   }
}
