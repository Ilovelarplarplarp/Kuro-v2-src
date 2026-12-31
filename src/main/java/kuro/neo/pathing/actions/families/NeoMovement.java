package kuro.neo.pathing.actions.families;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kuro.neo.pathing.actions.CellCondition;
import kuro.neo.pathing.actions.CellPredicate;
import kuro.neo.pathing.actions.CoarseEdge;
import kuro.neo.pathing.actions.CompletionContext;
import kuro.neo.pathing.actions.ControlProgram;
import kuro.neo.pathing.actions.DecisionContext2;
import kuro.neo.pathing.actions.Movement;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.NeoTerrain;
import kuro.neo.pathing.actions.ProgramContext;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.actions.StanceRules;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.actions.TrajectoryDecision;
import kuro.neo.pathing.actions.control.NeoProgram;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.core.VoxelPos;
import kuro.neo.pathing.world.CoarseVoxel;
import kuro.neo.pathing.world.CoarseVoxelView;
import kuro.neo.pathing.world.Medium;
import org.jetbrains.annotations.NotNull;

public final class NeoMovement implements Movement {
   @NotNull
   public static final NeoMovement REF = new NeoMovement();
   @NotNull
   public static final String TEXT = MovementId.REF.getText_13();
   public static final double VALUE = 90.0;
   @NotNull
   public static final CellPredicate REFAlt = NeoMovement::matchesNext;
   @NotNull
   public static final CellPredicate REFNext = NeoMovement::matchesAlt;
   @NotNull
   public static final CellPredicate REFMain = NeoMovement::matches;
   @NotNull
   public static final List<NeoMovement.Variant> LIST;
   @NotNull
   public static final List<Pair<Double, Double>> LISTAlt;
   public static final double VALUEAlt = 0.04;
   public static final int COUNT = 2;
   public static final int COUNTAlt = 3;

   @NotNull
   @Override
   public String getText() {
      return TEXT;
   }

   @NotNull
   @Override
   public List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list4 = CollectionsKt.createListBuilder();
      List list5 = list4;
      boolean flag = false;
      SimpleMoveOptions simpleMoveOptions = arg.getAlt();
      if (simpleMoveOptions.checkCore() && simpleMoveOptions.checkMain()) {
         for (Pair pair : StanceRules.REF.getList()) {
            int num = ((Number)pair.component1()).intValue();
            int num2 = ((Number)pair.component2()).intValue();

            for (Pair pair2 : REF.computeList(num, num2)) {
               int num3 = ((Number)pair2.component1()).intValue();
               int num4 = ((Number)pair2.component2()).intValue();

               for (NeoMovement.Variant variant : LIST) {
                  VoxelPos voxelPos = variant.get();
                  list5.add(
                     new TemplateSpec(
                        num * voxelPos.getIntExtra() + num3 * voxelPos.getInt(),
                        voxelPos.getIntAlt(),
                        num2 * voxelPos.getIntExtra() + num4 * voxelPos.getInt(),
                        REF.getText(),
                        variant.getDouble() + simpleMoveOptions.getDoubleSub(),
                        variant.computeList(num, num2, num3, num4),
                        null,
                        null,
                        null,
                        REFAlt,
                        0.0,
                        1472,
                        null
                     )
                  );
               }
            }
         }
      }

      return CollectionsKt.build(list4);
   }

   @NotNull
   @Override
   public List<TrajectoryDecision> computeList(@NotNull DecisionContext2 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseEdge coarseEdge = arg.getNext();
      Stance stance = coarseEdge.getSub();
      if (!REFAlt.matches(arg.getMain(), stance.getIntExtra(), stance.getIntSub(), stance.getInt())) {
         return CollectionsKt.emptyList();
      }

      List list4 = CollectionsKt.createListBuilder();
      List list5 = list4;
      boolean flag = false;

      for (Pair pair : StanceRules.REF.getList()) {
         int num = ((Number)pair.component1()).intValue();
         int num2 = ((Number)pair.component2()).intValue();

         for (Pair pair2 : REF.computeList(num, num2)) {
            int num3 = ((Number)pair2.component1()).intValue();
            int num4 = ((Number)pair2.component2()).intValue();

            for (NeoMovement.Variant variant : LIST) {
               VoxelPos voxelPos = variant.get();
               if (coarseEdge.getCore().getIntSub() - stance.getIntSub() == voxelPos.getIntAlt()
                  && coarseEdge.getCore().getIntExtra() - stance.getIntExtra() == num * voxelPos.getIntExtra() + num3 * voxelPos.getInt()
                  && coarseEdge.getCore().getInt() - stance.getInt() == num2 * voxelPos.getIntExtra() + num4 * voxelPos.getInt()) {
                  List list6 = variant.computeList(num, num2, num3, num4);
                  boolean flag2 = false;
                  boolean flag3;
                  if (list6 instanceof Collection && ((Collection)list6).isEmpty()) {
                     flag3 = true;
                  } else {
                     Iterator iter = list6.iterator();

                     while (true) {
                        if (!iter.hasNext()) {
                           flag3 = true;
                           break;
                        }

                        Object obj = iter.next();
                        CellCondition cellCondition = (CellCondition)obj;
                        boolean flag4 = false;
                        if (!cellCondition.matches(arg.getMain(), stance.getIntExtra(), stance.getIntSub(), stance.getInt())) {
                           flag3 = false;
                           break;
                        }
                     }
                  }

                  if (flag3) {
                     NeoTerrain neoTerrain = REF.compute(arg.getMain(), stance, num, num2, num3, num4, voxelPos);

                     for (Pair pair3 : LISTAlt) {
                        double dVal = ((Number)pair3.component1()).doubleValue();
                        double dVal2 = ((Number)pair3.component2()).doubleValue();
                        list5.add(new TrajectoryDecision.Neo(coarseEdge.getCore(), num, num2, num3, num4, neoTerrain, dVal, dVal2, null, 256, null));
                     }
                  }
               }
            }
         }
      }

      return CollectionsKt.build(list4);
   }

   @Override
   public boolean checkAlt() {
      return true;
   }

   @NotNull
   @Override
   public ControlProgram compute(@NotNull ProgramContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      TrajectoryDecision trajectoryDecision = arg.getSub();
      Intrinsics.checkNotNull(trajectoryDecision);
      return new NeoProgram((TrajectoryDecision.Neo)trajectoryDecision, arg);
   }

   @Override
   public boolean matches(@NotNull CompletionContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.getAlt().checkNext() && Intrinsics.areEqual(arg.get(), arg.getNext().getAlt());
   }

   public final List<Pair<Integer, Integer>> computeList(int i, int j) {
      Pair[] pairArr = new Pair[]{TuplesKt.to(-j, i), TuplesKt.to(j, -i)};
      return CollectionsKt.listOf(pairArr);
   }

   public final NeoTerrain compute(CoarseVoxelView arg, Stance arg2, int i, int j, int k, int l, VoxelPos arg3) {
      int num = Math.min(arg3.getIntAlt(), 0) - 1;
      int num2 = Math.max(arg3.getInt(), 1);
      return NeoTerrain.REF.compute(-2, -2, num, arg3.getIntExtra() + 4 + 1, num2 + 4 + 1, 3 - num + 1, (x, y, z) -> compute(arg, arg2, x, y, z, num, num2, arg3.getIntExtra(), num2));
   }

   public final NeoMovement.Variant compute(int i, int j, int k, double d, List<VoxelPos> list) {
      VoxelPos voxelPos = new VoxelPos(i, j, 0);
      Iterable items = (Iterable)(new IntRange(1, k));
      VoxelPos voxelPos2 = voxelPos;
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list4 = new ArrayList();
      boolean flag2 = false;
      Iterator iter = items2.iterator();

      while (iter.hasNext()) {
         int num = ((IntIterator)iter).nextInt();
         int num2 = num;
         boolean flag3 = false;
         VoxelPos[] voxelPosArr = new VoxelPos[]{new VoxelPos(num2, 1, 0), new VoxelPos(num2, 0, 0)};
         Iterable items3 = CollectionsKt.listOf(voxelPosArr);
         CollectionsKt.addAll(list4, items3);
      }

      List list5 = list4;
      List list6 = CollectionsKt.listOf(new VoxelPos(0, -1, 1));
      List list7 = list;
      double dVal = d;
      List list8 = list6;
      List list9 = list5;
      VoxelPos voxelPos3 = voxelPos2;
      return new NeoMovement.Variant(voxelPos3, list9, list8, dVal, list7);
   }

   public final List<VoxelPos> computeList(int... is) {
      Iterable items = CollectionsKt.chunked(ArraysKt.toList(is), 3);
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
      boolean flag2 = false;

      for (Object obj : items2) {
         List list5 = (List)obj;
         ArrayList list6 = list4;
         boolean flag3 = false;
         int num = ((Number)list5.get(0)).intValue();
         int num2 = ((Number)list5.get(1)).intValue();
         int num3 = ((Number)list5.get(2)).intValue();
         list6.add(new VoxelPos(num, num2, num3));
      }

      return list4;
   }

   public static final byte compute(CoarseVoxelView arg, Stance arg2, int i, int j, int k, int l, int m, int n, int o) {
      CoarseVoxel coarseVoxel = arg.computeNext(arg2.getIntExtra() + i * m + j * n, arg2.getIntSub() + o, arg2.getInt() + k * m + l * n);
      return (byte)(coarseVoxel.checkNext() && coarseVoxel.get() == Medium.tz && coarseVoxel.getDoubleNext() == 1.0
         ? 0
         : (!coarseVoxel.checkMain() && coarseVoxel.get() == Medium.tC && !coarseVoxel.checkAux() ? 1 : 2));
   }

   public static final boolean matchesNext(CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseVoxel coarseVoxel = arg.computeNext(i, j, k);
      boolean flag = false;
      return coarseVoxel.checkNext() && coarseVoxel.get() == Medium.tz;
   }

   public static final boolean matchesAlt(CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      return arg.computeNext(i, j, k).checkNext();
   }

   public static final boolean matches(CoarseVoxelView arg, int i, int j, int k) {
      Intrinsics.checkNotNullParameter(arg, "");
      CoarseVoxel coarseVoxel = arg.computeNext(i, j, k);
      boolean flag = false;
      return !coarseVoxel.checkMain() && coarseVoxel.get() == Medium.tC;
   }

   static {
      NeoMovement.Variant[] variantArr = new NeoMovement.Variant[8];
      int[] numArr = new int[]{
         0, 0, 1, 1, 0, 1, 2, 0, 0, 2, 0, 1, 0, 1, 0, 0, 1, 1, 1, 1, 1, 2, 1, 0, 2, 1, 1, 0, 2, 1, 1, 2, 1, 2, 2, 0, 2, 2, 1, 1, 3, 1, 2, 3, 1
      };
      variantArr[0] = REF.compute(2, 0, 1, 16.0, REF.computeList(numArr));
      numArr = new int[]{0, 0, 1, 1, 0, 1, 0, 1, 0, 0, 1, 1, 1, 1, 1, 2, 1, 0, 2, 1, 1, 0, 2, 1, 1, 2, 1, 2, 2, 0, 2, 2, 1, 1, 3, 1, 2, 3, 1};
      variantArr[1] = REF.compute(2, 1, 1, 15.0, REF.computeList(numArr));
      numArr = new int[]{2, -1, 0, 2, -1, 1, 0, 0, 1, 1, 0, 1, 2, 0, 0, 2, 0, 1, 0, 1, 0, 0, 1, 1, 1, 1, 1, 2, 1, 0, 2, 1, 1, 0, 2, 1, 1, 2, 1, 2, 2, 1, 1, 3, 1};
      variantArr[2] = REF.compute(2, -1, 1, 17.0, REF.computeList(numArr));
      numArr = new int[]{
         0,
         0,
         1,
         1,
         0,
         1,
         2,
         0,
         0,
         2,
         0,
         1,
         3,
         0,
         0,
         3,
         0,
         1,
         0,
         1,
         0,
         0,
         1,
         1,
         1,
         1,
         1,
         2,
         1,
         0,
         2,
         1,
         1,
         3,
         1,
         0,
         3,
         1,
         1,
         0,
         2,
         1,
         1,
         2,
         1,
         2,
         2,
         0,
         2,
         2,
         1,
         1,
         3,
         1,
         2,
         3,
         1
      };
      variantArr[3] = REF.compute(3, 0, 1, 16.0, REF.computeList(numArr));
      numArr = new int[]{
         2,
         -1,
         0,
         2,
         -1,
         1,
         3,
         -1,
         0,
         3,
         -1,
         1,
         0,
         0,
         1,
         1,
         0,
         1,
         2,
         0,
         0,
         2,
         0,
         1,
         3,
         0,
         0,
         3,
         0,
         1,
         0,
         1,
         0,
         0,
         1,
         1,
         1,
         1,
         1,
         2,
         1,
         0,
         2,
         1,
         1,
         3,
         1,
         0,
         3,
         1,
         1,
         0,
         2,
         1,
         1,
         2,
         1,
         2,
         2,
         0,
         2,
         2,
         1,
         1,
         3,
         1,
         2,
         3,
         1
      };
      variantArr[4] = REF.compute(3, -1, 1, 18.0, REF.computeList(numArr));
      numArr = new int[]{
         0,
         0,
         1,
         1,
         0,
         1,
         2,
         0,
         1,
         3,
         0,
         0,
         3,
         0,
         1,
         0,
         1,
         0,
         0,
         1,
         1,
         1,
         1,
         1,
         2,
         1,
         1,
         3,
         1,
         0,
         3,
         1,
         1,
         0,
         2,
         1,
         1,
         2,
         1,
         2,
         2,
         1,
         3,
         2,
         1,
         1,
         3,
         1,
         2,
         3,
         1
      };
      variantArr[5] = REF.compute(3, 0, 2, 17.0, REF.computeList(numArr));
      numArr = new int[]{
         3,
         -1,
         0,
         3,
         -1,
         1,
         0,
         0,
         1,
         1,
         0,
         1,
         2,
         0,
         1,
         3,
         0,
         0,
         3,
         0,
         1,
         0,
         1,
         0,
         0,
         1,
         1,
         1,
         1,
         1,
         2,
         1,
         1,
         3,
         1,
         1,
         0,
         2,
         1,
         1,
         2,
         1,
         2,
         2,
         1,
         3,
         2,
         1,
         1,
         3,
         1,
         2,
         3,
         1
      };
      variantArr[6] = REF.compute(3, -1, 2, 19.0, REF.computeList(numArr));
      VoxelPos voxelPos = new VoxelPos(2, 0, 2);
      VoxelPos[] voxelPosArr = new VoxelPos[]{new VoxelPos(1, 1, 1), new VoxelPos(1, 0, 1)};
      List list4 = CollectionsKt.listOf(voxelPosArr);
      List list5 = CollectionsKt.listOf(new VoxelPos(0, -1, 1));
      numArr = new int[]{
         0,
         0,
         1,
         0,
         0,
         2,
         1,
         0,
         2,
         1,
         0,
         3,
         2,
         0,
         2,
         2,
         0,
         3,
         0,
         1,
         0,
         0,
         1,
         1,
         0,
         1,
         2,
         0,
         1,
         3,
         1,
         1,
         2,
         1,
         1,
         3,
         2,
         1,
         2,
         2,
         1,
         3,
         0,
         2,
         1,
         0,
         2,
         2,
         0,
         2,
         3,
         1,
         2,
         2,
         1,
         2,
         3,
         0,
         3,
         2,
         1,
         3,
         2
      };
      variantArr[7] = new NeoMovement.Variant(voxelPos, list4, list5, 16.0, REF.computeList(numArr));
      LIST = CollectionsKt.listOf(variantArr);
      Pair[] pairArr = new Pair[]{TuplesKt.to(90.0, 0.04), TuplesKt.to(75.0, 0.04), TuplesKt.to(75.0, 0.0)};
      LISTAlt = CollectionsKt.listOf(pairArr);
   }

   public static final class Variant {
      @NotNull
      public final VoxelPos ref;
      @NotNull
      public final List<VoxelPos> list;
      @NotNull
      public final List<VoxelPos> listAlt;
      public final double value;
      @NotNull
      public final List<VoxelPos> listNext;
      @NotNull
      public final HashMap<Integer, List<CellCondition>> map;

      public Variant(@NotNull VoxelPos arg, @NotNull List<VoxelPos> list, @NotNull List<VoxelPos> list2, double d, @NotNull List<VoxelPos> list3) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         Intrinsics.checkNotNullParameter(list, "");
         Intrinsics.checkNotNullParameter(list2, "");
         Intrinsics.checkNotNullParameter(list3, "");
         this.ref = arg;
         this.list = list;
         this.listAlt = list2;
         this.value = d;
         this.listNext = list3;
         this.map = new HashMap<>();
      }

      @NotNull
      public final VoxelPos get() {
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

      @NotNull
      public final List<VoxelPos> getListNext() {
         return this.listNext;
      }

      // $VF: Extended synchronized range to monitorexit
      @NotNull
      public final List<CellCondition> computeList(int i, int j, int k, int l) {
         synchronized (this.map) {
            boolean flag = false;
            Map map2 = this.map;
            Integer numObj = (i + 1) * 9 + (j + 1) * 3 + k + 1 + 27 * (l + 1);
            boolean flag2 = false;
            Object obj = map2.get(numObj);
            Object obj2;
            if (obj == null) {
               boolean flag3 = false;
               List list4 = CollectionsKt.createListBuilder();
               List list5 = list4;
               boolean flag4 = false;
               Iterable items = this.list;
               boolean flag5 = false;

               for (Object obj3 : items) {
                  VoxelPos voxelPos = (VoxelPos)obj3;
                  boolean flag6 = false;
                  list5.add(compute(i, k, j, l, voxelPos, NeoMovement.REFMain));
               }

               items = this.listAlt;
               flag5 = false;

               for (Object obj4 : items) {
                  VoxelPos voxelPos2 = (VoxelPos)obj4;
                  boolean flag7 = false;
                  list5.add(compute(i, k, j, l, voxelPos2, NeoMovement.REFNext));
               }

               list5.add(compute(i, k, j, l, new VoxelPos(0, -1, 0), NeoMovement.REFMain));
               list5.add(compute(i, k, j, l, new VoxelPos(this.ref.getIntExtra(), this.ref.getIntAlt() - 1, this.ref.getInt()), NeoMovement.REFMain));

               for (VoxelPos voxelPos3 : this.listNext) {
                  if (voxelPos3.getIntExtra() != 0 || voxelPos3.getIntAlt() != 0 || voxelPos3.getInt() != 0) {
                     list5.add(compute(i, k, j, l, voxelPos3, NeoMovement.REFAlt));
                  }
               }

               List list6 = CollectionsKt.build(list4);
               map2.put(numObj, list6);
               obj2 = list6;
            } else {
               obj2 = obj;
            }

            return (List<CellCondition>)obj2;
         }
      }

      public static final CellCondition compute(int i, int j, int k, int l, VoxelPos arg, CellPredicate arg2) {
         return new CellCondition(i * arg.getIntExtra() + j * arg.getInt(), arg.getIntAlt(), k * arg.getIntExtra() + l * arg.getInt(), arg2);
      }
   }
}
