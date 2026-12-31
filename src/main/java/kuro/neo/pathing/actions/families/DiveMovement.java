package kuro.neo.pathing.actions.families;

import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.BodyState;
import kuro.neo.pathing.actions.CellCondition;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.ProposalContext;
import kuro.neo.pathing.actions.SteeringField;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.DiveProgram;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class DiveMovement implements Movement {
   @NotNull
   public static final DiveMovement REF = new DiveMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getTextAlt();
   @NotNull
   public static final kuro.neo.pathing.actions.CellPredicate REFAlt = new DiveMovement.CellPredicate();
   @NotNull
   public static final ThreadLocal<DiveMovement.AirScratch> THREADLOCAL;
   public static final int COUNT = 20;
   public static final int COUNTAlt = 4096;
   public static final double VALUE = 48.0;
   public static final int COUNTNext = 48;
   public static final int COUNTMain = 3;
   public static final int COUNTSub = 8;
   public static final int COUNTExtra = 140;
   public static final int COUNTCore = 20;
   public static final int COUNTAux = 220;
   public static final int COUNT_8 = 6;
   public static final double VALUEAlt = 30.0;
   public static final int COUNT_9 = 6;
   public static final int COUNT_10 = 12;
   public static final double VALUENext = 0.3;
   public static final double VALUEMain = 0.25;
   @NotNull
   public static final List<Pair<Double, Double>> LIST;
   @NotNull
   public static final int[] COUNTARRAY;
   @NotNull
   public static final int[] COUNTARRAYAlt;
   @NotNull
   public static final int[] COUNTARRAYNext;
   @NotNull
   public static final int[] COUNTARRAYMain;

   @NotNull
   @Override
   public String getText() {
      return TEXT;
   }

   @NotNull
   public final kuro.neo.pathing.actions.CellPredicate get() {
      return REFAlt;
   }

   @NotNull
   @Override
   public List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (arg.getAlt().checkNext() && arg.getAlt().checkEx()) {
         List list2 = CollectionsKt.createListBuilder();
         List list3 = list2;
         boolean flag = false;

         for (int num = -1; num < 2; num++) {
            for (int num2 = -1; num2 < 2; num2++) {
               for (int num3 = -1; num3 < 2; num3++) {
                  if (num != 0 || num2 != 0 || num3 != 0) {
                     kuro.neo.pathing.actions.CellPredicate cellPredicate = num2 > 0 ? kuro.neo.pathing.actions.CellPredicate.REF.getExt() : REFAlt;
                     List list4 = CollectionsKt.createListBuilder();
                     List list5 = list4;
                     boolean flag2 = false;
                     int num4 = Math.min(0, num);
                     int num5 = Math.max(0, num);
                     if (num4 <= num5) {
                        while (true) {
                           int num6 = Math.min(0, num2);
                           int num7 = Math.max(0, num2);
                           if (num6 <= num7) {
                              while (true) {
                                 int num8 = Math.min(0, num3);
                                 int num9 = Math.max(0, num3);
                                 if (num8 <= num9) {
                                    while (true) {
                                       if ((num4 != 0 || num6 != 0 || num8 != 0) && (num4 != num || num6 != num2 || num8 != num3)) {
                                          list5.add(new CellCondition(num4, num6, num8, kuro.neo.pathing.actions.CellPredicate.REF.get_10()));
                                       }

                                       if (num8 == num9) {
                                          break;
                                       }

                                       num8++;
                                    }
                                 }

                                 if (num6 == num7) {
                                    break;
                                 }

                                 num6++;
                              }
                           }

                           if (num4 == num5) {
                              break;
                           }

                           num4++;
                        }
                     }

                     List list6 = CollectionsKt.build(list4);
                     double dVal = Math.sqrt(num * num + num2 * num2 + num3 * num3) * arg.get().getDouble() * 1.0;
                     list3.add(
                        new TemplateSpec(
                           num,
                           num2,
                           num3,
                           REF.getText(),
                           dVal,
                           CollectionsKt.plus(CollectionsKt.listOf(new CellCondition(num, num2, num3, cellPredicate)), list6),
                           null,
                           null,
                           null,
                           kuro.neo.pathing.actions.CellPredicate.REF.getExt(),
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
      } else {
         return CollectionsKt.emptyList();
      }
   }

   @Override
   public boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.matchesSub(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())
         && !this.matchesMain(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())
         && this.matches(arg, arg2, 20);
   }

   public final boolean matchesMain(@NotNull CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.matchesSub(arg, i, j, k) && this.matchesCore(arg, i, j, k) && !this.matches(arg, i, j, k)) {
         int[] numArr = COUNTARRAY;
         boolean flag = false;
         int num = 0;
         int num2 = numArr.length;

         boolean flag2;
         while (true) {
            if (num >= num2) {
               flag2 = true;
               break;
            }

            int num3 = numArr[num];
            int num4 = num3;
            boolean flag3 = false;
            if (REF.matchesAlt(arg, i + COUNTARRAYAlt[num4], j, k + COUNTARRAYMain[num4])) {
               flag2 = false;
               break;
            }

            num++;
         }

         if (flag2) {
            return true;
         }
      }

      return false;
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseVoxel coarseVoxel = arg.computeNext(i, j - 1, k);
      boolean flag = false;
      return coarseVoxel.get() == Medium.tz && coarseVoxel.checkNext();
   }

   public final boolean matchesAlt(CoarseVoxelView arg, int i, int j, int k) {
      CoarseVoxel coarseVoxel = arg.computeNext(i, j, k);
      if (coarseVoxel.get() != Medium.tB) {
         return this.matches(coarseVoxel);
      }

      CoarseVoxel coarseVoxel2 = arg.computeNext(i, j + 1, k);
      return coarseVoxel2.get() != Medium.tB || !this.matchesCore(arg, i, j, k);
   }

   public final boolean matches(@NotNull CoarseVoxel arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.get() != Medium.tB && arg.get() != Medium.tD && (arg.checkEx() || arg.checkMain() || arg.getIntAlt() != 0);
   }

   public final boolean matchesCore(CoarseVoxelView arg, int i, int j, int k) {
      int num = j + 1;

      while (arg.compute(i, num, k) == Medium.tB) {
         num++;
      }

      return arg.computeNext(i, num, k).checkNext();
   }

   @NotNull
   public final Stance compute(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      int num = arg2.getIntSub();

      while (this.matchesMain(arg, arg2.getIntExtra(), num, arg2.getInt())) {
         num++;
      }

      return num == arg2.getIntSub() ? arg2 : new Stance(arg2.getIntExtra(), num, arg2.getInt());
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2, @NotNull Stance arg3) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      return arg3.getIntExtra() == arg2.getIntExtra()
         && arg3.getInt() == arg2.getInt()
         && arg3.getIntSub() >= arg2.getIntSub()
         && arg3.getIntSub() < this.compute(arg, arg2).getIntSub()
         && this.matches(arg, arg2, 20);
   }

   public final boolean matchesSub(@NotNull CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.compute(i, j, k) == Medium.tB && (arg.compute(i, j + 1, k) == Medium.tB || !arg.computeNext(i, j + 1, k).checkNext());
   }

   public final boolean matchesExtra(@NotNull CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (arg.compute(i, j, k) != Medium.tB) {
         return false;
      }

      if (arg.matchesMain(i, j, k)) {
         return true;
      }

      if (arg.compute(i, j + 1, k) != Medium.tB && arg.computeNext(i, j + 1, k).checkNext()) {
         if (arg.compute(i, j - 1, k) != Medium.tB) {
            int[] numArr = COUNTARRAY;
            boolean flag = false;
            int num = 0;
            int num2 = numArr.length;

            boolean flag2;
            while (true) {
               if (num >= num2) {
                  flag2 = true;
                  break;
               }

               int num3 = numArr[num];
               int num4 = num3;
               boolean flag3 = false;
               if (REF.matchesAux(arg, i + COUNTARRAYAlt[num4], j, k + COUNTARRAYMain[num4])) {
                  flag2 = false;
                  break;
               }

               num++;
            }

            if (!flag2) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public final boolean matchesAux(CoarseVoxelView arg, int i, int j, int k) {
      return arg.compute(i, j, k) == Medium.tB && arg.compute(i, j + 1, k) != Medium.tB && !arg.computeNext(i, j + 1, k).checkNext();
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      if (i > 20) {
         String str = "Failed requirement.";
         throw new IllegalArgumentException(str.toString());
      }

      int num = 0;
      if (num <= i) {
         while (true) {
            int num2 = arg2.getIntSub() + num;
            if (this.matchesExtra(arg, arg2.getIntExtra(), num2, arg2.getInt())) {
               return true;
            }

            if (arg.compute(arg2.getIntExtra(), num2, arg2.getInt()) != Medium.tB) {
               break;
            }

            if (num == i) {
               return false;
            }

            if (num == i) {
               break;
            }

            num++;
         }
      }

      DiveMovement.AirScratch airScratch = THREADLOCAL.get();
      short shortVal2 = airScratch.getAlt();
      short[] shortValArr = airScratch.getNext();
      long[] longValArr = airScratch.get();
      longValArr[0] = BlockPos.asLong(arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt());
      shortValArr[airScratch.computeInt(0, 0, 0)] = shortVal2;
      int num3 = 1;
      int num4 = 0;
      int num5 = 1;
      int num6 = 0;
      if (num6 <= i) {
         while (true) {
            int num7 = num5;

            while (num4 < num7) {
               long longVal = longValArr[num4++];
               int num8 = BlockPos.unpackLongX(longVal);
               int num9 = BlockPos.unpackLongY(longVal);
               int num10 = BlockPos.unpackLongZ(longVal);
               if (this.matchesExtra(arg, num8, num9, num10)) {
                  return true;
               }

               if (num3 >= 4096) {
                  return false;
               }

               for (int num11 = 0; num11 < 6; num11++) {
                  int num12 = num8 + COUNTARRAYAlt[num11];
                  int num13 = num9 + COUNTARRAYNext[num11];
                  int num14 = num10 + COUNTARRAYMain[num11];
                  if (arg.compute(num12, num13, num14) != Medium.tB) {
                     if (COUNTARRAYNext[num11] == 0 && this.matchesNext(arg, num12, num13, num14)) {
                        return true;
                     }
                  } else {
                     int num15 = airScratch.computeInt(num12 - arg2.getIntExtra(), num13 - arg2.getIntSub(), num14 - arg2.getInt());
                     if (shortValArr[num15] != shortVal2) {
                        shortValArr[num15] = shortVal2;
                        num3++;
                        longValArr[num5++] = BlockPos.asLong(num12, num13, num14);
                     }
                  }
               }
            }

            if (num5 == num7) {
               return false;
            }

            if (num6 == i) {
               break;
            }

            num6++;
         }
      }

      return false;
   }

   public final boolean matchesNext(CoarseVoxelView arg, int i, int j, int k) {
      if (this.matches(arg.computeNext(i, j, k))) {
         CoarseVoxel coarseVoxel = arg.computeNext(i, j + 1, k);
         boolean flag = false;
         if (coarseVoxel.get() != Medium.tB && coarseVoxel.get() != Medium.tD && coarseVoxel.checkEx()) {
            return true;
         }
      }

      return false;
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Stance stance = arg.getNext().getSub();
      Stance stance2 = arg.getNext().getCore();
      CoarseVoxelView coarseVoxelView = arg.getMain();
      List list2 = arg.get().computeList(stance, stance2, 4);
      Stance stance3 = stance2;
      int num = 2;

      for (int num2 = list2.size(); num < num2; num++) {
         Stance stance4 = (Stance)list2.get(num);
         Stance stance5 = (Stance)list2.get(num - 1);
         if (stance4.getIntExtra() - stance5.getIntExtra() != stance2.getIntExtra() - stance.getIntExtra()
            || stance4.getIntSub() - stance5.getIntSub() != stance2.getIntSub() - stance.getIntSub()
            || stance4.getInt() - stance5.getInt() != stance2.getInt() - stance.getInt()
            || !this.matchesSub(coarseVoxelView, stance4.getIntExtra(), stance4.getIntSub(), stance4.getInt())) {
            break;
         }

         stance3 = stance4;
      }

      num = Math.max(
         Math.abs(stance2.getIntExtra() - stance.getIntExtra()), Math.max(Math.abs(stance2.getIntSub() - stance.getIntSub()), Math.abs(stance2.getInt() - stance.getInt()))
      );
      return CollectionsKt.listOf(
         new TrajectoryDecision.Dive(
            stance2, null, false, false, !this.matchesSub(coarseVoxelView, stance2.getIntExtra(), stance2.getIntSub(), stance2.getInt()), stance3, num, 14, null
         )
      );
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
      if (!arg.getNext().getAlt().checkExtra()) {
         return CollectionsKt.emptyList();
      }

      List list2 = CollectionsKt.drop(arg.getAlt().computeList(arg.getNext().getMain(), coarseEdge2.getCore(), 48), 1);
      TrajectoryDecision[] trajectoryDecisionArr = new TrajectoryDecision[]{this.compute(arg, coarseEdge2, list2), this.compute(arg, list2)};
      return CollectionsKt.listOfNotNull(trajectoryDecisionArr);
   }

   public final TrajectoryDecision compute(ProposalContext arg, CoarseEdge arg2, List<Stance> list) {
      BodyState bodyState = arg.getNext();
      CoarseVoxelView coarseVoxelView = arg.get();
      if (bodyState.getAlt().getIntNext() >= 300) {
         return null;
      }

      int num = 0;
      Stance stance = bodyState.getMain();

      for (Stance stance2 : list) {
         if (!this.matchesSub(coarseVoxelView, stance2.getIntExtra(), stance2.getIntSub(), stance2.getInt())
            || coarseVoxelView.matchesMain(stance2.getIntExtra(), stance2.getIntSub(), stance2.getInt())) {
            break;
         }

         int[] numArr = new int[]{Math.abs(stance2.getIntSub() - stance.getIntSub()), Math.abs(stance2.getInt() - stance.getInt()), 1};
         num += ComparisonsKt.maxOf(Math.abs(stance2.getIntExtra() - stance.getIntExtra()), numArr);
         stance = stance2;
      }

      if (bodyState.getAlt().getIntNext() >= arg.getMain().getIntAlt() + num * 8) {
         return null;
      }

      Stance stance3 = bodyState.getMain();
      if (this.matchesExtra(coarseVoxelView, stance3.getIntExtra(), stance3.getIntSub(), stance3.getInt())) {
         return MovementId.matches(arg2.getText(), this.getText())
            ? new TrajectoryDecision.Dive(arg2.getCore(), null, true, false, false, null, 0, 122, null)
            : null;
      }

      Stance stance4 = this.compute(coarseVoxelView, arg.getAlt(), stance3);
      if (stance4 == null) {
         return null;
      }

      Stance stance5 = stance4;
      return new TrajectoryDecision.Dive(stance5, null, true, true, false, null, 0, 114, null);
   }

   public final TrajectoryDecision compute(ProposalContext arg, List<Stance> list) {
      CoarseVoxelView coarseVoxelView = arg.get();
      Stance stance = arg.getNext().getMain();
      Stance stance2 = stance;
      boolean flag = false;
      Stance stance3 = null;
      Iterator iter = list.iterator();
      int num = 0;

      while (iter.hasNext()) {
         int num2 = num++;
         Stance stance4 = (Stance)iter.next();
         if (num2 >= 12 || coarseVoxelView.compute(stance4.getIntExtra(), stance4.getIntSub(), stance4.getInt()) != Medium.tB) {
            break;
         }

         if (stance4.getIntExtra() == stance2.getIntExtra() && stance4.getInt() == stance2.getInt() && Math.abs(stance4.getIntSub() - stance2.getIntSub()) > 1) {
            flag = true;
         }

         if (flag && num2 > 0 && this.matches(coarseVoxelView, arg.getNext().getAlt().getVec3d(), stance4)) {
            stance3 = stance4;
         }

         stance2 = stance4;
      }

      if (stance3 == null) {
         return null;
      }

      Stance stance5 = stance3;
      num = Math.max(
         Math.abs(stance5.getIntExtra() - stance.getIntExtra()), Math.max(Math.abs(stance5.getIntSub() - stance.getIntSub()), Math.abs(stance5.getInt() - stance.getInt()))
      );
      return new TrajectoryDecision.Dive(
         stance5, null, false, false, !this.matchesSub(coarseVoxelView, stance5.getIntExtra(), stance5.getIntSub(), stance5.getInt()), stance5, num, 14, null
      );
   }

   public final boolean matches(CoarseVoxelView arg, Vec3d vec3d, Stance arg2) {
      double dVal = vec3d.y + 0.3;
      double dVal2 = arg2.getIntExtra() + 0.5;
      double dVal3 = arg2.getIntSub() + 0.3;
      double dVal4 = arg2.getInt() + 0.5;
      int num = RangesKt.coerceAtLeast(
         (int)Math.ceil(Math.max(Math.abs(dVal2 - vec3d.x), Math.max(Math.abs(dVal3 - dVal), Math.abs(dVal4 - vec3d.z))) / 0.25), 1
      );
      int num2 = 0;
      if (num2 <= num) {
         while (true) {
            double dVal5 = (double)num2 / num;
            double dVal6 = vec3d.x + (dVal2 - vec3d.x) * dVal5;
            int num3 = (int)Math.floor(dVal + (dVal3 - dVal) * dVal5);
            double dVal7 = vec3d.z + (dVal4 - vec3d.z) * dVal5;

            for (Pair pair : LIST) {
               if (arg.compute(
                     (int)Math.floor(dVal6 + ((Number)pair.getFirst()).doubleValue()),
                     num3,
                     (int)Math.floor(dVal7 + ((Number)pair.getSecond()).doubleValue())
                  )
                  != Medium.tB) {
                  return false;
               }
            }

            if (num2 == num) {
               break;
            }

            num2++;
         }
      }

      return true;
   }

   public final Stance compute(CoarseVoxelView arg, SteeringField arg2, Stance arg3) {
      double dVal = arg2.computeDouble(arg3) + 30.0;
      if (!(Math.abs(dVal) <= Double.MAX_VALUE)) {
         return null;
      }

      LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
      LongArrayFIFOQueue longArrayFIFOQueue = null;
      longArrayFIFOQueue = new LongArrayFIFOQueue();
      longArrayFIFOQueue.enqueue(BlockPos.asLong(arg3.getIntExtra(), arg3.getIntSub(), arg3.getInt()));
      longOpenHashSet.add(BlockPos.asLong(arg3.getIntExtra(), arg3.getIntSub(), arg3.getInt()));
      byte byteVal = 6;

      for (int num = 0; num < byteVal; num++) {
         boolean flag = false;
         LongArrayFIFOQueue longArrayFIFOQueue2 = new LongArrayFIFOQueue();

         while (!longArrayFIFOQueue.isEmpty()) {
            long longVal = longArrayFIFOQueue.dequeueLong();
            int num2 = BlockPos.unpackLongX(longVal);
            int num3 = BlockPos.unpackLongY(longVal);
            int num4 = BlockPos.unpackLongZ(longVal);

            for (int num5 = 0; num5 < 6; num5++) {
               int num6 = num2 + COUNTARRAYAlt[num5];
               int num7 = num3 + COUNTARRAYNext[num5];
               int num8 = num4 + COUNTARRAYMain[num5];
               if (arg.compute(num6, num7, num8) == Medium.tB && longOpenHashSet.add(BlockPos.asLong(num6, num7, num8))) {
                  Stance stance = new Stance(num6, num7, num8);
                  if (REF.matchesExtra(arg, num6, num7, num8) && arg2.matches(stance) && arg2.computeDouble(stance) <= dVal) {
                     return stance;
                  }

                  longArrayFIFOQueue2.enqueue(BlockPos.asLong(num6, num7, num8));
               }
            }
         }

         longArrayFIFOQueue = longArrayFIFOQueue2;
      }

      return null;
   }

   @Override
   public int computeInt(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision.Dive dive = arg instanceof TrajectoryDecision.Dive ? (TrajectoryDecision.Dive)arg : null;
      if ((arg instanceof TrajectoryDecision.Dive ? (TrajectoryDecision.Dive)arg : null) == null) {
         return 0;
      }

      TrajectoryDecision.Dive dive2 = dive;
      return dive2.checkCore() ? 220 : (dive2.check() ? 140 : dive2.getIntAlt() * 6);
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      Intrinsics.checkNotNull(trajectoryDecision);
      return new DiveProgram((TrajectoryDecision.Dive)trajectoryDecision, arg);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return !Intrinsics.areEqual(arg.get(), arg.getSub().getMain())
         && this.matchesAlt(arg)
         && (arg.getAlt().checkExtra() || arg.getAlt().checkNext() && Intrinsics.areEqual(arg.get(), arg.getNext().getAlt()))
         && Math.abs(arg.get().getIntExtra() - arg.getNext().getAlt().getIntExtra()) <= 1
         && Math.abs(arg.get().getIntSub() - arg.getNext().getAlt().getIntSub()) <= 1
         && Math.abs(arg.get().getInt() - arg.getNext().getAlt().getInt()) <= 1;
   }

   public final boolean matchesAlt(CompletionContext arg) {
      TrajectoryDecision trajectoryDecision = arg.getNext();
      TrajectoryDecision.Dive dive = trajectoryDecision instanceof TrajectoryDecision.Dive ? (TrajectoryDecision.Dive)trajectoryDecision : null;
      if ((trajectoryDecision instanceof TrajectoryDecision.Dive ? (TrajectoryDecision.Dive)trajectoryDecision : null) == null) {
         return true;
      }

      TrajectoryDecision.Dive dive2 = dive;
      return dive2.checkCore() ? arg.getAlt().getIntNext() >= 300 : !dive2.check() || arg.getAlt().getIntNext() >= 280;
   }

   @Override
   public boolean check() {
      return true;
   }

   @Override
   public double computeDouble(@NotNull TrajectoryDecision arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return 48.0;
   }

   public static final DiveMovement.AirScratch getAlt() {
      return new DiveMovement.AirScratch();
   }

   static {
      ThreadLocal threadLocal = ThreadLocal.withInitial(DiveMovement::getAlt);
      Intrinsics.checkNotNullExpressionValue(threadLocal, "");
      THREADLOCAL = threadLocal;
      Pair[] pairArr = new Pair[]{TuplesKt.to(-0.3, -0.3), TuplesKt.to(-0.3, 0.3), TuplesKt.to(0.3, -0.3), TuplesKt.to(0.3, 0.3)};
      LIST = CollectionsKt.listOf(pairArr);
      int[] numArr = new int[]{0, 1, 4, 5};
      COUNTARRAY = numArr;
      int[] numArr2 = new int[]{1, -1, 0, 0, 0, 0};
      COUNTARRAYAlt = numArr2;
      int[] numArr3 = new int[]{0, 0, 1, -1, 0, 0};
      COUNTARRAYNext = numArr3;
      int[] numArr4 = new int[]{0, 0, 0, 0, 1, -1};
      COUNTARRAYMain = numArr4;
   }

   public static final class AirScratch {
      @NotNull
      public static final DiveMovement.AirScratch.Companion REF = new DiveMovement.AirScratch.Companion();
      @NotNull
      public final short[] shortValArray = new short[79507];
      @NotNull
      public final long[] longValArray = new long[4102];
      public short shortVal;
      @Deprecated
      public static final int COUNT = 21;
      @Deprecated
      public static final int COUNTAlt = 43;

      @NotNull
      public final short[] getNext() {
         return this.shortValArray;
      }

      @NotNull
      public final long[] get() {
         return this.longValArray;
      }

      public final short getAlt() {
         if (this.shortVal == 32767) {
            java.util.Arrays.fill(this.shortValArray, (short)0);
            this.shortVal = 0;
         }

         short shortVal2 = this.shortVal;
         this.shortVal = (short)(shortVal2 + 1);
         return this.shortVal;
      }

      public final int computeInt(int i, int j, int k) {
         return ((i + 21) * 43 + j + 21) * 43 + k + 21;
      }

      public static final class Companion {
         public Companion() {
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }

   public static final class CellPredicate implements kuro.neo.pathing.actions.CellPredicate {
      public final List<VoxelPos> list = CollectionsKt.listOf(new VoxelPos(0, 1, 0));

      @Override
      public boolean matches(CoarseVoxelView arg, int i, int j, int k) {
         Intrinsics.checkNotNullParameter(arg, "");
         return DiveMovement.REF.matchesSub(arg, i, j, k);
      }

      @Override
      public List<VoxelPos> getList() {
         return this.list;
      }
   }
}
