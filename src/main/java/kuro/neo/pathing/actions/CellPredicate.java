package kuro.neo.pathing.actions;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.Medium;
import org.jetbrains.annotations.NotNull;

public interface CellPredicate {
   @NotNull
   CellPredicate.Companion REF = CellPredicate.Companion.REF;

   boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k);

   @NotNull
   default List<VoxelPos> getList() {
      return CollectionsKt.emptyList();
   }

   @NotNull
   default List<VoxelPos> getListAlt() {
      return CollectionsKt.emptyList();
   }

   final class Companion {
      public static final kuro.neo.pathing.actions.CellPredicate.Companion REF = new kuro.neo.pathing.actions.CellPredicate.Companion();

      @NotNull
      public static final CellPredicate REFAlt = REF.compute(CellPredicate.Companion::matchesEx);
      @NotNull
      public static final CellPredicate.Companion.Part[] REFARRAY;
      @NotNull
      public static final CellPredicate[] REFARRAYAlt;
      @NotNull
      public static final CellPredicate.Companion.Part5[] REFARRAYNext;
      @NotNull
      public static final CellPredicate.Companion.Part6[][] REFARRAYARRAY;
      @NotNull
      public static final CellPredicate.Companion.Part6[][] REFARRAYARRAYAlt;
      @NotNull
      public static final CellPredicate REFNext;
      @NotNull
      public static final CellPredicate REFMain;
      @NotNull
      public static final CellPredicate.Companion.Part9[] REFARRAYMain;
      @NotNull
      public static final CellPredicate REFSub;
      @NotNull
      public static final CellPredicate REFExtra;
      @NotNull
      public static final CellPredicate REFCore;
      @NotNull
      public static final CellPredicate REFAux;
      @NotNull
      public static final CellPredicate REF_8;
      @NotNull
      public static final CellPredicate REF_9;
      @NotNull
      public static final CellPredicate REF_10;
      @NotNull
      public static final CellPredicate REF_11;
      @NotNull
      public static final CellPredicate REF_12;
      @NotNull
      public static final CellPredicate REF_13;
      @NotNull
      public static final CellPredicate REF_14;
      @NotNull
      public static final CellPredicate REF_15;

      @NotNull
      public final CellPredicate getCore() {
         return REFAlt;
      }

      public final CellPredicate.Companion.Part6 compute(int i, int j, boolean bl) {
         return new CellPredicate.Companion.Part6(bl, j, i);
      }

      @NotNull
      public final CellPredicate getMain() {
         return REFNext;
      }

      @NotNull
      public final CellPredicate getExtra() {
         return REFMain;
      }

      @NotNull
      public final CellPredicate computeAlt(int i) {
         return REFARRAY[i];
      }

      @NotNull
      public final CellPredicate computeNext(int i) {
         return REFARRAYAlt[i];
      }

      @NotNull
      public final CellPredicate compute(int i) {
         return REFARRAYNext[i];
      }

      @NotNull
      public final CellPredicate computeMain(int i) {
         return REFARRAYMain[i];
      }

      @NotNull
      public final CellPredicate compute(int i, int j, int k, boolean bl) {
         return new CellPredicate.Companion.Part4(bl, i, k, j);
      }

      public final boolean matches(CoarseVoxel arg) {
         return arg.checkMain() && !arg.checkEx();
      }

      @NotNull
      public final CellPredicate computeAlt(int i, int j, boolean bl) {
         return new CellPredicate.Companion.Part8(i, j, bl);
      }

      @NotNull
      public final CellPredicate compute(int i, int j) {
         return REFARRAYARRAY[j + 1][i];
      }

      @NotNull
      public final CellPredicate computeAlt(int i, int j) {
         return REFARRAYARRAYAlt[j + 1][i];
      }

      @NotNull
      public final CellPredicate getAlt() {
         return REFSub;
      }

      @NotNull
      public final CellPredicate getSub() {
         return REFExtra;
      }

      @NotNull
      public final CellPredicate getEx() {
         return REFCore;
      }

      @NotNull
      public final CellPredicate get_14() {
         return REFAux;
      }

      @NotNull
      public final CellPredicate get_12() {
         return REF_8;
      }

      @NotNull
      public final CellPredicate getExt() {
         return REF_9;
      }

      @NotNull
      public final CellPredicate get_13() {
         return REF_10;
      }

      @NotNull
      public final CellPredicate get() {
         return REF_11;
      }

      @NotNull
      public final CellPredicate getAux() {
         return REF_12;
      }

      @NotNull
      public final CellPredicate get_10() {
         return REF_13;
      }

      @NotNull
      public final CellPredicate get_11() {
         return REF_14;
      }

      @NotNull
      public final CellPredicate getNext() {
         return REF_15;
      }

      public final CellPredicate.Companion.Part10 computeAlt(CellPredicate arg) {
         return new CellPredicate.Companion.Part10(arg);
      }

      public final CellPredicate.Companion.Part compute(CellPredicate arg) {
         return new CellPredicate.Companion.Part(arg);
      }

      public static final boolean matchesEx(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.computeDoubleAlt(i, j, k) != null && !arg.computeNext(i, j, k).checkCore();
      }

      public static final boolean matchesAlt(int i, CoarseVoxelView arg, int j, int k, int l) {
         Intrinsics.checkNotNullParameter(arg, "");
         CoarseVoxel coarseVoxel = arg.computeNext(j, k, l);
         boolean flag2 = false;
         return coarseVoxel.checkEx() && coarseVoxel.matches(i) && !arg.computeNext(j, k - 1, l).checkCore();
      }

      public static final boolean matches(int i, CoarseVoxelView arg, int j, int k, int l) {
         Intrinsics.checkNotNullParameter(arg, "");
         CoarseVoxel coarseVoxel = arg.computeNext(j, k, l);
         boolean flag2 = false;
         return coarseVoxel.checkEx() && coarseVoxel.matches(i);
      }

      public static final boolean matchesExt(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.computeNext(i, j, k).checkNext() && !arg.computeNext(i, j - 1, k).checkCore();
      }

      public static final boolean matchesExtra(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.computeNext(i, j, k).checkNext();
      }

      public static final boolean matchesAux(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.compute(i, j, k) == Medium.tA;
      }

      public static final boolean matchesNext(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.compute(i, j, k) == Medium.tB;
      }

      public static final boolean matches(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.compute(i, j, k) != Medium.tB;
      }

      public static final boolean matchesSub(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         Medium medium = arg.compute(i, j, k);
         boolean coarseVoxel = false;
         return medium != Medium.tB && medium != Medium.tA;
      }

      public static final boolean matchesCore(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         CoarseVoxel medium = arg.computeNext(i, j, k);
         boolean coarseVoxel = false;
         return medium.checkNext() || medium.get() == Medium.tB;
      }

      public static final boolean matchesAlt(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         return REFExtra.matches(arg, i, j, k) && REFAux.matches(arg, i, j + 1, k);
      }

      public static final boolean matchesMain(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         return !REF_14.matches(arg, i, j, k);
      }

      static {
         int num = 0;
         CellPredicate.Companion.Part[] partArr = new CellPredicate.Companion.Part[16];

         while (num < 16) {
            int num2 = num;
            partArr[num2] = REF.compute(CellPredicate.Companion::matchesAlt);
            num++;
         }

         REFARRAY = partArr;
         num = 0;
         CellPredicate[] var1Alt = new CellPredicate[16];

         while (num < 16) {
            int num3 = num;
            var1Alt[num3] = (cv, x, y, z) -> CellPredicate.Companion.matches(num3, cv, x, y, z);
            num++;
         }

         REFARRAYAlt = var1Alt;
         num = 0;
         CellPredicate.Companion.Part5[] part5Arr = new CellPredicate.Companion.Part5[16];

         while (num < 16) {
            int num4 = num;
            part5Arr[num4] = new CellPredicate.Companion.Part5(num4);
            num++;
         }

         REFARRAYNext = part5Arr;
         num = 0;
         CellPredicate.Companion.Part6[][] part6Arr = new CellPredicate.Companion.Part6[3][];

         while (num < 3) {
            int num5 = num;
            int num6 = 0;
            CellPredicate.Companion.Part6[] medium = new CellPredicate.Companion.Part6[16];
            int num7 = num5;
            CellPredicate.Companion.Part6[][] flag2 = part6Arr;

            while (num6 < 16) {
               int coarseVoxel = num6;
               medium[coarseVoxel] = REF.compute(coarseVoxel, num5 - 1, true);
               num6++;
            }

            flag2[num7] = medium;
            num++;
         }

         REFARRAYARRAY = part6Arr;
         num = 0;
         CellPredicate.Companion.Part6[][] part6Arr2 = new CellPredicate.Companion.Part6[3][];

         while (num < 3) {
            int num8 = num;
            int num9 = 0;
            CellPredicate.Companion.Part6[] part6Arr3 = new CellPredicate.Companion.Part6[16];
            int num10 = num8;
            CellPredicate.Companion.Part6[][] part6Arr4 = part6Arr2;

            while (num9 < 16) {
               int num11 = num9;
               part6Arr3[num11] = REF.compute(num11, num8 - 1, false);
               num9++;
            }

            part6Arr4[num10] = part6Arr3;
            num++;
         }

         REFARRAYARRAYAlt = part6Arr2;
         REFNext = new CellPredicate.Companion.Part3();
         REFMain = new CellPredicate.Companion.Part7();
         num = 0;
         CellPredicate.Companion.Part9[] part9Arr = new CellPredicate.Companion.Part9[16];

         while (num < 16) {
            int num12 = num;
            part9Arr[num12] = new CellPredicate.Companion.Part9(num12);
            num++;
         }

         REFARRAYMain = part9Arr;
         REFSub = REF.computeAlt(0);
         REFExtra = REF.compute(CellPredicate.Companion::matchesExt);
         REFCore = REF.computeNext(0);
         REFAux = CellPredicate.Companion::matchesExtra;
         REF_8 = CellPredicate.Companion::matchesAux;
         REF_9 = CellPredicate.Companion::matchesNext;
         REF_10 = CellPredicate.Companion::matches;
         REF_11 = CellPredicate.Companion::matchesSub;
         REF_12 = new CellPredicate.Companion.Part2();
         REF_13 = CellPredicate.Companion::matchesCore;
         REF_14 = REF.computeAlt(CellPredicate.Companion::matchesAlt);
         REF_15 = REF.computeAlt(CellPredicate.Companion::matchesMain);
      }

      public static final class Part implements CellPredicate {
      public kuro.neo.pathing.actions.CellPredicate ref;

         public final List<VoxelPos> list;

         public Part(CellPredicate arg) {
            this.ref = arg;
            this.list = CollectionsKt.listOf(new VoxelPos(0, -1, 0));
         }

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            return this.ref.matches(arg, i, j, k);
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }
      }

      public static final class Part10 implements CellPredicate {
      public kuro.neo.pathing.actions.CellPredicate ref;

         public final List<VoxelPos> list;

         public Part10(CellPredicate arg) {
            this.ref = arg;
            VoxelPos[] num2 = new VoxelPos[]{new VoxelPos(0, -1, 0), new VoxelPos(0, 1, 0)};
            this.list = CollectionsKt.listOf(num2);
         }

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            return this.ref.matches(arg, i, j, k);
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }
      }

      public static final class Part2 implements CellPredicate {
         public final List<VoxelPos> list = CollectionsKt.listOf(new VoxelPos(0, -1, 0));

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            return arg.compute(i, j, k) != Medium.tA || arg.computeDoubleAlt(i, j - 1, k) != null;
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }
      }

      public static final class Part3 implements CellPredicate {
         public final List<VoxelPos> list = CollectionsKt.listOf(new VoxelPos(0, -1, 0));

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            return arg.computeNext(i, j, k).checkMain()
               || arg.computeNext(i, j - 1, k).checkMain()
               || arg.computeDoubleAlt(i, j, k) != null && !arg.computeNext(i, j, k).checkCore();
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }
      }

      public static final class Part4 implements CellPredicate {
      public boolean flag;
      public int count;
      public int countAlt;
      public int countNext;

         public final List<VoxelPos> list;
         public List<VoxelPos> listAlt;

         public Part4(boolean bl, int i, int j, int k) {
            this.flag = bl;
            this.count = i;
            this.countAlt = j;
            this.countNext = k;
            this.list = CollectionsKt.listOf(new VoxelPos(0, 1, 0));
            Pair[] coarseVoxel = new Pair[]{TuplesKt.to(0, 0), bl ? TuplesKt.to(i, j) : TuplesKt.to(-i, -j)};
            Iterable items = CollectionsKt.listOf(coarseVoxel);
            CellPredicate.Companion.Part4 part4 = this;
            boolean flag2 = false;
            Iterable num7 = items;
            ArrayList obj = new ArrayList();
            boolean flag3 = false;

            for (Object obj2 : num7) {
               Pair pair = (Pair)obj2;
               boolean flag4 = false;
               int part5Arr = ((Number)pair.component1()).intValue();
               int part6Arr = ((Number)pair.component2()).intValue();
               Iterable part6Arr2 = (Iterable)(new IntRange(-1, 1));
               boolean part9Arr = false;
               Iterable num3 = part6Arr2;
               ArrayList num4 = new ArrayList();
               boolean num5 = false;
               Iterator num8 = num3.iterator();

               while (num8.hasNext()) {
                  int num12 = ((IntIterator)num8).nextInt();
                  int num9 = num12;
                  boolean part6Arr3 = false;
                  Iterable num11 = (Iterable)(new IntRange(-1, 1));
                  boolean part6Arr4 = false;
                  Iterable num10 = num11;
                  ArrayList obj3 = new ArrayList();
                  boolean flag5 = false;
                  Iterator iter = num10.iterator();

                  while (iter.hasNext()) {
                     int num13 = ((IntIterator)iter).nextInt();
                     int num14 = num13;
                     boolean flag6 = false;
                     Iterable items2 = (Iterable)(new IntRange(-3, 3));
                     boolean flag7 = false;
                     Iterable items3 = items2;
                     ArrayList obj4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items2, 10));
                     boolean flag8 = false;
                     Iterator iter2 = items3.iterator();

                     while (iter2.hasNext()) {
                        int num15 = ((IntIterator)iter2).nextInt();
                        int num16 = num15;
                        ArrayList list2 = obj4;
                        boolean flag9 = false;
                        list2.add(new VoxelPos(part5Arr + num9, num16, part6Arr + num14));
                     }

                     Iterable obj5 = obj4;
                     CollectionsKt.addAll(obj3, obj5);
                  }

                  Iterable obj6 = obj3;
                  CollectionsKt.addAll(num4, obj6);
               }

               Iterable obj7 = num4;
               CollectionsKt.addAll(obj, obj7);
            }

            part4.listAlt = CollectionsKt.distinct(obj);
         }

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            if (!CellPredicate.Companion.REF.matches(arg.computeNext(i, j, k)) && !CellPredicate.Companion.REF.matches(arg.computeNext(i, j + 1, k))) {
               return true;
            }

            double coarseVoxel = this.countNext > 0 ? 1.25 : 0.6F;
            Stance num7 = new Stance(i, j, k);
            return this.flag
               ? Footing.sz.matchesAlt(arg, num7, new Stance(i + this.count, j + this.countNext, k + this.countAlt), coarseVoxel)
               : Footing.sz.matchesAlt(arg, new Stance(i - this.count, j - this.countNext, k - this.countAlt), num7, coarseVoxel);
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }

         @Override
         public List<VoxelPos> getListAlt() {
            return this.listAlt;
         }
      }

      public static final class Part5 implements CellPredicate {
      public int count;

         public final List<VoxelPos> list;

         public Part5(int i) {
            this.count = i;
            this.list = CollectionsKt.listOf(new VoxelPos(0, 1, 0));
         }

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            CoarseVoxel coarseVoxel = arg.computeNext(i, j, k);
            CoarseVoxel flag2 = arg.computeNext(i, j + 1, k);
            return coarseVoxel.checkEx() && flag2.checkEx() && coarseVoxel.matches(this.count) && flag2.matches(this.count);
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }
      }

      public static final class Part6 implements CellPredicate {
      public boolean flag;
      public int count;
      public int countAlt;

         public final List<VoxelPos> list;
         public List<VoxelPos> listAlt;

         public Part6(boolean bl, int i, int j) {
            this.flag = bl;
            this.count = i;
            this.countAlt = j;
            VoxelPos[] medium = new VoxelPos[]{new VoxelPos(0, -2, 0), new VoxelPos(0, -1, 0), new VoxelPos(0, 1, 0)};
            this.list = CollectionsKt.plus(CollectionsKt.listOf(medium), !bl && i > 0 ? CollectionsKt.listOf(new VoxelPos(0, 2, 0)) : CollectionsKt.emptyList());
            Pair[] part4 = new Pair[]{TuplesKt.to(0, 0), TuplesKt.to(CoarseVoxel.rD.computeIntAlt(j), CoarseVoxel.rD.computeInt(j))};
            Iterable items = CollectionsKt.listOf(part4);
            CellPredicate.Companion.Part6 obj5 = this;
            boolean coarseVoxel = false;
            Iterable flag2 = items;
            ArrayList num7 = new ArrayList();
            boolean obj = false;

            for (Object obj8 : flag2) {
               Pair obj2 = (Pair)obj8;
               boolean pair = false;
               int flag4 = ((Number)obj2.component1()).intValue();
               int part5Arr = ((Number)obj2.component2()).intValue();
               Iterable part6Arr = (Iterable)(new IntRange(-1, 1));
               boolean part6Arr2 = false;
               Iterable part9Arr = part6Arr;
               ArrayList num3 = new ArrayList();
               boolean num4 = false;
               Iterator num5 = part9Arr.iterator();

               while (num5.hasNext()) {
                  int num8 = ((IntIterator)num5).nextInt();
                  int num12 = num8;
                  boolean num9 = false;
                  Iterable part6Arr3 = (Iterable)(new IntRange(-1, 1));
                  boolean num11 = false;
                  Iterable part6Arr4 = part6Arr3;
                  ArrayList num10 = new ArrayList();
                  boolean obj3 = false;
                  Iterator flag5 = part6Arr4.iterator();

                  while (flag5.hasNext()) {
                     int iter = ((IntIterator)flag5).nextInt();
                     int num13 = iter;
                     boolean num14 = false;
                     Iterable flag6 = (Iterable)(new IntRange(-3, 3));
                     boolean items2 = false;
                     Iterable flag7 = flag6;
                     ArrayList items3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(flag6, 10));
                     boolean obj4 = false;
                     Iterator flag8 = flag7.iterator();

                     while (flag8.hasNext()) {
                        int iter2 = ((IntIterator)flag8).nextInt();
                        int num15 = iter2;
                        ArrayList num16 = items3;
                        boolean list2 = false;
                        num16.add(new VoxelPos(flag4 + num12, num15, part5Arr + num13));
                     }

                     Iterable flag9 = items3;
                     CollectionsKt.addAll(num10, flag9);
                  }

                  Iterable obj6 = num10;
                  CollectionsKt.addAll(num3, obj6);
               }

               Iterable obj7 = num3;
               CollectionsKt.addAll(num7, obj7);
            }

            obj5.listAlt = CollectionsKt.distinct(num7);
         }

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            int coarseVoxel = i + CoarseVoxel.rD.computeIntAlt(this.countAlt);
            int flag2 = this.flag ? j - this.count : j + this.count;
            int num7 = k + CoarseVoxel.rD.computeInt(this.countAlt);
            boolean obj = this.count > 0 && (this.flag ? arg.compute(coarseVoxel, flag2, num7) == Medium.tA : arg.compute(i, j, k) == Medium.tA);
            if (obj || !Footing.sz.matches(arg, i, j, k) && (this.flag || this.count <= 0 || !Footing.sz.matches(arg, coarseVoxel, flag2, num7))) {
               if (this.flag) {
                  CoarseVoxel part5Arr = arg.computeNext(i, j, k);
                  CoarseVoxel part6Arr = arg.computeNext(i, j + 1, k);
                  return part5Arr.checkEx()
                     && part6Arr.checkEx()
                     && part5Arr.matches(this.countAlt)
                     && part6Arr.matches(this.countAlt)
                     && !arg.computeNext(i, j - 1, k).checkCore()
                     && (!obj || !Footing.sz.matches(arg, i, j, k) || Footing.sz.matches(arg, new Stance(i, j, k)));
               } else {
                  int flag4 = this.count > 0 ? j + 1 : j;
                  return arg.computeNext(i, flag4, k).matches(this.countAlt) && arg.computeNext(i, flag4 + 1, k).matches(this.countAlt);
               }
            } else {
               Stance flag3 = new Stance(coarseVoxel, flag2, num7);
               Stance obj8 = new Stance(i, j, k);
               double obj2 = this.count > 0 ? 1.25 : 0.6F;
               return this.flag ? Footing.sz.matchesAlt(arg, flag3, obj8, obj2) : Footing.sz.matchesAlt(arg, obj8, flag3, obj2);
            }
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }

         @Override
         public List<VoxelPos> getListAlt() {
            return this.listAlt;
         }
      }

      public static final class Part7 implements CellPredicate {
         public final List<VoxelPos> list;
         public List<VoxelPos> listAlt;

         public Part7() {
            VoxelPos[] partArr = new VoxelPos[]{new VoxelPos(0, -2, 0), new VoxelPos(0, -1, 0), new VoxelPos(0, 1, 0)};
            this.list = CollectionsKt.listOf(partArr);
            Iterable iter = (Iterable)(new IntRange(-1, 1));
            CellPredicate.Companion.Part7 flag5 = this;
            boolean num2 = false;
            Iterable num6 = iter;
            ArrayList medium = new ArrayList();
            boolean coarseVoxel = false;
            Iterator flag2 = num6.iterator();

            while (flag2.hasNext()) {
               int num7 = ((IntIterator)flag2).nextInt();
               int obj = num7;
               boolean flag3 = false;
               Iterable obj8 = (Iterable)(new IntRange(-1, 1));
               boolean obj2 = false;
               Iterable pair = obj8;
               ArrayList flag4 = new ArrayList();
               boolean part5Arr = false;
               Iterator part6Arr = pair.iterator();

               while (part6Arr.hasNext()) {
                  int part6Arr2 = ((IntIterator)part6Arr).nextInt();
                  int part9Arr = part6Arr2;
                  boolean num3 = false;
                  Iterable num4 = (Iterable)(new IntRange(-3, 4));
                  boolean num5 = false;
                  Iterable num8 = num4;
                  ArrayList num12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(num4, 10));
                  boolean num9 = false;
                  Iterator part6Arr3 = num8.iterator();

                  while (part6Arr3.hasNext()) {
                     int num11 = ((IntIterator)part6Arr3).nextInt();
                     int part6Arr4 = num11;
                     ArrayList num10 = num12;
                     boolean obj3 = false;
                     num10.add(new VoxelPos(obj, part6Arr4, part9Arr));
                  }

                  Iterable num14 = num12;
                  CollectionsKt.addAll(flag4, num14);
               }

               Iterable num13 = flag4;
               CollectionsKt.addAll(medium, num13);
            }

            flag5.listAlt = medium;
         }

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            return Footing.sz.matches(arg, i, j, k)
               && !arg.computeNext(i, j, k).checkEx()
               && Footing.sz.matches(arg, new Stance(i, j, k), new Stance(i, j + 1, k));
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }

         @Override
         public List<VoxelPos> getListAlt() {
            return this.listAlt;
         }
      }

      public static final class Part8 implements CellPredicate {
      public int count;
      public int countAlt;
      public boolean flag;

         public final List<VoxelPos> list;

         public Part8(int i, int j, boolean bl) {
            this.count = i;
            this.countAlt = j;
            this.flag = bl;
            VoxelPos[] medium = new VoxelPos[]{new VoxelPos(0, 1, 0), new VoxelPos(i, 0, j), new VoxelPos(i, 1, j)};
            this.list = CollectionsKt.listOf(medium);
         }

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            return !matches(this.flag, j, arg, i, k) || !matches(this.flag, j, arg, i + this.count, k + this.countAlt);
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }

         public static final boolean matchesAlt(CoarseVoxelView arg, int i, int j, int k) {
            CoarseVoxel medium = arg.computeNext(i, j, k);
            boolean coarseVoxel = false;
            return medium.get() == Medium.tC && !medium.checkMain();
         }

         public static final boolean matches(boolean bl, int i, CoarseVoxelView arg, int j, int k) {
            return bl ? matchesAlt(arg, j, i, k) && matchesAlt(arg, j, i + 1, k) : matchesAlt(arg, j, i, k) || matchesAlt(arg, j, i + 1, k);
         }
      }

      public static final class Part9 implements CellPredicate {
      public int count;

         public final List<VoxelPos> list;
         public List<VoxelPos> listAlt;

         public Part9(int i) {
            this.count = i;
            this.list = CollectionsKt.listOf(new VoxelPos(0, -1, 0));
            Pair[] num2 = new Pair[]{TuplesKt.to(0, 0), TuplesKt.to(CoarseVoxel.rD.computeIntAlt(i), CoarseVoxel.rD.computeInt(i))};
            Iterable flag9 = CollectionsKt.listOf(num2);
            CellPredicate.Companion.Part9 list2 = this;
            boolean num6 = false;
            Iterable medium = flag9;
            ArrayList coarseVoxel = new ArrayList();
            boolean flag2 = false;

            for (Object obj : medium) {
               Pair flag3 = (Pair)obj;
               boolean obj8 = false;
               int obj2 = ((Number)flag3.component1()).intValue();
               int pair = ((Number)flag3.component2()).intValue();
               Iterable flag4 = (Iterable)(new IntRange(-1, 1));
               boolean part5Arr = false;
               Iterable part6Arr = flag4;
               ArrayList part6Arr2 = new ArrayList();
               boolean part9Arr = false;
               Iterator num3 = part6Arr.iterator();

               while (num3.hasNext()) {
                  int num4 = ((IntIterator)num3).nextInt();
                  int num5 = num4;
                  boolean num8 = false;
                  Iterable num12 = (Iterable)(new IntRange(-1, 1));
                  boolean num9 = false;
                  Iterable part6Arr3 = num12;
                  ArrayList num11 = new ArrayList();
                  boolean part6Arr4 = false;
                  Iterator num10 = part6Arr3.iterator();

                  while (num10.hasNext()) {
                     int obj3 = ((IntIterator)num10).nextInt();
                     int flag5 = obj3;
                     boolean iter = false;
                     Iterable num13 = (Iterable)(new IntRange(-5, 2));
                     boolean num14 = false;
                     Iterable flag6 = num13;
                     ArrayList items2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(num13, 10));
                     boolean flag7 = false;
                     Iterator items3 = flag6.iterator();

                     while (items3.hasNext()) {
                        int obj4 = ((IntIterator)items3).nextInt();
                        int flag8 = obj4;
                        ArrayList iter2 = items2;
                        boolean num15 = false;
                        iter2.add(new VoxelPos(obj2 + num5, flag8, pair + flag5));
                     }

                     Iterable num16 = items2;
                     CollectionsKt.addAll(num11, num16);
                  }

                  Iterable part4 = num11;
                  CollectionsKt.addAll(part6Arr2, part4);
               }

               Iterable obj5 = part6Arr2;
               CollectionsKt.addAll(coarseVoxel, obj5);
            }

            list2.listAlt = CollectionsKt.distinct(coarseVoxel);
         }

         @Override
         public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
            Intrinsics.checkNotNullParameter(arg, "");
            if (CellPredicate.Companion.REF.getAlt().matches(arg, i, j, k)) {
               return true;
            }

            int coarseVoxel = i + CoarseVoxel.rD.computeIntAlt(this.count);
            int flag2 = k + CoarseVoxel.rD.computeInt(this.count);
            return (Footing.sz.matches(arg, i, j - 2, k) || Footing.sz.matches(arg, coarseVoxel, j - 1, flag2))
               && Footing.sz.matchesAlt(arg, new Stance(i, j - 2, k), new Stance(coarseVoxel, j - 1, flag2), 0.6F);
         }

         @Override
         public List<VoxelPos> getList() {
            return this.list;
         }

         @Override
         public List<VoxelPos> getListAlt() {
            return this.listAlt;
         }
      }
   }

   final class Part {
      @Deprecated
      @NotNull
      public static List<VoxelPos> computeListAlt(@NotNull CellPredicate arg) {
         return arg.getList();
      }

      @Deprecated
      @NotNull
      public static List<VoxelPos> computeList(@NotNull CellPredicate arg) {
         return arg.getListAlt();
      }
   }
}
