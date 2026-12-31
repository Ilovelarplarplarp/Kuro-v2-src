package kuro.neo.pathing.find;

import java.util.List;
import kuro.neo.lambda.context.SafeContext;

public final class BlockFinder$FindJob$Part implements Runnable {
   public kuro.neo.pathing.find.BlockFinder.FindJob ref;
   public java.util.List list;

   public BlockFinder$FindJob$Part(BlockFinder.FindJob arg, List list) {
      this.ref = arg;
      this.list = list;
   }

   @Override
   public final void run() {
      SafeContext safeContext = SafeContext.REF.get();
      if (safeContext != null) {
         SafeContext safeContext2 = safeContext;
         boolean flag = false;
         this.ref.apply(safeContext2, this.list);
      }
   }
}
