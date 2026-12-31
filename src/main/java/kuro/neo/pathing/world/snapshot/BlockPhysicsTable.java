package kuro.neo.pathing.world.snapshot;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.physics.BubbleColumn2;
import kuro.neo.pathing.physics.WaterPhysics;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import net.minecraft.world.EmptyBlockView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlockPhysicsTable {
   @NotNull
   public static final BlockPhysicsTable.Companion uF = new BlockPhysicsTable.Companion();
   @NotNull
   public final HazardRules uG;
   @NotNull
   public final ConcurrentHashMap<BlockState, BlockPhysicsTable.Entry> uH;
   @NotNull
   public final ConcurrentHashMap<BlockPhysicsTable.WaterKey, SnapshotBlockPhysics> uI;
   @NotNull
   public final ConcurrentHashMap<SnapshotBlockPhysics, SnapshotBlockPhysics> uJ;
   public static final int uK = 1;
   public static final int uL = 2;
   public static final int uM = 4;
   public static final int uN = 8;
   public static final int uO = 16;
   public static final int uP = 32;
   public static final int uQ = 63;
   @NotNull
   public static final ConcurrentHashMap<HazardRules, BlockPhysicsTable> uR = new ConcurrentHashMap<>();

   public BlockPhysicsTable(HazardRules arg) {
      this.uG = arg;
      this.uH = new ConcurrentHashMap<>();
      this.uI = new ConcurrentHashMap<>();
      this.uJ = new ConcurrentHashMap<>();
   }

   @NotNull
   public final HazardRules get() {
      return this.uG;
   }

   @NotNull
   public final BlockPhysicsTable.Entry computeAlt(@NotNull BlockState blockState) {
      Intrinsics.checkNotNullParameter(blockState, "");
      BlockPhysicsTable.Entry mapEntry = this.uH.get(blockState);
      if (mapEntry == null) {
         mapEntry = this.uH.computeIfAbsent(blockState, bs -> this.compute(bs));
         Intrinsics.checkNotNullExpressionValue(mapEntry, "");
         mapEntry = mapEntry;
      }

      return mapEntry;
   }

   @NotNull
   public final SnapshotBlockPhysics compute(@NotNull BlockState blockState, @NotNull BlockView blockView, @NotNull BlockPos blockPos) {
      Intrinsics.checkNotNullParameter(blockState, "");
      Intrinsics.checkNotNullParameter(blockView, "");
      Intrinsics.checkNotNullParameter(blockPos, "");
      BlockPhysicsTable.Entry mapEntry = this.computeAlt(blockState);
      SnapshotBlockPhysics snapshotBlockPhysics = mapEntry.get();
      if (snapshotBlockPhysics != null) {
         SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
         boolean flag = false;
         return snapshotBlockPhysics2;
      }

      if (!mapEntry.check()) {
         return this.compute(this.computeAlt(blockState, blockView, blockPos));
      }

      FluidState fluidState = blockState.getFluidState();
      Intrinsics.checkNotNullExpressionValue(fluidState, "");
      FluidState fluidState2 = fluidState;
      float fVal = fluidState2.getHeight(blockView, blockPos);
      Vec3d vec = fluidState2.getVelocity(blockView, blockPos);
      Intrinsics.checkNotNullExpressionValue(vec, "");
      BlockPhysicsTable.WaterKey waterKey = new BlockPhysicsTable.WaterKey(blockState, new WaterPhysics(fVal, vec, BubbleColumn2.compute(blockState)));
      SnapshotBlockPhysics snapshotBlockPhysics3 = this.uI.get(waterKey);
      if (snapshotBlockPhysics3 == null) {
         SnapshotBlockPhysics snapshotBlockPhysics4 = this.compute(this.computeAlt(blockState, blockView, blockPos));
         SnapshotBlockPhysics snapshotBlockPhysics5 = snapshotBlockPhysics4;
         boolean flag2 = false;
         this.uI.putIfAbsent(waterKey, snapshotBlockPhysics5);
         snapshotBlockPhysics3 = snapshotBlockPhysics4;
      }

      return snapshotBlockPhysics3;
   }

   @NotNull
   public final SnapshotBlockPhysics compute(@NotNull SnapshotBlockPhysics arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      SnapshotBlockPhysics snapshotBlockPhysics = this.uJ.putIfAbsent(arg, arg);
      if (snapshotBlockPhysics == null) {
         snapshotBlockPhysics = arg;
      }

      return snapshotBlockPhysics;
   }

   public final SnapshotBlockPhysics computeAlt(BlockState blockState, BlockView blockView, BlockPos blockPos) {
      BlockPhysicsCapture blockPhysicsCapture = BlockPhysicsCapture.uv;
      ShapeContext shapeContext = ShapeContext.absent();
      Intrinsics.checkNotNullExpressionValue(shapeContext, "");
      return blockPhysicsCapture.computeAlt(blockState, blockView, blockPos, shapeContext, this.uG);
   }

   public final BlockPhysicsTable.Entry compute(BlockState blockState) {
      BlockView blockView2 = (BlockView)EmptyBlockView.INSTANCE;
      BlockPos blockPos2 = BlockPos.ORIGIN;
      Intrinsics.checkNotNullExpressionValue(BlockPos.ORIGIN, "");
      SnapshotBlockPhysics snapshotBlockPhysics = this.computeAlt(blockState, blockView2, blockPos2);
      boolean flag = blockState.getBlock().hasDynamicBounds()
         || blockState.hasModelOffset() && snapshotBlockPhysics.checkCore()
         || this.uG.checkSub() && BlockPhysicsCapture.uv.matches(blockState);
      boolean flag2 = blockState.getFluidState().isIn(FluidTags.WATER);
      return new BlockPhysicsTable.Entry(!flag && !flag2 ? this.compute(snapshotBlockPhysics) : null, uF.computeInt(snapshotBlockPhysics), flag2 && !flag);
   }

   public static final BlockPhysicsTable.Entry compute(Function1 function1, Object object) {
      return (BlockPhysicsTable.Entry)function1.invoke(object);
   }

   public BlockPhysicsTable(HazardRules arg, DefaultConstructorMarker defaultConstructorMarker) {
      this(arg);
   }

   public static final class Companion {
      public Companion() {
      }

      @NotNull
      public final BlockPhysicsTable compute(@NotNull HazardRules arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         Object obj = BlockPhysicsTable.uR.computeIfAbsent(arg, hr -> new BlockPhysicsTable((HazardRules)hr, null));
         Intrinsics.checkNotNullExpressionValue(obj, "");
         return (BlockPhysicsTable)obj;
      }

      public final int computeInt(@NotNull SnapshotBlockPhysics arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         int num = 0;
         if (arg.get_13().checkAux()) {
            num |= 1;
         }

         if (arg.getExt() != null) {
            num = num | 2 | 32;
         }

         WaterPhysics obj = arg.getExt();
         if ((obj != null ? obj.get() : null) != null) {
            num |= 4;
         }

         if (arg.checkMain()) {
            num |= 8;
         }

         if (arg.checkNext()) {
            num |= 16;
         }

         if (arg.getCore().checkAlt() && !arg.get_13().checkAux()) {
            num |= 32;
         }

         return num;
      }

      public static final BlockPhysicsTable compute(Function1 function1, Object object) {
         return (BlockPhysicsTable)function1.invoke(object);
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }

   public static final class Entry {
      @Nullable
      public final SnapshotBlockPhysics uT;
      public final int uU;
      public final boolean uV;

      public Entry(@Nullable SnapshotBlockPhysics arg, int i, boolean bl) {
         this.uT = arg;
         this.uU = i;
         this.uV = bl;
      }

      @Nullable
      public final SnapshotBlockPhysics get() {
         return this.uT;
      }

      public final int getInt() {
         return this.uU;
      }

      public final boolean check() {
         return this.uV;
      }
   }

   public static final class WaterKey {
      @NotNull
      public final BlockState uW;
      @NotNull
      public final WaterPhysics uX;

      public WaterKey(@NotNull BlockState blockState, @NotNull WaterPhysics arg) {
         super();
         Intrinsics.checkNotNullParameter(blockState, "");
         Intrinsics.checkNotNullParameter(arg, "");
         this.uW = blockState;
         this.uX = arg;
      }

      @NotNull
      public final BlockState getBlockStateAlt() {
         return this.uW;
      }

      @NotNull
      public final WaterPhysics get() {
         return this.uX;
      }

      @NotNull
      public final BlockState getBlockState() {
         return this.uW;
      }

      @NotNull
      public final WaterPhysics getAlt() {
         return this.uX;
      }

      @NotNull
      public final BlockPhysicsTable.WaterKey compute(@NotNull BlockState blockState, @NotNull WaterPhysics arg) {
         Intrinsics.checkNotNullParameter(blockState, "");
         Intrinsics.checkNotNullParameter(arg, "");
         return new BlockPhysicsTable.WaterKey(blockState, arg);
      }

      public static BlockPhysicsTable.WaterKey compute(BlockPhysicsTable.WaterKey arg, BlockState blockState, WaterPhysics arg2, int i, Object object) {
         if ((i & 1) != 0) {
            blockState = arg.uW;
         }

         if ((i & 2) != 0) {
            arg2 = arg.uX;
         }

         return arg.compute(blockState, arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "WaterKey(state=" + this.uW + ", water=" + this.uX + ")";
      }

      @Override
      public int hashCode() {
         int num = this.uW.hashCode();
         return num * 31 + this.uX.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else if (!(object instanceof BlockPhysicsTable.WaterKey waterKey)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.uW, waterKey.uW) ? false : Intrinsics.areEqual(this.uX, waterKey.uX);
         }
      }
   }
}
