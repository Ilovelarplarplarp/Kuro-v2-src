package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import kotlin.jvm.functions.Function0;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.launch.ArcSample;

public final class BounceChains$Part implements Function0<LongOpenHashSet> {
   public final BounceChains ref;
   public final Stance refAlt;
   public final Stance refNext;
   public final double value;
   public final double valueAlt;
   public final double valueNext;
   public final double valueMain;
   public final boolean flag;
   public final boolean flagAlt;
   public final double valueSub;
   public final ArcSample refMain;
   public final double valueExtra;
   public final int count;

   public BounceChains$Part(
      BounceChains arg, Stance arg2, Stance arg3, double d, double e, double f, double g, boolean bl, boolean bl2, double h, ArcSample arg4, double i, int j
   ) {
      this.ref = arg;
      this.refAlt = arg2;
      this.refNext = arg3;
      this.value = d;
      this.valueAlt = e;
      this.valueNext = f;
      this.valueMain = g;
      this.flag = bl;
      this.flagAlt = bl2;
      this.valueSub = h;
      this.refMain = arg4;
      this.valueExtra = i;
      this.count = j;
   }

   @Override
   public final LongOpenHashSet invoke() {
      return this.getLongOpenHashSet();
   }

   public final LongOpenHashSet getLongOpenHashSet() {
      LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
      LongOpenHashSet longOpenHashSet2 = longOpenHashSet;
      boolean flag2 = false;
      LongOpenHashSet longOpenHashSet3 = longOpenHashSet2;
      boolean flag3 = false;
      this.ref.compute(
         this.refAlt,
         this.refNext,
         this.value,
         this.valueAlt,
         this.valueNext,
         this.valueMain,
         this.flag,
         this.flagAlt,
         this.valueSub,
         this.refMain,
         this.valueExtra,
         this.count,
         longOpenHashSet3
      );
      return longOpenHashSet;
   }
}
