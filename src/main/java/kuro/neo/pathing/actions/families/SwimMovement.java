package kuro.neo.pathing.actions.families;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.CellCondition;
import kuro.neo.pathing.actions.CellPredicate;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CoarseMoveCosts;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.ProposalContext;
import kuro.neo.pathing.actions.StanceRules;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.SwimProgram;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class SwimMovement implements Movement {
   @NotNull
   public static final SwimMovement REF = new SwimMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getTextExtra();
   public static final int COUNT = 3;
   public static final int COUNTAlt = 64;
   public static final int COUNTNext = 2;
   @NotNull
   public static final List<Double> LIST;
   public static final double VALUE = 2.0;

   @NotNull
   @Override
   public String getText() {
      return TEXT;
   }

   @NotNull
   @Override
   public List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!arg.getAlt().checkNext()) {
         return CollectionsKt.emptyList();
      }

      CoarseMoveCosts coarseMoveCosts = arg.get();
      List list = CollectionsKt.createListBuilder();
      List list2 = list;
      boolean flag = false;

      for (Pair pair : StanceRules.REF.getList()) {
         int num = ((Number)pair.component1()).intValue();
         int num2 = ((Number)pair.component2()).intValue();
         list2.add(
            new TemplateSpec(
               num, 0, num2, REF.getText(), coarseMoveCosts.getDouble(), REF.computeList(num, num2), null, null, null, CellPredicate.REF.getExt(), 0.0, 1472, null
            )
         );
         list2.add(
            new TemplateSpec(
               num, 0, num2, MovementId.REF.getTextAux(), coarseMoveCosts.getDoubleMain(), REF.computeList(num, num2), null, null, null, null, 0.0, 1984, null
            )
         );
         list2.add(
            new TemplateSpec(
               num, 0, num2, MovementId.REF.getTextAux(), coarseMoveCosts.getDoubleMain(), REF.computeListAlt(num, num2), null, null, null, null, 0.0, 1984, null
            )
         );

         for (int num3 = 1; num3 < 4; num3++) {
            Iterable items = (Iterable)RangesKt.downTo(1, 1 - num3);
            boolean flag2 = false;
            Iterable items2 = items;
            ArrayList list3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            boolean flag3 = false;
            Iterator iter = items2.iterator();

            while (iter.hasNext()) {
               int num4 = ((IntIterator)iter).nextInt();
               int num5 = num4;
               ArrayList list4 = list3;
               boolean flag4 = false;
               list4.add(new CellCondition(num, num5, num2, CellPredicate.REF.getAlt()));
            }

            List list5 = list3;
            Double dObj = num3 == 1 ? coarseMoveCosts.computeDouble(num3) : coarseMoveCosts.computeDoubleAlt(1.0, num3);
            if (dObj != null) {
               double dVal = dObj;
               list2.add(
                  new TemplateSpec(
                     num,
                     -num3,
                     num2,
                     MovementId.REF.getTextAux(),
                     dVal,
                     CollectionsKt.plus(CollectionsKt.listOf(new CellCondition(num, -num3, num2, CellPredicate.REF.getExt())), list5),
                     null,
                     null,
                     null,
                     null,
                     0.0,
                     1984,
                     null
                  )
               );
            }
         }

         for (int num6 = 0; num6 < 2; num6++) {
            List list6 = num6 > 0 ? CollectionsKt.listOf(new CellCondition(0, 2, 0, CellPredicate.REF.getAlt())) : CollectionsKt.emptyList();
            list2.add(
               new TemplateSpec(
                  num,
                  num6,
                  num2,
                  MovementId.REF.getText_12(),
                  ((Number)coarseMoveCosts.getFunction1().invoke(num6)).doubleValue(),
                  CollectionsKt.plus(StanceRules.computeList(StanceRules.REF, num, num6, num2, 0, 8, null), list6),
                  null,
                  null,
                  null,
                  CellPredicate.REF.getExt(),
                  0.0,
                  1472,
                  null
               )
            );
         }
      }

      for (Pair pair2 : StanceRules.REF.getListAlt()) {
         int num7 = ((Number)pair2.component1()).intValue();
         int num8 = ((Number)pair2.component2()).intValue();
         Pair[] pairArr = new Pair[]{TuplesKt.to(num7, 0), TuplesKt.to(0, num8)};
         Iterable items3 = CollectionsKt.listOf(pairArr);
         boolean flag5 = false;
         Iterable items4 = items3;
         ArrayList list7 = new ArrayList();
         boolean flag6 = false;

         for (Object obj : items4) {
            Pair pair3 = (Pair)obj;
            boolean flag7 = false;
            int num9 = ((Number)pair3.component1()).intValue();
            int num10 = ((Number)pair3.component2()).intValue();
            CellCondition[] cellConditionArr = new CellCondition[]{
               new CellCondition(num9, 0, num10, CellPredicate.REF.get_10()), new CellCondition(num9, 1, num10, CellPredicate.REF.get_14())
            };
            Iterable items5 = CollectionsKt.listOf(cellConditionArr);
            CollectionsKt.addAll(list7, items5);
         }

         List list8 = list7;
         list2.add(
            new TemplateSpec(
               num7,
               0,
               num8,
               REF.getText(),
               coarseMoveCosts.getDoubleAlt(),
               CollectionsKt.plus(REF.computeList(num7, num8), list8),
               null,
               null,
               null,
               CellPredicate.REF.getExt(),
               0.0,
               1472,
               null
            )
         );
      }

      return CollectionsKt.build(list);
   }

   public final boolean matches(CoarseVoxelView arg, double d, double e, Stance arg2) {
      double dVal = arg2.getIntExtra() + 0.5;
      double dVal2 = arg2.getInt() + 0.5;
      int num = (int)Math.ceil(Math.hypot(dVal - d, dVal2 - e));
      int num2 = 1;
      if (num2 <= num) {
         while (true) {
            double dVal3 = (double)num2 / num;
            int num3 = (int)Math.floor(d + (dVal - d) * dVal3);
            int num4 = (int)Math.floor(e + (dVal2 - e) * dVal3);
            if (arg.compute(num3, arg2.getIntSub(), num4) != Medium.tB || !arg.computeNext(num3, arg2.getIntSub() + 1, num4).checkEx()) {
               return false;
            }

            if (num2 == num) {
               break;
            }

            num2++;
         }
      }

      return true;
   }

   public final List<CellCondition> computeList(int i, int j) {
      CellCondition[] cellConditionArr = new CellCondition[]{new CellCondition(i, 0, j, CellPredicate.REF.getExt()), new CellCondition(i, 1, j, CellPredicate.REF.getEx())};
      return CollectionsKt.listOf(cellConditionArr);
   }

   public final List<CellCondition> computeListAlt(int i, int j) {
      CellCondition[] cellConditionArr = new CellCondition[]{
         new CellCondition(i, 0, j, CellPredicate.REF.getExt()), new CellCondition(i, 1, j, CellPredicate.REF.getExt())
      };
      return CollectionsKt.listOf(cellConditionArr);
   }

   @Override
   public boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.compute(arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt()) == Medium.tB
         && arg.computeNext(arg2.getIntExtra(), arg2.getIntSub() + 1, arg2.getInt()).checkEx();
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Iterable items = arg.getSub().getList();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         boolean flag3 = (Boolean)obj;
         ArrayList list2 = list;
         boolean flag4 = false;
         list2.add(new TrajectoryDecision.Swim(arg.getNext().getCore(), flag3, arg.getNext().getText(), null, false, 24, null));
      }

      return list;
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull ProposalContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseEdge coarseEdge = (CoarseEdge)CollectionsKt.firstOrNull(arg.getList());
      if (coarseEdge == null) {
         return CollectionsKt.emptyList();
      }

      CoarseEdge coarseEdge2 = coarseEdge;
      if (MovementId.matches(coarseEdge2.getText(), this.getText()) && arg.getNext().getAlt().checkExtra()) {
         List list = arg.getAlt().computeList(arg.getNext().getMain(), coarseEdge2.getCore(), 65);
         if (list.size() <= 2) {
            return CollectionsKt.emptyList();
         }

         Vec3d vec = arg.getNext().getAlt().getVec3d();
         Iterable items = (Iterable)RangesKt.downTo(CollectionsKt.getLastIndex(list), 2);
         boolean flag = false;
         Iterator iter = items.iterator();

         Object obj = null;
         while (true) {
            if (iter.hasNext()) {
               Object obj2 = iter.next();
               int num = ((Number)obj2).intValue();
               boolean flag2 = false;
               if (!REF.matches(arg.get(), vec.x, vec.z, (Stance)list.get(num))) {
                  continue;
               }

               obj = obj2;
               break;
            }

            obj = null;
            break;
         }

         Stance stance = null;
         label40: {
            Integer numObj = (Integer)obj;
            if (numObj != null) {
               int num2 = numObj.intValue();
               boolean flag3 = false;
               Stance stance2 = (Stance)list.get(num2);
               if (stance2 != null) {
                  stance = stance2;
                  break label40;
               }
            }

            stance = (Stance)list.get(2);
         }

         Stance stance3 = stance;
         double dVal = HorizontalPoint.computeDouble(HorizontalPoint3.compute(stance3), arg.getNext().getAlt());
         flag = (Boolean)CollectionsKt.first(arg.getMain().getList());
         Iterable items2 = LIST;
         boolean flag4 = false;
         Iterable items3 = items2;
         ArrayList list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items2, 10));
         boolean flag5 = false;

         for (Object obj3 : items3) {
            double dVal2 = ((Number)obj3).doubleValue();
            ArrayList list3 = list2;
            boolean flag6 = false;
            list3.add(new TrajectoryDecision.Swim(coarseEdge2.getCore(), flag, REF.getText(), Rotation.REF.computeDouble(dVal + dVal2), false, 16, null));
         }

         List list4 = list2;
         return !flag
            ? list4
            : CollectionsKt.plus(
               CollectionsKt.listOf(new TrajectoryDecision.Swim(coarseEdge2.getCore(), true, this.getText(), Rotation.REF.computeDouble(dVal), true, null)), list4
            );
      } else {
         return CollectionsKt.emptyList();
      }
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      Intrinsics.checkNotNull(trajectoryDecision);
      return new SwimProgram((TrajectoryDecision.Swim)trajectoryDecision, arg);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return !Intrinsics.areEqual(arg.get(), arg.getSub().getMain())
         && arg.get().getIntSub() == arg.getNext().getAlt().getIntSub()
         && (MovementId.matches(arg.getNext().getTextAlt(), MovementId.REF.getText_12()) ? arg.getAlt().checkNext() : arg.getAlt().checkExtra());
   }

   @Override
   public boolean check() {
      return true;
   }

   @Override
   public double computeDouble(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return 2.0;
   }

   static {
      Double[] dObjArr = new Double[]{0.0, -8.0, 8.0};
      LIST = CollectionsKt.listOf(dObjArr);
   }
}
