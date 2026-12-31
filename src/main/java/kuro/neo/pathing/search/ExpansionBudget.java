package kuro.neo.pathing.search;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ExpansionBudget {
   public final int s;
   @NotNull
   public final SearchClock t;
   public int count;
   public int u;

   public ExpansionBudget(int i, @NotNull SearchClock arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.s = i;
      this.t = arg;
   }

   public final int getIntAlt() {
      return this.count;
   }

   public final int getInt() {
      return this.count - this.u;
   }

   public final boolean check() {
      return this.getInt() >= this.s;
   }

   public final void updateAlt() {
      int num = this.count++;
      this.t.update();
   }

   public final void update() {
      this.u = this.count;
   }
}
