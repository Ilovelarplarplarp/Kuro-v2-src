package kuro.neo.pathing.world.edit;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Flips {
   @NotNull
   public static final Flips ul = new Flips();
   public static final int um = 6;

   @NotNull
   public final List<BlockPos> computeList(@NotNull CoarseVoxelView arg, int i, int j, int k, @NotNull List<VoxelPos> list, @NotNull int[] is) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(is, "");
      if (!arg.matchesAux(i + is[0], j + is[1], k + is[2], i + is[3], j + is[4], k + is[5])) {
         return CollectionsKt.emptyList();
      }

      LinkedHashSet set = new LinkedHashSet();

      for (VoxelPos voxelPos : list) {
         int num = i + voxelPos.getIntExtra();
         int num2 = j + voxelPos.getIntAlt();
         int num3 = k + voxelPos.getInt();
         DoorToggle doorToggle = arg.computeExtra(num, num2, num3);
         if (doorToggle != null) {
            DoorToggle doorToggle2 = doorToggle;
            set.add(new BlockPos(num, doorToggle2.getIntAlt() < 0 ? num2 + doorToggle2.getIntAlt() : num2, num3));
         }
      }

      Iterable items = set;
      Function1[] fnArr = new Function1[]{item -> computeComparable((BlockPos)item), item -> computeComparableAlt((BlockPos)item), item -> computeComparableNext((BlockPos)item)};
      return CollectionsKt.take(CollectionsKt.sortedWith(items, ComparisonsKt.compareBy(fnArr)), 6);
   }

   @Nullable
   public final <T> Flips.Flipped<T> compute(
      @NotNull CoarseVoxelView arg, @NotNull List<? extends BlockPos> list, boolean bl, @NotNull Function1<? super CoarseVoxelView, ? extends T> function1
   ) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(function1, "");

      for (BlockPos blockPos2 : list) {
         Flips.Flipped flipped = this.compute(arg, CollectionsKt.listOf(blockPos2), function1);
         if (flipped != null) {
            Flips.Flipped flipped2 = flipped;
            boolean flag = false;
            return flipped2;
         }
      }

      if (list.size() >= 2 && bl) {
         int num = 0;

         for (int num2 = list.size(); num < num2; num++) {
            int num3 = num + 1;

            for (int num4 = list.size(); num3 < num4; num3++) {
               BlockPos[] blockPosArr = new BlockPos[]{(BlockPos)list.get(num), (BlockPos)list.get(num3)};
               Flips.Flipped flipped3 = this.compute(arg, CollectionsKt.listOf(blockPosArr), function1);
               if (flipped3 != null) {
                  Flips.Flipped flipped4 = flipped3;
                  boolean flag2 = false;
                  return flipped4;
               }
            }
         }

         return list.size() > 2 ? this.compute(arg, list, function1) : null;
      } else {
         return null;
      }
   }

   public static Flips.Flipped compute(Flips arg, CoarseVoxelView arg2, List list, boolean bl, Function1 function1, int i, Object object) {
      if ((i & 4) != 0) {
         bl = true;
      }

      return arg.compute(arg2, list, bl, function1);
   }

   @NotNull
   public final List<BlockPos> computeList(@NotNull CoarseVoxelView arg, @NotNull Iterable<? extends BlockPos> iterable) {
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(iterable, "");
      LinkedHashSet set = new LinkedHashSet();

      for (BlockPos blockPos2 : iterable) {
         DoorToggle doorToggle = arg.computeExtra(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
         if (doorToggle != null) {
            DoorToggle doorToggle2 = doorToggle;
            set.add(doorToggle2.getIntAlt() < 0 ? blockPos2.up(doorToggle2.getIntAlt()) : blockPos2);
         }
      }

      return CollectionsKt.toList(set);
   }

   public final <T> Flips.Flipped<T> compute(CoarseVoxelView arg, List<? extends BlockPos> list, Function1<? super CoarseVoxelView, ? extends T> function1) {
      Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();
      LinkedHashMap map2 = new LinkedHashMap();

      for (BlockPos blockPos2 : list) {
         DoorToggle doorToggle = arg.computeExtra(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
         if (doorToggle != null) {
            DoorToggle doorToggle2 = doorToggle;
            long2ObjectOpenHashMap.put(blockPos2.asLong(), doorToggle2.getNext());
            map2.put(new VoxelPos(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ()), !doorToggle2.check());
            if (doorToggle2.getIntAlt() != 0) {
               int num = blockPos2.getY() + doorToggle2.getIntAlt();
               doorToggle = arg.computeExtra(blockPos2.getX(), num, blockPos2.getZ());
               if (doorToggle != null) {
                  DoorToggle doorToggle3 = doorToggle;
                  boolean flag = false;
                  long2ObjectOpenHashMap.put(BlockPos.asLong(blockPos2.getX(), num, blockPos2.getZ()), doorToggle3.getNext());
                  map2.put(new VoxelPos(blockPos2.getX(), num, blockPos2.getZ()), !doorToggle3.check());
               }
            }
         }
      }

      if (long2ObjectOpenHashMap.isEmpty()) {
         return null;
      }

      Object obj = function1.invoke(new FlippedView(arg, (Long2ObjectMap<SnapshotBlockPhysics>)long2ObjectOpenHashMap));
      if (obj == null) {
         return null;
      }

      Object obj2 = obj;
      return new Flips.Flipped<>((T)obj2, map2, list.size());
   }

   public static final Comparable computeComparable(BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return blockPos.getY();
   }

   public static final Comparable computeComparableAlt(BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return blockPos.getX();
   }

   public static final Comparable computeComparableNext(BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return blockPos.getZ();
   }

   public static final class Flipped<T> {
      public final T un;
      @NotNull
      public final Map<VoxelPos, Boolean> uo;
      public final int up;

      public Flipped(T object, @NotNull Map<VoxelPos, Boolean> map, int i) {
         super();
         Intrinsics.checkNotNullParameter(map, "");
         this.un = (T)object;
         this.uo = map;
         this.up = i;
      }

      public final T getObject() {
         return this.un;
      }

      @NotNull
      public final Map<VoxelPos, Boolean> getMap() {
         return this.uo;
      }

      public final int getInt() {
         return this.up;
      }
   }
}
