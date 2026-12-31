package kuro.neo.pathing.coarse;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.actions.CoarseMoveCosts;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.actions.StampProgram;
import kuro.neo.pathing.actions.families.MovementCatalog;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Footing;
import kuro.neo.pathing.world.edit.Flips;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SimpleMoveLibrary {
   @NotNull
   public static final SimpleMoveLibrary.Companion REF = new SimpleMoveLibrary.Companion();
   @NotNull
   public final MovementCatalog ref;
   @NotNull
   public final List<MotionTemplate> list;
   @NotNull
   public final Lazy lazy;
   @NotNull
   public final Lazy lazyAlt;
   @NotNull
   public List<MotionTemplate> listAlt;
   public int count;
   public int countAlt;
   @NotNull
   public final TemplateGroups refAlt;
   @NotNull
   public final Lazy lazyNext;
   @NotNull
   public final HeuristicCaps refNext;
   public final double value;
   public int countNext;
   public int countMain;
   public int countSub;
   public int countExtra;
   public int countCore;
   public int countAux;
   public final boolean flag;
   @NotNull
   public final SimpleMoveLibrary.ReadReach refMain;
   @Nullable
   public SimpleMoveLibrary.ReadReach refSub;
   @Nullable
   public SimpleMoveLibrary.ReadReach refExtra;
   @Nullable
   public SimpleMoveLibrary.ReadReach refCore;
   @NotNull
   public static final int[] COUNTARRAY;
   @NotNull
   public static final List<VoxelPos> LIST;

   public SimpleMoveLibrary(MovementCatalog arg) {
      this.ref = arg;
      this.list = this.ref.getList();
      this.lazy = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> computeList(this));
      this.lazyAlt = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> computeAlt(this));
      Iterable items = this.list;
      SimpleMoveLibrary simpleMoveLibrary = this;
      byte byteVal = 0;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         MotionTemplate motionTemplate = (MotionTemplate)obj;
         boolean flag3 = false;
         if (!MovementId.matches(motionTemplate.getText(), MovementId.REF.getTextMain())) {
            list2.add(obj);
         }
      }

      simpleMoveLibrary.listAlt = list2;
      Iterable items3 = this.list;
      simpleMoveLibrary = this;
      Iterator iter = items3.iterator();
      Comparable comparable;
      if (!iter.hasNext()) {
         comparable = null;
      } else {
         MotionTemplate motionTemplate2 = (MotionTemplate)iter.next();
         flag2 = false;
         Comparable comparable2 = motionTemplate2.getInteger() == null ? 0 : 2 * Math.max(Math.abs(motionTemplate2.getInt()), Math.abs(motionTemplate2.getIntAlt())) + 1;

         while (iter.hasNext()) {
            MotionTemplate motionTemplate3 = (MotionTemplate)iter.next();
            boolean flag4 = false;
            Comparable comparable3 = motionTemplate3.getInteger() == null ? 0 : 2 * Math.max(Math.abs(motionTemplate3.getInt()), Math.abs(motionTemplate3.getIntAlt())) + 1;
            if (comparable2.compareTo(comparable3) < 0) {
               comparable2 = comparable3;
            }
         }

         comparable = comparable2;
      }

      simpleMoveLibrary.count = comparable != null ? (Integer)comparable : 0;
      Iterable items4 = this.list;
      simpleMoveLibrary = this;
      Iterator iter2 = items4.iterator();
      if (!iter2.hasNext()) {
         comparable = null;
      } else {
         MotionTemplate motionTemplate4 = (MotionTemplate)iter2.next();
         flag2 = false;
         comparable = motionTemplate4.getInteger();
         Comparable comparable4 = comparable != null ? (Integer)comparable + 2 : 0;

         while (iter2.hasNext()) {
            MotionTemplate motionTemplate5 = (MotionTemplate)iter2.next();
            boolean flag5 = false;
            comparable = motionTemplate5.getInteger();
            Comparable comparable5 = comparable != null ? (Integer)comparable + 2 : 0;
            if (comparable4.compareTo(comparable5) < 0) {
               comparable4 = comparable5;
            }
         }

         comparable = comparable4;
      }

      simpleMoveLibrary.countAlt = (Integer)comparable != null ? (Integer)comparable : 0;
      this.refAlt = new TemplateGroups(this.list);
      this.lazyNext = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> compute(this));
      this.refNext = HeuristicCaps.REF.compute(this.list);
      this.value = REF.computeDouble(this.list);
      items = this.list;
      simpleMoveLibrary = this;
      Iterator iter3 = items.iterator();
      if (!iter3.hasNext()) {
         throw new NoSuchElementException();
      }

      MotionTemplate motionTemplate6 = (MotionTemplate)iter3.next();
      boolean flag6 = false;
      int num = motionTemplate6.get()[0];

      while (iter3.hasNext()) {
         MotionTemplate motionTemplate7 = (MotionTemplate)iter3.next();
         flag2 = false;
         int num2 = motionTemplate7.get()[0];
         if (num > num2) {
            num = num2;
         }
      }

      int num3 = num;
      simpleMoveLibrary.countNext = num3;
      items = this.list;
      simpleMoveLibrary = this;
      Iterator iter4 = items.iterator();
      if (!iter4.hasNext()) {
         throw new NoSuchElementException();
      }

      MotionTemplate motionTemplate8 = (MotionTemplate)iter4.next();
      boolean flag7 = false;
      int num4 = motionTemplate8.get()[3];

      while (iter4.hasNext()) {
         MotionTemplate motionTemplate9 = (MotionTemplate)iter4.next();
         flag2 = false;
         int num5 = motionTemplate9.get()[3];
         if (num4 < num5) {
            num4 = num5;
         }
      }

      num3 = num4;
      simpleMoveLibrary.countMain = num3;
      items = this.list;
      simpleMoveLibrary = this;
      Iterator iter5 = items.iterator();
      if (!iter5.hasNext()) {
         throw new NoSuchElementException();
      }

      MotionTemplate motionTemplate10 = (MotionTemplate)iter5.next();
      boolean flag8 = false;
      int num6 = motionTemplate10.get()[2];

      while (iter5.hasNext()) {
         MotionTemplate motionTemplate11 = (MotionTemplate)iter5.next();
         flag2 = false;
         int num7 = motionTemplate11.get()[2];
         if (num6 > num7) {
            num6 = num7;
         }
      }

      num3 = num6;
      simpleMoveLibrary.countSub = num3;
      items = this.list;
      simpleMoveLibrary = this;
      Iterator iter6 = items.iterator();
      if (!iter6.hasNext()) {
         throw new NoSuchElementException();
      }

      MotionTemplate motionTemplate12 = (MotionTemplate)iter6.next();
      boolean flag9 = false;
      int num8 = motionTemplate12.get()[5];

      while (iter6.hasNext()) {
         MotionTemplate motionTemplate13 = (MotionTemplate)iter6.next();
         flag2 = false;
         int num9 = motionTemplate13.get()[5];
         if (num8 < num9) {
            num8 = num9;
         }
      }

      num3 = num8;
      simpleMoveLibrary.countExtra = num3;
      items = this.list;
      simpleMoveLibrary = this;
      Iterator iter7 = items.iterator();
      if (!iter7.hasNext()) {
         throw new NoSuchElementException();
      }

      MotionTemplate motionTemplate14 = (MotionTemplate)iter7.next();
      boolean flag10 = false;
      int num10 = motionTemplate14.get()[1];

      while (iter7.hasNext()) {
         MotionTemplate motionTemplate15 = (MotionTemplate)iter7.next();
         flag2 = false;
         int num11 = motionTemplate15.get()[1];
         if (num10 > num11) {
            num10 = num11;
         }
      }

      num3 = num10;
      int num12 = num3;
      byteVal = -1;
      simpleMoveLibrary.countCore = Math.min(num12, byteVal);
      items = this.list;
      simpleMoveLibrary = this;
      Iterator iter8 = items.iterator();
      if (!iter8.hasNext()) {
         throw new NoSuchElementException();
      }

      MotionTemplate motionTemplate16 = (MotionTemplate)iter8.next();
      boolean flag11 = false;
      int num13 = motionTemplate16.get()[4];

      while (iter8.hasNext()) {
         MotionTemplate motionTemplate17 = (MotionTemplate)iter8.next();
         flag2 = false;
         int num14 = motionTemplate17.get()[4];
         if (num13 < num14) {
            num13 = num14;
         }
      }

      num3 = num13;
      int num15 = num3;
      byteVal = 1;
      simpleMoveLibrary.countAux = Math.max(num15, byteVal);
      this.flag = this.ref.matches(MovementId.REF.getTextSub());
      SimpleMoveLibrary.ReadReach readReach = SimpleMoveLibrary.ReadReach.REF.compute(this.list);
      Intrinsics.checkNotNull(readReach);
      this.refMain = readReach;
      items = this.list;
      SimpleMoveLibrary.ReadReach.Companion companion = SimpleMoveLibrary.ReadReach.REF;
      simpleMoveLibrary = this;
      boolean flag12 = false;
      items2 = items;
      list2 = new ArrayList();
      flag2 = false;

      for (Object obj2 : items2) {
         MotionTemplate motionTemplate18 = (MotionTemplate)obj2;
         boolean flag13 = false;
         if (!MovementId.matches(motionTemplate18.getText(), MovementId.REF.getTextMain()) && !MovementId.matches(motionTemplate18.getText(), MovementId.REF.getTextExt())) {
            list2.add(obj2);
         }
      }

      List list3 = list2;
      simpleMoveLibrary.refSub = companion.compute(list3);
      items = this.list;
      SimpleMoveLibrary.ReadReach.Companion companion2 = SimpleMoveLibrary.ReadReach.REF;
      simpleMoveLibrary = this;
      flag12 = false;
      items2 = items;
      list2 = new ArrayList();
      flag2 = false;

      for (Object obj3 : items2) {
         MotionTemplate motionTemplate19 = (MotionTemplate)obj3;
         boolean flag14 = false;
         if (MovementId.matches(motionTemplate19.getText(), MovementId.REF.getTextExt())) {
            list2.add(obj3);
         }
      }

      list3 = list2;
      simpleMoveLibrary.refExtra = companion2.compute(list3);
      items = this.list;
      SimpleMoveLibrary.ReadReach.Companion companion3 = SimpleMoveLibrary.ReadReach.REF;
      simpleMoveLibrary = this;
      flag12 = false;
      items2 = items;
      list2 = new ArrayList();
      flag2 = false;

      for (Object obj4 : items2) {
         MotionTemplate motionTemplate20 = (MotionTemplate)obj4;
         boolean flag15 = false;
         if (MovementId.matches(motionTemplate20.getText(), MovementId.REF.getTextMain())) {
            list2.add(obj4);
         }
      }

      list3 = list2;
      simpleMoveLibrary.refCore = companion3.compute(list3);
   }

   @NotNull
   public final MovementCatalog getAlt() {
      return this.ref;
   }

   @NotNull
   public final List<MotionTemplate> getListNext() {
      return this.list;
   }

   @NotNull
   public final List<StampProgram> getListAlt() {
      Lazy lazy2 = this.lazy;
      return (List<StampProgram>)lazy2.getValue();
   }

   @NotNull
   public final StampLayout get() {
      Lazy lazy2 = this.lazyAlt;
      return (StampLayout)lazy2.getValue();
   }

   @NotNull
   public final List<MotionTemplate> getList() {
      return this.listAlt;
   }

   @NotNull
   public final TemplateGroups getNext() {
      return this.refAlt;
   }

   @NotNull
   public final BounceIndex getMain() {
      Lazy lazy2 = this.lazyNext;
      return (BounceIndex)lazy2.getValue();
   }

   public final double getDouble() {
      return this.value;
   }

   public final boolean matchesAlt(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      int num = arg2.getIntExtra() + this.countNext;
      int num2 = arg2.getIntExtra() + this.countMain;
      int num3 = arg2.getIntSub() + this.countCore;
      int num4 = arg2.getIntSub() + this.countAux;
      int num5 = arg2.getInt() + this.countSub;
      int num6 = arg2.getInt() + this.countExtra;

      for (int num7 = num; num7 <= num2; num7 = (num7 | 15) + 1) {
         for (int num8 = num5; num8 <= num6; num8 = (num8 | 15) + 1) {
            for (int num9 = num3; num9 <= num4; num9 = (num9 | 15) + 1) {
               if (!arg.matchesAlt(num7, num9, num8)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      IntRange intRange = arg.getIntRange();
      int num = intRange.getFirst();
      int num2 = intRange.getLast();
      int num3 = arg2.getIntSub();
      if (num <= num3 ? num3 > num2 : true) {
         return false;
      }

      if (this.matchesNext(arg, arg2)) {
         return true;
      }

      List list2 = Flips.ul.computeList(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt(), LIST, COUNTARRAY);
      return !list2.isEmpty() && Flips.compute(Flips.ul, arg, list2, false, cv -> computeBoolean(this, arg2, (CoarseVoxelView)cv), 4, null) != null;
   }

   public final boolean matchesNext(CoarseVoxelView arg, Stance arg2) {
      if (!Footing.sz.matchesNext(arg, arg2)) {
         List list2 = this.ref.getListAlt();
         boolean flag2 = false;
         boolean flag3;
         if (list2 instanceof Collection && ((Collection)list2).isEmpty()) {
            flag3 = false;
         } else {
            Iterator iter = list2.iterator();

            while (true) {
               if (!iter.hasNext()) {
                  flag3 = false;
                  break;
               }

               Object obj = iter.next();
               Movement movement = (Movement)obj;
               boolean flag4 = false;
               if (movement.matches(arg, arg2)) {
                  flag3 = true;
                  break;
               }
            }
         }

         if (!flag3) {
            return false;
         }
      }

      return true;
   }

   @NotNull
   public final List<MotionTemplate> computeList(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.matches(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt()) ? this.list : this.listAlt;
   }

   public final boolean check() {
      return this.flag;
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.countAlt > 0 && arg.matchesAlt(i - this.count, j - this.countAlt, k - this.count, i + this.count, j, k + this.count);
   }

   public final double computeDouble(@NotNull Stance arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.computeDouble(arg.getIntExtra(), arg.getIntSub(), arg.getInt(), arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt());
   }

   public final double computeDouble(int i, int j, int k, int l, int m, int n) {
      return this.refNext.computeDouble(l - i, m - j, n - k);
   }

   @NotNull
   public final CellBox compute(@NotNull CellBox arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.compute(-this.countMain, -this.countNext, -this.countAux, -this.countCore, -this.countExtra, -this.countSub);
   }

   @NotNull
   public final CellBox compute(@NotNull CellBox arg, @NotNull CoarseVoxelView arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      SimpleMoveLibrary simpleMoveLibrary = this;
      CellBox cellBox = arg;
      CoarseVoxelView coarseVoxelView = arg2;
      boolean flag2 = false;
      CellBox cellBox2;
      if (simpleMoveLibrary.refSub == null) {
         SimpleMoveLibrary.ReadReach readReach = simpleMoveLibrary.refMain;
         boolean flag3 = false;
         cellBox2 = readReach.compute(arg);
      } else {
         SimpleMoveLibrary.ReadReach readReach2 = simpleMoveLibrary.refSub;
         boolean flag4 = false;
         CellBox cellBox3 = readReach2.compute(arg);
         if (simpleMoveLibrary.refExtra != null) {
            CellBox cellBox4 = simpleMoveLibrary.refExtra.computeNext(cellBox);
            boolean flag5 = false;
            if (coarseVoxelView.matches(
               cellBox4.getIntRange().getFirst(),
               cellBox4.getIntRangeAlt().getFirst(),
               cellBox4.getIntRangeNext().getFirst(),
               cellBox4.getIntRange().getLast(),
               cellBox4.getIntRangeAlt().getLast(),
               cellBox4.getIntRangeNext().getLast()
            )) {
               CellBox.Companion companion = CellBox.REF;
               CellBox[] cellBoxArr = new CellBox[]{cellBox3, null};
               readReach2 = simpleMoveLibrary.refExtra;
               byte byteVal = 1;
               CellBox[] cellBoxArr2 = cellBoxArr;
               CellBox.Companion companion2 = companion;
               flag4 = false;
               CellBox cellBox5 = readReach2.compute(arg);
               cellBoxArr2[byteVal] = cellBox5;
               cellBox3 = companion2.computeAlt(CollectionsKt.listOf(cellBoxArr));
            }
         }

         if (simpleMoveLibrary.refCore != null) {
            CellBox cellBox6 = simpleMoveLibrary.refCore.computeNext(cellBox).compute(-simpleMoveLibrary.count, simpleMoveLibrary.count, -simpleMoveLibrary.countAlt, 0, -simpleMoveLibrary.count, simpleMoveLibrary.count);
            boolean flag6 = false;
            if (coarseVoxelView.matchesAlt(
               cellBox6.getIntRange().getFirst(),
               cellBox6.getIntRangeAlt().getFirst(),
               cellBox6.getIntRangeNext().getFirst(),
               cellBox6.getIntRange().getLast(),
               cellBox6.getIntRangeAlt().getLast(),
               cellBox6.getIntRangeNext().getLast()
            )) {
               CellBox.Companion companion3 = CellBox.REF;
               CellBox[] cellBoxArr3 = new CellBox[]{cellBox3, null};
               readReach2 = simpleMoveLibrary.refCore;
               byte byteVal2 = 1;
               CellBox[] cellBoxArr4 = cellBoxArr3;
               CellBox.Companion companion4 = companion3;
               flag4 = false;
               CellBox cellBox7 = readReach2.compute(arg);
               cellBoxArr4[byteVal2] = cellBox7;
               cellBox3 = companion4.computeAlt(CollectionsKt.listOf(cellBoxArr3));
            }
         }

         cellBox2 = cellBox3;
      }

      return cellBox2;
   }

   @NotNull
   public final CellBox computeAlt(@NotNull CellBox arg, @NotNull CoarseVoxelView arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      SimpleMoveLibrary simpleMoveLibrary = this;
      CellBox cellBox = arg;
      CoarseVoxelView coarseVoxelView = arg2;
      boolean flag2 = false;
      CellBox cellBox2;
      if (simpleMoveLibrary.refSub == null) {
         SimpleMoveLibrary.ReadReach readReach = simpleMoveLibrary.refMain;
         boolean flag3 = false;
         cellBox2 = readReach.computeAlt(arg);
      } else {
         SimpleMoveLibrary.ReadReach readReach2 = simpleMoveLibrary.refSub;
         boolean flag4 = false;
         CellBox cellBox3 = readReach2.computeAlt(arg);
         if (simpleMoveLibrary.refExtra != null) {
            CellBox cellBox4 = simpleMoveLibrary.refExtra.computeNext(cellBox);
            boolean flag5 = false;
            if (coarseVoxelView.matches(
               cellBox4.getIntRange().getFirst(),
               cellBox4.getIntRangeAlt().getFirst(),
               cellBox4.getIntRangeNext().getFirst(),
               cellBox4.getIntRange().getLast(),
               cellBox4.getIntRangeAlt().getLast(),
               cellBox4.getIntRangeNext().getLast()
            )) {
               CellBox.Companion companion = CellBox.REF;
               CellBox[] cellBoxArr = new CellBox[]{cellBox3, null};
               readReach2 = simpleMoveLibrary.refExtra;
               byte byteVal = 1;
               CellBox[] cellBoxArr2 = cellBoxArr;
               CellBox.Companion companion2 = companion;
               flag4 = false;
               CellBox cellBox5 = readReach2.computeAlt(arg);
               cellBoxArr2[byteVal] = cellBox5;
               cellBox3 = companion2.computeAlt(CollectionsKt.listOf(cellBoxArr));
            }
         }

         if (simpleMoveLibrary.refCore != null) {
            CellBox cellBox6 = simpleMoveLibrary.refCore.computeNext(cellBox).compute(-simpleMoveLibrary.count, simpleMoveLibrary.count, -simpleMoveLibrary.countAlt, 0, -simpleMoveLibrary.count, simpleMoveLibrary.count);
            boolean flag6 = false;
            if (coarseVoxelView.matchesAlt(
               cellBox6.getIntRange().getFirst(),
               cellBox6.getIntRangeAlt().getFirst(),
               cellBox6.getIntRangeNext().getFirst(),
               cellBox6.getIntRange().getLast(),
               cellBox6.getIntRangeAlt().getLast(),
               cellBox6.getIntRangeNext().getLast()
            )) {
               CellBox.Companion companion3 = CellBox.REF;
               CellBox[] cellBoxArr3 = new CellBox[]{cellBox3, null};
               readReach2 = simpleMoveLibrary.refCore;
               byte byteVal2 = 1;
               CellBox[] cellBoxArr4 = cellBoxArr3;
               CellBox.Companion companion4 = companion3;
               flag4 = false;
               CellBox cellBox7 = readReach2.computeAlt(arg);
               cellBoxArr4[byteVal2] = cellBox7;
               cellBox3 = companion4.computeAlt(CollectionsKt.listOf(cellBoxArr3));
            }
         }

         cellBox2 = cellBox3;
      }

      return cellBox2;
   }

   public final CellBox compute(CellBox arg, CoarseVoxelView arg2, Function1<? super SimpleMoveLibrary.ReadReach, CellBox> function1) {
      boolean flag2 = false;
      if (this.refSub == null) {
         return (CellBox)function1.invoke(this.refMain);
      }

      CellBox cellBox = (CellBox)function1.invoke(this.refSub);
      if (this.refExtra != null) {
         CellBox cellBox2 = this.refExtra.computeNext(arg);
         boolean flag3 = false;
         if (arg2.matches(
            cellBox2.getIntRange().getFirst(),
            cellBox2.getIntRangeAlt().getFirst(),
            cellBox2.getIntRangeNext().getFirst(),
            cellBox2.getIntRange().getLast(),
            cellBox2.getIntRangeAlt().getLast(),
            cellBox2.getIntRangeNext().getLast()
         )) {
            CellBox.Companion companion = CellBox.REF;
            CellBox[] cellBoxArr = new CellBox[]{cellBox, (CellBox)function1.invoke(this.refExtra)};
            cellBox = companion.computeAlt(CollectionsKt.listOf(cellBoxArr));
         }
      }

      if (this.refCore != null) {
         CellBox cellBox3 = this.refCore.computeNext(arg).compute(-this.count, this.count, -this.countAlt, 0, -this.count, this.count);
         boolean flag4 = false;
         if (arg2.matchesAlt(
            cellBox3.getIntRange().getFirst(),
            cellBox3.getIntRangeAlt().getFirst(),
            cellBox3.getIntRangeNext().getFirst(),
            cellBox3.getIntRange().getLast(),
            cellBox3.getIntRangeAlt().getLast(),
            cellBox3.getIntRangeNext().getLast()
         )) {
            CellBox.Companion companion2 = CellBox.REF;
            CellBox[] cellBoxArr2 = new CellBox[]{cellBox, (CellBox)function1.invoke(this.refCore)};
            cellBox = companion2.computeAlt(CollectionsKt.listOf(cellBoxArr2));
         }
      }

      return cellBox;
   }

   public static final List computeList(SimpleMoveLibrary arg) {
      Iterable items = arg.list;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;

      for (Object obj : items2) {
         MotionTemplate motionTemplate = (MotionTemplate)obj;
         ArrayList list3 = list2;
         boolean flag4 = false;
         list3.add(motionTemplate.getNext());
      }

      return list2;
   }

   public static final StampLayout computeAlt(SimpleMoveLibrary arg) {
      return new StampLayout(arg);
   }

   public static final BounceIndex compute(SimpleMoveLibrary arg) {
      Iterable items = arg.list;
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag3 = false;

      for (Object obj : items2) {
         MotionTemplate motionTemplate = (MotionTemplate)obj;
         boolean flag4 = false;
         if (MovementId.matches(motionTemplate.getText(), MovementId.REF.getTextMain())) {
            list2.add(obj);
         }
      }

      List list3 = list2;
      return new BounceIndex(list3);
   }

   public static final Boolean computeBoolean(SimpleMoveLibrary arg, Stance arg2, CoarseVoxelView arg3) {
      Intrinsics.checkNotNullParameter(arg3, "");
      Boolean flagObj = true;
      boolean flag2 = flagObj;
      boolean flag3 = false;
      return arg.matchesNext(arg3, arg2) ? flagObj : null;
   }

   public SimpleMoveLibrary(MovementCatalog arg, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg);
   }

   static {
      int[] numArr = new int[]{0, -1, 0, 0, 1, 0};
      COUNTARRAY = numArr;
      Iterable items = (Iterable)(new IntRange(-1, 1));
      boolean flag2 = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag3 = false;
      Iterator iter = items2.iterator();

      while (iter.hasNext()) {
         int num = ((IntIterator)iter).nextInt();
         int num2 = num;
         ArrayList list3 = list2;
         boolean flag4 = false;
         list3.add(new VoxelPos(0, num2, 0));
      }

      LIST = list2;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final SimpleMoveLibrary compute(@NotNull CoarseMoveCosts arg, @NotNull SimpleMoveOptions arg2) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         return new SimpleMoveLibrary(MovementCatalog.Companion.compute(MovementCatalog.REF, arg, arg2, null, 4, null), null);
      }

      public static SimpleMoveLibrary compute(SimpleMoveLibrary.Companion arg, CoarseMoveCosts arg2, SimpleMoveOptions arg3, int i, Object object) {
         if ((i & 2) != 0) {
            arg3 = new SimpleMoveOptions(
               false, false, 0, 0, false, false, false, false, 0, 0, false, false, false, 0, false, false, null, null, false, 0, 0.0, 0.0, 4194303, null
            );
         }

         return arg.compute(arg2, arg3);
      }

      public final double computeDouble(List<MotionTemplate> list) {
         Iterable items = list;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list2 = new ArrayList();
         boolean flag3 = false;

         for (Object obj : items2) {
            MotionTemplate motionTemplate = (MotionTemplate)obj;
            boolean flag4 = false;
            if (motionTemplate.getIntNext() == 0 && Math.abs(motionTemplate.getInt()) + Math.abs(motionTemplate.getIntAlt()) == 1) {
               list2.add(obj);
            }
         }

         Iterator iter = list2.iterator();
         Double dObj;
         if (!iter.hasNext()) {
            dObj = null;
         } else {
            MotionTemplate motionTemplate2 = (MotionTemplate)iter.next();
            boolean flag5 = false;
            double dVal = motionTemplate2.getDouble();

            while (iter.hasNext()) {
               MotionTemplate motionTemplate3 = (MotionTemplate)iter.next();
               boolean flag6 = false;
               double dVal2 = motionTemplate3.getDouble();
               dVal = Math.min(dVal, dVal2);
            }

            dObj = dVal;
         }

         return dObj != null ? dObj : 1.0;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class ReadReach {
      @NotNull
      public static final SimpleMoveLibrary.ReadReach.Companion REF = new SimpleMoveLibrary.ReadReach.Companion();
      public int count;
      public int countAlt;
      public int countNext;
      public int countMain;
      public int countSub;
      public int countExtra;
      public int countCore;
      public int countAux;
      public final int count_8;
      public final int count_9;
      public final int count_10;
      public final int count_11;

      public ReadReach(int i, int j, int k, int l, int m, int n, int o, int p, int q, int r, int s, int t) {
         this.count = i;
         this.countAlt = j;
         this.countNext = k;
         this.countMain = l;
         this.countSub = m;
         this.countExtra = n;
         this.countCore = o;
         this.countAux = p;
         this.count_8 = q;
         this.count_9 = r;
         this.count_10 = s;
         this.count_11 = t;
      }

      public final int getInt_10() {
         return this.count;
      }

      public final int getIntNext() {
         return this.countAlt;
      }

      public final int getIntExtra() {
         return this.countNext;
      }

      public final int getIntSub() {
         return this.countMain;
      }

      public final int getIntExt() {
         return this.countSub;
      }

      public final int getIntCore() {
         return this.countExtra;
      }

      public final int getInt_11() {
         return this.countCore;
      }

      public final int getInt() {
         return this.countAux;
      }

      public final int getIntAlt() {
         return this.count_8;
      }

      public final int getIntAux() {
         return this.count_9;
      }

      public final int getIntEx() {
         return this.count_10;
      }

      public final int getIntMain() {
         return this.count_11;
      }

      @NotNull
      public final CellBox compute(@NotNull CellBox arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.compute(-this.countAlt, -this.count, -this.countMain, -this.countNext, -this.countExtra, -this.countSub);
      }

      @NotNull
      public final CellBox computeAlt(@NotNull CellBox arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return arg.compute(this.countCore, this.countAux, this.count_8, this.count_9, this.count_10, this.count_11);
      }

      @NotNull
      public final CellBox computeNext(@NotNull CellBox arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return this.compute(arg).compute(this.count, this.countAlt, this.countNext, this.countMain, this.countSub, this.countExtra);
      }

      public static final class Companion {
         public Companion() {
         }

         @Nullable
         public final SimpleMoveLibrary.ReadReach compute(@NotNull List<MotionTemplate> list) {
            Intrinsics.checkNotNullParameter(list, "");
            SimpleMoveLibrary.ReadReach readReach;
            if (list.isEmpty()) {
               readReach = null;
            } else {
               Iterator iter = list.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               MotionTemplate motionTemplate = (MotionTemplate)iter.next();
               int num = 0;
               int num2 = motionTemplate.get()[0];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate2 = (MotionTemplate)iter.next();
                  boolean flag2 = false;
                  num = motionTemplate2.get()[0];
                  if (num2 > num) {
                     num2 = num;
                  }
               }

               Iterable items = list;
               int num3 = num2;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num4 = 0;
               int num5 = motionTemplate.get()[3];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate3 = (MotionTemplate)iter.next();
                  boolean flag3 = false;
                  num4 = motionTemplate3.get()[3];
                  if (num5 < num4) {
                     num5 = num4;
                  }
               }

               int num6 = num5;
               items = list;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num7 = 0;
               int num8 = motionTemplate.get()[1];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate4 = (MotionTemplate)iter.next();
                  boolean flag4 = false;
                  num7 = motionTemplate4.get()[1];
                  if (num8 > num7) {
                     num8 = num7;
                  }
               }

               int num9 = num8;
               int num10 = num9;
               byte byteVal = -1;
               int num11 = Math.min(num10, byteVal);
               items = list;
               num9 = num11;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num12 = 0;
               int num13 = motionTemplate.get()[4];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate5 = (MotionTemplate)iter.next();
                  boolean flag5 = false;
                  num12 = motionTemplate5.get()[4];
                  if (num13 < num12) {
                     num13 = num12;
                  }
               }

               int num14 = num13;
               int num15 = num14;
               byte byteVal2 = 1;
               int num16 = Math.max(num15, byteVal2);
               items = list;
               num14 = num16;
               num9 = num9;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num17 = 0;
               int num18 = motionTemplate.get()[2];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate6 = (MotionTemplate)iter.next();
                  boolean flag6 = false;
                  num17 = motionTemplate6.get()[2];
                  if (num18 > num17) {
                     num18 = num17;
                  }
               }

               int num19 = num18;
               items = list;
               num19 = num19;
               num14 = num14;
               num9 = num9;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num20 = 0;
               int num21 = motionTemplate.get()[5];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate7 = (MotionTemplate)iter.next();
                  boolean flag7 = false;
                  num20 = motionTemplate7.get()[5];
                  if (num21 < num20) {
                     num21 = num20;
                  }
               }

               int num22 = num21;
               items = list;
               num22 = num22;
               num19 = num19;
               num14 = num14;
               num9 = num9;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num23 = 0;
               int num24 = motionTemplate.getInt() - motionTemplate.get()[3];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate8 = (MotionTemplate)iter.next();
                  boolean flag8 = false;
                  num23 = motionTemplate8.getInt() - motionTemplate8.get()[3];
                  if (num24 > num23) {
                     num24 = num23;
                  }
               }

               int num25 = num24;
               int num26 = num25;
               byte byteVal3 = 0;
               int num27 = Math.min(num26, byteVal3);
               items = list;
               num25 = num27;
               num22 = num22;
               num19 = num19;
               num14 = num14;
               num9 = num9;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num28 = 0;
               int num29 = motionTemplate.getInt() - motionTemplate.get()[0];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate9 = (MotionTemplate)iter.next();
                  boolean flag9 = false;
                  num28 = motionTemplate9.getInt() - motionTemplate9.get()[0];
                  if (num29 < num28) {
                     num29 = num28;
                  }
               }

               int num30 = num29;
               int num31 = num30;
               byte byteVal4 = 0;
               int num32 = Math.max(num31, byteVal4);
               items = list;
               num30 = num32;
               num25 = num25;
               num22 = num22;
               num19 = num19;
               num14 = num14;
               num9 = num9;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num33 = 0;
               int num34 = motionTemplate.getIntNext() - motionTemplate.get()[4];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate10 = (MotionTemplate)iter.next();
                  boolean flag10 = false;
                  num33 = motionTemplate10.getIntNext() - motionTemplate10.get()[4];
                  if (num34 > num33) {
                     num34 = num33;
                  }
               }

               int num35 = num34;
               int num36 = num35;
               byte byteVal5 = -1;
               int num37 = Math.min(num36, byteVal5);
               items = list;
               num35 = num37;
               num30 = num30;
               num25 = num25;
               num22 = num22;
               num19 = num19;
               num14 = num14;
               num9 = num9;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num38 = 0;
               int num39 = motionTemplate.getIntNext() - motionTemplate.get()[1];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate11 = (MotionTemplate)iter.next();
                  boolean flag11 = false;
                  num38 = motionTemplate11.getIntNext() - motionTemplate11.get()[1];
                  if (num39 < num38) {
                     num39 = num38;
                  }
               }

               int num40 = num39;
               int num41 = num40;
               byte byteVal6 = 1;
               int num42 = Math.max(num41, byteVal6);
               items = list;
               num40 = num42;
               num35 = num35;
               num30 = num30;
               num25 = num25;
               num22 = num22;
               num19 = num19;
               num14 = num14;
               num9 = num9;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num43 = 0;
               int num44 = motionTemplate.getIntAlt() - motionTemplate.get()[5];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate12 = (MotionTemplate)iter.next();
                  boolean flag12 = false;
                  num43 = motionTemplate12.getIntAlt() - motionTemplate12.get()[5];
                  if (num44 > num43) {
                     num44 = num43;
                  }
               }

               int num45 = num44;
               int num46 = num45;
               byte byteVal7 = 0;
               int num47 = Math.min(num46, byteVal7);
               items = list;
               num45 = num47;
               num40 = num40;
               num35 = num35;
               num30 = num30;
               num25 = num25;
               num22 = num22;
               num19 = num19;
               num14 = num14;
               num9 = num9;
               num6 = num6;
               num3 = num3;
               iter = items.iterator();
               if (!iter.hasNext()) {
                  throw new NoSuchElementException();
               }

               motionTemplate = (MotionTemplate)iter.next();
               int num48 = 0;
               int num49 = motionTemplate.getIntAlt() - motionTemplate.get()[2];

               while (iter.hasNext()) {
                  MotionTemplate motionTemplate13 = (MotionTemplate)iter.next();
                  boolean flag13 = false;
                  num48 = motionTemplate13.getIntAlt() - motionTemplate13.get()[2];
                  if (num49 < num48) {
                     num49 = num48;
                  }
               }

               int num50 = num49;
               int num51 = num50;
               byte byteVal8 = 0;
               int num52 = Math.max(num51, byteVal8);
               int num53 = num45;
               int num54 = num40;
               int num55 = num35;
               int num56 = num30;
               int num57 = num25;
               int num58 = num22;
               int num59 = num19;
               int num60 = num14;
               int num61 = num9;
               int num62 = num6;
               int num63 = num3;
               readReach = new SimpleMoveLibrary.ReadReach(num63, num62, num61, num60, num59, num58, num57, num56, num55, num54, num53, num52);
            }

            return readReach;
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }
}
