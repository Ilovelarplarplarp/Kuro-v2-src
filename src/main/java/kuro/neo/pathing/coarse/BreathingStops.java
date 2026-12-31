package kuro.neo.pathing.coarse;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.families.DiveMovement;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BreathingStops {
   @NotNull
   public static final BreathingStops REF = new BreathingStops();
   public static final double VALUE = 7.0;
   public static final int COUNT = 24;

   @NotNull
   public final List<Stance> computeList(
      @NotNull CoarseVoxelView arg, @NotNull SimpleMoveLibrary arg2, @NotNull List<Stance> list, int i, int j, @NotNull Set<Pair<Stance, Stance>> set
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(set, "");
      if (list.size() < 2) {
         return CollectionsKt.emptyList();
      }

      int num = 0;
      int num2 = arg2.getAlt().get().getInt_10();
      int num3 = this.computeInt(arg2);
      int num4 = !this.matches(arg, (Stance)list.get(0)) ? num3 : (i >= num2 ? i - num2 : i);
      int num5 = 0;
      int num6 = 1;

      for (int num7 = list.size(); num6 < num7; num6++) {
         Stance stance = (Stance)list.get(num6);
         if (!this.matches(arg, stance)) {
            num = num6;
            num4 = num3;
            num5 = 0;
         } else {
            num5 += this.computeInt((Stance)list.get(num6 - 1), stance);
            if (num5 > num4) {
               Iterable items = (Iterable)RangesKt.until(num6 + 1, list.size());
               boolean flag2 = false;
               Iterator iter = items.iterator();

               Object obj;
               while (true) {
                  if (iter.hasNext()) {
                     Object obj2 = iter.next();
                     int num8 = ((Number)obj2).intValue();
                     boolean flag3 = false;
                     if (REF.matches(arg, (Stance)list.get(num8))) {
                        continue;
                     }

                     obj = obj2;
                     break;
                  }

                  obj = null;
                  break;
               }

               int num9 = (Integer)obj != null ? (Integer)obj : CollectionsKt.getLastIndex(list);
               Pair pair = TuplesKt.to(list.get(num), list.get(num9));
               if (set.contains(pair)) {
                  return CollectionsKt.emptyList();
               }

               List var17_list = this.computeList(arg, arg2, list.subList(num, num9 + 1), num4, j);
               Collection coll;
               if (var17_list.isEmpty()) {
                  flag2 = false;
                  set.add(pair);
                  coll = CollectionsKt.emptyList();
               } else {
                  coll = var17_list;
               }

               return (List<Stance>)coll;
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   public static List computeList(BreathingStops arg, CoarseVoxelView arg2, SimpleMoveLibrary arg3, List list, int i, int j, Set set, int k, Object object) {
      if ((k & 32) != 0) {
         set = new HashSet();
      }

      return arg.computeList(arg2, arg3, list, i, j, set);
   }

   public final boolean matches(@NotNull CoarseVoxelView arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return DiveMovement.REF.matchesSub(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt())
         && !DiveMovement.REF.matchesExtra(arg, arg2.getIntExtra(), arg2.getIntSub(), arg2.getInt());
   }

   public final List<Stance> computeList(CoarseVoxelView arg, SimpleMoveLibrary arg2, List<Stance> list, int i, int j) {
      int num = this.computeInt(arg2);
      Stance stance = (Stance)CollectionsKt.first(list);
      Stance stance2 = (Stance)CollectionsKt.last(list);
      Iterator iter = list.iterator();
      if (!iter.hasNext()) {
         throw new NoSuchElementException();
      }

      Stance stance3 = (Stance)iter.next();
      int num2 = 0;
      int num3 = stance3.getIntExtra();

      while (iter.hasNext()) {
         Stance stance4 = (Stance)iter.next();
         boolean flag2 = false;
         num2 = stance4.getIntExtra();
         if (num3 > num2) {
            num3 = num2;
         }
      }

      int num4 = num3 - 24;
      Iterator iter2 = list.iterator();
      if (!iter2.hasNext()) {
         throw new NoSuchElementException();
      }

      Stance stance5 = (Stance)iter2.next();
      int num5 = 0;
      num2 = stance5.getIntExtra();

      while (iter2.hasNext()) {
         Stance stance6 = (Stance)iter2.next();
         boolean flag3 = false;
         num5 = stance6.getIntExtra();
         if (num2 < num5) {
            num2 = num5;
         }
      }

      int num6 = num2 + 24;
      Iterator iter3 = list.iterator();
      if (!iter3.hasNext()) {
         throw new NoSuchElementException();
      }

      Stance stance7 = (Stance)iter3.next();
      int num7 = 0;
      num5 = stance7.getIntSub();

      while (iter3.hasNext()) {
         Stance stance8 = (Stance)iter3.next();
         boolean flag4 = false;
         num7 = stance8.getIntSub();
         if (num5 > num7) {
            num5 = num7;
         }
      }

      int num8 = num5 - 24;
      Iterator iter4 = list.iterator();
      if (!iter4.hasNext()) {
         throw new NoSuchElementException();
      }

      Stance stance9 = (Stance)iter4.next();
      int num9 = 0;
      num7 = stance9.getIntSub();

      while (iter4.hasNext()) {
         Stance stance10 = (Stance)iter4.next();
         boolean flag5 = false;
         num9 = stance10.getIntSub();
         if (num7 < num9) {
            num7 = num9;
         }
      }

      int num10 = num7 + 24;
      Iterator iter5 = list.iterator();
      if (!iter5.hasNext()) {
         throw new NoSuchElementException();
      }

      Stance stance11 = (Stance)iter5.next();
      int num11 = 0;
      num9 = stance11.getInt();

      while (iter5.hasNext()) {
         Stance stance12 = (Stance)iter5.next();
         boolean flag6 = false;
         num11 = stance12.getInt();
         if (num9 > num11) {
            num9 = num11;
         }
      }

      num2 = num9 - 24;
      Iterator iter6 = list.iterator();
      if (!iter6.hasNext()) {
         throw new NoSuchElementException();
      }

      Stance stance13 = (Stance)iter6.next();
      int num12 = 0;
      num11 = stance13.getInt();

      while (iter6.hasNext()) {
         Stance stance14 = (Stance)iter6.next();
         boolean flag7 = false;
         num12 = stance14.getInt();
         if (num11 < num12) {
            num11 = num12;
         }
      }

      num5 = num11 + 24;
      HashMap map = new HashMap();
      CoarseEdgeCache coarseEdgeCache = new CoarseEdgeCache(arg.getAlt(), arg2, null, 4, null);
      PriorityQueue priorityQueue2 = new PriorityQueue(new BreathingStops$Part());
      apply(map, priorityQueue2, new BreathingStops.Label(stance, 0.0, i, null));
      num12 = 0;
      BreathingStops.Label label = null;

      while (!priorityQueue2.isEmpty() && num12++ < j) {
         BreathingStops.Label label2 = (BreathingStops.Label)priorityQueue2.poll();
         if (!label2.check()) {
            if (Intrinsics.areEqual(label2.getAlt(), stance2)) {
               label = label2;
               break;
            }

            boolean flag8 = this.matches(arg, label2.getAlt());

            for (CoarseEdge coarseEdge : coarseEdgeCache.computeListNext(label2.getAlt())) {
               if (MovementId.REF.getSet().contains(MovementId.compute(coarseEdge.getText()))) {
                  Stance stance15 = coarseEdge.getCore();
                  if (!Intrinsics.areEqual(stance15, stance2)) {
                     int num13 = stance15.getIntExtra();
                     if (num4 <= num13 ? num13 > num6 : true) {
                        continue;
                     }

                     num13 = stance15.getIntSub();
                     if (num8 <= num13 ? num13 > num10 : true) {
                        continue;
                     }

                     num13 = stance15.getInt();
                     if (num2 <= num13 ? num13 > num5 : true) {
                        continue;
                     }
                  }

                  int num14 = this.matches(arg, stance15) ? label2.getInt() - this.computeInt(label2.getAlt(), stance15) : num;
                  if (num14 >= 0) {
                     double dVal = flag8 && num14 == num ? (double)(num - label2.getInt()) / 4 : 0.0;
                     apply(map, priorityQueue2, new BreathingStops.Label(stance15, label2.getDouble() + coarseEdge.getDoubleAlt() + dVal, num14, label2));
                  }
               }
            }
         }
      }

      if (label == null) {
         return CollectionsKt.emptyList();
      }

      BreathingStops.Label label3 = label;
      ArrayList list2 = new ArrayList();

      while (true) {
         list2.add(label3);
         BreathingStops.Label label4 = label3.get();
         if (label4 == null) {
            CollectionsKt.reverse(list2);
            ArrayList list3 = new ArrayList();
            int num15 = 1;

            for (int num16 = CollectionsKt.getLastIndex(list2); num15 < num16; num15++) {
               if (this.matches(arg, ((BreathingStops.Label)list2.get(num15 - 1)).getAlt())
                  && !this.matches(arg, ((BreathingStops.Label)list2.get(num15)).getAlt())) {
                  list3.add(((BreathingStops.Label)list2.get(num15)).getAlt());
               }
            }

            if (list3.isEmpty()) {
               return CollectionsKt.emptyList();
            }

            list3.add(stance2);
            return list3;
         }

         label3 = label4;
      }
   }

   public final int computeInt(Stance arg, Stance arg2) {
      double dVal = arg2.getIntExtra() - arg.getIntExtra();
      double dVal2 = arg2.getIntSub() - arg.getIntSub();
      double dVal3 = arg2.getInt() - arg.getInt();
      return (int)Math.ceil(Math.sqrt(dVal * dVal + dVal2 * dVal2 + dVal3 * dVal3) * 7.0);
   }

   public final int computeInt(SimpleMoveLibrary arg) {
      return 300 - arg.getAlt().get().getInt_10();
   }

   public static final void apply(
      HashMap<Stance, ArrayList<BreathingStops.Label>> hashMap, PriorityQueue<BreathingStops.Label> priorityQueue, BreathingStops.Label arg
   ) {
      Map map = hashMap;
      Stance stance = arg.getAlt();
      boolean flag2 = false;
      Object obj = map.get(stance);
      Object obj2;
      if (obj == null) {
         boolean flag3 = false;
         ArrayList list2 = new ArrayList(2);
         map.put(stance, list2);
         obj2 = list2;
      } else {
         obj2 = obj;
      }

      ArrayList list3 = (ArrayList)obj2;
      ArrayList list4 = list3;
      boolean flag4 = false;
      boolean flag5;
      if (list4 instanceof Collection && list4.isEmpty()) {
         flag5 = false;
      } else {
         Iterator iter = list4.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag5 = false;
               break;
            }

            obj = iter.next();
            BreathingStops.Label label = (BreathingStops.Label)obj;
            boolean flag6 = false;
            if (label.getDouble() <= arg.getDouble() && label.getInt() >= arg.getInt()) {
               flag5 = true;
               break;
            }
         }
      }

      if (!flag5) {
         list3.removeIf(item -> matches(arg, (BreathingStops.Label)item));
         list3.add(arg);
         priorityQueue.add(arg);
      }
   }

   public static final boolean matches(BreathingStops.Label arg, BreathingStops.Label arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      boolean flag2 = arg2.getDouble() >= arg.getDouble() && arg2.getInt() <= arg.getInt();
      boolean flag3 = flag2;
      boolean flag4 = false;
      if (flag3) {
         arg2.apply(true);
      }

      return flag2;
   }

   public static final class Label {
      @NotNull
      public final Stance ref;
      public final double value;
      public final int count;
      @Nullable
      public final BreathingStops.Label refAlt;
      public boolean flag;

      public Label(@NotNull Stance arg, double d, int i, @Nullable BreathingStops.Label arg2) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.ref = arg;
         this.value = d;
         this.count = i;
         this.refAlt = arg2;
      }

      @NotNull
      public final Stance getAlt() {
         return this.ref;
      }

      public final double getDouble() {
         return this.value;
      }

      public final int getInt() {
         return this.count;
      }

      @Nullable
      public final BreathingStops.Label get() {
         return this.refAlt;
      }

      public final boolean check() {
         return this.flag;
      }

      public final void apply(boolean bl) {
         this.flag = bl;
      }
   }
}
