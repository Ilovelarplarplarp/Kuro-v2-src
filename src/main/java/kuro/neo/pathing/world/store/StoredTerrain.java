package kuro.neo.pathing.world.store;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.snapshot.BlockPhysicsTable;
import kuro.neo.pathing.world.snapshot.HazardRules;
import kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection;
import kuro.neo.pathing.world.snapshot.SectionDerivation;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.chunk.PalettedContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StoredTerrain implements BlockView {
   @NotNull
   public static final StoredTerrain.Companion yl = new StoredTerrain.Companion();
   @NotNull
   public final Long2ObjectOpenHashMap<PalettedContainer<BlockState>> ym;
   public final int yn;
   public final int yo;

   public StoredTerrain(@NotNull Long2ObjectOpenHashMap<PalettedContainer<BlockState>> long2ObjectOpenHashMap, int i, int j) {
      super();
      Intrinsics.checkNotNullParameter(long2ObjectOpenHashMap, "");
      this.ym = long2ObjectOpenHashMap;
      this.yn = i;
      this.yo = j;
   }

   @NotNull
   public BlockState getBlockState(@NotNull BlockPos pos) {
      Intrinsics.checkNotNullParameter(pos, "");
      PalettedContainer palettedContainer = (PalettedContainer)this.ym.get(ChunkSectionPos.toLong(pos));
      if (palettedContainer != null) {
         BlockState state = (BlockState)palettedContainer.get(pos.getX() & 15, pos.getY() & 15, pos.getZ() & 15);
         if (state != null) {
            return state;
         }
      }

      BlockState state2 = Blocks.AIR.getDefaultState();
      Intrinsics.checkNotNullExpressionValue(state2, "");
      return state2;
   }

   @NotNull
   public FluidState getFluidState(@NotNull BlockPos pos) {
      Intrinsics.checkNotNullParameter(pos, "");
      FluidState fluidState = this.getBlockState(pos).getFluidState();
      Intrinsics.checkNotNullExpressionValue(fluidState, "");
      return fluidState;
   }

   @Nullable
   public BlockEntity getBlockEntity(@NotNull BlockPos pos) {
      Intrinsics.checkNotNullParameter(pos, "");
      return null;
   }

   public int getHeight() {
      return this.yo - this.yn + 1;
   }

   public int getBottomY() {
      return this.yn;
   }

   @NotNull
   public final Map<Long, ImmutableSnapshotSection> computeMap(@NotNull HazardRules arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      BlockPhysicsTable blockPhysicsTable = BlockPhysicsTable.uF.compute(arg);
      HashMap map = new HashMap(this.ym.size());
      ObjectIterator objectIterator = this.ym.long2ObjectEntrySet().iterator();
      Intrinsics.checkNotNullExpressionValue(objectIterator, "");
      ObjectIterator objectIterator2 = objectIterator;

      while (objectIterator2.hasNext()) {
         Entry mapEntry = (Entry)objectIterator2.next();
         long longVal = mapEntry.getLongKey();
         int num = ChunkSectionPos.unpackX(longVal) << 4;
         int num2 = ChunkSectionPos.unpackY(longVal) << 4;
         int num3 = ChunkSectionPos.unpackZ(longVal) << 4;
         Map map2 = map;
         Long longObj = longVal;
         SectionDerivation sectionDerivation = SectionDerivation.vI;
         Object obj = mapEntry.getValue();
         Intrinsics.checkNotNullExpressionValue(obj, "");
         ImmutableSnapshotSection immutableSnapshotSection = sectionDerivation.compute((PalettedContainer<BlockState>)obj, blockPhysicsTable, num, num2, num3, this);
         map2.put(longObj, immutableSnapshotSection);
      }

      return map;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final StoredTerrain compute(@NotNull Path path, @NotNull long[] ls, long l, int i, int j) {
         Intrinsics.checkNotNullParameter(path, "");
         Intrinsics.checkNotNullParameter(ls, "");
         return new StoredTerrain(new Long2ObjectOpenHashMap(TerrainStore.yt.computeMap(path, ls, l)), i, j);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
