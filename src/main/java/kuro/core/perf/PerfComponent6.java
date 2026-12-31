package kuro.core.perf;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

public final class PerfComponent6 implements BlockView {
   public final int count;
   public final int countAlt;
   public final int countNext;
   public final int countMain;
   public final int countSub;
   public final int countExtra;
   public final int countCore;
   public final int countAux;
   public final BlockState[] blockStateArray;

   public PerfComponent6(int i, int j, int k, int l, int m, int n, int o, int p) {
      this.count = i;
      this.countAlt = j;
      this.countNext = k;
      this.countMain = l;
      this.countSub = m;
      this.countExtra = n;
      this.countCore = o;
      this.countAux = p;
      this.blockStateArray = new BlockState[l * m * n];
   }

   public static PerfComponent6 compute(ClientWorld clientWorld, int i, int j, int k, int l, int m, int n) {
      j = Math.max(j, clientWorld.getBottomY());
      m = Math.min(m, clientWorld.getTopYInclusive());
      PerfComponent6 perfComponent6 = new PerfComponent6(i, j, k, l - i + 1, Math.max(1, m - j + 1), n - k + 1, clientWorld.getBottomY(), clientWorld.getHeight());

      for (int num = i >> 4; num <= l >> 4; num++) {
         for (int num2 = k >> 4; num2 <= n >> 4; num2++) {
            if (clientWorld.getChunkManager().getChunk(num, num2, ChunkStatus.FULL, false) instanceof WorldChunk worldChunk) {
               int num3 = Math.max(i, num << 4);
               int num4 = Math.min(l, (num << 4) + 15);
               int num5 = Math.max(k, num2 << 4);
               int num6 = Math.min(n, (num2 << 4) + 15);

               for (int num7 = j; num7 <= m; num7++) {
                  ChunkSection chunkSection = worldChunk.getSection(worldChunk.getSectionIndex(num7));
                  boolean flag = chunkSection.isEmpty();

                  for (int num8 = num3; num8 <= num4; num8++) {
                     for (int num9 = num5; num9 <= num6; num9++) {
                        perfComponent6.blockStateArray[perfComponent6.computeInt(num8, num7, num9)] = flag
                           ? Blocks.AIR.getDefaultState()
                           : chunkSection.getBlockState(num8 & 15, num7 & 15, num9 & 15);
                     }
                  }
               }
            }
         }
      }

      return perfComponent6;
   }

   public int computeInt(int i, int j, int k) {
      return ((j - this.countAlt) * this.countExtra + (k - this.countNext)) * this.countMain + (i - this.count);
   }

   public boolean matches(BlockPos blockPos) {
      int num = blockPos.getX() - this.count;
      int num2 = blockPos.getY() - this.countAlt;
      int num3 = blockPos.getZ() - this.countNext;
      return num >= 0 && num2 >= 0 && num3 >= 0 && num < this.countMain && num2 < this.countSub && num3 < this.countExtra;
   }

   public boolean matchesAlt(BlockPos blockPos) {
      return this.matches(blockPos) && this.blockStateArray[this.computeInt(blockPos.getX(), blockPos.getY(), blockPos.getZ())] != null;
   }

   public BlockState getBlockState(BlockPos pos) {
      if (!this.matches(pos)) {
         return Blocks.VOID_AIR.getDefaultState();
      }

      BlockState state = this.blockStateArray[this.computeInt(pos.getX(), pos.getY(), pos.getZ())];
      return state == null ? Blocks.VOID_AIR.getDefaultState() : state;
   }

   public FluidState getFluidState(BlockPos pos) {
      return this.getBlockState(pos).getFluidState();
   }

   public BlockEntity getBlockEntity(BlockPos pos) {
      return null;
   }

   public int getHeight() {
      return this.countAux;
   }

   public int getBottomY() {
      return this.countCore;
   }
}
