package kuro.neo.pathing.world.store;

import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.world.streaming.SectionRecorder;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.PalettedContainer;
import org.jetbrains.annotations.NotNull;

public final class TerrainRecorder implements SectionRecorder {
   @NotNull
   public final World yp;
   @NotNull
   public final TerrainStore yq;
   @NotNull
   public final ConcurrentLinkedQueue<Long> yr;
   @NotNull
   public final LongOpenHashSet ys;

   public TerrainRecorder(@NotNull World world, @NotNull TerrainStore arg) {
      super();
      Intrinsics.checkNotNullParameter(world, "");
      Intrinsics.checkNotNullParameter(arg, "");
      this.yp = world;
      this.yq = arg;
      this.yr = new ConcurrentLinkedQueue<>();
      this.ys = new LongOpenHashSet();
   }

   @NotNull
   public final TerrainStore get() {
      return this.yq;
   }

   @Override
   public void apply(long l) {
      this.yr.add(l);
   }

   // $VF: Extended synchronized range to monitorexit
   @Override
   public void flush() {
      while (true) {
         Long longObj = this.yr.poll();
         if (longObj == null) {
            return;
         }

         long longVal = longObj;
         int num = this.yp.sectionCoordToIndex(ChunkSectionPos.unpackY(longVal));
         if (0 <= num ? num < this.yp.countVerticalSections() : false) {
            Chunk chunk2 = this.yp.getChunk(ChunkSectionPos.unpackX(longVal), ChunkSectionPos.unpackZ(longVal), ChunkStatus.FULL, false);
            if (chunk2 != null) {
               Chunk chunk3 = chunk2;
               TerrainStore terrainStore = this.yq;
               PalettedContainer palettedContainer = chunk3.getSection(num).getBlockStateContainer().copy();
               Intrinsics.checkNotNullExpressionValue(palettedContainer, "");
               terrainStore.apply(longVal, palettedContainer, System.currentTimeMillis());
               synchronized (this.ys) {
                  boolean flag = false;
                  flag = this.ys.add(longVal);
               }
            }
         }
      }
   }

   // $VF: Extended synchronized range to monitorexit
   @NotNull
   public final long[] getAlt() {
      long[] longValArr;
      synchronized (this.ys) {
         boolean flag = false;
         long[] longValArr2 = this.ys.toLongArray();
         longValArr = longValArr2;
      }

      Intrinsics.checkNotNullExpressionValue(longValArr, "");
      return longValArr;
   }
}
