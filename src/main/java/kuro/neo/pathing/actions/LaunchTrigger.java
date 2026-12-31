package kuro.neo.pathing.actions;

import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.MovementSimulationState;
import org.jetbrains.annotations.NotNull;

public final class LaunchTrigger {
   public final int count;
   public int countAlt;
   public boolean flag;

   public LaunchTrigger(int i) {
      this.count = i;
   }

   public final boolean check() {
      return this.flag;
   }

   public final boolean matches(@NotNull MovementSimulationState arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!this.flag && arg.checkNext()) {
         int num = this.countAlt++;
         if (num < this.count) {
            return false;
         }

         this.flag = true;
         return true;
      } else {
         return false;
      }
   }
}
