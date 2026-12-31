package kuro.neo.pathing.actions.families;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kuro.neo.pathing.actions.CellPredicate;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.actions.StanceRules;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.BounceProgram;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.Via;
import kuro.neo.pathing.launch.BallisticProfile;
import kuro.neo.pathing.launch.BounceSolution;
import kuro.neo.pathing.launch.BounceSolver;
import org.jetbrains.annotations.NotNull;

public final class SlimeBounceMovement implements Movement {
   @NotNull
   public static final SlimeBounceMovement REF = new SlimeBounceMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getTextMain();
   public static final int COUNT = 20;
   @NotNull
   public static final double[] VALUEARRAY;
   @NotNull
   public static final double[] VALUEARRAYAlt;
   public static final int COUNTAlt = 12;
   public static final int COUNTNext = 24;
   public static final int COUNTMain = 2;
   public static final int COUNTSub = 2;
   public static final int COUNTExtra = 12;
   public static final int COUNTCore = 0;
   public static final double VALUE = 0.9375;

   @NotNull
   @Override
   public String getText() {
      return TEXT;
   }

   @NotNull
   @Override
   public List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list = CollectionsKt.createListBuilder();
      List list2 = list;
      boolean flag = false;
      SimpleMoveOptions simpleMoveOptions = arg.getAlt();
      if (simpleMoveOptions.check_22()) {
         int num = 2;
         int num2 = Math.min(simpleMoveOptions.getIntAlt(), 12);
         if (num <= num2) {
            while (true) {
               for (int num3 = -(num - 1); num3 < 1; num3++) {
                  double dVal = BounceSolver.computeClosedFloatingPointRange(BounceSolver.REF, num, num3, 0, 0.0, 12, null) != null ? 0.0 : 0.9375;
                  ClosedFloatingPointRange closedFloatingPointRange = BounceSolver.computeClosedFloatingPointRange(BounceSolver.REF, num, num3, 0, dVal, 4, null);
                  if (closedFloatingPointRange != null) {
                     ClosedFloatingPointRange closedFloatingPointRange2 = closedFloatingPointRange;

                     for (Pair pair : CollectionsKt.plus(StanceRules.REF.getList(), StanceRules.REF.getListAlt())) {
                        int num4 = ((Number)pair.component1()).intValue();
                        int num5 = ((Number)pair.component2()).intValue();
                        double dVal2 = Math.hypot(num4, num5);

                        for (int num6 = 1; num6 < 13; num6++) {
                           double dVal3 = num6 * dVal2;
                           if (closedFloatingPointRange2.contains(dVal3)) {
                              TemplateSpec templateSpec = compute(REF, num6 * num4, num6 * num5, num, num3, arg, 0, dVal, 32, null);
                              if (templateSpec != null) {
                                 TemplateSpec templateSpec2 = templateSpec;
                                 boolean flag2 = false;
                                 list2.add(templateSpec2);
                              }
                           }
                        }
                     }
                  }
               }

               if (num == num2) {
                  break;
               }

               num++;
            }
         }

         num = 2;
         num2 = Math.min(simpleMoveOptions.getIntAlt(), 12);
         if (num <= num2) {
            while (true) {
               for (int num7 = -(num - 1); num7 < 1; num7++) {
                  ClosedFloatingPointRange closedFloatingPointRange3 = BounceSolver.computeClosedFloatingPointRange(BounceSolver.REF, num, num7, 2, 0.0, 8, null);
                  if (closedFloatingPointRange3 != null) {
                     ClosedFloatingPointRange closedFloatingPointRange4 = closedFloatingPointRange3;

                     for (Pair pair2 : CollectionsKt.plus(StanceRules.REF.getList(), StanceRules.REF.getListAlt())) {
                        int num8 = ((Number)pair2.component1()).intValue();
                        int num9 = ((Number)pair2.component2()).intValue();
                        double dVal4 = Math.hypot(num8, num9);

                        for (int num10 = 1; num10 < 25; num10++) {
                           if (closedFloatingPointRange4.contains(num10 * dVal4)) {
                              TemplateSpec templateSpec3 = compute(REF, num10 * num8, num10 * num9, num, num7, arg, 2, 0.0, 64, null);
                              if (templateSpec3 != null) {
                                 TemplateSpec templateSpec4 = templateSpec3;
                                 boolean flag3 = false;
                                 list2.add(templateSpec4);
                              }
                           }
                        }
                     }
                  }
               }

               if (num == num2) {
                  break;
               }

               num++;
            }
         }

         if (simpleMoveOptions.checkExt()) {
            num = 2;
            num2 = Math.min(simpleMoveOptions.getIntAlt(), 12);
            if (num <= num2) {
               while (true) {
                  for (int num11 = -(num - 1); num11 < 1; num11++) {
                     double dVal5 = BounceSolver.computeClosedFloatingPointRange(BounceSolver.REF, num, num11, 0, 0.0, 12, null) != null ? 0.0 : 0.9375;
                     ClosedFloatingPointRange closedFloatingPointRange5 = BounceSolver.computeClosedFloatingPointRange(BounceSolver.REF, num, num11, 0, dVal5, 4, null);
                     if (closedFloatingPointRange5 != null) {
                        ClosedFloatingPointRange closedFloatingPointRange6 = closedFloatingPointRange5;

                        for (int num12 = -12; num12 < 13; num12++) {
                           for (int num13 = -12; num13 < 13; num13++) {
                              if (num12 != 0 && num13 != 0 && Math.abs(num12) != Math.abs(num13) && closedFloatingPointRange6.contains(Math.hypot(num12, num13))) {
                                 TemplateSpec templateSpec5 = compute(REF, num12, num13, num, num11, arg, 0, dVal5, 32, null);
                                 if (templateSpec5 != null) {
                                    TemplateSpec templateSpec6 = templateSpec5;
                                    boolean flag4 = false;
                                    list2.add(templateSpec6);
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (num == num2) {
                     break;
                  }

                  num++;
               }
            }
         }
      }

      return CollectionsKt.build(list);
   }

   public final TemplateSpec compute(int i, int j, int k, int l, MovementContext arg, int m, double d) {
      String str = this.getText();
      Double dObj = arg.get().computeDouble(k, l, Math.hypot(i, j), m, d);
      if (dObj != null) {
         double dVal = dObj;
         List list = StanceRules.computeList(StanceRules.REF, i, l, j, 0, 8, null);
         CellPredicate cellPredicate = CellPredicate.REF.get();
         MotionTemplate.ArcSpec arcSpec = new MotionTemplate.ArcSpec(null, k, m, null, false, null, false, 121, null);
         return new TemplateSpec(i, l, j, str, dVal, list, arcSpec, null, null, cellPredicate, 0.0, 1408, null);
      } else {
         return null;
      }
   }

   public static TemplateSpec compute(SlimeBounceMovement arg, int i, int j, int k, int l, MovementContext arg2, int m, double d, int n, Object object) {
      if ((n & 32) != 0) {
         m = 1;
      }

      if ((n & 64) != 0) {
         d = 0.0;
      }

      return arg.compute(i, j, k, l, arg2, m, d);
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      BounceSolution bounceSolution = arg.getNext().getMain();
      if (bounceSolution == null) {
         return CollectionsKt.emptyList();
      }

      BounceSolution bounceSolution2 = bounceSolution;
      if (!arg.getSub().getList().contains(bounceSolution2.checkAux())) {
         return CollectionsKt.emptyList();
      }

      TrajectoryDecision.Bounce bounce = new TrajectoryDecision.Bounce(arg.getNext().getCore(), bounceSolution2, null, 4, null);
      List list = CollectionsKt.createListBuilder();
      List list2 = list;
      boolean flag = false;
      list2.add(bounce);
      double[] dValArr = VALUEARRAY;
      int num = 0;

      for (int num2 = dValArr.length; num < num2; num++) {
         double dVal = dValArr[num];
         double[] dValArr2 = VALUEARRAYAlt;
         int num3 = 0;

         for (int num4 = dValArr2.length; num3 < num4; num3++) {
            double dVal2 = dValArr2[num3];
            if (dVal != 0.0 || dVal2 != 0.0) {
               Via via = bounceSolution2.getNext();
               Via via2;
               if (via != null) {
                  Via via3 = via;
                  boolean flag2 = false;
                  via2 = REF.compute(
                     via3,
                     arg.getNext().getCore().getIntExtra() - arg.getNext().getSub().getIntExtra(),
                     arg.getNext().getCore().getInt() - arg.getNext().getSub().getInt(),
                     dVal2
                  );
               } else {
                  via2 = null;
               }

               Via via4 = via2;
               if (dVal2 == 0.0 || via4 != null) {
      TrajectoryDecision.Bounce bounce2;
                  Stance stance = arg.getNext().getCore();
                  double dVal3 = bounceSolution2.getDouble() + dVal;
                  Via via5 = via4;
                  if (via4 == null) {
                     via5 = bounceSolution2.getNext();
                  }

                  bounce2 = new TrajectoryDecision.Bounce(
                     stance, BounceSolution.compute(bounceSolution2, false, false, false, 0, 0.0, 0.0, dVal3, null, 0.0, false, via5, 959, null), null, 4, null
                  );
                  list2.add(bounce2);
               }
            }
         }
      }

      List list3 = CollectionsKt.build(list);
      if (!bounceSolution2.check()) {
         return list3;
      }

      BounceSolution bounceSolution3 = BounceSolution.compute(
         bounceSolution2, false, false, false, 0, BallisticProfile.REF.get().computeDoubleMain(bounceSolution2.checkAux()), 0.0, 0.0, null, 0.0, false, null, 1999, null
      );
      return CollectionsKt.plus(CollectionsKt.listOf(new TrajectoryDecision.Bounce(arg.getNext().getCore(), bounceSolution3, null, 4, null)), list3);
   }

   public final Via compute(Via arg, int i, int j, double d) {
      double dVal = Math.hypot(arg.getDoubleNext(), arg.getDoubleAlt());
      if (dVal < 1.0E-9) {
         return null;
      }

      double dVal2 = arg.getDoubleNext() * j - arg.getDoubleAlt() * i;
      if (Math.abs(dVal2) < 1.0E-9) {
         return null;
      }

      double dVal3 = dVal2 > 0.0 ? 1.0 : -1.0;
      return new Via(arg.getDoubleNext() - dVal3 * arg.getDoubleAlt() / dVal * d, arg.getDoubleAlt() + dVal3 * arg.getDoubleNext() / dVal * d);
   }

   @Override
   public double computeDouble(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return ((TrajectoryDecision.Bounce)arg).get().getDoubleMain();
   }

   @Override
   public int computeInt(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return ((TrajectoryDecision.Bounce)arg).get().getInt() + 20;
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      Intrinsics.checkNotNull(trajectoryDecision);
      return new BounceProgram((TrajectoryDecision.Bounce)trajectoryDecision, arg);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!arg.check() || !arg.getAlt().checkNext()) {
         return false;
      }

      if (arg.getAlt().getVec3dNext().y > 0.1) {
         return false;
      }

      Stance stance = arg.getNext().getAlt();
      return arg.get().getIntSub() == stance.getIntSub()
         && Math.abs(arg.get().getIntExtra() - stance.getIntExtra()) <= 1
         && Math.abs(arg.get().getInt() - stance.getInt()) <= 1;
   }

   static {
      double[] dValArr = new double[]{0.0, 0.4, 0.7};
      VALUEARRAY = dValArr;
      dValArr = new double[]{0.0, 0.5};
      VALUEARRAYAlt = dValArr;
   }
}
