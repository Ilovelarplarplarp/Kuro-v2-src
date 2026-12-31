package kuro.neo.pathing.actions.families;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kuro.neo.lambda.interaction.managers.rotating.Rotation;
import kuro.neo.pathing.actions.BodyState;
import kuro.neo.pathing.actions.CellCondition;
import kuro.neo.pathing.actions.CellPredicate;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CoarseMoveCosts;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.DecisionPrice;
import kuro.neo.pathing.actions.LaunchTrigger;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.ProposalContext;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.actions.StanceRules;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.HeadingFollowerProgram;
import kuro.neo.pathing.actions.control.SegmentFollowerProgram;
import kuro.neo.pathing.core.HorizontalPoint;
import kuro.neo.pathing.core.HorizontalPoint2;
import kuro.neo.pathing.core.HorizontalPoint3;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.MovementKeys;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.launch.AirPlan;
import kuro.neo.pathing.physics.Turning;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.CoarseVoxelView2;
import kuro.neo.pathing.world.Medium;
import org.jetbrains.annotations.NotNull;

public final class WalkMovement implements Movement {
   @NotNull
   public static final WalkMovement REF = new WalkMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getTextEx();
   @NotNull
   public static final List<Pair<Integer, Boolean>> LIST;
   @NotNull
   public static final List<Pair<Integer, Boolean>> LISTAlt;
   public static final int COUNT = 3;
   @NotNull
   public static final CellCondition REFAlt;
   @NotNull
   public static final List<Double> LISTNext;
   public static final int COUNTAlt = 12;
   @NotNull
   public static final List<Integer> LISTMain;
   @NotNull
   public static final List<Pair<MovementKeys, Double>> LISTSub;
   public static final double VALUE = 35.0;
   public static final double VALUEAlt = 30.0;
   @NotNull
   public static final List<MovementKeys> LISTExtra;
   public static final int COUNTNext = 2;
   public static final int COUNTMain = 4;
   public static final double VALUENext = 0.45;
   public static final double VALUEMain = 0.95;
   public static final double VALUESub = 0.5;
   public static final double VALUEExtra = 0.2;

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
      SimpleMoveOptions simpleMoveOptions = arg.getAlt();
      CoarseMoveCosts coarseMoveCosts = arg.get();

      for (Pair pair : StanceRules.REF.getList()) {
         int num = ((Number)pair.component1()).intValue();
         int num2 = ((Number)pair.component2()).intValue();
         int num3 = CoarseVoxel.rD.computeInt(-num, -num2);
         list3.add(compute(REF, num, 0, num2, coarseMoveCosts.getDoubleMain(), StanceRules.REF.computeList(num, 0, num2), null, null, null, 224, null));
         if (simpleMoveOptions.checkExtra()) {
            list3.add(
               compute(
                  REF,
                  num,
                  1,
                  num2,
                  coarseMoveCosts.getDoubleSub(),
                  CollectionsKt.plus(
                     StanceRules.REF.computeList(num, 1, num2),
                     new CellCondition(0, 2, 0, CellPredicate.REF.computeMain(CoarseVoxel.rD.computeIntAlt(num, num2)))
                  ),
                  MovementId.REF.getText_11(),
                  coarseMoveCosts.getDoubleMain(),
                  null,
                  128,
                  null
               )
            );
         }

         if (simpleMoveOptions.getIntAux() >= 1) {
            WalkMovement walkMovement = REF;
            double dVal = coarseMoveCosts.computeDouble(1);
            Collection coll = StanceRules.REF.computeList(num, -1, num2);
            Iterable items = (Iterable)RangesKt.downTo(1, 0);
            Collection coll2 = coll;
            double dVal2 = dVal;
            int num4 = num2;
            byte byteVal = -1;
            int num5 = num;
            WalkMovement walkMovement2 = walkMovement;
            List list4 = list3;
            boolean flag2 = false;
            Iterable items2 = items;
            ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            boolean flag3 = false;
            Iterator iter = items2.iterator();

            while (iter.hasNext()) {
               int num6 = ((IntIterator)iter).nextInt();
               int num7 = num6;
               ArrayList list6 = list5;
               boolean flag4 = false;
               list6.add(new CellCondition(num, num7, num2, CellPredicate.REF.computeAlt(num3)));
            }

            List list7 = list5;
            list4.add(compute(walkMovement2, num5, byteVal, num4, dVal2, CollectionsKt.plus(coll2, list7), MovementId.REF.getTextCore(), null, null, 192, null));
         }
      }

      if (simpleMoveOptions.checkExtra()) {
         list3.add(
            compute(
               REF,
               0,
               1,
               0,
               coarseMoveCosts.getDoubleSub(),
               CollectionsKt.listOf(new CellCondition(0, 0, 0, CellPredicate.REF.getExtra())),
               MovementId.REF.getText_11(),
               null,
               null,
               192,
               null
            )
         );
      }

      if (simpleMoveOptions.check_20()) {
         for (Pair pair2 : StanceRules.REF.getListAlt()) {
            int num8 = ((Number)pair2.component1()).intValue();
            int num9 = ((Number)pair2.component2()).intValue();
            IntRange intRange = simpleMoveOptions.checkExtra() ? new IntRange(0, 1) : new IntRange(0, 0);
            int num10 = intRange.getFirst();
            int num11 = intRange.getLast();
            if (num10 <= num11) {
               while (true) {
                  boolean flag5 = num10 > 0;
                  String str = flag5 ? MovementId.REF.getText_11() : REF.getText();
                  List list8;
                  if (flag5) {
                     CellCondition[] cellConditionArr = new CellCondition[]{REFAlt, new CellCondition(0, 0, 0, CellPredicate.REF.getAux())};
                     list8 = CollectionsKt.listOf(cellConditionArr);
                  } else {
                     list8 = CollectionsKt.emptyList();
                  }

                  List list9 = list8;
                  CellCondition[] cellConditionArr2 = new CellCondition[]{
                     new CellCondition(0, 0, 0, CellPredicate.REF.compute(num8, num10, num9, true)),
                     new CellCondition(num8, num10, num9, CellPredicate.REF.compute(num8, num10, num9, false))
                  };
                  List list10 = CollectionsKt.listOf(cellConditionArr2);
                  WalkMovement walkMovement3 = REF;
                  double dVal3 = flag5 ? coarseMoveCosts.getDoubleSub() : coarseMoveCosts.getDoubleNext();
                  Collection coll3 = CollectionsKt.plus(
                     CollectionsKt.plus(StanceRules.REF.computeList(num8, num10, num9, CoarseVoxel.rD.computeIntAlt(-num8, -num9)), list9),
                     StanceRules.REF.compute(CoarseVoxel.rD.computeIntAlt(num8, num9), num10)
                  );
                  cellConditionArr2 = new CellCondition[]{
                     new CellCondition(num8, num10, 0, CellPredicate.REF.get_11()), new CellCondition(0, num10, num9, CellPredicate.REF.get_11())
                  };
                  list3.add(
                     compute(
                        walkMovement3,
                        num8,
                        num10,
                        num9,
                        dVal3,
                        CollectionsKt.plus(CollectionsKt.plus(coll3, CollectionsKt.listOf(cellConditionArr2)), list10),
                        str,
                        flag5 ? coarseMoveCosts.getDoubleNext() : null,
                        null,
                        128,
                        null
                     )
                  );
                  Pair[] pairArr = new Pair[]{TuplesKt.to(num8, 0), TuplesKt.to(0, num9)};

                  for (Pair pair3 : CollectionsKt.listOf(pairArr)) {
                     int num12 = ((Number)pair3.component1()).intValue();
                     int num13 = ((Number)pair3.component2()).intValue();
                     int num14 = num8 - num12;
                     int num15 = num9 - num13;
                     Via via = new Via(num8 * 0.5 + (num12 - num14) * 0.40000001192092893, num9 * 0.5 + (num13 - num15) * 0.40000001192092893);
                     double dVal4 = coarseMoveCosts.getDoubleMain() * (Math.hypot(num8, num9) + Via.computeDouble(via, num8, num9, 0.0, 4, null));
                     List list11 = CollectionsKt.plus(
                        CollectionsKt.plus(StanceRules.REF.computeList(num8, num10, num9, CoarseVoxel.rD.computeInt(-num14, -num15)), list9),
                        StanceRules.REF.compute(CoarseVoxel.rD.computeInt(num12, num13), num10)
                     );
                     walkMovement3 = REF;
                     dVal3 = flag5 ? coarseMoveCosts.getDoubleSub() + coarseMoveCosts.getDoubleMain() : dVal4;
                     coll3 = list11;
                     CellCondition[] cellConditionArr3 = new CellCondition[]{
                        new CellCondition(num12, num10, num13, CellPredicate.REF.get_11()),
                        new CellCondition(num14, num10, num15, CellPredicate.REF.getNext()),
                        new CellCondition(num8 + num12, num10, num9 + num13, CellPredicate.REF.get_11())
                     };
                     list3.add(
                        walkMovement3.compute(
                           num8,
                           num10,
                           num9,
                           dVal3,
                           CollectionsKt.plus(CollectionsKt.plus(coll3, CollectionsKt.listOf(cellConditionArr3)), list10),
                           str,
                           flag5 ? dVal4 : null,
                           via
                        )
                     );
                  }

                  if (num10 == num11) {
                     break;
                  }

                  num10++;
               }
            }
         }
      }

      return CollectionsKt.build(list2);
   }

   public final TemplateSpec compute(int i, int j, int k, double d, List<CellCondition> list, String string, Double double_, Via arg) {
      return new TemplateSpec(i, j, k, string, d, list, null, double_, arg, null, j > 0 && double_ != null ? 1.25 : Double.POSITIVE_INFINITY, 576, null);
   }

   public static TemplateSpec compute(WalkMovement arg, int i, int j, int k, double d, List list, String string, Double double_, Via arg2, int l, Object object) {
      if ((l & 32) != 0) {
         string = arg.getText();
      }

      if ((l & 64) != 0) {
         double_ = null;
      }

      if ((l & 128) != 0) {
         arg2 = null;
      }

      return arg.compute(i, j, k, d, list, string, double_, arg2);
   }

   public final List<TrajectoryDecision> computeList(CoarseEdge arg, ProposalContext arg2) {
      List list2 = CollectionsKt.createListBuilder();
      List list3 = list2;
      boolean flag = false;
      List list4 = arg2.getAlt().computeList(arg2.getNext().getMain(), arg.getCore(), 6);
      List list5 = REF.matches(list4, 3) ? LIST : LISTAlt;

      for (boolean flag2 : arg2.getMain().getList()) {
         for (Pair pair : (Iterable<Pair>)list5) {
            int num = ((Number)pair.component1()).intValue();
            boolean flag3 = (Boolean)pair.component2();
            list3.add(new TrajectoryDecision.Walk(flag2, arg.getCore(), num, flag3, null, arg.getAlt(), 16, null));
         }
      }

      return CollectionsKt.build(list2);
   }

   public final boolean matches(List<Stance> list, int i) {
      int num = Math.min(CollectionsKt.getLastIndex(list), i);
      if (num < 2) {
         return false;
      }

      int num2 = ((Stance)list.get(1)).getIntExtra() - ((Stance)list.get(0)).getIntExtra();
      int num3 = ((Stance)list.get(1)).getInt() - ((Stance)list.get(0)).getInt();
      int num4 = 2;
      if (num4 <= num) {
         while (true) {
            int num5 = ((Stance)list.get(num4)).getIntExtra() - ((Stance)list.get(num4 - 1)).getIntExtra();
            int num6 = ((Stance)list.get(num4)).getInt() - ((Stance)list.get(num4 - 1)).getInt();
            if (num2 * num6 - num3 * num5 != 0 || num2 * num5 + num3 * num6 <= 0) {
               return true;
            }

            if (num4 == num) {
               break;
            }

            num4++;
         }
      }

      return false;
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull ProposalContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list2 = arg.getList();
      BodyState bodyState = arg.getNext();
      ArrayList list3 = new ArrayList();
      boolean flag = arg.get().compute(bodyState.getMain().getIntExtra(), bodyState.getMain().getIntSub(), bodyState.getMain().getInt()) == Medium.tA;

      for (CoarseEdge coarseEdge : (Iterable<CoarseEdge>)list2) {
         if (this.matchesAlt(coarseEdge)
            && (!flag || MovementId.matches(coarseEdge.getText(), MovementId.REF.getText_11()) && coarseEdge.getCore().getIntSub() > bodyState.getMain().getIntSub())) {
            CollectionsKt.addAll(list3, this.computeList(coarseEdge, arg));
         }
      }

      CoarseEdge coarseEdge2 = (CoarseEdge)CollectionsKt.first(list2);
      if (!flag && this.matchesAlt(coarseEdge2)) {
         Stance stance = coarseEdge2.getCore();
         List list4 = arg.getAlt().computeList(bodyState.getMain(), stance, 3);
         double dVal = this.computeDouble(bodyState, list4);
         Double dObj = HorizontalPoint.computeDouble(HorizontalPoint3.compute(stance), bodyState.getAlt());
         double dVal2 = dObj.doubleValue();
         boolean flag2 = false;
         Double dObj2 = Math.abs(Rotation.REF.computeDouble(dVal2 - dVal)) > CollectionsKt.maxOrThrow(LISTNext) ? dObj : null;
         boolean flag3 = this.matches(list4);
         boolean flag4 = bodyState.getInteger() != null;
         boolean flag5 = flag4 || flag3;
         flag2 = bodyState.getAlt().checkNext() && bodyState.getAlt().getVec3dNext().horizontalLength() <= 0.012;

         for (boolean flag6 : arg.getMain().getList()) {
            apply(list3, stance, flag6, dVal, null, null, null, 96, null);
            if (dObj2 != null) {
               double dVal3 = dObj2.doubleValue();
               boolean flag7 = false;
               apply(list3, stance, flag6, dVal3, null, null, null, 96, null);
            }

            Double[] dObjArr = new Double[]{dVal, dObj2};
            Iterator iter = CollectionsKt.listOfNotNull(dObjArr).iterator();

            while (iter.hasNext()) {
               double dVal4 = ((Number)iter.next()).doubleValue();
               Integer[] numObjArr = new Integer[]{null, 0};

               for (Integer numObj : CollectionsKt.listOf(numObjArr)) {
                  apply(flag2, bodyState, arg, list3, stance, flag6, dVal4, numObj);
               }
            }

            if (flag5) {
               iter = LISTNext.iterator();

               while (iter.hasNext()) {
                  double dVal5 = ((Number)iter.next()).doubleValue();
                  apply(list3, stance, flag6, dVal + dVal5, null, null, null, 96, null);
               }
            }

            if (flag3) {
               for (Pair pair : LISTSub) {
                  MovementKeys movementKeys = (MovementKeys)pair.component1();
                  double dVal6 = ((Number)pair.component2()).doubleValue();
                  apply(list3, stance, flag6, dVal + dVal6, null, movementKeys, null, 64, null);
               }
            }
         }

         for (boolean flag8 : arg.getMain().getList()) {
            Iterator iter2 = LISTMain.iterator();

            while (iter2.hasNext()) {
               int num = ((Number)iter2.next()).intValue();
               if (num == 0 || flag4) {
                  apply(list3, stance, flag8, dVal, num, null, null, 96, null);
                  if (dObj2 != null) {
                     double dVal7 = dObj2.doubleValue();
                     boolean flag9 = false;
                     apply(list3, stance, flag8, dVal7, num, null, null, 96, null);
                  }
               }
            }

            if (flag5) {
               iter2 = LISTNext.iterator();

               while (iter2.hasNext()) {
                  double dVal8 = ((Number)iter2.next()).doubleValue();
                  Iterator iter3 = LISTMain.iterator();

                  while (iter3.hasNext()) {
                     int num2 = ((Number)iter3.next()).intValue();
                     apply(list3, stance, flag8, dVal + dVal8, num2, null, null, 96, null);
                  }
               }
            }

            if (flag4) {
               iter2 = LISTMain.iterator();

               while (iter2.hasNext()) {
                  int num3 = ((Number)iter2.next()).intValue();

                  for (MovementKeys movementKeys2 : LISTExtra) {
                     apply(list3, stance, flag8, dVal, num3, null, movementKeys2, 32, null);
                  }
               }
            }
         }

         if (flag3 && arg.getMain().getDoubleExtra() > 30.0) {
            Collection coll = list3;
            Iterable items = list3;
            boolean flag10 = false;
            Iterable items2 = items;
            ArrayList list5 = new ArrayList();
            boolean flag11 = false;

            for (Object obj : items2) {
               if (obj instanceof TrajectoryDecision.Heading) {
                  list5.add(obj);
               }
            }

            items = list5;
            flag10 = false;
            items2 = items;
            list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            flag11 = false;

            for (Object obj2 : items2) {
               TrajectoryDecision.Heading heading = (TrajectoryDecision.Heading)obj2;
               ArrayList list6 = list5;
               boolean flag12 = false;
               list6.add(TrajectoryDecision.Heading.compute(heading, false, null, 0.0, null, null, null, null, 30.0, 0.0, false, 895, null));
            }

            items = list5;
            CollectionsKt.addAll(coll, items);
         }

         return list3;
      } else {
         return list3;
      }
   }

   public final boolean matchesAlt(CoarseEdge arg) {
      String str = arg.getText();
      return !MovementId.matches(str, MovementId.REF.getTextMain())
            && !MovementId.matches(str, MovementId.REF.getText())
            && !MovementId.matches(str, MovementId.REF.getTextNext())
            && !MovementId.matches(str, MovementId.REF.getText_13())
         ? !MovementId.REF.getSet().contains(MovementId.compute(arg.getText()))
         : false;
   }

   @NotNull
   @Override
   public DecisionPrice compute(@NotNull TrajectoryDecision arg, @NotNull DecisionContext2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      String str = arg2.getNext().getText();
      DecisionPrice decisionPrice = !MovementId.matches(str, MovementId.REF.getTextEx())
            && !MovementId.matches(str, MovementId.REF.getText_11())
            && !MovementId.matches(str, MovementId.REF.getTextCore())
         ? new DecisionPrice(0.0, 0.2, 1, null)
         : DecisionPrice.REF.get();
      DecisionPrice decisionPrice2 = new DecisionPrice(this.computeDouble(arg, arg2), 0.0, 2, null);
      TrajectoryDecision.Heading heading = arg instanceof TrajectoryDecision.Heading ? (TrajectoryDecision.Heading)arg : null;
      if ((arg instanceof TrajectoryDecision.Heading ? (TrajectoryDecision.Heading)arg : null) == null) {
         return decisionPrice.compute(decisionPrice2);
      }

      TrajectoryDecision.Heading heading2 = heading;
      if (heading2.getInteger() == null) {
         return decisionPrice.compute(decisionPrice2);
      }

      boolean flag = arg2.matches(heading2.getDoubleAlt(), d -> matches(arg2, (Double)d));
      return decisionPrice.compute(decisionPrice2).compute(new DecisionPrice(0.0, flag ? 0.45 : 0.95, 1, null));
   }

   public final double computeDouble(TrajectoryDecision arg, DecisionContext2 arg2) {
      TrajectoryDecision trajectoryDecision = arg;
      double dVal;
      if (trajectoryDecision instanceof TrajectoryDecision.Heading) {
         dVal = ((TrajectoryDecision.Heading)arg).getDoubleAlt();
      } else {
         if (!(trajectoryDecision instanceof TrajectoryDecision.Walk)) {
            return 0.0;
         }

         dVal = HorizontalPoint3.computeDoubleAlt(HorizontalPoint3.compute(arg2.getAlt().getMain()), HorizontalPoint3.compute(arg2.getNext().getCore()));
      }

      double dVal2 = dVal;
      double dVal3 = Math.abs(Rotation.REF.computeDouble(dVal2 - arg2.getAlt().getAlt().getNext().getDoubleNext()));
      return 0.5 * (dVal3 / 180.0);
   }

   public final boolean matchesAlt(DecisionContext2 arg, double d) {
      Pair pair = HorizontalPoint3.computePair(d);
      double dVal = ((Number)pair.component1()).doubleValue();
      double dVal2 = ((Number)pair.component2()).doubleValue();
      Stance stance = arg.getAlt().getMain();
      CoarseVoxelView coarseVoxelView = arg.getMain();
      Iterator iter = arg.get().computeList(stance, arg.getNext().getCore(), 6).iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      Stance stance2 = (Stance)iter.next();
      int num = 0;
      int num2 = stance2.getIntSub();

      while (iter.hasNext()) {
         Stance stance3 = (Stance)iter.next();
         boolean flag = false;
         num = stance3.getIntSub();
         if (num2 > num) {
            num2 = num;
         }
      }

      int num3 = num2;
      int num4 = Math.min(num3, stance.getIntSub());
      int num5 = stance.getIntSub() + 2;
      if (num5 < num4) {
         return true;
      }

      label45:
      for (int num6 = 1; num6 < 5; num6++) {
         num = (int)Math.floor(stance.getIntExtra() + 0.5 + dVal * num6);
         int num7 = (int)Math.floor(stance.getInt() + 0.5 + dVal2 * num6);
         int num8 = num5;
         if (num4 <= num8) {
            while (coarseVoxelView.matchesAlt(num, num8, num7) && coarseVoxelView.matchesAlt(num, num8 - 1, num7)) {
               if (CoarseVoxelView2.matches(coarseVoxelView, num, num8, num7)) {
                  return true;
               }

               if (num8 == num4) {
                  continue label45;
               }

               num8--;
            }

            return true;
         }
      }

      return false;
   }

   public final boolean matches(List<Stance> list) {
      if (list.size() < 3) {
         return false;
      }

      double dVal = HorizontalPoint3.computeDoubleAlt(HorizontalPoint3.compute((Stance)list.get(0)), HorizontalPoint3.compute((Stance)list.get(1)));
      double dVal2 = HorizontalPoint3.computeDoubleAlt(
         HorizontalPoint3.compute((Stance)list.get(1)), HorizontalPoint3.compute((Stance)list.get(CollectionsKt.getLastIndex(list)))
      );
      return Math.abs(Rotation.REF.computeDouble(dVal2 - dVal)) >= 35.0;
   }

   public final double computeDouble(BodyState arg, List<Stance> list) {
      return HorizontalPoint.computeDouble(HorizontalPoint3.compute((Stance)list.get(Math.min(CollectionsKt.getLastIndex(list), 2))), arg.getAlt());
   }

   @Override
   public double computeDouble(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return (arg instanceof TrajectoryDecision.Heading ? (TrajectoryDecision.Heading)arg : null) != null
         ? (arg instanceof TrajectoryDecision.Heading ? (TrajectoryDecision.Heading)arg : null).getDoubleMain()
         : 0.0;
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      if (trajectoryDecision instanceof TrajectoryDecision.Heading) {
         return new HeadingFollowerProgram((TrajectoryDecision.Heading)trajectoryDecision, arg);
      }

      Intrinsics.checkNotNull(trajectoryDecision);
      TrajectoryDecision.Walk walk = (TrajectoryDecision.Walk)trajectoryDecision;
      List list2 = arg.getList();
      boolean flag = walk.checkExtra();
      int num = walk.getIntAlt();
      LaunchTrigger launchTrigger = arg.getMain();
      Turning turning = arg.getAlt().get();
      boolean flag2 = walk.check();
      byte byteVal = 0;
      Object obj = null;
      boolean flag3 = false;
      Via via = walk.getNext();
      HorizontalPoint2 horizontalPoint2;
      if (via != null) {
         Via via2 = via;
         boolean flag4 = false;
         Object obj2 = null;
         byte byteVal2 = 0;
         boolean flag5 = flag2;
         Turning turning2 = turning;
         LaunchTrigger launchTrigger2 = launchTrigger;
         int num2 = num;
         boolean flag6 = flag;
         List list3 = list2;
         boolean flag7 = false;
         HorizontalPoint2 horizontalPoint22 = HorizontalPoint3.compute((HorizontalPoint2)CollectionsKt.first(arg.getList()), via2);
         list2 = list3;
         flag = flag6;
         num = num2;
         launchTrigger = launchTrigger2;
         turning = turning2;
         flag2 = flag5;
         byteVal = byteVal2;
         obj = obj2;
         flag3 = flag4;
         horizontalPoint2 = horizontalPoint22;
      } else {
         horizontalPoint2 = null;
      }

      Object obj3 = null;
      short shortVal = 448;
      HorizontalPoint2 horizontalPoint23 = horizontalPoint2;
      boolean flag8 = flag3;
      Object obj4 = obj;
      byte byteVal3 = byteVal;
      boolean flag9 = flag2;
      Turning turning3 = turning;
      LaunchTrigger launchTrigger3 = launchTrigger;
      int num3 = num;
      boolean flag10 = flag;
      List list4 = list2;
      return new SegmentFollowerProgram(list4, flag10, num3, launchTrigger3, turning3, flag9, byteVal3, (AirPlan)obj4, flag8, horizontalPoint23, shortVal, (DefaultConstructorMarker)obj3);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getNext();
      if (arg.getMain() == null) {
         return trajectoryDecision instanceof TrajectoryDecision.Heading ? arg.getInt() + 1 >= 12 : !Intrinsics.areEqual(arg.get(), arg.getSub().getMain());
      } else {
         return arg.getMain().check() && arg.check();
      }
   }

   public static final void apply(
      ArrayList<TrajectoryDecision> arrayList, Stance arg, boolean bl, double d, Integer integer, MovementKeys arg2, MovementKeys arg3
   ) {
      arrayList.add(new TrajectoryDecision.Heading(bl, arg, d, integer, arg2, arg3, null, 0.0, 0.0, false, 960, null));
   }

   public static void apply(ArrayList arrayList, Stance arg, boolean bl, double d, Integer integer, MovementKeys arg2, MovementKeys arg3, int i, Object object) {
      if ((i & 32) != 0) {
         arg2 = MovementKeys.REF.getMain();
      }

      if ((i & 64) != 0) {
         arg3 = arg2;
      }

      apply(arrayList, arg, bl, d, integer, arg2, arg3);
   }

   public static final void apply(
      boolean bl, BodyState arg, ProposalContext arg2, ArrayList<TrajectoryDecision> arrayList, Stance arg3, boolean bl2, double d, Integer integer
   ) {
      if (bl && Math.abs(Rotation.REF.computeDouble(d - arg.getAlt().getNext().getDoubleNext())) > arg2.getMain().getDoubleExtra()) {
         arrayList.add(new TrajectoryDecision.Heading(bl2, arg3, d, integer, null, null, null, 0.0, 0.0, true, 496, null));
      }
   }

   public static final boolean matches(DecisionContext2 arg, double d) {
      return REF.matchesAlt(arg, d);
   }

   static {
      Pair[] pairArr = new Pair[]{TuplesKt.to(1, false), TuplesKt.to(2, false), TuplesKt.to(1, true)};
      LIST = CollectionsKt.listOf(pairArr);
      Iterable items = LIST;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         Pair pair = (Pair)obj;
         boolean flag3 = false;
         int num = ((Number)pair.component1()).intValue();
         if (num == 1) {
            list2.add(obj);
         }
      }

      LISTAlt = list2;
      REFAlt = new CellCondition(0, 2, 0, CellPredicate.REF.getAlt());
      Double[] dObjArr = new Double[]{-12.0, 12.0};
      LISTNext = CollectionsKt.listOf(dObjArr);
      Integer[] numObjArr = new Integer[]{0, 2, 4};
      LISTMain = CollectionsKt.listOf(numObjArr);
      pairArr = new Pair[]{TuplesKt.to(MovementKeys.REF.get(), -45.0), TuplesKt.to(MovementKeys.REF.getNext(), 45.0)};
      LISTSub = CollectionsKt.listOf(pairArr);
      MovementKeys[] movementKeysArr = new MovementKeys[]{MovementKeys.REF.getNext(), MovementKeys.REF.get()};
      LISTExtra = CollectionsKt.listOf(movementKeysArr);
   }
}
