package kuro.neo.lambda.interaction.managers;

import java.util.Collection;
import kuro.neo.lambda.context.Automated;
import kuro.neo.lambda.event.events.TickEvent;
import org.jetbrains.annotations.NotNull;

public abstract class Request implements Automated {
   public int count;
   public boolean flag = true;

   public abstract int getInt();

   public final int getIntAlt() {
      return this.count;
   }

   public final void apply(int i) {
      this.count = i;
   }

   public final boolean checkAlt() {
      return this.flag;
   }

   public final void apply(boolean bl) {
      this.flag = bl;
   }

   @NotNull
   public abstract Collection<TickEvent> getCollection();

   public abstract boolean check();

   public abstract boolean checkNext();

   @NotNull
   public abstract Request computeAlt(boolean bl);

   public static Request compute(Request arg, boolean bl, int i, Object object) {
      if (object != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submit");
      }

      if ((i & 1) != 0) {
         bl = true;
      }

      return arg.computeAlt(bl);
   }
}
