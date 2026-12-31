package kuro.neo.pathing.debug;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.rollout.SimulatedTrajectoryFrame;
import kuro.neo.pathing.search.TrajectoryPlan2;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;

public final class ImprovementDiff {
   @NotNull
   public static final ImprovementDiff.Companion REF = new ImprovementDiff.Companion();
   @NotNull
   public final List<List<Vec3d>> list;
   @NotNull
   public final List<List<Vec3d>> listAlt;
   public final int count;
   public static final double VALUE = 0.3;

   public ImprovementDiff(@NotNull List<? extends List<? extends Vec3d>> list, @NotNull List<? extends List<? extends Vec3d>> list2, int i) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(list2, "");
      this.list = (List)list;
      this.listAlt = (List)list2;
      this.count = i;
   }

   @NotNull
   public final List<List<Vec3d>> getListAlt() {
      return this.list;
   }

   @NotNull
   public final List<List<Vec3d>> getList() {
      return this.listAlt;
   }

   public final int getInt() {
      return this.count;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final ImprovementDiff compute(@NotNull TrajectoryPlan2 arg, @NotNull TrajectoryPlan2 arg2) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         List list3 = this.computeList(arg);
         List list4 = this.computeList(arg2);
         int num = 0;

         while (num < list3.size() && num < list4.size() && Intrinsics.areEqual(list3.get(num), list4.get(num))) {
            num++;
         }

         int num2 = RangesKt.coerceAtLeast(num - 1, 0);
         return new ImprovementDiff(
            this.computeList(list3, num2, this.computeLongOpenHashSet(list4, num2)),
            this.computeList(list4, num2, this.computeLongOpenHashSet(list3, num2)),
            arg.getListMain().size() - arg2.getListMain().size()
         );
      }

      public final List<Vec3d> computeList(TrajectoryPlan2 arg) {
         Collection coll = CollectionsKt.listOf(arg.getNext().getVec3d());
         Iterable items = arg.getListMain();
         Collection coll2 = coll;
         boolean list3 = false;
         Iterable list4 = items;
         ArrayList num = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
         boolean num2 = false;

         for (Object obj : list4) {
            SimulatedTrajectoryFrame simulatedTrajectoryFrame = (SimulatedTrajectoryFrame)obj;
            ArrayList list5 = num;
            boolean flag = false;
            list5.add(simulatedTrajectoryFrame.getAlt().getVec3d());
         }

         return CollectionsKt.plus(coll2, num);
      }

      public final LongOpenHashSet computeLongOpenHashSet(List<? extends Vec3d> list, int i) {
         LongOpenHashSet list3 = new LongOpenHashSet();
         int list4 = i;

         for (int num = list.size(); list4 < num; list4++) {
            list3.add(
               this.computeLong(
                  this.computeInt(((Vec3d)list.get(list4)).x), this.computeInt(((Vec3d)list.get(list4)).y), this.computeInt(((Vec3d)list.get(list4)).z)
               )
            );
         }

         return list3;
      }

      public final boolean matches(LongOpenHashSet longOpenHashSet, Vec3d vec3d) {
         int list3 = this.computeInt(vec3d.x);
         int list4 = this.computeInt(vec3d.y);
         int num = this.computeInt(vec3d.z);

         for (int num2 = -1; num2 < 2; num2++) {
            for (int num3 = -1; num3 < 2; num3++) {
               for (int obj = -1; obj < 2; obj++) {
                  if (longOpenHashSet.contains(this.computeLong(list3 + num2, list4 + num3, num + obj))) {
                     return true;
                  }
               }
            }
         }

         return false;
      }

      public final List<List<Vec3d>> computeList(List<? extends Vec3d> list, int i, LongOpenHashSet longOpenHashSet) {
         ArrayList list4 = new ArrayList();
         int num = -1;
         int num2 = i;
         int num3 = list.size();
         if (num2 <= num3) {
            while (true) {
               boolean obj = num2 < list.size() && !this.matches(longOpenHashSet, (Vec3d)list.get(num2));
               if (obj && num < 0) {
                  num = num2;
               }

               if (!obj && num >= 0) {
                  list4.add(CollectionsKt.toList(list.subList(RangesKt.coerceAtLeast(num - 1, i), RangesKt.coerceAtMost(num2 + 1, list.size()))));
                  num = -1;
               }

               if (num2 == num3) {
                  break;
               }

               num2++;
            }
         }

         return list4;
      }

      public final int computeInt(double d) {
         return (int)Math.floor(d / 0.3);
      }

      public final long computeLong(int i, int j, int k) {
         return (i & 2097151L) << 42 | (j & 2097151L) << 21 | k & 2097151L;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
