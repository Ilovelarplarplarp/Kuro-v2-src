package kuro.neo.pathing.actions.families.jump;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kuro.neo.pathing.actions.CellPredicate;
import kuro.neo.pathing.actions.MotionTemplate;
import kuro.neo.pathing.actions.MovementContext;
import kuro.neo.pathing.actions.SimpleMoveOptions;
import kuro.neo.pathing.actions.StanceRules;
import kuro.neo.pathing.actions.TemplateSpec;
import kuro.neo.pathing.core.MovementId;
import kuro.neo.pathing.core.Stance;
import kuro.neo.pathing.launch.LaunchMode;
import kuro.neo.pathing.launch.LaunchSolver;
import kuro.neo.pathing.world.CoarseVoxel;
import org.jetbrains.annotations.NotNull;

public final class JumpTemplates {
   @NotNull
   public static final JumpTemplates REF = new JumpTemplates();
   @NotNull
   public static final List<LaunchMode> LIST;
   public static final double VALUE = 1.0E-9;
   public static final double VALUEAlt;
   public static final double VALUENext;
   public static final double VALUEMain = 3.0;
   public static final double VALUESub = 1.0;
   public static final double VALUEExtra = 4.0;
   public static final double VALUECore = 4.0;
   public static final double VALUEAux;
   public static final int COUNT = 6;
   public static final int COUNTAlt = -2;
   public static final double VALUE_8 = -1.75;
   public static final double VALUE_9 = 24.0;
   public static final double VALUE_10 = -0.25;
   public static final double VALUE_11 = -0.75;
   public static final double VALUE_12 = 0.75;

   @NotNull
   public final List<LaunchMode> getList() {
      return LIST;
   }

   @NotNull
   public final List<TemplateSpec> computeList(@NotNull MovementContext arg) {
      Intrinsics.checkNotNullParameter(arg, "");
      List list = CollectionsKt.createListBuilder();
      List list2 = list;
      boolean flag = false;
      SimpleMoveOptions simpleMoveOptions = arg.getAlt();
      if (simpleMoveOptions.checkMain()) {
         int num = Math.min(simpleMoveOptions.getIntNext(), 5);
         int num2 = simpleMoveOptions.check_18() ? Math.max(simpleMoveOptions.getIntNext(), 6) : simpleMoveOptions.getIntNext();
         int num3 = simpleMoveOptions.check_18() ? Math.max(simpleMoveOptions.getIntCore(), 3) : simpleMoveOptions.getIntCore();
         boolean flag2 = simpleMoveOptions.check_18() && simpleMoveOptions.getIntNext() > 5;

         for (int num4 = -num3; num4 < 3; num4++) {
            int num5 = -num2;
            if (num5 <= num2) {
               while (true) {
                  int num6 = -num2;
                  if (num6 <= num2) {
                     while (true) {
                        if (-num4 <= simpleMoveOptions.getIntCore() || Math.max(Math.abs(num5), Math.abs(num6)) > simpleMoveOptions.getIntExt()) {
                           boolean flag3 = Math.max(Math.abs(num5), Math.abs(num6)) <= num2 && REF.matches(num5, num6, num4, simpleMoveOptions, num);
                           boolean flag4 = !flag3
                              && flag2
                              && Math.max(Math.abs(num5), Math.abs(num6)) <= simpleMoveOptions.getIntNext()
                              && REF.matches(num5, num6, num4, simpleMoveOptions);
                           if (flag3 || flag4) {
                              boolean flag5 = flag4 || Math.max(Math.abs(num5), Math.abs(num6)) > num;
                              Double dObj = arg.get().computeDouble(REF.computeDouble(num5, num6), num4);
                              if (dObj != null) {
                                 double dVal = dObj + (flag5 ? 24.0 : 0.0) + simpleMoveOptions.getDoubleSub();
                                 list2.add(flag4 ? REF.compute(num5, num6, num4, dVal) : REF.compute(num5, num6, num4, dVal, flag5));
                              }
                           }
                        }

                        if (num6 == num2) {
                           break;
                        }

                        num6++;
                     }
                  }

                  if (num5 == num2) {
                     break;
                  }

                  num5++;
               }
            }
         }
      }

      return CollectionsKt.build(list);
   }

   public final boolean matches(int i, int j, int k, SimpleMoveOptions arg) {
      if (!this.matches(i, j, arg)) {
         return false;
      } else {
         return this.computeDouble(i, j) < 2.0
            ? false
            : !LaunchSolver.computeList(
                  LaunchSolver.REF,
                  new Stance(0, 0, 0),
                  new Stance(i, 0, j),
                  LIST,
                  null,
                  null,
                  k - 1.0,
                  null,
                  false,
                  null,
                  0.0,
                  0.0,
                  null,
                  null,
                  0,
                  false,
                  32728,
                  null
               )
               .isEmpty();
      }
   }

   public final boolean matches(int i, int j, SimpleMoveOptions arg) {
      if (i == 0 && j == 0) {
         return false;
      } else {
         return i != 0 && j != 0 && !arg.check_20() ? false : Math.abs(i) == Math.abs(j) || i == 0 || j == 0 || arg.checkExt();
      }
   }

   public final boolean matches(int i, int j, int k, SimpleMoveOptions arg, int l) {
      double dVal = this.computeDouble(i, j);
      boolean flag = k == 2;
      if (!this.matches(i, j, arg)) {
         return false;
      } else if (dVal < 2.0 && !flag && !this.matches(i, j, k)) {
         return false;
      } else if (Math.max(Math.abs(i), Math.abs(j)) <= l) {
         double dVal2 = flag ? VALUENext : (k < 0 ? (arg.check_18() ? VALUEAux : VALUEAlt) : 4.0);
         return this.computeDoubleAlt(i, j) <= dVal2 + 1.0E-9;
      } else {
         return k <= -2 && arg.check_18() && this.matches(i, j);
      }
   }

   public final boolean matches(int i, int j, int k) {
      return k < 0 && Math.abs(i) == 1 && Math.abs(j) == 1;
   }

   public final boolean matches(int i, int j) {
      return Math.max(Math.abs(i), Math.abs(j)) == 6 && Math.min(Math.abs(i), Math.abs(j)) <= 1;
   }

   public final double computeDoubleAlt(int i, int j) {
      return Math.hypot(RangesKt.coerceAtLeast(Math.abs(i) - 1, 0), RangesKt.coerceAtLeast(Math.abs(j) - 1, 0));
   }

   public final double computeDouble(int i, int j) {
      return Math.hypot(i, j);
   }

   public final TemplateSpec compute(int i, int j, int k, double d, boolean bl) {
      double dVal = this.computeDoubleAlt(i, j);
      String str = MovementId.REF.getText_10();
      List list = CollectionsKt.plus(
         CollectionsKt.plus(
            StanceRules.REF.computeList(i, k, j, CoarseVoxel.rD.computeIntAlt(-i, -j)), StanceRules.REF.compute(CoarseVoxel.rD.computeIntAlt(i, j), 0)
         ),
         StanceRules.REF.computeList(i, Math.max(0, k), j, true)
      );
      CellPredicate cellPredicate = CellPredicate.REF.get();
      MotionTemplate.ArcSpec arcSpec = new MotionTemplate.ArcSpec(LIST, null, 0, val -> matchesNext(dVal, (Double)val), bl, val -> matchesAlt(dVal, (Double)val), false, 70, null);
      return new TemplateSpec(i, k, j, str, d, list, arcSpec, null, null, cellPredicate, 0.0, 1408, null);
   }

   public final TemplateSpec compute(int i, int j, int k, double d) {
      String str = MovementId.REF.getText_10();
      List list = CollectionsKt.plus(
         CollectionsKt.plus(
            StanceRules.REF.computeList(i, k, j, CoarseVoxel.rD.computeIntAlt(-i, -j)), StanceRules.REF.compute(CoarseVoxel.rD.computeIntAlt(i, j), 0)
         ),
         StanceRules.REF.computeList(i, Math.max(0, k), j, true)
      );
      CellPredicate cellPredicate = CellPredicate.REF.get();
      MotionTemplate.ArcSpec arcSpec = new MotionTemplate.ArcSpec(LIST, null, 0, val -> matches((Double)val), true, null, true, 38, null);
      return new TemplateSpec(i, k, j, str, d, list, arcSpec, null, null, cellPredicate, 0.0, 1408, null);
   }

   public final boolean matches(double d, double e) {
      return e > 0.75 && d > VALUENext + 1.0E-9 || e > -0.25 && d > VALUEAlt + 1.0E-9;
   }

   public static final boolean matchesNext(double d, double e) {
      return e > 1.25
         ? false
         : (
            d <= VALUENext + 1.0E-9
               ? true
               : (
                  d <= 3.000000001 && e <= 1.0
                     ? true
                     : (
                        e > 0.75
                           ? false
                           : (
                              d <= VALUEAlt + 1.0E-9
                                 ? true
                                 : (
                                    d <= 4.000000001 && e <= 0.0
                                       ? true
                                       : (e > -0.25 ? false : (d <= 4.000000001 ? true : (e > -0.75 ? false : (d <= VALUEAux + 1.0E-9 ? true : e <= -1.75))))
                                 )
                           )
                     )
               )
         );
   }

   public static final boolean matchesAlt(double d, double e) {
      return REF.matches(d, e);
   }

   public static final boolean matches(double d) {
      return d <= 1.25;
   }

   static {
      Iterable items = (Iterable)LaunchMode.getEnumEntries();
      boolean flag = false;
      Iterable items2 = items;
      ArrayList list = new ArrayList();
      boolean flag2 = false;

      for (Object obj : items2) {
         LaunchMode launchMode = (LaunchMode)obj;
         boolean flag3 = false;
         if (launchMode.checkNext()) {
            list.add(obj);
         }
      }

      LIST = list;
      VALUEAlt = Math.hypot(3.0, 1.0);
      VALUENext = Math.hypot(2.0, 2.0);
      VALUEAux = Math.hypot(3.0, 3.0);
   }
}
