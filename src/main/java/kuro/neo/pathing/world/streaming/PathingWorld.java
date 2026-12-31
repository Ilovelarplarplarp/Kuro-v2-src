package kuro.neo.pathing.world.streaming;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.core.CoreComponent14;
import kuro.neo.pathing.core.PathingChunk;
import kuro.neo.pathing.core.PathingSection;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.snapshot.BlockPhysicsTable;
import kuro.neo.pathing.world.snapshot.HazardRules;
import kuro.neo.pathing.world.snapshot.SimulationSnapshotBounds;
import kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.ChunkSection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

public final class PathingWorld {
   @NotNull
   public static final PathingWorld.Companion zJ = new PathingWorld.Companion();
   @NotNull
   public final SimulationSnapshotBounds zK;
   @NotNull
   public final TerrainSource zL;
   @Nullable
   public final SectionRecorder zM;
   @NotNull
   public final RevisionLog zN;
   @NotNull
   public final LiveSections zO;
   public final int zP;
   public final int zQ;
   @NotNull
   public final AtomicLong zR;
   @NotNull
   public final AtomicLong zS;
   @NotNull
   public final AtomicLong zT;
   @NotNull
   public final AtomicLong zU;
   @NotNull
   public final AtomicLong zV;
   @NotNull
   public final SnapshotSimulationEnvironment zW;
   @NotNull
   public final SnapshotSimulationEnvironment zX;
   @NotNull
   public volatile long[] zY;
   public long zZ;
   public int Aa;
   @Deprecated
   public static final long Ab = 10000L;
   @Deprecated
   public static final int Ac = 8;

   public PathingWorld(@NotNull SimulationSnapshotBounds arg, @NotNull TerrainSource arg2, @NotNull HazardRules arg3, @Nullable SectionRecorder arg4) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      this.zK = arg;
      this.zL = arg2;
      this.zM = arg4;
      this.zN = new RevisionLog(new ReentrantLock());
      this.zO = new LiveSections(this.zL, BlockPhysicsTable.uF.compute(arg3), this.zK, (item) -> computeUnitAlt(this, item));
      this.zP = this.zK.getIntExt() >> 4;
      this.zQ = this.zK.getIntAlt() >> 4;
      this.zR = new AtomicLong();
      this.zS = new AtomicLong();
      this.zT = new AtomicLong();
      this.zU = new AtomicLong();
      this.zV = new AtomicLong();
      this.zW = SnapshotSimulationEnvironment.wQ.compute(this.zK, this.zO, (item) -> computeUnit(this, item));
      this.zX = this.zW.getSub();
      this.zY = TerrainSource.Aq.get();
   }

   public PathingWorld(
      SimulationSnapshotBounds arg, TerrainSource arg2, HazardRules arg3, SectionRecorder arg4, int i, DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, ((i & 8) != 0 ? null : arg4));
   }

   @NotNull
   public final SimulationSnapshotBounds get() {
      return this.zK;
   }

   @NotNull
   public final SnapshotSimulationEnvironment getAlt() {
      return this.zW;
   }

   @NotNull
   public final SnapshotSimulationEnvironment getNext() {
      return this.zX;
   }

   public final long getLongExtra() {
      return this.zN.getLong();
   }

   public final int getInt() {
      return this.zO.getSize();
   }

   public final long getLongSub() {
      return this.zR.get();
   }

   public final long getLongAlt() {
      return this.zS.get();
   }

   public final long getLongMain() {
      return this.zT.get();
   }

   public final long getLongNext() {
      return this.zU.get();
   }

   public final long getLong() {
      return this.zV.get();
   }

   @NotNull
   public final String getText() {
      String str = "%d sections derived in %d ms (%d failed reads)";
      Object[] objArr = new Object[]{this.zO.getSize(), this.zO.getLong(), this.zO.getLongAlt()};
      objArr = objArr;
      String str2 = String.format(str, Arrays.copyOf(objArr, objArr.length));
      Intrinsics.checkNotNullExpressionValue(str2, "");
      return str2;
   }

   public final boolean matches(long l) {
      return this.zO.matchesAlt(l);
   }

   public final boolean matchesAlt(int i, int j) {
      return this.zL.matchesMain(i, j);
   }

   public final boolean matches(int i, int j) {
      return this.zL.matchesMain(i, j) || this.zL.matches(i, j);
   }

   @NotNull
   public final long[] getMain() {
      return this.zY;
   }

   public final void update() {
      if (!this.zL.check()) {
         boolean flag = false;
         String str = "PathingWorld must advance on the client thread";
         throw new IllegalStateException(str.toString());
      }

      this.zL.applyAlt((x, z) -> { this.apply(x, z); return kotlin.Unit.INSTANCE; });
      long[] longValArr = this.zL.get();
      if (longValArr != this.zY) {
         this.zY = longValArr;
         this.zW.apply(longValArr);
      }

      if (this.zM != null) {
         this.zM.flush();
      }
   }

   public final void apply(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      this.apply(blockPos.getX(), blockPos.getY(), blockPos.getZ(), false);
      this.apply(blockPos.getX(), blockPos.getY() - 1, blockPos.getZ(), true);

      for (int num = -1; num < 2; num++) {
         this.apply(blockPos.getX() + 1, blockPos.getY() + num, blockPos.getZ(), true);
         this.apply(blockPos.getX() - 1, blockPos.getY() + num, blockPos.getZ(), true);
         this.apply(blockPos.getX(), blockPos.getY() + num, blockPos.getZ() + 1, true);
         this.apply(blockPos.getX(), blockPos.getY() + num, blockPos.getZ() - 1, true);
      }
   }

   public final void apply(int i, int j, int k, boolean bl) {
      if (this.zK.matches(i, j, k) && this.zO.matches(i, j, k, bl)) {
         this.zU.incrementAndGet();
         this.zN.apply(new VoxelPos(i, j, k));
      }
   }

   public final void apply(int i, int j) {
      if (this.zL.matchesNext(i, j)) {
         boolean flag = this.zL.matchesAlt(i, j);
         LiveSections.ChunkReload chunkReload = this.zO.compute(i, j, flag);
         if (flag) {
            this.zR.incrementAndGet();
         }

         if (chunkReload.check()) {
            this.zS.incrementAndGet();
            this.apply(i, j, "more than a section's worth of cells");
            this.zN.apply(new PathingChunk(i, j));
         } else if (!chunkReload.getList().isEmpty()) {
            this.zS.incrementAndGet();
            this.apply(i, j, chunkReload.getList().size() + " cells");

            for (VoxelPos voxelPos : chunkReload.getList()) {
               this.zN.apply(voxelPos);
            }
         }

         if (flag) {
            this.zN.updateAlt();
         } else {
            RevisionLog revisionLog = this.zN;
            Iterable items = (Iterable)(new IntRange(this.zP, this.zQ));
            RevisionLog revisionLog2 = revisionLog;
            boolean flag2 = false;
            Iterable items2 = items;
            ArrayList list = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
            boolean flag3 = false;
            Iterator iter = items2.iterator();

            while (iter.hasNext()) {
               int num = ((IntIterator)iter).nextInt();
               int num2 = num;
               ArrayList list2 = list;
               boolean flag4 = false;
               list2.add(new PathingSection(i, num2, j));
            }

            revisionLog2.apply(list);
         }
      }
   }

   public final void apply(int i, int j, @Nullable ChunkSection[] chunkSections) {
      long[] longValArr = this.zL.compute(i, j, chunkSections);
      int num = 0;

      for (int num2 = longValArr.length; num < num2; num++) {
         long longVal = longValArr[num];
         this.zO.apply((int)longVal, (int)(longVal >>> 32));
         this.zT.incrementAndGet();
      }
   }

   @NotNull
   public final List<WorldMutation> computeList(long l) {
      return this.zN.computeList(l);
   }

   public final void updateAlt() {
      this.zN.update();
   }

   @NotNull
   public final PathingWorld.WorldEvents getSub() {
      return new PathingWorld.WorldEvents(this.zN.get());
   }

   public final boolean matches(long l, long m) {
      return this.zN.matches(l, m);
   }

   public final void apply(int i, int j, String string) {
      long longVal = System.currentTimeMillis();
      if (longVal - this.zZ > 10000L) {
         this.zZ = longVal;
         this.Aa = 0;
      }

      int num = this.Aa++;
      if (num < 8) {
         num = i - this.zL.getIntNext();
         int num2 = j - this.zL.getIntAlt();
         Logger logger = CoreComponent14.getLogger();
         Object[] objArr = new Object[]{i, j, Math.max(Math.abs(num), Math.abs(num2)), num, num2, this.zL.getInt(), string};
         logger.info("Chunk ({}, {}) reloaded {} chunks from the player (dx {}, dz {}, view distance {}) and changed {} the planner had read", objArr);
      }
   }

   public static final Unit computeUnitAlt(PathingWorld arg, long l) {
      if (arg.zM != null) {
         arg.zM.apply(l);
      }

      return Unit.INSTANCE;
   }

   public static final Unit computeUnit(PathingWorld arg, long l) {
      arg.zV.incrementAndGet();
      return Unit.INSTANCE;
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class WorldEvents implements AutoCloseable {
      @NotNull
      public final RevisionLog.Subscription Ad;

      public WorldEvents(@NotNull RevisionLog.Subscription arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.Ad = arg;
      }

      @NotNull
      public final WorldEventBatch get() {
         return this.Ad.get();
      }

      @Override
      public void close() {
         this.Ad.update();
      }
   }
}
