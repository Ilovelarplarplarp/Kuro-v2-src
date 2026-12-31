package kuro.neo.pathing.find;

import kuro.neo.lambda.context.SafeContext;
import kuro.neo.pathing.session.CoarseService;

public final class BlockFinder$FindJob$Part3 implements Runnable {
   public kuro.neo.pathing.find.BlockFinder.FindJob ref;
   public kuro.neo.pathing.find.BlockFinder.Probe refAlt;
   public kuro.neo.pathing.session.CoarseService.Frame refNext;

   public BlockFinder$FindJob$Part3(BlockFinder.FindJob arg, BlockFinder.Probe arg2, CoarseService.Frame arg3) {
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
   }

   @Override
   public final void run() {
      SafeContext safeContext = SafeContext.REF.get();
      if (safeContext != null) {
         SafeContext safeContext2 = safeContext;
         boolean flag = false;
         this.ref.apply(safeContext2, this.refAlt, this.refNext);
      }
   }
}
