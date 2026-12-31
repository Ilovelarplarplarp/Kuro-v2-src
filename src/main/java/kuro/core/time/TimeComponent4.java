package kuro.core.time;

import net.minecraft.client.network.ClientPlayerEntity;

public class TimeComponent4 extends TimeComponent {
   public double value;
   public double valueAlt;

   public TimeComponent4(double d, double e) {
      this.value = d;
      this.valueAlt = e;
   }

   public void apply(double d, double e) {
      this.value = d;
      this.valueAlt = e;
   }

   @Override
   public boolean check() {
      ClientPlayerEntity player2 = MC.player;
      if (player2 == null) {
         return false;
      }

      this.value = this.checkMain() ? 0.0 : this.value - player2.getX();
      this.valueAlt = this.checkExtra() ? 0.0 : this.valueAlt - player2.getZ();
      double dVal = this.checkCore() ? 0.1 : this.getDouble();
      return Math.abs(this.value) <= dVal && Math.abs(this.valueAlt) <= dVal;
   }
}
