package kuro.neo.pathing.actions;

import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kuro.neo.pathing.world.CoarseVoxel;
import org.jetbrains.annotations.NotNull;

public final class StanceRules {
   @NotNull
   public static final StanceRules REF = new StanceRules();
   @NotNull
   public static final List<Pair<Integer, Integer>> LIST;
   @NotNull
   public static final List<Pair<Integer, Integer>> LISTAlt;

   @NotNull
   public final List<CellCondition> computeList(int i, int j, int k, int l) {
      CellCondition[] cellConditionArr = new CellCondition[]{
         new CellCondition(i, j - 1, k, CellPredicate.REF.getCore()),
         new CellCondition(i, j, k, CellPredicate.REF.computeAlt(l)),
         new CellCondition(i, j + 1, k, CellPredicate.REF.computeNext(l))
      };
      return CollectionsKt.listOf(cellConditionArr);
   }

   public static List computeList(StanceRules arg, int i, int j, int k, int l, int m, Object object) {
      if ((m & 8) != 0) {
         l = 0;
      }

      return arg.computeList(i, j, k, l);
   }

   @NotNull
   public final CellCondition compute(int i, int j) {
      return new CellCondition(0, j, 0, CellPredicate.REF.compute(i));
   }

   @NotNull
   public final List<CellCondition> computeList(int i, int j, int k) {
      CellCondition[] cellConditionArr = new CellCondition[]{
         new CellCondition(i, j - 1, k, CellPredicate.REF.getMain()),
         new CellCondition(i, j, k, CellPredicate.REF.compute(CoarseVoxel.rD.computeIntAlt(-i, -k), j)),
         new CellCondition(0, 0, 0, CellPredicate.REF.computeAlt(CoarseVoxel.rD.computeIntAlt(i, k), j))
      };
      return CollectionsKt.listOf(cellConditionArr);
   }

   @NotNull
   public final List<CellCondition> computeList(int i, int j, int k, boolean bl) {
      if (Math.abs(i) != Math.abs(k)) {
         return CollectionsKt.emptyList();
      }

      int num = Integer.signum(i);
      int num2 = Integer.signum(k);
      return CollectionsKt.listOf(new CellCondition(i - num, j, k, CellPredicate.REF.computeAlt(num, -num2, bl)));
   }

   @NotNull
   public final List<Pair<Integer, Integer>> getList() {
      return LIST;
   }

   @NotNull
   public final List<Pair<Integer, Integer>> getListAlt() {
      return LISTAlt;
   }

   static {
      Pair[] pairArr = new Pair[]{TuplesKt.to(-1, 0), TuplesKt.to(1, 0), TuplesKt.to(0, -1), TuplesKt.to(0, 1)};
      LIST = CollectionsKt.listOf(pairArr);
      pairArr = new Pair[]{TuplesKt.to(-1, -1), TuplesKt.to(-1, 1), TuplesKt.to(1, -1), TuplesKt.to(1, 1)};
      LISTAlt = CollectionsKt.listOf(pairArr);
   }
}
