package kuro.neo.pathing.launch;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.core.CoreComponent6;
import org.jetbrains.annotations.NotNull;

public final class ArcSample {
   @NotNull
   public final double[] valueArray;
   @NotNull
   public final double[] valueArrayAlt;
   public final double value;
   @NotNull
   public final int[] countArray;

   public ArcSample(@NotNull double[] ds, @NotNull double[] es, double d, @NotNull int[] is) {
      super();
      Intrinsics.checkNotNullParameter(ds, "");
      Intrinsics.checkNotNullParameter(es, "");
      Intrinsics.checkNotNullParameter(is, "");
      this.valueArray = ds;
      this.valueArrayAlt = es;
      this.value = d;
      this.countArray = is;
   }

   public ArcSample(double[] ds, double[] es, double d, int[] is, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(ds, es, d, ((i & 8) != 0 ? CoreComponent6.get() : is));
   }

   @NotNull
   public final double[] get() {
      return this.valueArray;
   }

   @NotNull
   public final double[] getNext() {
      return this.valueArrayAlt;
   }

   public final double getDoubleNext() {
      return this.value;
   }

   @NotNull
   public final int[] getAlt() {
      return this.countArray;
   }

   public final int getInt() {
      return this.valueArray.length - 1;
   }

   public final double getDoubleAlt() {
      return this.valueArrayAlt[this.valueArrayAlt.length - 1];
   }

   public final double getDouble() {
      return ArraysKt.maxOrThrow(this.valueArray);
   }
}
