package kuro.neo.pathing.search;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Incumbent {
   @NotNull
   public static final Incumbent.Companion bk = new Incumbent.Companion();
   @NotNull
   public final Publications bl;
   @NotNull
   public final Frontier bm;
   @NotNull
   public final SearchConfig bn;
   @NotNull
   public final ExecutionFeedback bo;
   @NotNull
   public final ExpansionBudget bp;
   @Nullable
   public Solution bq;
   @Nullable
   public Solution br;
   public int bs;
   public int bt;
   public int bu;
   @Nullable
   public Solution bv;
   @Deprecated
   public static final int bw = 3;
   @Deprecated
   public static final int bx = 10;

   public Incumbent(
      @NotNull Publications arg, @NotNull Frontier arg2, @NotNull SearchConfig arg3, @NotNull ExecutionFeedback arg4, @NotNull ExpansionBudget arg5
   ) {
      super();
      Intrinsics.checkNotNullParameter(arg, "");
      Intrinsics.checkNotNullParameter(arg2, "");
      Intrinsics.checkNotNullParameter(arg3, "");
      Intrinsics.checkNotNullParameter(arg4, "");
      Intrinsics.checkNotNullParameter(arg5, "");
      this.bl = arg;
      this.bm = arg2;
      this.bn = arg3;
      this.bo = arg4;
      this.bp = arg5;
      this.bt = -1;
   }

   @Nullable
   public final Solution getAlt() {
      return this.bq;
   }

   @Nullable
   public final Solution getNext() {
      return this.br;
   }

   public final int getInt() {
      return this.bt;
   }

   public final int getIntAlt() {
      return this.bu;
   }

   public final boolean checkNext() {
      return this.bq != null || this.bv != null;
   }

   public final boolean checkAlt() {
      return this.bp.getIntAlt() - this.bs >= this.bn.getIntEx();
   }

   @Nullable
   public final Solution get() {
      Solution solution;
      if (this.bv != null) {
         Solution solution2 = this.bv;
         boolean flag = false;
         if (this.bq != null) {
            Solution solution3 = this.bq;
            Solution solution4 = solution3;
            boolean flag2 = false;
            solution = solution4.getInt() <= solution2.getInt() ? solution3 : null;
            if (solution != null) {
               return solution;
            }
         }

         solution = solution2;
      } else {
         solution = null;
      }

      return solution;
   }

   public final void apply(@NotNull Solution arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.matchesNext(arg)) {
         Solution solution = this.bq;
         ValueAnchor3 valueAnchor3 = this.bl.getAlt();
         int num = valueAnchor3 != null && !arg.getAlt().matches(valueAnchor3) ? 3 : 0;
         boolean flag = solution == null ? true : (num > 0 ? arg.getInt() <= solution.getInt() - num : arg.matches(solution));
         if (flag) {
            if (this.bt < 0) {
               this.bt = arg.getIntNext();
            }

            int num2 = this.bu++;
            this.bq = arg;
            this.bs = this.bp.getIntAlt();
         }
      }
   }

   public final boolean matches(int i) {
      boolean flag;
      if (this.br != null) {
         Solution solution = this.br;
         boolean flag2 = false;
         flag = solution.getIntNext() <= i;
      } else {
         flag = false;
      }

      return flag;
   }

   public final void applyNext(@NotNull Solution arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Solution solution = this.br;
      if (solution == null || arg.matches(solution)) {
         this.br = arg;
      }
   }

   public final void update() {
      if (this.bq != null) {
         Solution solution = this.bq;
         if (!this.matchesNext(solution)) {
            this.bq = null;
         }
      }
   }

   public final boolean matchesNext(Solution arg) {
      return this.bm.matches(arg.getAlt()) && this.bl.matchesAlt(arg.getAlt());
   }

   public final void apply(@NotNull ValueAnchor3 arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (matches(arg, this.bq)) {
         this.bq = null;
      }

      if (matches(arg, this.bv)) {
         this.bv = null;
      }

      if (matches(arg, this.br)) {
         this.br = null;
      }
   }

   public final void updateAlt() {
      this.bq = null;
      this.bv = null;
      this.br = null;
      this.bs = this.bp.getIntAlt();
   }

   public final boolean matchesAlt(@NotNull Solution arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      if (this.bn.getIntExt() <= 0) {
         return true;
      } else {
         ValueAnchor3 valueAnchor3 = this.bl.getAlt();
         if (valueAnchor3 != null) {
            int num = valueAnchor3.getInt();
            return arg.getIntNext() - num <= this.bn.getIntExt();
         } else {
            return true;
         }
      }
   }

   public final boolean matches(@NotNull Solution arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      Integer numObj = this.bo.getInteger();
      if (numObj != null) {
         int num = numObj;
         return arg.getIntNext() - num <= 10;
      } else {
         return true;
      }
   }

   public final boolean check() {
      return this.bv != null;
   }

   public final void applyAlt(@NotNull Solution arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      this.bv = arg;
   }

   public static final boolean matches(ValueAnchor3 arg, Solution arg2) {
      return arg2 != null && arg2.getAlt() != arg && arg2.getAlt().matches(arg);
   }

   public static final class Companion {
      public Companion() {
      }

      public Companion(DefaultConstructorMarker defaultConstructorMarker) {
         this();
      }
   }
}
