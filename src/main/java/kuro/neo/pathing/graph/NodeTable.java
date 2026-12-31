package kuro.neo.pathing.graph;

import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class NodeTable {
   @NotNull
   public static final NodeTable.Companion REF = new NodeTable.Companion();
   @NotNull
   public Long2IntOpenHashMap long2IntOpenHashMap;
   @NotNull
   public long[] longValArray;
   @NotNull
   public double[] valueArray;
   @NotNull
   public double[] valueArrayAlt;
   @NotNull
   public int[] countArray;
   public int count;
   public static final int COUNT = 1024;
   public static final double VALUE = Double.POSITIVE_INFINITY;
   public static final int COUNTAlt = -1;

   public NodeTable() {
      Long2IntOpenHashMap long2IntOpenHashMap2 = new Long2IntOpenHashMap();
      Long2IntOpenHashMap long2IntOpenHashMap3 = long2IntOpenHashMap2;
      NodeTable nodeTable = this;
      boolean flag = false;
      long2IntOpenHashMap3.defaultReturnValue(-1);
      nodeTable.long2IntOpenHashMap = long2IntOpenHashMap2;
      this.longValArray = new long[1024];
      this.valueArray = new double[1024];
      this.valueArrayAlt = new double[1024];
      this.countArray = new int[1024];
   }

   public final int getInt() {
      return this.count;
   }

   public final int computeInt(long l) {
      return this.long2IntOpenHashMap.get(l);
   }

   public final int computeIntAlt(long l) {
      int num = this.long2IntOpenHashMap.get(l);
      if (num >= 0) {
         return num;
      }

      if (this.count == this.longValArray.length) {
         this.update();
      }

      this.longValArray[this.count] = l;
      this.valueArray[this.count] = Double.POSITIVE_INFINITY;
      this.valueArrayAlt[this.count] = Double.POSITIVE_INFINITY;
      this.countArray[this.count] = -1;
      this.long2IntOpenHashMap.put(l, this.count);
      return this.count++;
   }

   public final long computeLong(int i) {
      return this.longValArray[i];
   }

   public final double computeDoubleAlt(int i) {
      return this.valueArray[i];
   }

   public final double computeDouble(int i) {
      return this.valueArrayAlt[i];
   }

   public final void applyAlt(int i, double d) {
      this.valueArray[i] = d;
   }

   public final void apply(int i, double d) {
      this.valueArrayAlt[i] = d;
   }

   public final int computeInt(int i) {
      return this.countArray[i];
   }

   public final void apply(int i, int j) {
      this.countArray[i] = j;
   }

   public final void update() {
      int num = this.longValArray.length * 2;
      long[] longValArr = Arrays.copyOf(this.longValArray, num);
      Intrinsics.checkNotNullExpressionValue(longValArr, "");
      this.longValArray = longValArr;
      double[] dValArr = Arrays.copyOf(this.valueArray, num);
      Intrinsics.checkNotNullExpressionValue(dValArr, "");
      this.valueArray = dValArr;
      double[] dValArr2 = Arrays.copyOf(this.valueArrayAlt, num);
      Intrinsics.checkNotNullExpressionValue(dValArr2, "");
      this.valueArrayAlt = dValArr2;
      int[] numArr = Arrays.copyOf(this.countArray, num);
      Intrinsics.checkNotNullExpressionValue(numArr, "");
      this.countArray = numArr;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
