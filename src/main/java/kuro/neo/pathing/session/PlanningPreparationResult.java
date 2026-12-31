package kuro.neo.pathing.session;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface PlanningPreparationResult permits PlanningPreparationResult.Failed, PlanningPreparationResult.Ready {
   final class Failed implements PlanningPreparationResult {
      @NotNull
      public final String pL;

      public Failed(@NotNull String string) {
         super();
         Intrinsics.checkNotNullParameter(string, "");
         this.pL = string;
      }

      @NotNull
      public final String getTextAlt() {
         return this.pL;
      }

      @NotNull
      public final String getText() {
         return this.pL;
      }

      @NotNull
      public final PlanningPreparationResult.Failed compute(@NotNull String string) {
         Intrinsics.checkNotNullParameter(string, "");
         return new PlanningPreparationResult.Failed(string);
      }

      public static PlanningPreparationResult.Failed compute(PlanningPreparationResult.Failed arg, String string, int i, Object object) {
         if ((i & 1) != 0) {
            string = arg.pL;
         }

         return arg.compute(string);
      }

      @NotNull
      @Override
      public String toString() {
         return "Failed(reason=" + this.pL + ")";
      }

      @Override
      public int hashCode() {
         return this.pL.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof PlanningPreparationResult.Failed failed) ? false : Intrinsics.areEqual(this.pL, failed.pL);
         }
      }
   }

   final class Ready implements PlanningPreparationResult {
      @NotNull
      public final PlanningPreparation pM;

      public Ready(@NotNull PlanningPreparation arg) {
         super();
         Intrinsics.checkNotNullParameter(arg, "");
         this.pM = arg;
      }

      @NotNull
      public final PlanningPreparation getAlt() {
         return this.pM;
      }

      @NotNull
      public final PlanningPreparation get() {
         return this.pM;
      }

      @NotNull
      public final PlanningPreparationResult.Ready compute(@NotNull PlanningPreparation arg) {
         Intrinsics.checkNotNullParameter(arg, "");
         return new PlanningPreparationResult.Ready(arg);
      }

      public static PlanningPreparationResult.Ready compute(PlanningPreparationResult.Ready arg, PlanningPreparation arg2, int i, Object object) {
         if ((i & 1) != 0) {
            arg2 = arg.pM;
         }

         return arg.compute(arg2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Ready(preparation=" + this.pM + ")";
      }

      @Override
      public int hashCode() {
         return this.pM.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object object) {
         if (this == object) {
            return true;
         } else {
            return !(object instanceof PlanningPreparationResult.Ready ready) ? false : Intrinsics.areEqual(this.pM, ready.pM);
         }
      }
   }
}
