package kuro.neo.pathing.actions.families;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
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
import kuro.neo.pathing.actions.control.ClimbProgram;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import org.jetbrains.annotations.NotNull;

public final class ClimbMovement implements Movement {
   @NotNull
   public static final ClimbMovement REF = new ClimbMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getTextNext();

   @NotNull
   @Override
   public String getText() {
      return TEXT;
   }

   @NotNull
   @Override
   public List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!arg.getAlt().check_16()) {
         return CollectionsKt.emptyList();
      }

      List list = CollectionsKt.createListBuilder();
      List list2 = list;
      boolean flag = false;
      ClimbMovement climbMovement = REF;
      CellCondition[] cellConditionArr = new CellCondition[]{
         new CellCondition(0, 0, 0, CellPredicate.REF.get_12()),
         new CellCondition(0, 1, 0, CellPredicate.REF.get_12()),
         new CellCondition(0, 2, 0, CellPredicate.REF.getEx())
      };
      list2.add(climbMovement.compute(0, 1, 0, cellConditionArr));
      climbMovement = REF;
      cellConditionArr = new CellCondition[]{new CellCondition(0, 0, 0, CellPredicate.REF.get_12()), new CellCondition(0, -1, 0, CellPredicate.REF.get_12())};
      list2.add(climbMovement.compute(0, -1, 0, cellConditionArr));

      for (Pair pair : StanceRules.REF.getList()) {
         int num = ((Number)pair.component1()).intValue();
         int num2 = ((Number)pair.component2()).intValue();
         climbMovement = REF;
         CellCondition[] cellConditionArr2 = new CellCondition[]{
            new CellCondition(num, -1, num2, CellPredicate.REF.get_12()), new CellCondition(num, 0, num2, CellPredicate.REF.getEx())
         };
         list2.add(climbMovement.compute(num, -1, num2, cellConditionArr2));
      }

      for (Pair pair2 : StanceRules.REF.getList()) {
         int num3 = ((Number)pair2.component1()).intValue();
         int num4 = ((Number)pair2.component2()).intValue();
         climbMovement = REF;
         CellCondition[] cellConditionArr3 = new CellCondition[]{
            new CellCondition(num3, 0, num4, CellPredicate.REF.get_12()), new CellCondition(num3, 1, num4, CellPredicate.REF.getEx())
         };
         list2.add(climbMovement.compute(num3, 0, num4, cellConditionArr3));
         climbMovement = REF;
         SpreadBuilder spreadBuilder = new SpreadBuilder(2);
         spreadBuilder.add(new CellCondition(0, 0, 0, CellPredicate.REF.get_12()));
         Collection coll = StanceRules.computeList(StanceRules.REF, num3, 0, num4, 0, 8, null);
         boolean flag2 = false;
         Collection coll2 = coll;
         spreadBuilder.addSpread(coll2.toArray(new CellCondition[0]));
         list2.add(climbMovement.compute(num3, 0, num4, (CellCondition[])spreadBuilder.toArray(new CellCondition[spreadBuilder.size()])));
      }

      return CollectionsKt.build(list);
   }

   public final TemplateSpec compute(int i, int j, int k, CellCondition... args) {
      return new TemplateSpec(i, j, k, this.getText(), CoarseMoveRates.REF.getDoubleMain(), ArraysKt.toList(args), null, null, null, null, 0.0, 1984, null);
   }

   @Override
   public boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.compute(arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt()) == Medium.tA;
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseEdge coarseEdge = arg.getNext();
      boolean flag = coarseEdge.getSub().getIntExtra() == coarseEdge.getCore().getIntExtra() && coarseEdge.getSub().getInt() == coarseEdge.getCore().getInt();
      if (!flag) {
         boolean flag2 = coarseEdge.getCore().getIntSub() < coarseEdge.getSub().getIntSub();
         double dVal = HorizontalPoint3.computeDoubleAlt(HorizontalPoint3.compute(coarseEdge.getSub()), HorizontalPoint3.compute(coarseEdge.getCore()));
         return CollectionsKt.listOf(new TrajectoryDecision.Climb(coarseEdge.getCore(), true, !flag2, false, dVal, null, 32, null));
      } else {
         Double dObj = this.computeDouble(arg.getMain(), coarseEdge.getSub(), coarseEdge.getCore());
         boolean flag3 = coarseEdge.getCore().getIntSub() > coarseEdge.getSub().getIntSub();
         return CollectionsKt.listOf(new TrajectoryDecision.Climb(coarseEdge.getCore(), flag3 && dObj != null, flag3 && dObj != null, flag3, dObj, null, 32, null));
      }
   }

   public final Double computeDouble(CoarseVoxelView arg, Stance arg2, Stance arg3) {
      Iterable items = StanceRules.REF.getList();
      boolean flag = false;
      Iterator iter = items.iterator();

      Object obj;
      while (true) {
         if (!iter.hasNext()) {
            obj = null;
            break;
         }

         Object obj2 = iter.next();
         Pair pair = (Pair)obj2;
         boolean flag2 = false;
         int num = ((Number)pair.component1()).intValue();
         int num2 = ((Number)pair.component2()).intValue();
         if (arg.compute(arg2.getIntExtra() + num, arg2.getIntSub(), arg2.getInt() + num2) == Medium.tC
            && arg.compute(arg3.getIntExtra() + num, arg3.getIntSub(), arg3.getInt() + num2) == Medium.tC) {
            obj = (Pair)obj2;
            break;
         }
      }

      obj = obj;
      if (obj == null) {
         return null;
      }

      Pair pair2 = (Pair)obj;
      int num3 = ((Number)pair2.component1()).intValue();
      int num4 = ((Number)pair2.component2()).intValue();
      return HorizontalPoint3.computeDoubleAlt(HorizontalPoint3.compute(arg2), HorizontalPoint3.compute(arg2.computeAlt(num3, 0, num4)));
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      Intrinsics.checkNotNull(trajectoryDecision);
      return new ClimbProgram((TrajectoryDecision.Climb)trajectoryDecision, arg);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return Intrinsics.areEqual(arg.get(), arg.getNext().getAlt());
   }

   @Override
   public boolean check() {
      return true;
   }
}
