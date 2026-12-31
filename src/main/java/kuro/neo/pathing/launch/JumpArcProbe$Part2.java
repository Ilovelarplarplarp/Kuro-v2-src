package kuro.neo.pathing.launch;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;

public final class JumpArcProbe$Part2 implements Function0<LongOpenHashSet> {
   public kuro.neo.pathing.world.CoarseVoxelView ref;
   public kuro.neo.pathing.core.Stance refAlt;
   public int count;
   public int countAlt;
   public java.util.List list;
   public double value;
   public double valueAlt;
   public boolean flag;

   public JumpArcProbe$Part2(CoarseVoxelView arg, Stance arg2, int i, int j, List list, double d, double e, boolean bl) {
      this.ref = arg;
      this.refAlt = arg2;
      this.count = i;
      this.countAlt = j;
      this.list = list;
      this.value = d;
      this.valueAlt = e;
      this.flag = bl;
   }

   public final LongOpenHashSet getLongOpenHashSet() {
      LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
      LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
      boolean flag2 = false;
      LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
      boolean flag3 = false;
      JumpArcProbe.REF.compute(this.ref, this.refAlt, this.count, this.countAlt, this.list, this.value, this.valueAlt, this.flag, longOpenHashSet3);
      return longOpenHashSet;
   }

   @Override
   public final LongOpenHashSet invoke() {
      return this.getLongOpenHashSet();
   }
}
