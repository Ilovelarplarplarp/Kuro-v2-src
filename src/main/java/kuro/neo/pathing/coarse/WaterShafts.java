package kuro.neo.pathing.coarse;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongBidirectionalIterator;
import it.unimi.dsi.fastutil.longs.LongSortedSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.MotionTemplateId;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import kuro.neo.pathing.world.TerrainWatch;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public final class WaterShafts {
   @NotNull
   public static final WaterShafts.Companion REF = new WaterShafts.Companion();
   @NotNull
   public final CoarseVoxelView ref;
   @NotNull
   public final StanceMemo refAlt;
   public final double value;
   @NotNull
   public final Long2ObjectLinkedOpenHashMap<boolean[]> long2ObjectLinkedOpenHashMap;
   @NotNull
   public final TerrainWatch refNext;
   public static final int COUNT = MotionTemplateId.computeIntAlt(2147483646);
   public static final int COUNTAlt = 21;
   public static final int COUNTNext = 8192;
   public static final int COUNTMain = 4;
   @NotNull
   public static final int[] COUNTARRAY;
   @NotNull
   public static final int[] COUNTARRAYAlt;

   public WaterShafts(@NotNull CoarseVoxelView arg, @NotNull StanceMemo arg2, double d) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      this.ref = arg;
      this.refAlt = arg2;
      this.value = d;
      this.long2ObjectLinkedOpenHashMap = new Long2ObjectLinkedOpenHashMap();
      this.refNext = new TerrainWatch(this.ref);
   }

   public final void apply(@NotNull Stance arg, @NotNull ShaftVisitor arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (this.ref.compute(arg.getIntExtra(), arg.getIntSub(), arg.getInt()) == Medium.tB) {
         Integer numObj = this.computeInteger(arg.getIntExtra(), arg.getIntSub(), arg.getInt());
         if (numObj != null) {
            int num = numObj;
            if (num - arg.getIntSub() <= 21) {
               boolean[] flagArr = this.compute(arg.getIntExtra(), arg.getInt(), num);
               numObj = this.computeIntegerAlt(arg, num, flagArr);
               if (numObj != null) {
                  int num2 = numObj.intValue();
                  boolean flag = false;
                  arg2.visit(num2 - arg.getIntSub(), this.computeDouble(num2 - arg.getIntSub()));
               }

               numObj = this.computeInteger(arg, num, flagArr);
               if (numObj != null) {
                  int num3 = numObj.intValue();
                  boolean flag2 = false;
                  arg2.visit(num3 - arg.getIntSub(), this.computeDouble(num3 - arg.getIntSub()));
               }
            }
         }
      }
   }

   @NotNull
   public final List<CoarseEdge> computeList(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ObjectRef objectRef2 = new ObjectRef();
      this.apply(arg, (dy, cost) -> apply(objectRef2, this, arg, dy, cost));
      return (ArrayList)objectRef2.element != null ? (ArrayList)objectRef2.element : CollectionsKt.emptyList();
   }

   @NotNull
   public final List<CoarseEdge> computeListAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Integer numObj = this.computeInteger(arg.getIntExtra(), arg.getIntSub(), arg.getInt());
      if (numObj == null) {
         return CollectionsKt.emptyList();
      }

      int num = numObj;
      if (num - arg.getIntSub() > 21) {
         return CollectionsKt.emptyList();
      }

      boolean[] flagArr = this.compute(arg.getIntExtra(), arg.getInt(), num);
      ArrayList list = null;
      int num2 = arg.getIntSub() + 1;

      while (num2 < num && flagArr[num - num2] && !this.refAlt.matchesAlt(new Stance(arg.getIntExtra(), num2, arg.getInt()))) {
         num2++;
      }

      if (this.refAlt.matches(new Stance(arg.getIntExtra(), num2, arg.getInt()))) {
         list = this.computeArrayList(list, arg, num2 - arg.getIntSub(), this.computeDouble(num2 - arg.getIntSub()));
      }

      num2 = arg.getIntSub() - 1;

      while (num - num2 < flagArr.length && flagArr[num - num2] && !this.refAlt.matchesAlt(new Stance(arg.getIntExtra(), num2, arg.getInt()))) {
         num2--;
      }

      if (num - num2 < flagArr.length && this.refAlt.matches(new Stance(arg.getIntExtra(), num2, arg.getInt()))) {
         list = this.computeArrayList(list, arg, num2 - arg.getIntSub(), this.computeDouble(num2 - arg.getIntSub()));
      }

      return list != null ? list : CollectionsKt.emptyList();
   }

   public final ArrayList<CoarseEdge> computeArrayList(ArrayList<CoarseEdge> arrayList, Stance arg, int i, double d) {
      Stance stance = arg.computeAlt(0, i, 0);
      Iterable items = (Iterable)(new IntRange(Math.min(arg.getIntSub(), stance.getIntSub()), Math.max(arg.getIntSub(), stance.getIntSub())));
      HashSet set = new HashSet();
      boolean flag = false;
      Iterator iter = items.iterator();

      while (iter.hasNext()) {
         int num = ((IntIterator)iter).nextInt();
         int num2 = num;
         HashSet set2 = set;
         boolean flag2 = false;
         set2.add(new VoxelPos(arg.getIntExtra(), num2, arg.getInt()));
      }

      HashSet set3 = set;
      ArrayList list = arrayList;
      if (arrayList == null) {
         list = new ArrayList(2);
      }

      ArrayList<CoarseEdge> var8List = list;
      var8List.add(new CoarseEdge(COUNT, arg, stance, MovementId.REF.getTextAlt(), d, set3, null, null, false, null, null, 1984, null));
      return var8List;
   }

   public final void update() {
      this.long2ObjectLinkedOpenHashMap.clear();
   }

   public final double computeDouble(int i) {
      return Math.abs(i) * this.value;
   }

   public final Integer computeIntegerAlt(Stance arg, int i, boolean[] bls) {
      int num = 0;
      num = arg.getIntSub() - 1;

      while (i - num < bls.length && bls[i - num] && !this.refAlt.matchesAlt(new Stance(arg.getIntExtra(), num, arg.getInt()))) {
         int num2 = num;
         num = num2 + -1;
      }

      if (num != arg.getIntSub() - 1 && i - num < bls.length) {
         Integer numObj = num;
         int num3 = numObj.intValue();
         boolean flag = false;
         return this.refAlt.matches(new Stance(arg.getIntExtra(), num, arg.getInt())) ? numObj : null;
      } else {
         return null;
      }
   }

   public final Integer computeInteger(Stance arg, int i, boolean[] bls) {
      if (arg.getIntSub() >= i) {
         return null;
      }

      int num = 0;
      num = arg.getIntSub() + 1;

      while (num < i && bls[i - num] && !this.refAlt.matchesAlt(new Stance(arg.getIntExtra(), num, arg.getInt()))) {
         int num2 = num;
         num = num2 + 1;
      }

      if (num == arg.getIntSub() + 1) {
         return null;
      }

      Integer numObj = num;
      int num3 = numObj.intValue();
      boolean flag = false;
      return this.refAlt.matches(new Stance(arg.getIntExtra(), num, arg.getInt())) ? numObj : null;
   }

   public final Integer computeInteger(int i, int j, int k) {
      int num = j;

      while (this.ref.compute(i, num + 1, k) == Medium.tB) {
         num++;
      }

      return this.ref.computeNext(i, num + 1, k).checkNext() ? num : null;
   }

   public final void apply(CellBox arg) {
      LongBidirectionalIterator longBidirectionalIterator = ((LongSortedSet)this.long2ObjectLinkedOpenHashMap.keySet()).iterator();
      Intrinsics.checkNotNullExpressionValue(longBidirectionalIterator, "");
      LongBidirectionalIterator longBidirectionalIterator2 = longBidirectionalIterator;

      while (longBidirectionalIterator2.hasNext()) {
         long longVal = longBidirectionalIterator2.nextLong();
         int num = BlockPos.unpackLongX(longVal);
         int num2 = BlockPos.unpackLongZ(longVal);
         int num3 = arg.getIntRange().getFirst() - 1;
         if (num <= arg.getIntRange().getLast() + 1 ? num3 <= num : false) {
            num3 = arg.getIntRangeNext().getFirst() - 1;
            if (num2 <= arg.getIntRangeNext().getLast() + 1 ? num3 <= num2 : false) {
               longBidirectionalIterator2.remove();
            }
         }
      }
   }

   public final boolean[] compute(int i, int j, int k) {
      TerrainWatch terrainWatch = this.refNext;
      boolean flag = false;
      List list = terrainWatch.getList();
      if (list == null) {
         boolean flag2 = false;
         this.update();
      } else {
         for (CellBox cellBox : (Iterable<CellBox>)list) {
            CellBox cellBox2 = cellBox;
            boolean flag3 = false;
            this.apply(cellBox2);
         }
      }

      long longVal = BlockPos.asLong(i, k, j);
      boolean[] flagArr = (boolean[])this.long2ObjectLinkedOpenHashMap.getAndMoveToLast(longVal);
      if (flagArr != null) {
         boolean[] flagArr2 = flagArr;
         boolean flag4 = false;
         return flagArr2;
      }

      flagArr = new boolean[4];
      int[] numArr = new int[4];

      for (int num = 0; num < 4; num++) {
         int num2 = k + 1;

         while (this.ref.compute(i + COUNTARRAY[num], num2, j + COUNTARRAYAlt[num]) == Medium.tB) {
            num2++;
         }

         flagArr[num] = this.ref.computeNext(i + COUNTARRAY[num], num2, j + COUNTARRAYAlt[num]).checkNext();
         numArr[num] = num2;
      }

      int num3 = k;

      while (k - num3 < 21 && this.ref.compute(i, num3 - 1, j) == Medium.tB) {
         num3--;
      }

      boolean[] flagArr3 = new boolean[k - num3 + 1];
      boolean flag5 = DiveMovement.REF.matches(this.ref, i, num3, j);
      int num4 = k;
      int num5 = num3;
      if (num5 <= num4) {
         while (true) {
            if (num4 < k) {
               int num6;
               boolean flag6;
               boolean[] flagArr4 = null;
               label145: {
                  flagArr4 = flagArr3;
                  num6 = k - num4;
                  if (!flag5 || num4 != num3) {
                     Iterable items = (Iterable)RangesKt.until(0, 4);
                     int num7 = num6;
                     boolean[] flagArr5 = flagArr3;
                     boolean flag7 = false;
                     boolean flag8;
                     if (items instanceof Collection && ((Collection)items).isEmpty()) {
                        flag8 = true;
                     } else {
                        Iterator iter = items.iterator();

                        while (true) {
                           if (!iter.hasNext()) {
                              flag8 = true;
                              break;
                           }

                           int num8 = ((IntIterator)iter).nextInt();
                           int num9 = num8;
                           boolean flag9 = false;
                           CoarseVoxel coarseVoxel = this.ref.computeNext(i + COUNTARRAY[num9], num4, j + COUNTARRAYAlt[num9]);
                           if (coarseVoxel.get() == Medium.tB ? !flagArr[num9] || numArr[num9] == num4 + 1 : DiveMovement.REF.matches(coarseVoxel)) {
                              flag8 = false;
                              break;
                           }
                        }
                     }

                     boolean flag10 = flag8;
                     flagArr4 = flagArr5;
                     num6 = num7;
                     if (flag10) {
                        flag6 = true;
                        break label145;
                     }
                  }

                  flag6 = false;
               }

               flagArr4[num6] = flag6;
            }

            for (int num10 = 0; num10 < 4; num10++) {
               CoarseVoxel coarseVoxel2 = this.ref.computeNext(i + COUNTARRAY[num10], num4, j + COUNTARRAYAlt[num10]);
               if (coarseVoxel2.get() != Medium.tB) {
                  flagArr[num10] = coarseVoxel2.checkNext();
                  numArr[num10] = num4;
               }
            }

            if (num4 == num5) {
               break;
            }

            num4--;
         }
      }

      this.long2ObjectLinkedOpenHashMap.putAndMoveToLast(longVal, flagArr3);
      if (this.long2ObjectLinkedOpenHashMap.size() > 8192) {
         this.long2ObjectLinkedOpenHashMap.removeFirst();
      }

      return flagArr3;
   }

   public static final void apply(ObjectRef objectRef, WaterShafts arg, Stance arg2, int i, double d) {
      objectRef.element = arg.computeArrayList((ArrayList<CoarseEdge>)objectRef.element, arg2, i, d);
   }

   static {
      int[] numArr = new int[]{1, -1, 0, 0};
      COUNTARRAY = numArr;
      numArr = new int[]{0, 0, 1, -1};
      COUNTARRAYAlt = numArr;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final CellBox compute(@NotNull CellBox arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.compute(-1, 1, -22, 22, -1, 1);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
