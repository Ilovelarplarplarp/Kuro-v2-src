package kuro.neo.pathing.find;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.PalettedContainer;
import org.jetbrains.annotations.NotNull;

public final class NearestBlocks {
   @NotNull
   public static final NearestBlocks.Companion REF = new NearestBlocks.Companion();
   @NotNull
   public final Vec3d vec3d;
   public final int count;
   @NotNull
   public final Set<BlockPos> set;
   @NotNull
   public final PriorityQueue<FoundBlock> priorityQueue;
   @NotNull
   public final HashSet<BlockPos> setAlt;
   @NotNull
   public static final List<Triple<Integer, Integer, Integer>> LIST;

   public NearestBlocks(@NotNull Vec3d vec3d, int i, @NotNull Set<? extends BlockPos> set) {
      super();
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(set, "");
      this.vec3d = vec3d;
      this.count = i;
      this.set = (Set<BlockPos>)set;
      this.priorityQueue = new PriorityQueue<>(new NearestBlocks$Part2<>());
      this.setAlt = new HashSet<>();
   }

   public final double getDouble() {
      return this.priorityQueue.size() < this.count ? Double.POSITIVE_INFINITY : this.priorityQueue.peek().getDouble();
   }

   public final void apply(
      int i, int j, int k, @NotNull BlockSource arg, @NotNull Function3<? super Integer, ? super Integer, ? super Integer, Boolean> function3
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(function3, "");
      double dVal = this.computeDouble(i + 0.5, j + 0.5, k + 0.5);
      if (!(dVal >= this.getDouble())) {
         BlockPos blockPos = new BlockPos(i, j, k);
         if (!this.set.contains(blockPos) && !this.setAlt.contains(blockPos)) {
            List<Triple<Integer, Integer, Integer>> list = LIST;
            boolean flag = false;
            boolean flag2;
            if (list instanceof Collection && ((Collection)list).isEmpty()) {
               flag2 = false;
            } else {
               Iterator iter = list.iterator();

               while (true) {
                  if (!iter.hasNext()) {
                     flag2 = false;
                     break;
                  }

                  Object obj = iter.next();
                  Triple triple = (Triple)obj;
                  boolean flag3 = false;
                  int num = ((Number)triple.component1()).intValue();
                  int num2 = ((Number)triple.component2()).intValue();
                  int num3 = ((Number)triple.component3()).intValue();
                  if ((Boolean)function3.invoke(i + num, j + num2, k + num3)) {
                     flag2 = true;
                     break;
                  }
               }
            }

            if (flag2) {
               this.setAlt.add(blockPos);
               this.priorityQueue.add(new FoundBlock(blockPos, arg, dVal));
               if (this.priorityQueue.size() > this.count) {
                  this.setAlt.remove(this.priorityQueue.poll().getBlockPos());
               }

               return;
            }
         }
      }
   }

   @NotNull
   public final List<FoundBlock> getList() {
      Iterable items = this.priorityQueue;
      boolean flag = false;
      return CollectionsKt.sortedWith(items, new NearestBlocks$Part());
   }

   public final void apply(
      long l,
      @NotNull PalettedContainer<BlockState> palettedContainer,
      @NotNull BlockQuery arg,
      @NotNull BlockSource arg2,
      @NotNull Function3<? super Integer, ? super Integer, ? super Integer, Boolean> function3
   ) {
      Intrinsics.checkNotNullParameter(palettedContainer, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(function3, "");
      int num = ChunkSectionPos.unpackX(l) << 4;
      int num2 = ChunkSectionPos.unpackY(l) << 4;
      int num3 = ChunkSectionPos.unpackZ(l) << 4;
      if (!(this.computeDouble(num, num2, num3, num + 15, num2 + 15, num3 + 15) >= this.getDouble())) {
         if (palettedContainer.hasAny(st -> matches(arg, (BlockState)st))) {
            for (int num4 = 0; num4 < 16; num4++) {
               for (int num5 = 0; num5 < 16; num5++) {
                  for (int num6 = 0; num6 < 16; num6++) {
                     Object obj = palettedContainer.get(num6, num4, num5);
                     Intrinsics.checkNotNullExpressionValue(obj, "");
                     if (arg.matches((BlockState)obj)) {
                        this.apply(num + num6, num2 + num4, num3 + num5, arg2, function3);
                     }
                  }
               }
            }
         }
      }
   }

   public final double computeDouble(int i, int j, int k, int l, int m, int n) {
      return this.computeDouble(
         RangesKt.coerceIn(this.vec3d.x, i + 0.5, l + 0.5),
         RangesKt.coerceIn(this.vec3d.y, j + 0.5, m + 0.5),
         RangesKt.coerceIn(this.vec3d.z, k + 0.5, n + 0.5)
      );
   }

   public final double computeDouble(double d, double e, double f) {
      double dVal = d - this.vec3d.x;
      double dVal2 = e - this.vec3d.y;
      double dVal3 = f - this.vec3d.z;
      return dVal * dVal + dVal2 * dVal2 + dVal3 * dVal3;
   }

   public static final boolean matches(BlockQuery arg, BlockState blockState) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(blockState, "");
      return arg.matches(blockState);
   }

   static {
      Triple[] tripleArr = new Triple[]{
         new Triple(1, 0, 0), new Triple(-1, 0, 0), new Triple(0, 1, 0), new Triple(0, -1, 0), new Triple(0, 0, 1), new Triple(0, 0, -1)
      };
      LIST = CollectionsKt.listOf(tripleArr);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final List<Triple<Integer, Integer, Integer>> getList() {
         return NearestBlocks.LIST;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
