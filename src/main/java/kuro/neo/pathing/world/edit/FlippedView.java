package kuro.neo.pathing.world.edit;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.physics.FallRule;
import kuro.neo.pathing.physics.WaterPhysics;
import kuro.neo.pathing.world.CellClass;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.CollisionClass;
import kuro.neo.pathing.world.Medium;
import kuro.neo.pathing.world.TerrainJournal;
import kuro.neo.pathing.world.snapshot.DoorToggle;
import kuro.neo.pathing.world.snapshot.SnapshotBlockPhysics;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FlippedView implements CoarseVoxelView {
   @NotNull
   public final CoarseVoxelView uj;
   @NotNull
   public final Long2ObjectMap<SnapshotBlockPhysics> uk;

   public FlippedView(@NotNull CoarseVoxelView arg, @NotNull Long2ObjectMap<SnapshotBlockPhysics> long2ObjectMap) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(long2ObjectMap, "");
      this.uj = arg;
      this.uk = long2ObjectMap;
   }

   public final SnapshotBlockPhysics computeAlt(int i, int j, int k) {
      return (SnapshotBlockPhysics)this.uk.get(BlockPos.asLong(i, j, k));
   }

   @NotNull
   @Override
   public CoarseVoxel computeNext(int i, int j, int k) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(i, j, k);
      if (snapshotBlockPhysics != null) {
         SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
         boolean flag = false;
         CoarseVoxel coarseVoxel = snapshotBlockPhysics2.get_10() == null ? snapshotBlockPhysics2.get_13() : CoarseVoxel.rD.getNext();
         if (coarseVoxel != null) {
            return coarseVoxel;
         }
      }

      return this.uj.computeNext(i, j, k);
   }

   @Nullable
   @Override
   public VoxelShape computeVoxelShape(int i, int j, int k) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(i, j, k);
      if (snapshotBlockPhysics != null) {
         VoxelShape voxelShape = snapshotBlockPhysics.getVoxelShapeMain();
         if (voxelShape != null) {
            return voxelShape;
         }
      }

      return this.uj.computeVoxelShape(i, j, k);
   }

   @Nullable
   @Override
   public double[] computeAux(int i, int j, int k) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(i, j, k);
      if (snapshotBlockPhysics != null) {
         double[] dValArr = snapshotBlockPhysics.getAlt();
         if (dValArr != null) {
            return dValArr;
         }
      }

      return this.uj.computeAux(i, j, k);
   }

   @NotNull
   @Override
   public CollisionClass computeMain(int i, int j, int k) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(i, j, k);
      if (snapshotBlockPhysics != null) {
         CollisionClass collisionClass = snapshotBlockPhysics.getNext();
         if (collisionClass != null) {
            return collisionClass;
         }
      }

      return this.uj.computeMain(i, j, k);
   }

   @NotNull
   @Override
   public Medium compute(int i, int j, int k) {
      return this.computeNext(i, j, k).get();
   }

   @Override
   public boolean matchesMain(int i, int j, int k) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(i, j, k);
      boolean flag;
      if (snapshotBlockPhysics != null) {
         SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
         boolean flag2 = false;
         WaterPhysics waterPhysics = snapshotBlockPhysics2.getExt();
         flag = (waterPhysics != null ? waterPhysics.get() : null) != null;
      } else {
         flag = this.uj.matchesMain(i, j, k);
      }

      return flag;
   }

   @Override
   public boolean matches(int i, int j, int k) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(i, j, k);
      return snapshotBlockPhysics != null ? snapshotBlockPhysics.checkNext() : this.uj.matches(i, j, k);
   }

   @NotNull
   @Override
   public FallRule computeCore(int i, int j, int k) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(i, j, k);
      if (snapshotBlockPhysics != null) {
         FallRule fallRule = snapshotBlockPhysics.getCore();
         if (fallRule != null) {
            return fallRule;
         }
      }

      return this.uj.computeCore(i, j, k);
   }

   @Nullable
   @Override
   public DoorToggle computeExtra(int i, int j, int k) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(i, j, k);
      if (snapshotBlockPhysics != null) {
         DoorToggle doorToggle = snapshotBlockPhysics.get_11();
         if (doorToggle != null) {
            return doorToggle;
         }
      }

      return this.uj.computeExtra(i, j, k);
   }

   @Nullable
   @Override
   public Double computeDoubleAlt(int i, int j, int k) {
      Double dObj = this.computeNext(i, j, k).getDoubleCore();
      if (dObj != null) {
         double dVal = dObj.doubleValue();
         boolean flag = false;
         return dVal;
      } else {
         dObj = this.computeNext(i, j - 1, k).getDoubleMain();
         double dVal2 = dObj.doubleValue();
         boolean flag2 = false;
         return dVal2 > 0.0 && dVal2 < 1.0 ? dObj : null;
      }
   }

   @Override
   public double computeDouble(int i, int j, int k) {
      Double dObj = this.computeDoubleAlt(i, j, k);
      return (dObj != null ? dObj : 1.0) - 1.0;
   }

   @NotNull
   @Override
   public CellClass computeSub(int i, int j, int k) {
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(i, j, k);
      if (snapshotBlockPhysics != null) {
         CellClass cellClass = snapshotBlockPhysics.getSub();
         if (cellClass != null) {
            return cellClass;
         }
      }

      return this.uj.computeSub(i, j, k);
   }

   @Override
   public void apply(int i, int j, int k, @NotNull long[][] ls) {
      Intrinsics.checkNotNullParameter(ls, "");
      int num = i << 4;
      int num2 = j << 4;
      int num3 = k << 4;

      for (int num4 = 0; num4 < 4096; num4++) {
         this.computeSub(num + (num4 & 15), num2 + (num4 >>> 8), num3 + (num4 >>> 4 & 15)).apply(ls, num4);
      }
   }

   @NotNull
   @Override
   public CoarseVoxelView getAlt() {
      return this;
   }

   @NotNull
   @Override
   public Object getObjectAlt() {
      return this;
   }

   @Nullable
   @Override
   public Object getObject() {
      return null;
   }

   @Nullable
   @Override
   public TerrainJournal get() {
      return null;
   }

   @Override
   public boolean matchesSub(int i, int j, int k) {
      return this.uj.matchesSub(i, j, k);
   }

   @Override
   public boolean matches(int i, int j, int k, int l, int m, int n) {
      return this.uj.matches(i, j, k, l, m, n);
   }

   @Override
   public boolean matchesAux(int i, int j, int k, int l, int m, int n) {
      return this.uj.matchesAux(i, j, k, l, m, n);
   }

   @Override
   public boolean matchesAlt(int i, int j, int k) {
      return this.uj.matchesAlt(i, j, k);
   }

   @Override
   public boolean matchesNext(int i, int j, int k) {
      return this.uj.matchesNext(i, j, k);
   }

   @Override
   public void apply(@NotNull Function1<? super Long, Unit> function1) {
      Intrinsics.checkNotNullParameter(function1, "");
      this.uj.apply(function1);
   }

   @NotNull
   @Override
   public IntRange getIntRange() {
      return this.uj.getIntRange();
   }

   @Override
   public boolean matchesAlt(int i, int j, int k, int l, int m, int n) {
      return this.uj.matchesAlt(i, j, k, l, m, n);
   }

   @Override
   public boolean check() {
      return this.uj.check();
   }

   @Override
   public boolean matchesSub(int i, int j, int k, int l, int m, int n) {
      return this.uj.matchesSub(i, j, k, l, m, n);
   }

   @Override
   public boolean checkAlt() {
      return this.uj.checkAlt();
   }
}
