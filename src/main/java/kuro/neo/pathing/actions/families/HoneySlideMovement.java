package kuro.neo.pathing.actions.families;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.CellCondition;
import kuro.neo.pathing.actions.CellPredicate;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CoarseMoveRates;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.StanceRules;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.HoneySlideProgram;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;

public final class HoneySlideMovement implements Movement {
   @NotNull
   public static final HoneySlideMovement REF = new HoneySlideMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getTextExt();
   public static final int COUNT = 3;
   public static final int COUNTAlt = 8;
   public static final int COUNTNext = 4;
   public static final int COUNTMain = 2;
   public static final int COUNTSub = 1;
   public static final int COUNTExtra = 2;
   public static final int COUNTCore = 80;
   @NotNull
   public static final List<Double> LIST;
   @NotNull
   public static final List<Integer> LISTAlt;

   @NotNull
   @Override
   public String getText() {
      return TEXT;
   }

   @NotNull
   @Override
   public List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list2 = CollectionsKt.createListBuilder();
      List list3 = list2;
      boolean flag = false;
      if (arg.getAlt().checkMain()) {
         for (Pair pair : StanceRules.REF.getList()) {
            int num = ((Number)pair.component1()).intValue();
            int num2 = ((Number)pair.component2()).intValue();

            for (int num3 = 3; num3 < 9; num3++) {
               for (int num4 = -4; num4 < 1; num4++) {
                  Iterable items = (Iterable)RangesKt.until(1, num3);
                  boolean flag2 = false;
                  Iterable items2 = items;
                  ArrayList list4 = new ArrayList();
                  boolean flag3 = false;
                  Iterator iter = items2.iterator();

                  while (iter.hasNext()) {
                     int num5 = ((IntIterator)iter).nextInt();
                     int num6 = num5;
                     boolean flag4 = false;
                     Iterable items3 = (Iterable)(new IntRange(num4, 2));
                     boolean flag5 = false;
                     Iterable items4 = items3;
                     ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
                     boolean flag6 = false;
                     Iterator iter2 = items4.iterator();

                     while (iter2.hasNext()) {
                        int num7 = ((IntIterator)iter2).nextInt();
                        int num8 = num7;
                        ArrayList list6 = list5;
                        boolean flag7 = false;
                        list6.add(new CellCondition(num * num6, num8, num2 * num6, CellPredicate.REF.getEx()));
                     }

                     ArrayList list7 = list5;
                     CollectionsKt.addAll(list4, list7);
                  }

                  List list8 = list4;
                  list3.add(
                     new TemplateSpec(
                        num * num3,
                        num4,
                        num2 * num3,
                        REF.getText(),
                        num3 / CoarseMoveRates.REF.getDoubleNext(),
                        CollectionsKt.plus(
                           CollectionsKt.plus(
                              CollectionsKt.listOf(new CellCondition(0, 0, 0, new HoneySlideMovement.HoneyWall(num, num2, num3, num4))),
                              StanceRules.computeList(StanceRules.REF, num * num3, num4, num2 * num3, 0, 8, null)
                           ),
                           list8
                        ),
                        null,
                        null,
                        null,
                        CellPredicate.REF.get(),
                        0.0,
                        1472,
                        null
                     )
                  );
               }
            }
         }
      }

      return CollectionsKt.build(list2);
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseEdge coarseEdge = arg.getNext();
      int num = MathKt.getSign(coarseEdge.getCore().getIntExtra() - coarseEdge.getSub().getIntExtra());
      int num2 = MathKt.getSign(coarseEdge.getCore().getInt() - coarseEdge.getSub().getInt());
      int num3 = Math.abs(coarseEdge.getCore().getIntExtra() - coarseEdge.getSub().getIntExtra()) + Math.abs(coarseEdge.getCore().getInt() - coarseEdge.getSub().getInt());
      double dVal = Math.toDegrees(Math.atan2(-num, num2));
      List list2 = CollectionsKt.createListBuilder();
      List list3 = list2;
      boolean flag = false;
      Double[] dObjArr = new Double[]{1.0, -1.0};
      Iterator iter = CollectionsKt.listOf(dObjArr).iterator();

      while (iter.hasNext()) {
         double dVal2 = ((Number)iter.next()).doubleValue();
         Pair pair = REF.computePair(num, num2);
         boolean flag2 = false;
         int num4 = ((Number)pair.component1()).intValue();
         int num5 = ((Number)pair.component2()).intValue();
         Pair pair2 = TuplesKt.to(num4 * (int)dVal2, num5 * (int)dVal2);
         int num6 = ((Number)pair2.component1()).intValue();
         int num7 = ((Number)pair2.component2()).intValue();
         if (REF.computeInt(
               arg.getMain(),
               coarseEdge.getSub().getIntExtra(),
               coarseEdge.getSub().getIntSub(),
               coarseEdge.getSub().getInt(),
               num,
               num2,
               num6,
               num7,
               num3,
               coarseEdge.getCore().getIntSub() - coarseEdge.getSub().getIntSub()
            )
            >= 2) {
            Iterator iter2 = LIST.iterator();

            while (iter2.hasNext()) {
               double dVal3 = ((Number)iter2.next()).doubleValue();
               Iterator iter3 = LISTAlt.iterator();

               while (iter3.hasNext()) {
                  int num8 = ((Number)iter3.next()).intValue();
                  list3.add(new TrajectoryDecision.HoneySlide(coarseEdge.getCore(), dVal, dVal3, dVal2, num8, null, 32, null));
               }
            }
         }
      }

      return CollectionsKt.build(list2);
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      Intrinsics.checkNotNull(trajectoryDecision);
      return new HoneySlideProgram((TrajectoryDecision.HoneySlide)trajectoryDecision, arg);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getAlt().checkNext() && Intrinsics.areEqual(arg.get(), arg.getNext().getAlt());
   }

   @Override
   public boolean check() {
      return true;
   }

   @Override
   public int computeInt(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return 80;
   }

   public final Pair<Integer, Integer> computePair(int i, int j) {
      return TuplesKt.to(j, -i);
   }

   public final int computeInt(CoarseVoxelView arg, int i, int j, int k, int l, int m, int n, int o, int p, int q) {
      int num = 0;

      for (int num2 = 1; num2 < p; num2++) {
         for (int num3 = q; num3 < 2; num3++) {
            if (arg.matches(i + l * num2 + n, j + num3, k + m * num2 + o)) {
               num++;
            }
         }
      }

      return num;
   }

   static {
      Double[] dObjArr = new Double[]{0.3, 0.55, 0.8};
      LIST = CollectionsKt.listOf(dObjArr);
      Integer[] numObjArr = new Integer[]{0, 3, 6};
      LISTAlt = CollectionsKt.listOf(numObjArr);
   }

   public static final class HoneyWall implements CellPredicate {
      public final int count;
      public final int countAlt;
      public final int countNext;
      public final int countMain;
      @NotNull
      public List<Pair<Integer, Integer>> list;
      @NotNull
      public List<VoxelPos> listAlt;

      public HoneyWall(int i, int j, int k, int l) {
         this.count = i;
         this.countAlt = j;
         this.countNext = k;
         this.countMain = l;
         Pair[] pairArr = new Pair[]{HoneySlideMovement.REF.computePair(this.count, this.countAlt), null};
         Pair pair = HoneySlideMovement.REF.computePair(this.count, this.countAlt);
         byte byteVal = 1;
         Pair[] pairArr2 = pairArr;
         HoneySlideMovement.HoneyWall honeyWall = this;
         boolean flag = false;
         int num = ((Number)pair.component1()).intValue();
         int num2 = ((Number)pair.component2()).intValue();
         Pair pair2 = TuplesKt.to(-num, -num2);
         pairArr2[byteVal] = pair2;
         honeyWall.list = CollectionsKt.listOf(pairArr);
         Iterable items = this.list;
         honeyWall = this;
         boolean flag2 = false;
         Iterable items2 = items;
         ArrayList list2 = new ArrayList();
         boolean flag3 = false;

         for (Object obj : items2) {
            Pair pair3 = (Pair)obj;
            boolean flag4 = false;
            int num3 = ((Number)pair3.component1()).intValue();
            int num4 = ((Number)pair3.component2()).intValue();
            Iterable items3 = (Iterable)RangesKt.until(1, this.countNext);
            boolean flag5 = false;
            Iterable items4 = items3;
            ArrayList list3 = new ArrayList();
            boolean flag6 = false;
            Iterator iter = items4.iterator();

            while (iter.hasNext()) {
               int num5 = ((IntIterator)iter).nextInt();
               int num6 = num5;
               boolean flag7 = false;
               Iterable items5 = (Iterable)(new IntRange(this.countMain, 1));
               boolean flag8 = false;
               Iterable items6 = items5;
               ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items5, 10));
               boolean flag9 = false;
               Iterator iter2 = items6.iterator();

               while (iter2.hasNext()) {
                  int num7 = ((IntIterator)iter2).nextInt();
                  int num8 = num7;
                  ArrayList list5 = list4;
                  boolean flag10 = false;
                  list5.add(new VoxelPos(this.count * num6 + num3, num8, this.countAlt * num6 + num4));
               }

               ArrayList list6 = list4;
               CollectionsKt.addAll(list3, list6);
            }

            ArrayList list7 = list3;
            CollectionsKt.addAll(list2, list7);
         }

         honeyWall.listAlt = list2;
      }

      @Override
      public boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         int pairArr = this.countNext - 1;
         if (arg.matches(
            i + Math.min(0, this.count * pairArr) - 1,
            j + this.countMain,
            k + Math.min(0, this.countAlt * pairArr) - 1,
            i + Math.max(0, this.count * pairArr) + 1,
            j + 1,
            k + Math.max(0, this.countAlt * pairArr) + 1
         )) {
            List<Pair<Integer, Integer>> flag2 = this.list;
            boolean pair = false;
            boolean flag11;
            if (flag2 instanceof Collection && ((Collection)flag2).isEmpty()) {
               flag11 = false;
            } else {
               label42: {
                  for (Object num : flag2) {
                     Pair num2 = (Pair)num;
                     boolean obj = false;
                     int pair3 = ((Number)num2.component1()).intValue();
                     int flag4 = ((Number)num2.component2()).intValue();
                     if (HoneySlideMovement.REF.computeInt(arg, i, j, k, this.count, this.countAlt, pair3, flag4, this.countNext, this.countMain) >= 2) {
                        flag11 = true;
                        break label42;
                     }
                  }

                  flag11 = false;
               }
            }

            if (flag11) {
               return true;
            }
         }

         return false;
      }

      @NotNull
      @Override
      public List<VoxelPos> getListAlt() {
         return this.listAlt;
      }
   }
}
