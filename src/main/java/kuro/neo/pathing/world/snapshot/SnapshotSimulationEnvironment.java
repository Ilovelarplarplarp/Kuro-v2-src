package kuro.neo.pathing.world.snapshot;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongCollection;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.core.CellBox;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.physics.BlockCollisions;
import kuro.neo.pathing.physics.BubbleColumn;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.SimulationSnapshotOutOfBoundsException;
import kuro.neo.pathing.physics.SnapshotSectionUnavailableException;
import kuro.neo.pathing.physics.UnsupportedBlockPhysicsException;
import kuro.neo.pathing.physics.UnsupportedPhysics;
import kuro.neo.pathing.physics.UnsupportedPhysicsKind;
import kuro.neo.pathing.physics.VanillaBlockCollisionResolver;
import kuro.neo.pathing.physics.WaterPhysics;
import kuro.neo.pathing.world.CellClass;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.CollisionClass;
import kuro.neo.pathing.world.Medium;
import kuro.neo.pathing.world.RememberedTerrain;
import kuro.neo.pathing.world.TerrainJournal;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SnapshotSimulationEnvironment implements CoarseVoxelView, EditableEnvironment {
   @NotNull
   public static final SnapshotSimulationEnvironment.Companion wQ = new SnapshotSimulationEnvironment.Companion();
   @NotNull
   public final SimulationSnapshotBounds wR;
   @NotNull
   public final SnapshotSimulationEnvironment.StoreRef wS;
   @Nullable
   public final SnapshotBlockPhysics wT;
   @Nullable
   public final Function1<Long, Unit> wU;
   @Nullable
   public final Function1<BlockPos, Unit> wV;
   @NotNull
   public final SnapshotSimulationEnvironment.EntityCellsRef wW;
   @NotNull
   public final IntRange wX;
   @NotNull
   public static final UnsupportedPhysics wY = new UnsupportedPhysics(UnsupportedPhysicsKind.REFAux, "entity");
   public static final int wZ = 64;
   @NotNull
   public static final String xa = "minecraft:lava";
   public static final int xb = 2;

   public SnapshotSimulationEnvironment(
      @NotNull SimulationSnapshotBounds arg,
      @NotNull SnapshotSimulationEnvironment.StoreRef arg2,
      @Nullable SnapshotBlockPhysics arg3,
      @Nullable Function1<? super Long, Unit> function1,
      @Nullable Function1<? super BlockPos, Unit> function12,
      @NotNull SnapshotSimulationEnvironment.EntityCellsRef arg4
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      this.wR = arg;
      this.wS = arg2;
      this.wT = arg3;
      this.wU = (Function1<Long, Unit>)function1;
      this.wV = (Function1<BlockPos, Unit>)function12;
      this.wW = arg4;
      this.wX = this.wR.getIntRange();
   }

   public SnapshotSimulationEnvironment(
      SimulationSnapshotBounds arg,
      SnapshotSimulationEnvironment.StoreRef arg2,
      SnapshotBlockPhysics arg3,
      Function1 function1,
      Function1 function12,
      SnapshotSimulationEnvironment.EntityCellsRef arg4,
      int i,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(arg, arg2, arg3, ((i & 8) != 0 ? null : function1), ((i & 16) != 0 ? null : function12), ((i & 32) != 0 ? new SnapshotSimulationEnvironment.EntityCellsRef(null, 1, null) : arg4));
   }

   @NotNull
   public final SimulationSnapshotBounds getMain() {
      return this.wR;
   }

   public SnapshotSimulationEnvironment(
      @NotNull SimulationSnapshotBounds arg, @NotNull Map<Long, ImmutableSnapshotSection> map, @Nullable SnapshotBlockPhysics arg2
   ) {
      this(arg, new SnapshotSimulationEnvironment.StoreRef(SectionStore.vS.compute(map)), arg2, null, null, null, 56, null);
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(map, "");
   }

   public final void apply(@NotNull long[] ls) {
      Intrinsics.checkNotNullParameter(ls, "");
      this.wW.apply(new LongOpenHashSet(ls));
   }

   @Override
   public boolean matchesSub(int i, int j, int k) {
      return this.wW.getLongOpenHashSet().contains(BlockPos.asLong(i, j, k));
   }

   @NotNull
   public final SnapshotSimulationEnvironment getSub() {
      return new SnapshotSimulationEnvironment(this.wR, this.wS, this.wT, this.wU, this.wV, null, 32, null);
   }

   @Nullable
   @Override
   public SnapshotBlockPhysics computeAlt(int i, int j, int k) {
      if (this.wV != null) {
         this.wV.invoke(new BlockPos(i, j, k));
      }

      return this.computeEx(i, j, k);
   }

   @NotNull
   public SnapshotSimulationEnvironment computeAlt(@NotNull Collection<CellEdit> collection) {
      Intrinsics.checkNotNullParameter(collection, "");
      if (collection.isEmpty()) {
         return this;
      }

      SectionSource sectionSource = this.getNext();
      Long2ObjectOpenHashMap long2ObjectOpenHashMap = new Long2ObjectOpenHashMap();

      for (CellEdit cellEdit : collection) {
         long longVal2 = ChunkSectionPos.asLong(cellEdit.getIntNext() >> 4, cellEdit.getInt() >> 4, cellEdit.getIntAlt() >> 4);
         ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)long2ObjectOpenHashMap.get(longVal2);
         if (immutableSnapshotSection == null) {
            immutableSnapshotSection = sectionSource.computeAlt(longVal2);
            if (immutableSnapshotSection == null) {
               continue;
            }
         }

         ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
         ((Map)long2ObjectOpenHashMap).put(longVal2, immutableSnapshotSection2.compute(cellEdit.getIntNext(), cellEdit.getInt(), cellEdit.getIntAlt(), cellEdit.get()));
      }

      return new SnapshotSimulationEnvironment(
         this.wR,
         new SnapshotSimulationEnvironment.StoreRef(new EditedSections(sectionSource, (Long2ObjectMap<ImmutableSnapshotSection>)long2ObjectOpenHashMap)),
         this.wT,
         this.wU,
         this.wV,
         this.wW
      );
   }

   public final SectionSource getNext() {
      return this.wS.get();
   }

   @Nullable
   public final ImmutableSnapshotSection compute(long l) {
      return this.getNext().computeAlt(l);
   }

   @Nullable
   public final SnapshotBlockPhysics computeEx(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      boolean flag2 = false;
      long longVal2 = ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4);
      boolean flag3 = false;
      ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
      if (immutableSnapshotSection != null) {
         SnapshotBlockPhysics snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
         if (snapshotBlockPhysics != null) {
            return snapshotBlockPhysics;
         }
      }

      return compute(snapshotSimulationEnvironment);
   }

   // $VF: Extended synchronized range to monitorexit
   public final void apply(long l, @NotNull ImmutableSnapshotSection arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      synchronized (this.wS) {
         boolean flag2 = false;
         SnapshotSimulationEnvironment.StoreRef storeRef = this.wS;
         SectionSource sectionSource = this.wS.get();
         Intrinsics.checkNotNull(sectionSource);
         storeRef.apply(((SectionStore)sectionSource).compute(l, arg));
         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void apply(@NotNull Long2ObjectMap<ImmutableSnapshotSection> long2ObjectMap) {
      Intrinsics.checkNotNullParameter(long2ObjectMap, "");
      synchronized (this.wS) {
         boolean flag2 = false;
         SnapshotSimulationEnvironment.StoreRef storeRef = this.wS;
         SectionSource sectionSource = this.wS.get();
         Intrinsics.checkNotNull(sectionSource);
         storeRef.apply(((SectionStore)sectionSource).compute(long2ObjectMap));
         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void apply(@NotNull LongArrayList longArrayList) {
      Intrinsics.checkNotNullParameter(longArrayList, "");
      synchronized (this.wS) {
         boolean flag2 = false;
         SnapshotSimulationEnvironment.StoreRef storeRef = this.wS;
         SectionSource sectionSource = this.wS.get();
         Intrinsics.checkNotNull(sectionSource);
         storeRef.apply(((SectionStore)sectionSource).compute((LongCollection)longArrayList));
         Unit unit = Unit.INSTANCE;
      }
   }

   public final int getInt() {
      return this.getNext().getSize();
   }

   public final void apply(@NotNull Function2<? super Long, ? super SnapshotBlockPhysics, Unit> function2) {
      Intrinsics.checkNotNullParameter(function2, "");
      this.getNext().apply((longKey, sec) -> computeUnit(this, function2, longKey, sec));
   }

   @NotNull
   @Override
   public IntRange getIntRange() {
      return this.wX;
   }

   @NotNull
   @Override
   public Object getObject() {
      return this.getNext().getObject();
   }

   @Nullable
   @Override
   public TerrainJournal get() {
      return this.getNext().getAlt();
   }

   @Override
   public boolean check() {
      return this.getNext().check();
   }

   @Override
   public boolean matchesAlt(int i, int j, int k, int l, int m, int n) {
      return this.getNext().matchesMain(i, j, k, l, m, n);
   }

   @Override
   public boolean matchesSub(int i, int j, int k, int l, int m, int n) {
      return this.getNext().matchesExtra(i, j, k, l, m, n);
   }

   @Override
   public boolean checkAlt() {
      return this.getNext().checkAlt();
   }

   @NotNull
   @Override
   public CoarseVoxelView getAlt() {
      return new SnapshotSimulationEnvironment.SectionCursor(this, longKey -> compute(this, longKey));
   }

   @NotNull
   public final SnapshotSimulationEnvironment.RememberingView compute(
      @NotNull Function1<? super Long, ImmutableSnapshotSection> function1, @NotNull Function2<? super Integer, ? super Integer, Boolean> function2
   ) {
      Intrinsics.checkNotNullParameter(function1, "");
      Intrinsics.checkNotNullParameter(function2, "");
      return new SnapshotSimulationEnvironment.RememberingView(function1, function2);
   }

   @Override
   public void apply(int i, int j, int k, @NotNull long[][] ls) {
      Intrinsics.checkNotNullParameter(ls, "");
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      long[][] longValArr = ls;
      boolean flag2 = false;
      int num4 = num << 4;
      int num5 = num2 << 4;
      int num6 = num3 << 4;
      boolean flag3;
      if (snapshotSimulationEnvironment.getMain().matches(num4, num5, num6) && snapshotSimulationEnvironment.getMain().matches(num4 + 15, num5 + 15, num6 + 15)) {
         long longVal2 = ChunkSectionPos.asLong(num, num2, num3);
         boolean flag4 = false;
         ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
         if (immutableSnapshotSection != null) {
            immutableSnapshotSection.apply(longValArr);
         } else {
            CellClass cellClass = null;
            label24: {
               SnapshotBlockPhysics snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
               if (snapshotBlockPhysics != null) {
                  cellClass = snapshotBlockPhysics.getSub();
                  if (cellClass != null) {
                     break label24;
                  }
               }

               cellClass = CellClass.rz;
            }

            cellClass.apply(longValArr);
         }

         flag3 = true;
      } else {
         flag3 = false;
      }

      if (!flag3) {
         CoarseVoxelView.super.apply(i, j, k, ls);
      }
   }

   public final boolean matches(int i, int j, int k, long[][] ls, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      int num = i << 4;
      int num2 = j << 4;
      int num3 = k << 4;
      if (this.getMain().matches(num, num2, num3) && this.getMain().matches(num + 15, num2 + 15, num3 + 15)) {
         ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(i, j, k));
         if (immutableSnapshotSection != null) {
            immutableSnapshotSection.apply(ls);
         } else {
            CellClass cellClass;
            label17: {
               SnapshotBlockPhysics snapshotBlockPhysics = compute(this);
               if (snapshotBlockPhysics != null) {
                  cellClass = snapshotBlockPhysics.getSub();
                  if (cellClass != null) {
                     break label17;
                  }
               }

               cellClass = CellClass.rz;
            }

            cellClass.apply(ls);
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean matchesAlt(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      SectionSource sectionSource = this.getNext();
      boolean flag2 = false;
      if (snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
         if (compute(snapshotSimulationEnvironment) != null) {
            return true;
         }

         long longVal2 = ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4);
         boolean flag3 = false;
         if (sectionSource.matches(longVal2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean matchesNext(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      SectionSource sectionSource = this.getNext();
      boolean flag2 = false;
      if (snapshotSimulationEnvironment.getMain().matches(num, num2, num3) && compute(snapshotSimulationEnvironment) == null) {
         long longVal2 = ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4);
         boolean flag3 = false;
         if (!sectionSource.matches(longVal2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void apply(@NotNull Function1<? super Long, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      this.getNext().apply(function1);
   }

   @NotNull
   @Override
   public CoarseVoxel computeNext(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      boolean flag2 = false;
      CoarseVoxel coarseVoxel;
      if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
         coarseVoxel = CoarseVoxel.rD.getMain();
      } else {
         SnapshotBlockPhysics snapshotBlockPhysics = null;
         label20: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
            int num4 = num;
            int num5 = num2;
            int num6 = num3;
            boolean flag3 = false;
            long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
            boolean flag4 = false;
            ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num4, num5, num6);
               if (snapshotBlockPhysics != null) {
                  break label20;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment2);
         }

         if (snapshotBlockPhysics == null) {
            coarseVoxel = CoarseVoxel.rD.getMain();
         } else {
            SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
            coarseVoxel = snapshotBlockPhysics2.get_10() == null ? snapshotBlockPhysics2.get_13() : CoarseVoxel.rD.getNext();
         }
      }

      return coarseVoxel;
   }

   @NotNull
   @Override
   public VoxelShape computeVoxelShape(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      boolean flag2 = false;
      VoxelShape voxelShape;
      if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
         voxelShape = VoxelShapes.fullCube();
         Intrinsics.checkNotNullExpressionValue(voxelShape, "");
      } else {
         SnapshotBlockPhysics snapshotBlockPhysics = null;
         label20: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
            int num4 = num;
            int num5 = num2;
            int num6 = num3;
            boolean flag3 = false;
            long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
            boolean flag4 = false;
            ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num4, num5, num6);
               if (snapshotBlockPhysics != null) {
                  break label20;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment2);
         }

         if (snapshotBlockPhysics != null) {
            voxelShape = snapshotBlockPhysics.getVoxelShapeMain();
            if (voxelShape != null) {
               return voxelShape;
            }
         }

         voxelShape = VoxelShapes.empty();
         Intrinsics.checkNotNullExpressionValue(voxelShape, "");
      }

      return voxelShape;
   }

   @NotNull
   @Override
   public double[] computeAux(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      boolean flag2 = false;
      double[] dValArr;
      if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
         dValArr = SnapshotBlockPhysics.wo.getAlt().getAlt();
      } else {
         SnapshotBlockPhysics snapshotBlockPhysics = null;
         label20: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
            int num4 = num;
            int num5 = num2;
            int num6 = num3;
            boolean flag3 = false;
            long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
            boolean flag4 = false;
            ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num4, num5, num6);
               if (snapshotBlockPhysics != null) {
                  break label20;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment2);
         }

         if (snapshotBlockPhysics != null) {
            dValArr = snapshotBlockPhysics.getAlt();
            if (dValArr != null) {
               return dValArr;
            }
         }

         dValArr = SnapshotBlockPhysics.wo.get().getAlt();
      }

      return dValArr;
   }

   @NotNull
   @Override
   public CollisionClass computeMain(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      boolean flag2 = false;
      CollisionClass collisionClass;
      if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
         collisionClass = CollisionClass.sd;
      } else {
         SnapshotBlockPhysics snapshotBlockPhysics = null;
         label20: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
            int num4 = num;
            int num5 = num2;
            int num6 = num3;
            boolean flag3 = false;
            long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
            boolean flag4 = false;
            ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num4, num5, num6);
               if (snapshotBlockPhysics != null) {
                  break label20;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment2);
         }

         if (snapshotBlockPhysics != null) {
            collisionClass = snapshotBlockPhysics.getNext();
            if (collisionClass != null) {
               return collisionClass;
            }
         }

         collisionClass = CollisionClass.sc;
      }

      return collisionClass;
   }

   public double computeDoubleAux(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).getDoubleSub();
   }

   public double computeDoubleAlt(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).getDoubleAlt();
   }

   public double computeDoubleMain(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).getDoubleExtra();
   }

   public double computeDoubleSub(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).getDoubleCore();
   }

   public boolean matchesExtra(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).check();
   }

   public boolean matchesNext(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).checkNext();
   }

   @Override
   public boolean matches(int i, int j, int k, int l, int m, int n) {
      return this.getNext().matchesSub(i, j, k, l, m, n);
   }

   public boolean matches(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).checkMain();
   }

   @NotNull
   public FallRule computeAlt(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).getCore();
   }

   @NotNull
   @Override
   public FallRule computeCore(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      boolean flag2 = false;
      FallRule fallRule;
      if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
         fallRule = FallRule.REF.getExtra();
      } else {
         SnapshotBlockPhysics snapshotBlockPhysics = null;
         label20: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
            int num4 = num;
            int num5 = num2;
            int num6 = num3;
            boolean flag3 = false;
            long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
            boolean flag4 = false;
            ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num4, num5, num6);
               if (snapshotBlockPhysics != null) {
                  break label20;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment2);
         }

         if (snapshotBlockPhysics != null) {
            fallRule = snapshotBlockPhysics.getCore();
            if (fallRule != null) {
               return fallRule;
            }
         }

         fallRule = FallRule.REF.getExtra();
      }

      return fallRule;
   }

   @Override
   public boolean matchesMain(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      boolean flag2 = false;
      if (snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
         SnapshotBlockPhysics snapshotBlockPhysics;
         BubbleColumn bubbleColumn = null;
         label26: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
            int num4 = num;
            int num5 = num2;
            int num6 = num3;
            boolean flag3 = false;
            long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
            boolean flag4 = false;
            ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num4, num5, num6);
               if (snapshotBlockPhysics != null) {
                  break label26;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment2);
         }

         label21: {
            if (snapshotBlockPhysics != null) {
               WaterPhysics waterPhysics = snapshotBlockPhysics.getExt();
               if (waterPhysics != null) {
                  bubbleColumn = waterPhysics.get();
                  break label21;
               }
            }

            bubbleColumn = null;
         }

         if (bubbleColumn != null) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean matches(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      boolean flag2 = false;
      if (snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
         SnapshotBlockPhysics snapshotBlockPhysics;
         label25: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
            int num4 = num;
            int num5 = num2;
            int num6 = num3;
            boolean flag3 = false;
            long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
            boolean flag4 = false;
            ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num4, num5, num6);
               if (snapshotBlockPhysics != null) {
                  break label25;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment2);
         }

         if (snapshotBlockPhysics != null ? snapshotBlockPhysics.checkNext() : false) {
            return true;
         }
      }

      return false;
   }

   @Nullable
   @Override
   public DoorToggle computeExtra(int i, int j, int k) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      boolean flag2 = false;
      DoorToggle doorToggle;
      if (snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
         SnapshotBlockPhysics snapshotBlockPhysics = null;
         label17: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
            int num4 = num;
            int num5 = num2;
            int num6 = num3;
            boolean flag3 = false;
            long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
            boolean flag4 = false;
            ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num4, num5, num6);
               if (snapshotBlockPhysics != null) {
                  break label17;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment2);
         }

         doorToggle = snapshotBlockPhysics != null ? snapshotBlockPhysics.get_11() : null;
      } else {
         doorToggle = null;
      }

      return doorToggle;
   }

   @Override
   public boolean matchesAux(int i, int j, int k, int l, int m, int n) {
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      int num = i;
      int num2 = j;
      int num3 = k;
      int num4 = l;
      int num5 = m;
      int num6 = n;
      boolean flag2 = false;
      boolean flag3;
      if (!computeAlt(snapshotSimulationEnvironment).checkNext()) {
         flag3 = false;
      } else {
         int num7 = num >> 4;
         int num8 = num4 >> 4;
         if (num7 <= num8) {
            while (true) {
               int num9 = num2 >> 4;
               int num10 = num5 >> 4;
               if (num9 <= num10) {
                  while (true) {
                     int num11 = num3 >> 4;
                     int num12 = num6 >> 4;
                     if (num11 <= num12) {
                        while (true) {
                           long longVal2 = ChunkSectionPos.asLong(num7, num9, num11);
                           boolean flag4 = false;
                           ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
                           if (immutableSnapshotSection != null ? immutableSnapshotSection.checkCore() : false) {
                              return true;
                           }

                           if (num11 == num12) {
                              break;
                           }

                           num11++;
                        }
                     }

                     if (num9 == num10) {
                        break;
                     }

                     num9++;
                  }
               }

               if (num7 == num8) {
                  break;
               }

               num7++;
            }
         }

         flag3 = false;
      }

      return flag3;
   }

   public boolean matchesExt(int i, int j, int k, int l, int m, int n) {
      return this.getNext().matches(i, j, k, l, m, n);
   }

   public boolean matchesAux(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).checkSub();
   }

   @Nullable
   public WaterPhysics computeNext(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      return this.computeSub(blockPos).getExt();
   }

   public boolean matches_10(int i, int j, int k, int l, int m, int n) {
      return this.getNext().matchesNext(i, j, k, l, m, n);
   }

   public boolean matchesEx(int i, int j, int k, int l, int m, int n) {
      return this.getNext().matchesAlt(i, j, k, l, m, n);
   }

   public boolean matchesMain(@NotNull Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      Mutable mutPos = new Mutable();
      int num = MathHelper.floor(box.minX);

      for (int num2 = MathHelper.ceil(box.maxX); num < num2; num++) {
         int num3 = MathHelper.floor(box.minY);

         for (int num4 = MathHelper.ceil(box.maxY); num3 < num4; num3++) {
            int num5 = MathHelper.floor(box.minZ);

            for (int num6 = MathHelper.ceil(box.maxZ); num5 < num6; num5++) {
               Mutable mutPos2 = mutPos.set(num, num3, num5);
               Intrinsics.checkNotNullExpressionValue(mutPos2, "");
               SnapshotBlockPhysics snapshotBlockPhysics = this.computeSub((BlockPos)mutPos2);
               if (snapshotBlockPhysics.getExt() != null) {
                  return true;
               }

               UnsupportedPhysics unsupportedPhysics = snapshotBlockPhysics.get_10();
               if ((unsupportedPhysics != null ? unsupportedPhysics.getAlt() : null) == UnsupportedPhysicsKind.REF) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean matchesAlt(@NotNull Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      Mutable mutPos = new Mutable();
      int num = MathHelper.floor(box.minX);

      for (int num2 = MathHelper.ceil(box.maxX); num < num2; num++) {
         int num3 = MathHelper.floor(box.minY);

         for (int num4 = MathHelper.ceil(box.maxY); num3 < num4; num3++) {
            int num5 = MathHelper.floor(box.minZ);

            for (int num6 = MathHelper.ceil(box.maxZ); num5 < num6; num5++) {
               if (this.wR.matches(num, num3, num5)) {
                  ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(ChunkSectionPos.asLong(num >> 4, num3 >> 4, num5 >> 4));
                  if (immutableSnapshotSection != null) {
                     ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                     Function1 fn = this.wV;
                     if (this.wV != null) {
                        Mutable mutPos2 = mutPos.set(num, num3, num5);
                        Intrinsics.checkNotNullExpressionValue(mutPos2, "");
                        fn.invoke(mutPos2);
                     }

                     if (immutableSnapshotSection2.checkSub()) {
                        UnsupportedPhysics unsupportedPhysics = immutableSnapshotSection2.compute(num, num3, num5).get_10();
                        if (unsupportedPhysics != null) {
                           UnsupportedPhysics unsupportedPhysics2 = unsupportedPhysics;
                           if (unsupportedPhysics2.getAlt() == UnsupportedPhysicsKind.REF && Intrinsics.areEqual(unsupportedPhysics2.getTextAlt(), "minecraft:lava")) {
                              return true;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   public boolean matchesMain(@NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockPos, "");
      if (this.wV != null) {
         this.wV.invoke(blockPos);
      }

      SnapshotBlockPhysics snapshotBlockPhysics;
      label29: {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
         int num = blockPos.getX();
         int num2 = blockPos.getY();
         int num3 = blockPos.getZ();
         boolean flag2 = false;
         long longVal2 = ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4);
         boolean flag3 = false;
         ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal2);
         if (immutableSnapshotSection != null) {
            snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
            if (snapshotBlockPhysics != null) {
               break label29;
            }
         }

         snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
      }

      if (snapshotBlockPhysics != null) {
         CoarseVoxel coarseVoxel = snapshotBlockPhysics.get_13();
         if (coarseVoxel != null) {
            return coarseVoxel.get() == Medium.tA;
         }
      }

      return null == Medium.tA;
   }

   @NotNull
   public Vec3d computeVec3dAlt(@NotNull Vec3d vec3d, @NotNull Box box, boolean bl, double d) {
      Intrinsics.checkNotNullParameter(vec3d, "");
      Intrinsics.checkNotNullParameter(box, "");
      Vec3d vec = VanillaBlockCollisionResolver.REF.computeVec3d(vec3d, box, bl, d, (colBox, collisions) -> computeUnit(this, colBox, collisions));
      Vec3d vec2 = vec;
      boolean flag2 = false;
      this.apply(box, vec2);
      return vec;
   }

   @Nullable
   public BlockPos computeBlockPosAlt(@NotNull Box box, @NotNull Vec3d vec3d) {
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(vec3d, "");
      BlockPos blockPos2 = null;
      double dVal = 0.0;
      dVal = Double.MAX_VALUE;
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      Box box2 = box;
      byte byteVal = 3;
      boolean flag2 = false;
      SnapshotSimulationEnvironment.PinnedSections pinnedSections = new SnapshotSimulationEnvironment.PinnedSections(snapshotSimulationEnvironment.getNext());
      int num = MathHelper.floor(box2.minX - 1.0E-7);
      int num2 = MathHelper.floor(box2.maxX + 1.0E-7);
      int num3 = MathHelper.floor(box2.minY - 1.0E-7);
      int num4 = MathHelper.floor(box2.maxY + 1.0E-7);
      int num5 = MathHelper.floor(box2.minZ - 1.0E-7);
      int num6 = MathHelper.floor(box2.maxZ + 1.0E-7);
      Mutable mutPos = new Mutable();
      int num7 = num3 - 1;
      int num8 = num4 + 1;
      if (num7 <= num8) {
         while (true) {
            int num9 = num7 >= num3 && num7 <= num4 ? 0 : 1;
            int num10 = num5 - 1;
            int num11 = num6 + 1;
            if (num10 <= num11) {
               while (true) {
                  int num12 = num9 + (num10 >= num5 && num10 <= num6 ? 0 : 1);
                  if (num12 <= byteVal) {
                     int num13 = num - 1;
                     int num14 = num2 + 1;
                     if (num13 <= num14) {
                        while (true) {
                           int num15 = num12 + (num13 >= num && num13 <= num2 ? 0 : 1);
                           label119:
                           if (num15 <= byteVal) {
                              mutPos.set(num13, num7, num10);
                              if (num15 > 0 && snapshotSimulationEnvironment.wV == null && snapshotSimulationEnvironment.wR.matches((BlockPos)mutPos)) {
                                 ImmutableSnapshotSection immutableSnapshotSection = pinnedSections.compute(ChunkSectionPos.asLong(num13 >> 4, num7 >> 4, num10 >> 4));
                                 if (immutableSnapshotSection != null ? !immutableSnapshotSection.checkAlt() : false) {
                                    break label119;
                                 }
                              }

                              if (snapshotSimulationEnvironment.wV != null) {
                                 snapshotSimulationEnvironment.wV.invoke(mutPos);
                              }

                              SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
                              BlockPos blockPos3 = (BlockPos)mutPos;
                              boolean flag3 = false;
                              if (!snapshotSimulationEnvironment2.wR.matches(blockPos3)) {
                                 BlockPos blockPos4 = blockPos3.toImmutable();
                                 Intrinsics.checkNotNullExpressionValue(blockPos4, "");
                                 throw new SimulationSnapshotOutOfBoundsException(blockPos4);
                              }

                              Mutable mutPos2;
                              SnapshotBlockPhysics snapshotBlockPhysics;
                              label109: {
                                 long longVal2 = ChunkSectionPos.asLong(blockPos3.getX() >> 4, blockPos3.getY() >> 4, blockPos3.getZ() >> 4);
                                 long longVal3 = longVal2;
                                 mutPos2 = mutPos;
                                 boolean flag4 = false;
                                 ImmutableSnapshotSection immutableSnapshotSection2 = pinnedSections.compute(longVal3);
                                 if (immutableSnapshotSection2 != null) {
                                    snapshotBlockPhysics = immutableSnapshotSection2.compute(blockPos3.getX(), blockPos3.getY(), blockPos3.getZ());
                                    if (snapshotBlockPhysics != null) {
                                       break label109;
                                    }
                                 }

                                 snapshotBlockPhysics = snapshotSimulationEnvironment2.wT;
                                 if (snapshotSimulationEnvironment2.wT == null) {
                                    snapshotSimulationEnvironment2.computeVoid(blockPos3, longVal2);
                                    throw new KotlinNothingValueException();
                                 }
                              }

                              SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
                              BlockPos blockPos5 = (BlockPos)mutPos2;
                              boolean flag5 = false;
                              if (snapshotBlockPhysics2.checkCore() && snapshotBlockPhysics2.matches(box, blockPos5.getX(), blockPos5.getY(), blockPos5.getZ())) {
                                 BlockPos blockPos6 = blockPos5.toImmutable();
                                 Intrinsics.checkNotNullExpressionValue(blockPos6, "");
                                 BlockPos blockPos7 = blockPos6;
                                 double dVal2 = blockPos7.getSquaredDistance((Position)vec3d);
                                 if (dVal2 < dVal || dVal2 == dVal && (blockPos2 == null || blockPos2.compareTo((Vec3i)blockPos7) < 0)) {
                                    blockPos2 = blockPos7;
                                    dVal = dVal2;
                                 }
                              }
                           }

                           if (num13 == num14) {
                              break;
                           }

                           num13++;
                        }
                     }
                  }

                  if (num10 == num11) {
                     break;
                  }

                  num10++;
               }
            }

            if (num7 == num8) {
               break;
            }

            num7++;
         }
      }

      return blockPos2;
   }

   @NotNull
   @Override
   public Vec3d computeVec3d(@NotNull Vec3d vec3d, @NotNull Box box, boolean bl, double d) {
      return this.computeVec3dAlt(vec3d, box, bl, d);
   }

   @Nullable
   @Override
   public BlockPos computeBlockPos(@NotNull Box box, @NotNull Vec3d vec3d) {
      return this.computeBlockPosAlt(box, vec3d);
   }

   @Override
   public double computeDoubleCore(@NotNull BlockPos blockPos) {
      return this.computeDoubleAux(blockPos);
   }

   @Override
   public double computeDoubleExtra(@NotNull BlockPos blockPos) {
      return this.computeDoubleAlt(blockPos);
   }

   @Override
   public double computeDoubleNext(@NotNull BlockPos blockPos) {
      return this.computeDoubleMain(blockPos);
   }

   @Override
   public boolean matchesAlt(@NotNull BlockPos blockPos) {
      return this.matchesMain(blockPos);
   }

   @Override
   public boolean matchesExtra(@NotNull Box box) {
      return this.matchesSub(box);
   }

   @Override
   public boolean matches(@NotNull Box box) {
      return this.matchesMain(box);
   }

   @Override
   public boolean matchesNext(@NotNull Box box) {
      return this.matchesAlt(box);
   }

   public boolean matchesSub(@NotNull Box box) {
      Intrinsics.checkNotNullParameter(box, "");
      VoxelShape voxelShape = VoxelShapes.cuboid(box);
      Intrinsics.checkNotNullExpressionValue(voxelShape, "");
      VoxelShape voxelShape2 = voxelShape;
      ArrayList list = new ArrayList();
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      Box box2 = box;
      boolean flag2 = false;
      SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
      Box box3 = box2;
      byte byteVal = 1;
      boolean flag3 = false;
      SnapshotSimulationEnvironment.PinnedSections pinnedSections = new SnapshotSimulationEnvironment.PinnedSections(snapshotSimulationEnvironment2.getNext());
      int num = MathHelper.floor(box3.minX - 1.0E-7);
      int num2 = MathHelper.floor(box3.maxX + 1.0E-7);
      int num3 = MathHelper.floor(box3.minY - 1.0E-7);
      int num4 = MathHelper.floor(box3.maxY + 1.0E-7);
      int num5 = MathHelper.floor(box3.minZ - 1.0E-7);
      int num6 = MathHelper.floor(box3.maxZ + 1.0E-7);
      Mutable mutPos = new Mutable();
      int num7 = num3 - 1;
      int num8 = num4 + 1;
      if (num7 <= num8) {
         while (true) {
            int num9 = num7 >= num3 && num7 <= num4 ? 0 : 1;
            int num10 = num5 - 1;
            int num11 = num6 + 1;
            if (num10 <= num11) {
               while (true) {
                  int num12 = num9 + (num10 >= num5 && num10 <= num6 ? 0 : 1);
                  if (num12 <= byteVal) {
                     int num13 = num - 1;
                     int num14 = num2 + 1;
                     if (num13 <= num14) {
                        while (true) {
                           int num15 = num12 + (num13 >= num && num13 <= num2 ? 0 : 1);
                           label126:
                           if (num15 <= byteVal) {
                              mutPos.set(num13, num7, num10);
                              if (num15 > 0 && snapshotSimulationEnvironment2.wV == null && snapshotSimulationEnvironment2.wR.matches((BlockPos)mutPos)) {
                                 ImmutableSnapshotSection immutableSnapshotSection = pinnedSections.compute(ChunkSectionPos.asLong(num13 >> 4, num7 >> 4, num10 >> 4));
                                 if (immutableSnapshotSection != null ? !immutableSnapshotSection.checkAlt() : false) {
                                    break label126;
                                 }
                              }

                              if (snapshotSimulationEnvironment2.wV != null) {
                                 snapshotSimulationEnvironment2.wV.invoke(mutPos);
                              }

                              SnapshotSimulationEnvironment snapshotSimulationEnvironment3 = snapshotSimulationEnvironment2;
                              BlockPos blockPos2 = (BlockPos)mutPos;
                              boolean flag4 = false;
                              if (!snapshotSimulationEnvironment3.wR.matches(blockPos2)) {
                                 BlockPos blockPos3 = blockPos2.toImmutable();
                                 Intrinsics.checkNotNullExpressionValue(blockPos3, "");
                                 throw new SimulationSnapshotOutOfBoundsException(blockPos3);
                              }

                              int num16;
                              Mutable mutPos2;
                              SnapshotBlockPhysics snapshotBlockPhysics;
                              label116: {
                                 long longVal2 = ChunkSectionPos.asLong(blockPos2.getX() >> 4, blockPos2.getY() >> 4, blockPos2.getZ() >> 4);
                                 long longVal3 = longVal2;
                                 num16 = num15;
                                 mutPos2 = mutPos;
                                 boolean flag5 = false;
                                 ImmutableSnapshotSection immutableSnapshotSection2 = pinnedSections.compute(longVal3);
                                 if (immutableSnapshotSection2 != null) {
                                    snapshotBlockPhysics = immutableSnapshotSection2.compute(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
                                    if (snapshotBlockPhysics != null) {
                                       break label116;
                                    }
                                 }

                                 snapshotBlockPhysics = snapshotSimulationEnvironment3.wT;
                                 if (snapshotSimulationEnvironment3.wT == null) {
                                    snapshotSimulationEnvironment3.computeVoid(blockPos2, longVal2);
                                    throw new KotlinNothingValueException();
                                 }
                              }

                              SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
                              int num17 = num16;
                              BlockPos blockPos4 = (BlockPos)mutPos2;
                              boolean flag6 = false;
                              if (snapshotBlockPhysics2.checkCore() && (num17 != 1 || snapshotBlockPhysics2.check_10()) && snapshotBlockPhysics2.matches(box2, blockPos4.getX(), blockPos4.getY(), blockPos4.getZ())) {
                                 VoxelShape voxelShape3 = snapshotBlockPhysics2.getVoxelShape();
                                 BlockPos blockPos5 = blockPos4;
                                 boolean flag7 = false;
                                 list.add(voxelShape3.offset(blockPos5.getX(), blockPos5.getY(), blockPos5.getZ()));
                              }
                           }

                           if (num13 == num14) {
                              break;
                           }

                           num13++;
                        }
                     }
                  }

                  if (num10 == num11) {
                     break;
                  }

                  num10++;
               }
            }

            if (num7 == num8) {
               break;
            }

            num7++;
         }
      }

      ArrayList list2 = list;
      boolean flag8 = false;
      boolean flag9;
      if (list2 instanceof Collection && list2.isEmpty()) {
         flag9 = true;
      } else {
         Iterator iter = list2.iterator();

         while (true) {
            if (!iter.hasNext()) {
               flag9 = true;
               break;
            }

            Object obj = iter.next();
            VoxelShape voxelShape4 = (VoxelShape)obj;
            boolean flag10 = false;
            if (VoxelShapes.matchesAnywhere(voxelShape4, voxelShape2, BooleanBiFunction.AND)) {
               flag9 = false;
               break;
            }
         }
      }

      return flag9;
   }

   @NotNull
   public final SnapshotSimulationEnvironment.TrackedSnapshotSimulationEnvironment getExtra() {
      return new SnapshotSimulationEnvironment.TrackedSnapshotSimulationEnvironment(this);
   }

   public final SnapshotSimulationEnvironment compute(Function1<? super BlockPos, Unit> function1) {
      return new SnapshotSimulationEnvironment(this.wR, this.wS, this.wT, this.wU, function1, this.wW);
   }

   public final void apply(Box box, Function2<? super BlockPos, ? super VoxelShape, Unit> function2) {
      boolean flag2 = false;
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      Box box2 = box;
      byte byteVal = 1;
      boolean flag3 = false;
      SnapshotSimulationEnvironment.PinnedSections pinnedSections = new SnapshotSimulationEnvironment.PinnedSections(snapshotSimulationEnvironment.getNext());
      int num = MathHelper.floor(box2.minX - 1.0E-7);
      int num2 = MathHelper.floor(box2.maxX + 1.0E-7);
      int num3 = MathHelper.floor(box2.minY - 1.0E-7);
      int num4 = MathHelper.floor(box2.maxY + 1.0E-7);
      int num5 = MathHelper.floor(box2.minZ - 1.0E-7);
      int num6 = MathHelper.floor(box2.maxZ + 1.0E-7);
      Mutable mutPos = new Mutable();
      int num7 = num3 - 1;
      int num8 = num4 + 1;
      if (num7 <= num8) {
         while (true) {
            int num9 = num7 >= num3 && num7 <= num4 ? 0 : 1;
            int num10 = num5 - 1;
            int num11 = num6 + 1;
            if (num10 <= num11) {
               while (true) {
                  int num12 = num9 + (num10 >= num5 && num10 <= num6 ? 0 : 1);
                  if (num12 <= byteVal) {
                     int num13 = num - 1;
                     int num14 = num2 + 1;
                     if (num13 <= num14) {
                        while (true) {
                           int num15 = num12 + (num13 >= num && num13 <= num2 ? 0 : 1);
                           label107:
                           if (num15 <= byteVal) {
                              mutPos.set(num13, num7, num10);
                              if (num15 > 0 && snapshotSimulationEnvironment.wV == null && snapshotSimulationEnvironment.wR.matches((BlockPos)mutPos)) {
                                 ImmutableSnapshotSection immutableSnapshotSection = pinnedSections.compute(ChunkSectionPos.asLong(num13 >> 4, num7 >> 4, num10 >> 4));
                                 if (immutableSnapshotSection != null ? !immutableSnapshotSection.checkAlt() : false) {
                                    break label107;
                                 }
                              }

                              if (snapshotSimulationEnvironment.wV != null) {
                                 snapshotSimulationEnvironment.wV.invoke(mutPos);
                              }

                              SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
                              BlockPos blockPos2 = (BlockPos)mutPos;
                              boolean flag4 = false;
                              if (!snapshotSimulationEnvironment2.wR.matches(blockPos2)) {
                                 BlockPos blockPos3 = blockPos2.toImmutable();
                                 Intrinsics.checkNotNullExpressionValue(blockPos3, "");
                                 throw new SimulationSnapshotOutOfBoundsException(blockPos3);
                              }

                              int num16;
                              Mutable mutPos2;
                              SnapshotBlockPhysics snapshotBlockPhysics;
                              label97: {
                                 long longVal2 = ChunkSectionPos.asLong(blockPos2.getX() >> 4, blockPos2.getY() >> 4, blockPos2.getZ() >> 4);
                                 long longVal3 = longVal2;
                                 num16 = num15;
                                 mutPos2 = mutPos;
                                 boolean flag5 = false;
                                 ImmutableSnapshotSection immutableSnapshotSection2 = pinnedSections.compute(longVal3);
                                 if (immutableSnapshotSection2 != null) {
                                    snapshotBlockPhysics = immutableSnapshotSection2.compute(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
                                    if (snapshotBlockPhysics != null) {
                                       break label97;
                                    }
                                 }

                                 snapshotBlockPhysics = snapshotSimulationEnvironment2.wT;
                                 if (snapshotSimulationEnvironment2.wT == null) {
                                    snapshotSimulationEnvironment2.computeVoid(blockPos2, longVal2);
                                    throw new KotlinNothingValueException();
                                 }
                              }

                              SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
                              int num17 = num16;
                              BlockPos blockPos4 = (BlockPos)mutPos2;
                              boolean flag6 = false;
                              if (snapshotBlockPhysics2.checkCore() && (num17 != 1 || snapshotBlockPhysics2.check_10()) && snapshotBlockPhysics2.matches(box, blockPos4.getX(), blockPos4.getY(), blockPos4.getZ())) {
                                 function2.invoke(blockPos4, snapshotBlockPhysics2.getVoxelShape());
                              }
                           }

                           if (num13 == num14) {
                              break;
                           }

                           num13++;
                        }
                     }
                  }

                  if (num10 == num11) {
                     break;
                  }

                  num10++;
               }
            }

            if (num7 == num8) {
               break;
            }

            num7++;
         }
      }
   }

   public final void apply(Box box, int i, Function3<? super BlockPos, ? super Integer, ? super SnapshotBlockPhysics, Unit> function3) {
      boolean flag2 = false;
      SnapshotSimulationEnvironment.PinnedSections pinnedSections = new SnapshotSimulationEnvironment.PinnedSections(this.getNext());
      int num = MathHelper.floor(box.minX - 1.0E-7);
      int num2 = MathHelper.floor(box.maxX + 1.0E-7);
      int num3 = MathHelper.floor(box.minY - 1.0E-7);
      int num4 = MathHelper.floor(box.maxY + 1.0E-7);
      int num5 = MathHelper.floor(box.minZ - 1.0E-7);
      int num6 = MathHelper.floor(box.maxZ + 1.0E-7);
      Mutable mutPos = new Mutable();
      int num7 = num3 - 1;
      int num8 = num4 + 1;
      if (num7 <= num8) {
         while (true) {
            int num9 = num7 >= num3 && num7 <= num4 ? 0 : 1;
            int num10 = num5 - 1;
            int num11 = num6 + 1;
            if (num10 <= num11) {
               while (true) {
                  int num12 = num9 + (num10 >= num5 && num10 <= num6 ? 0 : 1);
                  if (num12 <= i) {
                     int num13 = num - 1;
                     int num14 = num2 + 1;
                     if (num13 <= num14) {
                        while (true) {
                           int num15 = num12 + (num13 >= num && num13 <= num2 ? 0 : 1);
                           label91:
                           if (num15 <= i) {
                              mutPos.set(num13, num7, num10);
                              if (num15 > 0 && this.wV == null && this.wR.matches((BlockPos)mutPos)) {
                                 ImmutableSnapshotSection immutableSnapshotSection = pinnedSections.compute(ChunkSectionPos.asLong(num13 >> 4, num7 >> 4, num10 >> 4));
                                 if (immutableSnapshotSection != null ? !immutableSnapshotSection.checkAlt() : false) {
                                    break label91;
                                 }
                              }

                              if (this.wV != null) {
                                 this.wV.invoke(mutPos);
                              }

                              Integer numObj = num15;
                              SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
                              BlockPos blockPos2 = (BlockPos)mutPos;
                              boolean flag3 = false;
                              if (!snapshotSimulationEnvironment.wR.matches(blockPos2)) {
                                 BlockPos blockPos3 = blockPos2.toImmutable();
                                 Intrinsics.checkNotNullExpressionValue(blockPos3, "");
                                 throw new SimulationSnapshotOutOfBoundsException(blockPos3);
                              }

                              Function3 function32;
                              Mutable mutPos2;
                              Integer numObj2;
                              SnapshotBlockPhysics snapshotBlockPhysics;
                              label81: {
                                 long longVal2 = ChunkSectionPos.asLong(blockPos2.getX() >> 4, blockPos2.getY() >> 4, blockPos2.getZ() >> 4);
                                 long longVal3 = longVal2;
                                 numObj2 = numObj;
                                 mutPos2 = mutPos;
                                 function32 = function3;
                                 boolean flag4 = false;
                                 ImmutableSnapshotSection immutableSnapshotSection2 = pinnedSections.compute(longVal3);
                                 if (immutableSnapshotSection2 != null) {
                                    snapshotBlockPhysics = immutableSnapshotSection2.compute(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
                                    if (snapshotBlockPhysics != null) {
                                       break label81;
                                    }
                                 }

                                 snapshotBlockPhysics = snapshotSimulationEnvironment.wT;
                                 if (snapshotSimulationEnvironment.wT == null) {
                                    snapshotSimulationEnvironment.computeVoid(blockPos2, longVal2);
                                    throw new KotlinNothingValueException();
                                 }
                              }

                              function32.invoke(mutPos2, numObj2, snapshotBlockPhysics);
                           }

                           if (num13 == num14) {
                              break;
                           }

                           num13++;
                        }
                     }
                  }

                  if (num10 == num11) {
                     break;
                  }

                  num10++;
               }
            }

            if (num7 == num8) {
               break;
            }

            num7++;
         }
      }
   }

   public final SnapshotBlockPhysics computeSub(BlockPos blockPos) {
      if (this.wV != null) {
         this.wV.invoke(blockPos);
      }

      SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
      BlockPos blockPos2 = blockPos;
      boolean flag2 = false;
      if (!snapshotSimulationEnvironment.wR.matches(blockPos2)) {
         BlockPos blockPos3 = blockPos2.toImmutable();
         Intrinsics.checkNotNullExpressionValue(blockPos3, "");
         throw new SimulationSnapshotOutOfBoundsException(blockPos3);
      }

      long longVal2 = ChunkSectionPos.asLong(blockPos2.getX() >> 4, blockPos2.getY() >> 4, blockPos2.getZ() >> 4);
      long longVal3 = longVal2;
      boolean flag3 = false;
      ImmutableSnapshotSection immutableSnapshotSection = this.getNext().computeAlt(longVal3);
      if (immutableSnapshotSection != null) {
         SnapshotBlockPhysics snapshotBlockPhysics = immutableSnapshotSection.compute(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
         if (snapshotBlockPhysics != null) {
            return snapshotBlockPhysics;
         }
      }

      if (snapshotSimulationEnvironment.wT == null) {
         snapshotSimulationEnvironment.computeVoid(blockPos2, longVal2);
         throw new KotlinNothingValueException();
      } else {
         return snapshotSimulationEnvironment.wT;
      }
   }

   public final void apply(Box box, Vec3d vec3d) {
      Box box2 = box.stretch(vec3d);
      Intrinsics.checkNotNullExpressionValue(box2, "");
      Box box3 = box2;
      SectionSource sectionSource = this.getNext();
      LongOpenHashSet longOpenHashSet2 = this.wW.getLongOpenHashSet();
      if (this.wV != null || !this.matches(box3, sectionSource) || !longOpenHashSet2.isEmpty() && !this.matches(box3, longOpenHashSet2)) {
         SnapshotSimulationEnvironment.PinnedSections pinnedSections = new SnapshotSimulationEnvironment.PinnedSections(sectionSource);
         box2 = box.offset(vec3d);
         Intrinsics.checkNotNullExpressionValue(box2, "");
         Box box4 = box2;
         Box box5 = box3;
         boolean flag2 = false;
         Box box6 = box5;
         boolean flag3 = false;
         int num = MathHelper.floor(box6.minX - 1.0E-7) - 1;
         int num2 = MathHelper.floor(box6.minY - 1.0E-7) - 1;
         int num3 = MathHelper.floor(box6.minZ - 1.0E-7) - 1;
         int num4 = MathHelper.floor(box6.maxX + 1.0E-7) + 1;
         int num5 = MathHelper.floor(box6.maxY + 1.0E-7) + 1;
         int num6 = MathHelper.floor(box6.maxZ + 1.0E-7) + 1;
         int num7 = num5;
         int num8 = num4;
         int num9 = num3;
         int num10 = num2;
         int num11 = num;
         boolean flag4 = false;
         Mutable mutPos = new Mutable();
         int num12 = num10;
         if (num12 <= num7) {
            while (true) {
               int num13 = num9;
               if (num13 <= num6) {
                  while (true) {
                     int num14 = num11;
                     if (num14 <= num8) {
                        while (true) {
                           Mutable mutPos2 = mutPos.set(num14, num12, num13);
                           Intrinsics.checkNotNullExpressionValue(mutPos2, "");
                           BlockPos blockPos2 = (BlockPos)mutPos2;
                           boolean flag5 = false;
                           label78:
                           if (this.matches(box3, blockPos2.getX(), blockPos2.getY(), blockPos2.getZ())) {
                              if (this.wV != null) {
                                 this.wV.invoke(blockPos2);
                              }

                              SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
                              BlockPos blockPos3 = blockPos2;
                              boolean flag6 = false;
                              if (!snapshotSimulationEnvironment.wR.matches(blockPos3)) {
                                 BlockPos blockPos4 = blockPos3.toImmutable();
                                 Intrinsics.checkNotNullExpressionValue(blockPos4, "");
                                 throw new SimulationSnapshotOutOfBoundsException(blockPos4);
                              }

                              SnapshotBlockPhysics var10000_blk = null;
                              label74: {
                                 long longVal2 = ChunkSectionPos.asLong(blockPos3.getX() >> 4, blockPos3.getY() >> 4, blockPos3.getZ() >> 4);
                                 long longVal3 = longVal2;
                                 boolean flag7 = false;
                                 ImmutableSnapshotSection immutableSnapshotSection = pinnedSections.compute(longVal3);
                                 if (immutableSnapshotSection != null) {
                                    var10000_blk = immutableSnapshotSection.compute(blockPos3.getX(), blockPos3.getY(), blockPos3.getZ());
                                    if (var10000_blk != null) {
                                       break label74;
                                    }
                                 }

                                 var10000_blk = snapshotSimulationEnvironment.wT;
                                 if (snapshotSimulationEnvironment.wT == null) {
                                    snapshotSimulationEnvironment.computeVoid(blockPos3, longVal2);
                                    throw new KotlinNothingValueException();
                                 }
                              }

                              UnsupportedPhysics unsupportedPhysics = var10000_blk.get_10();
                              if (unsupportedPhysics == null) {
                                 UnsupportedPhysics unsupportedPhysics2 = wY;
                                 boolean flag8 = false;
                                 unsupportedPhysics = longOpenHashSet2.contains(BlockPos.asLong(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ())) ? unsupportedPhysics2 : null;
                                 if (unsupportedPhysics == null) {
                                    break label78;
                                 }
                              }

                              UnsupportedPhysics unsupportedPhysics3 = unsupportedPhysics;
                              if (unsupportedPhysics3.getAlt() != UnsupportedPhysicsKind.REFNext
                                 || !this.matches(box, blockPos2.getX(), blockPos2.getY(), blockPos2.getZ())
                                 || this.matches(box, blockPos2)
                                 || this.matches(box4, blockPos2)) {
                                 BlockPos blockPos5 = blockPos2.toImmutable();
                                 Intrinsics.checkNotNullExpressionValue(blockPos5, "");
                                 throw new UnsupportedBlockPhysicsException(blockPos5, unsupportedPhysics3);
                              }
                           }

                           if (num14 == num8) {
                              break;
                           }

                           num14++;
                        }
                     }

                     if (num13 == num6) {
                        break;
                     }

                     num13++;
                  }
               }

               if (num12 == num7) {
                  break;
               }

               num12++;
            }
         }

         this.apply(box4, pinnedSections);
      }
   }

   public final void apply(Box box, SnapshotSimulationEnvironment.PinnedSections arg) {
      int num = (int)Math.round(box.minY);
      if (!(Math.abs(box.minY - num) > 1.0E-7)) {
         Mutable mutPos = new Mutable();
         BlockPos blockPos2 = null;
         UnsupportedPhysics unsupportedPhysics = null;
         int num2 = MathHelper.floor(box.minX);

         for (int num3 = MathHelper.ceil(box.maxX); num2 < num3; num2++) {
            int num4 = MathHelper.floor(box.minZ);

            for (int num5 = MathHelper.ceil(box.maxZ); num4 < num5; num4++) {
               mutPos.set(num2, num - 1, num4);
               if (this.wV != null) {
                  this.wV.invoke(mutPos);
               }

               SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
               BlockPos blockPos3 = (BlockPos)mutPos;
               boolean flag2 = false;
               if (!snapshotSimulationEnvironment.wR.matches(blockPos3)) {
                  BlockPos blockPos4 = blockPos3.toImmutable();
                  Intrinsics.checkNotNullExpressionValue(blockPos4, "");
                  throw new SimulationSnapshotOutOfBoundsException(blockPos4);
               }

               SnapshotBlockPhysics snapshotBlockPhysics;
               label55: {
                  long longVal2 = ChunkSectionPos.asLong(blockPos3.getX() >> 4, blockPos3.getY() >> 4, blockPos3.getZ() >> 4);
                  long longVal3 = longVal2;
                  boolean flag3 = false;
                  ImmutableSnapshotSection immutableSnapshotSection = arg.compute(longVal3);
                  if (immutableSnapshotSection != null) {
                     snapshotBlockPhysics = immutableSnapshotSection.compute(blockPos3.getX(), blockPos3.getY(), blockPos3.getZ());
                     if (snapshotBlockPhysics != null) {
                        break label55;
                     }
                  }

                  snapshotBlockPhysics = snapshotSimulationEnvironment.wT;
                  if (snapshotSimulationEnvironment.wT == null) {
                     snapshotSimulationEnvironment.computeVoid(blockPos3, longVal2);
                     throw new KotlinNothingValueException();
                  }
               }

               SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
               UnsupportedPhysics unsupportedPhysics2 = snapshotBlockPhysics2.get_10();
               if ((unsupportedPhysics2 != null ? unsupportedPhysics2.getAlt() : null) == UnsupportedPhysicsKind.REFNext) {
                  blockPos2 = mutPos.toImmutable();
                  unsupportedPhysics = unsupportedPhysics2;
               } else if (!snapshotBlockPhysics2.getVoxelShape().isEmpty()) {
                  return;
               }
            }
         }

         if (blockPos2 != null && unsupportedPhysics != null) {
            throw new UnsupportedBlockPhysicsException(blockPos2, unsupportedPhysics);
         }
      }
   }

   public final boolean matches(Box box, BlockPos blockPos) {
      return MathHelper.floor((box.minX + box.maxX) * 0.5) == blockPos.getX()
         && MathHelper.floor(box.minY) == blockPos.getY()
         && MathHelper.floor((box.minZ + box.maxZ) * 0.5) == blockPos.getZ();
   }

   public final boolean matches(Box box, LongOpenHashSet longOpenHashSet) {
      int num = MathHelper.floor(box.minX);
      int num2 = MathHelper.floor(box.maxX);
      if (num <= num2) {
         while (true) {
            int num3 = MathHelper.floor(box.minY);
            int num4 = MathHelper.floor(box.maxY);
            if (num3 <= num4) {
               while (true) {
                  int num5 = MathHelper.floor(box.minZ);
                  int num6 = MathHelper.floor(box.maxZ);
                  if (num5 <= num6) {
                     while (true) {
                        if (longOpenHashSet.contains(BlockPos.asLong(num, num3, num5)) && this.matches(box, num, num3, num5)) {
                           return false;
                        }

                        if (num5 == num6) {
                           break;
                        }

                        num5++;
                     }
                  }

                  if (num3 == num4) {
                     break;
                  }

                  num3++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      return true;
   }

   public final boolean matches(Box box, SectionSource arg) {
      Box box2 = box;
      boolean flag2 = false;
      int num = MathHelper.floor(box2.minX - 1.0E-7) - 1;
      int num2 = MathHelper.floor(box2.minY - 1.0E-7) - 1;
      int num3 = MathHelper.floor(box2.minZ - 1.0E-7) - 1;
      int num4 = MathHelper.floor(box2.maxX + 1.0E-7) + 1;
      int num5 = MathHelper.floor(box2.maxY + 1.0E-7) + 1;
      int num6 = MathHelper.floor(box2.maxZ + 1.0E-7) + 1;
      int num7 = num5;
      int num8 = num4;
      int num9 = num3;
      int num10 = num2;
      int num11 = num;
      boolean flag3 = false;
      if (this.wR.matches(num11, num10, num9) && this.wR.matches(num8, num7, num6)) {
         int num12 = num11 >> 4;
         int num13 = num8 >> 4;
         if (num12 <= num13) {
            while (true) {
               int num14 = num10 >> 4;
               int num15 = num7 >> 4;
               if (num14 <= num15) {
                  while (true) {
                     int num16 = num9 >> 4;
                     int num17 = num6 >> 4;
                     if (num16 <= num17) {
                        while (true) {
                           ImmutableSnapshotSection immutableSnapshotSection = arg.computeAlt(ChunkSectionPos.asLong(num12, num14, num16));
                           if (immutableSnapshotSection == null) {
                              return false;
                           }

                           ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                           if (immutableSnapshotSection2.checkSub()) {
                              return false;
                           }

                           if (num16 == num17) {
                              break;
                           }

                           num16++;
                        }
                     }

                     if (num14 == num15) {
                        break;
                     }

                     num14++;
                  }
               }

               if (num12 == num13) {
                  break;
               }

               num12++;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public final SnapshotBlockPhysics compute(BlockPos blockPos, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      if (!this.wR.matches(blockPos)) {
         BlockPos blockPos2 = blockPos.toImmutable();
         Intrinsics.checkNotNullExpressionValue(blockPos2, "");
         throw new SimulationSnapshotOutOfBoundsException(blockPos2);
      }

      long longVal2 = ChunkSectionPos.asLong(blockPos.getX() >> 4, blockPos.getY() >> 4, blockPos.getZ() >> 4);
      ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(longVal2);
      if (immutableSnapshotSection != null) {
         SnapshotBlockPhysics snapshotBlockPhysics = immutableSnapshotSection.compute(blockPos.getX(), blockPos.getY(), blockPos.getZ());
         if (snapshotBlockPhysics != null) {
            return snapshotBlockPhysics;
         }
      }

      if (this.wT == null) {
         this.computeVoid(blockPos, longVal2);
         throw new KotlinNothingValueException();
      } else {
         return this.wT;
      }
   }

   public final Void computeVoid(BlockPos blockPos, long l) {
      if (this.wU != null) {
         this.wU.invoke(l);
      }

      throw new SnapshotSectionUnavailableException(blockPos.getX() >> 4, blockPos.getY() >> 4, blockPos.getZ() >> 4);
   }

   public final SnapshotBlockPhysics computeAlt(int i, int j, int k, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(i >> 4, j >> 4, k >> 4));
      if (immutableSnapshotSection != null) {
         SnapshotBlockPhysics snapshotBlockPhysics = immutableSnapshotSection.compute(i, j, k);
         if (snapshotBlockPhysics != null) {
            return snapshotBlockPhysics;
         }
      }

      return compute(this);
   }

   public final boolean matchesMain(int i, int j, int k, Function1<? super Long, Boolean> function1) {
      boolean flag2 = false;
      return this.getMain().matches(i, j, k) && (compute(this) != null || (Boolean)function1.invoke(ChunkSectionPos.asLong(i >> 4, j >> 4, k >> 4)));
   }

   public final boolean matches(int i, int j, int k, Function1<? super Long, Boolean> function1) {
      boolean flag2 = false;
      return this.getMain().matches(i, j, k) && compute(this) == null && !(Boolean)function1.invoke(ChunkSectionPos.asLong(i >> 4, j >> 4, k >> 4));
   }

   public final CoarseVoxel computeExtra(int i, int j, int k, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      if (!this.getMain().matches(i, j, k)) {
         return CoarseVoxel.rD.getMain();
      }

      SnapshotBlockPhysics snapshotBlockPhysics;
      label23: {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag3 = false;
         ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4));
         if (immutableSnapshotSection != null) {
            snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
            if (snapshotBlockPhysics != null) {
               break label23;
            }
         }

         snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
      }

      if (snapshotBlockPhysics == null) {
         return CoarseVoxel.rD.getMain();
      }

      SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
      return snapshotBlockPhysics2.get_10() == null ? snapshotBlockPhysics2.get_13() : CoarseVoxel.rD.getNext();
   }

   public final VoxelShape computeVoxelShape(int i, int j, int k, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      if (!this.getMain().matches(i, j, k)) {
         VoxelShape voxelShape = VoxelShapes.fullCube();
         Intrinsics.checkNotNullExpressionValue(voxelShape, "");
         return voxelShape;
      }

      SnapshotBlockPhysics snapshotBlockPhysics;
      label22: {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag3 = false;
         ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4));
         if (immutableSnapshotSection != null) {
            snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
            if (snapshotBlockPhysics != null) {
               break label22;
            }
         }

         snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
      }

      if (snapshotBlockPhysics != null) {
         VoxelShape voxelShape2 = snapshotBlockPhysics.getVoxelShapeMain();
         if (voxelShape2 != null) {
            return voxelShape2;
         }
      }

      VoxelShape voxelShape3 = VoxelShapes.empty();
      Intrinsics.checkNotNullExpressionValue(voxelShape3, "");
      return voxelShape3;
   }

   public final double[] computeSub(int i, int j, int k, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      if (!this.getMain().matches(i, j, k)) {
         return SnapshotBlockPhysics.wo.getAlt().getAlt();
      }

      SnapshotBlockPhysics snapshotBlockPhysics;
      label22: {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag3 = false;
         ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4));
         if (immutableSnapshotSection != null) {
            snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
            if (snapshotBlockPhysics != null) {
               break label22;
            }
         }

         snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
      }

      if (snapshotBlockPhysics != null) {
         double[] dValArr = snapshotBlockPhysics.getAlt();
         if (dValArr != null) {
            return dValArr;
         }
      }

      return SnapshotBlockPhysics.wo.get().getAlt();
   }

   public final FallRule computeMain(int i, int j, int k, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      if (!this.getMain().matches(i, j, k)) {
         return FallRule.REF.getExtra();
      }

      SnapshotBlockPhysics snapshotBlockPhysics;
      label22: {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag3 = false;
         ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4));
         if (immutableSnapshotSection != null) {
            snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
            if (snapshotBlockPhysics != null) {
               break label22;
            }
         }

         snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
      }

      if (snapshotBlockPhysics != null) {
         FallRule fallRule = snapshotBlockPhysics.getCore();
         if (fallRule != null) {
            return fallRule;
         }
      }

      return FallRule.REF.getExtra();
   }

   public final boolean matchesAlt(int i, int j, int k, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      if (this.getMain().matches(i, j, k)) {
         SnapshotBlockPhysics snapshotBlockPhysics;
         BubbleColumn bubbleColumn = null;
         label26: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            boolean flag3 = false;
            ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4));
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
               if (snapshotBlockPhysics != null) {
                  break label26;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
         }

         label21: {
            if (snapshotBlockPhysics != null) {
               WaterPhysics waterPhysics = snapshotBlockPhysics.getExt();
               if (waterPhysics != null) {
                  bubbleColumn = waterPhysics.get();
                  break label21;
               }
            }

            bubbleColumn = null;
         }

         if (bubbleColumn != null) {
            return true;
         }
      }

      return false;
   }

   public final boolean matchesNext(int i, int j, int k, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      if (this.getMain().matches(i, j, k)) {
         SnapshotBlockPhysics snapshotBlockPhysics;
         label25: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            boolean flag3 = false;
            ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4));
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
               if (snapshotBlockPhysics != null) {
                  break label25;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
         }

         if (snapshotBlockPhysics != null ? snapshotBlockPhysics.checkNext() : false) {
            return true;
         }
      }

      return false;
   }

   public final DoorToggle compute(int i, int j, int k, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      DoorToggle doorToggle;
      if (this.getMain().matches(i, j, k)) {
         SnapshotBlockPhysics snapshotBlockPhysics = null;
         label17: {
            SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
            int num = i;
            int num2 = j;
            int num3 = k;
            boolean flag3 = false;
            ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4));
            if (immutableSnapshotSection != null) {
               snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
               if (snapshotBlockPhysics != null) {
                  break label17;
               }
            }

            snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
         }

         doorToggle = snapshotBlockPhysics != null ? snapshotBlockPhysics.get_11() : null;
      } else {
         doorToggle = null;
      }

      return doorToggle;
   }

   public final boolean matches(int i, int j, int k, int l, int m, int n, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      if (!computeAlt(this).checkNext()) {
         return false;
      }

      int num = i >> 4;
      int num2 = l >> 4;
      if (num <= num2) {
         while (true) {
            int num3 = j >> 4;
            int num4 = m >> 4;
            if (num3 <= num4) {
               while (true) {
                  int num5 = k >> 4;
                  int num6 = n >> 4;
                  if (num5 <= num6) {
                     while (true) {
                        ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(num, num3, num5));
                        if (immutableSnapshotSection != null ? immutableSnapshotSection.checkCore() : false) {
                           return true;
                        }

                        if (num5 == num6) {
                           break;
                        }

                        num5++;
                     }
                  }

                  if (num3 == num4) {
                     break;
                  }

                  num3++;
               }
            }

            if (num == num2) {
               break;
            }

            num++;
         }
      }

      return false;
   }

   public final CollisionClass computeNext(int i, int j, int k, Function1<? super Long, ImmutableSnapshotSection> function1) {
      boolean flag2 = false;
      if (!this.getMain().matches(i, j, k)) {
         return CollisionClass.sd;
      }

      SnapshotBlockPhysics snapshotBlockPhysics;
      label22: {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag3 = false;
         ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)function1.invoke(ChunkSectionPos.asLong(num >> 4, num2 >> 4, num3 >> 4));
         if (immutableSnapshotSection != null) {
            snapshotBlockPhysics = immutableSnapshotSection.compute(num, num2, num3);
            if (snapshotBlockPhysics != null) {
               break label22;
            }
         }

         snapshotBlockPhysics = compute(snapshotSimulationEnvironment);
      }

      if (snapshotBlockPhysics != null) {
         CollisionClass collisionClass = snapshotBlockPhysics.getNext();
         if (collisionClass != null) {
            return collisionClass;
         }
      }

      return CollisionClass.sc;
   }

   public final boolean matches(Box box, int i, int j, int k) {
      return box.maxX > i && box.minX < i + 1.0 && box.maxY > j && box.minY < j + 1.0 && box.maxZ > k && box.minZ < k + 1.0;
   }

   public static final Unit computeUnit(SnapshotSimulationEnvironment arg, Function2 function2, long l, ImmutableSnapshotSection arg2) {
      Intrinsics.checkNotNullParameter(arg2, "");
      int num = ChunkSectionPos.unpackX(l);
      int num2 = ChunkSectionPos.unpackY(l);
      int num3 = ChunkSectionPos.unpackZ(l);

      for (int num4 = 0; num4 < 16; num4++) {
         for (int num5 = 0; num5 < 16; num5++) {
            for (int num6 = 0; num6 < 16; num6++) {
               int num7 = (num << 4) + num6;
               int num8 = (num2 << 4) + num4;
               int num9 = (num3 << 4) + num5;
               if (arg.wR.matches(num7, num8, num9)) {
                  function2.invoke(BlockPos.asLong(num7, num8, num9), arg2.compute(num7, num8, num9));
               }
            }
         }
      }

      return Unit.INSTANCE;
   }

   public static final ImmutableSnapshotSection compute(SnapshotSimulationEnvironment arg, long l) {
      return arg.getNext().computeAlt(l);
   }

   public static final Unit computeUnit(SnapshotSimulationEnvironment arg, Box box, BlockCollisions arg2) {
      Intrinsics.checkNotNullParameter(box, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      SnapshotSimulationEnvironment snapshotSimulationEnvironment = arg;
      Box box2 = box;
      boolean flag2 = false;
      SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
      Box box3 = box2;
      byte byteVal = 1;
      boolean flag3 = false;
      SnapshotSimulationEnvironment.PinnedSections pinnedSections = new SnapshotSimulationEnvironment.PinnedSections(snapshotSimulationEnvironment2.getNext());
      int num = MathHelper.floor(box3.minX - 1.0E-7);
      int num2 = MathHelper.floor(box3.maxX + 1.0E-7);
      int num3 = MathHelper.floor(box3.minY - 1.0E-7);
      int num4 = MathHelper.floor(box3.maxY + 1.0E-7);
      int num5 = MathHelper.floor(box3.minZ - 1.0E-7);
      int num6 = MathHelper.floor(box3.maxZ + 1.0E-7);
      Mutable mutPos = new Mutable();
      int num7 = num3 - 1;
      int num8 = num4 + 1;
      if (num7 <= num8) {
         while (true) {
            int num9 = num7 >= num3 && num7 <= num4 ? 0 : 1;
            int num10 = num5 - 1;
            int num11 = num6 + 1;
            if (num10 <= num11) {
               while (true) {
                  int num12 = num9 + (num10 >= num5 && num10 <= num6 ? 0 : 1);
                  if (num12 <= byteVal) {
                     int num13 = num - 1;
                     int num14 = num2 + 1;
                     if (num13 <= num14) {
                        while (true) {
                           int num15 = num12 + (num13 >= num && num13 <= num2 ? 0 : 1);
                           label107:
                           if (num15 <= byteVal) {
                              mutPos.set(num13, num7, num10);
                              if (num15 > 0 && snapshotSimulationEnvironment2.wV == null && snapshotSimulationEnvironment2.wR.matches((BlockPos)mutPos)) {
                                 ImmutableSnapshotSection immutableSnapshotSection = pinnedSections.compute(ChunkSectionPos.asLong(num13 >> 4, num7 >> 4, num10 >> 4));
                                 if (immutableSnapshotSection != null ? !immutableSnapshotSection.checkAlt() : false) {
                                    break label107;
                                 }
                              }

                              if (snapshotSimulationEnvironment2.wV != null) {
                                 snapshotSimulationEnvironment2.wV.invoke(mutPos);
                              }

                              SnapshotSimulationEnvironment snapshotSimulationEnvironment3 = snapshotSimulationEnvironment2;
                              BlockPos blockPos2 = (BlockPos)mutPos;
                              boolean flag4 = false;
                              if (!snapshotSimulationEnvironment3.wR.matches(blockPos2)) {
                                 BlockPos blockPos3 = blockPos2.toImmutable();
                                 Intrinsics.checkNotNullExpressionValue(blockPos3, "");
                                 throw new SimulationSnapshotOutOfBoundsException(blockPos3);
                              }

                              int num16;
                              Mutable mutPos2;
                              SnapshotBlockPhysics snapshotBlockPhysics;
                              label97: {
                                 long longVal2 = ChunkSectionPos.asLong(blockPos2.getX() >> 4, blockPos2.getY() >> 4, blockPos2.getZ() >> 4);
                                 long longVal3 = longVal2;
                                 num16 = num15;
                                 mutPos2 = mutPos;
                                 boolean flag5 = false;
                                 ImmutableSnapshotSection immutableSnapshotSection2 = pinnedSections.compute(longVal3);
                                 if (immutableSnapshotSection2 != null) {
                                    snapshotBlockPhysics = immutableSnapshotSection2.compute(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ());
                                    if (snapshotBlockPhysics != null) {
                                       break label97;
                                    }
                                 }

                                 snapshotBlockPhysics = snapshotSimulationEnvironment3.wT;
                                 if (snapshotSimulationEnvironment3.wT == null) {
                                    snapshotSimulationEnvironment3.computeVoid(blockPos2, longVal2);
                                    throw new KotlinNothingValueException();
                                 }
                              }

                              SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
                              int num17 = num16;
                              BlockPos blockPos4 = (BlockPos)mutPos2;
                              boolean flag6 = false;
                              if (snapshotBlockPhysics2.checkCore() && (num17 != 1 || snapshotBlockPhysics2.check_10()) && snapshotBlockPhysics2.matches(box2, blockPos4.getX(), blockPos4.getY(), blockPos4.getZ())) {
                                 VoxelShape voxelShape = snapshotBlockPhysics2.getVoxelShape();
                                 BlockPos blockPos5 = blockPos4;
                                 boolean flag7 = false;
                                 arg2.apply(blockPos5.getX(), blockPos5.getY(), blockPos5.getZ(), voxelShape);
                              }
                           }

                           if (num13 == num14) {
                              break;
                           }

                           num13++;
                        }
                     }
                  }

                  if (num10 == num11) {
                     break;
                  }

                  num10++;
               }
            }

            if (num7 == num8) {
               break;
            }

            num7++;
         }
      }

      return Unit.INSTANCE;
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final SnapshotSimulationEnvironment compute(
         @NotNull SimulationSnapshotBounds arg, @NotNull SectionSource arg2, @NotNull Function1<? super Long, Unit> function1
      ) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(function1, "");
         return new SnapshotSimulationEnvironment(arg, new SnapshotSimulationEnvironment.StoreRef(arg2), null, function1, null, null, 48, null);
      }

      @NotNull
      public final SnapshotSimulationEnvironment compute(@NotNull SimulationSnapshotBounds arg, @NotNull Function1<? super Long, Unit> function1) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(function1, "");
         return new SnapshotSimulationEnvironment(arg, new SnapshotSimulationEnvironment.StoreRef(SectionStore.vS.get()), null, function1, null, null, 48, null);
      }

      @NotNull
      public final SnapshotSimulationEnvironment compute(@NotNull SimulationSnapshotBounds arg, @NotNull Map<BlockPos, SnapshotBlockPhysics> map) {
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(map, "");
         Iterable items = map.keySet();
         boolean flag2 = false;

         for (Object obj : items) {
            BlockPos blockPos2 = (BlockPos)obj;
            boolean flag3 = false;
            if (!arg.matches(blockPos2)) {
               boolean flag4 = false;
               String str = "Synthetic block " + blockPos2 + " lies outside " + arg;
               throw new IllegalArgumentException(str.toString());
            }
         }

         return new SnapshotSimulationEnvironment(arg, ImmutableSnapshotSection.vs.computeMap(map), SnapshotBlockPhysics.wo.get());
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class EntityCellsRef {
      @NotNull
      public volatile LongOpenHashSet xc;

      public EntityCellsRef(@NotNull LongOpenHashSet longOpenHashSet) {
         super();
         Intrinsics.checkNotNullParameter(longOpenHashSet, "");
         this.xc = longOpenHashSet;
      }

      public EntityCellsRef(LongOpenHashSet longOpenHashSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
         this(((i & 1) != 0 ? new LongOpenHashSet() : longOpenHashSet));
      }

      @NotNull
      public final LongOpenHashSet getLongOpenHashSet() {
         return this.xc;
      }

      public final void apply(@NotNull LongOpenHashSet longOpenHashSet) {
         Intrinsics.checkNotNullParameter(longOpenHashSet, "");
         this.xc = longOpenHashSet;
      }

      public EntityCellsRef() {
         this(null, 1, null);
      }
   }

   public static final class PinnedSections {
      @NotNull
      public final SectionSource xd;
      public boolean flag;
      public long longVal;
      @Nullable
      public ImmutableSnapshotSection xe;

      public PinnedSections(@NotNull SectionSource arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.xd = arg;
      }

      @Nullable
      public final ImmutableSnapshotSection compute(long l) {
         if (!this.flag || l != this.longVal) {
            this.longVal = l;
            this.xe = this.xd.computeAlt(l);
            this.flag = true;
         }

         return this.xe;
      }
   }

   public final class RememberingView implements CoarseVoxelView, RememberedTerrain {
      @NotNull
      public final Function1<Long, ImmutableSnapshotSection> xf;
      @NotNull
      public final Function2<Integer, Integer, Boolean> xg;
      public volatile boolean xh;
      public final KeySetView<Long, Boolean> xi;
      @NotNull
      public volatile Object xj;
      @Nullable
      public volatile Pair<? extends Object, ? extends Object> xk;

      public RememberingView(
         @NotNull Function1<? super Long, ImmutableSnapshotSection> function1, @NotNull Function2<? super Integer, ? super Integer, Boolean> function2
      ) {
         super();
         Intrinsics.checkNotNullParameter(function1, "");
         Intrinsics.checkNotNullParameter(function2, "");
         this.xf = (Function1<Long, ImmutableSnapshotSection>)function1;
         this.xg = (Function2<Integer, Integer, Boolean>)function2;
         this.xi = ConcurrentHashMap.newKeySet();
         this.xj = new Object();
      }

      @NotNull
      @Override
      public IntRange getIntRange() {
         return SnapshotSimulationEnvironment.this.getIntRange();
      }

      @NotNull
      @Override
      public Object getObject() {
         Object obj = SnapshotSimulationEnvironment.this.getNext().getObject();
         Object obj2 = this.xj;
         Pair pair = this.xk;
         if (pair != null) {
            Pair pair2 = pair;
            Pair pair3 = pair2;
            boolean flag2 = false;
            Pair pair4 = pair3.getFirst() == obj && pair3.getSecond() == obj2 ? pair2 : null;
            if (pair4 != null) {
               pair3 = pair4;
               flag2 = false;
               return pair3;
            }
         }

         pair = TuplesKt.to(obj, obj2);
         Pair pair5 = pair;
         boolean flag3 = false;
         this.xk = pair5;
         return pair;
      }

      @Nullable
      @Override
      public TerrainJournal get() {
         return SnapshotSimulationEnvironment.this.getNext().getAlt();
      }

      @NotNull
      @Override
      public List<CellBox> computeList(@NotNull CellBox arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         if (!this.xh && !this.xi.isEmpty()) {
            ArrayList obj2 = new ArrayList();
            int pair = arg.getIntRange().getFirst() >> 4;
            int pair4 = arg.getIntRange().getLast() >> 4;
            if (pair <= pair4) {
               while (true) {
                  int pair2 = arg.getIntRangeNext().getFirst() >> 4;
                  int pair3 = arg.getIntRangeNext().getLast() >> 4;
                  if (pair2 <= pair3) {
                     while (true) {
                        int flag2 = Math.max(arg.getIntRangeAlt().getFirst(), SnapshotSimulationEnvironment.this.getMain().getIntExt()) >> 4;
                        int num = Math.min(arg.getIntRangeAlt().getLast(), SnapshotSimulationEnvironment.this.getMain().getIntAlt()) >> 4;
                        if (flag2 <= num) {
                           while (true) {
                              long pair5 = ChunkSectionPos.asLong(pair, flag2, pair2);
                              if (this.xi.contains(pair5)) {
                                 ImmutableSnapshotSection immutableSnapshotSection = (ImmutableSnapshotSection)this.xf.invoke(pair5);
                                 if (immutableSnapshotSection != null) {
                                    ImmutableSnapshotSection immutableSnapshotSection2 = immutableSnapshotSection;
                                    immutableSnapshotSection = SnapshotSimulationEnvironment.this.getNext().computeAlt(pair5);
                                    if (immutableSnapshotSection != null) {
                                       ImmutableSnapshotSection immutableSnapshotSection3 = immutableSnapshotSection;
                                       IntRef intRef7 = new IntRef();
                                       intRef7.element = 4096;
                                       IntRef intRef8 = new IntRef();
                                       intRef8.element = 15;
                                       IntRef intRef9 = new IntRef();
                                       intRef9.element = 15;
                                       IntRef intRef10 = new IntRef();
                                       IntRef intRef11 = new IntRef();
                                       IntRef intRef12 = new IntRef();
                                       intRef12.element = -1;
                                       immutableSnapshotSection2.apply(immutableSnapshotSection3, (idx) -> RememberingView.computeUnit(intRef7, intRef8, intRef9, intRef10, intRef11, intRef12, idx));
                                       if (intRef12.element >= 0) {
                                          obj2.add(
                                             new CellBox(
                                                new IntRange((pair << 4) + intRef8.element, (pair << 4) + intRef10.element),
                                                new IntRange((flag2 << 4) + (intRef7.element >>> 8), (flag2 << 4) + (intRef12.element >>> 8)),
                                                new IntRange((pair2 << 4) + intRef9.element, (pair2 << 4) + intRef11.element)
                                             )
                                          );
                                       }
                                    }
                                 }
                              }

                              if (flag2 == num) {
                                 break;
                              }

                              flag2++;
                           }
                        }

                        if (pair2 == pair3) {
                           break;
                        }

                        pair2++;
                     }
                  }

                  if (pair == pair4) {
                     break;
                  }

                  pair++;
               }
            }

            return obj2;
         } else {
            return CollectionsKt.emptyList();
         }
      }

      @NotNull
      @Override
      public List<CellBox> computeList(@NotNull Stance arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         if (this.xh) {
            return CollectionsKt.emptyList();
         }

         ArrayList obj2 = new ArrayList();
         int pair = (arg.getIntExtra() >> 4) - 2;
         int pair4 = (arg.getIntExtra() >> 4) + 2;
         if (pair <= pair4) {
            while (true) {
               int pair2 = (arg.getInt() >> 4) - 2;
               int pair3 = (arg.getInt() >> 4) + 2;
               if (pair2 <= pair3) {
                  while (true) {
                     if (!(Boolean)this.xg.invoke(pair, pair2)) {
                        int flag2 = (arg.getIntSub() >> 4) - 1;
                        int num = (arg.getIntSub() >> 4) + 1;
                        if (flag2 <= num) {
                           while (true) {
                              long pair5 = ChunkSectionPos.asLong(pair, flag2, pair2);
                              if (!SnapshotSimulationEnvironment.this.getNext().matches(pair5)
                                 && !this.xi.contains(pair5)
                                 && this.xf.invoke(pair5) != null
                                 && this.xi.add(pair5)) {
                                 obj2.add(
                                    new CellBox(
                                       new IntRange(pair << 4, (pair << 4) + 15),
                                       new IntRange(flag2 << 4, (flag2 << 4) + 15),
                                       new IntRange(pair2 << 4, (pair2 << 4) + 15)
                                    )
                                 );
                              }

                              if (flag2 == num) {
                                 break;
                              }

                              flag2++;
                           }
                        }
                     }

                     if (pair2 == pair3) {
                        break;
                     }

                     pair2++;
                  }
               }

               if (pair == pair4) {
                  break;
               }

               pair++;
            }
         }

         TerrainJournal immutableSnapshotSection2 = SnapshotSimulationEnvironment.this.getNext().getAlt();
         if (immutableSnapshotSection2 == null) {
            if (!obj2.isEmpty()) {
               this.xj = new Object();
            }
         } else {
            Iterator immutableSnapshotSection = obj2.iterator();
            Intrinsics.checkNotNullExpressionValue(immutableSnapshotSection, "");
            Iterator immutableSnapshotSection3 = immutableSnapshotSection;

            while (immutableSnapshotSection3.hasNext()) {
               CellBox intRef7 = (CellBox)immutableSnapshotSection3.next();
               Intrinsics.checkNotNullExpressionValue(intRef7, "");
               immutableSnapshotSection2.apply(intRef7);
            }
         }

         return obj2;
      }

      @Override
      public boolean checkNext() {
         if (!this.xh) {
            KeySetView immutableSnapshotSection = this.xi;
            Intrinsics.checkNotNullExpressionValue(this.xi, "");
            Collection obj = immutableSnapshotSection;
            SectionSource obj2 = SnapshotSimulationEnvironment.this.getNext();
            boolean pair = false;
            boolean intRef9;
            if (obj instanceof Collection && obj.isEmpty()) {
               intRef9 = true;
            } else {
               Iterator pair4 = obj.iterator();

               while (true) {
                  if (!pair4.hasNext()) {
                     intRef9 = true;
                     break;
                  }

                  Object pair2 = pair4.next();
                  long pair3 = ((Number)pair2).longValue();
                  boolean num = false;
                  if (!obj2.matches(pair3)) {
                     intRef9 = false;
                     break;
                  }
               }
            }

            if (!intRef9) {
               this.xh = true;
               TerrainJournal pair5 = SnapshotSimulationEnvironment.this.getNext().getAlt();
               if (pair5 == null) {
                  this.xj = new Object();
               } else {
                  Iterator intRef10 = this.xi.iterator();
                  Intrinsics.checkNotNullExpressionValue(intRef10, "");
                  Iterator flag3 = intRef10;

                  while (flag3.hasNext()) {
                     Long immutableSnapshotSection2 = (Long)flag3.next();
                     SectionSource intRef11 = SnapshotSimulationEnvironment.this.getNext();
                     Intrinsics.checkNotNull(immutableSnapshotSection2);
                     if (!intRef11.matches(immutableSnapshotSection2)) {
                        int immutableSnapshotSection3 = ChunkSectionPos.unpackX(immutableSnapshotSection2) << 4;
                        int intRef7 = ChunkSectionPos.unpackY(immutableSnapshotSection2) << 4;
                        int intRef8 = ChunkSectionPos.unpackZ(immutableSnapshotSection2) << 4;
                        pair5.apply(immutableSnapshotSection3, intRef7, intRef8, immutableSnapshotSection3 + 15, intRef7 + 15, intRef8 + 15);
                     }
                  }
               }

               return true;
            }
         }

         return false;
      }

      @Override
      public void apply(@NotNull Function1<? super Long, Unit> function1) {
         Intrinsics.checkNotNullParameter(function1, "");
         SnapshotSimulationEnvironment.this.getNext().apply(function1);
         if (!this.xh) {
            KeySetView immutableSnapshotSection = this.xi;
            Intrinsics.checkNotNullExpressionValue(this.xi, "");
            Iterable obj2 = immutableSnapshotSection;
            SnapshotSimulationEnvironment pair = SnapshotSimulationEnvironment.this;
            boolean pair4 = false;

            for (Object pair3 : obj2) {
               Long flag2 = (Long)pair3;
               boolean num = false;
               SectionSource pair5 = pair.getNext();
               Intrinsics.checkNotNull(flag2);
               if (!pair5.matches(flag2)) {
                  function1.invoke(flag2);
               }
            }
         }
      }

      @Override
      public boolean check() {
         return SnapshotSimulationEnvironment.this.getNext().check();
      }

      @Override
      public boolean matchesAlt(int i, int j, int k, int l, int m, int n) {
         return SnapshotSimulationEnvironment.this.getNext().matchesMain(i, j, k, l, m, n);
      }

      @Override
      public boolean matchesSub(int i, int j, int k, int l, int m, int n) {
         return SnapshotSimulationEnvironment.this.getNext().matchesExtra(i, j, k, l, m, n);
      }

      @Override
      public boolean checkAlt() {
         return SnapshotSimulationEnvironment.this.getNext().checkAlt();
      }

      @NotNull
      @Override
      public CoarseVoxelView getAlt() {
         return SnapshotSimulationEnvironment.this.new SectionCursor(this, longKey -> this.compute(longKey));
      }

      @NotNull
      @Override
      public CoarseVoxel computeNext(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         CoarseVoxel immutableSnapshotSection;
         if (!pair4.getMain().matches(pair2, pair3, flag2)) {
            immutableSnapshotSection = CoarseVoxel.rD.getMain();
         } else {
            SnapshotBlockPhysics snapshotBlockPhysics = null;
            label20: {
               SnapshotSimulationEnvironment pair5 = pair4;
               int flag3 = pair2;
               int immutableSnapshotSection2 = pair3;
               int immutableSnapshotSection3 = flag2;
               boolean intRef7 = false;
               long intRef8 = ChunkSectionPos.asLong(flag3 >> 4, immutableSnapshotSection2 >> 4, immutableSnapshotSection3 >> 4);
               boolean intRef10 = false;
               ImmutableSnapshotSection intRef12 = this.compute(intRef8);
               if (intRef12 != null) {
                  snapshotBlockPhysics = intRef12.compute(flag3, immutableSnapshotSection2, immutableSnapshotSection3);
                  if (snapshotBlockPhysics != null) {
                     break label20;
                  }
               }

               snapshotBlockPhysics = pair5.wT;
            }

            if (snapshotBlockPhysics == null) {
               immutableSnapshotSection = CoarseVoxel.rD.getMain();
            } else {
               SnapshotBlockPhysics intRef11 = snapshotBlockPhysics;
               immutableSnapshotSection = intRef11.get_10() == null ? intRef11.get_13() : CoarseVoxel.rD.getNext();
            }
         }

         return immutableSnapshotSection;
      }

      @NotNull
      @Override
      public VoxelShape computeVoxelShape(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         VoxelShape immutableSnapshotSection;
         if (!pair4.getMain().matches(pair2, pair3, flag2)) {
            immutableSnapshotSection = VoxelShapes.fullCube();
            Intrinsics.checkNotNullExpressionValue(immutableSnapshotSection, "");
         } else {
            SnapshotBlockPhysics intRef12 = null;
            label20: {
               SnapshotSimulationEnvironment pair5 = pair4;
               int flag3 = pair2;
               int immutableSnapshotSection2 = pair3;
               int immutableSnapshotSection3 = flag2;
               boolean intRef7 = false;
               long intRef8 = ChunkSectionPos.asLong(flag3 >> 4, immutableSnapshotSection2 >> 4, immutableSnapshotSection3 >> 4);
               boolean intRef10 = false;
               ImmutableSnapshotSection intRef11 = this.compute(intRef8);
               if (intRef11 != null) {
                  intRef12 = intRef11.compute(flag3, immutableSnapshotSection2, immutableSnapshotSection3);
                  if (intRef12 != null) {
                     break label20;
                  }
               }

               intRef12 = pair5.wT;
            }

            if (intRef12 != null) {
               immutableSnapshotSection = intRef12.getVoxelShapeMain();
               if (immutableSnapshotSection != null) {
                  return immutableSnapshotSection;
               }
            }

            immutableSnapshotSection = VoxelShapes.empty();
            Intrinsics.checkNotNullExpressionValue(immutableSnapshotSection, "");
         }

         return immutableSnapshotSection;
      }

      @NotNull
      @Override
      public double[] computeAux(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         double[] immutableSnapshotSection;
         if (!pair4.getMain().matches(pair2, pair3, flag2)) {
            immutableSnapshotSection = SnapshotBlockPhysics.wo.getAlt().getAlt();
         } else {
            SnapshotBlockPhysics intRef12 = null;
            label20: {
               SnapshotSimulationEnvironment pair5 = pair4;
               int flag3 = pair2;
               int immutableSnapshotSection2 = pair3;
               int immutableSnapshotSection3 = flag2;
               boolean intRef7 = false;
               long intRef8 = ChunkSectionPos.asLong(flag3 >> 4, immutableSnapshotSection2 >> 4, immutableSnapshotSection3 >> 4);
               boolean intRef10 = false;
               ImmutableSnapshotSection intRef11 = this.compute(intRef8);
               if (intRef11 != null) {
                  intRef12 = intRef11.compute(flag3, immutableSnapshotSection2, immutableSnapshotSection3);
                  if (intRef12 != null) {
                     break label20;
                  }
               }

               intRef12 = pair5.wT;
            }

            if (intRef12 != null) {
               immutableSnapshotSection = intRef12.getAlt();
               if (immutableSnapshotSection != null) {
                  return immutableSnapshotSection;
               }
            }

            immutableSnapshotSection = SnapshotBlockPhysics.wo.get().getAlt();
         }

         return immutableSnapshotSection;
      }

      @NotNull
      @Override
      public CollisionClass computeMain(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         CollisionClass immutableSnapshotSection;
         if (!pair4.getMain().matches(pair2, pair3, flag2)) {
            immutableSnapshotSection = CollisionClass.sd;
         } else {
            SnapshotBlockPhysics intRef12 = null;
            label20: {
               SnapshotSimulationEnvironment pair5 = pair4;
               int flag3 = pair2;
               int immutableSnapshotSection2 = pair3;
               int immutableSnapshotSection3 = flag2;
               boolean intRef7 = false;
               long intRef8 = ChunkSectionPos.asLong(flag3 >> 4, immutableSnapshotSection2 >> 4, immutableSnapshotSection3 >> 4);
               boolean intRef10 = false;
               ImmutableSnapshotSection intRef11 = this.compute(intRef8);
               if (intRef11 != null) {
                  intRef12 = intRef11.compute(flag3, immutableSnapshotSection2, immutableSnapshotSection3);
                  if (intRef12 != null) {
                     break label20;
                  }
               }

               intRef12 = pair5.wT;
            }

            if (intRef12 != null) {
               immutableSnapshotSection = intRef12.getNext();
               if (immutableSnapshotSection != null) {
                  return immutableSnapshotSection;
               }
            }

            immutableSnapshotSection = CollisionClass.sc;
         }

         return immutableSnapshotSection;
      }

      @NotNull
      @Override
      public FallRule computeCore(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         FallRule immutableSnapshotSection;
         if (!pair4.getMain().matches(pair2, pair3, flag2)) {
            immutableSnapshotSection = FallRule.REF.getExtra();
         } else {
            SnapshotBlockPhysics intRef12 = null;
            label20: {
               SnapshotSimulationEnvironment pair5 = pair4;
               int flag3 = pair2;
               int immutableSnapshotSection2 = pair3;
               int immutableSnapshotSection3 = flag2;
               boolean intRef7 = false;
               long intRef8 = ChunkSectionPos.asLong(flag3 >> 4, immutableSnapshotSection2 >> 4, immutableSnapshotSection3 >> 4);
               boolean intRef10 = false;
               ImmutableSnapshotSection intRef11 = this.compute(intRef8);
               if (intRef11 != null) {
                  intRef12 = intRef11.compute(flag3, immutableSnapshotSection2, immutableSnapshotSection3);
                  if (intRef12 != null) {
                     break label20;
                  }
               }

               intRef12 = pair5.wT;
            }

            if (intRef12 != null) {
               immutableSnapshotSection = intRef12.getCore();
               if (immutableSnapshotSection != null) {
                  return immutableSnapshotSection;
               }
            }

            immutableSnapshotSection = FallRule.REF.getExtra();
         }

         return immutableSnapshotSection;
      }

      @Override
      public boolean matchesMain(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         if (pair4.getMain().matches(pair2, pair3, flag2)) {
            SnapshotBlockPhysics intRef11;
            BubbleColumn snapshotBlockPhysics = null;
            label26: {
               SnapshotSimulationEnvironment pair5 = pair4;
               int flag3 = pair2;
               int immutableSnapshotSection2 = pair3;
               int immutableSnapshotSection3 = flag2;
               boolean intRef7 = false;
               long intRef8 = ChunkSectionPos.asLong(flag3 >> 4, immutableSnapshotSection2 >> 4, immutableSnapshotSection3 >> 4);
               boolean intRef10 = false;
               ImmutableSnapshotSection immutableSnapshotSection = this.compute(intRef8);
               if (immutableSnapshotSection != null) {
                  intRef11 = immutableSnapshotSection.compute(flag3, immutableSnapshotSection2, immutableSnapshotSection3);
                  if (intRef11 != null) {
                     break label26;
                  }
               }

               intRef11 = pair5.wT;
            }

            label21: {
               if (intRef11 != null) {
                  WaterPhysics intRef12 = intRef11.getExt();
                  if (intRef12 != null) {
                     snapshotBlockPhysics = intRef12.get();
                     break label21;
                  }
               }

               snapshotBlockPhysics = null;
            }

            if (snapshotBlockPhysics != null) {
               return true;
            }
         }

         return false;
      }

      @Override
      public boolean matches(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         if (pair4.getMain().matches(pair2, pair3, flag2)) {
            SnapshotBlockPhysics intRef11;
            label25: {
               SnapshotSimulationEnvironment pair5 = pair4;
               int flag3 = pair2;
               int immutableSnapshotSection2 = pair3;
               int immutableSnapshotSection3 = flag2;
               boolean intRef7 = false;
               long intRef8 = ChunkSectionPos.asLong(flag3 >> 4, immutableSnapshotSection2 >> 4, immutableSnapshotSection3 >> 4);
               boolean intRef10 = false;
               ImmutableSnapshotSection immutableSnapshotSection = this.compute(intRef8);
               if (immutableSnapshotSection != null) {
                  intRef11 = immutableSnapshotSection.compute(flag3, immutableSnapshotSection2, immutableSnapshotSection3);
                  if (intRef11 != null) {
                     break label25;
                  }
               }

               intRef11 = pair5.wT;
            }

            if (intRef11 != null ? intRef11.checkNext() : false) {
               return true;
            }
         }

         return false;
      }

      @Nullable
      @Override
      public DoorToggle computeExtra(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         DoorToggle intRef12;
         if (pair4.getMain().matches(pair2, pair3, flag2)) {
            SnapshotBlockPhysics intRef11 = null;
            label17: {
               SnapshotSimulationEnvironment pair5 = pair4;
               int flag3 = pair2;
               int immutableSnapshotSection2 = pair3;
               int immutableSnapshotSection3 = flag2;
               boolean intRef7 = false;
               long intRef8 = ChunkSectionPos.asLong(flag3 >> 4, immutableSnapshotSection2 >> 4, immutableSnapshotSection3 >> 4);
               boolean intRef10 = false;
               ImmutableSnapshotSection immutableSnapshotSection = this.compute(intRef8);
               if (immutableSnapshotSection != null) {
                  intRef11 = immutableSnapshotSection.compute(flag3, immutableSnapshotSection2, immutableSnapshotSection3);
                  if (intRef11 != null) {
                     break label17;
                  }
               }

               intRef11 = pair5.wT;
            }

            intRef12 = intRef11 != null ? intRef11.get_11() : null;
         } else {
            intRef12 = null;
         }

         return intRef12;
      }

      @Override
      public boolean matchesAux(int i, int j, int k, int l, int m, int n) {
         SnapshotSimulationEnvironment flag2 = SnapshotSimulationEnvironment.this;
         int num = i;
         int pair5 = j;
         int flag3 = k;
         int immutableSnapshotSection2 = l;
         int immutableSnapshotSection3 = m;
         int intRef7 = n;
         boolean intRef8 = false;
         boolean immutableSnapshotSection;
         if (!flag2.getNext().checkNext()) {
            immutableSnapshotSection = false;
         } else {
            int intRef9 = num >> 4;
            int intRef10 = immutableSnapshotSection2 >> 4;
            if (intRef9 <= intRef10) {
               while (true) {
                  int intRef11 = pair5 >> 4;
                  int intRef12 = immutableSnapshotSection3 >> 4;
                  if (intRef11 <= intRef12) {
                     while (true) {
                        int snapshotBlockPhysics = flag3 >> 4;
                        int num2 = intRef7 >> 4;
                        if (snapshotBlockPhysics <= num2) {
                           while (true) {
                              long longVal2 = ChunkSectionPos.asLong(intRef9, intRef11, snapshotBlockPhysics);
                              boolean flag4 = false;
                              ImmutableSnapshotSection immutableSnapshotSection4 = this.compute(longVal2);
                              if (immutableSnapshotSection4 != null ? immutableSnapshotSection4.checkCore() : false) {
                                 return true;
                              }

                              if (snapshotBlockPhysics == num2) {
                                 break;
                              }

                              snapshotBlockPhysics++;
                           }
                        }

                        if (intRef11 == intRef12) {
                           break;
                        }

                        intRef11++;
                     }
                  }

                  if (intRef9 == intRef10) {
                     break;
                  }

                  intRef9++;
               }
            }

            immutableSnapshotSection = false;
         }

         return immutableSnapshotSection;
      }

      @Override
      public boolean matches(int i, int j, int k, int l, int m, int n) {
         return SnapshotSimulationEnvironment.this.getNext().matchesSub(i, j, k, l, m, n);
      }

      @Override
      public boolean matchesAlt(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         if (pair4.getMain().matches(pair2, pair3, flag2)) {
            if (pair4.wT != null) {
               return true;
            }

            long pair5 = ChunkSectionPos.asLong(pair2 >> 4, pair3 >> 4, flag2 >> 4);
            boolean immutableSnapshotSection2 = false;
            if (this.matches(pair5)) {
               return true;
            }
         }

         return false;
      }

      @Override
      public boolean matchesNext(int i, int j, int k) {
         SnapshotSimulationEnvironment pair4 = SnapshotSimulationEnvironment.this;
         int pair2 = i;
         int pair3 = j;
         int flag2 = k;
         boolean num = false;
         if (pair4.getMain().matches(pair2, pair3, flag2) && pair4.wT == null) {
            long pair5 = ChunkSectionPos.asLong(pair2 >> 4, pair3 >> 4, flag2 >> 4);
            boolean immutableSnapshotSection2 = false;
            if (!this.matches(pair5)) {
               return true;
            }
         }

         return false;
      }

      @Override
      public void apply(int i, int j, int k, @NotNull long[][] ls) {
         Intrinsics.checkNotNullParameter(ls, "");
         SnapshotSimulationEnvironment pair2 = SnapshotSimulationEnvironment.this;
         int pair3 = i;
         int flag2 = j;
         int num = k;
         long[][] pair5 = ls;
         boolean flag3 = false;
         int immutableSnapshotSection2 = pair3 << 4;
         int immutableSnapshotSection3 = flag2 << 4;
         int intRef7 = num << 4;
         boolean immutableSnapshotSection;
         if (pair2.getMain().matches(immutableSnapshotSection2, immutableSnapshotSection3, intRef7) && pair2.getMain().matches(immutableSnapshotSection2 + 15, immutableSnapshotSection3 + 15, intRef7 + 15)) {
            long intRef8 = ChunkSectionPos.asLong(pair3, flag2, num);
            boolean intRef10 = false;
            ImmutableSnapshotSection intRef11 = this.compute(intRef8);
            if (intRef11 != null) {
               intRef11.apply(pair5);
            } else {
               CellClass snapshotBlockPhysics = null;
               label24: {
                  SnapshotBlockPhysics intRef12 = pair2.wT;
                  if (intRef12 != null) {
                     snapshotBlockPhysics = intRef12.getSub();
                     if (snapshotBlockPhysics != null) {
                        break label24;
                     }
                  }

                  snapshotBlockPhysics = CellClass.rz;
               }

               snapshotBlockPhysics.apply(pair5);
            }

            immutableSnapshotSection = true;
         } else {
            immutableSnapshotSection = false;
         }

         if (!immutableSnapshotSection) {
            CoarseVoxelView.super.apply(i, j, k, ls);
         }
      }

      public final boolean matches(long l) {
         return SnapshotSimulationEnvironment.this.getNext().matches(l) || !this.xh && this.xi.contains(l);
      }

      public final ImmutableSnapshotSection compute(long l) {
         ImmutableSnapshotSection immutableSnapshotSection = SnapshotSimulationEnvironment.this.getNext().computeAlt(l);
         if (immutableSnapshotSection == null) {
            immutableSnapshotSection = !this.xh && this.xi.contains(l) ? (ImmutableSnapshotSection)this.xf.invoke(l) : null;
         }

         return immutableSnapshotSection;
      }

      public static final Unit computeUnit(IntRef intRef, IntRef intRef2, IntRef intRef3, IntRef intRef4, IntRef intRef5, IntRef intRef6, int i) {
         if (intRef.element == 4096) {
            intRef.element = i;
         }

         intRef2.element = i;
         intRef3.element = Math.min(intRef3.element, i & 15);
         intRef4.element = Math.max(intRef4.element, i & 15);
         intRef5.element = Math.min(intRef5.element, i >>> 4 & 15);
         intRef6.element = Math.max(intRef6.element, i >>> 4 & 15);
         return Unit.INSTANCE;
      }
   }

   public final class SectionCursor implements CoarseVoxelView {
      @NotNull
      public final CoarseVoxelView xm;
      @NotNull
      public final Function1<Long, ImmutableSnapshotSection> xn;
      @Nullable
      public Object xo;
      public long xp;
      public long xq;
      @NotNull
      public final long[] xr;
      @NotNull
      public final ImmutableSnapshotSection[] xs;
      @Nullable
      public final TerrainJournal xt;

      public SectionCursor(@NotNull CoarseVoxelView arg2, @NotNull Function1<? super Long, ImmutableSnapshotSection> function1) {
         super();
         Intrinsics.checkNotNullParameter(arg2, "");
         Intrinsics.checkNotNullParameter(function1, "");
         this.xm = arg2;
         this.xn = (Function1<Long, ImmutableSnapshotSection>)function1;
         this.xr = new long[64];
         this.xs = new ImmutableSnapshotSection[64];
         this.xt = this.xm.get();
      }

      @NotNull
      @Override
      public IntRange getIntRange() {
         return SnapshotSimulationEnvironment.this.getIntRange();
      }

      @Nullable
      @Override
      public Object getObject() {
         return this.xm.getObject();
      }

      @Nullable
      @Override
      public TerrainJournal get() {
         return this.xt;
      }

      @NotNull
      @Override
      public Object getObjectAlt() {
         return this.xm.getObjectAlt();
      }

      @Override
      public boolean check() {
         return SnapshotSimulationEnvironment.this.getNext().check();
      }

      @Override
      public boolean matchesAlt(int i, int j, int k, int l, int m, int n) {
         return SnapshotSimulationEnvironment.this.getNext().matchesMain(i, j, k, l, m, n);
      }

      @Override
      public boolean matchesSub(int i, int j, int k, int l, int m, int n) {
         return SnapshotSimulationEnvironment.this.getNext().matchesExtra(i, j, k, l, m, n);
      }

      @Override
      public boolean checkAlt() {
         return SnapshotSimulationEnvironment.this.getNext().checkAlt();
      }

      @NotNull
      @Override
      public CoarseVoxel computeNext(int i, int j, int k) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = SnapshotSimulationEnvironment.this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag2 = false;
         CoarseVoxel coarseVoxel;
         if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
            coarseVoxel = CoarseVoxel.rD.getMain();
         } else {
            SnapshotBlockPhysics snapshotBlockPhysics = null;
            label20: {
               SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
               int num4 = num;
               int num5 = num2;
               int num6 = num3;
               boolean flag3 = false;
               long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
               boolean flag4 = false;
               ImmutableSnapshotSection immutableSnapshotSection = this.compute(longVal2);
               if (immutableSnapshotSection != null) {
                  snapshotBlockPhysics = immutableSnapshotSection.compute(num4, num5, num6);
                  if (snapshotBlockPhysics != null) {
                     break label20;
                  }
               }

               snapshotBlockPhysics = snapshotSimulationEnvironment2.wT;
            }

            if (snapshotBlockPhysics == null) {
               coarseVoxel = CoarseVoxel.rD.getMain();
            } else {
               SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
               coarseVoxel = snapshotBlockPhysics2.get_10() == null ? snapshotBlockPhysics2.get_13() : CoarseVoxel.rD.getNext();
            }
         }

         return coarseVoxel;
      }

      @NotNull
      @Override
      public VoxelShape computeVoxelShape(int i, int j, int k) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = SnapshotSimulationEnvironment.this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag2 = false;
         VoxelShape coarseVoxel;
         if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
            coarseVoxel = VoxelShapes.fullCube();
            Intrinsics.checkNotNullExpressionValue(coarseVoxel, "");
         } else {
            SnapshotBlockPhysics immutableSnapshotSection = null;
            label20: {
               SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
               int num4 = num;
               int num5 = num2;
               int num6 = num3;
               boolean flag3 = false;
               long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
               boolean flag4 = false;
               ImmutableSnapshotSection snapshotBlockPhysics2 = this.compute(longVal2);
               if (snapshotBlockPhysics2 != null) {
                  immutableSnapshotSection = snapshotBlockPhysics2.compute(num4, num5, num6);
                  if (immutableSnapshotSection != null) {
                     break label20;
                  }
               }

               immutableSnapshotSection = snapshotSimulationEnvironment2.wT;
            }

            if (immutableSnapshotSection != null) {
               coarseVoxel = immutableSnapshotSection.getVoxelShapeMain();
               if (coarseVoxel != null) {
                  return coarseVoxel;
               }
            }

            coarseVoxel = VoxelShapes.empty();
            Intrinsics.checkNotNullExpressionValue(coarseVoxel, "");
         }

         return coarseVoxel;
      }

      @NotNull
      @Override
      public double[] computeAux(int i, int j, int k) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = SnapshotSimulationEnvironment.this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag2 = false;
         double[] coarseVoxel;
         if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
            coarseVoxel = SnapshotBlockPhysics.wo.getAlt().getAlt();
         } else {
            SnapshotBlockPhysics immutableSnapshotSection = null;
            label20: {
               SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
               int num4 = num;
               int num5 = num2;
               int num6 = num3;
               boolean flag3 = false;
               long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
               boolean flag4 = false;
               ImmutableSnapshotSection snapshotBlockPhysics2 = this.compute(longVal2);
               if (snapshotBlockPhysics2 != null) {
                  immutableSnapshotSection = snapshotBlockPhysics2.compute(num4, num5, num6);
                  if (immutableSnapshotSection != null) {
                     break label20;
                  }
               }

               immutableSnapshotSection = snapshotSimulationEnvironment2.wT;
            }

            if (immutableSnapshotSection != null) {
               coarseVoxel = immutableSnapshotSection.getAlt();
               if (coarseVoxel != null) {
                  return coarseVoxel;
               }
            }

            coarseVoxel = SnapshotBlockPhysics.wo.get().getAlt();
         }

         return coarseVoxel;
      }

      @NotNull
      @Override
      public CollisionClass computeMain(int i, int j, int k) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = SnapshotSimulationEnvironment.this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag2 = false;
         CollisionClass coarseVoxel;
         if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
            coarseVoxel = CollisionClass.sd;
         } else {
            SnapshotBlockPhysics immutableSnapshotSection = null;
            label20: {
               SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
               int num4 = num;
               int num5 = num2;
               int num6 = num3;
               boolean flag3 = false;
               long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
               boolean flag4 = false;
               ImmutableSnapshotSection snapshotBlockPhysics2 = this.compute(longVal2);
               if (snapshotBlockPhysics2 != null) {
                  immutableSnapshotSection = snapshotBlockPhysics2.compute(num4, num5, num6);
                  if (immutableSnapshotSection != null) {
                     break label20;
                  }
               }

               immutableSnapshotSection = snapshotSimulationEnvironment2.wT;
            }

            if (immutableSnapshotSection != null) {
               coarseVoxel = immutableSnapshotSection.getNext();
               if (coarseVoxel != null) {
                  return coarseVoxel;
               }
            }

            coarseVoxel = CollisionClass.sc;
         }

         return coarseVoxel;
      }

      @NotNull
      @Override
      public FallRule computeCore(int i, int j, int k) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = SnapshotSimulationEnvironment.this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag2 = false;
         FallRule coarseVoxel;
         if (!snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
            coarseVoxel = FallRule.REF.getExtra();
         } else {
            SnapshotBlockPhysics immutableSnapshotSection = null;
            label20: {
               SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
               int num4 = num;
               int num5 = num2;
               int num6 = num3;
               boolean flag3 = false;
               long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
               boolean flag4 = false;
               ImmutableSnapshotSection snapshotBlockPhysics2 = this.compute(longVal2);
               if (snapshotBlockPhysics2 != null) {
                  immutableSnapshotSection = snapshotBlockPhysics2.compute(num4, num5, num6);
                  if (immutableSnapshotSection != null) {
                     break label20;
                  }
               }

               immutableSnapshotSection = snapshotSimulationEnvironment2.wT;
            }

            if (immutableSnapshotSection != null) {
               coarseVoxel = immutableSnapshotSection.getCore();
               if (coarseVoxel != null) {
                  return coarseVoxel;
               }
            }

            coarseVoxel = FallRule.REF.getExtra();
         }

         return coarseVoxel;
      }

      @Override
      public boolean matchesMain(int i, int j, int k) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = SnapshotSimulationEnvironment.this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag2 = false;
         if (snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
            SnapshotBlockPhysics snapshotBlockPhysics2;
            BubbleColumn snapshotBlockPhysics = null;
            label26: {
               SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
               int num4 = num;
               int num5 = num2;
               int num6 = num3;
               boolean flag3 = false;
               long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
               boolean flag4 = false;
               ImmutableSnapshotSection coarseVoxel = this.compute(longVal2);
               if (coarseVoxel != null) {
                  snapshotBlockPhysics2 = coarseVoxel.compute(num4, num5, num6);
                  if (snapshotBlockPhysics2 != null) {
                     break label26;
                  }
               }

               snapshotBlockPhysics2 = snapshotSimulationEnvironment2.wT;
            }

            label21: {
               if (snapshotBlockPhysics2 != null) {
                  WaterPhysics immutableSnapshotSection = snapshotBlockPhysics2.getExt();
                  if (immutableSnapshotSection != null) {
                     snapshotBlockPhysics = immutableSnapshotSection.get();
                     break label21;
                  }
               }

               snapshotBlockPhysics = null;
            }

            if (snapshotBlockPhysics != null) {
               return true;
            }
         }

         return false;
      }

      @Override
      public boolean matches(int i, int j, int k) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = SnapshotSimulationEnvironment.this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag2 = false;
         if (snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
            SnapshotBlockPhysics snapshotBlockPhysics2;
            label25: {
               SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
               int num4 = num;
               int num5 = num2;
               int num6 = num3;
               boolean flag3 = false;
               long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
               boolean flag4 = false;
               ImmutableSnapshotSection coarseVoxel = this.compute(longVal2);
               if (coarseVoxel != null) {
                  snapshotBlockPhysics2 = coarseVoxel.compute(num4, num5, num6);
                  if (snapshotBlockPhysics2 != null) {
                     break label25;
                  }
               }

               snapshotBlockPhysics2 = snapshotSimulationEnvironment2.wT;
            }

            if (snapshotBlockPhysics2 != null ? snapshotBlockPhysics2.checkNext() : false) {
               return true;
            }
         }

         return false;
      }

      @Nullable
      @Override
      public DoorToggle computeExtra(int i, int j, int k) {
         SnapshotSimulationEnvironment snapshotSimulationEnvironment = SnapshotSimulationEnvironment.this;
         int num = i;
         int num2 = j;
         int num3 = k;
         boolean flag2 = false;
         DoorToggle immutableSnapshotSection;
         if (snapshotSimulationEnvironment.getMain().matches(num, num2, num3)) {
            SnapshotBlockPhysics snapshotBlockPhysics2 = null;
            label17: {
               SnapshotSimulationEnvironment snapshotSimulationEnvironment2 = snapshotSimulationEnvironment;
               int num4 = num;
               int num5 = num2;
               int num6 = num3;
               boolean flag3 = false;
               long longVal2 = ChunkSectionPos.asLong(num4 >> 4, num5 >> 4, num6 >> 4);
               boolean flag4 = false;
               ImmutableSnapshotSection coarseVoxel = this.compute(longVal2);
               if (coarseVoxel != null) {
                  snapshotBlockPhysics2 = coarseVoxel.compute(num4, num5, num6);
                  if (snapshotBlockPhysics2 != null) {
                     break label17;
                  }
               }

               snapshotBlockPhysics2 = snapshotSimulationEnvironment2.wT;
            }

            immutableSnapshotSection = snapshotBlockPhysics2 != null ? snapshotBlockPhysics2.get_11() : null;
         } else {
            immutableSnapshotSection = null;
         }

         return immutableSnapshotSection;
      }

      @Override
      public boolean matchesAux(int i, int j, int k, int l, int m, int n) {
         SnapshotSimulationEnvironment num3 = SnapshotSimulationEnvironment.this;
         int flag2 = i;
         int snapshotSimulationEnvironment2 = j;
         int num4 = k;
         int num5 = l;
         int num6 = m;
         int flag3 = n;
         boolean longVal2 = false;
         boolean coarseVoxel;
         if (!num3.getNext().checkNext()) {
            coarseVoxel = false;
         } else {
            int num7 = flag2 >> 4;
            int flag4 = num5 >> 4;
            if (num7 <= flag4) {
               while (true) {
                  int snapshotBlockPhysics2 = snapshotSimulationEnvironment2 >> 4;
                  int immutableSnapshotSection = num6 >> 4;
                  if (snapshotBlockPhysics2 <= immutableSnapshotSection) {
                     while (true) {
                        int snapshotBlockPhysics = num4 >> 4;
                        int num8 = flag3 >> 4;
                        if (snapshotBlockPhysics <= num8) {
                           while (true) {
                              long longVal3 = ChunkSectionPos.asLong(num7, snapshotBlockPhysics2, snapshotBlockPhysics);
                              boolean flag5 = false;
                              ImmutableSnapshotSection immutableSnapshotSection2 = this.compute(longVal3);
                              if (immutableSnapshotSection2 != null ? immutableSnapshotSection2.checkCore() : false) {
                                 return true;
                              }

                              if (snapshotBlockPhysics == num8) {
                                 break;
                              }

                              snapshotBlockPhysics++;
                           }
                        }

                        if (snapshotBlockPhysics2 == immutableSnapshotSection) {
                           break;
                        }

                        snapshotBlockPhysics2++;
                     }
                  }

                  if (num7 == flag4) {
                     break;
                  }

                  num7++;
               }
            }

            coarseVoxel = false;
         }

         return coarseVoxel;
      }

      @Override
      public boolean matches(int i, int j, int k, int l, int m, int n) {
         return SnapshotSimulationEnvironment.this.getNext().matchesSub(i, j, k, l, m, n);
      }

      @Override
      public boolean matchesAlt(int i, int j, int k) {
         return this.xm.matchesAlt(i, j, k);
      }

      @Override
      public boolean matchesNext(int i, int j, int k) {
         return this.xm.matchesNext(i, j, k);
      }

      @Override
      public void apply(int i, int j, int k, @NotNull long[][] ls) {
         Intrinsics.checkNotNullParameter(ls, "");
         SnapshotSimulationEnvironment num = SnapshotSimulationEnvironment.this;
         int num2 = i;
         int num3 = j;
         int flag2 = k;
         long[][] snapshotSimulationEnvironment2 = ls;
         boolean num4 = false;
         int num5 = num2 << 4;
         int num6 = num3 << 4;
         int flag3 = flag2 << 4;
         boolean coarseVoxel;
         if (num.getMain().matches(num5, num6, flag3) && num.getMain().matches(num5 + 15, num6 + 15, flag3 + 15)) {
            long longVal2 = ChunkSectionPos.asLong(num2, num3, flag2);
            boolean flag4 = false;
            ImmutableSnapshotSection snapshotBlockPhysics2 = this.compute(longVal2);
            if (snapshotBlockPhysics2 != null) {
               snapshotBlockPhysics2.apply(snapshotSimulationEnvironment2);
            } else {
               CellClass snapshotBlockPhysics = null;
               label24: {
                  SnapshotBlockPhysics immutableSnapshotSection = num.wT;
                  if (immutableSnapshotSection != null) {
                     snapshotBlockPhysics = immutableSnapshotSection.getSub();
                     if (snapshotBlockPhysics != null) {
                        break label24;
                     }
                  }

                  snapshotBlockPhysics = CellClass.rz;
               }

               snapshotBlockPhysics.apply(snapshotSimulationEnvironment2);
            }

            coarseVoxel = true;
         } else {
            coarseVoxel = false;
         }

         if (!coarseVoxel) {
            CoarseVoxelView.super.apply(i, j, k, ls);
         }
      }

      public final ImmutableSnapshotSection compute(long l) {
         TerrainJournal terrainJournal = this.get();
         if (terrainJournal != null) {
            long snapshotSimulationEnvironment = terrainJournal.getLong();
            if (snapshotSimulationEnvironment != this.xp) {
               this.xp = snapshotSimulationEnvironment;
               this.xq = 0L;
            }
         } else {
            Object num2 = this.xm.getObject();
            if (num2 != this.xo) {
               this.xo = num2;
               this.xq = 0L;
            }
         }

         int num3 = ((int)(l >>> 42) & 3) << 4 | ((int)l & 3) << 2 | (int)(l >>> 20) & 3;
         if ((this.xq & 1L << num3) != 0L && this.xr[num3] == l) {
            return this.xs[num3];
         }

         ImmutableSnapshotSection num = (ImmutableSnapshotSection)this.xn.invoke(l);
         this.xr[num3] = l;
         this.xs[num3] = num;
         this.xq |= 1L << num3;
         return num;
      }
   }

   public static final class StoreRef {
      @NotNull
      public volatile SectionSource xv;

      public StoreRef(@NotNull SectionSource arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.xv = arg;
      }

      @NotNull
      public final SectionSource get() {
         return this.xv;
      }

      public final void apply(@NotNull SectionSource arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         this.xv = arg;
      }
   }

   public static final class TrackedSnapshotSimulationEnvironment implements EditableEnvironment {
      public kuro.neo.pathing.world.snapshot.SnapshotSimulationEnvironment xw;

      @NotNull
      public final HashSet<VoxelPos> xx;

      public TrackedSnapshotSimulationEnvironment(HashSet<VoxelPos> hashSet, SnapshotSimulationEnvironment arg) {
         this.xw = arg.compute(bp -> computeUnit(hashSet, bp));
         this.xx = hashSet;
      }

      public TrackedSnapshotSimulationEnvironment(@NotNull SnapshotSimulationEnvironment arg) {
         this(new HashSet<>(), arg);
         Intrinsics.checkNotNullParameter(arg, "");
      }

      @NotNull
      public final Set<VoxelPos> getSet() {
         Set set2 = Collections.unmodifiableSet(new HashSet<>(this.xx));
         boolean flag2 = false;
         this.xx.clear();
         Intrinsics.checkNotNullExpressionValue(set2, "");
         return set2;
      }

      @Nullable
      @Override
      public SnapshotBlockPhysics computeAlt(int i, int j, int k) {
         return this.xw.computeAlt(i, j, k);
      }

      @NotNull
      @Override
      public EditableEnvironment compute(@NotNull Collection<CellEdit> collection) {
         Intrinsics.checkNotNullParameter(collection, "");
         return this.xw.computeAlt(collection);
      }

      public double computeDoubleMain(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.computeDoubleAux(blockPos);
      }

      public double computeDoubleAlt(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.computeDoubleAlt(blockPos);
      }

      public double computeDoubleSub(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.computeDoubleMain(blockPos);
      }

      @NotNull
      public Vec3d computeVec3dAlt(@NotNull Vec3d vec3d, @NotNull Box box, boolean bl, double d) {
         Intrinsics.checkNotNullParameter(vec3d, "");
         Intrinsics.checkNotNullParameter(box, "");
         return this.xw.computeVec3dAlt(vec3d, box, bl, d);
      }

      @Nullable
      public BlockPos computeBlockPosAlt(@NotNull Box box, @NotNull Vec3d vec3d) {
         Intrinsics.checkNotNullParameter(box, "");
         Intrinsics.checkNotNullParameter(vec3d, "");
         return this.xw.computeBlockPosAlt(box, vec3d);
      }

      public boolean matchesMain(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.matchesAux(blockPos);
      }

      public boolean matchesExtra(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.matchesMain(blockPos);
      }

      @NotNull
      @Override
      public Vec3d computeVec3d(@NotNull Vec3d vec3d, @NotNull Box box, boolean bl, double d) {
         return this.computeVec3dAlt(vec3d, box, bl, d);
      }

      @Nullable
      @Override
      public BlockPos computeBlockPos(@NotNull Box box, @NotNull Vec3d vec3d) {
         return this.computeBlockPosAlt(box, vec3d);
      }

      @Override
      public double computeDoubleCore(@NotNull BlockPos blockPos) {
         return this.computeDoubleMain(blockPos);
      }

      @Override
      public double computeDoubleExtra(@NotNull BlockPos blockPos) {
         return this.computeDoubleAlt(blockPos);
      }

      @Override
      public double computeDoubleNext(@NotNull BlockPos blockPos) {
         return this.computeDoubleSub(blockPos);
      }

      @Override
      public boolean matchesAlt(@NotNull BlockPos blockPos) {
         return this.matchesMain(blockPos);
      }

      @Override
      public boolean matchesExtra(@NotNull Box box) {
         return this.matchesSub(box);
      }

      @Override
      public boolean matches(@NotNull Box box) {
         return this.matchesMain(box);
      }

      @Override
      public boolean matchesNext(@NotNull Box box) {
         return this.matchesAlt(box);
      }

      public boolean matchesSub(@NotNull Box box) {
         Intrinsics.checkNotNullParameter(box, "");
         return this.xw.matchesSub(box);
      }

      public double computeDoubleAux(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.computeDoubleSub(blockPos);
      }

      public boolean matchesAux(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.matchesExtra(blockPos);
      }

      public boolean matches(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.matchesNext(blockPos);
      }

      public boolean matchesAux(int i, int j, int k, int l, int m, int n) {
         return this.xw.matches(i, j, k, l, m, n);
      }

      public boolean matchesNext(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.matches(blockPos);
      }

      @NotNull
      public FallRule computeNext(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.computeAlt(blockPos);
      }

      public boolean matchesAlt(int i, int j, int k, int l, int m, int n) {
         return this.xw.matchesExt(i, j, k, l, m, n);
      }

      @Nullable
      public WaterPhysics computeAlt(@NotNull BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         return this.xw.computeNext(blockPos);
      }

      public boolean matchesSub(int i, int j, int k, int l, int m, int n) {
         return this.xw.matches_10(i, j, k, l, m, n);
      }

      public boolean matches(int i, int j, int k, int l, int m, int n) {
         return this.xw.matchesEx(i, j, k, l, m, n);
      }

      public boolean matchesMain(@NotNull Box box) {
         Intrinsics.checkNotNullParameter(box, "");
         return this.xw.matchesMain(box);
      }

      public boolean matchesAlt(@NotNull Box box) {
         Intrinsics.checkNotNullParameter(box, "");
         return this.xw.matchesAlt(box);
      }

      public static final Unit computeUnit(HashSet hashSet, BlockPos blockPos) {
         Intrinsics.checkNotNullParameter(blockPos, "");
         hashSet.add(new VoxelPos(blockPos.getX(), blockPos.getY(), blockPos.getZ()));
         return Unit.INSTANCE;
      }
   }

   @NotNull
   @Override
   public EditableEnvironment compute(@NotNull Collection<CellEdit> collection) {
      return this.computeAlt(collection);
   }

   public static final SnapshotBlockPhysics compute(SnapshotSimulationEnvironment self) {
      return self.wT;
   }

   public static final SectionSource computeAlt(SnapshotSimulationEnvironment self) {
      return self.getNext();
   }

   public static final SnapshotSimulationEnvironment compute(SnapshotSimulationEnvironment self, Function1<? super BlockPos, Unit> function1) {
      return self.compute(function1);
   }
}
