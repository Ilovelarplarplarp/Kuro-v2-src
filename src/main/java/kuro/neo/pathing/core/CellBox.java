package kuro.neo.pathing.core;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CellBox {
   @NotNull
   public static final CellBox.Companion REF = new CellBox.Companion();
   @NotNull
   public final IntRange intRange;
   @NotNull
   public final IntRange intRangeAlt;
   @NotNull
   public final IntRange intRangeNext;
   @NotNull
   public static final IntRange intRangeMain = new IntRange(-1073741824, 1073741823);

   public CellBox(@NotNull IntRange intRange, @NotNull IntRange intRange2, @NotNull IntRange intRange3) {
      super();
      Intrinsics.checkNotNullParameter(intRange, "");
      Intrinsics.checkNotNullParameter(intRange2, "");
      Intrinsics.checkNotNullParameter(intRange3, "");
      this.intRange = intRange;
      this.intRangeAlt = intRange2;
      this.intRangeNext = intRange3;
   }

   @NotNull
   public final IntRange getIntRange() {
      return this.intRange;
   }

   @NotNull
   public final IntRange getIntRangeAlt() {
      return this.intRangeAlt;
   }

   @NotNull
   public final IntRange getIntRangeNext() {
      return this.intRangeNext;
   }

   public final boolean matches(int i, int j, int k) {
      IntRange intRange4 = this.intRange;
      int num = intRange4.getFirst();
      if (i <= intRange4.getLast() ? num <= i : false) {
         intRange4 = this.intRangeAlt;
         num = intRange4.getFirst();
         if (j <= intRange4.getLast() ? num <= j : false) {
            intRange4 = this.intRangeNext;
            num = intRange4.getFirst();
            if (k <= intRange4.getLast() ? num <= k : false) {
               return true;
            }
         }
      }

      return false;
   }

   public final boolean matches(int i, int j, int k, int l, int m, int n) {
      return this.intRange.getFirst() <= l
         && i <= this.intRange.getLast()
         && this.intRangeAlt.getFirst() <= m
         && j <= this.intRangeAlt.getLast()
         && this.intRangeNext.getFirst() <= n
         && k <= this.intRangeNext.getLast();
   }

   @NotNull
   public final CellBox compute(int i, int j, int k, int l, int m, int n) {
      return new CellBox(
         new IntRange(this.intRange.getFirst() + i, this.intRange.getLast() + j),
         new IntRange(this.intRangeAlt.getFirst() + k, this.intRangeAlt.getLast() + l),
         new IntRange(this.intRangeNext.getFirst() + m, this.intRangeNext.getLast() + n)
      );
   }

   @NotNull
   public final IntRange getIntRangeExtra() {
      return this.intRange;
   }

   @NotNull
   public final IntRange getIntRangeCore() {
      return this.intRangeAlt;
   }

   @NotNull
   public final IntRange getIntRangeSub() {
      return this.intRangeNext;
   }

   @NotNull
   public final CellBox compute(@NotNull IntRange intRange, @NotNull IntRange intRange2, @NotNull IntRange intRange3) {
      Intrinsics.checkNotNullParameter(intRange, "");
      Intrinsics.checkNotNullParameter(intRange2, "");
      Intrinsics.checkNotNullParameter(intRange3, "");
      return new CellBox(intRange, intRange2, intRange3);
   }

   public static CellBox compute(CellBox arg, IntRange intRange, IntRange intRange2, IntRange intRange3, int i, Object object) {
      if ((i & 1) != 0) {
         intRange = arg.intRange;
      }

      if ((i & 2) != 0) {
         intRange2 = arg.intRangeAlt;
      }

      if ((i & 4) != 0) {
         intRange3 = arg.intRangeNext;
      }

      return arg.compute(intRange, intRange2, intRange3);
   }

   @NotNull
   @Override
   public String toString() {
      return "CellBox(xs=" + this.intRange + ", ys=" + this.intRangeAlt + ", zs=" + this.intRangeNext + ")";
   }

   @Override
   public int hashCode() {
      int num = this.intRange.hashCode();
      num = num * 31 + this.intRangeAlt.hashCode();
      return num * 31 + this.intRangeNext.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof CellBox cellBox)) {
         return false;
      } else if (!Intrinsics.areEqual(this.intRange, cellBox.intRange)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.intRangeAlt, cellBox.intRangeAlt) ? false : Intrinsics.areEqual(this.intRangeNext, cellBox.intRangeNext);
      }
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final CellBox compute(@NotNull PathingChunk arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new CellBox(
            new IntRange(arg.getIntNext() << 4, (arg.getIntNext() << 4) + 15), CellBox.intRangeMain, new IntRange(arg.getInt() << 4, (arg.getInt() << 4) + 15)
         );
      }

      @NotNull
      public final CellBox computeAlt(@NotNull Collection<CellBox> collection) {
         Intrinsics.checkNotNullParameter(collection, "");
         Iterator iter = collection.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         CellBox cellBox = (CellBox)iter.next();
         int num = 0;
         int num2 = cellBox.getIntRange().getFirst();

         while (iter.hasNext()) {
            CellBox cellBox2 = (CellBox)iter.next();
            boolean flag = false;
            num = cellBox2.getIntRange().getFirst();
            if (num2 > num) {
               num2 = num;
            }
         }

         Iterable items = collection;
         int num3 = num2;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (CellBox)iter.next();
         int num4 = 0;
         int num5 = cellBox.getIntRange().getLast();

         while (iter.hasNext()) {
            CellBox cellBox3 = (CellBox)iter.next();
            boolean flag2 = false;
            num4 = cellBox3.getIntRange().getLast();
            if (num5 < num4) {
               num5 = num4;
            }
         }

         int num6 = num5;
         int num7 = num6;
         int num8 = num3;
         IntRange intRange4 = new IntRange(num8, num7);
         items = collection;
         IntRange intRange5 = intRange4;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (CellBox)iter.next();
         int num9 = 0;
         int num10 = cellBox.getIntRangeAlt().getFirst();

         while (iter.hasNext()) {
            CellBox cellBox4 = (CellBox)iter.next();
            boolean flag3 = false;
            num9 = cellBox4.getIntRangeAlt().getFirst();
            if (num10 > num9) {
               num10 = num9;
            }
         }

         num6 = num10;
         items = collection;
         num6 = num6;
         intRange5 = intRange5;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (CellBox)iter.next();
         int num11 = 0;
         int num12 = cellBox.getIntRangeAlt().getLast();

         while (iter.hasNext()) {
            CellBox cellBox5 = (CellBox)iter.next();
            boolean flag4 = false;
            num11 = cellBox5.getIntRangeAlt().getLast();
            if (num12 < num11) {
               num12 = num11;
            }
         }

         int num13 = num12;
         int num14 = num13;
         int num15 = num6;
         IntRange intRange6 = new IntRange(num15, num14);
         items = collection;
         IntRange intRange7 = intRange6;
         intRange5 = intRange5;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (CellBox)iter.next();
         int num16 = 0;
         int num17 = cellBox.getIntRangeNext().getFirst();

         while (iter.hasNext()) {
            CellBox cellBox6 = (CellBox)iter.next();
            boolean flag5 = false;
            num16 = cellBox6.getIntRangeNext().getFirst();
            if (num17 > num16) {
               num17 = num16;
            }
         }

         num13 = num17;
         items = collection;
         num13 = num13;
         intRange7 = intRange7;
         intRange5 = intRange5;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (CellBox)iter.next();
         int num18 = 0;
         int num19 = cellBox.getIntRangeNext().getLast();

         while (iter.hasNext()) {
            CellBox cellBox7 = (CellBox)iter.next();
            boolean flag6 = false;
            num18 = cellBox7.getIntRangeNext().getLast();
            if (num19 < num18) {
               num19 = num18;
            }
         }

         int num20 = num19;
         int num21 = num20;
         int num22 = num13;
         IntRange intRange8 = new IntRange(num22, num21);
         IntRange intRange9 = intRange7;
         IntRange intRange10 = intRange5;
         return new CellBox(intRange10, intRange9, intRange8);
      }

      @NotNull
      public final CellBox compute(@NotNull Collection<VoxelPos> collection) {
         Intrinsics.checkNotNullParameter(collection, "");
         Iterator iter = collection.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         VoxelPos cellBox = (VoxelPos)iter.next();
         int num = 0;
         int num2 = cellBox.getIntExtra();

         while (iter.hasNext()) {
            VoxelPos cellBox2 = (VoxelPos)iter.next();
            boolean flag = false;
            num = cellBox2.getIntExtra();
            if (num2 > num) {
               num2 = num;
            }
         }

         Iterable items = collection;
         int num3 = num2;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (VoxelPos)iter.next();
         int num4 = 0;
         int num5 = cellBox.getIntExtra();

         while (iter.hasNext()) {
            VoxelPos cellBox3 = (VoxelPos)iter.next();
            boolean flag2 = false;
            num4 = cellBox3.getIntExtra();
            if (num5 < num4) {
               num5 = num4;
            }
         }

         int num6 = num5;
         int num7 = num6;
         int num8 = num3;
         IntRange intRange4 = new IntRange(num8, num7);
         items = collection;
         IntRange intRange5 = intRange4;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (VoxelPos)iter.next();
         int num9 = 0;
         int num10 = cellBox.getIntAlt();

         while (iter.hasNext()) {
            VoxelPos cellBox4 = (VoxelPos)iter.next();
            boolean flag3 = false;
            num9 = cellBox4.getIntAlt();
            if (num10 > num9) {
               num10 = num9;
            }
         }

         num6 = num10;
         items = collection;
         num6 = num6;
         intRange5 = intRange5;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (VoxelPos)iter.next();
         int num11 = 0;
         int num12 = cellBox.getIntAlt();

         while (iter.hasNext()) {
            VoxelPos cellBox5 = (VoxelPos)iter.next();
            boolean flag4 = false;
            num11 = cellBox5.getIntAlt();
            if (num12 < num11) {
               num12 = num11;
            }
         }

         int num13 = num12;
         int num14 = num13;
         int num15 = num6;
         IntRange intRange6 = new IntRange(num15, num14);
         items = collection;
         IntRange intRange7 = intRange6;
         intRange5 = intRange5;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (VoxelPos)iter.next();
         int num16 = 0;
         int num17 = cellBox.getInt();

         while (iter.hasNext()) {
            VoxelPos cellBox6 = (VoxelPos)iter.next();
            boolean flag5 = false;
            num16 = cellBox6.getInt();
            if (num17 > num16) {
               num17 = num16;
            }
         }

         num13 = num17;
         items = collection;
         num13 = num13;
         intRange7 = intRange7;
         intRange5 = intRange5;
         iter = items.iterator();
         if (!iter.hasNext()) {
            throw new NoSuchElementException();
         }

         cellBox = (VoxelPos)iter.next();
         int num18 = 0;
         int num19 = cellBox.getInt();

         while (iter.hasNext()) {
            VoxelPos cellBox7 = (VoxelPos)iter.next();
            boolean flag6 = false;
            num18 = cellBox7.getInt();
            if (num19 < num18) {
               num19 = num18;
            }
         }

         int num20 = num19;
         int num21 = num20;
         int num22 = num13;
         IntRange intRange8 = new IntRange(num22, num21);
         IntRange intRange9 = intRange7;
         IntRange intRange10 = intRange5;
         return new CellBox(intRange10, intRange9, intRange8);
      }

      @NotNull
      public final CellBox compute(@NotNull PathingChunk arg, int i, int j) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new CellBox(
            new IntRange(arg.getIntNext() << 4, (arg.getIntNext() << 4) + 15),
            new IntRange(i << 4, (j << 4) + 15),
            new IntRange(arg.getInt() << 4, (arg.getInt() << 4) + 15)
         );
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
