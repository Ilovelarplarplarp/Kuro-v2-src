package kuro.neo.pathing.graph;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongList;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class EdgeList {
   @NotNull
   public static final EdgeList.Companion REF = new EdgeList.Companion();
   @NotNull
   public final LongArrayList longArrayList;
   @NotNull
   public final DoubleArrayList doubleArrayList;
   @NotNull
   public static final EdgeList REFAlt = new EdgeList(0);

   public EdgeList(int i) {
      this.longArrayList = new LongArrayList(i);
      this.doubleArrayList = new DoubleArrayList(i);
   }

   public EdgeList(int i, int j, DefaultConstructorMarker defaultConstructorMarker) {
      this(((j & 1) != 0 ? 16 : i));
   }

   public final int getInt() {
      return this.longArrayList.size();
   }

   public final boolean check() {
      return this.longArrayList.isEmpty();
   }

   public final void update() {
      this.longArrayList.clear();
      this.doubleArrayList.clear();
   }

   public final long computeLong(int i) {
      return this.longArrayList.getLong(i);
   }

   public final double computeDouble(int i) {
      return this.doubleArrayList.getDouble(i);
   }

   public final int computeInt(long l) {
      long[] longValArr = this.longArrayList.elements();
      int num = 0;

      for (int num2 = ((Collection)this.longArrayList).size(); num < num2; num++) {
         if (longValArr[num] == l) {
            return num;
         }
      }

      return -1;
   }

   public final boolean matchesAlt(long l) {
      return this.computeInt(l) >= 0;
   }

   public final double computeDouble(long l) {
      int num = this.computeInt(l);
      return num < 0 ? Double.POSITIVE_INFINITY : this.doubleArrayList.getDouble(num);
   }

   public final void applyAlt(long l, double d) {
      this.apply(l, d, false);
   }

   public final void applyNext(long l, double d) {
      this.apply(l, d, true);
   }

   public final void apply(long l, double d) {
      REF.apply(d);
      this.longArrayList.add(l);
      this.doubleArrayList.add(d);
   }

   public final void apply(long l, double d, boolean bl) {
      REF.apply(d);
      int num = this.computeInt(l);
      if (num < 0) {
         this.longArrayList.add(l);
         this.doubleArrayList.add(d);
      } else if (!bl || d < this.doubleArrayList.getDouble(num)) {
         this.doubleArrayList.set(num, d);
      }
   }

   public final boolean matches(long l) {
      int num = this.computeInt(l);
      if (num < 0) {
         return false;
      }

      this.longArrayList.removeLong(num);
      this.doubleArrayList.removeDouble(num);
      return true;
   }

   @NotNull
   public final EdgeList get() {
      int num = 0;
      int num2 = 0;

      for (int num3 = ((Collection)this.longArrayList).size(); num2 < num3; num2++) {
         double dVal = this.doubleArrayList.getDouble(num2);
         if (Math.abs(dVal) <= Double.MAX_VALUE) {
            if (num != num2) {
               this.longArrayList.set(num, this.longArrayList.getLong(num2));
               this.doubleArrayList.set(num, dVal);
            }

            num++;
         }
      }

      this.longArrayList.size(num);
      this.doubleArrayList.size(num);
      return this;
   }

   @NotNull
   public final EdgeList getNext() {
      EdgeList edgeList = new EdgeList(Math.max(this.getInt(), 1));
      edgeList.longArrayList.addAll((LongList)this.longArrayList);
      edgeList.doubleArrayList.addAll((DoubleList)this.doubleArrayList);
      return edgeList;
   }

   public EdgeList() {
      this(0, 1, null);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final EdgeList get() {
         return EdgeList.REFAlt;
      }

      public final void apply(double d) {
         if (Double.isNaN(d) || !(d >= 0.0)) {
            boolean flag = false;
            String str = "D* Lite edge costs must be non-negative or +infinity: " + d;
            throw new IllegalArgumentException(str.toString());
         }
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
