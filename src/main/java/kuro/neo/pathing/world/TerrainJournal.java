package kuro.neo.pathing.world;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.LongIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.core.CellBox;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TerrainJournal {
   @NotNull
   public static final TerrainJournal.Companion tR = new TerrainJournal.Companion();
   public final int tS;
   @NotNull
   public final int[] tT;
   public volatile long sY;
   @Deprecated
   public static final int tU = 65536;
   @Deprecated
   public static final int tV = 6;

   public TerrainJournal(int i) {
      this.tS = i;
      this.tT = new int[this.tS * 6];
   }

   public TerrainJournal(int i, int j, DefaultConstructorMarker defaultConstructorMarker) {
      this(((j & 1) != 0 ? 65536 : i));
   }

   public final long getLong() {
      return this.sY;
   }

   public final void apply(@NotNull CellBox arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.apply(
         arg.getIntRange().getFirst(),
         arg.getIntRangeAlt().getFirst(),
         arg.getIntRangeNext().getFirst(),
         arg.getIntRange().getLast(),
         arg.getIntRangeAlt().getLast(),
         arg.getIntRangeNext().getLast()
      );
   }

   public final synchronized void apply(int i, int j, int k, int l, int m, int n) {
      int num = (int)(this.sY % this.tS) * 6;
      this.tT[num] = i;
      this.tT[num + 1] = j;
      this.tT[num + 2] = k;
      this.tT[num + 3] = l;
      this.tT[num + 4] = m;
      this.tT[num + 5] = n;
      long longVal = this.sY++;
   }

   @Nullable
   public final synchronized List<CellBox> computeList(long l, long m) {
      if (this.sY - l > this.tS) {
         return null;
      }

      Iterable items = (Iterable)RangesKt.until(l, m);
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;
      Iterator iter = items2.iterator();

      while (iter.hasNext()) {
         long longVal = ((LongIterator)iter).nextLong();
         long longVal2 = longVal;
         ArrayList list2 = list;
         boolean flag3 = false;
         int num = (int)(longVal2 % this.tS) * 6;
         list2.add(
            new CellBox(
               new IntRange(this.tT[num], this.tT[num + 3]),
               new IntRange(this.tT[num + 1], this.tT[num + 4]),
               new IntRange(this.tT[num + 2], this.tT[num + 5])
            )
         );
      }

      return list;
   }

   public TerrainJournal() {
      this(0, 1, null);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
