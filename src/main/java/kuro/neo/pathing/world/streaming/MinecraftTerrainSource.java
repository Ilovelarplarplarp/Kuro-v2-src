package kuro.neo.pathing.world.streaming;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.world.snapshot.BlockPhysicsTable;
import kuro.neo.pathing.world.snapshot.ImmutableSnapshotSection;
import kuro.neo.pathing.world.snapshot.SectionDerivation;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import kuro.util.rotation.RotationComponent3;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.BlockView;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.Palette;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.WorldChunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftTerrainSource implements TerrainSource {
   @NotNull
   public static final MinecraftTerrainSource.Companion zj = new MinecraftTerrainSource.Companion();
   @NotNull
   public final ClientWorld zk;
   @NotNull
   public final ClientPlayerEntity zl;
   public final boolean zm;
   public final int zn;
   public final int zo;
   @NotNull
   public final ClientChunkManager zp;
   public final int zq;
   @NotNull
   public final MinecraftTerrainSource.LiveBlockView zr;
   @NotNull
   public final EntityObstacles zs;
   @NotNull
   public final LongOpenHashSet zt;
   @NotNull
   public volatile Long2ObjectOpenHashMap<ChunkSection[]> zu;
   @NotNull
   public final LongLinkedOpenHashSet zv;
   @NotNull
   public final Set<Long> zw;
   public int zx;
   public int zy;
   public int zz;
   public int zA;
   public static final int zB = 1024;
   public static final int zC = 256;
   public static final int zD = 10;
   public static final double zE = 24.0;
   public static final double zF = 0.3;
   public static final double zG = 0.2;
   @NotNull
   public static final ImmutableSnapshotSection zH = ImmutableSnapshotSection.vs.compute(SnapshotBlockPhysics.wo.get());

   public MinecraftTerrainSource(@NotNull ClientWorld clientWorld, @NotNull ClientPlayerEntity clientPlayerEntity, boolean bl, int i, int j) {
      super();
      Intrinsics.checkNotNullParameter(clientWorld, "");
      Intrinsics.checkNotNullParameter(clientPlayerEntity, "");
      this.zk = clientWorld;
      this.zl = clientPlayerEntity;
      this.zm = bl;
      this.zn = i;
      this.zo = j;
      ClientChunkManager clientChunkManager = this.zk.getChunkManager();
      Intrinsics.checkNotNullExpressionValue(clientChunkManager, "");
      this.zp = clientChunkManager;
      this.zq = this.zk.getBottomSectionCoord();
      this.zr = new MinecraftTerrainSource.LiveBlockView();
      this.zs = new EntityObstacles();
      this.zt = new LongOpenHashSet();
      this.zu = new Long2ObjectOpenHashMap();
      this.zv = new LongLinkedOpenHashSet();
      KeySetView keySetView = ConcurrentHashMap.newKeySet();
      Intrinsics.checkNotNullExpressionValue(keySetView, "");
      this.zw = keySetView;
      this.zx = Integer.MIN_VALUE;
      this.zy = Integer.MIN_VALUE;
      this.zz = Integer.MIN_VALUE;
      MinecraftTerrainSource minecraftTerrainSource = this;
      boolean flag = false;
      AtomicReferenceArray atomicReferenceArray = minecraftTerrainSource.zp.chunks.chunks;
      Intrinsics.checkNotNullExpressionValue(minecraftTerrainSource.zp.chunks.chunks, "");
      AtomicReferenceArray atomicReferenceArray2 = atomicReferenceArray;
      int num = 0;

      for (int num2 = atomicReferenceArray2.length(); num < num2; num++) {
         WorldChunk worldChunk = (WorldChunk)atomicReferenceArray2.get(num);
         if (worldChunk != null) {
            ChunkPos chunkPos = worldChunk.getPos();
            if (chunkPos != null) {
               ChunkPos chunkPos2 = chunkPos;
               boolean flag2 = false;
               int num3 = chunkPos2.z;
               int num4 = chunkPos2.x;
               boolean flag3 = false;
               this.zw.add(PathingChunk.REF.computeLong(num4, num3));
            }
         }
      }
   }

   public MinecraftTerrainSource(
      ClientWorld clientWorld, ClientPlayerEntity clientPlayerEntity, boolean bl, int i, int j, int k, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(clientWorld, clientPlayerEntity, ((k & 4) != 0 ? false : bl), ((k & 8) != 0 ? 1024 : i), ((k & 16) != 0 ? Integer.MAX_VALUE : j));
   }

   public final ChunkSection[] compute(int i, int j) {
      long longVal = PathingChunk.REF.computeLong(i, j);
      if (this.zw.contains(longVal)) {
         WorldChunk worldChunk = this.zp.getChunk(i, j, ChunkStatus.FULL, false);
         if (worldChunk != null) {
            ChunkSection[] chunkSectionArr = worldChunk.getSectionArray();
            if (chunkSectionArr != null) {
               ChunkSection[] chunkSectionArr2 = chunkSectionArr;
               boolean flag = false;
               return chunkSectionArr2;
            }
         }
      }

      return (ChunkSection[])this.zu.get(longVal);
   }

   @Override
   public boolean matchesMain(int i, int j) {
      return this.compute(i, j) != null;
   }

   @Override
   public boolean matches(int i, int j) {
      int num = Math.min(this.zo, this.getInt());
      long longVal = Math.max(0, Math.abs(i - this.getIntNext()) - 2);
      long longVal2 = Math.max(0, Math.abs(j - this.getIntAlt()) - 2);
      return longVal * longVal + longVal2 * longVal2 < (long)num * num;
   }

   @Override
   public boolean matchesNext(int i, int j) {
      return this.zw.contains(PathingChunk.REF.computeLong(i, j)) || this.matches(i, j);
   }

   @Override
   public void applyAlt(@NotNull Function2<? super Integer, ? super Integer, Unit> function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      int num = this.getInt();
      int num2 = this.getIntNext();
      int num3 = this.getIntAlt();
      boolean flag = num2 != this.zx || num3 != this.zy || num != this.zz;
      int num4 = this.zA++;
      if (flag || this.zA >= 10) {
         this.zA = 0;
         this.zx = num2;
         this.zy = num3;
         this.zz = num;
         num4 = num + 2;
         int num5 = num2 - num4;
         int num6 = num2 + num4;
         if (num5 <= num6) {
            while (true) {
               int num7 = num3 - num4;
               int num8 = num3 + num4;
               if (num7 <= num8) {
                  while (true) {
                     if (!this.zw.contains(PathingChunk.REF.computeLong(num5, num7)) && this.zp.getChunk(num5, num7, ChunkStatus.FULL, false) != null) {
                        function2.invoke(num5, num7);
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
      }
   }

   @Nullable
   @Override
   public ImmutableSnapshotSection compute(long l, @NotNull BlockPhysicsTable arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      int num = ChunkSectionPos.unpackX(l);
      int num2 = ChunkSectionPos.unpackZ(l);
      ChunkSection[] chunkSectionArr = this.compute(num, num2);
      if (chunkSectionArr == null) {
         return null;
      }

      ChunkSection[] chunkSectionArr2 = chunkSectionArr;
      int num3 = ChunkSectionPos.unpackY(l);
      ChunkSection chunkSection = (ChunkSection)ArraysKt.getOrNull(chunkSectionArr2, num3 - this.zq);
      if (chunkSection == null) {
         return zH;
      }

      ChunkSection chunkSection2 = chunkSection;
      SectionDerivation sectionDerivation = SectionDerivation.vI;
      PalettedContainer palettedContainer = chunkSection2.getBlockStateContainer();
      Intrinsics.checkNotNullExpressionValue(palettedContainer, "");
      return sectionDerivation.compute(palettedContainer, arg, num << 4, num3 << 4, num2 << 4, this.zr);
   }

   @Nullable
   @Override
   public SnapshotBlockPhysics compute(int i, int j, int k, @NotNull BlockPhysicsTable arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (!this.matchesMain(i >> 4, k >> 4)) {
         return null;
      }

      BlockPos blockPos = new BlockPos(i, j, k);
      return arg.compute(this.zr.getBlockState(blockPos), this.zr, blockPos);
   }

   @Override
   public int computeInt(int i, int j, @NotNull BlockPhysicsTable arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      ChunkSection[] chunkSectionArr = this.compute(i, j);
      if (chunkSectionArr == null) {
         return 0;
      }

      ChunkSection[] chunkSectionArr2 = chunkSectionArr;
      int num = 0;

      try {
         int num2 = 0;

         for (int num3 = chunkSectionArr2.length; num2 < num3; num2++) {
            ChunkSection chunkSection = chunkSectionArr2[num2];
            Palette palette = RotationComponent3.compute(chunkSection.getBlockStateContainer()).kuroPalette();
            if (palette.getSize() > 256) {
               return 63;
            }

            int num4 = 0;

            for (int num5 = palette.getSize(); num4 < num5; num4++) {
               Object obj = palette.get(num4);
               Intrinsics.checkNotNullExpressionValue(obj, "");
               num |= arg.computeAlt((BlockState)obj).getInt();
            }
         }

         return num;
      } catch (RuntimeException err) {
         return 63;
      }
   }

   @Override
   public void applyNext(@NotNull Function2<? super Integer, ? super Integer, Unit> function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      MinecraftTerrainSource minecraftTerrainSource = this;
      boolean flag = false;
      AtomicReferenceArray atomicReferenceArray = minecraftTerrainSource.zp.chunks.chunks;
      Intrinsics.checkNotNullExpressionValue(minecraftTerrainSource.zp.chunks.chunks, "");
      AtomicReferenceArray atomicReferenceArray2 = atomicReferenceArray;
      int num = 0;

      for (int num2 = atomicReferenceArray2.length(); num < num2; num++) {
         WorldChunk worldChunk = (WorldChunk)atomicReferenceArray2.get(num);
         if (worldChunk != null) {
            ChunkPos chunkPos = worldChunk.getPos();
            if (chunkPos != null) {
               ChunkPos chunkPos2 = chunkPos;
               boolean flag2 = false;
               int num3 = chunkPos2.z;
               int num4 = chunkPos2.x;
               boolean flag3 = false;
               if (this.zw.contains(PathingChunk.REF.computeLong(num4, num3))) {
                  function2.invoke(num4, num3);
               }
            }
         }
      }

      LongIterator longIterator = ((LongSet)this.zu.keySet()).iterator();
      Intrinsics.checkNotNullExpressionValue(longIterator, "");
      LongIterator longIterator2 = longIterator;

      while (longIterator2.hasNext()) {
         long longVal = longIterator2.nextLong();
         function2.invoke((int)longVal, (int)(longVal >>> 32));
      }
   }

   public final void apply(Function2<? super Integer, ? super Integer, Unit> function2) {
      boolean flag = false;
      AtomicReferenceArray atomicReferenceArray = this.zp.chunks.chunks;
      Intrinsics.checkNotNullExpressionValue(this.zp.chunks.chunks, "");
      AtomicReferenceArray atomicReferenceArray2 = atomicReferenceArray;
      int num = 0;

      for (int num2 = atomicReferenceArray2.length(); num < num2; num++) {
         WorldChunk worldChunk = (WorldChunk)atomicReferenceArray2.get(num);
         if (worldChunk != null) {
            ChunkPos chunkPos = worldChunk.getPos();
            if (chunkPos != null) {
               ChunkPos chunkPos2 = chunkPos;
               boolean flag2 = false;
               function2.invoke(chunkPos2.x, chunkPos2.z);
            }
         }
      }
   }

   @Override
   public boolean matchesAlt(int i, int j) {
      long longVal = PathingChunk.REF.computeLong(i, j);
      if (!this.zw.add(longVal)) {
         return true;
      }

      if (!this.zv.remove(longVal)) {
         return false;
      }

      Long2ObjectOpenHashMap long2ObjectOpenHashMap = this.zu.clone();
      Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = long2ObjectOpenHashMap;
      MinecraftTerrainSource minecraftTerrainSource = this;
      boolean flag = false;
      long2ObjectOpenHashMap2.remove(longVal);
      Intrinsics.checkNotNullExpressionValue(long2ObjectOpenHashMap, "");
      minecraftTerrainSource.zu = long2ObjectOpenHashMap;
      return true;
   }

   @NotNull
   @Override
   public long[] compute(int i, int j, @Nullable ChunkSection[] chunkSections) {
      long longVal = PathingChunk.REF.computeLong(i, j);
      if (!this.zw.remove(longVal)) {
         return new long[0];
      }

      if (chunkSections == null) {
         return new long[]{longVal};
      }

      Long2ObjectOpenHashMap long2ObjectOpenHashMap = this.zu.clone();
      Intrinsics.checkNotNullExpressionValue(long2ObjectOpenHashMap, "");
      Long2ObjectOpenHashMap long2ObjectOpenHashMap2 = long2ObjectOpenHashMap;
      long2ObjectOpenHashMap2.put(longVal, chunkSections);
      this.zv.addAndMoveToLast(longVal);
      LongArrayList longArrayList = new LongArrayList();

      while (this.zv.size() > this.zn) {
         long longVal2 = this.zv.removeFirstLong();
         long2ObjectOpenHashMap2.remove(longVal2);
         longArrayList.add(longVal2);
      }

      this.zu = long2ObjectOpenHashMap2;
      long[] longValArr = longArrayList.toLongArray();
      Intrinsics.checkNotNullExpressionValue(longValArr, "");
      return longValArr;
   }

   @Override
   public int getIntNext() {
      return this.zl.getChunkPos().x;
   }

   @Override
   public int getIntAlt() {
      return this.zl.getChunkPos().z;
   }

   @Override
   public int getInt() {
      return MinecraftClient.getInstance().options.getClampedViewDistance();
   }

   @Override
   public boolean check() {
      return MinecraftClient.getInstance().isOnThread();
   }

   @NotNull
   @Override
   public long[] get() {
      if (!this.zm) {
         return this.zs.get();
      }

      this.zt.clear();
      Box expanded = this.zl.getBoundingBox().expand(0.3);
      Intrinsics.checkNotNullExpressionValue(expanded, "");
      Box box = expanded;

      for (Entity entity2 : this.zk.getOtherEntities((Entity)this.zl, this.zl.getBoundingBox().expand(24.0), this::matches)) {
         Intrinsics.checkNotNullExpressionValue(entity2, "");
         Box box2 = entity2.getBoundingBox();
         Intrinsics.checkNotNullExpressionValue(box2, "");
         int num = MathHelper.floor(box2.minX);

         for (int num2 = MathHelper.ceil(box2.maxX); num < num2; num++) {
            int num3 = MathHelper.floor(box2.minY);

            for (int num4 = MathHelper.ceil(box2.maxY); num3 < num4; num3++) {
               int num5 = MathHelper.floor(box2.minZ);

               for (int num6 = MathHelper.ceil(box2.maxZ); num5 < num6; num5++) {
                  if (!box.intersects(num, num3, num5, num + 1.0, num3 + 1.0, num5 + 1.0)) {
                     this.zt.add(BlockPos.asLong(num, num3, num5));
                  }
               }
            }
         }
      }

      this.zs.apply(this.zt);
      return this.zs.get();
   }

   public final boolean matchesAlt(Entity entity) {
      return entity.isAlive()
         && entity.isPushable()
         && !entity.isTouchingWater()
         && !entity.isSpectator()
         && this.matches(entity)
         && !entity.isConnectedThroughVehicle((Entity)this.zl);
   }

   public final boolean matches(Entity entity) {
      BlockPos blockPos = BlockPos.ofFloored(entity.getX(), entity.getY() - 0.2, entity.getZ());
      Intrinsics.checkNotNullExpressionValue(blockPos, "");
      BlockPos blockPos2 = blockPos;
      return !this.zk.getBlockState(blockPos2).getCollisionShape((BlockView)this.zk, blockPos2).isEmpty();
   }

   public static final boolean matches(Function1 function1, Object object) {
      return (Boolean)function1.invoke(object);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public final class LiveBlockView implements BlockView {
      @NotNull
      public BlockState getBlockState(@NotNull BlockPos pos) {
         Intrinsics.checkNotNullParameter(pos, "");
         ChunkSection[] chunkSectionArr = MinecraftTerrainSource.this.compute(pos.getX() >> 4, pos.getZ() >> 4);
         if (chunkSectionArr == null) {
            BlockState state = Blocks.AIR.getDefaultState();
            Intrinsics.checkNotNullExpressionValue(state, "");
            return state;
         } else {
            ChunkSection[] chunkSectionArr2 = chunkSectionArr;
            ChunkSection chunkSection = (ChunkSection)ArraysKt.getOrNull(chunkSectionArr2, (pos.getY() >> 4) - MinecraftTerrainSource.this.zq);
            if (chunkSection == null) {
               BlockState state2 = Blocks.VOID_AIR.getDefaultState();
               Intrinsics.checkNotNullExpressionValue(state2, "");
               return state2;
            } else {
               ChunkSection chunkSection2 = chunkSection;
               BlockState state3 = chunkSection2.getBlockState(pos.getX() & 15, pos.getY() & 15, pos.getZ() & 15);
               Intrinsics.checkNotNullExpressionValue(state3, "");
               return state3;
            }
         }
      }

      @NotNull
      public FluidState getFluidState(@NotNull BlockPos pos) {
         Intrinsics.checkNotNullParameter(pos, "");
         FluidState chunkSectionArr = this.getBlockState(pos).getFluidState();
         Intrinsics.checkNotNullExpressionValue(chunkSectionArr, "");
         return chunkSectionArr;
      }

      @Nullable
      public BlockEntity getBlockEntity(@NotNull BlockPos pos) {
         Intrinsics.checkNotNullParameter(pos, "");

         BlockEntity chunkSectionArr2;
         try {
            BlockEntity state2;
            label18: {
               WorldChunk chunkSectionArr = MinecraftTerrainSource.this.zp.getChunk(pos.getX() >> 4, pos.getZ() >> 4, ChunkStatus.FULL, false);
               if (chunkSectionArr != null) {
                  Map state3 = chunkSectionArr.getBlockEntities();
                  if (state3 != null) {
                     state2 = (BlockEntity)state3.get(pos);
                     break label18;
                  }
               }

               state2 = null;
            }

            chunkSectionArr2 = state2;
         } catch (RuntimeException chunkSection) {
            chunkSectionArr2 = null;
         }

         return chunkSectionArr2;
      }

      public int getHeight() {
         return MinecraftTerrainSource.this.zk.getHeight();
      }

      public int getBottomY() {
         return MinecraftTerrainSource.this.zk.getBottomY();
      }
   }
}
