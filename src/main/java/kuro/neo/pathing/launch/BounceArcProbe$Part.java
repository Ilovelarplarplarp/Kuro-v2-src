package kuro.neo.pathing.launch;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import kotlin.jvm.functions.Function0;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;

public final class BounceArcProbe$Part implements Function0<LongOpenHashSet> {
   public kuro.neo.pathing.world.CoarseVoxelView ref;
   public kuro.neo.pathing.core.Stance refAlt;
   public int count;
   public int countAlt;
   public double value;
   public int countNext;
   public int countMain;
   public double valueAlt;
   public int[] countArray;
   public int countSub;
   public double valueNext;

   public BounceArcProbe$Part(CoarseVoxelView arg, Stance arg2, int i, int j, double d, int k, int l, double e, int[] is, int m, double f) {
      this.ref = arg;
      this.refAlt = arg2;
      this.count = i;
      this.countAlt = j;
      this.value = d;
      this.countNext = k;
      this.countMain = l;
      this.valueAlt = e;
      this.countArray = is;
      this.countSub = m;
      this.valueNext = f;
   }

   public final LongOpenHashSet getLongOpenHashSet() {
      LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
      LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
      boolean flag = false;
      LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
      boolean flag2 = false;
      new BounceArcProbe.BounceLine(
            this.ref,
            this.refAlt,
            this.count,
            this.countAlt,
            this.value,
            this.countNext,
            this.countMain,
            this.valueAlt,
            this.countArray != null ? this.countArray.length : this.countSub,
            this.valueNext,
            longOpenHashSet3,
            this.countArray
         )
         .get();
      return longOpenHashSet;
   }

   @Override
   public final LongOpenHashSet invoke() {
      return this.getLongOpenHashSet();
   }
}
