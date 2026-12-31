package kuro.neo.pathing.world.snapshot;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kuro.util.rotation.RotationApi;
import kuro.util.rotation.RotationComponent3;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.BlockView;
import net.minecraft.world.chunk.Palette;
import net.minecraft.world.chunk.PalettedContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SectionDerivation {
   @NotNull
   public static final SectionDerivation vI = new SectionDerivation();
   public static final int vJ = -1;
   public static final int vK = -2;
   public static final int vL = 256;

   @NotNull
   public final ImmutableSnapshotSection compute(
      @NotNull PalettedContainer<BlockState> palettedContainer, @NotNull BlockPhysicsTable arg, int i, int j, int k, @NotNull BlockView blockView
   ) {
      Intrinsics.checkNotNullParameter(palettedContainer, "");
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(blockView, "");
      RotationApi rotationApi = RotationComponent3.compute(palettedContainer);
      Palette palette2 = rotationApi.kuroPalette();
      if (palette2.getSize() == 1) {
         Object obj = palette2.get(0);
         Intrinsics.checkNotNullExpressionValue(obj, "");
         SnapshotBlockPhysics snapshotBlockPhysics = arg.computeAlt((BlockState)obj).get();
         if (snapshotBlockPhysics != null) {
            SnapshotBlockPhysics snapshotBlockPhysics2 = snapshotBlockPhysics;
            boolean flag = false;
            return ImmutableSnapshotSection.vs.compute(snapshotBlockPhysics2);
         }
      }

      int[] numArr = new int[4096];
      rotationApi.kuroStorage().writePaletteIndices(numArr);
      int[] numArr2;
      if (palette2.getSize() <= 256) {
         int[] numArr3 = new int[palette2.getSize()];
         int[] numArr4 = numArr3;
         boolean flag2 = false;
         java.util.Arrays.fill(numArr4, -1);
         numArr2 = numArr3;
      } else {
         numArr2 = null;
      }

      int[] numArr5 = numArr2;
      Int2IntOpenHashMap int2IntOpenHashMap;
      if (numArr5 == null) {
         Int2IntOpenHashMap int2IntOpenHashMap2 = new Int2IntOpenHashMap();
         Int2IntOpenHashMap int2IntOpenHashMap3 = int2IntOpenHashMap2;
         boolean flag3 = false;
         int2IntOpenHashMap3.defaultReturnValue(-1);
         int2IntOpenHashMap = int2IntOpenHashMap2;
      } else {
         int2IntOpenHashMap = null;
      }

      Int2IntOpenHashMap int2IntOpenHashMap4 = int2IntOpenHashMap;
      ArrayList list = new ArrayList();
      Reference2IntOpenHashMap reference2IntOpenHashMap2 = new Reference2IntOpenHashMap();
      Reference2IntOpenHashMap reference2IntOpenHashMap3 = reference2IntOpenHashMap2;
      boolean flag4 = false;
      reference2IntOpenHashMap3.defaultReturnValue(-1);
      Reference2IntOpenHashMap reference2IntOpenHashMap4 = reference2IntOpenHashMap2;
      int[] numArr6 = new int[4096];
      boolean flag5 = false;

      for (int num = 0; num < 4096; num++) {
         int num2 = numArr[num];
         int num3;
         if (numArr5 != null) {
            num3 = numArr5[num2];
         } else {
            Intrinsics.checkNotNull(int2IntOpenHashMap4);
            num3 = int2IntOpenHashMap4.get(num2);
         }

         int num4 = num3;
         if (num4 == -1) {
            Object obj2 = palette2.get(num2);
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            SnapshotBlockPhysics snapshotBlockPhysics3 = arg.computeAlt((BlockState)obj2).get();
            int num5;
            if (snapshotBlockPhysics3 != null) {
               SnapshotBlockPhysics snapshotBlockPhysics4 = snapshotBlockPhysics3;
               boolean flag6 = false;
               num5 = computeInt(reference2IntOpenHashMap4, list, snapshotBlockPhysics4);
            } else {
               num5 = -2;
            }

            num4 = num5;
            if (numArr5 != null) {
               numArr5[num2] = num4;
            } else {
               Intrinsics.checkNotNull(int2IntOpenHashMap4);
               int2IntOpenHashMap4.put(num2, num4);
            }
         }

         if (num4 == -2) {
            flag5 = true;
         }

         numArr6[num] = num4;
      }

      if (flag5) {
         Intrinsics.checkNotNull(palette2);
         SectionDerivation.SectionView sectionView = new SectionDerivation.SectionView(palette2, numArr, i, j, k, blockView);
         Mutable mutPos = new Mutable();

         for (int num6 = 0; num6 < 4096; num6++) {
            if (numArr6[num6] == -2) {
               mutPos.set(i + (num6 & 15), j + (num6 >>> 8), k + (num6 >>> 4 & 15));
               Object obj3 = palette2.get(numArr[num6]);
               Intrinsics.checkNotNullExpressionValue(obj3, "");
               numArr6[num6] = computeInt(reference2IntOpenHashMap4, list, arg.compute((BlockState)obj3, sectionView, (BlockPos)mutPos));
            }
         }
      }

      Collection coll = list;
      boolean flag7 = false;
      Collection coll2 = coll;
      return ImmutableSnapshotSection.vs.compute((SnapshotBlockPhysics[])coll2.toArray(new SnapshotBlockPhysics[0]), numArr6);
   }

   public static final int computeInt(
      Reference2IntOpenHashMap<SnapshotBlockPhysics> reference2IntOpenHashMap, ArrayList<SnapshotBlockPhysics> arrayList, SnapshotBlockPhysics arg
   ) {
      Integer numObj = reference2IntOpenHashMap.getInt(arg);
      int num = numObj.intValue();
      boolean flag = false;
      Integer numObj2 = num != -1 ? numObj : null;
      int num2;
      if ((num != -1 ? numObj : null) != null) {
         num2 = numObj2;
      } else {
         numObj = arrayList.size();
         num = numObj.intValue();
         flag = false;
         reference2IntOpenHashMap.put(arg, num);
         arrayList.add(arg);
         num2 = numObj.intValue();
      }

      return num2;
   }

   public static final class SectionView implements BlockView {
      @NotNull
      public final Palette<BlockState> vM;
      @NotNull
      public final int[] vN;
      public final int vO;
      public final int vP;
      public final int vQ;
      @NotNull
      public final BlockView vR;

      public SectionView(@NotNull Palette<BlockState> palette, @NotNull int[] is, int i, int j, int k, @NotNull BlockView blockView) {
         super();
         Intrinsics.checkNotNullParameter(palette, "");
         Intrinsics.checkNotNullParameter(is, "");
         Intrinsics.checkNotNullParameter(blockView, "");
         this.vM = palette;
         this.vN = is;
         this.vO = i;
         this.vP = j;
         this.vQ = k;
         this.vR = blockView;
      }

      @NotNull
      public BlockState getBlockState(@NotNull BlockPos pos) {
         Intrinsics.checkNotNullParameter(pos, "");
         int num = pos.getX() - this.vO;
         int num2 = pos.getY() - this.vP;
         int num3 = pos.getZ() - this.vQ;
         if ((0 <= num ? num < 16 : false) && (0 <= num2 ? num2 < 16 : false) && (0 <= num3 ? num3 < 16 : false)) {
            Object obj = this.vM.get(this.vN[num2 << 8 | num3 << 4 | num]);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            return (BlockState)obj;
         } else {
            BlockState state = this.vR.getBlockState(pos);
            Intrinsics.checkNotNullExpressionValue(state, "");
            return state;
         }
      }

      @NotNull
      public FluidState getFluidState(@NotNull BlockPos pos) {
         Intrinsics.checkNotNullParameter(pos, "");
         FluidState state = this.getBlockState(pos).getFluidState();
         Intrinsics.checkNotNullExpressionValue(state, "");
         return state;
      }

      @Nullable
      public BlockEntity getBlockEntity(@NotNull BlockPos pos) {
         Intrinsics.checkNotNullParameter(pos, "");
         return this.vR.getBlockEntity(pos);
      }

      public int getHeight() {
         return this.vR.getHeight();
      }

      public int getBottomY() {
         return this.vR.getBottomY();
      }
   }
}
