package kuro.neo.pathing.coarse;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxelView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SwitchableValueField implements ValueField {
   @Nullable
   public long[] longValArray;
   @NotNull
   public volatile CoarseValueField ref;

   @Override
   public List<Stance> computeList(Stance arg, Stance arg2, int i) {
      return this.computeListAlt(arg, arg2, i);
   }

   public SwitchableValueField(@NotNull CoarseValueField arg) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      this.ref = arg;
   }

   @NotNull
   public final CoarseValueField getAlt() {
      return this.ref;
   }

   public final void apply(@NotNull CoarseValueField arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.ref = arg;
      if (this.longValArray != null) {
         long[] longValArr = this.longValArray;
         boolean flag = false;
         arg.apply(longValArr);
      }
   }

   @NotNull
   @Override
   public CoarseVoxelView get() {
      return this.ref.get();
   }

   @Override
   public void update() {
      this.ref.update();
   }

   @Override
   public double computeDoubleAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref.computeDoubleAlt(arg);
   }

   @Override
   public double computeDouble(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref.computeDouble(arg);
   }

   @Override
   public double computeDouble(@NotNull Stance arg, @NotNull SpeedClass arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.ref.computeDouble(arg, arg2);
   }

   @Override
   public boolean matches(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref.matches(arg);
   }

   @Override
   public boolean matchesAlt(@NotNull Stance arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref.matchesAlt(arg);
   }

   @NotNull
   @Override
   public List<CoarseEdge> computeList(@NotNull Stance arg, int i, double d) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref.computeList(arg, i, d);
   }

   @NotNull
   public List<Stance> computeListAlt(@NotNull Stance arg, @Nullable Stance arg2, int i) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref.computeListAlt(arg, arg2, i);
   }

   @Override
   public boolean matches(@NotNull List<Stance> list) {
      Intrinsics.checkNotNullParameter(list, "");
      return this.ref.matches(list);
   }

   @Nullable
   @Override
   public CoarseEdge compute(@NotNull Stance arg, @NotNull Stance arg2) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      return this.ref.compute(arg, arg2);
   }

   @Nullable
   @Override
   public CoarseEdge compute(@NotNull CoarseEdge arg, @NotNull CoarseVoxelView arg2, @NotNull Set<VoxelPos> set) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(set, "");
      return this.ref.compute(arg, arg2, set);
   }

   @NotNull
   @Override
   public List<VoxelPos> computeList(@NotNull CoarseEdge arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return this.ref.computeList(arg);
   }

   @Override
   public void apply(@NotNull long[] ls) {
      Intrinsics.checkNotNullParameter(ls, "");
      this.longValArray = ls;
      this.ref.apply(ls);
   }
}
