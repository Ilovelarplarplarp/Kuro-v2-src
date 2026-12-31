package kuro.neo.pathing.actions.families;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.DecisionPrice;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.actions.StanceRules;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.DropProgram;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.launch.LaunchMode;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.launch.LaunchSolver;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.Medium;
import org.jetbrains.annotations.NotNull;

public final class DropMovement implements Movement {
   @NotNull
   public static final DropMovement REF = new DropMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getText_14();
   @NotNull
   public static final List<LaunchMode> LIST;
   public static final int COUNT = 2;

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

      for (Pair pair : StanceRules.REF.getList()) {
         int num = ((Number)pair.component1()).intValue();
         int num2 = ((Number)pair.component2()).intValue();
         int num3 = 2;
         int num4 = simpleMoveOptions.getIntAux();
         if (num3 <= num4) {
            while (true) {
               TemplateSpec templateSpec = REF.compute(num, num2, num3, arg);
               if (templateSpec != null) {
                  TemplateSpec templateSpec2 = templateSpec;
                  boolean flag2 = false;
                  list2.add(templateSpec2);
               }

               if (num3 == num4) {
                  break;
               }

               num3++;
            }
         }

         num3 = 2;
         num4 = simpleMoveOptions.getIntExt();
         if (num3 <= num4) {
            while (true) {
               int num5 = 1;
               int num6 = simpleMoveOptions.getIntAux();
               if (num5 <= num6) {
                  while (true) {
                     if (REF.matches(num3 * num, num3 * num2, num5)) {
                        TemplateSpec templateSpec3 = REF.compute(num3 * num, num3 * num2, num5, arg);
                        if (templateSpec3 != null) {
                           TemplateSpec templateSpec4 = templateSpec3;
                           boolean flag3 = false;
                           list2.add(templateSpec4);
                        }
                     }

                     if (num5 == num6) {
                        break;
                     }

                     num5++;
                  }
               }

               if (num3 == num4) {
                  break;
               }

               num3++;
            }
         }
      }

      if (simpleMoveOptions.check_20()) {
         int num7 = -simpleMoveOptions.getIntExt();
         int num8 = simpleMoveOptions.getIntExt();
         if (num7 <= num8) {
            while (true) {
               int num9 = -simpleMoveOptions.getIntExt();
               int num10 = simpleMoveOptions.getIntExt();
               if (num9 <= num10) {
                  while (true) {
                     if (num7 != 0 && num9 != 0 && (Math.abs(num7) == Math.abs(num9) || simpleMoveOptions.checkExt())) {
                        int num11 = 1;
                        int num12 = simpleMoveOptions.getIntAux();
                        if (num11 <= num12) {
                           while (true) {
                              if (REF.matches(num7, num9, num11)) {
                                 TemplateSpec templateSpec5 = REF.compute(num7, num9, num11, arg);
                                 if (templateSpec5 != null) {
                                    TemplateSpec templateSpec6 = templateSpec5;
                                    boolean flag4 = false;
                                    list2.add(templateSpec6);
                                 }
                              }

                              if (num11 == num12) {
                                 break;
                              }

                              num11++;
                           }
                        }
                     }

                     if (num9 == num10) {
                        break;
                     }

                     num9++;
                  }
               }

               if (num7 == num8) {
                  break;
               }

               num7++;
            }
         }
      }

      return CollectionsKt.build(list);
   }

   public final boolean matches(int i, int j, int k) {
      return Math.max(Math.abs(i), Math.abs(j)) <= 2
         || !LaunchSolver.computeList(
               LaunchSolver.REF,
               new Stance(0, 0, 0),
               new Stance(i, 0, j),
               LIST,
               null,
               null,
               -k - 1.0,
               null,
               false,
               null,
               0.0,
               0.0,
               null,
               null,
               0,
               false,
               32728,
               null
            )
            .isEmpty();
   }

   public final TemplateSpec compute(int i, int j, int k, MovementContext arg) {
      TemplateSpec templateSpec;
      int num = -k;
      String str = this.getText();
      Double dObj = arg.get().computeDoubleAlt(Math.hypot(i, j), k);
      if (dObj != null) {
         templateSpec = new TemplateSpec(
            i,
            num,
            j,
            str,
            dObj,
            CollectionsKt.plus(
               CollectionsKt.plus(
                  CollectionsKt.plus(
                     StanceRules.REF.computeList(i, -k, j, CoarseVoxel.rD.computeIntAlt(-i, -j)),
                     StanceRules.REF.compute(CoarseVoxel.rD.computeIntAlt(i, j), 0)
                  ),
                  StanceRules.REF.computeList(i, 0, j, false)
               ),
               Math.abs(i) > 1 ? StanceRules.REF.computeList(i, -k, j, false) : CollectionsKt.emptyList()
            ),
            new MotionTemplate.ArcSpec(LIST, null, 0, null, false, null, false, 126, null),
            null,
            null,
            null,
            0.0,
            1920,
            null
         );
         return templateSpec;
      } else {
         return null;
      }
   }

   @Override
   public boolean matches(@NotNull CoarseEdge arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getCore().getIntSub() < arg.getSub().getIntSub()
         && !MovementId.REF.getSet().contains(MovementId.compute(arg.getText()))
         && !MovementId.matches(arg.getText(), MovementId.REF.getTextSub())
         && !MovementId.matches(arg.getText(), MovementId.REF.getText_13());
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      LaunchSolution launchSolution = arg.getNext().getExt();
      LaunchSolution launchSolution2 = (LaunchSolution)CollectionsKt.firstOrNull(
         LaunchSolver.computeList(
            LaunchSolver.REF,
            arg.getNext().getSub(),
            arg.getNext().getCore(),
            LIST,
            lm -> computeDoubleAlt(arg, (LaunchMode)lm),
            lm -> computeDouble(arg, (LaunchMode)lm),
            0.0,
            null,
            false,
            null,
            0.0,
            0.0,
            null,
            null,
            0,
            false,
            32736,
            null
         )
      );
      LaunchSolution[] launchSolutionArr = new LaunchSolution[]{launchSolution, launchSolution2};
      Iterable items = CollectionsKt.listOfNotNull(launchSolutionArr);
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         LaunchSolution launchSolution3 = (LaunchSolution)obj;
         boolean flag3 = false;
         if (arg.getSub().getList().contains(launchSolution3.checkAlt())) {
            list.add(obj);
         }
      }

      ArrayList list2 = list;
      flag = false;
      HashSet var7Set = new HashSet();
      list = new ArrayList();

      for (Object obj2 : list2) {
         LaunchSolution launchSolution4 = (LaunchSolution)obj2;
         boolean flag4 = false;
         Pair pair = TuplesKt.to(launchSolution4.getMain(), launchSolution4.checkNext());
         if (var7Set.add(pair)) {
            list.add(obj2);
         }
      }

      Iterable items3 = CollectionsKt.sortedWith(list, LaunchSolution.REF.getComparator());
      flag = false;
      items2 = items3;
      list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items3, 10));
      flag2 = false;

      for (Object obj3 : items2) {
         LaunchSolution launchSolution5 = (LaunchSolution)obj3;
         ArrayList list3 = list;
         boolean flag5 = false;
         list3.add(new TrajectoryDecision.Drop(arg.getNext().getCore(), launchSolution5, false, null, 12, null));
      }

      List list4 = list;
      Stance stance = arg.getNext().getSub();
      if (arg.getMain().compute(stance.getIntExtra(), stance.getIntSub(), stance.getInt()) != Medium.tA) {
         return list4;
      }

      Collection coll = list4;
      Iterable items4 = list4;
      Collection coll2 = coll;
      boolean flag6 = false;
      Iterable items5 = items4;
      ArrayList list5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items4, 10));
      boolean flag7 = false;

      for (Object obj4 : items5) {
         TrajectoryDecision.Drop drop = (TrajectoryDecision.Drop)obj4;
         ArrayList list6 = list5;
         boolean flag8 = false;
         list6.add(TrajectoryDecision.Drop.compute(drop, null, null, true, null, 11, null));
      }

      return CollectionsKt.plus(coll2, list5);
   }

   @NotNull
   @Override
   public DecisionPrice compute(@NotNull TrajectoryDecision arg, @NotNull DecisionContext2 arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      TrajectoryDecision.Drop drop = (TrajectoryDecision.Drop)arg;
      return new DecisionPrice(0.0, DecisionContext.computeDouble(arg2, drop.getNext()), 1, null);
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      Intrinsics.checkNotNull(trajectoryDecision);
      return new DropProgram((TrajectoryDecision.Drop)trajectoryDecision, arg);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.check();
   }

   public static final double computeDoubleAlt(DecisionContext2 arg, LaunchMode arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.getAlt().getDouble();
   }

   public static final double computeDouble(DecisionContext2 arg, LaunchMode arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      return arg.getAlt().getDouble();
   }

   static {
      Iterable items = (Iterable)LaunchMode.getEnumEntries();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         LaunchMode launchMode = (LaunchMode)obj;
         boolean flag3 = false;
         if (launchMode.check()) {
            list.add(obj);
         }
      }

      LIST = list;
   }
}
