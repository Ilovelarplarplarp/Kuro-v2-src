package kuro.neo.pathing.find;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.PalettedContainer;
import org.jetbrains.annotations.NotNull;

public final class LoadedBlocks {
   @NotNull
   public static final LoadedBlocks REF = new LoadedBlocks();

   public final void apply(@NotNull World world, @NotNull Vec3d vec3d, int i, @NotNull BlockQuery arg, @NotNull NearestBlocks arg2) {
      Intrinsics.checkNotNullParameter(world, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      int num = MathHelper.floor(vec3d.x) >> 4;
      int num2 = MathHelper.floor(vec3d.z) >> 4;
      int num3 = world.getBottomY();
      int num4 = world.getBottomY() + world.getHeight() - 1;
      Mutable mutPos = new Mutable();
      Function3 function3 = (x, y, z) -> matches(world, mutPos, (Integer)x, (Integer)y, (Integer)z);
      ArrayList list = new ArrayList();
      int num5 = num - i;
      int num6 = num + i;
      if (num5 <= num6) {
         while (true) {
            int num7 = num2 - i;
            int num8 = num2 + i;
            if (num7 <= num8) {
               while (true) {
                  if (world.getChunkManager().isChunkLoaded(num5, num7)) {
                     double dVal = arg2.computeDouble(num5 << 4, num3, num7 << 4, (num5 << 4) + 15, num4, (num7 << 4) + 15);
                     list.add(TuplesKt.to(ChunkSectionPos.asLong(num5, 0, num7), dVal));
                  }

                  if (num7 == num8) {
                     break;
                  }

                  num7++;
               }
            }

            if (num5 == num6) {
               break;
            }

            num5++;
         }
      }

      List list2 = list;
      boolean flag = false;
      if (list2.size() > 1) {
         CollectionsKt.sortWith(list2, new LoadedBlocks$Part());
      }

      Iterator iter = list.iterator();
      Intrinsics.checkNotNullExpressionValue(iter, "");

      while (iter.hasNext()) {
         Pair pair = (Pair)iter.next();
         Intrinsics.checkNotNullExpressionValue(pair, "");
         Pair pair2 = pair;
         long longVal = ((Number)pair2.component1()).longValue();
         double dVal2 = ((Number)pair2.component2()).doubleValue();
         if (dVal2 >= arg2.getDouble()) {
            break;
         }

         int num9 = ChunkSectionPos.unpackX(longVal);
         int num10 = ChunkSectionPos.unpackZ(longVal);
         Chunk chunk2 = world.getChunkManager().getChunk(num9, num10, ChunkStatus.FULL, false);
         if (chunk2 != null) {
            Chunk chunk3 = chunk2;
            ChunkSection[] chunkSectionArr = chunk3.getSectionArray();
            Intrinsics.checkNotNullExpressionValue(chunkSectionArr, "");
            ChunkSection[] chunkSectionArr2 = chunkSectionArr;
            int num11 = 0;

            for (int num12 = chunkSectionArr2.length; num11 < num12; num11++) {
               int num13 = num11;
               ChunkSection chunkSection = chunkSectionArr2[num11];
               Intrinsics.checkNotNull(chunkSection);
               ChunkSection chunkSection2 = chunkSection;
               long longVal2 = ChunkSectionPos.asLong(num9, world.sectionIndexToCoord(num13), num10);
               PalettedContainer palettedContainer = chunkSection2.getBlockStateContainer();
               Intrinsics.checkNotNullExpressionValue(palettedContainer, "");
               arg2.apply(longVal2, palettedContainer, arg, BlockSource.REF, function3);
            }
         }
      }
   }

   public static final boolean matches(World world, Mutable mutable, int i, int j, int k) {
      return !world.isChunkLoaded(i >> 4, k >> 4) || !world.getBlockState((BlockPos)mutable.set(i, j, k)).isFullCube((BlockView)world, (BlockPos)mutable);
   }
}
