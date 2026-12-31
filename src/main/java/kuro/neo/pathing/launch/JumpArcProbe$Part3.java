package kuro.neo.pathing.launch;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;

public final class JumpArcProbe$Part3 implements Function0<LongOpenHashSet> {
   public kuro.neo.pathing.world.CoarseVoxelView ref;
   public kuro.neo.pathing.core.Stance refAlt;
   public kuro.neo.pathing.core.Stance refNext;
   public java.util.List list;
   public kotlin.jvm.functions.Function1 function1;

   public JumpArcProbe$Part3(CoarseVoxelView arg, Stance arg2, Stance arg3, List list, Function1 function1) {
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.list = list;
      this.function1 = function1;
   }

   public final LongOpenHashSet getLongOpenHashSet() {
      LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
      LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
      boolean flag = false;
      LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
      boolean flag2 = false;
      JumpArcProbe.REF.compute(this.ref, this.refAlt, this.refNext, this.list, this.function1, longOpenHashSet3);
      return longOpenHashSet;
   }

   @Override
   public final LongOpenHashSet invoke() {
      return this.getLongOpenHashSet();
   }
}
