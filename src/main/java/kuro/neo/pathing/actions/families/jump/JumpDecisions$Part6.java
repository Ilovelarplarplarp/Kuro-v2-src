package kuro.neo.pathing.actions.families.jump;

public final class JumpDecisions$Part6 {
   public final int count;
   public final double value;
   public final double valueAlt;
   public final double valueNext;

   public JumpDecisions$Part6(int i, double d, double e, double f) {
      this.count = i;
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
   }

   public final int getInt() {
      return this.count;
   }

   public final double getDoubleAlt() {
      return this.value;
   }

   public final double getDoubleNext() {
      return this.valueAlt;
   }

   public final double getDouble() {
      return this.valueNext;
   }
}
