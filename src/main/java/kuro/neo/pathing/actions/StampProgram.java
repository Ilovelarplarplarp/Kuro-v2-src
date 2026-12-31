package kuro.neo.pathing.actions;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.launch.LaunchSolution;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView;
import net.minecraft.util.shape.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StampProgram {
   @NotNull
   public static final StampProgram.Companion REF = new StampProgram.Companion();
   @NotNull
   public final List<StampProgram.Clause> list;
   @NotNull
   public final Set<VoxelPos> set;
   @Nullable
   public final List<StampProgram.Candidate> listAlt;
   @Nullable
   public final StampProgram.Clause ref;
   @NotNull
   public int[] countArray;
   @NotNull
   public final List<List<StampProgram.Candidate>> listNext;
   public static final int COUNT = 3;
   public static final int COUNTAlt = 7;
   @NotNull
   public static final List<CoarseVoxel> LIST;
   public static final int COUNTNext;
   public static final int COUNTMain;
   public static final int COUNTSub;

   public StampProgram(
      @NotNull List<StampProgram.Clause> list,
      @NotNull Set<VoxelPos> set,
      @Nullable List<StampProgram.Candidate> list2,
      @Nullable StampProgram.Clause arg,
      @NotNull int[] is,
      @NotNull List<? extends List<StampProgram.Candidate>> list3
   ) {
      super();
      Intrinsics.checkNotNullParameter(list, "");
      Intrinsics.checkNotNullParameter(set, "");
      Intrinsics.checkNotNullParameter(is, "");
      Intrinsics.checkNotNullParameter(list3, "");
      this.list = list;
      this.set = set;
      this.listAlt = list2;
      this.ref = arg;
      this.countArray = is;
      this.listNext = (List)list3;
   }

   @NotNull
   public final List<StampProgram.Clause> getList() {
      return this.list;
   }

   @NotNull
   public final Set<VoxelPos> getSet() {
      return this.set;
   }

   @Nullable
   public final List<StampProgram.Candidate> getListNext() {
      return this.listAlt;
   }

   @Nullable
   public final StampProgram.Clause get() {
      return this.ref;
   }

   @NotNull
   public final int[] getAlt() {
      return this.countArray;
   }

   @NotNull
   public final List<List<StampProgram.Candidate>> getListAlt() {
      return this.listNext;
   }

   static {
      CoarseVoxel[] coarseVoxelArr = new CoarseVoxel[]{
         CoarseVoxel.rD.getCore(), CoarseVoxel.rD.get(), CoarseVoxel.rD.getNext(), CoarseVoxel.rD.getAlt(), CoarseVoxel.rD.getExtra()
      };
      LIST = CollectionsKt.listOf(coarseVoxelArr);
      COUNTNext = LIST.size();
      COUNTMain = LIST.indexOf(CoarseVoxel.rD.getAlt());
      COUNTSub = LIST.indexOf(CoarseVoxel.rD.getExtra());
   }

   public static final class AssignedCells implements CoarseVoxelView {
      @NotNull
      public final List<VoxelPos> list;
      public final int count;
      public boolean flag;

      public AssignedCells(@NotNull List<VoxelPos> list, int i) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         this.list = list;
         this.count = i;
      }

      public final boolean checkNext() {
         return this.flag;
      }

      public final void apply(boolean bl) {
         this.flag = bl;
      }

      @NotNull
      @Override
      public CoarseVoxel computeNext(int i, int j, int k) {
         int num = this.list.indexOf(new VoxelPos(i, j, k));
         if (num < 0) {
            this.flag = true;
            return CoarseVoxel.rD.getCore();
         } else {
            return StampProgram.LIST.get(StampProgram.Clause.REF.computeInt(this.count, num));
         }
      }

      @Nullable
      @Override
      public VoxelShape computeVoxelShape(int i, int j, int k) {
         this.flag = true;
         return null;
      }

      @Override
      public boolean matches(int i, int j, int k) {
         this.flag = true;
         return false;
      }
   }

   public static final class Candidate {
      @NotNull
      public final LaunchSolution ref;
      @NotNull
      public final List<VoxelPos> list;
      @NotNull
      public final List<VoxelPos> listAlt;
      public final double value;
      public final boolean flag;
      public final boolean flagAlt;
      @NotNull
      public final List<VoxelPos> listNext;

      public Candidate(
         @NotNull LaunchSolution arg,
         @NotNull List<VoxelPos> list,
         @NotNull List<VoxelPos> list2,
         double d,
         boolean bl,
         boolean bl2,
         @NotNull List<VoxelPos> list3
      ) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(list2, "");
         Intrinsics.checkNotNullParameter(list3, "");
         this.ref = arg;
         this.list = list;
         this.listAlt = list2;
         this.value = d;
         this.flag = bl;
         this.flagAlt = bl2;
         this.listNext = list3;
      }

      @NotNull
      public final LaunchSolution get() {
         return this.ref;
      }

      @NotNull
      public final List<VoxelPos> getList() {
         return this.list;
      }

      @NotNull
      public final List<VoxelPos> getListAlt() {
         return this.listAlt;
      }

      public final double getDouble() {
         return this.value;
      }

      public final boolean checkAlt() {
         return this.flag;
      }

      public final boolean check() {
         return this.flagAlt;
      }

      @NotNull
      public final List<VoxelPos> getListNext() {
         return this.listNext;
      }

      public final boolean matches(boolean bl) {
         return bl ? this.flagAlt : this.flag;
      }
   }

   public static final class Clause {
      @NotNull
      public static final StampProgram.Clause.Companion REF = new StampProgram.Clause.Companion();
      @NotNull
      public final List<VoxelPos> list;
      @NotNull
      public final boolean[] flagArray;
      @Nullable
      public int[] countArray;

      public Clause(@NotNull List<VoxelPos> list, @NotNull boolean[] bls) {
         super();
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(bls, "");
         this.list = list;
         this.flagArray = bls;
         StampProgram.Clause clause = this;
         StampProgram.Clause clause2 = this;
         boolean flag2 = false;
         int[] numArr = new int[clause.list.size()];
         int num = 0;
         int num2 = 0;

         for (int num3 = clause.flagArray.length; num2 < num3; num2++) {
            if (clause.flagArray[num2]) {
               num++;
               int num4 = 0;

               for (int num5 = clause.list.size(); num4 < num5; num4++) {
                  numArr[num4] |= 1 << REF.computeInt(num2, num4);
               }
            }
         }

         boolean flag3;
         int[] numArr2 = null;
         label33: {
            numArr2 = numArr;
            int[] numArr3 = numArr2;
            boolean flag4 = false;
            if (num != 0) {
               int[] numArr4 = numArr3;
               byte byteVal = 1;
               boolean flag5 = false;
               int num6 = byteVal;
               int num7 = 0;

               for (int num8 = numArr4.length; num7 < num8; num7++) {
                  int num9 = numArr4[num7];
                  int num10 = num9;
                  int num11 = num6;
                  boolean flag6 = false;
                  num6 = num11 * Integer.bitCount(num10);
               }

               if (num6 != num) {
                  flag3 = false;
                  break label33;
               }
            }

            flag3 = true;
         }

         clause2.countArray = flag3 ? numArr2 : null;
      }

      @NotNull
      public final List<VoxelPos> getList() {
         return this.list;
      }

      @NotNull
      public final boolean[] get() {
         return this.flagArray;
      }

      @Nullable
      public final int[] getAlt() {
         return this.countArray;
      }

      public static final class Companion {
         public Companion() {
         }

         @Nullable
         public final StampProgram.Clause compute(@NotNull List<VoxelPos> list, @NotNull Function1<? super CoarseVoxelView, Boolean> function1) {
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(function1, "");
            boolean[] clause = new boolean[1 << 3 * list.size()];
            int flag2 = 0;

            for (int numArr = clause.length; flag2 < numArr; flag2++) {
               Iterable num = (Iterable)CollectionsKt.getIndices(list);
               boolean num2 = false;
               boolean flag3;
               if (num instanceof Collection && ((Collection)num).isEmpty()) {
                  flag3 = false;
               } else {
                  label47: {
                     Iterator num3 = num.iterator();

                     while (num3.hasNext()) {
                        int num4 = ((IntIterator)num3).nextInt();
                        int num5 = num4;
                        boolean byteVal = false;
                        if (StampProgram.Clause.REF.computeInt(flag2, num5) >= StampProgram.LIST.size()) {
                           flag3 = true;
                           break label47;
                        }
                     }

                     flag3 = false;
                  }
               }

               if (!flag3) {
                  StampProgram.AssignedCells flag5 = new StampProgram.AssignedCells(list, flag2);
                  clause[flag2] = (Boolean)function1.invoke(flag5);
                  if (flag5.checkNext()) {
                     return null;
                  }
               }
            }

            return new StampProgram.Clause(list, clause);
         }

         public final int computeInt(int i, int j) {
            return i >>> 3 * j & 7;
         }

         public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
         }
      }
   }

   public static final class Companion {
      public Companion() {
      }

      public final int getIntNext() {
         return StampProgram.COUNTNext;
      }

      public final int getInt() {
         return StampProgram.COUNTMain;
      }

      public final int getIntAlt() {
         return StampProgram.COUNTSub;
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
