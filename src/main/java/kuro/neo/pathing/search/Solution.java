package kuro.neo.pathing.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.physics.BlockUse;
import kuro.neo.pathing.physics.MovementSimulationInput;
import kuro.neo.pathing.physics.MovementSimulationState;
import kuro.neo.pathing.physics.MovementSimulationState2;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.world.snapshot.CellEdit;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public final class Solution {
   @NotNull
   public static final Solution.Companion iA = new Solution.Companion();
   @NotNull
   public final ValueAnchor3 iB;
   @NotNull
   public final List<SimulatedTrajectoryFrame> iC;
   public final int iD;
   public final int iE;
   @NotNull
   public final Lazy lazy;
   @NotNull
   public final Lazy iG;
   public static final int iH = 40;
   @NotNull
   public static final int[] iI;

   public Solution(@NotNull ValueAnchor3 arg, @NotNull List<SimulatedTrajectoryFrame> list, boolean bl) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      this.iB = arg;
      this.iC = list;
      this.iD = this.iB.getIntEx() + MovementSimulationState2.computeIntAlt(this.iB.getAlt(), this.iC);
      this.iE = bl ? iA.computeInt(this.iB, this.iC) : 0;
      this.lazy = LazyKt.lazy(() -> computeList(this));
      this.iG = LazyKt.lazy(() -> computeListAlt(this));
   }

   public Solution(ValueAnchor3 arg, List list, boolean bl, int i, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg, list, ((i & 4) != 0 ? false : bl));
   }

   @NotNull
   public final ValueAnchor3 getAlt() {
      return this.iB;
   }

   @NotNull
   public final List<SimulatedTrajectoryFrame> getList() {
      return this.iC;
   }

   public final int getIntAlt() {
      return this.iD;
   }

   public final int getIntNext() {
      return this.iB.getInt() + this.iC.size();
   }

   public final int getIntMain() {
      return this.iE;
   }

   @NotNull
   public final List<PlanSegment> getListNext() {
      Lazy lazy2 = this.lazy;
      return (List<PlanSegment>)lazy2.getValue();
   }

   @NotNull
   public final List<MovementSimulationInput> getListAlt() {
      Lazy lazy2 = this.iG;
      return (List<MovementSimulationInput>)lazy2.getValue();
   }

   public final int getInt() {
      return this.getIntNext() + this.iE * 40;
   }

   public final boolean matches(@NotNull Solution arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.getInt() < arg.getInt() || this.getInt() == arg.getInt() && this.iD < arg.iD;
   }

   public static final List computeList(Solution arg) {
      return iA.computeList(arg.iB, arg.iC);
   }

   public static final List computeListAlt(Solution arg) {
      Iterable items = arg.getListNext();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list2 = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         PlanSegment planSegment = (PlanSegment)obj;
         boolean flag3 = false;
         Iterable items3 = planSegment.getList();
         CollectionsKt.addAll(list2, items3);
      }

      return list2;
   }

   static {
      int[] numArr = new int[]{0, -1, 1};
      iI = numArr;
   }

   public static final class Companion {
      public Companion() {
      }

      public final int computeInt(ValueAnchor3 arg, List<SimulatedTrajectoryFrame> list) {
         HashMap map = new HashMap();
         HashMap map2 = new HashMap();

         for (CellEdit cellEdit : arg.getListSub()) {
            DoorToggle doorToggle = cellEdit.get().get_11();
            if (doorToggle != null) {
               DoorToggle doorToggle2 = doorToggle;
               long longVal = BlockPos.asLong(cellEdit.getIntNext(), doorToggle2.getIntAlt() < 0 ? cellEdit.getInt() + doorToggle2.getIntAlt() : cellEdit.getInt(), cellEdit.getIntAlt());
               map.putIfAbsent(longVal, !doorToggle2.check());
               map2.put(longVal, doorToggle2.check());
            }
         }

         for (SimulatedTrajectoryFrame simulatedTrajectoryFrame : list) {
            BlockUse blockUse = simulatedTrajectoryFrame.get().getExtra();
            if (blockUse != null) {
               BlockUse blockUse2 = blockUse;
               int[] numArr = Solution.iI;
               boolean flag = false;
               int[] numArr2 = numArr;
               ArrayList obj = new ArrayList(numArr.length);
               boolean flag2 = false;
               int num = 0;

               for (int num2 = numArr2.length; num < num2; num++) {
                  int num3 = numArr2[num];
                  int num4 = num3;
                  ArrayList list2 = obj;
                  boolean flag3 = false;
                  list2.add(BlockPos.asLong(blockUse2.getBlockPos().getX(), blockUse2.getBlockPos().getY() + num4, blockUse2.getBlockPos().getZ()));
               }

               ArrayList obj2 = obj;
               flag = false;
               Iterator iter = obj2.iterator();

               while (true) {
                  Object obj3;
                  if (iter.hasNext()) {
                     Object obj4 = iter.next();
                     long longVal2 = ((Number)obj4).longValue();
                     boolean flag4 = false;
                     if (!map.containsKey(longVal2)) {
                        continue;
                     }

                     obj3 = (Long)obj4;
                  } else {
                     obj3 = null;
                  }

                  obj3 = obj3;
                  long longVal3;
                  if (obj3 != null) {
                     longVal3 = (Long)obj3;
                  } else {
                     long longVal4 = BlockPos.asLong(blockUse2.getBlockPos().getX(), blockUse2.getBlockPos().getY(), blockUse2.getBlockPos().getZ());
                     long longVal5 = longVal4;
                     boolean flag5 = false;
                     map.put(longVal5, !blockUse2.checkAlt());
                     longVal3 = longVal4;
                  }

                  long longVal6 = longVal3;
                  map2.put(longVal6, blockUse2.checkAlt());
                  break;
               }
            }
         }

         Map map3 = map;
         boolean flag6 = false;
         int num5;
         if (map3.isEmpty()) {
            num5 = 0;
         } else {
            int num6 = 0;

            for (Entry mapEntry : (Iterable<Entry>)map3.entrySet()) {
               Entry mapEntry2 = mapEntry;
               boolean flag7 = false;
               long longVal7 = ((Number)mapEntry2.getKey()).longValue();
               boolean flag8 = (Boolean)mapEntry2.getValue();
               if (!Intrinsics.areEqual(map2.get(longVal7), flag8)) {
                  num6++;
               }
            }

            num5 = num6;
         }

         return num5;
      }

      public final List<PlanSegment> computeList(ValueAnchor3 arg, List<SimulatedTrajectoryFrame> list) {
         Collection map2 = arg.computeList(null);
         ArrayList list3 = new ArrayList();
         boolean cellEdit = false;

         for (Object longVal : map2) {
            ValueAnchor3 mapEntry = (ValueAnchor3)longVal;
            ArrayList numArr2 = list3;
            boolean mapEntry2 = false;
            ValueAnchor3 doorToggle = mapEntry.getSub();
            if (doorToggle == null) {
               String numArr = "Required value was null.";
               throw new IllegalStateException(numArr.toString());
            }

            ValueAnchor3 valueAnchor3 = doorToggle;
            TrajectoryDecision flag = mapEntry.getNext();
            numArr2.add(
               flag != null
                  ? new PlanSegment.Move(flag, valueAnchor3.getAlt(), mapEntry.getAlt(), mapEntry.getList(), valueAnchor3.getInt(), mapEntry.getListAlt())
                  : new PlanSegment.Terminal(valueAnchor3.getAlt(), mapEntry.getAlt(), mapEntry.getList(), valueAnchor3.getInt())
            );
         }

         ArrayList map = list3;
         if (!list.isEmpty()) {
            map2 = map;
            MovementSimulationState flag7 = arg.getAlt();
            MovementSimulationState movementSimulationState = ((SimulatedTrajectoryFrame)CollectionsKt.last(list)).getAlt();
            Iterable items = list;
            MovementSimulationState flag2 = movementSimulationState;
            MovementSimulationState obj = flag7;
            cellEdit = false;
            Iterable simulatedTrajectoryFrame = items;
            ArrayList flag6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            boolean blockUse2 = false;

            for (Object longVal6 : simulatedTrajectoryFrame) {
               SimulatedTrajectoryFrame simulatedTrajectoryFrame2 = (SimulatedTrajectoryFrame)longVal6;
               ArrayList num = flag6;
               boolean obj2 = false;
               num.add(simulatedTrajectoryFrame2.get());
            }

            List longVal4 = flag6;
            int num2 = arg.getInt();
            List num3 = longVal4;
            MovementSimulationState num4 = flag2;
            MovementSimulationState flag3 = obj;
            map2.add(new PlanSegment.Terminal(flag3, num4, num3, num2));
         }

         return map;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
